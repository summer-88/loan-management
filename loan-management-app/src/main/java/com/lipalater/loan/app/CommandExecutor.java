package com.lipalater.loan.app;

import com.lipalater.loan.dto.shared.Command;

public abstract class CommandExecutor<C extends Command> {


    public void execute(C cmd){
        handler(cmd);


        
    }

    public abstract void handler(C cmd);

}
