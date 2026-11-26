package hei.school;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/** Shared grade calculation, including the late submission penalty. */
public final class GradeCalculator {

    private static final BigDecimal TWENTY = new BigDecimal("20");
    private static final BigDecimal TEN_PERCENT = new BigDecimal("0.10");
    private static final long MAX_PENALTY_DAYS = 5;

    private GradeCalculator() {
    }

    public static BigDecimal grade(BigDecimal rawPoints, BigDecimal maxPoints,
            LocalDate deadline, LocalDate submittedDate) {
        BigDecimal baseGrade = rawPoints.multiply(TWENTY)
                .divide(maxPoints, 10, RoundingMode.HALF_UP);
        long lateDays = Math.max(0, ChronoUnit.DAYS.between(deadline, submittedDate));
        long penaltyDays = Math.min(lateDays, MAX_PENALTY_DAYS);
        BigDecimal multiplier = BigDecimal.ONE.subtract(
                TEN_PERCENT.multiply(BigDecimal.valueOf(penaltyDays)));
        return baseGrade.multiply(multiplier).setScale(1, RoundingMode.HALF_UP);
    }
}
