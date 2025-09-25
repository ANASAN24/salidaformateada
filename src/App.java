import coloresAnsi.coloresansi;

public class App {

    public static void main(String[] args) throws Exception {

        System.out.printf(coloresansi.BLUE_BACKGROUND +"%-30s%-30s%-30s%30s%n", "", "", "", "" + coloresansi.RESET);
        System.out.println("");
        System.out.println("");
        System.out.println(coloresansi.BLACK_BOLD + "Rojo Polo Paella Inc." + coloresansi.RESET);
        System.out.println("");
        System.out.println("Carretera Muelle 38");
        System.out.println("37531 Ávila, Ávila");
        System.out.println("");
        System.out.println("");
        System.out.printf(coloresansi.BLACK_BOLD + "%-30s%-30s%-30s%30s%n", "FACTURAR A", "ENVIAR A", "Nº DE FACTURA", coloresansi.BLACK_BOLD + "ES-001" + coloresansi.RESET);
                System.out.printf("%-30s%-30s%-30s%30s%n", "Leda Villareal", "Leda Villareal", "FECHA","29.01.2019" );
                System.out.printf("%-30s%-30s%-30s%30s%n", "Virgen Blanca 63", "Cercas Bajas 68", "Nº DE PEDIDO", "1730/2019" );
                System.out.printf("%-30s%-30s%-30s%30s%n", "08759 Burgos, Burgos", "47300 Cádiz, Cádiz", "FECHA", "29.01.2019" );
                System.out.printf("%-30s%-30s%-30s%n", "", "", "VENCIMIENTO" );
                System.out.println("────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
                System.out.printf("%-30s%-30s%-30s%30s%n", "Total Factura", "", "", "199,65$");
                System.out.println("────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
                System.out.printf("%-10s%-40s%20s%50s%n", "CANT.", "DESCRIPCIÓN", "PRECIO UNITARIO", "IMPORTE" );
                System.out.printf("%-10s%-40s%20s%50s%n", "1", "Talla pequeña traje de luces en rojo", "100,00", "100,00" );
                System.out.printf("%-10s%-40s%20s%50s%n", "2", "Mui grande churrolito", "25,00", "50,00" );
                System.out.printf("%-10s%-40s%20s%50s%n", "3", "Equipaje de Fútbol", "5,00", "15,00" );
                System.out.println("");
                System.out.printf("%-10s%-50s%-40s%20s%n", "", "", "Subtotal", "165,00" );
                System.out.printf("%-10s%-50s%-40s%20s%n", "", "", "IVA 21.0%", "34,65" );
            }
        
    //         public static String pintarNegro(String texto){
    //            String nuevo = BLACK_BOLD + texto + RESET;
    //     return  nuevo;
    // }
}
