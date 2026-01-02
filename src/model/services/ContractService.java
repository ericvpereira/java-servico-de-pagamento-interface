package model.services;

import model.entities.Contract;
import model.entities.Installment;

public class ContractService  {

    private OnlinePaymentService onlinePaymentService;

    public ContractService(OnlinePaymentService onlinePaymentService) {
        this.onlinePaymentService = onlinePaymentService;
    }

    public void processContract(Contract contract, Integer months)  {

        double basicQuota = contract.getTotalValue() / months;

        for (int i = 1; i <= months; i++) {

            double updateQuota = basicQuota + onlinePaymentService.interest(basicQuota, i);

            double fullQuota = updateQuota + onlinePaymentService.tax(updateQuota);

            contract.getInstallments().add(
                    new Installment(
                            contract.getDate().plusMonths(i),
                            fullQuota
                    )
            );
        }
    }
}
