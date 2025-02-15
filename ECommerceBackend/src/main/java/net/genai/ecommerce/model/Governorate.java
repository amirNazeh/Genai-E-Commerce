package net.genai.ecommerce.model;

import java.math.BigDecimal;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Governorate {
    @Id
    @GeneratedValue
    private UUID governorateId;
    private String name;
    @Column(nullable = false)
    private BigDecimal cost;
    private String time;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getCost() {
        return cost;
    }

    public void setCost(BigDecimal cost) {
        this.cost = cost;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public UUID getGovernorateId() {
        return governorateId;
    }

    public void setGovernorateId(UUID governorateId) {
        this.governorateId = governorateId;
    }

}
