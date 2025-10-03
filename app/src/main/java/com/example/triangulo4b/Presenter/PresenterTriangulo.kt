package com.example.triangulo4b.Presenter

import com.example.triangulo4b.Contract.ContractTriangulo
import com.example.triangulo4b.Modelos.ModeloTriangulo

class PresenterTriangulo(private val vista: ContractTriangulo.vistaTriangulo): ContractTriangulo.presenterTriangulo {
    private val modelo: ContractTriangulo.modeloTriangulo = ModeloTriangulo()

    override fun area(l1: Float, l2: Float, l3: Float) {
        if(modelo.validaTriangulo(l1,l2,l3) == true)
        {
            val a = modelo.area(l1,l2,l3);
            vista.ShowArea(a);
        }
        else
        {
            vista.ShowError("Datos no validos");
        }

    }

    override fun perimetro(l1: Float, l2: Float, l3: Float) {
       if(modelo.validaTriangulo(l1,l2,l3))
       {
           val p = modelo.perimetro(l1,l2,l3);
           vista.ShowPerimetro(p);
       }
        else
       {
           vista.ShowError("Datos no validos")
       }
    }

    override fun tipo(l1: Float, l2: Float, l3: Float) {
        if(modelo.validaTriangulo(l1,l2,l3) == true)
        {
            val t = modelo.tipo(l1,l2,l3);
            vista.ShowTipo(t);
        }
        else
        {
            vista.ShowError("Datos no validos");
        }
    }
}