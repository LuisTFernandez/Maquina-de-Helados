/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mh.dao;

import java.sql.*;
import com.mh.biz.Helado;
import com.mh.utils.Configuration;
import java.util.ArrayList;

public class HeladoDAOImpl implements HeladoDAO, AutoCloseable {
    
    static {
        try {
            Class.forName(Configuration.DRIVER);
        } catch (ClassNotFoundException cn) {
            cn.printStackTrace();
            System.exit(1);
        }
    }
    
    Connection con = null;
    
    public HeladoDAOImpl() throws Exception {
        try {
            con = DriverManager.getConnection(Configuration.URL);
        } catch (Exception e) {
            throw e;
        }
    }
    
    @Override
    public ArrayList<Helado> getTodosHelados() throws Exception {
        
        ArrayList<Helado> al = new ArrayList<Helado>();
        String posicion;
        String nombre;
        double precio;
        String tipo;
        int cantidad;
        
        String sql = "SELECT posicion, nombre, tipo, precio, cantidad FROM helado";
        
        try (Connection con = DriverManager.getConnection(Configuration.URL); PreparedStatement sentencia = con.prepareStatement(sql); ResultSet resul = sentencia.executeQuery();) {
            while (resul.next()) {
                posicion = resul.getString("posicion");
                nombre = resul.getString("nombre");
                tipo = resul.getString("tipo");
                precio = resul.getDouble("precio");
                cantidad = resul.getInt("cantidad");
                al.add(new Helado(posicion, nombre, precio, tipo, cantidad));
            }
        } catch (SQLException e) {
            throw e;
        }
        return al;
    }
    
    public Helado getHeladoByPosicion(String posicion) throws Exception {
        Helado h = null;
        String nombre;
        double precio;
        String tipo;
        int cantidad;
        
        String sql = "SELECT nombre, tipo, precio, cantidad FROM helado WHERE posicion = ?";
        ResultSet resul = null;
        try (PreparedStatement sentencia = con.prepareStatement(sql);) {
            sentencia.setString(1, posicion);
            resul = sentencia.executeQuery();
            if (resul.next()) {
                nombre = resul.getString("nombre");
                tipo = resul.getString("tipo");
                precio = resul.getDouble("precio");
                cantidad = resul.getInt("cantidad");
                h = new Helado(posicion, nombre, precio, tipo, cantidad);
            }
        } catch (SQLException e) {
            throw e;
        } finally {
            if (resul != null) {
                resul.close();
            }
        }
        
        return h;
    }
    
    @Override
    public int updateHeladoByPosicion(Helado h) throws Exception {
        int r = 0;
        String sql = "UPDATE helado "
                + " SET nombre = ?,"
                + " precio = ?,"
                + " tipo = ?,"
                + " cantidad = ? "
                + " WHERE posicion = ?";
        try (PreparedStatement pstm = con.prepareStatement(sql);) {
            pstm.setString(1, h.getNombre());
            pstm.setDouble(2, h.getPrecio());
            pstm.setString(3, h.getTipo());
            pstm.setInt(4, h.getCantidad());
            pstm.setString(5, h.getPosicion());
            r = pstm.executeUpdate();
        } catch (SQLException e) {
            throw e;
        }
        return r;
    }
    
    @Override
    public void close() throws Exception {
        con.close();
    }
    
}
