package uistore;

import org.openqa.selenium.By;

public class HealthInsuranceLocators {
	public static By HealthInsurance=By.xpath("//label[text()='Health Insurance']");
	public static By starBy=By.xpath("//label[text()='Star Health']");
	public static By ratingBy=By.xpath("//label[text()='More than 4.5 Stars']");
	public static By experienceBy=By.xpath("//label[text()='More than 10 Years']");

	public static By bookBy=By.xpath("(//button[@class='button'])[1]");
	public static By maleBy=By.xpath("//i[text()='Male']");
	public static By femaleBy=By.xpath("//i[text()='Female']");
	public static By nameBy=By.xpath("//input[@id='name']");
	public static By mobileBy=By.xpath("//input[@id='mobile']");
	public static By checkBox=By.xpath("//span[@class='subtext']");
	public static By submitBy=By.xpath("//button[@name='submitBtn']");
	public static By closeBy=By.xpath("//img[@title='Close']");

	public static By emailBy=By.xpath("//a[@href='mailto:support@insurancedekho.com']");
	public static By footerphoneBy=By.xpath("(//a[@href='tel:7551196989'])[2]");

	public static By instaBy=By.xpath("//img[@src='/pwa/img/social-insta.svg']");
	public static By advisorNameBy=By.xpath("//h4");
}
