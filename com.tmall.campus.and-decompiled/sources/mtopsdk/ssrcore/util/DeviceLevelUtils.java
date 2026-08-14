package mtopsdk.ssrcore.util;

/* JADX INFO: loaded from: classes8.dex */
public class DeviceLevelUtils {
    private static final String LEVEL_HIGH = "high";
    private static final String LEVEL_LOW = "low";
    private static final String LEVEL_MID = "medium";
    private static final String LEVEL_UNKNOWN = "unknown";

    public static String getDeviceLevelStr(int i) {
        if (i == 1) {
            return "high";
        }
        if (i == 2) {
            return "medium";
        }
        if (i == 3) {
            return "low";
        }
        return "unknown";
    }
}
