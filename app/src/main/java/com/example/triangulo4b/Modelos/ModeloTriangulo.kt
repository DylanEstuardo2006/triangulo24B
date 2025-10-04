package com.example.triangulo4b.Modelos

import com.example.triangulo4b.Contract.ContractTriangulo
import kotlin.math.sqrt

class ModeloTriangulo: ContractTriangulo.modeloTriangulo {
    override fun area(l1: Float, l2: Float, l3: Float): Float {
        val s = (l1 + l2 + l3) / 2;
        val  resultado = sqrt(s*(s-l1) * (s-l2) * (s-l3) );
        return resultado;
    }

    override fun perimetro(l1: Float, l2: Float, l3: Float): Float {

        val resultado = l1 + l2 + l3;
        return resultado
    }

    override fun tipo(l1: Float, l2: Float, l3: Float): String {
        var tipo = "";
        if (l1 == l2 && l2 == l3) {
            return "El triangulo es equilatero";
        } else if (l1 != l2 && l2 != l3 && l3 != l1)
        {
            return  "El triangulo es escaleno ";
        } else
        {
            return "El triangulo es isoceles";

        }

    }

    override fun validaTriangulo(l1: Float,l2: Float, l3: Float): Boolean {
        return(l1 + l2 > l3 && l3 + l2 > l1 && l1 + l3> l2);

    }

}