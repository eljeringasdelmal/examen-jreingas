//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.ArrayList;
import  java.util.Arrays;
public class Main {
    public static void main(String[] args) {
        Utils utils = new Utils(); // Crea una instancia de Utils con estructuras vacías.

        //ordenes
        Order orden1 = new Order(1,"URGENT","Pago en linea");
        Order orden2 = new Order(2,"STANDARD","Pedido de shein");
        Order orden3 = new Order(3,"URGENT","Pago de merdadopago");
        Order orden4 = new Order(4,"STANDARD","Pedido de avon");
        Order orden5 = new Order(5,"URGENT","Pago de nomina");
        Order orden6 = new Order(6,"STANDARD","Pago de la tanda");

        //pasamos parametros a las listas
        utils.orders.addAll(Arrays.asList(orden1,orden2,orden3,orden4,orden5,orden6));

        //imprimir lista original
        utils.printHistory();

        //clasifica las colas
        utils.classifyRec(utils.orders,0, utils.urgentQ, utils.standardQ);

        //imprimir las urgentes y las estandar
        utils.attendUrgentthenStandard();

        //imprimir historial
        utils.printHistory();


    }
}