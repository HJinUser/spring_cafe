package com.coffee.test;
/*startsWith(), endsWith(), substring(), length(), toLowerCase()
toUpperCase(), lastIndexOf(), replace(), contains()
        String.format("%02d", count);*/
//to는 방향이라는거임. ~로 / 반대는 from

public class StringTest {
    public static void main(String[] args) {
        String sample = "Bearer hello world"; //Bearer 는 jwt 토큰이 붙음

        String result;
        result = sample.toLowerCase(); //to는 방향이라는거임. ~로 / Lower는 소문자 / Upper는 반대
        System.out.println("소문자 : "+result);

        result = sample.toUpperCase();  //대문자
        System.out.println("대문자 : "+result);

        boolean bool = sample.contains("hello"); //안에 문자열의 존재 여부 (참/거짓) /  if 문장과 함께 쓰면 좋음.
        System.out.println("hello 존재 여부 : "+bool);

        bool = sample.startsWith("hello"); //해당 문자열로 시작하는지 확인함.  / if 문장과 함께 쓰면 좋음.
        System.out.println("hello로 시작 여부 : "+bool);

        bool = sample.endsWith("world"); //해당 문자열로 끝나는지 확인함.
        System.out.println("world로 마무리 여부 : "+bool);

        int size = "Bearer ".length();
        System.out.println("문자열 길이 : " + size);

        result = String.format("%03d",size); //format형식으로 지정.
        System.out.println("서식 지정 : "+result);

        result = sample.substring(size); //size로 대체
        System.out.println("추출 결과 01 : "+result);

        result = sample.substring(7); //substitution : 대체 / 7번째부터 추출하기(공백포함 카운트)
        System.out.println("추출 결과 01 : "+result);

        result = sample.substring(7,12); //추출 시작지점과 끝지점을 정해서 추출하기(숫자는 앞은 포함o, 뒤는 x)
        System.out.println("추출 결과 02 : "+result); //hello가 끝나는 지점은 11이지만 뒤는 포함안되니까 12로

        result = sample.replace("hello", "bluesky"); //치환하기. 아예 다른 문자열로 변경
        System.out.println("치환 : "+result);
    }
}
