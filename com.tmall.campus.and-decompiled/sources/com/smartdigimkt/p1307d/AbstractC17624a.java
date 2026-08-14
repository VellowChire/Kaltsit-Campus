package com.smartdigimkt.p1307d;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.anythink.core.common.p157m.C4902f;
import com.smartdigimkt.p1311d3.C17710a;
import com.smartdigimkt.p1311d3.C17722m;
import com.smartdigimkt.p1311d3.RunnableC17717h;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1440y2.AbstractC19223a;
import com.smartdigimkt.p1440y2.AbstractC19230h;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19244h;
import com.smartdigimkt.sdk.core.bridge.entity.DeviceInfoEntity;
import java.io.File;
import java.util.ArrayList;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: renamed from: com.smartdigimkt.d.a */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC17624a {

    /* JADX INFO: renamed from: a */
    public static String f65347a = "";

    /* JADX INFO: renamed from: b */
    public static String f65348b = "";

    /* JADX INFO: renamed from: c */
    public static String f65349c = "";

    /* JADX INFO: renamed from: d */
    public static String f65350d = "";

    /* JADX INFO: renamed from: e */
    public static String f65351e = "";

    /* JADX INFO: renamed from: f */
    public static String f65352f = "";

    /* JADX INFO: renamed from: g */
    public static String f65353g = null;

    /* JADX INFO: renamed from: h */
    public static boolean f65354h = false;

    /* JADX INFO: renamed from: i */
    public static boolean f65355i = false;

    /* JADX INFO: renamed from: j */
    public static boolean f65356j = false;

    /* JADX INFO: renamed from: k */
    public static boolean f65357k = false;

    /* JADX INFO: renamed from: l */
    public static String f65358l = "";

    /* JADX INFO: renamed from: m */
    public static String f65359m = "";

    /* JADX INFO: renamed from: a */
    public static synchronized String m76595a(Context context) {
        String str = f65353g;
        if (str != null) {
            return str;
        }
        try {
            f65353g = Settings.Secure.getString(context.getContentResolver(), "android_id");
        } catch (Exception unused) {
        }
        if (f65353g == null) {
            f65353g = "";
        }
        return f65353g;
    }

    /* JADX INFO: renamed from: b */
    public static synchronized String m76597b(Context context) {
        if (C19229g.m78213f().m78221a("imei")) {
            return "";
        }
        if (!TextUtils.isEmpty(f65348b)) {
            return f65348b;
        }
        if (!AbstractC19230h.f70896e && !C19229g.m78213f().f70877l) {
            return "";
        }
        DeviceInfoEntity deviceInfoEntity = AbstractC19244h.f70957d0;
        if (deviceInfoEntity != null) {
            String imei = deviceInfoEntity.getImei();
            f65348b = imei;
            if (!TextUtils.isEmpty(imei)) {
                return f65348b;
            }
        }
        if (!f65354h && TextUtils.isEmpty(f65348b)) {
            try {
                if (ContextCompat.checkSelfPermission(context, "android.permission.READ_PHONE_STATE") == 0) {
                    f65348b = AbstractC17626c.m76604a(context);
                    f65354h = true;
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return f65348b;
    }

    /* JADX INFO: renamed from: c */
    public static synchronized String m76599c(Context context) {
        if (C19229g.m78213f().m78221a("mac")) {
            return "";
        }
        if (!TextUtils.isEmpty(f65347a)) {
            return f65347a;
        }
        DeviceInfoEntity deviceInfoEntity = AbstractC19244h.f70957d0;
        if (deviceInfoEntity != null) {
            String mac = deviceInfoEntity.getMac();
            f65347a = mac;
            if (!TextUtils.isEmpty(mac)) {
                return f65347a;
            }
        }
        if (!AbstractC19230h.f70896e && !C19229g.m78213f().f70877l) {
            return "";
        }
        if (!f65355i && TextUtils.isEmpty(f65347a)) {
            f65347a = AbstractC17627d.m76607a(context);
            f65355i = true;
        }
        return f65347a;
    }

    /* JADX INFO: renamed from: d */
    public static void m76600d(Context context) {
        String str;
        File file;
        f65347a = m76599c(context);
        f65348b = m76597b(context);
        f65349c = AbstractC19244h.m78306w();
        String[] strArrM76602a = AbstractC17625b.m76602a(AbstractC19244h.m78272f(context));
        if (strArrM76602a != null && strArrM76602a.length == 2) {
            f65350d = strArrM76602a[0];
            f65351e = strArrM76602a[1];
        }
        try {
            file = new File("/data/data");
        } catch (Throwable unused) {
        }
        if (file.exists()) {
            str = (file.lastModified() / 1000) + ".000000000";
        } else {
            str = "";
        }
        f65352f = str;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C17710a(AbstractC19223a.f70840f, "vivo_ver"));
        if (Build.VERSION.SDK_INT >= 29) {
            arrayList.add(new C17710a(AbstractC19223a.f70838d, "oppo_ver"));
        } else {
            arrayList.add(new C17710a(AbstractC19223a.f70839e, "oppo_ver"));
        }
        arrayList.add(new C17710a(AbstractC19223a.f70837c, "xiaomi_ver"));
        arrayList.add(new C17710a(AbstractC19223a.f70835a, "honor_ver"));
        arrayList.add(new C17710a(AbstractC19223a.f70841g, "honor_v2_ver"));
        C17722m c17722mM76626b = C17722m.m76626b();
        c17722mM76626b.getClass();
        if (!C19229g.m78213f().m78221a(C4902f.f15184bG) && arrayList.size() > 0) {
            C19202e.m78157a().m78163a(new RunnableC17717h(c17722mM76626b, arrayList), Math.max(0L, AbstractC19230h.f70899h), 2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m76594a() {
        String strM78304v = AbstractC19244h.m78304v();
        String str = Build.MANUFACTURER;
        String lowerCase = str != null ? str.toLowerCase() : "";
        if (!strM78304v.contains("xiaomi") && !strM78304v.contains("redmi") && !lowerCase.contains("xiaomi") && !lowerCase.contains("redmi")) {
            if (!strM78304v.contains(AgooConstants.MESSAGE_SYSTEM_SOURCE_HUAWEI) && !lowerCase.contains(AgooConstants.MESSAGE_SYSTEM_SOURCE_HUAWEI)) {
                if (!strM78304v.contains("oppo") && !lowerCase.contains("oppo")) {
                    if (strM78304v.contains("vivo") || lowerCase.contains("vivo")) {
                        return AbstractC19223a.f70840f;
                    }
                    return (strM78304v.contains("honor") || lowerCase.contains("honor") || strM78304v.contains("hihonor") || lowerCase.contains("hihonor")) ? AbstractC19223a.f70841g : "";
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    return AbstractC19223a.f70838d;
                }
                return AbstractC19223a.f70839e;
            }
            return AbstractC19223a.f70835a;
        }
        return AbstractC19223a.f70837c;
    }

    /* JADX INFO: renamed from: b */
    public static String m76596b() {
        String str = "";
        if (C19229g.m78213f().m78221a("imsi")) {
            return "";
        }
        if (!TextUtils.isEmpty(f65359m)) {
            return f65359m;
        }
        DeviceInfoEntity deviceInfoEntity = AbstractC19244h.f70957d0;
        if (deviceInfoEntity != null) {
            String imsi = deviceInfoEntity.getImsi();
            f65359m = imsi;
            if (!TextUtils.isEmpty(imsi)) {
                return f65359m;
            }
        }
        if (!AbstractC19230h.f70896e && !C19229g.m78213f().f70877l) {
            return "";
        }
        if (!f65357k && TextUtils.isEmpty(f65359m)) {
            try {
                if (ContextCompat.checkSelfPermission(C19229g.m78213f().m78225d(), "android.permission.READ_PHONE_STATE") == 0) {
                    synchronized (AbstractC17625b.class) {
                        try {
                            if (!f65357k) {
                                try {
                                    TelephonyManager telephonyManager = (TelephonyManager) C19229g.m78213f().m78225d().getSystemService("phone");
                                    if (telephonyManager != null) {
                                        String subscriberId = telephonyManager.getSubscriberId();
                                        if (subscriberId != null) {
                                            str = subscriberId;
                                        }
                                    }
                                } catch (Throwable unused) {
                                }
                                f65359m = str;
                                f65357k = true;
                            }
                        } finally {
                        }
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return f65359m;
    }

    /* JADX INFO: renamed from: c */
    public static synchronized String m76598c() {
        if (C19229g.m78213f().m78221a("wifi_name")) {
            return "";
        }
        if (!TextUtils.isEmpty(f65358l)) {
            return f65358l;
        }
        DeviceInfoEntity deviceInfoEntity = AbstractC19244h.f70957d0;
        if (deviceInfoEntity != null) {
            String ssid = deviceInfoEntity.getSsid();
            f65358l = ssid;
            if (!TextUtils.isEmpty(ssid)) {
                return f65358l;
            }
        }
        if (!AbstractC19230h.f70896e && !C19229g.m78213f().f70877l) {
            return "";
        }
        if (!f65356j && TextUtils.isEmpty(f65358l)) {
            f65358l = AbstractC17625b.m76603b(C19229g.m78213f().m78225d());
            f65356j = true;
        }
        return f65358l;
    }
}
