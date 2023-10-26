package com.lipalater.loan.domain.shared;

import java.io.Serializable;
import java.util.Optional;

public interface BaseRepository<T extends Entity<T, D>, D extends Serializable> {

    /**
     * 保存实体
     *
     * @param t 实体
     * @return 数据字典
     */
    T save(T t);

    /**
     * 查询实体
     *
     * @param id 查询主键
     * @return 返回实体
     */
    Optional<T> find(D id);

    /**
     * 删除实体
     *
     * @param id 查询主键
     */
    Integer delete(D id);
}
