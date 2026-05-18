package com.jobplus.repository;

import com.jobplus.entity.Company;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 公司数据访问层
 */
@Repository
public interface CompanyRepository extends JpaRepository<Company, Long> {

    /**
     * 根据用户ID查找公司
     */
    List<Company> findByUserId(Long userId);

    /**
     * 根据名称模糊查询
     */
    List<Company> findByNameContainingIgnoreCase(String name);

    /**
     * 根据行业查询
     */
    List<Company> findByIndustry(String industry);

    /**
     * 根据城市查询
     */
    List<Company> findByCity(String city);
}
