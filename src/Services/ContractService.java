package src.Services;

import java.time.LocalDate;

import src.entidades.Contract;
import src.entidades.Installment;

public class ContractService {

    private OnlinePaymentService onlinePaymentService;

    public ContractService(){
    }

    public ContractService(OnlinePaymentService onlinePaymentService){
        this.onlinePaymentService = onlinePaymentService;
    }

    public OnlinePaymentService onlinePaymentService(){
        return onlinePaymentService;
    } 

    
    public void processContract(Contract contract, int months){
        for (int i = 1; i <= months; i++) {
            double basicQuota = contract.getTotalValue() / months;
            
            LocalDate dueDate = contract.getDate().plusMonths(i);

            double interest = onlinePaymentService.interest(basicQuota, i);
            double free = onlinePaymentService.paymentFree(basicQuota + interest);
            double quota = basicQuota + interest + free;

            contract.getInstallments().add(new Installment(dueDate, quota));


        }
    }

    


}
