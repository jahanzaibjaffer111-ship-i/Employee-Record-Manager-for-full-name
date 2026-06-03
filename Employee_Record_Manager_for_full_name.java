import java.io.FileReader;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.io.FileWriter;
import java.util.concurrent.TimeUnit;

public class Employee_Record_Manager_for_full_name
{
    public static void main(String[] args)
    {
        String dash = "----------------------------------------------------------------------------------------------------------------------------------------";
        boolean timer=false;
        while(true)
        {
            try 
            {
                if(timer==true)
                {
                    TimeUnit.SECONDS.sleep(5);
                }
                FileReader reader = new FileReader("C:\\Users\\Welcome\\Desktop\\employ_info_2.txt");
                Scanner myfile = new Scanner(reader);
                HashMap <String,Integer> employ_info_2 = new HashMap<>();
                String ans;
                boolean condition;
                Scanner read = new Scanner(System.in);
                System.out.println("Hello");
                System.out.println("Welcome to Employ ID verification programme 2.0");

                //for reading and saving in hashmap
                while(myfile.hasNextLine())
                {
                    String s = myfile.nextLine();
                    String [] a=s.split("\t");
                    String name = a[0];
                    int no = Integer.parseInt(a[1]);
                    employ_info_2.put(name , no);
                }
                myfile.close();
                System.out.println();
                System.out.println("( Information read successfully )");

                //for performing functions
                while(true)
                {
                    condition = false;
                    System.out.println();
                    System.out.println("Select the operation you want to use.");
                    System.out.println("1)  add");
                    System.out.println("2)  remove");
                    System.out.println("3)  size");
                    System.out.println("4)  contain name");
                    System.out.println("5)  contain id");
                    System.out.println("6)  change id");
                    System.out.println("7)  list of name");
                    System.out.println("8)  list of id");
                    System.out.println("9)  info");
                    System.out.println("10) 'exit' to close the programme");
                    System.out.println();
                    System.out.println(dash);
                    System.out.print("Option: ");
                    ans = read.nextLine();
                    System.out.println(dash);
                    ans=ans.toLowerCase();
                    ans=ans.strip();
            
                    //1) adding
                    if(ans.equalsIgnoreCase("add") || ans.equalsIgnoreCase("1"))
                    {
                        condition = true;
                        while(true)
                        {       
                            System.out.println();
                            System.out.println("1) Type in the format: (first_name middle_name last_name id), ID must be smaller than 11 digits or type 'no' to stop.");
                            System.out.println();
                            System.out.print("Info = ");
                            String a = read.nextLine();
                            a=a.strip();
                            if(a.equalsIgnoreCase("no"))
                            {
                                break;
                            }
                            else
                            {
                                String b [] = a.split(" ");
                                String name = "";
                                for(int i = 0; i<(b.length-1); i++)
                                {
                                    name = name.concat(b[i]+" ");
                                }
                                name = name.strip();
                                name = name.toLowerCase();
                                int no = Integer.parseInt(b[b.length-1]);
                                if(employ_info_2.containsKey(name))
                                {
                                    System.out.println();
                                    System.out.println(dash);
                                    System.out.println(name+" is present in the list");
                                    System.out.println(dash);
                                }
                                else
                                {
                                   if(employ_info_2.containsValue(no))
                                    {
                                        int c;
                                        for(Map.Entry <String, Integer> print : employ_info_2.entrySet())
                                        {
                                            c = print.getValue();
                                            if(no==c)
                                            {
                                                System.out.println();
                                                System.out.println(dash);
                                                System.out.println(no+" id is given to employ name "+print.getKey());
                                                System.out.println(dash);
                                            }
                                        }        
                                    }
                                    else
                                    {
                                        if(b.length<3)
                                        {
                                            System.out.println();
                                            System.out.println(dash);
                                            System.out.println("kindly entre full name.");
                                            System.out.println(dash);
                                        }
                                        else if(b.length>=3)
                                        {
                                            employ_info_2.put(name,no);
                                            System.out.println();
                                            System.out.println(dash);
                                            System.out.println(name+" is added in the list");
                                            System.out.println(dash);

                                            //for adding in file in case of error
                                            FileWriter writer = new FileWriter("C:\\Users\\Welcome\\Desktop\\employ_info_2.txt");
                                            for(Map.Entry <String, Integer> print : employ_info_2.entrySet())
                                            {
                                                writer.write(print.getKey()+"\t"+print.getValue()+"\n");
                                            }
                                            writer.close();
                                        }
                                    }
                                }
                            }
                        }
                    }

                    //2) removing
                    else if(ans.equalsIgnoreCase("remove") || ans.equalsIgnoreCase("2"))
                    {
                        condition = true;
                        while(true)
                        {    
                            System.out.println();
                            System.out.println("2) Type in the format: (first_name middle_name last_name id), ID must be smaller than 11 digits or type 'no' to stop.");
                            System.out.println();
                            System.out.print("Info = ");
                            String a = read.nextLine();
                            a=a.strip();
                            if(a.equalsIgnoreCase("no"))
                            {
                                break;
                            }
                            else
                            {
                                String b [] = a.split(" ");
                                String name = "";
                                for(int i = 0; i<(b.length-1); i++)
                                {
                                    name = name.concat(b[i]+" ");
                                }
                                name = name.strip();
                                name = name.toLowerCase();
                                Integer no = Integer.parseInt(b[b.length-1]);
                                if(employ_info_2.containsKey(name))
                                {
                                    if(employ_info_2.get(name).equals(no))
                                    {
                                        employ_info_2.remove(name,no);
                                        System.out.println();
                                        System.out.println(dash);
                                        System.out.println(name +" has been removed from the list.");
                                        System.out.println(dash);

                                        //for adding in file in case of error
                                        FileWriter writer = new FileWriter("C:\\Users\\Welcome\\Desktop\\employ_info_2.txt");
                                        for(Map.Entry <String, Integer> print : employ_info_2.entrySet())
                                        {
                                            writer.write(print.getKey()+"\t"+print.getValue()+"\n");
                                        }
                                        writer.close();
                                    }
                                    else
                                    {
                                        System.out.println();
                                        System.out.println(dash);
                                        System.out.println("wrong id, correct id is "+employ_info_2.get(name));
                                        System.out.println(dash);
                                    }
                                }
                                else if(employ_info_2.containsKey(name))
                                {
                                    if(!employ_info_2.containsValue(no))
                                    {
                                        System.out.println();
                                        System.out.println(dash);
                                        System.out.println("Wrong id, correct id is "+employ_info_2.get(name));
                                        System.out.println(dash);
                                    }
                                }
                                else
                                {
                                    System.out.println();
                                    System.out.println(dash);
                                    System.out.println("The name entered is either incorrect or not written in its full form. To find the correct full name, please select option 4 (contain name) and enter the first name.");
                                    System.out.println(dash);
                                }
                            }
                        }
                    }

                    //3) size
                    else if(ans.equalsIgnoreCase("size") || ans.equalsIgnoreCase("3"))
                    {
                        condition = true;
                        System.out.println();
                        System.out.println(dash);
                        System.out.println("3) Total number of employees are = "+employ_info_2.size());
                        System.out.println(dash);
                    }

                    //4) contain name
                    else if(ans.equalsIgnoreCase("contain name") || ans.equalsIgnoreCase("4"))
                    {
                        condition = true;
                        while(true)
                        {
                            System.out.println();
                            System.out.println("4) Type first name, or type 'no' to stop.");
                            System.out.print("Name = ");
                            String a = read.nextLine();
                            a=a.strip();
                            if(a.equalsIgnoreCase("no"))
                            {
                                break;
                            }   
                            else
                            {
                                boolean name=false;
                                for(Map.Entry <String, Integer> print : employ_info_2.entrySet())
                                {
                                    String b = print.getKey();
                                    String n [] = b.split(" ");
                                    if(a.equalsIgnoreCase(n[0]))
                                    {
                                        System.out.println();
                                        System.out.println(dash);
                                        System.out.println(b+" Employee found with ID = "+print.getValue());
                                        System.out.println(dash);
                                        name = true;
                                    }
                                }
                                if(name==false)
                                {
                                    System.out.println();
                                    System.out.println(dash);
                                    System.out.println(a+" not found in the list.");
                                    System.out.println(dash);
                                }
                            }
                        }
                    }

                    //5) contain ID
                    else if(ans.equalsIgnoreCase("contain id") || ans.equalsIgnoreCase("5"))
                    {
                        condition = true;
                        while(true)
                        {
                            System.out.println();
                            System.out.println("5) Enter an ID, it must be smaller than 11 digits or type 'no' to stop.");
                            System.out.print("ID = ");
                            String a = read.nextLine();
                            a=a.strip();
                            if(a.equalsIgnoreCase("no"))
                            {
                                break;
                            }
                            else
                            {   
                                int y = Integer.parseInt(a);
                                boolean number=false;
                                for(Map.Entry <String, Integer> print : employ_info_2.entrySet())
                                {
                                    int b = print.getValue();
                                    if(y==b)
                                    {
                                        System.out.println();
                                        System.out.println(dash);
                                        System.out.println(y+" ID found with employee name: "+print.getKey());
                                        System.out.println(dash);
                                        number = true;
                                    }
                                }
                                if(number==false)
                                {
                                    System.out.println();
                                    System.out.println(dash);
                                    System.out.println(y+" ID not found in the list.");
                                    System.out.println(dash);
                                }
                            }
                        }   
                    }

                    //6) change id
                    else if(ans.equalsIgnoreCase("change id") || ans.equalsIgnoreCase("6"))
                    {
                        condition = true;
                        while(true)
                        {
                            System.out.println();
                            System.out.println("Type in the format: (first_name middle_name last_name new_ID) or type 'no' to stop.");
                            System.out.print("Info = ");
                            String info = read.nextLine();
                            info = info.strip();
                            if(info.equalsIgnoreCase("no"))
                            {
                                break;
                            }
                            else
                            {
                                String [] a = info.split(" ");
                                String name = " ";
                                for(int i = 0; i<(a.length-1); i++)
                                {
                                    name = name.concat(a[i]+" ");
                                }
                                name = name.strip();
                                name = name.toLowerCase();
                                int no = Integer.parseInt(a[a.length-1]);
                                if(employ_info_2.containsValue(no))
                                {
                                    Integer no1;
                                    String name1 = " ";
                                    for(Map.Entry <String, Integer> print : employ_info_2.entrySet())
                                    {
                                        no1=print.getValue();
                                        if(no==no1)
                                        {
                                            name1 = print.getKey();
                                            break;
                                        }
                                    }
                                    System.out.println();
                                    System.out.println(dash);
                                    System.out.println(no+" id is occupied. Given to "+name1);
                                    System.out.println(dash);
                                }
                                else if(employ_info_2.containsKey(name))
                                {
                                    employ_info_2.put(name,no);
                                    System.out.println();
                                    System.out.println(dash);
                                    System.out.println(name+"'s new ID is "+no);
                                    System.out.println(dash);

                                    //for adding in file in case of error
                                    FileWriter writer = new FileWriter("C:\\Users\\Welcome\\Desktop\\employ_info_2.txt");
                                    for(Map.Entry <String, Integer> print : employ_info_2.entrySet())
                                    {
                                        writer.write(print.getKey()+"\t"+print.getValue()+"\n");
                                    }
                                    writer.close();
                                }
                                else
                                {
                                    System.out.println();
                                    System.out.println(dash);
                                    System.out.println(name+" not present in the list, Kindly add through 1st option");
                                    System.out.println(dash);
                                }
                            }
                        }    
                    }

                    //7) list of names
                    else if(ans.equalsIgnoreCase("list of name") || ans.equalsIgnoreCase("7"))
                    {
                        int no=1;
                        condition = true;
                        for(Map.Entry <String, Integer> print : employ_info_2.entrySet())
                        {
                            System.out.println();
                            System.out.println("Employ No "+no+" = "+print.getKey());
                            no++;
                            TimeUnit.MILLISECONDS.sleep(500);
                        }
                    }

                    // 8) list of ids
                    else if(ans.equalsIgnoreCase("list of id") || ans.equalsIgnoreCase("8"))
                    {
                        condition = true;
                        int no =1;
                        for(Map.Entry <String, Integer> print : employ_info_2.entrySet())
                        {
                            System.out.println();
                            System.out.println("ID no "+no+" = "+print.getValue());
                            no++;
                            TimeUnit.MILLISECONDS.sleep(500);
                        }
                    }

                    // 9) info
                    else if(ans.equalsIgnoreCase("info") || ans.equalsIgnoreCase("9"))
                    {
                        int no =1;
                        condition = true;
                        for(Map.Entry <String, Integer> print : employ_info_2.entrySet())
                        {
                            System.out.println();
                            System.out.println(no+") ID = "+print.getValue()+"\t"+"\t"+"Name = "+print.getKey());
                            no++;
                            TimeUnit.MILLISECONDS.sleep(500);
                        }
                    }

                    //exiting
                    else;
                    {
                        if(ans.equalsIgnoreCase("exit") || ans.equalsIgnoreCase("10"))
                        {
                            break;
                        }
                        else if(condition == false)
                        {
                            System.out.println();
                            System.out.println("Wrong input");
                            System.out.println("Try again");
                        }
                    }
                }


                //for writing again in same file
                FileWriter writer = new FileWriter("C:\\Users\\Welcome\\Desktop\\employ_info_2.txt");
                for(Map.Entry <String, Integer> print : employ_info_2.entrySet())
                {
                    writer.write(print.getKey()+"\t"+print.getValue()+"\n");
                }
                writer.close();
                System.out.println();
                System.out.println("( Information written successfully. )");
                System.out.println();
                System.out.println("( Closing programme. )");
                TimeUnit.SECONDS.sleep(1);

                //for closing main loop
                if(ans.equalsIgnoreCase("exit") || ans.equalsIgnoreCase("10"))
                {
                    break;
                }   
            } 
            catch (Exception e) 
            {
                System.out.println();
                System.out.println("ERROR OCCURED = "+e.toString());
                System.out.println();
                System.out.println("\t"+"\t"+"\t"+"\t"+"( DON'T WORRY ALL INFO ARE SAVED... )");
                System.out.println();
                System.out.println("\t"+"\t"+"\t"+"\t"+"( Restarting program.Please wait... )");
                System.out.println();
                timer=true;
            }
        }
    }
}