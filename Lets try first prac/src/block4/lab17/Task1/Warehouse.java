package block4.lab17.Task1;

public class Warehouse {
    Product head;

    public Warehouse(){
        head = null;
    }

    public void create(){
        head = null;
    }

    public void add(Product prod){
        prod.next = null;

        if(isEmpty()){
            head = prod;
            return;
        }

        Product current = head;

        while (current.next != null){
            current = current.next;
        }

        current.next = prod;
    }

    public void remove(int index){
        if (isEmpty() || index < 1){
            System.out.println("Invalid product number");
            return;
        }

        if (index == 1){
            head = head.next;
            return;
        }

        Product current = head;

        for (int i = 1; i < index-1; i++){
            if(current.next == null){
                System.out.println("Invalid product number");
                return;
            }
            current.next = current;
        }

        if (current.next == null){
            System.out.println("Invalid product number");
            return;
        }

        current.next = current.next.next;
    }

    public void print(){
        if(isEmpty()){
            System.out.println("Warehouse is empty");
            return;
        }

        Product current = head;
        int i = 1;

        while (current != null){
            System.out.println("Product №" + i);
            current.print();
            current = current.next;
            i++;
        }
    }

    public void clear(){
        head = null;
    }

    public boolean isEmpty(){
        return head == null;
    }
}
