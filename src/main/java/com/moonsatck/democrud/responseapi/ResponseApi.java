package com.moonsatck.democrud.responseapi;


import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResponseApi<T> {

    private Integer statusCode;
    private String message;
    private Boolean multiple;
    private T data;

}
