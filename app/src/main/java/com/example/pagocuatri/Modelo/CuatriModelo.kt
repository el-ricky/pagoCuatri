package com.example.pagocuatri.Modelo

import com.example.pagocuatri.Contrato.ContratoCuatri

class CuatriModelo: ContratoCuatri.modelo
{
    override fun pagoCuatri(promedio: Float): Double
    {
        var pagoFinal:Double
        val colegi=1500.0;

        if (promedio>9.5)
        {
            pagoFinal= colegi-(colegi*0.40)
        }
        else if (promedio>8.5)
        {
             pagoFinal=colegi-(colegi*0.20)
        }

        else
        {
            pagoFinal=colegi
        }
        return pagoFinal;

    }

    override fun validaProm(prom: Float): Boolean
    {
        return (prom>0);
    }
}