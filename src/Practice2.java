public class Practice2 {
    public static void main(String[] args){

        String fname="Ashi";
        String lname="Sharma";

        System.out.println(fname +""+lname);

        System.out.println(fname.toLowerCase()+lname.toUpperCase());

        System.out.println(fname.concat("Varshey"));

        System.out.println("Length of the string:- "+fname.length());


        for(int i=fname.length()-1;i>=0;i--)
        {
            System.out.println(fname.charAt(i));
        }
    }
}
