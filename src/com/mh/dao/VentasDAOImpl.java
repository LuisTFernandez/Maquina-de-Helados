/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mh.dao;

import com.mh.biz.Venta;
import com.mh.utils.Configuration;

import java.sql.*;
import java.util.ArrayList;

public class VentasDAOImpl implements VentasDAO, AutoCloseable {

    static {
        try {
            Class.forName(Configuration.DRIVER);
        } catch (ClassNotFoundException cn) {
            cn.printStackTrace();
            System.exit(1);
        }
    }

    Connection con = null;

    public VentasDAOImpl() throws SQLException {
        try {
            con = DriverManager.getConnection(Configuration.URL);
        } catch (SQLException ex) {
            throw ex;
        }
    }

    @Override
    public boolean insertVenta(Venta v) throws Exception {
        boolean correcto = false;

        String sql = "insert into venta values(DATETIME('now'),?,?,?,?,?);";

        try (PreparedStatement stm = con.prepareStatement(sql);) {

            stm.setString(1, v.getPosicion());
            stm.setString(2, v.getNombre());
            stm.setDouble(3, v.getPrecio());
            stm.setString(4, v.getTipo());
            stm.setInt(5, v.getCantidad());
            stm.executeUpdate();

        } catch (SQLException e) {
            throw e;
        }

        return correcto = true;

    }
    
    public ArrayList<Venta> getTodasVentas() throws Exception {
        
        ArrayList<Venta> al = new ArrayList<Venta>();
        String fechaHora;
        String posicion;
        String nombre;
        double precio;
        String tipo;
        int cantidad;
        
        String sql = "SELECT fecha_hora, posicion, nombre, tipo, precio, cantidad FROM venta order by fecha_hora DESC";
        
        try (Connection con = DriverManager.getConnection(Configuration.URL); PreparedStatement sentencia = con.prepareStatement(sql); ResultSet resul = sentencia.executeQuery();) {
            while (resul.next()) {
                fechaHora = resul.getString("fecha_hora");
                posicion = resul.getString("posicion");
                nombre = resul.getString("nombre");
                tipo = resul.getString("tipo");
                precio = resul.getDouble("precio");
                cantidad = resul.getInt("cantidad");
                al.add(new Venta(fechaHora, posicion, nombre, precio, tipo, cantidad));
            }
        } catch (SQLException e) {
            throw e;
        }
        return al;
    }

    @Override
    public void close() throws Exception {
        con.close();
    }

}
