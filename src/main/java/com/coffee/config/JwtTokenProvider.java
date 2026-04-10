package com.coffee.config;

import com.coffee.entity.Member;
import com.coffee.repository.MemberRepository;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;
import java.util.Map;

/*
메소드	역할
createToken	JWT 생성
getEmail	토큰에서 email 추출
validateToken	토큰 유효성 검사
*/
@Component
@RequiredArgsConstructor
public class JwtTokenProvider { // JWT 생성, 검증 기능 담당자 클래스
    private final MemberRepository memberRepository ;

    // 이 값도 사실 노출 방지를 위하여 어딘가에 숨겨야 함
//    private final String SECRET_KEY =
//            "my-secret-key-my-secret-key-my-secret-key";

//    private final long EXPIRATION = 1000 * 60 * 60; // 만료 시간 1시간

    @Value("${jwt.secret}")
    private String secretKey;

    @Value("${jwt.expiration}")
    private long expiration; //만료 1시간

    private Key signingKey; //위조 방지를 위한 설정

    @PostConstruct
    protected void init() {
        this.signingKey = Keys.hmacShaKeyFor(secretKey.getBytes());
    }

    private Key getSigningKey() {
        return signingKey;
    }

    public String createToken(Member member) { // 매개 변수 : 토큰 안에 사용자 식별값 저장
        return Jwts.builder()
                .setSubject(member.getEmail()) // 토큰 주인
                .setIssuedAt(new Date()) // 토큰 발급 시간
                .setExpiration(new Date(System.currentTimeMillis() + expiration)) // 토큰 만료 시간
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .claim("role", member.getRole().name()) //권한 정보
                .compact(); // 최종 문자열 생성
    }

    public String getEmail(String token) { // JWT에서 사용자 정보 꺼내기

        Claims claims = Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();

        return claims.getSubject();
    }


    public Claims getClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public boolean validateToken(String token) { // JWT 토큰 유효성 검사
        try {
            Jwts.parserBuilder()
                    .setSigningKey(getSigningKey())
                    .build()
                    .parseClaimsJws(token);
            return true;
        } catch (ExpiredJwtException e) {
            System.out.println("토큰 만료됨");
        } catch (io.jsonwebtoken.security.SecurityException | MalformedJwtException e) {
            System.out.println("토큰 서명/형식 오류");
        } catch (Exception e) {
            System.out.println("기타 토큰 오류");
        }
        return false ;
    }
}