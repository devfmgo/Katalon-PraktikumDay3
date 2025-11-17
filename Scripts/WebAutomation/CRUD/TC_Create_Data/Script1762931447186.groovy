import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

// Step 1: Open Browser
WebUI.openBrowser('')

// Step 2: Navigate to URL
WebUI.navigateToUrl('https://katalon-demo-cura.herokuapp.com/')

// Step 3: Maximize window
WebUI.maximizeWindow()

// Step 4: Klik tombol Make Appointment
WebUI.click(findTestObject('Page_CURA Healthcare Service/a_We Care About Your Health_btn-make-appointment'))

// Step 5: Input Username
WebUI.setText(findTestObject('Page_CURA Healthcare Service/input_Username_txt-username'), 'John Doe')

// Step 6: Input Password
WebUI.setEncryptedText(findTestObject('Page_CURA Healthcare Service/input_Password_txt-password'), 'g3/DOGG74jC3Flrr3yH+3D/yKbOqqUNM')

// Step 7: Klik Login Button
WebUI.click(findTestObject('Page_CURA Healthcare Service/button_Password_btn-login'))

// Step 8: Delay untuk memastikan page loaded
WebUI.delay(2)

// Step 9: Select Facility
WebUI.selectOptionByValue(findTestObject('Page_CURA Healthcare Service/select_Facility_combo_facility'), 'Hongkong CURA Healthcare Center', 
    false)

// Step 10: Check Apply for readmission
WebUI.check(findTestObject('Page_CURA Healthcare Service/input_Apply for hospital readmission_chk_ho_9218d5'))

// Step 11: Select Healthcare Program - Medicaid
WebUI.click(findTestObject('Page_CURA Healthcare Service/input_Medicaid_radio_program_medicaid'))

// Step 12: Input Visit Date
WebUI.setText(findTestObject('Page_CURA Healthcare Service/input_Visit Date (Required)_txt_visit_date'), '15/12/2024')

// Step 13: Input Comment
WebUI.setText(findTestObject('Page_CURA Healthcare Service/textarea_Comment_txt_comment'), 'Automated test appointment - Create data testing')

// Step 14: Klik Book Appointment Button
WebUI.click(findTestObject('Page_CURA Healthcare Service/button_Comment_btn-book-appointment'))

// Step 15: Delay untuk proses booking
WebUI.delay(2)

// Assertion 1: Verify Confirmation Page
WebUI.verifyTextPresent('Appointment Confirmation', false)

// Assertion 2: Verify Facility
WebUI.verifyElementText(findTestObject('Page_CURA Healthcare Service/p_Facility_facility'), 'Hongkong CURA Healthcare Center')

// Assertion 3: Verify Date
WebUI.verifyElementText(findTestObject('Page_CURA Healthcare Service/p_Visit Date_visit_date'), '15/12/2024')

// Contoh penggunaan delay
WebUI.click(findTestObject('btn_Submit'))

WebUI.delay(2 // Tunggu 2 detik
    )

WebUI.verifyTextPresent('Success', false)

