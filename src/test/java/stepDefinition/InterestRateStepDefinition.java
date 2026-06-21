package stepDefinition;

import io.cucumber.java.en.And;
import pageObjects.GNCInterestRate;
import managers.PageObjectManager;
import utils.GenericUtils;
import services.ReportService;
import context.TestContextSetup;
import managers.UtilityManager;

import java.io.IOException;

public class InterestRateStepDefinition {
    PageObjectManager pageObjectManager;
    ComponentFunctionalityStepDefinition cfd;
    GenericUtils gu;
    GNCInterestRate gir;
    TestContextSetup tc;
    UtilityManager utilityManager;
    ReportService reportService;

    public InterestRateStepDefinition(TestContextSetup tc, ComponentFunctionalityStepDefinition cfd) {
        this.tc = tc;
        this.pageObjectManager = tc.getPageObjectManager();
        this.cfd = cfd;
        this.utilityManager = tc.getUtilityManager();
        this.reportService = tc.getReportService();
    }

    @And("Check the InterestCards belonging to {string} and update in {string}")
    public void checkTheInterestCardsBelongingToAndUpdateIn(String product, String isSameReport) throws IOException, InterruptedException {
        gir = pageObjectManager.getGNCInterestRate();
        gu = utilityManager.getUtils();
        if(isSameReport.equalsIgnoreCase("Yes")){
            reportService.copyColumn("Data","Actual comparisonRate");
            reportService.copyColumn("Data","Actual interestRate");
            reportService.copyColumn("Data","actualURL");
            reportService.copyColumn("Data","actualFeatures");
        }
        try{
            gir.gncExcelReader(cfd,gu,product);
        }catch (IOException e){
            throw new RuntimeException(e);
        }
    }
}
