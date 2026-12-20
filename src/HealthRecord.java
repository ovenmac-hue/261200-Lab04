//นายธรรศ เตชะทัศนสุนทร 680610757
public class HealthRecord {
    private int height;  // person's height in centimeters

    private static int counter = 0;      // count number of objects
    private static double averageHeight; // track average height

    // Constants (static final)
    private static final int MIN_PERMITTED_HEIGHT = 30;
    private static final int MAX_PERMITTED_HEIGHT = 275;
    private static final int DEFAULT_HEIGHT = 165;

    private static int tallestHeight = MIN_PERMITTED_HEIGHT; //this is for bar limit for the shortest tall
    private static int shortestHeight = MAX_PERMITTED_HEIGHT; //this is for bar limit for the heightest tall

    public HealthRecord(int height){
        this.setHeight(height);
    }  //this is for set personal height data

    public  int getHeight(){
        return height;
    }
    // this is for print set information
    public void setHeight(int height){
        if (MIN_PERMITTED_HEIGHT <= height && height <= MAX_PERMITTED_HEIGHT){
            this.height = height;
        }
        else{
            this.height = DEFAULT_HEIGHT;
        }

        if (this.height > tallestHeight){
            tallestHeight = this.height;
        }
        if (this.height < shortestHeight){
            shortestHeight = this.height;
        }

        //this is average height function
        if (counter == 0){
            averageHeight = this.height;
            counter++;
        } else if (counter > 0){
            averageHeight = (averageHeight*counter + this.height)/(counter+1);
            counter++;
        }
    }

    //this is for print tallest, shortest and average height information
    public static int getTallestHeight(){
        return tallestHeight;
    }

    public static int getShortestHeight() {
        return shortestHeight;
    }

    public static double getAverageHeight() {
        return averageHeight;
    }

    //this is for print only personal height
    public String getDetails() {
        return "Height (cm): " + getHeight();
    }

    //this is for print about statistic height information
    public static String getClassDetails() {
        return "The tallest height (cm): " + getTallestHeight() + "\n" +
                "The shortest height (cm): " + getShortestHeight()+ "\n" +
                "The average height (cm): " + getAverageHeight();
    }


}
