
package com.mycompany.tiendamain.command;

public interface Command {
    void execute();             // Ejecuta la acción
    void undo();                // Revierte la acción
}
