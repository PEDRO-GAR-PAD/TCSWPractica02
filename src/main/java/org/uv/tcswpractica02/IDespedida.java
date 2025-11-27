package org.uv.tcswpractica02;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author pedro
 */
public class IDespedida implements IMensaje{

    @Override
    public void imprimir() {
       Logger.getLogger(IDespedida.class.getName()).log(Level.INFO, "Adios mundo....");
    } 
}
