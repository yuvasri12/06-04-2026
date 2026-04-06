/*
import java.io.*;

public class Main {
    public static  void main(String[] args) throws IOException {
        //1.
        File obj = new File("yuva.text");
        if(obj.createNewFile())
            System.out.println("File Created");
        else
            System.out.println("Already there"+ obj.getName());

        //2.Writing
        FileOutputStream fos = new FileOutputStream(obj);
        DataOutputStream dos = new DataOutputStream(fos);
        dos.writeUTF("Hello World");// writeUTF accept string values only
        System.out.println("Msg written success");

        String ip [] ={
                "Hii",
                "hello",
                "good morning"
        };
// 3.  append, last ended read
dos.writeUTF("bye");
        System.out.println("Msg write Successfully...");

        // 4. ReadUTF
        FileInputStream fis = new FileInputStream(obj);
        try (DataOutputStream dis = new DataOutputStream()) {
//            while (dis.available() > 0) {
//                String line = dis.readUTF(dis);
//                System.out.println(line);
            }
        if (obj.exists()){
            System.out.println("File name : "+ obj.getName());
            System.out.println("Path= " + obj.getAbsolutePath());
            System.out.println("Read"+obj.canWrite() );
        } else {
            System.out.println("No file exists");
        }
        dos.close();
        dis.close();

        }


    }
*/
