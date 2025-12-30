package model.entities;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Contract {
    private Integer number;
    private LocalDate date;
    private Double totalValue;

    private List<Installment> installments = new ArrayList<>();

    public Contract(Integer number, LocalDate date, Double totalValue) {
        this.number = number;
        this.date = date;
        this.totalValue = totalValue;
    }

    public Integer getNumber() {
        return number;
    }

    public LocalDate getDate() {
        return date;
    }

    public Double getTotalValue() {
        return totalValue;
    }
    // Não expõe a lista modificável
    public List<Installment> getInstallments() {
        return Collections.unmodifiableList(installments);
    }

    // Forma controlada de adicionar parcelas
    public void addInstallment(Installment installment) {
        installments.add(installment);
    }
}
