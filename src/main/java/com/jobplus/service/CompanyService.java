package com.jobplus.service;

import com.jobplus.dto.CompanyDto;
import com.jobplus.entity.Company;

import java.util.List;

/**
 * 公司服务接口
 */
public interface CompanyService {

    /**
     * 创建公司
     */
    Company createCompany(CompanyDto companyDto, Long userId);

    /**
     * 更新公司
     */
    Company updateCompany(Long id, CompanyDto companyDto);

    /**
     * 删除公司
     */
    void deleteCompany(Long id);

    /**
     * 根据ID查找公司
     */
    Company findById(Long id);

    /**
     * 查询所有公司
     */
    List<Company> findAll();

    /**
     * 根据用户查找公司
     */
    List<Company> findByUserId(Long userId);

    /**
     * 搜索公司
     */
    List<Company> searchByName(String name);
}
