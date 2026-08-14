package com.huawei.hms.opendevice;

import android.content.Context;
import android.text.TextUtils;
import com.ali.user.mobile.register.RegistConstants;
import com.amap.api.services.district.DistrictSearchQuery;
import com.huawei.agconnect.config.AGConnectServicesConfig;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.android.SystemUtils;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.PackageManagerHelper;
import com.huawei.hms.utils.Util;
import java.util.TimeZone;
import java.util.UUID;
import org.android.agoo.common.AgooConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.huawei.hms.opendevice.n */
/* JADX INFO: compiled from: ReportAaidToken.java */
/* JADX INFO: loaded from: classes5.dex */
public class C12690n {

    /* JADX INFO: renamed from: com.huawei.hms.opendevice.n$a */
    /* JADX INFO: compiled from: ReportAaidToken.java */
    public enum a {
        MOBILE("1"),
        PC("2"),
        TABLET("3"),
        TV("4"),
        SOUNDBOX("5"),
        GLASS("6"),
        WATCH("7"),
        VEHICLE("8"),
        OFFICE_DEVICE("9"),
        IOT_DEVICES("10"),
        HEALTHY(AgooConstants.ACK_BODY_NULL),
        ENTERTAINMENT(AgooConstants.ACK_PACK_NULL),
        TRANSPORT_DEVICES(AgooConstants.ACK_FLAG_NULL);


        /* JADX INFO: renamed from: o */
        public String f53486o;

        a(String str) {
            this.f53486o = str;
        }

        /* JADX INFO: renamed from: a */
        public String m57126a() {
            return this.f53486o;
        }
    }

    /* JADX INFO: renamed from: com.huawei.hms.opendevice.n$b */
    /* JADX INFO: compiled from: ReportAaidToken.java */
    public enum b {
        IOS("ios"),
        ANDROID("android"),
        HARMONY("harmony"),
        WINDOWS("windows"),
        EMBED("embed"),
        OTHERS("others");


        /* JADX INFO: renamed from: h */
        public String f53494h;

        b(String str) {
            this.f53494h = str;
        }

        /* JADX INFO: renamed from: a */
        public String m57127a() {
            return this.f53494h;
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m57124c(Context context, String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("timezone", TimeZone.getDefault().getID());
            jSONObject2.put(DistrictSearchQuery.KEYWORDS_COUNTRY, SystemUtils.getLocalCountry());
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("agent_version", new PackageManagerHelper(context).getPackageVersionName("com.huawei.android.pushagent"));
            jSONObject3.put("hms_version", String.valueOf(Util.getHmsVersion(context)));
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("dev_type", a.MOBILE.m57126a());
            jSONObject4.put("dev_sub_type", "phone");
            jSONObject4.put("os_type", b.ANDROID.m57127a());
            jSONObject4.put("os_version", String.valueOf(HwBuildEx.VERSION.EMUI_SDK_INT));
            jSONObject.put("id", UUID.randomUUID().toString());
            jSONObject.put("global", jSONObject2);
            jSONObject.put("push_agent", jSONObject3);
            jSONObject.put("hardware", jSONObject4);
            jSONObject.put("aaid", str);
            jSONObject.put("token", str2);
            jSONObject.put("app_id", AGConnectServicesConfig.fromContext(context).getString("client/app_id"));
            jSONObject.put(RegistConstants.REGION_INFO, AGConnectServicesConfig.fromContext(context).getString(RegistConstants.REGION_INFO));
            return jSONObject.toString();
        } catch (JSONException unused) {
            HMSLog.m57337e("ReportAaidToken", "Catch JSONException.");
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m57125d(Context context, String str, String str2) {
        C12685i c12685iM57107a = C12685i.m57107a(context);
        if (!c12685iM57107a.containsKey("reportAaidAndToken")) {
            HMSLog.m57334d("ReportAaidToken", "It hasn't been reported, this time needs report.");
            return true;
        }
        if (TextUtils.isEmpty(c12685iM57107a.getString("reportAaidAndToken"))) {
            HMSLog.m57337e("ReportAaidToken", "It has been reported, but sp file is empty, this time needs report.");
            return true;
        }
        return !r4.equals(C12694r.m57147a(str2 + str, "SHA-256"));
    }

    /* JADX INFO: renamed from: b */
    public static boolean m57123b(Context context) {
        int packageVersionCode = new PackageManagerHelper(context).getPackageVersionCode("com.huawei.android.pushagent");
        HMSLog.m57334d("ReportAaidToken", "NC version code: " + packageVersionCode);
        return (90101400 <= packageVersionCode && packageVersionCode < 100000000) || packageVersionCode >= 100001301;
    }

    /* JADX INFO: renamed from: a */
    public static void m57117a(Context context, String str) {
        new C12689m(context, str).start();
    }

    /* JADX INFO: renamed from: b */
    public static void m57122b(Context context, String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            HMSLog.m57337e("ReportAaidToken", "Https response is empty.");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("ret", 256);
            if (iOptInt == 0) {
                boolean zSaveString = C12685i.m57107a(context).saveString("reportAaidAndToken", C12694r.m57147a(str3 + str2, "SHA-256"));
                StringBuilder sb = new StringBuilder();
                sb.append("Report success ");
                sb.append(zSaveString ? "and save success." : "but save failure.");
                HMSLog.m57334d("ReportAaidToken", sb.toString());
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Https response body's ret code: ");
            sb2.append(iOptInt);
            sb2.append(", error message: ");
            sb2.append(jSONObject.optString("msg"));
            HMSLog.m57337e("ReportAaidToken", sb2.toString());
        } catch (JSONException unused) {
            HMSLog.m57337e("ReportAaidToken", "Has JSONException.");
        } catch (Exception unused2) {
            HMSLog.m57337e("ReportAaidToken", "Exception occur.");
        }
    }
}
