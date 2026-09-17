/*Contributor 2020/08/28 complex ifs 2 (rangers in questions)
Eg: write code to calculate the discount recived when buying at a shop
if the customer spends more than R300 then they get a 10% discount 
If they spend between R100 and R300 , they get a 5% discount, otherwise they ger
no discount. The program must display the amount owed.

I: spends 300;100
P:discount
O:owed 

between 100 to 300                                                  inclusive    
set builder notation
100< spent< 300 
JAVA DOES NOT UNDERSTAND SSET BUILDER NOTATION
1. write out range in set builder notation
2.split builder notation into its 2 part

100< spent
spent < 300
3. swap around the parts so that the variable is first

spent  >  100
spent < 300

4. decide on the joining word - and
Java symbol that you use for And is && (above 8)
Java symbol that you use for an Or is | (above enter)

5. put each part in its own brakets () and put in the joining symbols betwee
each part.

(spent>100) && (spent < 300)






 */
package complicatedif2;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class Complicatedif2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        String spentStr ="";
        double spent = 0.0;
        double disc = 0.0;
        double fin = 0.0;
        
        spentStr = JOptionPane.showInputDialog("please enter total amount spent");
        spent = Double.parseDouble(spentStr);
        // nested if 
        if((spent>=100) && (spent <= 300))
        {
        disc =  spent*5/100; 
        }else{
        if(spent > 300)
        {
            disc = spent * 10/100;
        }else{
            disc = 0;
        }
        }
        
        fin = spent - disc;
 System.out.println("The discount is R" +disc );
    System.out.println("Total owed R" + fin);
        
 
        
        
        
        
        
        
        
        
    }
    
}
