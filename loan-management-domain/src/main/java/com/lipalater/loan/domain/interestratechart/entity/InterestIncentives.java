package com.lipalater.loan.domain.interestratechart.entity;

import com.lipalater.loan.domain.common.model.BaseEntity;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Getter
@Setter
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "m_interest_incentives")
public class InterestIncentives extends BaseEntity<InterestIncentives> {

    @Serial
    private static final long serialVersionUID = 123869582362769577L;

    @ManyToOne
    @JoinColumn(name = "interest_rate_slab_id", nullable = false)
    private InterestRateChartSlab interestRateChartSlab;

    @Embedded
    private InterestIncentivesFields interestIncentivesFields;

    protected InterestIncentives() {

    }
    public InterestRateChartSlab interestRateChartSlab() {
        return this.interestRateChartSlab;
    }

    public void updateInterestRateChartSlab(InterestRateChartSlab interestRateChartSlab) {
        this.interestRateChartSlab = interestRateChartSlab;
    }

    public InterestIncentives(final InterestRateChartSlab interestRateChartSlab, final InterestIncentivesFields interestIncentivesFields) {
        this.interestRateChartSlab = interestRateChartSlab;
        this.interestIncentivesFields = interestIncentivesFields;
        if (this.interestRateChartSlab != null) {
            interestRateChartSlab.addInterestIncentive(this);
        }
    }

    public InterestIncentivesFields interestIncentivesFields() {
        return this.interestIncentivesFields;
    }

}
