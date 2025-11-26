package com.dadIssue.TestPro.repositories;

import com.dadIssue.TestPro.domain.Test;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TestRepo extends JpaRepository<Test,Integer> {
}
