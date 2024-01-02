package com.lipalater.loan.batch.domain;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.Set;


@NoArgsConstructor
@Data
@Accessors(chain = true)
public class BatchRequest {
    private Long requestId;
    private String relativeUrl;
    private String method;
    private Set<Header> headers;
    private Long reference;
    private String body;
}
