package bell.demo;

import org.junit.Test;
import static org.junit.Assert.*;

public class StockTest {
   @Test(expected = IllegalArgumentException.class)
   public void givenBlankCompanyName_whenCreate_thenFails() {
      final var symbol = "AAPL";
      final var company = "\t\t    \t\t";
      Stock test = Stock.newStock(symbol, company);
   }

   @Test
   public void givenCompanyNameNotBlank_whenCreate_thenSucceeds() {
      final var symbol = "AAPL";
      final var company = "Apple Inc.";
      final var actualStock = Stock.newStock(symbol, company);
      assertEquals(actualStock.getCompany(),company);
   }

   @Test(expected = IllegalArgumentException.class)
   public void givenEmptyCompanyName_whenCreate_thenFails() {
      final var symbol = "AAPL";
      final var company = "";
      Stock test = Stock.newStock(symbol, company);
   }

   @Test(expected = IllegalArgumentException.class)
   public void givenSymbolLessThan4Chars_whenCreate_thenFails() {
      final var symbol = "APL";
      final var company = "Apple Inc.";
      Stock test = Stock.newStock(symbol, company);
   }


   @Test(expected = IllegalArgumentException.class)
   public void givenSymbolGreaterThan4Chars_whenCreate_thenFails() {
      final var symbol = "APPLE";
      final var company = "Apple Inc.";
      Stock test = Stock.newStock(symbol, company);
   }

   // @Test(expected = IllegalArgumentException.class)
   // public void givenNullCompanyName_whenCreate_thenFails() {
   //    final var symbol = "AAPL";
   //    final String company = null;
   //    Stock test = Stock.newStock(symbol, company);
   // }
}

