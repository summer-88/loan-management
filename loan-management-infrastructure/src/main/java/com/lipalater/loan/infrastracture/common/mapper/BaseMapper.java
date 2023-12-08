package com.lipalater.loan.infrastracture.common.mapper;

import com.lipalater.loan.domain.shared.BaseEnum;
import com.lipalater.loan.domain.shared.Entity;
import com.lipalater.loan.domain.util.UserIdNameHandler;
import com.lipalater.loan.dto.shared.DTO;
import com.lipalater.loan.infrastracture.common.entity.BaseEntity;
import jakarta.annotation.Resource;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.mapstruct.AfterMapping;
import org.mapstruct.IterableMapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;

@Slf4j
public abstract class BaseMapper<T extends Entity, D extends DTO, E extends BaseEntity> {

  @Resource
  private UserIdNameHandler userIdNameHandler;

  @Named("toDomain")
  public abstract T toDomain(E entity);

  @IterableMapping(qualifiedByName = "toDomain")
  public abstract List<T> toDomainList(List<E> entities);

  @Named("toEntity")
  public abstract E toEntity(T domain);

  @Named("toDTO")
  public abstract D toDTO(T domain);

  @IterableMapping(qualifiedByName = "toDTO")
  public abstract List<D> toDTOList(List<T> domains);

  @Named("userIdToString")
  public String userIdToString(Long id) {
    return userIdNameHandler.getUserName(id);
  }

  @AfterMapping
  protected void enumToString(@MappingTarget D dto, T domain) {
    Field[] fields = domain.getClass().getDeclaredFields();

    for (Field field : fields) {
      if (field.getType().isEnum()) {
        try {
          field.setAccessible(true);
          Object value = field.get(domain);
          if (value != null) {
            Method setterMethod = findSetter(dto.getClass(), field.getName());
            setterMethod.invoke(dto, BaseEnum.getStringFromEnum(value));
          }
        } catch (Exception e) {
          log.error("wrong transfer enum");
        }
      }
    }
  }

  private Method findSetter(Class<?> clazz, String fieldName) throws NoSuchMethodException {
    String capitalizedFieldName = capitalize(fieldName);
    return clazz.getMethod("set" + capitalizedFieldName, String.class);
  }

  private String capitalize(String str) {
    return Character.toUpperCase(str.charAt(0)) + str.substring(1);
  }
}
