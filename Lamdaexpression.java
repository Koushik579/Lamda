
package lamdaexpression;

import java.util.*;

public class Lamdaexpression {
    public static void main(String[] args) {
      menu obj = () ->
      {
        List<items> li = new ArrayList<>();
        li.add(new items("Biriyani",190));
        li.add(new items("Chicken Chap",80));
        li.add(new items("Veg Noodels",150));
        li.add(new items("Chicken Noodels",160));
        li.add(new items("Mixed noodels",180));
        li.add(new items("Steam Momo",100));
        li.add(new items("Fried Momo",110));
        li.add(new items("Pizza",350));
        
        System.out.println("     Menu");
        
        for(items e : li)
        {
            System.out.println(e.food +"     \u20B9"+e.price );
        }
        
      };
      obj.showmenu();
    }
    
}
interface menu
{
    void showmenu();
}

class items
{
    String food;
    int price;
    public items(String food, int price)
    {
        this.food = food;
        this.price = price;
    }
}