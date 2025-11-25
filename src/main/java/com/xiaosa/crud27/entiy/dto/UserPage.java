package com.xiaosa.crud27.entiy.dto;

import lombok.Data;
import lombok.Getter;

@Data
@Getter
public class UserPage {
    private long pageNum;
    private long pageSize;
    private long total;
}
