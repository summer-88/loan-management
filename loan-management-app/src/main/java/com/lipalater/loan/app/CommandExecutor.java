package com.lipalater.loan.app;

import com.lipalater.loan.dto.shared.Command;
import com.lipalater.loan.dto.shared.Response;

public abstract class CommandExecutor<C extends Command,R extends Response> {

    public R execute(C cmd){
        R execute = handler(cmd);
        String errCode = execute.getErrCode();
        return execute;
    }


    protected abstract R handler(C cmd);
}
