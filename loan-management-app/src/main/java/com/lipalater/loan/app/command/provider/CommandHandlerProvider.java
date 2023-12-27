package com.lipalater.loan.app.command.provider;

import com.google.common.base.Preconditions;
import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.exception.UnsupportedCommandException;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.shared.Command;
import jakarta.annotation.Nonnull;
import java.io.Serializable;
import java.util.HashMap;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

/**
 * {@link CommandHandlerProvider} provides {@link CommandSourceHandler}s for a given entity and action. <br>
 * <br>
 * A {@link CommandSourceHandler} can be registered and the annotation {@link CommandType} is used to determine the
 * entity and the action the handler is capable to process.
 *
 * @author Markus Geiss
 * @version 1.0
 * @since 15.06
 * @see CommandSourceHandler
 * @see CommandType
 */
@Component
@NoArgsConstructor
@Slf4j
public class CommandHandlerProvider<C extends Command,R extends Serializable> implements ApplicationContextAware {

    private ApplicationContext applicationContext;
    private HashMap<String, String> registeredHandlers;

    /**
     * Returns a handler for the given entity and action.<br>
     * <br>
     * Throws an {@link UnsupportedCommandException} if no handler for the given entity, action combination can be
     * found.
     *
     * @param entity
     *            the entity to look up the handler, must be given.
     * @param action
     *            the action to look up the handler, must be given.
     */
    public CommandSourceHandler<C,R> getHandler(final EntityName entity, final ActionName action) {
        return this.applicationContext.getBean(this.getHandlerName(entity,action),CommandSourceHandler.class);
    }

    public String getHandlerKey(final EntityName entity, final ActionName action) {
        Preconditions.checkArgument(entity != null, "An entity must be given!");
        Preconditions.checkArgument(action != null, "An action must be given!");

      return entity + "|" + action;
    }

    public String getHandlerName(final EntityName entity, final ActionName action) {
        final String key = this.getHandlerKey(entity, action);
        if (!this.registeredHandlers.containsKey(key)) {
            throw new UnsupportedCommandException(key);
        }
        return this.registeredHandlers.get(key);
    }

    private void initializeHandlerRegistry() {
        if (this.registeredHandlers == null) {
            this.registeredHandlers = new HashMap<>();

            final String[] commandHandlerBeans = this.applicationContext.getBeanNamesForAnnotation(
                CommandType.class);
            for (final String commandHandlerName : commandHandlerBeans) {
                log.debug("Register command handler '{}' ...", commandHandlerName);
                final CommandType commandType = this.applicationContext.findAnnotationOnBean(commandHandlerName, CommandType.class);
                try {
                  if (commandType != null) {
                    this.registeredHandlers.put(this.getHandlerKey(commandType.entity(), commandType.action()), commandHandlerName);
                  }
                } catch (final Throwable th) {
                    log.error("Unable to register command handler '{}'!", commandHandlerName, th);
                }
            }
        }
    }

    @Override
    public void setApplicationContext(@Nonnull ApplicationContext applicationContext) throws BeansException {
        this.applicationContext = applicationContext;
        this.initializeHandlerRegistry();
    }
}
