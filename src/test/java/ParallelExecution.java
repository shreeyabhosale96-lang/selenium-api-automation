import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class ParallelExecution {
	


	public static void main(String[] args) {
		WebDriver driver = null;
		Select select=new Select(driver.findElement(By.id("")));
		List<WebElement> options=select.getOptions();
		List<String> optionStr=new ArrayList<String>();
		for(WebElement option:options) {
			optionStr.add(option.getText());
		}
		Collections.sort(optionStr);
	}
}
