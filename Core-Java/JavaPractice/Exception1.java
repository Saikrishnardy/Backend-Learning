


import java.io.*;
/**
 * Exception1
 */
public class Exception1 {
    static void readName() throws IOException {
    // your code
    try(BufferedReader br=new BufferedReader(new InputStreamReader(System.in))){
       System.out.println("Enter your name:");
       System.out.println(Thread.currentThread().getName());
        String name=br.readLine();
        System.out.println("hello, "+name);
    }
}
    public static void main(String[] args) {
        try{
        System.in.close();
            readName();
        }
        catch(IOException e){
            System.out.println("Input Error"+e.getMessage());
        }
    }
}