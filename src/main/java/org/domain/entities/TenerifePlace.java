package org.domain.entities;

import java.io.Serializable;
import java.util.Objects;

public class TenerifePlace implements Serializable {
    private String islandPlace;
    private int visitors;
    private float revenue;
    public static final int NAME_LENGTH = 50;

    public TenerifePlace(String islandPlace, int visitors, float revenue) {
        this.islandPlace = islandPlace;
        this.visitors = visitors;
        this.revenue = revenue;
    }


    public String getIslandPlace() {
        return islandPlace;
    }

    public void setIslandPlace(String islandPlace) {
        this.islandPlace = islandPlace;
    }

    public int getVisitors() {
        return visitors;
    }

    public void setVisitors(int visitors) {
        this.visitors = visitors;
    }

    public float getRevenue() {
        return revenue;
    }

    public void setRevenue(float revenue) {
        this.revenue = revenue;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof TenerifePlace that)) return false;
        return getVisitors() == that.getVisitors() && Float.compare(getRevenue(), that.getRevenue()) == 0 && Objects.equals(getIslandPlace(), that.getIslandPlace());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getIslandPlace(), getVisitors(), getRevenue());
    }

    @Override
    public String toString() {
        return "TenerifePlace{" +
                "islandPlace='" + islandPlace + '\'' +
                ", visitors=" + visitors +
                ", revenue=" + revenue +
                '}';
    }
}
