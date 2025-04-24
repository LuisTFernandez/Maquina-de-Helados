/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mh.biz;

import com.mh.dao.*;
import com.mh.exceptions.*;
import com.mh.utils.Utils;
import java.util.ArrayList;

/**
 *
 * @author enriquenogal
 */
public class MaquinaHelados {

    private double monedero = 0.00;
    private double ingresos = 0;

    public MaquinaHelados() {
    }

    public Helado pedirHelado(String posicion) throws NotValidPositionException, QuantityExceededException, NotEnoughMoneyException, Exception {
        Helado h = null;
        Venta v = null;
        try (VentasDAOImpl vimpl = new VentasDAOImpl(); HeladoDAOImpl himpl = new HeladoDAOImpl();) {
            h = himpl.getHeladoByPosicion(posicion);
            if (h == null) {
                throw new NotValidPositionException();
            } else if (h.getCantidad() <= 0) {
                throw new QuantityExceededException();
            } else if (h.getPrecio() > this.monedero) {
                throw new NotEnoughMoneyException();
            } else {
                h.setCantidad(h.getCantidad() - 1);
                this.setMonedero(this.getMonedero() - h.getPrecio());
                this.setIngresos(this.getIngresos() + h.getPrecio());
                v = new Venta(h.getPosicion(), h.getNombre(), h.getPrecio(), h.getTipo(), 1);
                himpl.updateHeladoByPosicion(h);
                vimpl.insertVenta(v);
            }
        } catch (Exception e) {
            throw e;
        }
        return h;

    }

    public String toString() {
        String s = "";
        ArrayList<Helado> al;

        try (HeladoDAOImpl himpl = new HeladoDAOImpl();) {
            al = (ArrayList<Helado>) himpl.getTodosHelados();
            for (Helado helado : al) {
                s += helado + "\n";
            }
        } catch (Exception ex) {
            return "";
        }
        return s;
    }

    public ArrayList<Helado> getTodosHelados() throws Exception {
        ArrayList<Helado> ah = new ArrayList<Helado>();
        Helado h = null;
        try (HeladoDAOImpl himpl = new HeladoDAOImpl()){
            ah = (ArrayList<Helado>) himpl.getTodosHelados();
        } catch (Exception e){
            throw e;
        }
        return ah;
    }

    public ArrayList<Venta> getTodasVentas() throws Exception {
        ArrayList<Venta> av = new ArrayList<Venta>();
        Venta v = null;
        try (VentasDAOImpl vimpl = new VentasDAOImpl();) {
            av = (ArrayList<Venta>) vimpl.getTodasVentas();
        } catch (Exception e) {
            throw e;
        }
        return av;
    }

    public double getMonedero() {
        return monedero;
    }

    public double getIngresos() {
        return ingresos;
    }

    public void setMonedero(double monedero) {
        this.monedero = Utils.redondeoDosDecimales(monedero);
    }

    public void setIngresos(double ingresos) {
        this.ingresos = Utils.redondeoDosDecimales(ingresos);
    }

}
