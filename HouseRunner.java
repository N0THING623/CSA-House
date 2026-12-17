// This is Mason Walker

public class HouseRunner
{
    public static void main(String[] args)
    {
        
        //create 3 house objects (one with default values)
        House base= new House();
        House house1= new House("123 house ln",true,3,1500);
        House house2= new House("23 street dr",false,2,900);
        House house3= new House("101 circle ct",true,5,2300);
        House house4= new House("101 circle ct",true,5,2300);
        //compare two houses to each other and print the result
        System.out.println(house2.isEqual(house3));
        System.out.println(house3.isEqual(house4));
        //print one of the houses' instance variables
        System.out.println("The square footage of house 3 is "+house3.giveSqft()+"\n");

        //change an instance variable for one of the houses
        house1.sqftEdit(1700);

        //print one of the houses' descriptions
        System.out.println(house1+"\n");
        base.printShowingSchedule(5,8,30);

    }
}

/* Question 1: Methods and Control Structures—
* Youll be asked to write program code to create objects
* of a class and call methods, and satisfy method specifications
* using expressions, conditional statements, and iterative statements.
*/

/* Question 2: Class Design— 
* Youll be asked to write program code to define
* a new type by creating a class and satisfy method
* specifications using expressions, conditional statements,
* and iterative statements. 
*/