package de.backend.app.utility;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigLoader extends E2ELogger{

    private String googleAccessToken;
    private String googleuserId;
    
    private String guestAccessToken;
    private String guestUserId;
    
    private boolean browserHeadless;
    
    
    private static String pdfFilePath;
    private static String NotPdfFilePath;
    private static String LargePdfFilePath;

    private static String ImagePath;
    private static String ImagesPaths;


    private static String dashboardDomian;

    private final String environment;
    
    public ConfigLoader() {
        this.environment = System.getProperty("env", "dev");
        loadProperties();
    }

    public void loadProperties() {
        String filename = "config." + environment + ".properties";
        System.out.println("❌ Could not find config file: " + filename);
        try (InputStream input = getClass().getClassLoader().getResourceAsStream(filename)) {
            Properties prop = new Properties();

            if (input == null) {
                System.out.println("Sorry, unable to find config.properties");
                return;
            }

            prop.load(input);
            googleAccessToken = prop.getProperty("googleAccessToken");
            googleuserId = prop.getProperty("googleUserId");
            guestAccessToken = prop.getProperty("guestAccessToken");
            guestUserId = prop.getProperty("guestUserId");
            pdfFilePath = prop.getProperty("PdfFilePath");
            NotPdfFilePath= prop.getProperty("NotPdfFilePath");
            LargePdfFilePath= prop.getProperty("LargePdfFilePath");
            ImagePath=prop.getProperty("ImagePath");
            ImagesPaths=prop.getProperty("ArrayOfImages");
            browserHeadless = Boolean.parseBoolean(prop.getProperty("browserHeadless"));
            dashboardDomian = prop.getProperty("dashboardDomian");
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

	public String getGoogleAccessToken() {
		return googleAccessToken;
	}

	public String getGoogleuserId() {
		return googleuserId;
	}

	public String getGuestAccessToken() {
		return guestAccessToken;
	}

	public String getGuestUserId() {
		return guestUserId;
	}

    public static String getPdfFilePath() {

        return pdfFilePath;
    }

    public static String getNotPdfFilePath() {
        return NotPdfFilePath;
    }

    public static String getLargePdfFilePath() {
        return LargePdfFilePath;
    }

	public boolean isBrowserHeadless() {
		return browserHeadless;
	}

    public static String getImagePath() {
        return ImagePath;
    }

    public static String[] getImagesPaths() {
        return ImagesPaths.split(",");
    }

    public static String getDashboardDomian() {
        return dashboardDomian;
    }

    public static void setDashboardDomian(String dashboardDomian) {
        ConfigLoader.dashboardDomian = dashboardDomian;
    }
}
