package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import stepDefinition.ComponentFunctionalityStepDefinition;
import utils.GenericUtils;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

public class InterestRate {
    public WebDriver driver;
    Components co;


    public InterestRate(WebDriver driver, Components co) {
        this.driver = driver;
        this.co = co;
    }
    String propertyTypeone, propertyLive, interesType, repaymentTYpe, loanProductName;
    String getInterstRate(String title, String rate){
        return "//span[contains(text(),'"+title+"')]/parent::div/descendant::span[contains(text(),'"+rate+"')]/preceding-sibling::div/span";
    }
    String getInterestURL(String title){
        return "//span[contains(text(),'"+title+"')]/parent::div/descendant::a[text()='Learn more']";

    }
    private String getFeatures(String title) {
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//span[contains(text(),'"+title+"')]/parent::div/descendant::span[contains(@class,'label2 ng-star-inserted')]")));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(text(),'"+title+"')]/parent::div/descendant::img[contains(@src,'assets/icons/info.svg')]")));
        driver.findElement(By.xpath("//span[contains(text(),'"+title+"')]/parent::div/descendant::img[contains(@src,'assets/icons/info.svg')]")).click();
        List<WebElement> features = driver.findElements(By.xpath("//span[contains(text(),'"+title+"')]/parent::div/descendant::span[contains(@class,'label2 ng-star-inserted')]"));
        String featureText = "";
        int counter = 1;
        for(WebElement feature:features){
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//span[contains(text(),'"+title+"')]/parent::div/descendant::span[contains(@class,'label2 ng-star-inserted')])["+counter+"]")));
            featureText = featureText.concat(feature.getText()+";");
        }
        return featureText;
    }
    By iframe = By.xpath("//iframe");
    String interestRate, comparisonRate, expectedURL,features,url;
    String actualComparisonRate, actualInterestRate, actualURL,actualFeatures;


    public void gncExcelReader(ComponentFunctionalityStepDefinition cfd, GenericUtils gu, String product) throws IOException, InterruptedException {
        int row = Integer.parseInt(gu.gncInterestImport("fd","","rowSize",0));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30,1));
        for(int i=1; i<row; i++){
            propertyTypeone = gu.gncInterestImport(product,"propertyTypeone","rowNum",i);
            propertyLive = gu.gncInterestImport(product,"propertyLive","rowNum",i);
            interesType = gu.gncInterestImport(product,"interesType","rowNum",i);
            repaymentTYpe = gu.gncInterestImport(product,"repaymentTYpe","rowNum",i);
            loanProductName = gu.gncInterestImport(product,"loanProductName","rowNum",i);
            actualComparisonRate = gu.gncInterestImport(product,"actualComparisonRate","rowNum",i);
            actualInterestRate = gu.gncInterestImport(product,"actualInterestRate","rowNum",i);

            actualURL = gu.gncInterestImport(product,"actualURL","rowNum",i);
            actualFeatures = gu.gncInterestImport(product,"actualFeatures","rowNum",i);
            System.out.println("Heman - "+propertyTypeone+" "+propertyLive+" "+interesType+" "+repaymentTYpe+" "+loanProductName+" "+actualComparisonRate+" "+actualInterestRate+" "+actualURL);

            if(!actualComparisonRate.isEmpty()&&!actualInterestRate.isEmpty()&&!actualURL.isEmpty()&& !actualFeatures.isEmpty() && !actualFeatures.contains(";;")){
                continue;
            }
            if(product.equals("Owner Occupied")&&
                    (propertyTypeone.equals("Buy another property"))||
                    (propertyTypeone.equals("Buy a first home"))||
                    (propertyTypeone.equals("Refinance a loan"))||
                    (propertyTypeone.equals("Borrow against owned property"))
            ){
                cfd.checkHeader("Let's talk about the property");
                cfd.clickRadios(propertyTypeone+","+propertyLive+","+"Apartment","");
                cfd.clickButton("Continue");
                if(propertyTypeone.equals("Buy a first home")){
                    if(propertyLive.equals("A home to live in")){
                        cfd.checkHeader("Australian Government 5% Deposit Scheme");
                        cfd.clickRadio("Yes","");
                        cfd.clickButton("Continue");

                        cfd.checkHeader("Which Scheme are you interested in");
                        cfd.clickTheCardAndClickOn("GENERAL STREAM","Select");
                        cfd.clickButton("Continue");


                    }
                    cfd.checkHeader("Property Details");
                    cfd.clickRadios("No,New,20 yrs,Fortnightly","");
                    cfd.userFillsTextboxes("What is the estimated purchase price:500000;How much would you like to borrow:200000;How much deposit:300000","");
                    cfd.clickButton("Continue");

                    cfd.checkHeader("Let's select your product features");
                    cfd.clickRadios(interesType+","+repaymentTYpe,"");
                    cfd.clickButton("Continue");

                    cfd.checkHeader("Let's select a loan that suits you");
                    if(interesType.contains("Fixed")){
                        cfd.clickRadios("Yes","");
                    }
                    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(co.getCard(loanProductName,"Select"))));
                    interestRate = driver.findElement(By.xpath(getInterstRate(loanProductName,"Interest rate"))).getText().trim();
                    comparisonRate = driver.findElement(By.xpath(getInterstRate(loanProductName,"Comparison rate"))).getText().trim();
                    features = getFeatures(loanProductName);
                    driver.findElement(By.xpath(getInterestURL(loanProductName))).click();
                    url = gu.getWindows();
//                    wait.until(ExpectedConditions.visibilityOfElementLocated(iframe));
//                    driver.switchTo().frame(driver.findElement(iframe));

                    //////////////////////////////
                    cfd.clickButton("back");
                    cfd.checkHeader("Let's select your product features");

                    cfd.clickButton("back");
                    cfd.checkHeader("Property Details");

                    if(propertyLive.equals("A home to live in")){
                        cfd.clickButton("back");
                        cfd.checkHeader("Which Scheme are you interested in");

                        cfd.clickButton("back");
                        cfd.checkHeader("Australian Government 5% Deposit Scheme");


                    }
                    Thread.sleep(10000);


                }else if(propertyTypeone.equals("Refinance a loan")){
                    cfd.checkHeader("Let's talk about the loan");
                    cfd.userFillsSuggestionBoxes("Specify the property address:221","");
                    cfd.clickRadioOptions("Do you need additional fund:No;Select your preferred loan:30;Select your repayment:Weekly","");
                    cfd.userFillsTextboxes("What is the outstanding balance:5000000;How much did you pay:200000","");
                    cfd.clickButton("Continue");

                    cfd.checkHeader("Let's select your product features");
                    cfd.clickRadios(interesType+","+repaymentTYpe,"");
                    cfd.clickButton("Continue");

                    cfd.checkHeader("Let's select a loan that suits you");
                    if(interesType.contains("Fixed")){
                        cfd.clickRadios("Yes","");
                    }
                    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(co.getCard(loanProductName,"Select"))));
                    interestRate = driver.findElement(By.xpath(getInterstRate(loanProductName,"Interest rate"))).getText().trim();
                    comparisonRate = driver.findElement(By.xpath(getInterstRate(loanProductName,"Comparison rate"))).getText().trim();
                    features = getFeatures(loanProductName);
                    driver.findElement(By.xpath(getInterestURL(loanProductName))).click();
                    url = gu.getWindows();
//                    wait.until(ExpectedConditions.visibilityOfElementLocated(iframe));
//                    driver.switchTo().frame(driver.findElement(iframe));

                    //////////////////////////////
                    cfd.clickButton("back");
                    cfd.checkHeader("Let's select your product features");

                    cfd.clickButton("back");
                    cfd.checkHeader("Let's talk about the loan");


                }else {
                    cfd.checkHeader("Let's talk about the loan");
                    cfd.clickRadios("No,New,20 yrs,Fortnightly","");
                    cfd.userFillsTextboxes("What is the estimated purchase price:500000;How much would you like to borrow:200000;How much deposit:300000","");
                    cfd.clickButton("Continue");

                    cfd.checkHeader("Let's select your product features");
                    cfd.clickRadios(interesType+","+repaymentTYpe,"");
                    cfd.clickButton("Continue");

                    cfd.checkHeader("Let's select a loan that suits you");
                    if(interesType.contains("Fixed")){
                        cfd.clickRadios("Yes","");
                    }
                    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(co.getCard(loanProductName,"Select"))));
                    interestRate = driver.findElement(By.xpath(getInterstRate(loanProductName,"Interest rate"))).getText().trim();
                    comparisonRate = driver.findElement(By.xpath(getInterstRate(loanProductName,"Comparison rate"))).getText().trim();
                    features = getFeatures(loanProductName);
                    driver.findElement(By.xpath(getInterestURL(loanProductName))).click();
                    url = gu.getWindows();
//                    wait.until(ExpectedConditions.visibilityOfElementLocated(iframe));
//                    driver.switchTo().frame(driver.findElement(iframe));

                    //////////////////////////////
                    cfd.clickButton("back");
                    cfd.checkHeader("Let's select your product features");

                    cfd.clickButton("back");
                    cfd.checkHeader("Let's talk about the loan");
                }
                cfd.clickButton("back");
                cfd.checkHeader("Let's talk about the property");
            }
            gu.gncInterestImport(comparisonRate,"Actual comparisonRate","writeCell",i);
            gu.gncInterestImport(interestRate,"Actual interestRate","writeCell",i);
            gu.gncInterestImport(url,"actualURL","writeCell",i);
            gu.gncInterestImport(features,"actualFeatures","writeCell",i);

            interestRate = "";
            comparisonRate = "";
            url = "";
            features = "";

        }
    }


}
