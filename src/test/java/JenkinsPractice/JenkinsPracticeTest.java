package JenkinsPractice;

import org.testng.annotations.Test;

public class JenkinsPracticeTest {
	@Test
	public void jenkinsPracticeTest() {
		System.out.println("Hii Jenkins");
		String value = System.getProperty("Namskara");
		System.out.println(value);
	}

}
