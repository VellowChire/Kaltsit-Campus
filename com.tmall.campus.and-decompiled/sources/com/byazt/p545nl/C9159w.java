package com.byazt.p545nl;

import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.byazt.dxk.C7579a;
import com.byazt.p263ao.C7033t;
import com.byazt.p335du.C7562i;
import com.byazt.p351en.C7654vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.uzl.C10295a;
import com.byazt.uzl.C10298t;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.plugin.Plugin;
import com.bytedance.sdk.openadsdk.AdConfig;
import com.bytedance.sdk.openadsdk.TTAdManager;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTAppContextHolder;
import com.bytedance.sdk.openadsdk.TTCustomController;
import com.mobile.auth.gatewayauth.Constant;
import com.taobao.android.weex_framework.util.AtomString;
import com.ubixnow.ooooo.ooOOO0Oo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.nl.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1029, 80})
public final class C9159w {

    /* JADX INFO: renamed from: a */
    public static SharedPreferences f40636a;

    /* JADX INFO: renamed from: t */
    public static final List<Pair<String, JSONObject>> f40637t = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: vf */
    public static final Map<String, String> f40638vf = new HashMap();

    /* JADX INFO: renamed from: vf */
    public static void m43059vf(String str, JSONObject jSONObject) {
        if (C7579a.f32197z.equals(str)) {
            m43060vf(str, jSONObject, null);
        } else {
            m43052dt("zeus_".concat(String.valueOf(str)), jSONObject);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m43056vf() {
        List<Pair<String, JSONObject>> list = f40637t;
        if (list.size() <= 0) {
            return;
        }
        try {
            for (Pair<String, JSONObject> pair : list) {
                if (pair != null) {
                    m43052dt((String) pair.first, (JSONObject) pair.second);
                }
            }
            f40637t.clear();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: dt */
    private static void m43052dt(String str, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        TTAdManager adManager = TTAdSdk.getAdManager();
        if (adManager != null) {
            Bundle bundle = new Bundle();
            bundle.putInt("action", 1);
            bundle.putString(ooOOO0Oo.OooO0Oo, str);
            bundle.putString("event_extra", jSONObject.toString());
            adManager.getExtra(Bundle.class, bundle);
            return;
        }
        m43053i(str, jSONObject);
    }

    /* JADX INFO: renamed from: vf */
    public static void m43057vf(final int i, final String str, final boolean z, final C9156mj c9156mj, final Throwable th) {
        if (C7562i.m32307vf()) {
            return;
        }
        C7654vf.m33164vf().m33166dt().execute(new Runnable() { // from class: com.byazt.nl.w$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                C9159w.m43049a(i, str, z, c9156mj, th);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m43049a(int i, String str, boolean z, C9156mj c9156mj, Throwable th) {
        JSONObject jSONObject = new JSONObject();
        if (c9156mj != null) {
            try {
                c9156mj.m43031vf(jSONObject);
            } catch (Throwable th2) {
                m43060vf("report_failed", null, th2);
                return;
            }
        }
        jSONObject.putOpt("code", Integer.valueOf(i));
        jSONObject.putOpt("message", str);
        jSONObject.putOpt("is_plugin", Boolean.valueOf(z));
        jSONObject.putOpt("api", Boolean.TRUE);
        C9154g.m42993vf(TTAppContextHolder.getContext());
        Plugin plugin = Zeus.getPlugin("com.byted.pangle");
        if (plugin != null) {
            jSONObject.putOpt("install_version", Integer.valueOf(plugin.getVersion()));
            jSONObject.putOpt("life_cycle", Integer.valueOf(plugin.getLifeCycle()));
        }
        jSONObject.putOpt("load_record", C9155i.m43025a());
        m43060vf("init_failed", jSONObject, th);
    }

    /* JADX INFO: renamed from: vf */
    public static void m43060vf(String str, JSONObject jSONObject, Throwable th) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.putOpt("scene", str);
            jSONObject2.putOpt(AtomString.ATOM_object, jSONObject);
            jSONObject2.putOpt("exception", Log.getStackTraceString(th));
            m43053i("exception", jSONObject2);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: i */
    private static void m43053i(final String str, final JSONObject jSONObject) {
        C7654vf.m33164vf().m33166dt().execute(new Runnable() { // from class: com.byazt.nl.w.1
            @Override // java.lang.Runnable
            public void run() throws Throwable {
                ArrayList arrayList = new ArrayList();
                arrayList.add(C9159w.m43062w(str, jSONObject));
                C9159w.m43051a(arrayList);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public static JSONObject m43062w(String str, JSONObject jSONObject) {
        String str2 = "7.6.1.1";
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject.put("os_api", Build.VERSION.SDK_INT);
            jSONObject.put("support_abi", Arrays.toString(Build.SUPPORTED_ABIS));
            jSONObject.put("is_boost", true);
            jSONObject.put("is_only_armv8a", C10298t.m50359t());
            jSONObject2.put("ad_sdk_version", "7.6.1.1");
            C9154g.m42993vf(TTAppContextHolder.getContext());
            String strM42995vf = C9154g.m42995vf("com.byted.pangle");
            if (!TextUtils.isEmpty(strM42995vf)) {
                str2 = strM42995vf;
            }
            jSONObject2.put(PluginConstants.KEY_PLUGIN_VERSION, str2);
            jSONObject2.put("timestamp", System.currentTimeMillis() / 1000);
            jSONObject2.put("is_plugin", true);
            Map<String, String> map = f40638vf;
            jSONObject.put("appid", map.get("appid"));
            jSONObject2.put("event_extra", jSONObject.toString());
            jSONObject2.put("type", str);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("model", Build.MODEL);
            jSONObject3.put(Constant.LOGIN_ACTIVITY_VENDOR_KEY, Build.MANUFACTURER);
            jSONObject3.put("imei", map.get("imei"));
            jSONObject3.put("oaid", map.get("oaid"));
            jSONObject2.put("device_info", jSONObject3);
        } catch (JSONException unused) {
        }
        return jSONObject2;
    }

    /* JADX INFO: renamed from: a */
    public static void m43050a(String str, JSONObject jSONObject) {
        f40637t.add(new Pair<>(str, jSONObject));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m43051a(List<JSONObject> list) throws Throwable {
        if (list == null) {
            return;
        }
        if (f40636a == null) {
            f40636a = C9151a.m42942a(TTAppContextHolder.getContext(), "tt_sdk_settings_other", 0);
        }
        String str = String.format("https://%s%s", f40636a.getString("url_stats", "api-access.pangolin-sdk-toutiao.com"), "/api/ad/union/sdk/stats/batch/");
        JSONObject jSONObject = new JSONObject();
        try {
            List<Pair<String, JSONObject>> list2 = f40637t;
            if (list2.size() > 0) {
                for (Pair<String, JSONObject> pair : list2) {
                    list.add(m43062w((String) pair.first, (JSONObject) pair.second));
                }
                f40637t.clear();
            }
            jSONObject.put("stats_list", new JSONArray((Collection<?>) list));
        } catch (Exception unused) {
        }
        C7033t.m27041vf().m27045vf(true, str, C10295a.m50351vf(jSONObject).toString().getBytes());
    }

    /* JADX INFO: renamed from: vf */
    public static void m43058vf(AdConfig adConfig) {
        if (adConfig == null) {
            return;
        }
        Map<String, String> map = f40638vf;
        map.put("appid", adConfig.getAppId());
        int pluginUpdateConfig = adConfig.getPluginUpdateConfig();
        map.put("plugin_update_conf", pluginUpdateConfig != 0 ? String.valueOf(pluginUpdateConfig) : "2");
        TTCustomController customController = adConfig.getCustomController();
        if (customController != null) {
            try {
                map.put("oaid", customController.getDevOaid());
                map.put("imei", customController.getDevImei());
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static Map<String, String> m43048a() {
        return f40638vf;
    }
}
