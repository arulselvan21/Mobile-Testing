package utils;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BaseClass;
import io.appium.java_client.AppiumBy;

public class AppiumUtils extends BaseClass {
	WebDriverWait wait = new WebDriverWait(driver,
			Duration.ofSeconds(20));

	// CLICK

	public void click(By locator) {

		driver.findElement(locator).click();
	}

	// SEND KEYS

	public void type(By locator, String text) {

		driver.findElement(locator).sendKeys(text);
	}

	// CLEAR

	public void clear(By locator) {

		driver.findElement(locator).clear();
	}

	// GET TEXT

	public String getText(By locator) {

		return driver.findElement(locator).getText();
	}

	// IS DISPLAYED

	public boolean isDisplayed(By locator) {

		return driver.findElement(locator).isDisplayed();
	}

	// IS ENABLED

	public boolean isEnabled(By locator) {

		return driver.findElement(locator).isEnabled();
	}

	// IS SELECTED

	public boolean isSelected(By locator) {

		return driver.findElement(locator).isSelected();
	}

	// GET ATTRIBUTE

	public String getAttribute(By locator,
			String attribute) {

		return driver.findElement(locator)
				.getAttribute(attribute);
	}

	// WAIT FOR VISIBILITY

	public void waitForVisibility(By locator) {

		wait.until(ExpectedConditions
				.visibilityOfElementLocated(locator));
	}

	// WAIT FOR CLICKABLE

	public void waitForClickable(By locator) {

		wait.until(ExpectedConditions
				.elementToBeClickable(locator));
	}

	// WAIT FOR TEXT

	public void waitForText(By locator,
			String text) {

		wait.until(ExpectedConditions
				.textToBePresentInElementLocated(
						locator,
						text));
	}

	// WAIT FOR INVISIBILITY

	public void waitForInvisibility(By locator) {

		wait.until(ExpectedConditions
				.invisibilityOfElementLocated(locator));
	}

	// IMPLICIT WAIT

	public void implicitWait(int seconds) {

		driver.manage()
				.timeouts()
				.implicitlyWait(
						Duration.ofSeconds(seconds));
	}

	// GET TITLE

	public String getTitle() {

		return driver.getTitle();
	}

	// GET CURRENT URL

	public String getCurrentUrl() {

		return driver.getCurrentUrl();
	}

	// OPEN URL

	public void openUrl(String url) {

		driver.get(url);
	}

	// BACK

	public void back() {

		driver.navigate().back();
	}

	// FORWARD

	public void forward() {

		driver.navigate().forward();
	}

	// REFRESH

	public void refresh() {

		driver.navigate().refresh();
	}

	// MAXIMIZE

	public void maximize() {

		driver.manage().window().maximize();
	}

	// MINIMIZE

	public void minimize() {

		driver.manage().window().minimize();
	}

	// CLOSE

	public void close() {

		driver.close();
	}

	// QUIT

	public void quitDriver() {

		driver.quit();
	}

	// FIND ELEMENT

	public WebElement findElement(By locator) {

		return driver.findElement(locator);
	}

	// FIND ELEMENTS

	public List<WebElement> findElements(By locator) {

		return driver.findElements(locator);
	}

	// DROPDOWN BY TEXT

	public void selectByText(By locator,
			String text) {

		Select select = new Select(
				driver.findElement(locator));

		select.selectByVisibleText(text);
	}

	// DROPDOWN BY VALUE

	public void selectByValue(By locator,
			String value) {

		Select select = new Select(
				driver.findElement(locator));

		select.selectByValue(value);
	}

	// DROPDOWN BY INDEX

	public void selectByIndex(By locator,
			int index) {

		Select select = new Select(
				driver.findElement(locator));

		select.selectByIndex(index);
	}

	// ALERT ACCEPT

	public void acceptAlert() {

		Alert alert =
				driver.switchTo().alert();

		alert.accept();
	}

	// ALERT DISMISS

	public void dismissAlert() {

		Alert alert =
				driver.switchTo().alert();

		alert.dismiss();
	}

	// ALERT TEXT

	public String getAlertText() {

		Alert alert =
				driver.switchTo().alert();

		return alert.getText();
	}

	// FRAME SWITCH

	public void switchFrame(By locator) {

		driver.switchTo().frame(
				driver.findElement(locator));
	}

	// DEFAULT CONTENT

	public void defaultContent() {

		driver.switchTo().defaultContent();
	}

	// GET WINDOW HANDLE

	public String getWindowHandle() {

		return driver.getWindowHandle();
	}

	// GET ALL WINDOWS

	public Set<String> getWindowHandles() {

		return driver.getWindowHandles();
	}

	// SWITCH WINDOW BY TITLE

	public void switchWindowByTitle(
			String title) {

		Set<String> windows =
				driver.getWindowHandles();

		for (String win : windows) {

			driver.switchTo().window(win);

			if (driver.getTitle()
					.contains(title)) {

				break;
			}
		}
	}

	// ACTION CLICK

	public void actionClick(By locator) {

		Actions act = new Actions(driver);

		act.click(driver.findElement(locator))
				.perform();
	}

	// DOUBLE CLICK

	public void doubleClick(By locator) {

		Actions act = new Actions(driver);

		act.doubleClick(
				driver.findElement(locator))
				.perform();
	}

	// RIGHT CLICK

	public void rightClick(By locator) {

		Actions act = new Actions(driver);

		act.contextClick(
				driver.findElement(locator))
				.perform();
	}

	// MOUSE HOVER

	public void mouseHover(By locator) {

		Actions act = new Actions(driver);

		act.moveToElement(
				driver.findElement(locator))
				.perform();
	}

	// DRAG AND DROP

	public void dragAndDrop(By source,
			By target) {

		Actions act = new Actions(driver);

		act.dragAndDrop(
				driver.findElement(source),
				driver.findElement(target))
				.perform();
	}

	// JAVASCRIPT CLICK

	public void jsClick(By locator) {

		JavascriptExecutor js =
				(JavascriptExecutor) driver;

		js.executeScript(
				"arguments[0].click();",
				driver.findElement(locator));
	}

	// HIGHLIGHT ELEMENT

	public void highlight(By locator) {

		JavascriptExecutor js =
				(JavascriptExecutor) driver;

		js.executeScript(
				"arguments[0].style.border='3px solid red'",
				driver.findElement(locator));
	}

	// SCROLL DOWN

	public void scrollDown() {

		JavascriptExecutor js =
				(JavascriptExecutor) driver;

		js.executeScript(
				"window.scrollBy(0,500)");
	}

	// SCROLL TO TOP

	public void scrollToTop() {

		JavascriptExecutor js =
				(JavascriptExecutor) driver;

		js.executeScript(
				"window.scrollTo(0,0)");
	}

	// SCROLL TO BOTTOM

	public void scrollToBottom() {

		JavascriptExecutor js =
				(JavascriptExecutor) driver;

		js.executeScript(
				"window.scrollTo(0,document.body.scrollHeight)");
	}

	// SCROLL TO ELEMENT

	public void scrollToElement(By locator) {

		JavascriptExecutor js =
				(JavascriptExecutor) driver;

		js.executeScript(
				"arguments[0].scrollIntoView();",
				driver.findElement(locator));
	}


	// MOBILE SCROLL TO TEXT

	public void scrollToText(
			String text) {

		driver.findElement(
				AppiumBy.androidUIAutomator(

						"new UiScrollable(new UiSelector())"
								+ ".scrollIntoView("
								+ "new UiSelector().text(\""
								+ text
								+ "\"));"));
	}

	// HIDE KEYBOARD

	public void hideKeyboard() {

		driver.hideKeyboard();
	}

	// OPEN NOTIFICATIONS

	public void openNotifications() {

		driver.openNotifications();
	}

	

	// INSTALL APP

	public void installApp(
			String path) {

		driver.installApp(path);
	}

	// REMOVE APP

	public void removeApp(
			String packageName) {

		driver.removeApp(packageName);
	}

	// ACTIVATE APP

	public void activateApp(
			String packageName) {

		driver.activateApp(packageName);
	}

	// TERMINATE APP

	public void terminateApp(
			String packageName) {

		driver.terminateApp(packageName);
	}

	
	// APP IN BACKGROUND

	public void appInBackground() {

		driver.runAppInBackground(
				Duration.ofSeconds(5));
	}

	// LOCK DEVICE

	public void lockDevice() {

		driver.lockDevice();
	}

	// UNLOCK DEVICE

	public void unlockDevice() {

		driver.unlockDevice();
	}

	// DEVICE TIME

	public String deviceTime() {

		return driver.getDeviceTime();
	}

	// CHECK APP INSTALLED

	public boolean isAppInstalled(
			String packageName) {

		return driver.isAppInstalled(
				packageName);
	}

	// GET PAGE SOURCE

	public String getPageSource() {

		return driver.getPageSource();
	}


}

