public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Rojo Polo Paella Inc.");
        System.out.println("Carretera Muelle 38");
        System.out.println("37531 Ávila, Ávila");
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.printf("%-30s%-30s%-30s%30s%n", "FACTURAR A", "ENVIAR A", "Nº FACTURA", "ES-001");
        System.out.printf("%-30s%-30s%-30s%30s%n", "Leda Villareal", "Leda Villareal", "FECHA", "29.01.2019");
        System.out.printf("%-30s%-30s%-30s%30s%n", "Virgen Blanca 63", "Cercas Bajas 68", "Nº DE PEDIDO", "1730/2019");
        System.out.printf("%-30s%-30s%-30s%30s%n", "08759 Burgos, Burgos", "47300 Cádiz, Cádiz", "FECHA", "29.01.2019");
        System.out.printf("%-30s%-30s%-30s%30s%n", "", "", "VENCIMIENTO", "");
        System.out.println();
        System.out.println("─────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
        System.out.println();
        System.out.println();
        System.out.printf("%-30s%90s","Total factura", "199,65 €");
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println("─────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
        System.out.printf("%-30s%-30s%30s%30s%n", "CANT.", "DESCRIPCIÓN", "PRECIO", "IMPORTE");
        System.out.printf("%-30s%-30s%30s%30s%n", "", "", "UNITARIO", "");
        System.out.printf("%-30s%-30s%24s%30s%n", "1", "Talla pequeña traje de luces en rojo", "100,00", "100,00");
        System.out.printf("%-30s%-30s%30s%30s%n", "2", "Mui grande churralito", "25,00", "50,00");
        System.out.printf("%-30s%-30s%30s%30s%n", "3", "Equipaje de fútbol", "5,00", "15,00");
        System.out.printf("%-30s%-30s%30s%30s%n", "", "", "Subtotal", "165,00");
        System.out.printf("%-30s%-30s%30s%30s%n", "", "", "IVA 21.0%", "34,65");
                
    }
}
