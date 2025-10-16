import java.util.Stack;
import java.io.FileNotFoundException;
import java.util.EmptyStackException;
import java.util.Scanner;
import java.util.PriorityQueue;
import java.io.File;
import java.io.FileNotFoundException;

public class Test {
    public static void main(String[] args){
        Stack<Integer> postfixStack = new Stack<>();
        Scanner keyboard = new Scanner(System.in);
        boolean active = true;
        while(active){
            System.out.println("Input a postfix expression");
            String expression = keyboard.nextLine();
            String[] tokens = expression.split(" ");
            try{
                for(String token:tokens){
                    if(token.matches("\\d{1,}")){ //if it is a number
                        postfixStack.push(Integer.parseInt(token));
                    }
                    else{
                        int op1 = postfixStack.pop();
                        int op2 = postfixStack.pop();
                        switch(token){
                            case "+":
                                postfixStack.push(op2+op1);
                                break;
                            case "-":
                                postfixStack.push(op2-op1);
                                break;
                            case "*":
                                postfixStack.push(op2*op1);
                                break;
                            case "/":
                                postfixStack.push(op2/op1);
                                break;
                            default:
                                System.out.println("Invalid operator");
                        }
                    }
                }
                int result = postfixStack.pop();
                
                if(postfixStack.isEmpty()){
                    System.out.println("Result = "+result);
                }
                else{
                    System.out.println("Malformed postfix expression");
                }
            }catch(EmptyStackException e){
                System.out.println("Malformed postfix expression");
            }
            System.out.println("Do you want to evaluate another postfix expression? (yes/no): ");
            if(!keyboard.nextLine().equals("yes")){
                active = false;
            }
        }


        //Part 2

        PriorityQueue<PrintRequest> printingQueue = new PriorityQueue<>(); //uses natural order
        try{
            Scanner read = new Scanner(new File("requests.txt"));
            while(read.hasNext()){
                int id = read.nextInt();
                String group = read.next();
                long size = read.nextLong();
                PrintRequest pr = new PrintRequest(id, group, size);
                printingQueue.offer(pr);
            }
            read.close();
        }catch(FileNotFoundException e){
            System.out.println("File not found");
        }


        //printer processing the requests
        long speed = 10_000;
        while(!printingQueue.isEmpty()){
            PrintRequest pr = printingQueue.poll();
            //calculate time to print
            long time = pr.getSize() / speed;
            long days = time / (24 * 3600);
            time %= (24 * 3600);
            long hours = time / 3600;
            time %= 3600;
            long minutes = time / 60;
            long seconds = time % 60;
            String timef = String.format("%02d:%02d:%02d:%02d", days, hours, minutes, seconds);
            
            //format size
            String sizeForm;
            if (pr.getSize() >= 1_000_000_000) {
                sizeForm = String.format("%.1fGB", pr.getSize() / 1_000_000_000.0);
            } else if (pr.getSize() >= 1_000_000) {
                sizeForm = String.format("%.1fMB", pr.getSize() / 1_000_000.0);
            } else if (pr.getSize() >= 1_000) {
                sizeForm = String.format("%.1fKB", pr.getSize() / 1_000.0);
            } else {
                sizeForm = pr.getSize() + "B";
            }

            
            System.out.printf("%-10d\t%s\t%s\t%s\n",pr.getID(),pr.getGroup(),sizeForm,timef);

        }


    }
}

