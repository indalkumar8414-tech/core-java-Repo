public class LearningIf {
    public static void main(String[] args) {
        boolean isMale = false;
        String name = "Annu";
        if(isMale) {
            System.out.println("Mr. "+name);
        }
        else {
            System.out.println("Ms. "+name);
        }

        boolean isSeniorCitizen = false;
        boolean isAnAdult = false;

        if (isSeniorCitizen) {
            System.out.println("Welcome Senior citizen");
        }
        else if (isAnAdult) {
            System.out.println("Welcome Adult ");
        }
        else {
            System.out.println("Welcome child");
        }
    }
}
