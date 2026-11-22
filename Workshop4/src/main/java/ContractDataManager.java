import java.io.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class ContractDataManager {
    public static List<Contract> readContracts() {
        List<Contract> contracts = new ArrayList<>();
        try {
            FileReader fileReader = new FileReader("src/main/resources/contracts.psv");
            BufferedReader bufferedReader = new BufferedReader(fileReader);
            String row;

            bufferedReader.readLine();
            while ((row = bufferedReader.readLine()) != null) {
                String[] brokenUpRow = row.split("\\|");

                String contractType = brokenUpRow[0];
                LocalDate date = LocalDate.parse(brokenUpRow[1]);
                String name = brokenUpRow[2];
                String email = brokenUpRow[3];
                int vin = Integer.parseInt(brokenUpRow[4]);
                int year = Integer.parseInt(brokenUpRow[5]);
                String make = brokenUpRow[6];
                String model = brokenUpRow[7];
                String vehicleType = brokenUpRow[8];
                String color = brokenUpRow[9];
                int odometer = Integer.parseInt(brokenUpRow[10]);
                BigDecimal vehiclePrice = BigDecimal.valueOf(Double.parseDouble(brokenUpRow[11]));
                Contract newContract;

                if(contractType.equalsIgnoreCase("sale")){
                    BigDecimal salesTax = new BigDecimal(brokenUpRow[12]);
                    BigDecimal recordingFee = new BigDecimal(brokenUpRow[13]);
                    BigDecimal processingFee = new BigDecimal(brokenUpRow[14]);
                    BigDecimal totalPrice = new BigDecimal(brokenUpRow[15]);
                    boolean financeOption = Boolean.parseBoolean(brokenUpRow[16]);
                    BigDecimal monthlyPayment = new BigDecimal(brokenUpRow[17]);
                    newContract = new SalesContract(date, name, email, new Vehicle(vin, year, make, model, vehicleType, color, odometer, vehiclePrice), financeOption);
                }else{
                    BigDecimal expectedFinalValue = new BigDecimal(brokenUpRow[12]);
                    BigDecimal leaseFee = new BigDecimal(brokenUpRow[13]);
                    BigDecimal totalPrice = new BigDecimal(brokenUpRow[14]);
                    BigDecimal monthlyPayment = new BigDecimal(brokenUpRow[15]);
                    newContract = new LeaseContract(date, name, email, new Vehicle(vin, year, make, model, vehicleType, color, odometer, vehiclePrice));
                }
                contracts.add(newContract);
            }
            bufferedReader.close();
            fileReader.close();
        } catch (IOException ex) {
            System.out.println("Error opening file to read");
            ex.printStackTrace();
        } catch (Exception ex) {
            System.out.println("Error handling file to read");
            ex.printStackTrace();
        }
        return contracts;
    }

    public static void writeToContracts(List<Contract> contracts) {
        String dealershipInfo = "";
        try(BufferedReader reader = new BufferedReader(new FileReader("src/main/resources/contracts.psv"))){
            String firstLine = reader.readLine();
            if(firstLine != null){
                dealershipInfo = firstLine;
            }
        }catch(IOException ex){
            System.out.println("Error reading dealship info when writing to contracts");
            ex.printStackTrace();
            return;
        }

        try {
            FileWriter fileWriter = new FileWriter("src/main/resources/contracts.psv", false);
            BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);
            bufferedWriter.write(dealershipInfo);
            bufferedWriter.newLine();
            for (Contract contract : contracts) {
                if (contract instanceof SalesContract) {
                    String newLine = String.format("%s|%s|%s|%s|%d|%d|%s|%s|%s|%s|%d|%s|%s|%s|%s|%s|%s|%s",
                            "SALE",
                            contract.getDate(),
                            contract.getName(),
                            contract.getEmail(),
                            contract.getVehicle().getVin(),
                            contract.getVehicle().getYear(),
                            contract.getVehicle().getMake(),
                            contract.getVehicle().getModel(),
                            contract.getVehicle().getVehicleType(),
                            contract.getVehicle().getColor(),
                            contract.getVehicle().getOdometer(),
                            contract.getVehicle().getPrice(),
                            ((SalesContract) contract).getSalesTax(),
                            ((SalesContract) contract).getRecordingFee(),
                            ((SalesContract) contract).getProcessingFee(),
                            ((SalesContract) contract).getTotalPrice(),
                            ((SalesContract) contract).getFinancing(),
                            ((SalesContract) contract).getMonthlyPayment());
                    bufferedWriter.flush();
                    bufferedWriter.write(newLine);
                    bufferedWriter.newLine();
                } else {
                    String newLine = String.format("%s|%s|%s|%s|%d|%d|%s|%s|%s|%s|%d|%s|%s|%s|%s|%s",
                            "LEASE",
                            contract.getDate(),
                            contract.getName(),
                            contract.getEmail(),
                            contract.getVehicle().getVin(),
                            contract.getVehicle().getYear(),
                            contract.getVehicle().getMake(),
                            contract.getVehicle().getModel(),
                            contract.getVehicle().getVehicleType(),
                            contract.getVehicle().getColor(),
                            contract.getVehicle().getOdometer(),
                            contract.getVehicle().getPrice(),
                            ((LeaseContract) contract).getEndValue(),
                            ((LeaseContract) contract).getLeaseFee(),
                            ((LeaseContract) contract).getTotalPrice(),
                            ((LeaseContract) contract).getMonthlyPayment());
                    bufferedWriter.flush();
                    bufferedWriter.write(newLine);
                    bufferedWriter.newLine();
                }
            }
            // System.out.println("New vehicle added to inventory.psv\n");

            bufferedWriter.close();
            fileWriter.close();
        } catch (IOException ex) {
            System.out.println("Error opening file to write to");
            ex.printStackTrace();
        } catch (Exception ex) {
            System.out.println("Error handling file to write to");
            ex.printStackTrace();
        }
    }

    public static void saveContracts(Dealership dealership){
        writeToContracts(dealership.getContracts());
    }
}
