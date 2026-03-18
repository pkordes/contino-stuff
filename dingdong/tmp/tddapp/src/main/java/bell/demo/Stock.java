package bell.demo;

public class Stock {

    private final String company;

    private Stock(String company) {
       this.company = company;
    }
 
    public static Stock newStock(String symbol, String company) {
        if (symbol.length() != 4) {
            throw new IllegalArgumentException("symbol must have 4 uppercase characters");
        }
        if (company.isBlank()) {
            throw new IllegalArgumentException("company name must not be blank");
        }
        return new Stock(company);
    }
 
    public String getCompany() {
       return company;
    }
}
