package com.santanu.pagination;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

import java.sql.Date;

@AllArgsConstructor
@Data
@NoArgsConstructor
@Component
public class EmployeeDTO {

    private int id;

    private String name;

    private String department;

    private Date joiningDate;
}
