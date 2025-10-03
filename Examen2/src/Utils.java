import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Stack;


public class Utils {
    List<Order> orders = new ArrayList<>();
    Queue<Order> urgentQ = new LinkedList<>();
    Queue<Order> standardQ = new LinkedList<>();
    Stack<Order> served = new Stack<>();
    private Order type;


    //Agregar ordenes
    public void addOrder(Order o){
        orders.add(o);
    }

    //Clasificar con recursividad
    public void classifyRec(List<Order> list, int idx,Queue<Order> urgentQ,Queue<Order>standardQ){
        if (idx == list.size()){
            return;
        }
        //Variable temporal
        Order current = list.get(idx);
        if ("URGENT".equals(current.getType())) {
            urgentQ.add(current);
        }else if ("STANDARD".equals(current.getType())){
            standardQ.add(current);
        }
        classifyRec(list,idx+1,urgentQ,standardQ);
    }//fin de la función recursivo

    //Lista original
    public void printOriginalList(){
        System.out.println("Lista Original");
        for(Order o :orders){
            System.out.printf("o");
        }
    }

    public void attendUrgentthenStandard(){
        //ordenes urgentes
        System.out.println("Ordenes urgentes");
        while (!urgentQ.isEmpty()){
            Order o = urgentQ.poll();
            System.out.println("Esta siendo atendido"+o);
            served.push(o);
        }

        //ordenes estandar
        System.out.println("ORdenes estandar");
        while(!standardQ.isEmpty()){
            Order o = standardQ.poll();
            System.out.println("Esta siendo atendido"+o);
            served.push(o);

        }
    }

    //Historial
    public void printHistory() {
        System.out.println("Historial de órdenes");
        for (Order o : served) System.out.println(o + ", ");
    }
}
