package com.byazt.p575oy;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.ProviderInfo;
import android.content.pm.ServiceInfo;
import android.text.TextUtils;
import com.byazt.cxp.C7462i;
import com.byazt.p271az.C7088k;
import com.byazt.p331dq.InterfaceC7545vf;
import com.byazt.p481ki.C8625vf;
import com.byazt.p505ln.C8816jq;
import com.byazt.p505ln.C8826qa;
import com.byazt.p545nl.PluginConstants;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p767xh.C10726dt;
import com.byazt.p794yq.C10944h;
import com.byazt.p817zn.C11134ot;
import com.byazt.p817zn.C11136po;
import com.byazt.xjb.C10735vf;
import com.byazt.yly.C10935a;
import com.byazt.yly.InterfaceC10936vf;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: renamed from: com.byazt.oy.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 37, 71})
public class C9393dt {

    /* JADX INFO: renamed from: vf */
    public static String f41630vf = "AppEnvironment";

    /* JADX INFO: renamed from: a */
    public Map<String, String> f41631a;

    /* JADX INFO: renamed from: dt */
    public boolean f41632dt;

    /* JADX INFO: renamed from: i */
    public String f41633i;

    /* JADX INFO: renamed from: t */
    public long f41634t;

    /* JADX INFO: renamed from: com.byazt.oy.dt$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 37, 111})
    public static class vf {

        /* JADX INFO: renamed from: vf */
        public static final C9393dt f41636vf = new C9393dt();
    }

    private C9393dt() {
        this.f41633i = "";
        HashMap map = new HashMap();
        this.f41631a = map;
        map.put("ad_style", "default");
        this.f41631a.put(MediationConstant.EXTRA_ADID, "default");
        this.f41631a.put("rit", "default");
        this.f41631a.put("request_id", "default");
        this.f41631a.put("ad_slot_type", "default");
        this.f41631a.put(HiAnalyticsConstant.BI_KEY_NET_TYPE, "default");
        this.f41631a.put("low_memory", "default");
        this.f41631a.put("total_max_memory_rate", "default");
        this.f41631a.put("commit_hash", "1eef38c92a");
        this.f41631a.put("branch", "");
        this.f41631a.put(PluginConstants.KEY_PLUGIN_VERSION, "7.6.1.1");
        this.f41631a.put("sdk_api_version", C9414td.f41932i);
        this.f41631a.put("csj_app_id", C9420y.m44864qa().m44925ot());
        this.f41631a.put("setting_ab_version", C7462i.m31753vf().m31765i());
        this.f41631a.put("device_score", m44372dt());
        this.f41634t = C10726dt.m52709vf(C10735vf.m52726dt(), "tt_sp_app_env").get("last_app_env_time", 0L);
        this.f41632dt = false;
    }

    /* JADX INFO: renamed from: dt */
    private String m44372dt() {
        try {
            String strM39969vf = C8625vf.m39967vf().m39969vf("DeviceRate", "bytebench_value", C10735vf.m52726dt());
            if (!TextUtils.isEmpty(strM39969vf) && !BiddingConst.ADN_ID.OTHER.equals(strM39969vf.trim())) {
                return String.valueOf(Math.round(Double.parseDouble(strM39969vf) * 10.0d) / 10.0d);
            }
            return BiddingConst.ADN_ID.OTHER;
        } catch (Throwable unused) {
            return BiddingConst.ADN_ID.OTHER;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static C9393dt m44375vf() {
        return vf.f41636vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m44384vf(C7088k c7088k) {
        if (c7088k == null) {
            return;
        }
        String strM28300mi = c7088k.m28300mi();
        Map<String, String> map = this.f41631a;
        if (TextUtils.isEmpty(strM28300mi)) {
            strM28300mi = "";
        }
        map.put("ad_info", strM28300mi);
    }

    /* JADX INFO: renamed from: vf */
    public void m44385vf(String str) {
        this.f41631a.put("dynamic_ptpl_id", str);
    }

    /* JADX INFO: renamed from: a */
    public void m44381a(String str) {
        this.f41631a.put("request_ad_info", str);
    }

    /* JADX INFO: renamed from: t */
    public void m44383t(String str) {
        this.f41631a.put("show_ad_info", str);
    }

    /* JADX INFO: renamed from: a */
    public void m44380a(C7088k c7088k) {
        if (c7088k == null) {
            return;
        }
        this.f41631a.put(MediationConstant.EXTRA_ADID, c7088k.mo28171dt());
        Map<String, String> map = this.f41631a;
        StringBuilder sb = new StringBuilder();
        sb.append(C11136po.m54514l(c7088k));
        map.put("rit", sb.toString());
        this.f41631a.put("request_id", C11136po.m54533qa(c7088k));
        Map<String, String> map2 = this.f41631a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(C11136po.m54586z(c7088k));
        map2.put("ad_slot_type", sb2.toString());
        this.f41631a.put(HiAnalyticsConstant.BI_KEY_NET_TYPE, C8816jq.m41019mj(C9390c.getContext()));
        if (C11134ot.m54447a(c7088k)) {
            this.f41631a.put("ad_style", "is_playable");
        }
        m44373i();
    }

    /* JADX INFO: renamed from: i */
    private void m44373i() {
        Runtime runtime = Runtime.getRuntime();
        float fMaxMemory = (float) ((runtime.maxMemory() * 1.0d) / 1048576.0d);
        float f = (float) ((runtime.totalMemory() * 1.0d) / 1048576.0d);
        ActivityManager activityManager = (ActivityManager) C9390c.getContext().getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        C8826qa.m41125dt(f41630vf, "系统是否处于低内存运行：" + memoryInfo.lowMemory);
        C8826qa.m41125dt(f41630vf, "maxMemory: ".concat(String.valueOf(fMaxMemory)));
        C8826qa.m41125dt(f41630vf, "totalMemory: ".concat(String.valueOf(f)));
        C8826qa.m41125dt(f41630vf, "freeMemory: ".concat(String.valueOf((float) ((runtime.freeMemory() * 1.0d) / 1048576.0d))));
        int i = (int) ((f / fMaxMemory) * 100.0f);
        C8826qa.m41125dt(f41630vf, "totalMaxRate: ".concat(String.valueOf(i)));
        this.f41631a.put("low_memory", String.valueOf(memoryInfo.lowMemory));
        this.f41631a.put("total_max_memory_rate", String.valueOf(i));
    }

    /* JADX INFO: renamed from: a */
    public Map<String, String> m44379a() {
        return this.f41631a;
    }

    /* JADX INFO: renamed from: t */
    public void m44382t() {
        if (this.f41632dt || C11136po.m54569vf(this.f41634t, System.currentTimeMillis())) {
            return;
        }
        this.f41632dt = true;
        C10944h.m53426vf().m53496y(new InterfaceC7545vf() { // from class: com.byazt.oy.dt.1
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                C9393dt.this.f41632dt = false;
                C10935a<C10935a> c10935aM53374a = C10935a.m53374a();
                JSONObject jSONObjectM44378w = C9393dt.this.m44378w();
                if (jSONObjectM44378w != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C9393dt.this.f41634t = jCurrentTimeMillis;
                    C10726dt.m52709vf(C10735vf.m52726dt(), "tt_sp_app_env").put("last_app_env_time", jCurrentTimeMillis);
                    c10935aM53374a.m53378a(jSONObjectM44378w.toString());
                }
                return c10935aM53374a;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public JSONObject m44378w() {
        JSONObject jSONObject = new JSONObject();
        try {
            Context context = C9390c.getContext();
            if (context == null) {
                return null;
            }
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 4111);
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            if (applicationInfo != null) {
                jSONObject.put("application_name", applicationInfo.name);
            }
            jSONObject.put("app_id", C9420y.m44864qa().m44925ot());
            if (packageInfo != null) {
                ActivityInfo[] activityInfoArr = packageInfo.activities;
                String[] strArr = packageInfo.requestedPermissions;
                ActivityInfo[] activityInfoArr2 = packageInfo.receivers;
                ServiceInfo[] serviceInfoArr = packageInfo.services;
                ProviderInfo[] providerInfoArr = packageInfo.providers;
                if (activityInfoArr != null) {
                    JSONArray jSONArray = new JSONArray();
                    for (ActivityInfo activityInfo : activityInfoArr) {
                        jSONArray.put(activityInfo.name);
                    }
                    jSONObject.put("activities", jSONArray);
                }
                if (strArr != null) {
                    JSONArray jSONArray2 = new JSONArray();
                    for (String str : strArr) {
                        jSONArray2.put(str);
                    }
                    jSONObject.put("permissions", jSONArray2);
                }
                if (activityInfoArr2 != null) {
                    JSONArray jSONArray3 = new JSONArray();
                    for (ActivityInfo activityInfo2 : activityInfoArr2) {
                        jSONArray3.put(activityInfo2.name);
                    }
                    jSONObject.put("receivers", jSONArray3);
                }
                if (serviceInfoArr != null) {
                    JSONArray jSONArray4 = new JSONArray();
                    for (ServiceInfo serviceInfo : serviceInfoArr) {
                        jSONArray4.put(serviceInfo.name);
                    }
                    jSONObject.put("services", jSONArray4);
                }
                if (providerInfoArr != null) {
                    JSONArray jSONArray5 = new JSONArray();
                    for (ProviderInfo providerInfo : providerInfoArr) {
                        jSONArray5.put(providerInfo.name);
                    }
                    jSONObject.put("providers", jSONArray5);
                }
            }
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }
}
