package com.example.pagocuatri.Contrato

interface ContratoCuatri
{
    interface modelo
    {
        fun pagoCuatri(promedio:Float ): Double;
        fun validaProm(prom:Float):Boolean;
    }

    interface vista
    {
        fun showPago(pago:Float);
        fun showError(msg:String);
    }

    interface presentador
    {

        fun pagoCuatri(promedio:Float);

    }

}