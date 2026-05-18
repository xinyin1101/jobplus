package com.jobplus.service.impl;

import com.jobplus.dto.CompanyDto;
import com.jobplus.entity.Company;
import com.jobplus.entity.User;
import com.jobplus.repository.CompanyRepository;
import com.jobplus.repository.UserRepository;
import com.jobplus.service.CompanyService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 公司服务实现类
 */
@Service
@RequiredArgsConstructor
public class CompanyServiceImpl implements CompanyService {

    private final CompanyRepository companyRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public Company createCompany(CompanyDto companyDto, Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("用户不存在"));

        Company company = Company.builder()
                .name(companyDto.getName())
                .description(companyDto.getDescription())
                .industry(companyDto.getIndustry())
                .scale(companyDto.getScale())
                .website(companyDto.getWebsite())
                .address(companyDto.getAddress())
                .city(companyDto.getCity())
                .logo(companyDto.getLogo())
                .user(user)
                .build();

        return companyRepository.save(company);
    }

    @Override
    @Transactional
    public Company updateCompany(Long id, CompanyDto companyDto) {
        Company company = findById(id);

        company.setName(companyDto.getName());
        company.setDescription(companyDto.getDescription());
        company.setIndustry(companyDto.getIndustry());
        company.setScale(companyDto.getScale());
        company.setWebsite(companyDto.getWebsite());
        company.setAddress(companyDto.getAddress());
        company.setCity(companyDto.getCity());
        company.setLogo(companyDto.getLogo());

        return companyRepository.save(company);
    }

    @Override
    @Transactional
    public void deleteCompany(Long id) {
        companyRepository.deleteById(id);
    }

    @Override
    public Company findById(Long id) {
        return companyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("公司不存在"));
    }

    @Override
    public List<Company> findAll() {
        return companyRepository.findAll();
    }

    @Override
    public List<Company> findByUserId(Long userId) {
        return companyRepository.findByUserId(userId);
    }

    @Override
    public List<Company> searchByName(String name) {
        return companyRepository.findByNameContainingIgnoreCase(name);
    }
}
