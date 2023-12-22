package com.lipalater.loan.infrastructure.common.convert;

import static org.hibernate.internal.util.StringHelper.isBlank;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Converter
public abstract class GenericEnumListConverter<E extends Enum<E>> implements
    AttributeConverter<List<E>, String> {

  private static final String SPLIT_CHAR = ",";

  private final Class<E> clazz;

  protected GenericEnumListConverter(Class<E> clazz) {
    this.clazz = clazz;
  }

  public boolean isUnique() {
    return false;
  }

  @Override
  public String convertToDatabaseColumn(List<E> values) {
    if (values.isEmpty()) {
      return null;
    }
    Stream<E> valueStream;
    if (isUnique()) {
      valueStream = values.stream().distinct();
    } else {
      valueStream = values.stream();
    }
    return valueStream.map(Enum::name).collect(Collectors.joining(SPLIT_CHAR));
  }

  @Override
  public List<E> convertToEntityAttribute(String string) {
    if (isBlank(string)) {
      return List.of();
    }
    Stream<E> stream = Stream.of(string.split(SPLIT_CHAR)).map(e -> Enum.valueOf(clazz, e));
    if (isUnique()) {
      return stream.distinct().toList();
    }
    return stream.toList();
  }
}
