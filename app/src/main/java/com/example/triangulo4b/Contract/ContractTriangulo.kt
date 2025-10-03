package com.example.triangulo4b.Contract

interface ContractTriangulo {
    interface modeloTriangulo
    {
        fun area(l1: Float,  l2: Float,l3:Float): Float;
        fun perimetro(l1: Float,  l2: Float,l3:Float): Float;
        fun tipo(l1: Float,  l2: Float,l3:Float): String;
        fun validaTriangulo(l1: Float, l2: Float, l3: Float): Boolean;

    }
    interface vistaTriangulo
    {
        fun ShowArea(area: Float);
        fun ShowPerimetro(perimetro: Float);
        fun ShowTipo(tipo: String);
        fun ShowError(msg: String);
    }
    interface presenterTriangulo
    {
        fun area(l1: Float, l2: Float, l3: Float);
        fun perimetro(l1: Float, l2: Float, l3: Float);
        fun tipo(l1: Float,l2: Float, l3: Float);
    }

}