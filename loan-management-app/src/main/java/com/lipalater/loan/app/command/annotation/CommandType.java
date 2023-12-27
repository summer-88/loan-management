package com.lipalater.loan.app.command.annotation;

import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Specifies the command type for the annotated class.<br>
 * <br>
 * The entity name (e.g. CLIENT, LOAN) and the action (e.g. CREATE, DELETE) must be given.
 *
 * @author Tony Xia
 * @version 1.0
 * @since 1.0
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@Documented
public @interface CommandType {

    /**
     * Returns the name of the entity for this {@link CommandType}.
     */
    EntityName entity();

    /**
     * Return the name of the action for this {@link CommandType}.
     */
    ActionName action();
}
