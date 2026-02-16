package com.retailstore.service;

import com.retailstore.dto.CompanyDTO;
import com.retailstore.entity.Company;
import com.retailstore.repository.CompanyRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.Optional;

@Service
public class CompanyService {

    @Autowired
    private CompanyRepository companyRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Transactional
    public Company createCompany(CompanyDTO dto) {
        Company c = modelMapper.map(dto, Company.class);
        return companyRepository.save(c);
    }

    public Page<Company> listCompanies(int page, int size) {
        return companyRepository.findAll(PageRequest.of(page, size));
    }

    public Optional<Company> getCompanyById(java.util.UUID id) {
        return companyRepository.findById(id);
    }
}
