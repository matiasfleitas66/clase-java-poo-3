package Dominio;

public class Ticket
{
    private String nombreCompleto;
    private Double montoTotal;
    private Double montoCuota;
    
    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombre) { this.nombreCompleto = nombre; }
    public Double getMontoTotal() { return montoTotal; }
    public void setMontoTotal(Double montoTotal) { this.montoTotal = montoTotal; }
    public Double getMontoCuota() { return montoCuota; }
    public void setMontoCuota(Double montoCuota) { this.montoCuota = montoCuota; }

    public Ticket(String nombreCompleto, Double montoTotal, Double montoCuota)
    {
        this.nombreCompleto = nombreCompleto;
        this.montoTotal = montoTotal;
        this.montoCuota = montoCuota;
    }
}
