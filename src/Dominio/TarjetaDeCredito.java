package Dominio;

public class TarjetaDeCredito
{
    private Titular titular;
    private EntidadFinanciera entidadFinanciera;
    private String nombreBanco;
    private String numeroTarjeta;
    private Double saldo;

    public EntidadFinanciera getEntidadFinanciera() { return entidadFinanciera; }
    public String getNombreBanco() { return nombreBanco; }
    public String getNumeroTarjeta() { return numeroTarjeta; }
    public Double getSaldo() { return this.saldo; }
    
    public Boolean tieneSaldo(Double saldo)
    {
        if (this.saldo >= saldo)
            return true;

        return false;
    }

    public void descontar(Double saldo)
    {
        this.saldo -= saldo;
    }

    public String nombreCompletoTitular()
    {
        return this.titular.getNombre() + " " + this.titular.getApellido();
    }

    public TarjetaDeCredito(Titular titular, EntidadFinanciera entidadFinanciera, String nombreBanco, String numeroTarjeta, Double saldo)
    {
        this.titular = titular;
        this.entidadFinanciera = entidadFinanciera;
        this.nombreBanco = nombreBanco;
        this.numeroTarjeta = numeroTarjeta;
        this.saldo = saldo;
    }
}
