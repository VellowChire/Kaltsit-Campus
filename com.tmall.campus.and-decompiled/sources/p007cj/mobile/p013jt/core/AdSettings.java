package p007cj.mobile.p013jt.core;

import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.util.List;
import p007cj.mobile.p013jt.common.cryptor.C2149e;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.common.utils.C2336n0;

/* JADX INFO: loaded from: classes.dex */
public class AdSettings {

    /* JADX INFO: renamed from: a */
    public static String f3476a = null;

    /* JADX INFO: renamed from: b */
    public static String f3477b = null;

    /* JADX INFO: renamed from: c */
    public static boolean f3478c = true;

    /* JADX INFO: renamed from: d */
    public static boolean f3479d = false;

    /* JADX INFO: renamed from: e */
    public static boolean f3480e = true;

    /* JADX INFO: renamed from: f */
    public static boolean f3481f = true;

    /* JADX INFO: renamed from: g */
    public static boolean f3482g = true;

    /* JADX INFO: renamed from: h */
    public static boolean f3483h = true;

    /* JADX INFO: renamed from: i */
    public static boolean f3484i = true;

    /* JADX INFO: renamed from: j */
    public static boolean f3485j = true;

    /* JADX INFO: renamed from: k */
    public static boolean f3486k = true;

    /* JADX INFO: renamed from: l */
    public static boolean f3487l = true;

    /* JADX INFO: renamed from: m */
    public static JuTuiLocation f3488m = null;

    /* JADX INFO: renamed from: n */
    public static String f3489n = "";

    /* JADX INFO: renamed from: o */
    public static String f3490o = "";

    /* JADX INFO: renamed from: p */
    public static String f3491p = "";

    /* JADX INFO: renamed from: q */
    public static String f3492q = "";

    /* JADX INFO: renamed from: r */
    public static List f3493r;

    public static String getAppId() {
        return f3476a;
    }

    public static String getToken() {
        return f3477b;
    }

    public static void init(JuTuiPrivacyController juTuiPrivacyController) {
        StringBuilder sb = new StringBuilder("--- AdSetting init");
        sb.append(juTuiPrivacyController != null);
        C2168a.m1335a(sb.toString());
        if (juTuiPrivacyController != null) {
            f3480e = juTuiPrivacyController.isCanUseLocation();
            f3481f = juTuiPrivacyController.isCanUsePhoneState();
            f3482g = juTuiPrivacyController.isCanUseAndroidId();
            f3483h = juTuiPrivacyController.isCanGetOaid();
            f3484i = juTuiPrivacyController.isCanGetMacAddress();
            f3485j = juTuiPrivacyController.isCanUseWriteExternal();
            f3486k = juTuiPrivacyController.isCanGetAppList();
            f3487l = juTuiPrivacyController.isCanUseWifiState();
            JuTuiLocation location = juTuiPrivacyController.getLocation();
            f3488m = location;
            if (location != null) {
                C2336n0.m1535a(location.getLatitude(), f3488m.getLongitude());
            }
            C2149e.m1317a(juTuiPrivacyController.getDevImei());
            f3489n = juTuiPrivacyController.getMacAddress();
            f3490o = juTuiPrivacyController.getAndroidId();
            String oaid = juTuiPrivacyController.getOaid();
            f3491p = oaid;
            f3492q = C2149e.m1317a(oaid);
            f3493r = juTuiPrivacyController.getAppList();
            C2168a.m1335a("---权限：readPhoneState：" + f3481f + "     isCanUseLocation：" + f3480e + "     isCanUseAndroidId：" + f3482g + "     isCanUseOaid：" + f3483h + TextNode.PADDING_TEXT + f3491p + "     isCanUseMacAddress：" + f3487l + "     isCanUseWifiState：" + f3484i + "     isCanUseWriteExternal：" + f3485j + "     isCanAppList：" + f3486k);
        }
    }

    public static boolean isDebug() {
        return f3479d;
    }

    public static boolean needPersonalRecommend() {
        return f3478c;
    }

    public static void setAppId(String str) {
        f3476a = str;
    }

    public static void setNeedPersonalRecommend(boolean z) {
        f3478c = z;
    }

    public static void setToken(String str) {
        f3477b = str;
    }
}
