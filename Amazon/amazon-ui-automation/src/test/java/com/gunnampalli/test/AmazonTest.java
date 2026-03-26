package com.gunnampalli.test;

import java.util.Map;

import org.assertj.core.api.Assertions;
import org.testng.annotations.Test;

import com.gunnampalli.annotations.FrameworkAnnotation;
import com.gunnampalli.enums.CategoryType;
import com.gunnampalli.pages.AmazonTopMenuPage;
import com.gunnampalli.pages.YourAccount;

public class AmazonTest extends BaseTest{

	@FrameworkAnnotation(authors= {"gunnampalli","rajesh","John"},categories = {CategoryType.SMOKE,CategoryType.SANITY,CategoryType.INTEGRATION})
	@Test
	public void amazonTest(Map<String,String> map)
	{
		String title = new AmazonTopMenuPage()
				.clickTopMenuSeller()
				.clickTopMenuBestSellers()
				.clickTopMenuTodaysDeals()
				.clickTopMenuMobile()
				.clickTopMenuNewReleases()
				.clickTopMenuCustomerServices()
				.clickTopMenuPrime()
				.clickTopMenuElectronics()
				//				.clickTopMenuFashion()
				//				.clickTopMenuHomeKitchen()
				//				.clickTopMenuAmazonPay()
				//				.clickTopMenuBooks()
				.clickAccountDropDown()
				.clickYourAccount()
				.clickYourOrders()
				.getWebPageTitle();

		Assertions.assertThat(title).isNotBlank().isNotEmpty();
	}

	@FrameworkAnnotation(authors = {"paramesh"}, categories = {CategoryType.SMOKE,CategoryType.SANITY})
	@Test
	public void updateAndValidateLocationWithPincode(Map<String,String> map)
	{
		AmazonTopMenuPage obj = new AmazonTopMenuPage().clickLocationUsingPincode().updatePincode(map.get("pincode")).applyPincode();
		Boolean isErrorDisplayed = obj.isPincodeErrorDisplayed();

		System.out.println("is Error Displayed : "+isErrorDisplayed);

		
		if (Boolean.TRUE.equals(isErrorDisplayed)) {
			obj.closePincodeWindow();
			System.out.println("Clicked Close window");
			Assertions.assertThat(isErrorDisplayed).isTrue();
		} 

		if(Boolean.FALSE.equals(isErrorDisplayed))
		{
			String verifyPincode = obj.validateCurrentLocation();
			System.out.println("Current Location from WebSite is : "+verifyPincode);
			Assertions.assertThat(verifyPincode).contains(map.get("location"));
		}

	}

	@FrameworkAnnotation(authors= {"Rajesh"},categories = {CategoryType.SMOKE})
	@Test
	public void searchText(Map<String,String> map)
	{
		Boolean result = new AmazonTopMenuPage().searchInputText(map.get("searchtext")).clickSearchButton().validateSearchText(map.get("searchtext"));
		Assertions.assertThat(result).isTrue();
	}

	@FrameworkAnnotation(authors= {"ParameshwarReddy"},categories = {CategoryType.SMOKE})
	@Test
	public void validateSearchDropDown(Map<String,String> map)
	{
		new AmazonTopMenuPage().chooseSearchBarDropDown(map.get("searchdropdown"));
	}

	@FrameworkAnnotation(authors= {"Shyam"},categories = {CategoryType.SMOKE})
	@Test
	public void chooseLangugae(Map<String,String> map)
	{
		new AmazonTopMenuPage().clickToChooseLanaguage().chooseLanagagueByValue(map.get("language")).chooseLanagagueByValue("language");
	}
	@FrameworkAnnotation(authors= {"Srikanth"},categories = {CategoryType.SMOKE})
	@Test
	public void validateCartButton(Map<String,String> map)
	{
		new AmazonTopMenuPage().clickCart();
	}

	@FrameworkAnnotation(authors= {"Srikanth"},categories = {CategoryType.SMOKE})
	@Test
	public void validateMobileSubMenu(Map<String,String> map)
	{
		new AmazonTopMenuPage().clickTopMenuMobile().clickTopSubMenuLaptopandAccessories().clickTopSubMenuKeyBoard();
	}

	@FrameworkAnnotation(authors = {"Prakash"},categories = {CategoryType.SMOKE})
	@Test
	public void validateCartLabel(Map<String,String> map)
	{
		int cartCount = new AmazonTopMenuPage().clickCart().getCartCount();
		if(cartCount == 0)
		{
			String label = new YourAccount().validateCartEmptyLabel();
			Assertions.assertThat(label.equals(" Your Amazon Cart is empty "));

		}
	}
}
