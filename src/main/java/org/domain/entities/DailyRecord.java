package org.domain.entities;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

public class DailyRecord implements Serializable {
    private LocalDate date;
    private double maxOcupation;

    public DailyRecord(LocalDate date, double maxOcupation) {
        this.date = date;
        this.maxOcupation = maxOcupation;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public double getMaxOcupation() {
        return maxOcupation;
    }

    public void setMaxOcupation(double maxOcupation) {
        this.maxOcupation = maxOcupation;
    }

    @Override
    public String toString() {
        return "DailyRecord{" +
                "date=" + date +
                ", maxOcupation=" + maxOcupation +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        DailyRecord that = (DailyRecord) o;
        return Double.compare(maxOcupation, that.maxOcupation) == 0 && Objects.equals(date, that.date);
    }

    @Override
    public int hashCode() {
        return Objects.hash(date, maxOcupation);
    }
}
