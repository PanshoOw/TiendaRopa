
package com.mycompany.tiendamain.command;

import java.util.ArrayDeque;
import java.util.Deque;

/** 
 * Invoker: Ejecuta comandos y gestiona undo/redo.
 */

public class Invoker {
    private final Deque<Command> history = new ArrayDeque<>();
    private final Deque<Command> redoStack = new ArrayDeque<>();
    
    /* Ejecuta un comando nuevo (invalida el redo existente) */
    public void run(Command c) {
        c.execute();
        history.push(c);
        redoStack.clear();
    }
    
    /* Deshace el último comando */
    public boolean undo(){
        if (history.isEmpty()) return false;
        Command c = history.pop();
        c.undo();
        redoStack.push(c);
        return true;
    }
    
    /* Rehace el último comando deshecho */
    public boolean redo() {
        if (redoStack.isEmpty()) return false;
        Command c = redoStack.pop();
        c.execute();
        history.push(c);
        return true;
    }
}
