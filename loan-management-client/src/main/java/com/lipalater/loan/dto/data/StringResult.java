package com.lipalater.loan.dto.data;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class StringResult implements Serializable {
    @Serial
    private static final long serialVersionUID = 8598135329195175453L;

    private String resourceIds;
}
