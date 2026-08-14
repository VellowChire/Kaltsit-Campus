package p007cj.mobile.p015wm.permission;

import android.text.TextUtils;
import com.alipay.sdk.p048m.p053c.C3657a;

/* JADX INFO: loaded from: classes.dex */
public class RomHelper {
    public static final String MANUFACTURER_HONOR = "HONOR";
    public static final String MANUFACTURER_HUAWEI = "HUAWEI";
    public static final String MANUFACTURER_KNOWN = "KNOWN";
    public static final String MANUFACTURER_OPPO = "OPPO";
    public static final String MANUFACTURER_VIVO = "VIVO";
    public static final String MANUFACTURER_XIAOMI = "XIAOMI";

    public static String getManufacturer() {
        return isMiui() ? "XIAOMI" : isColorOs() ? "OPPO" : isOriginOs() ? "VIVO" : isEmui() ? "HUAWEI" : isMagicOs() ? MANUFACTURER_HONOR : MANUFACTURER_KNOWN;
    }

    public static String getSystemProperty(String str) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getDeclaredMethod("get", String.class).invoke(null, str);
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    public static boolean isColorOs() {
        return (TextUtils.isEmpty(getSystemProperty("ro.build.version.oplusrom")) && TextUtils.isEmpty(getSystemProperty("ro.build.version.opporom")) && !getSystemProperty("ro.build.product").toLowerCase().contains("coloros")) ? false : true;
    }

    public static boolean isEmui() {
        return !TextUtils.isEmpty(getSystemProperty("ro.build.hw_emui_api_level"));
    }

    public static boolean isMagicOs() {
        return (TextUtils.isEmpty(getSystemProperty("ro.build.version.magic")) && TextUtils.isEmpty(getSystemProperty("ro.magik.version")) && TextUtils.isEmpty(getSystemProperty("ro.honor.magic.version")) && !getSystemProperty(C3657a.f4932a).toLowerCase().contains("magic") && !getSystemProperty("ro.build.display.id").toLowerCase().contains("magic")) ? false : true;
    }

    public static boolean isMiui() {
        return !TextUtils.isEmpty(getSystemProperty("ro.miui.ui.version.name"));
    }

    public static boolean isOriginOs() {
        return !TextUtils.isEmpty(getSystemProperty("ro.vivo.os.build.display.id"));
    }
}
