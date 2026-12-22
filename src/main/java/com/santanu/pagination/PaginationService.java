package com.santanu.pagination;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaginationService {

    @Autowired
    private PaginationRepository paginationRepository;

    public List<EmployeeDTO> getEmployees(int pageNumber, int pageSize, String sortBy, String order){
        Sort sort = null;
        if("ASC".equalsIgnoreCase(order)){
           sort = Sort.by(Sort.Direction.ASC, sortBy);
        } else {
            sort = Sort.by(Sort.Direction.DESC, sortBy);
        }
        Pageable pageable = PageRequest.of(pageNumber, pageSize, sort);

        return paginationRepository.findAll(pageable)
                .getContent()
                .stream()
                .map(emp ->  new EmployeeDTO(emp.getId(), emp.getName(), emp.getDepartment(), emp.getJoiningDate()))
                .toList();
    }
}
