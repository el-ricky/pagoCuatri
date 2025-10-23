package com.example.pagocuatri.Presentador

import com.example.pagocuatri.Contrato.ContratoCuatri
import com.example.pagocuatri.Modelo.CuatriModelo

class CuatriPresentador (private val vista: ContratoCuatri.vista): ContratoCuatri.presentador
{
    private val modelo: ContratoCuatri.modelo = CuatriModelo()

    override fun pagoCuatri(promedio: Float)
    {
        if(modelo.validaProm(promedio))
        {
            val p = modelo.pagoCuatri(promedio);
            vista.showPago(p.toFloat());
        }
        else
        {
            vista.showError("El promeio no es valido");
        }
    }

}