import java.io.*;
import java.util.List;

public class DeliFileManager {
    public static Deli getDeli(){
        Deli deli = new Deli("", "", "");
        try {
            FileReader fileReader = new FileReader("src/main/resources/CornerSlicersDeliReceipts.psv");
            BufferedReader bufferedReader = new BufferedReader(fileReader);
            String row;

            row = bufferedReader.readLine();
            String[] brokenUpRow = row.split("\\|");
            String name = brokenUpRow[0];
            String address = brokenUpRow[1];
            String phone = brokenUpRow[2];

            bufferedReader.close();
            fileReader.close();
            return new Deli(name, address, phone);
        } catch (IOException ex) {
            System.out.println("Error opening file to read");
            ex.printStackTrace();
        } catch (Exception ex) {
            System.out.println("Error handling file to read");
            ex.printStackTrace();
        }
        return deli;
    }

    public static void writeToReceipts(List<Receipt>receipts){
        try{
            FileWriter fileWriter = new FileWriter("src/main/resources/CornerSlicersDeliReceipts.psv", true);
            BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);

            for(Receipt receipt : receipts){
                String newLine = String.format("%s|",
                        receipt.getLocalDateTime());
                newLine = newLine + receipt.printReceipt();
                bufferedWriter.flush();
                bufferedWriter.write(newLine);
                bufferedWriter.newLine();
                // System.out.println("New receipt added to receipts.psv\n");
            }

            bufferedWriter.close();
            fileWriter.close();
        }catch(IOException ex){
            System.out.println("Error opening file to write to");
            ex.printStackTrace();
        }catch(Exception ex){
            System.out.println("Error handling file to write to");
            ex.printStackTrace();
        }
    }

    public static void saveReceipts(Deli deli){
        writeToReceipts(deli.getReceipts());
    }

}
