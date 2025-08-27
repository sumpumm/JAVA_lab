package lab_3;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Scanner;
import java.io.Serializable;
import java.io.RandomAccessFile;

public class q14_a {
    public static void main(String[] args) {
        System.out.println("Lab 3 by Samarpan Piya");
        try {
            demoFileInputStream("input.txt");
            demoFileOutputStream("output.txt");
            demoCopyImage("source.jpg", "copy.jpg");
            demoDataStreams("data.bin");
            demoRandomAccessFile("random.dat");
            demoFileReader("input.txt");
            demoFileWriter("writer.txt");
            demoKeyboardToFile("keyboard.txt");
            demoSerialization("person.ser");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // (a) Read data from file using FileInputStream
    static void demoFileInputStream(String path) throws IOException {
        System.out.println("\n(a) FileInputStream reading \"" + path + "\":");
        try (FileInputStream fis = new FileInputStream(path)) {
            int b;
            while ((b = fis.read()) != -1) {
                System.out.print((char) b);
            }
        }
        System.out.println();
    }

    // (b) Write data to a file using FileOutputStream
    static void demoFileOutputStream(String path) throws IOException {
        System.out.println("\n(b) FileOutputStream writing to \"" + path + "\"");
        String text = "Hello, FileOutputStream!\n";
        try (FileOutputStream fos = new FileOutputStream(path)) {
            fos.write(text.getBytes());
        }
    }

    // (c) Read from an image file and write to another image file
    static void demoCopyImage(String src, String dest) throws IOException {
        System.out.println("\n(c) Copying image from \"" + src + "\" to \"" + dest + "\"");
        try (FileInputStream fis = new FileInputStream(src);
             FileOutputStream fos = new FileOutputStream(dest)) {
            byte[] buffer = new byte[4096];
            int len;
            while ((len = fis.read(buffer)) != -1) {
                fos.write(buffer, 0, len);
            }
        }
    }

    // (d) Use DataInputStream and DataOutputStream
    static void demoDataStreams(String path) throws IOException {
        System.out.println("\n(d) DataOutputStream/DataInputStream on \"" + path + "\"");
        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(path))) {
            dos.writeInt(42);
            dos.writeDouble(3.14159);
            dos.writeBoolean(true);
        }
        try (DataInputStream dis = new DataInputStream(new FileInputStream(path))) {
            System.out.println("  readInt:    " + dis.readInt());
            System.out.println("  readDouble: " + dis.readDouble());
            System.out.println("  readBoolean:" + dis.readBoolean());
        }
    }

    // (e) RandomAccessFile for random access
    static void demoRandomAccessFile(String path) throws IOException {
        System.out.println("\n(e) RandomAccessFile on \"" + path + "\"");
        try (RandomAccessFile raf = new RandomAccessFile(path, "rw")) {
            // Write
            raf.writeUTF("Hello");
            raf.writeInt(12345);
            // Seek and overwrite the int
            raf.seek(raf.getFilePointer() - 4);
            raf.writeInt(54321);
            // Read back
            raf.seek(0);
            System.out.println("  readUTF: " + raf.readUTF());
            System.out.println("  readInt: " + raf.readInt());
        }
    }

    // (f) FileReader
    static void demoFileReader(String path) throws IOException {
        System.out.println("\n(f) FileReader reading \"" + path + "\":");
        try (FileReader fr = new FileReader(path);
             BufferedReader br = new BufferedReader(fr)) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println("  " + line);
            }
        }
    }

    // (g) FileWriter
    static void demoFileWriter(String path) throws IOException {
        System.out.println("\n(g) FileWriter writing to \"" + path + "\"");
        try (FileWriter fw = new FileWriter(path);
             BufferedWriter bw = new BufferedWriter(fw)) {
            bw.write("First line\n");
            bw.write("Second line\n");
        }
    }

    // (h) Read from keyboard and write to file
    static void demoKeyboardToFile(String path) throws IOException {
        System.out.println("\n(h) Enter text (type 'exit' on a line to finish):");
        try (Scanner sc = new Scanner(System.in);
             FileWriter fw = new FileWriter(path);
             BufferedWriter bw = new BufferedWriter(fw)) {
            String line;
            while (!(line = sc.nextLine()).equalsIgnoreCase("exit")) {
                bw.write(line);
                bw.newLine();
            }
        }
        System.out.println("  Written to " + path);
    }

    // (i) Serialization and deserialization
    static void demoSerialization(String path) throws IOException, ClassNotFoundException {
        System.out.println("\n(i) Serialization to \"" + path + "\"");
        Person p = new Person("Alice", 30);
        // Serialize
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(path))) {
            oos.writeObject(p);
        }
        // Deserialize
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(path))) {
            Person p2 = (Person) ois.readObject();
            System.out.println("  Deserialized Person: " + p2);
        }
    }

    // Simple serializable class
    static class Person implements Serializable {
        private static final long serialVersionUID = 1L;
        String name;
        int age;
        Person(String name, int age) {
            this.name = name;
            this.age = age;
        }
        @Override
        public String toString() {
            return "Person[name=" + name + ", age=" + age + "]";
        }
    }
    
}
