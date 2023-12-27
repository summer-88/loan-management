package com.lipalater.loan.dto.shared;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serial;
import java.io.Serializable;
import java.util.Collections;
import java.util.List;
import lombok.Setter;

/**
 * Response with batch record to return, usually use in conditional query
 * <p/>
 * Created by Tony on 2023/10/18.
 */
@Setter
public class MultiResponse<T extends Serializable> extends Response {

  @Serial
  private static final long serialVersionUID = 6815567088868912122L;

  private List<T> data;

  public static <T extends Serializable> MultiResponse<T> failure(String errCode,
      String errMessage) {
    MultiResponse<T> response = new MultiResponse<>();
    response.setSuccess(false);
    response.setErrCode(errCode);
    response.setErrMessage(errMessage);
    return response;
  }

  public static <T extends Serializable> MultiResponse<T> of(List<T> data) {
    MultiResponse<T> response = new MultiResponse<>();
    response.setSuccess(true);
    response.setData(data);
    return response;
  }

  public List<T> getData() {
    if (null == data) {
      return Collections.emptyList();
    }
    return data;
  }

  @JsonIgnore
  @Schema(hidden = true)
  public boolean isEmpty() {
    return data == null || data.isEmpty();
  }

  @JsonIgnore
  @Schema(hidden = true)
  public boolean isNotEmpty() {
    return !isEmpty();
  }

}
