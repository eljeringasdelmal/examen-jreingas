public class Order {
    //Elementos privados
    private int id;
    private String type;
    private String desc;

    //Constructor
    public Order(int id,String type, String desc){
        this.id = id;
        this.type = type;
        this.desc=desc;
    }
     // Getter para obtener la información de los atributos
    public int getId() {
        return id;
    }

    public String getType() {
        return type;
    }

    public String getDesc() {
        return desc;
    }

    //Sobrescribir toString()
    @Override
    public String toString(){
        String  mostrarInfo= "id= "+this.id+" type ="+this.type+ " desc ="+this.desc;
        return mostrarInfo;
    }
}
