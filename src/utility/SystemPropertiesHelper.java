package utility;

import java.awt.Toolkit;

/**
 * Class used to get some information about the system where tha application run.
 */
public final class SystemPropertiesHelper {

    /**
     * The widht resolution.
     */
    public static final int WIDTH_RESOLUTION = (int) Toolkit.getDefaultToolkit().getScreenSize().getWidth();

    /**
     * The height resolution.
     */
    public static final int HEIGHT_RESOLUTION = (int) Toolkit.getDefaultToolkit().getScreenSize().getHeight();

    private SystemPropertiesHelper() {

    }
}
