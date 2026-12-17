public class House
{
    //create 4 instance variables (one String, one boolean, two integers)
    private String address;
    private boolean forSale;
    private int bedrooms;
    private int sqft;
    //create a default constructor
    
    public House(String houseNum, boolean isForSale, int numBedroom, int area) {
        address=houseNum;
        forSale=isForSale;
        bedrooms=numBedroom;
        sqft=area;
    }
    
    //create a constructor
    
    public House() {}
    
    //create 4 accessors/"Getters"
    
    public String giveAddress() {
        return(address);
    }
    
    public int giveSqft() {
        return(sqft);
    }
    
    public boolean giveStatus() {
        return(forSale);
    }
    
    public int giveBedCount() {
        return(bedrooms);
    }
    
    //create 4 mutators/"Setters"
    
    public void sqftEdit(int temp) {
        sqft=temp;
    }
    
    public void adressEdit(String temp) {
        address=temp;
    }
    
    public void bedCountEdit(int temp) {
        bedrooms=temp;
    }
    
    public void statusEdit(boolean temp) {
        forSale=temp;
    }

    //create a toString method
    
    public String toString() {
        if (forSale) {return("The house at "+address+" is for sale. It has "+bedrooms+" bedrooms, and an area of "+sqft+" square feet.");}
        return("The house at "+address+" is not for sale");
    }

    //create a .equals method
    
    public boolean isEqual(House passed) {
        return this.equals(passed);
    }

    public int printShowingSchedule(int startHour, int endHour, int showingMinutes) {
        int max=0;
        String temp;
        String temp2;
        String list="";
        int x=0;
        int y=0;
        for (double i=startHour; i<endHour; i+=((double)showingMinutes/60)) {
            temp="";
            temp2="";
            y=0;
            if (!((i-(int)i)>=0.10)) {
                temp="0";
            }
            if (((int)(60*(i-(int)i))>=60)) {
                x++;
                y++;
            }
            max++;
            list+=max+". Start time: "+((int)i+x)+":"+temp+(int)(60*(i-(int)i));
            temp="";
            if (!(((i-(int)i)+((double)showingMinutes/60))>=0.10)) {
                temp="0";
            }
            if (((int)(60*((i-(int)i)+((double)showingMinutes/60)))>=60)) {
                x++;
                y++;
                temp2="0";
            }
            list+="   End time: "+((int)i+x)+":"+temp+((int)(60*((i-(int)i)+((double)showingMinutes/60)))-(y*60))+temp2+"\n";
        }
        System.out.println(list);
        return max;
    }
    
    /*create a method that prints the showing schedule
    * by asking the user for a showing start time, showing
    * end time, and how long each showing will last. Return the
    * number of possible showings during that time frame.
    */
}