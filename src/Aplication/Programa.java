package src.Aplication;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

import src.Services.ContractService;
import src.Services.PaypalSevice;
import src.entidades.Contract;
import src.entidades.Installment;

public class Programa {
    
    public static void main(String[] args) {
       
        
        Scanner sc = new Scanner(System.in);

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        System.out.println("Entre os dados do contrato: ");
        System.out.println("Numero: ");
        int number = sc.nextInt();
        System.out.println("Data (dd/MM/yyyy): ");
        LocalDate date = LocalDate.parse(sc.next(),fmt);
        System.out.println("Valor do contrato: ");
        double totalValue = sc.nextDouble();

        Contract obj = new Contract(number, date, totalValue);

        System.out.print("Entre com o numero de parcelas: ");
        int n = sc.nextInt();

        ContractService contractService = new ContractService(new PaypalSevice());

        contractService.processContract(obj, n);

        System.out.println("Parcelas: ");
        for(Installment installment : obj.getInstallments()){
            System.out.println(installment);
        }


        sc.close();
    }
}
