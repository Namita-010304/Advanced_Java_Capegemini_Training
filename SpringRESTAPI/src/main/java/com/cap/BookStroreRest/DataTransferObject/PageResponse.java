package com.cap.BookStroreRest.DataTransferObject;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.List;

@Data
@AllArgsConstructor
public class PageResponse<T> {
    private List<T> content;
    private int age;
    private int size;
    private int totalPages;
    private Long totalElements;

}
