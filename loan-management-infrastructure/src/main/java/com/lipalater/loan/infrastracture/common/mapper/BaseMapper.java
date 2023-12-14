package com.lipalater.loan.infrastracture.common.mapper;

import com.lipalater.loan.domain.exception.BizException;
import com.lipalater.loan.domain.shared.BaseEnum;
import com.lipalater.loan.domain.shared.Entity;
import com.lipalater.loan.domain.util.UserIdNameHandler;
import com.lipalater.loan.dto.shared.Command;
import com.lipalater.loan.dto.shared.DTO;
import com.lipalater.loan.infrastracture.common.entity.BaseEntity;
import jakarta.annotation.Resource;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.mapstruct.AfterMapping;
import org.mapstruct.BeforeMapping;
import org.mapstruct.IterableMapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;

@Slf4j
public abstract class BaseMapper<T extends Entity, D extends DTO, E extends BaseEntity, C extends Command> {

  @Resource
  private UserIdNameHandler userIdNameHandler;

  @Named("cmdToDomain")
  public abstract T cmdToDomain(C c);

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
          log.error("wrong enumToString field:" + field.getName());
        }
      }
    }
  }

  @BeforeMapping
  protected <U extends Enum<U>> void stringToEnum(@MappingTarget T target, C source) {
    boolean isSuperCommand = source.getClass().getSuperclass().isAssignableFrom(Command.class);
    for (Field field : target.getClass().getDeclaredFields()) {
      if (field.getType().isEnum()) {
        try {
          field.setAccessible(true);
          Class<?> c = isSuperCommand ? source.getClass() : source.getClass()
              .getSuperclass(); // 由于Command有二层继承关系，编辑Command继承于Command，新增Command继承于编辑Command，编辑时isSuperCommand为true
          if (fieldExists(c, field.getName())) {
            Field sourceField = c.getDeclaredField(field.getName());
            sourceField.setAccessible(true);
            Object obj = sourceField.get(source);
            if (obj != null) {
              Class<U> fieldType = (Class<U>) field.getType();
              BaseEnum.getEnumFromString(fieldType, obj.toString());
              sourceField.set(source,
                  obj.toString().equals("") ? null : BaseEnum.transferString(obj.toString()));
            }
          }
        } catch (Exception e) {
          throw new BizException("Wrong field: " + field.getName());
        }
      }
    }
  }

  private boolean fieldExists(Class<?> clazz, String fieldName) {
    for (Field field : clazz.getDeclaredFields()) {
      if (field.getName().equals(fieldName)) {
        return true;
      }
    }
    return false;
  }

  private Method findSetter(Class<?> clazz, String fieldName) throws NoSuchMethodException {
    String capitalizedFieldName = capitalize(fieldName);
    return clazz.getMethod("set" + capitalizedFieldName, String.class);
  }

  private String capitalize(String str) {
    return Character.toUpperCase(str.charAt(0)) + str.substring(1);
  }
}
