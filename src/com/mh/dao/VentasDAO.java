/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mh.dao;

import com.mh.biz.Venta;
import java.util.ArrayList;

/**
 *
 * @author tarde
 */
public interface VentasDAO {
    public boolean insertVenta(Venta v) throws Exception;
    public ArrayList<Venta> getTodasVentas() throws Exception ;
}
