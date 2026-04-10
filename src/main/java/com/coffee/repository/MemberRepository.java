package com.coffee.repository;

import com.coffee.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;

// JpaRepository<관리하고자 하는 엔티티 이름, Long>
public interface MemberRepository extends JpaRepository<Member, Long> {
    Member findByEmail(String email);
}
