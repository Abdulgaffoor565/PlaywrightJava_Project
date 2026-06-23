package pages;

import com.microsoft.playwright.Page;

public class HomePage {

	private final Page page;
	private final String timeLink = "//a[normalize-space()='']";

	public HomePage(Page page) {
		this.page = page;
	}

	public void clicktimeLink() {
		page.click(timeLink);
	}
}
