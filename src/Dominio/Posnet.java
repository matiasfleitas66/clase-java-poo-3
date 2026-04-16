package Dominio;

public class Posnet
{
    public final Double RECARGO_CUOTA = 0.03;
    public final Integer MIN_CUOTAS = 1;
    public final Integer MAX_CUOTAS = 6;

    public Ticket efectuarPago(TarjetaDeCredito tarjeta, Double cantidad, Integer cuotas)
    {
        if (cantidad <= 0)
            return null;

        if (tarjeta == null)
            return null;

        if (cuotas <= 0)
            return null;

        if (cuotas < this.MIN_CUOTAS)
            cuotas = this.MIN_CUOTAS;
        else if (cuotas > this.MAX_CUOTAS)
            cuotas = this.MAX_CUOTAS;

        if (cuotas > 1)
            cantidad *= cuotas * this.RECARGO_CUOTA;

        if (!tarjeta.tieneSaldo(cantidad))
            return null;
        
        Ticket resultado = new Ticket(tarjeta.nombreCompletoTitular(), cantidad, cantidad / cuotas);
        
        tarjeta.descontar(cantidad);

        return resultado;
    }
}
