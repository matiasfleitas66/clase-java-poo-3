public class App
{
    public static void main(String[] args) throws Exception
    {
        // System.out.println("Hello, World!");

        var posnet = new Dominio.Posnet();

        var carlos = new Dominio.Titular("22394120", "Carlos", "Gutierrez", "11 1234-5678", "carlos@mail.com");
        var tarjetaCarlos = new Dominio.TarjetaDeCredito(carlos, Dominio.EntidadFinanciera.VISA, "Banco Provincia", "98765432", 15000.0);

        System.out.println("Tarjeta de Carlos: ");
        System.out.println("Saldo: " + tarjetaCarlos.getSaldo());
        
        var pagoTicketCarlos = posnet.efectuarPago(tarjetaCarlos, 10000.0, 5);

        System.out.println("Ticket: ");
        System.out.println("- Nombre Completo: " + pagoTicketCarlos.getNombreCompleto());
        System.out.println("- Monto Total: " + pagoTicketCarlos.getMontoTotal());
        System.out.println("- Monto Cuota: " + pagoTicketCarlos.getMontoCuota());

        System.out.println("Tarjeta de Carlos: ");
        System.out.println("Saldo: " + tarjetaCarlos.getSaldo());
    }
}
