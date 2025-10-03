package org.domain.entities;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

public class TenoRecord implements Serializable {
    private LocalDate visitDate;
    private int personsAmount;
    private int carsAmount;

    public TenoRecord(LocalDate visitDate, int personsAmount, int carsAmount) {
        this.visitDate = visitDate;
        this.personsAmount = personsAmount;
        this.carsAmount = carsAmount;
    }


    public double maxOcupation(){
        if (getPersonsAmount() == 0) return 0.0;
        return (double) getPersonsAmount() / getCarsAmount();

    }

    public LocalDate getVisitDate() {
        return visitDate;
    }

    public void setVisitDate(LocalDate visitDate) {
        this.visitDate = visitDate;
    }

    public int getPersonsAmount() {
        return personsAmount;
    }

    public void setPersonsAmount(int personsAmount) {
        this.personsAmount = personsAmount;
    }

    public int getCarsAmount() {
        return carsAmount;
    }

    public void setCarsAmount(int carsAmount) {
        this.carsAmount = carsAmount;
    }

    @Override
    public String toString() {
        return "TenoRecord{" +
                "visitDate=" + visitDate +
                ", personsAmount=" + personsAmount +
                ", carsAmount=" + carsAmount +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof TenoRecord that)) return false;
        return getPersonsAmount() == that.getPersonsAmount() && getCarsAmount() == that.getCarsAmount() && Objects.equals(getVisitDate(), that.getVisitDate());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getVisitDate(), getPersonsAmount(), getCarsAmount());
    }
}
