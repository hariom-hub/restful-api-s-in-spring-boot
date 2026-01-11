package com.REST.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Controller;

@Data
@AllArgsConstructor
public class teacherdto {

    private String teachername;
    private long teacherid;
    private int teacherage;
    private String teacheremail;


}
