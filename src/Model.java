public class Model {
    /*
    The previous number will store the number entered before a function is selected.
    The current number will store the number being entered.
    The current function will store the selected function (+, -, *, /).
    */
    
    private String currentNumber = "";
    private String currentFunction = "";
    private double previousNumber = 0;

    public Model() { }
    
    // Check if current number already has a decimal point
    public boolean hasDecimalPoint(){
        return currentNumber.contains(".");
    }

    // Add a digit or decimal point to the current number
    // only one decimal point is allowed
    public String addToCurrentNumber(String digit){
        return "";
    }

    // store the function to be used in calculation
    // this should also store the current number as previous number and reset current number
    public void setFunction(String function) {

    }


    // Toggle the sign of the current number
    public void changeSign(){

    }
    
    // Get the current number as a string
    public String getCurrentNumber() {
        return "";
    }
    
    // Calculate the result based on the previous number, current number, and selected function
    public double calculateResult() {
        
        return 0.00;
    }
}
