package co.com.vmestupinan.model.loan;
import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class Loan {
    private Long id;
    private String idNumber;
    private LoanStatus loanstatus;
    private BigDecimal amount; 
    private Integer term;
    private LoanType loanType;
}
