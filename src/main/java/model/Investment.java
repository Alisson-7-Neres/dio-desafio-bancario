package model;

import java.math.BigDecimal;
import java.time.LocalDate;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;

@Data
@Getter
@EqualsAndHashCode
public class Investment {

	private Long id;
	private String type; // Ex: "CDB", "Tesouro Direto", "Ações"
	private BigDecimal amount; // Valor investido
	private BigDecimal annualRate; // Taxa anual (ex: 0.12 = 12% a.a.)
	private LocalDate startDate;
	private LocalDate maturityDate; // Data de vencimento

	public Investment(Long id, String type, BigDecimal amount, BigDecimal annualRate, LocalDate startDate,
			LocalDate maturityDate) {
		this.id = id;
		this.type = type;
		this.amount = amount;
		this.annualRate = annualRate;
		this.startDate = startDate;
		this.maturityDate = maturityDate;
	}
	
	public Investment() {}

}
