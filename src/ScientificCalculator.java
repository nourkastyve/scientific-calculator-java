import java.math.BigDecimal;
import java.math.MathContext;

public class ScientificCalculator {
    // Addition Method
    public BigDecimal add(BigDecimal a, BigDecimal b){
        return a.add(b);
    }
    //Substraction method
    public BigDecimal substract(BigDecimal a, BigDecimal b){
        return a.subtract(b);
    }
    //Division Method
    public BigDecimal division(BigDecimal a, BigDecimal b){
        return a.divide(b, MathContext.DECIMAL128);
    }
    //Multiplication method
    public BigDecimal multiplication(BigDecimal a, BigDecimal b){
        return a.multiply(b);
    }
    //Sqare Method
    public BigDecimal square(BigDecimal a){
        return a.multiply(a);
    }
    //square root method
    public BigDecimal sqrt(BigDecimal a){
        return BigDecimal.valueOf(Math.sqrt(a.doubleValue()));
    }
}
