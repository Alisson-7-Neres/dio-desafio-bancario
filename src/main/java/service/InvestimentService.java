package service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.temporal.ChronoUnit;
import model.Investment;

public class InvestimentService extends Investment{
	// 💰 Método para calcular o rendimento esperado até o vencimento
    public BigDecimal calculateExpectedReturn() {
        long days = ChronoUnit.DAYS.between(getStartDate(), getMaturityDate());
        BigDecimal years = BigDecimal.valueOf(days).divide(BigDecimal.valueOf(365), 10, RoundingMode.HALF_UP);

        // Fórmula de juros compostos: M = P * (1 + i)^t
        BigDecimal total = getAmount().multiply(
                BigDecimal.ONE.add(getAnnualRate()).pow(years.intValue())
        );

        return total.subtract(getAmount()); // Retorna apenas o rendimento, não o total
    }
}
