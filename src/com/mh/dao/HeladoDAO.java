package com.mh.dao;

import com.mh.biz.Helado;
import java.util.ArrayList;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author tarde
 */
public interface HeladoDAO {
    //Consultas
    public ArrayList<Helado> getTodosHelados() throws Exception;
    public Helado getHeladoByPosicion(String posicion) throws Exception;
    //Modificaciones
    public int updateHeladoByPosicion(Helado h) throws Exception;
}
