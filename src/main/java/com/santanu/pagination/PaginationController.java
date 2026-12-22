package com.santanu.pagination;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class PaginationController {

    @Autowired
    private PaginationService paginationService;

    @GetMapping("/list")
    public List<EmployeeDTO> getEmployees(@RequestParam(required = false, defaultValue = "1") int pageNumber,
                                       @RequestParam(required = false, defaultValue = "5") int pageSize,
                                       @RequestParam(required = false, defaultValue = "Id") String sortBy,
                                       @RequestParam(required = false, defaultValue = "ASC") String order){
        return paginationService.getEmployees(pageNumber-1, pageSize, sortBy, order);
    }
}
