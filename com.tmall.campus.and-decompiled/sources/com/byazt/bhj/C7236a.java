package com.byazt.bhj;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import androidx.annotation.Nullable;
import com.ali.user.mobile.register.RegistConstants;
import com.byazt.aze.C7132fo;
import com.byazt.aze.C7133g;
import com.byazt.aze.C7136ju;
import com.byazt.aze.C7141t;
import com.byazt.p348ek.C7642vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p545nl.PluginConstants;
import com.byazt.p549nr.BaseConstants;
import com.byazt.p581pe.C9454y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.huawei.hms.adapter.internal.CommonCode;
import com.taobao.android.weex_framework.common.MUSConfig;
import com.ubixnow.ooooo.oO00OOOo;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.bhj.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1101, 63})
public final class C7236a {

    /* JADX INFO: renamed from: vf */
    public static final String[] f30350vf = {"version_code", "manifest_version_code", oO00OOOo.OooO0OO, "update_version_code"};

    /* JADX INFO: renamed from: a */
    public Context f30351a;

    /* JADX INFO: renamed from: t */
    public JSONObject f30352t = new JSONObject();

    public C7236a(Context context) {
        this.f30351a = context;
    }

    /* JADX INFO: renamed from: vf */
    public static C7236a m29879vf(Context context) {
        C7236a c7236a = new C7236a(context);
        JSONObject jSONObjectM29883vf = c7236a.m29883vf();
        c7236a.m29880vf(jSONObjectM29883vf);
        c7236a.m29878t(jSONObjectM29883vf);
        c7236a.m29874dt(jSONObjectM29883vf);
        c7236a.m29875i(jSONObjectM29883vf);
        c7236a.m29881w(jSONObjectM29883vf);
        c7236a.m29876mj(jSONObjectM29883vf);
        c7236a.m29873a(jSONObjectM29883vf);
        return c7236a;
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: vf */
    private void m29880vf(JSONObject jSONObject) {
        int i;
        try {
            ApplicationInfo applicationInfo = this.f30351a.getPackageManager().getPackageInfo(this.f30351a.getPackageName(), 0).applicationInfo;
            if (applicationInfo != null && (i = applicationInfo.labelRes) > 0) {
                jSONObject.put("display_name", this.f30351a.getString(i));
            }
            jSONObject.put(PluginConstants.KEY_SDK_VERSION, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_END_TIME);
            jSONObject.put("sdk_version_name", "0.0.1-alpha.18-cloud");
            jSONObject.put("os", MUSConfig.ANDROID);
            jSONObject.put("os_version", m29877t());
            jSONObject.put("os_api", Build.VERSION.SDK_INT);
            jSONObject.put("device_model", Build.MODEL);
            jSONObject.put("device_brand", Build.BRAND);
            jSONObject.put("device_manufacturer", Build.MANUFACTURER);
            jSONObject.put("cpu_abi", m29872a());
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private String m29872a() {
        try {
            StringBuilder sb = new StringBuilder();
            if (Build.SUPPORTED_ABIS.length > 0) {
                int i = 0;
                while (true) {
                    String[] strArr = Build.SUPPORTED_ABIS;
                    if (i >= strArr.length) {
                        break;
                    }
                    sb.append(strArr[i]);
                    if (i != strArr.length - 1) {
                        sb.append(", ");
                    }
                    i++;
                }
            } else {
                sb = new StringBuilder(Build.CPU_ABI);
            }
            if (TextUtils.isEmpty(sb.toString())) {
                return "unknown";
            }
            return sb.toString();
        } catch (Exception e) {
            C7132fo.m29143a(e);
            return "unknown";
        }
    }

    /* JADX INFO: renamed from: a */
    private void m29873a(JSONObject jSONObject) {
        Map<String, Object> mapM33115a;
        Object obj;
        C7642vf c7642vfM45125vf = C9454y.m45125vf();
        if (c7642vfM45125vf == null || jSONObject == null || (mapM33115a = c7642vfM45125vf.m33115a()) == null) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            for (String str : mapM33115a.keySet()) {
                if (!TextUtils.isEmpty(str) && (obj = mapM33115a.get(str)) != null) {
                    jSONObject2.put(str, obj);
                }
            }
            jSONObject.put("custom", jSONObject2);
        } catch (Exception e) {
            C7132fo.m29143a(e);
        }
    }

    /* JADX INFO: renamed from: t */
    private String m29877t() {
        String str = Build.VERSION.RELEASE;
        if (str.contains(".")) {
            return str;
        }
        return str + ".0";
    }

    /* JADX INFO: renamed from: t */
    private void m29878t(JSONObject jSONObject) {
        String str;
        try {
            DisplayMetrics displayMetrics = this.f30351a.getResources().getDisplayMetrics();
            int i = displayMetrics.densityDpi;
            if (i == 120) {
                str = "ldpi";
            } else if (i == 240) {
                str = "hdpi";
            } else if (i == 320) {
                str = "xhdpi";
            } else {
                str = "mdpi";
            }
            jSONObject.put("density_dpi", i);
            jSONObject.put("display_density", str);
            jSONObject.put(CommonCode.MapKey.HAS_RESOLUTION, displayMetrics.heightPixels + "x" + displayMetrics.widthPixels);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: dt */
    private void m29874dt(JSONObject jSONObject) {
        try {
            String language = this.f30351a.getResources().getConfiguration().locale.getLanguage();
            if (!TextUtils.isEmpty(language)) {
                jSONObject.put("language", language);
            }
            String country = Locale.getDefault().getCountry();
            if (!TextUtils.isEmpty(country)) {
                jSONObject.put(RegistConstants.REGION_INFO, country);
            }
            int rawOffset = TimeZone.getDefault().getRawOffset() / BaseConstants.Time.HOUR;
            if (rawOffset < -12) {
                rawOffset = -12;
            }
            if (rawOffset > 12) {
                rawOffset = 12;
            }
            jSONObject.put("timezone", rawOffset);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: i */
    private void m29875i(JSONObject jSONObject) {
        StringBuilder sb = new StringBuilder();
        try {
            if (C7141t.m29200t()) {
                sb.append("MIUI-");
            } else if (C7141t.m29199dt()) {
                sb.append("FLYME-");
            } else {
                String strM29201vf = C7141t.m29201vf();
                if (C7141t.m29202vf(strM29201vf)) {
                    sb.append("EMUI-");
                }
                if (!TextUtils.isEmpty(strM29201vf)) {
                    sb.append(strM29201vf);
                    sb.append("-");
                }
            }
            sb.append(Build.VERSION.INCREMENTAL);
            if (sb.length() > 0) {
                jSONObject.put("rom", sb.toString());
            }
            jSONObject.put("rom_version", C7136ju.m29173vf());
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: w */
    private void m29881w(JSONObject jSONObject) {
        try {
            jSONObject.put("access", C7133g.m29149vf(this.f30351a));
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: mj */
    private void m29876mj(JSONObject jSONObject) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) this.f30351a.getSystemService("phone");
            if (telephonyManager != null) {
                String networkOperatorName = telephonyManager.getNetworkOperatorName();
                if (!TextUtils.isEmpty(networkOperatorName)) {
                    jSONObject.put("carrier", networkOperatorName);
                }
                String networkOperator = telephonyManager.getNetworkOperator();
                if (TextUtils.isEmpty(networkOperator)) {
                    return;
                }
                jSONObject.put("mcc_mnc", networkOperator);
            }
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: vf */
    public JSONObject m29885vf(@Nullable Map<String, Object> map) {
        if (map == null) {
            return this.f30352t;
        }
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            if (!this.f30352t.has(entry.getKey())) {
                this.f30352t.put(entry.getKey(), entry.getValue());
            }
        }
        for (String str : f30350vf) {
            if (map.containsKey(str)) {
                try {
                    this.f30352t.put(str, Integer.parseInt((String) map.get(str)));
                } catch (Exception unused) {
                    this.f30352t.put(str, map.get(str));
                }
            }
        }
        if (map.containsKey("version_code") && !map.containsKey("manifest_version_code")) {
            this.f30352t.put("manifest_version_code", Integer.parseInt((String) map.get("version_code")));
        }
        if (map.containsKey("iid")) {
            this.f30352t.put("udid", map.get("iid"));
            this.f30352t.remove("iid");
        }
        return this.f30352t;
    }

    /* JADX INFO: renamed from: vf */
    public JSONObject m29884vf(String str) {
        try {
            this.f30352t.put("device_id", str);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        return this.f30352t;
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m29882a(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                this.f30352t.put("user_id", str);
            }
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        return this.f30352t;
    }

    /* JADX INFO: renamed from: vf */
    public JSONObject m29883vf() {
        return this.f30352t;
    }
}
