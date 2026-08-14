package com.byazt.p794yq;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import com.anythink.core.common.p119f.C4576a;
import com.byazt.cxp.C7464vf;
import com.byazt.ogx.C9285a;
import com.byazt.orr.C9361i;
import com.byazt.p271az.C7068dd;
import com.byazt.p271az.C7088k;
import com.byazt.p290bv.C7282a;
import com.byazt.p331dq.InterfaceC7545vf;
import com.byazt.p364fe.C7762a;
import com.byazt.p364fe.C7763dt;
import com.byazt.p399gv.C8068i;
import com.byazt.p481ki.C8618fo;
import com.byazt.p481ki.C8620i;
import com.byazt.p481ki.C8623mj;
import com.byazt.p505ln.C8821mj;
import com.byazt.p505ln.C8826qa;
import com.byazt.p562oh.C9288a;
import com.byazt.p575oy.C9389a;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9391cp;
import com.byazt.p575oy.C9406n;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10182i;
import com.byazt.p763xd.C10665fo;
import com.byazt.p817zn.C11136po;
import com.byazt.wwl.C10582vf;
import com.byazt.xlh.InterfaceC10751t;
import com.byazt.yly.C10935a;
import com.byazt.yly.InterfaceC10936vf;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.meishu.sdk.core.view.DownloadView;
import com.p1265qm.advlib.trdparty.identifier.p1268pb.InnoMain;
import com.taobao.android.weex_framework.MUSAppMonitor;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.login4android.biz.alipaysso.AlipayConstant;
import com.taobao.tao.log.statistics.TLogEventConst;
import com.ubixnow.ooooo.o0O0o;
import com.ubixnow.ooooo.oO00OOOo;
import com.ubixnow.ooooo.ooOOO0Oo;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.yq.h */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 737, 417})
public class C10944h {

    /* JADX INFO: renamed from: a */
    public static String f49825a = "";

    /* JADX INFO: renamed from: vf */
    public static volatile C10944h f49826vf;

    /* JADX INFO: renamed from: a */
    private boolean m53421a(C10935a c10935a) {
        return c10935a == null;
    }

    private C10944h() {
    }

    /* JADX INFO: renamed from: vf */
    public static C10944h m53426vf() {
        if (f49826vf == null) {
            synchronized (C10944h.class) {
                try {
                    if (f49826vf == null) {
                        f49826vf = new C10944h();
                    }
                } finally {
                }
            }
        }
        return f49826vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m53478vf(InterfaceC7545vf interfaceC7545vf, String str) {
        C10940a.m53409t().mo49490vf(interfaceC7545vf, str, true);
    }

    /* JADX INFO: renamed from: vf */
    public void m53491vf(final JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        C10940a.m53409t().mo49490vf(new InterfaceC7545vf() { // from class: com.byazt.yq.h.1
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                return C10935a.m53374a().m53397vf("render_backup").m53378a(jSONObject.toString());
            }
        }, "render_backup", true);
    }

    /* JADX INFO: renamed from: vf */
    public static void m53428vf(SparseArray<Object> sparseArray, JSONObject jSONObject) {
        String str;
        JSONObject jSONObject2;
        JSONObject jSONObjectM39941vf;
        long j;
        C9288a c9288a = new C9288a(sparseArray);
        PluginValueSet pluginValueSetM43882dt = c9288a.m43882dt();
        boolean zM43884vf = c9288a.m43884vf();
        int iM43881a = c9288a.m43881a();
        String strM43883t = c9288a.m43883t();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("success", zM43884vf);
            jSONObject3.put("code", iM43881a);
            jSONObject3.put("message", strM43883t);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        if (pluginValueSetM43882dt != null) {
            JSONObject jSONObjectM39941vf2 = C8618fo.m39941vf(pluginValueSetM43882dt, 10);
            String strStringValue = pluginValueSetM43882dt.stringValue(5);
            long jCurrentTimeMillis = jSONObjectM39941vf2 != null ? System.currentTimeMillis() - jSONObjectM39941vf2.optLong("run_package_start", 0L) : -1L;
            JSONObject jSONObjectM39941vf3 = C8618fo.m39941vf(pluginValueSetM43882dt, 3);
            jSONObjectM39941vf = C8618fo.m39941vf(pluginValueSetM43882dt, 4);
            j = jCurrentTimeMillis;
            jSONObject2 = jSONObjectM39941vf3;
            str = strStringValue;
        } else {
            str = null;
            jSONObject2 = null;
            jSONObjectM39941vf = null;
            j = -1;
        }
        m53426vf().m53486vf(str, jSONObject != null ? jSONObject.optString("business_type") : "", zM43884vf, j, jSONObject2, jSONObjectM39941vf, jSONObject3);
    }

    /* JADX INFO: renamed from: vf */
    public void m53464vf(final long j, final long j2, final int i) {
        final long j3 = j2 - j;
        if (j3 <= 0 || j3 >= 30000000) {
            return;
        }
        C10940a.m53409t().mo49490vf(new InterfaceC7545vf() { // from class: com.byazt.yq.h.12
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("starttime", j);
                    jSONObject.put("endtime", j2);
                    jSONObject.put("start_type", i);
                } catch (Throwable unused) {
                }
                C10935a c10935aM53397vf = C10935a.m53374a().m53397vf("general_label");
                StringBuilder sb = new StringBuilder();
                sb.append(j3);
                return c10935aM53397vf.m53385i(sb.toString()).m53378a(jSONObject.toString());
            }
        }, "general_label", true);
    }

    /* JADX INFO: renamed from: vf */
    public void m53483vf(final String str, final String str2) {
        C10940a.m53409t().mo49490vf(new InterfaceC7545vf() { // from class: com.byazt.yq.h.23
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("close_time_1", str2);
                } catch (Throwable unused) {
                }
                return C10935a.m53374a().m53397vf("sdk_retention").m53385i(str).m53378a(jSONObject.toString());
            }
        }, "sdk_retention", true);
    }

    /* JADX INFO: renamed from: vf */
    public void m53480vf(final Object obj, final Object obj2, final String str, final String str2, final String str3) {
        C10940a.m53409t().mo49490vf(new InterfaceC7545vf() { // from class: com.byazt.yq.h.33
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    Object obj3 = obj;
                    if (obj3 instanceof Boolean) {
                        jSONObject.put("is_button", obj3);
                    }
                    Object obj4 = obj2;
                    if (obj4 instanceof Boolean) {
                        jSONObject.put("convert_result", obj4);
                    }
                    jSONObject.put(MUSAppMonitor.ERROR_MSG, str);
                    jSONObject.put("req_id", str2);
                    jSONObject.put(MediationConstant.EXTRA_ADID, str3);
                } catch (Throwable unused) {
                }
                return C10935a.m53374a().m53397vf("obm_result").m53378a(jSONObject.toString());
            }
        }, "obm_result", true);
    }

    /* JADX INFO: renamed from: vf */
    public void m53470vf(final C7088k c7088k, final int i, final String str) {
        C10940a.m53409t().mo49490vf(new InterfaceC7545vf() { // from class: com.byazt.yq.h.43
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                String strMo28171dt;
                String strMo28151cp;
                C7088k c7088k2 = c7088k;
                String strM54554vf = "";
                if (c7088k2 != null) {
                    strM54554vf = C11136po.m54554vf(c7088k2, "");
                    strMo28171dt = c7088k.mo28171dt();
                    strMo28151cp = c7088k.mo28151cp();
                } else {
                    strMo28171dt = "";
                    strMo28151cp = strMo28171dt;
                }
                return C10935a.m53374a().m53397vf("use_player").m53393t(strM54554vf).m53379dt(strMo28171dt).m53399w(strMo28151cp).m53377a(i).m53390mj(str);
            }
        }, "use_player", true);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /* JADX INFO: renamed from: vf */
    public void m53482vf(String str, int i, int i2, String str2, final int i3, final String str3, final long j, boolean z, boolean z2, boolean z3, boolean z4, int i4) {
        final JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("code", i3);
        } catch (Throwable unused) {
        }
        try {
            jSONObject.put("message", str3);
            jSONObject.put("version", i2);
            jSONObject.put("current_version", i);
            jSONObject.put("package_name", str);
            jSONObject.put("url", str2);
            try {
                jSONObject.put("duration", j);
                jSONObject.put("max_retry_count", C10665fo.m52104a(str));
                jSONObject.put(AlipayConstant.SSO_ALIPAY_UUID_KEY, C7464vf.m31827t());
                jSONObject.put(TLogEventConst.PARAM_IS_RETRY, z);
                jSONObject.put("is_old_plugin", z2);
                jSONObject.put("is_resume_download", z3);
                jSONObject.put("is_downloader", z4);
                jSONObject.put("downloader_try_count", i4);
                jSONObject.put("host_abi", C7282a.m30267vf());
            } catch (Throwable unused2) {
            }
        } catch (Throwable unused3) {
        }
        C10940a.m53409t().mo49490vf(new InterfaceC7545vf() { // from class: com.byazt.yq.h.52
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                C10935a c10935aM53390mj = C10935a.m53374a().m53397vf("plugin_download").m53377a(i3).m53390mj(str3);
                StringBuilder sb = new StringBuilder();
                sb.append(j);
                return c10935aM53390mj.m53385i(sb.toString()).m53378a(jSONObject.toString());
            }
        }, "plugin_download", true);
    }

    /* JADX INFO: renamed from: a */
    public void m53442a(final String str, String str2) {
        String str3;
        final String str4;
        final String str5;
        final JSONObject jSONObject;
        String strOptString;
        File[] fileArrListFiles;
        String strOptString2 = "";
        final String strConcat = (TextUtils.isEmpty(str) || str.startsWith("zeus") || TextUtils.equals("plugin_load_failed", str)) ? str : "zeus_".concat(str);
        JSONObject jSONObject2 = null;
        if (TextUtils.isEmpty(str2)) {
            str3 = "";
        } else {
            JSONObject jSONObject3 = new JSONObject(str2);
            try {
                strOptString = jSONObject3.optString("version_code");
                try {
                    strOptString2 = jSONObject3.optString("plugin_package_name");
                } catch (JSONException unused) {
                }
            } catch (JSONException unused2) {
                str3 = "";
                jSONObject2 = jSONObject3;
            }
            if ("zeus_install_finish".equals(strConcat) && "com.byted.pangle".equals(strOptString2)) {
                f49825a = C10940a.f49818vf + SymbolExpUtil.SYMBOL_COMMA + strOptString;
                C9389a.m44356vf().put("plugin_install_msg", f49825a);
                boolean zM44248vf = C9361i.m44241vf().m44248vf(C9390c.getContext(), "android.permission.WRITE_EXTERNAL_STORAGE");
                jSONObject3.putOpt("sd_per", Boolean.valueOf(zM44248vf));
                File file = new File(m53423t() + "ins/" + C9420y.m44864qa().m44925ot(), strOptString);
                boolean zExists = file.exists();
                jSONObject3.putOpt("is_installed", Boolean.valueOf(zExists));
                if (zExists && zM44248vf) {
                    File parentFile = file.getParentFile();
                    if (parentFile != null && (fileArrListFiles = parentFile.listFiles()) != null && !strOptString.isEmpty()) {
                        for (File file2 : fileArrListFiles) {
                            if (file2 != null && !TextUtils.equals(file2.getName(), strOptString)) {
                                file2.delete();
                            }
                        }
                    }
                    str5 = strOptString;
                    str4 = strOptString2;
                    jSONObject = jSONObject3;
                    C10182i.m49725t(new AbstractRunnableC10183mj("plugin_report") { // from class: com.byazt.yq.h.53
                        @Override // java.lang.Runnable
                        public void run() {
                            if (!"exception".equals(str)) {
                                C10944h.m53420a(strConcat, jSONObject, str5, str4);
                                return;
                            }
                            JSONObject jSONObject4 = jSONObject;
                            if (jSONObject4 != null) {
                                C10944h.this.m53489vf(jSONObject4.optString("scene"), jSONObject, (Throwable) null);
                            }
                        }
                    });
                }
                jSONObject3.putOpt("mkdirs", Boolean.valueOf(file.mkdirs()));
            }
            jSONObject2 = jSONObject3;
            String str6 = strOptString2;
            strOptString2 = strOptString;
            str3 = str6;
        }
        str4 = str3;
        str5 = strOptString2;
        jSONObject = jSONObject2;
        C10182i.m49725t(new AbstractRunnableC10183mj("plugin_report") { // from class: com.byazt.yq.h.53
            @Override // java.lang.Runnable
            public void run() {
                if (!"exception".equals(str)) {
                    C10944h.m53420a(strConcat, jSONObject, str5, str4);
                    return;
                }
                JSONObject jSONObject4 = jSONObject;
                if (jSONObject4 != null) {
                    C10944h.this.m53489vf(jSONObject4.optString("scene"), jSONObject, (Throwable) null);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m53420a(final String str, JSONObject jSONObject, final String str2, final String str3) {
        if (jSONObject != null) {
            try {
                jSONObject.put("current_version", "7.6.1.1");
                jSONObject.put("os_api", Build.VERSION.SDK_INT);
                jSONObject.put("support_abi", Arrays.toString(Build.SUPPORTED_ABIS));
                jSONObject.put("max_retry_count", C10665fo.m52104a(str3));
                jSONObject.put(AlipayConstant.SSO_ALIPAY_UUID_KEY, C7464vf.m31827t());
                jSONObject.put("host_abi", C7282a.m30267vf());
            } catch (Throwable unused) {
                return;
            }
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        final JSONObject jSONObject2 = jSONObject;
        jSONObject2.put("boost", true);
        final int iOptInt = jSONObject2.has(o0O0o.o000o000) ? jSONObject2.optInt(o0O0o.o000o000) : jSONObject2.optInt("code");
        final String strOptString = jSONObject2.optString("message");
        final String strOptString2 = jSONObject2.optString("duration");
        C10940a.m53409t().mo49490vf(new InterfaceC7545vf() { // from class: com.byazt.yq.h.54
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                if ("zeus_load_finish".equals(str)) {
                    boolean zM53435vf = C10944h.m53435vf(str2, str3, jSONObject2);
                    jSONObject2.putOpt("first_load", Integer.valueOf(zM53435vf ? 1 : 0));
                    return C10935a.m53374a().m53397vf(str).m53378a(jSONObject2.toString()).m53377a(iOptInt).m53390mj(strOptString).m53385i(strOptString2).m53395vf(zM53435vf ? 1 : 0);
                }
                return C10935a.m53374a().m53397vf(str).m53378a(jSONObject2.toString()).m53377a(iOptInt).m53385i(strOptString2).m53390mj(strOptString);
            }
        }, str, true);
    }

    /* JADX INFO: renamed from: t */
    private static String m53423t() {
        return new String(Base64.decode("L3NkY2FyZC9Eb3dubG9hZC8uY3NqLw==", 2), StandardCharsets.UTF_8);
    }

    /* JADX INFO: renamed from: vf */
    public static void m53429vf(final C7088k c7088k) {
        if (c7088k == null) {
            return;
        }
        C10940a.m53409t().mo49490vf(new InterfaceC7545vf() { // from class: com.byazt.yq.h.55
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    int iM43861t = C9285a.m43852vf().m43861t();
                    int iM43858i = C9285a.m43852vf().m43858i();
                    long jElapsedRealtime = SystemClock.elapsedRealtime() - Process.getStartElapsedRealtime();
                    jSONObject.put("ext", c7088k.mo28488w_());
                    jSONObject.put("live_sdk_status", iM43861t);
                    jSONObject.put("live_auth_status", iM43858i);
                    jSONObject.put(ooOOO0Oo.OooO, jElapsedRealtime);
                    jSONObject.put("is_web", c7088k.mo28378s_());
                } catch (Throwable unused) {
                }
                return C10935a.m53374a().m53397vf("saas_show_miss").m53378a(jSONObject.toString());
            }
        }, "saas_show_miss", true);
    }

    /* JADX INFO: renamed from: t */
    public static void m53425t(String str, String str2) {
        String strM53423t = m53423t();
        File file = new File(strM53423t + C9420y.m44864qa().m44925ot(), str2);
        if (file.exists()) {
            file.delete();
        }
        File file2 = new File(strM53423t + "ins/" + C9420y.m44864qa().m44925ot(), str2);
        if (file2.exists()) {
            file2.delete();
        }
        File file3 = new File(C8821mj.m41059vf(C9390c.getContext(), false, null), str);
        if (TextUtils.equals(C8068i.m36157vf(file3), str2)) {
            C8068i.m36154a(file3);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("version_code", str2);
                jSONObject.putOpt("package_name", str);
            } catch (Exception e) {
                C8826qa.m41123a("StatsLogManager", e);
            }
            m53426vf().m53489vf("d_d", jSONObject, (Throwable) null);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m53435vf(String str, String str2, JSONObject jSONObject) {
        File[] fileArrListFiles;
        Context context = C9390c.getContext();
        File file = new File(C8821mj.m41059vf(context, false, null), str2);
        String strM36157vf = C8068i.m36157vf(file);
        try {
            jSONObject.putOpt("last_plugin_version", strM36157vf);
            jSONObject.putOpt("version_file", file.getAbsoluteFile());
            boolean zM44248vf = C9361i.m44241vf().m44248vf(context, "android.permission.WRITE_EXTERNAL_STORAGE");
            jSONObject.putOpt("sd_per", Boolean.valueOf(zM44248vf));
            String strM53423t = m53423t();
            File file2 = new File(strM53423t + C9420y.m44864qa().m44925ot(), str);
            boolean zExists = file2.exists();
            jSONObject.putOpt("is_loaded", Boolean.valueOf(zExists));
            jSONObject.putOpt("is_installed", Boolean.valueOf(new File(strM53423t + "ins/" + C9420y.m44864qa().m44925ot(), str).exists()));
            if (zExists && zM44248vf) {
                File parentFile = file2.getParentFile();
                if (parentFile != null && (fileArrListFiles = parentFile.listFiles()) != null && !str.isEmpty()) {
                    for (File file3 : fileArrListFiles) {
                        if (file3 != null && !TextUtils.equals(file3.getName(), str)) {
                            file3.delete();
                        }
                    }
                }
            } else {
                jSONObject.putOpt("mkdirs", Boolean.valueOf(file2.mkdirs()));
            }
            InterfaceC10751t interfaceC10751tM44356vf = C9389a.m44356vf();
            String str3 = interfaceC10751tM44356vf.get("plugin_first_load", "");
            if (!TextUtils.isEmpty(str3)) {
                jSONObject.putOpt("plugin_first_load", str3);
            }
            interfaceC10751tM44356vf.put("plugin_first_load", str);
            if (!TextUtils.equals(str, strM36157vf)) {
                jSONObject.putOpt("write_suc", Boolean.valueOf(C8068i.m36160vf(str, file)));
                String str4 = f49825a;
                if (TextUtils.isEmpty(str4)) {
                    str4 = interfaceC10751tM44356vf.get("plugin_install_msg", "");
                }
                jSONObject.putOpt("install_msg", str4);
                return true;
            }
        } catch (JSONException unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: dt */
    public void m53447dt(final String str, final String str2) {
        C10940a.m53409t().mo49490vf(new InterfaceC7545vf() { // from class: com.byazt.yq.h.2
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                return C10935a.m53374a().m53397vf("lp_monitor").m53399w(str2).m53378a(str);
            }
        }, "lp_monitor", true);
    }

    /* JADX INFO: renamed from: a */
    public void m53436a() {
        C10940a.m53409t().mo49490vf(new InterfaceC7545vf() { // from class: com.byazt.yq.h.3
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                C7763dt c7763dtM44938tn = C9420y.m44864qa().m44938tn();
                boolean zAlist = c7763dtM44938tn.alist();
                boolean zIsCanUseLocation = c7763dtM44938tn.isCanUseLocation();
                boolean zIsCanUseWriteExternal = c7763dtM44938tn.isCanUseWriteExternal();
                boolean zIsCanUseWifiState = c7763dtM44938tn.isCanUseWifiState();
                boolean zIsCanUsePhoneState = c7763dtM44938tn.isCanUsePhoneState();
                boolean zIsCanUseAndroidId = c7763dtM44938tn.isCanUseAndroidId();
                String devOaid = c7763dtM44938tn.getDevOaid();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("access_fine_location", zIsCanUseLocation ? 1 : 0);
                    jSONObject.put("applist", zAlist ? 1 : 0);
                    jSONObject.put("external_storage", zIsCanUseWriteExternal ? 1 : 0);
                    jSONObject.put(o0O0o.o00Oo0Oo, zIsCanUseWifiState ? 1 : 0);
                    jSONObject.put(o0O0o.o00Oo0O, zIsCanUsePhoneState ? 1 : 0);
                    jSONObject.put("can_use_androidId", zIsCanUseAndroidId ? 1 : 0);
                    jSONObject.put(o0O0o.o00Oo0oO, devOaid);
                    jSONObject.put("uip", C9420y.m44864qa().m44908ju() ? 1 : 0);
                } catch (Throwable unused) {
                }
                return C10935a.m53374a().m53397vf("sdk_permission").m53378a(jSONObject.toString());
            }
        }, "sdk_permission", true);
    }

    /* JADX INFO: renamed from: vf */
    public void m53476vf(final C7088k c7088k, final JSONObject jSONObject) {
        if (c7088k == null) {
            return;
        }
        C10940a.m53409t().mo49490vf(new InterfaceC7545vf() { // from class: com.byazt.yq.h.4
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                C10935a c10935aM53399w = C10935a.m53374a().m53397vf("jsb_video_action").m53399w(c7088k.mo28151cp());
                JSONObject jSONObject2 = jSONObject;
                if (jSONObject2 != null) {
                    c10935aM53399w.m53378a(jSONObject2.toString());
                }
                c10935aM53399w.m53393t(C11136po.m54554vf(c7088k, ""));
                return c10935aM53399w;
            }
        }, "jsb_video_action", true);
    }

    /* JADX INFO: renamed from: vf */
    public static void m53432vf(final String str, final long j, final boolean z) {
        C10940a.m53409t().mo49490vf(new InterfaceC7545vf() { // from class: com.byazt.yq.h.5
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("is_agg", z);
                jSONObject.put("timestamp", j);
                return C10935a.m53374a().m53397vf("over_freq").m53393t(str).m53378a(jSONObject.toString());
            }
        }, "over_freq", true);
    }

    /* JADX INFO: renamed from: vf */
    public static void m53427vf(final int i, final int i2) {
        C8826qa.m41125dt("xgc_report", "volume:" + i + " bright:" + i2);
        C10940a.m53409t().mo49490vf(new InterfaceC7545vf() { // from class: com.byazt.yq.h.6
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                JSONObject jSONObject = new JSONObject();
                int i3 = i;
                if (i3 != -1) {
                    jSONObject.put("user_volume_change", i3);
                }
                int i4 = i2;
                if (i4 != -1) {
                    jSONObject.put("user_bright_change", i4);
                }
                return C10935a.m53374a().m53397vf("system_change").m53378a(jSONObject.toString());
            }
        }, "system_change", true);
    }

    /* JADX INFO: renamed from: vf */
    private void m53430vf(final InterfaceC7545vf interfaceC7545vf, final String str, boolean z) {
        final long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        C10940a.m53409t().mo49490vf(new InterfaceC7545vf() { // from class: com.byazt.yq.h.7
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                C10935a c10935a = (C10935a) interfaceC7545vf.mo27576vf();
                c10935a.m53397vf(str);
                c10935a.m53396vf(jCurrentTimeMillis);
                return c10935a;
            }
        }, str, true);
    }

    /* JADX INFO: renamed from: t */
    private void m53424t(InterfaceC7545vf interfaceC7545vf, String str) {
        m53430vf(interfaceC7545vf, str, true);
    }

    /* JADX INFO: renamed from: dt */
    private void m53422dt(final InterfaceC7545vf interfaceC7545vf, final String str) {
        final long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        C10940a.m53409t().mo49490vf(new InterfaceC7545vf() { // from class: com.byazt.yq.h.8
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                C10935a c10935a = (C10935a) interfaceC7545vf.mo27576vf();
                c10935a.m53397vf(str);
                c10935a.m53396vf(jCurrentTimeMillis);
                return c10935a;
            }
        }, str, true);
    }

    /* JADX INFO: renamed from: vf */
    public void m53477vf(InterfaceC7545vf interfaceC7545vf) {
        m53424t(interfaceC7545vf, "outer_call");
    }

    /* JADX INFO: renamed from: a */
    public void m53440a(InterfaceC7545vf interfaceC7545vf) {
        m53424t(interfaceC7545vf, "outer_call_send");
    }

    /* JADX INFO: renamed from: t */
    public void m53456t(InterfaceC7545vf interfaceC7545vf) {
        m53424t(interfaceC7545vf, "outer_call_no_rsp");
    }

    /* JADX INFO: renamed from: dt */
    public void m53446dt(InterfaceC7545vf interfaceC7545vf) {
        m53424t(interfaceC7545vf, "load_timeout");
    }

    /* JADX INFO: renamed from: i */
    public void m53451i(InterfaceC7545vf interfaceC7545vf) {
        m53422dt(interfaceC7545vf, "express_ad_render");
    }

    /* JADX INFO: renamed from: vf */
    public void m53467vf(final long j, final String str, final InterfaceC7545vf interfaceC7545vf) {
        if (interfaceC7545vf == null) {
            return;
        }
        C10940a.m53409t().mo49490vf(new InterfaceC7545vf() { // from class: com.byazt.yq.h.9
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                C10935a c10935a = (C10935a) interfaceC7545vf.mo27576vf();
                c10935a.m53397vf(str);
                c10935a.m53396vf(j);
                return c10935a;
            }
        }, str, true);
    }

    /* JADX INFO: renamed from: vf */
    private boolean m53434vf(String str, int i) {
        InterfaceC10751t interfaceC10751tM44356vf = C9389a.m44356vf();
        int i2 = interfaceC10751tM44356vf.get(str, 0);
        boolean z = (i2 & 2) == 0 || (i2 & 1) != i;
        if (z) {
            interfaceC10751tM44356vf.put(str, i + 2);
        }
        return z;
    }

    /* JADX INFO: renamed from: vf */
    public void m53461vf(final int i, C7088k c7088k, final boolean z) {
        final String strValueOf = String.valueOf(C11136po.m54514l(c7088k));
        if (m53434vf(strValueOf, z ? 1 : 0)) {
            C10940a.m53409t().mo49490vf(new InterfaceC7545vf() { // from class: com.byazt.yq.h.10
                @Override // com.byazt.p331dq.InterfaceC7545vf
                /* JADX INFO: renamed from: vf */
                public InterfaceC10936vf mo27576vf() throws Exception {
                    C10935a c10935aM53393t = C10935a.m53374a().m53395vf(i).m53393t(strValueOf);
                    if (z) {
                        c10935aM53393t.m53397vf("reg_creative");
                    } else {
                        c10935aM53393t.m53397vf("no_reg_creative");
                    }
                    return c10935aM53393t;
                }
            }, z ? "reg_creative" : "no_reg_creative", true);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m53479vf(final C10935a c10935a) {
        if (m53421a(c10935a)) {
            return;
        }
        c10935a.m53397vf("load_icon_error");
        C10940a.m53409t().mo49490vf(new InterfaceC7545vf() { // from class: com.byazt.yq.h.11
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                return c10935a;
            }
        }, "load_icon_error", true);
    }

    /* JADX INFO: renamed from: w */
    public void m53494w(InterfaceC7545vf interfaceC7545vf) {
        m53422dt(interfaceC7545vf, "show_backup_endcard");
    }

    /* JADX INFO: renamed from: mj */
    public void m53453mj(InterfaceC7545vf interfaceC7545vf) {
        m53424t(interfaceC7545vf, "splash_creative_check");
    }

    /* JADX INFO: renamed from: vf */
    public void m53493vf(final boolean z, final String[] strArr) {
        C10940a.m53409t().mo49490vf(new InterfaceC7545vf() { // from class: com.byazt.yq.h.13
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("if_sd", z ? 1 : 0);
                    String[] strArr2 = strArr;
                    if (strArr2 != null && strArr2.length > 0) {
                        StringBuilder sb = new StringBuilder();
                        for (String str : strArr) {
                            if (!TextUtils.isEmpty(str)) {
                                sb.append(str);
                                sb.append(SymbolExpUtil.SYMBOL_COMMA);
                            }
                        }
                        jSONObject.put(DownloadView.CLICK_DOWNLOAD_INFO_TYPE_PERMISSION, sb.toString());
                    }
                } catch (Throwable unused) {
                }
                return C10935a.m53374a().m53397vf("download_permission").m53396vf(System.currentTimeMillis() / 1000).m53378a(jSONObject.toString());
            }
        }, "download_permission", true);
    }

    /* JADX INFO: renamed from: y */
    public void m53496y(final InterfaceC7545vf interfaceC7545vf) {
        if (interfaceC7545vf == null) {
            return;
        }
        C10940a.m53409t().mo49490vf(new InterfaceC7545vf() { // from class: com.byazt.yq.h.14
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                return ((C10935a) interfaceC7545vf.mo27576vf()).m53397vf("app_env").m53396vf(System.currentTimeMillis() / 1000);
            }
        }, "app_env", true);
    }

    /* JADX INFO: renamed from: vf */
    public void m53485vf(final String str, final String str2, final String str3, final boolean z) {
        C10940a.m53409t().mo49490vf(new InterfaceC7545vf() { // from class: com.byazt.yq.h.15
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                C10935a c10935aM53397vf = C10935a.m53374a().m53397vf("get_bidding_token");
                boolean zM52216a = C9390c.m44357a().m52216a(str);
                JSONObject jSONObject = new JSONObject();
                if (zM52216a) {
                    if (!TextUtils.isEmpty(str2)) {
                        jSONObject.put("cache_req_id", str2);
                    }
                    if (TextUtils.equals(str3, "0")) {
                        jSONObject.put("no_cache_reason", 0);
                    } else if (TextUtils.equals(str3, "1")) {
                        jSONObject.put("no_cache_reason", 1);
                    }
                }
                if (z) {
                    jSONObject.put("opt_sample", 1);
                }
                c10935aM53397vf.m53378a(jSONObject.toString());
                return c10935aM53397vf;
            }
        }, "get_bidding_token", z);
    }

    /* JADX INFO: renamed from: vf */
    public void m53466vf(final long j, final C8620i c8620i) {
        C10940a.m53409t().mo49490vf(new InterfaceC7545vf() { // from class: com.byazt.yq.h.16
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("duration", j);
                jSONObject.put("ext_plugin_code", C9406n.m44682a());
                C8620i c8620i2 = c8620i;
                if (c8620i2 != null) {
                    jSONObject.put("success", c8620i2.m39947vf() ? 1 : 0);
                    C8623mj c8623mjM39946a = c8620i.m39946a();
                    if (c8623mjM39946a != null) {
                        jSONObject.put("msg", c8623mjM39946a.toString());
                        jSONObject.put("code", c8623mjM39946a.m39966vf());
                    }
                }
                return C10935a.m53374a().m53397vf("pitaya_init").m53378a(jSONObject.toString());
            }
        }, "pitaya_init", true);
    }

    /* JADX INFO: renamed from: vf */
    public void m53486vf(final String str, final String str2, final boolean z, final long j, final JSONObject jSONObject, final JSONObject jSONObject2, final JSONObject jSONObject3) {
        C10940a.m53409t().mo49490vf(new InterfaceC7545vf() { // from class: com.byazt.yq.h.17
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("duration", j);
                jSONObject4.put("business", str);
                jSONObject4.put("biztype", str2);
                jSONObject4.put("result", z);
                JSONObject jSONObject5 = jSONObject;
                if (jSONObject5 != null) {
                    jSONObject4.put("package_info", jSONObject5.toString());
                }
                JSONObject jSONObject6 = jSONObject2;
                if (jSONObject6 != null) {
                    jSONObject4.put("error_info", jSONObject6.toString());
                }
                JSONObject jSONObject7 = jSONObject3;
                if (jSONObject7 != null) {
                    jSONObject4.put("common_info", jSONObject7.toString());
                }
                jSONObject4.put("ext_plugin_code", C9406n.m44682a());
                return C10935a.m53374a().m53397vf("pitaya_run_task").m53378a(jSONObject4.toString());
            }
        }, "pitaya_run_task", true);
    }

    /* JADX INFO: renamed from: vf */
    public void m53462vf(final int i, C9391cp c9391cp) {
        if (c9391cp == null) {
            return;
        }
        final JSONObject jSONObjectM44367vf = c9391cp.m44367vf(-1L);
        final long jM44364a = c9391cp.m44364a();
        C10940a.m53409t().mo49490vf(new InterfaceC7545vf() { // from class: com.byazt.yq.h.18
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                C10935a c10935aM53397vf = C10935a.m53374a().m53397vf("bid_token_time");
                try {
                    jSONObjectM44367vf.put("total", jM44364a);
                    jSONObjectM44367vf.put("opt_sample", 1);
                    jSONObjectM44367vf.put("slot_type", i);
                    c10935aM53397vf.m53378a(jSONObjectM44367vf.toString());
                } catch (Throwable unused) {
                }
                return c10935aM53397vf;
            }
        }, "get_bidding_token", true);
    }

    /* JADX INFO: renamed from: vf */
    public void m53460vf(final int i, final long j, final String str, final int i2) {
        C10940a.m53409t().mo49490vf(new InterfaceC7545vf() { // from class: com.byazt.yq.h.19
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                C10935a c10935aM53397vf = C10935a.m53374a().m53397vf("encrypt_track");
                try {
                    JSONObject jSONObject = new JSONObject();
                    long j2 = j;
                    if (j2 >= 0) {
                        jSONObject.put(HiAnalyticsConstant.BI_KEY_COST_TIME, j2);
                    }
                    jSONObject.put("opt_sample", 1);
                    int i3 = i;
                    if (i3 != -1) {
                        jSONObject.put("event_res", i3);
                    }
                    int i4 = i2;
                    if (i4 != -1 && i == 3) {
                        jSONObject.put("armor_load_status", i4);
                    }
                    if (!TextUtils.isEmpty(str)) {
                        jSONObject.put("type", str);
                    }
                    c10935aM53397vf.m53378a(jSONObject.toString());
                } catch (Throwable unused) {
                }
                return c10935aM53397vf;
            }
        }, "encrypt_track", true);
    }

    /* JADX INFO: renamed from: vf */
    public void m53459vf(final int i, final long j, final Boolean bool, final String str) {
        C10940a.m53409t().mo49490vf(new InterfaceC7545vf() { // from class: com.byazt.yq.h.20
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                C10935a c10935aM53397vf = C10935a.m53374a().m53397vf("encrypt_track");
                try {
                    JSONObject jSONObject = new JSONObject();
                    long j2 = j;
                    if (j2 >= 0) {
                        jSONObject.put(HiAnalyticsConstant.BI_KEY_COST_TIME, j2);
                    }
                    Boolean bool2 = bool;
                    if (bool2 != null) {
                        jSONObject.put("init_succ", bool2.booleanValue() ? 1 : 2);
                    }
                    jSONObject.put("opt_sample", 1);
                    int i2 = i;
                    if (i2 != -1) {
                        jSONObject.put("event_res", i2);
                    }
                    if (!TextUtils.isEmpty(str)) {
                        jSONObject.put("type", str);
                    }
                    c10935aM53397vf.m53378a(jSONObject.toString());
                } catch (Throwable unused) {
                }
                return c10935aM53397vf;
            }
        }, "encrypt_track", true);
    }

    /* JADX INFO: renamed from: vf */
    public void m53458vf(final int i) {
        C10940a.m53409t().mo49490vf(new InterfaceC7545vf() { // from class: com.byazt.yq.h.21
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                return C10935a.m53374a().m53397vf("has_pre_req").m53377a(i);
            }
        }, "has_pre_req", true);
    }

    /* JADX INFO: renamed from: vf */
    public void m53463vf(final int i, final String str, final String str2, final String str3, final String str4) {
        C10940a.m53409t().mo49490vf(new InterfaceC7545vf() { // from class: com.byazt.yq.h.22
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("fetch_adm", i == 0 ? 1 : 0);
                jSONObject.put("code", i);
                jSONObject.put("msg", str);
                jSONObject.put("material_keys", str4);
                return C10935a.m53374a().m53397vf("fetch_adm_status").m53377a(i).m53393t(str3).m53399w(str2).m53378a(jSONObject.toString());
            }
        }, "fetch_adm_status", true);
    }

    /* JADX INFO: renamed from: a */
    public void m53437a(final int i) {
        C10940a.m53409t().mo49490vf(new InterfaceC7545vf() { // from class: com.byazt.yq.h.24
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                return C10935a.m53374a().m53397vf("get_ad_cache_failed").m53377a(i);
            }
        }, "get_ad_cache_failed", true);
    }

    /* JADX INFO: renamed from: vf */
    public void m53481vf(final String str) {
        if (str == null) {
            return;
        }
        C10940a.m53409t().mo49490vf(new InterfaceC7545vf() { // from class: com.byazt.yq.h.25
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                return C10935a.m53374a().m53397vf("error_ad_info").m53396vf(System.currentTimeMillis() / 1000).m53383g(str);
            }
        }, "error_ad_info", true);
    }

    /* JADX INFO: renamed from: a */
    public void m53441a(InterfaceC7545vf interfaceC7545vf, String str) {
        C10940a.m53409t().mo49490vf(interfaceC7545vf, str, true);
    }

    /* JADX INFO: renamed from: vf */
    public void m53490vf(final String str, final JSONObject jSONObject, final JSONObject jSONObject2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m53441a(new InterfaceC7545vf() { // from class: com.byazt.yq.h.26
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                C10935a c10935aM53397vf = C10935a.m53374a().m53397vf(str);
                JSONObject jSONObject3 = jSONObject2;
                if (jSONObject3 != null) {
                    c10935aM53397vf.m53378a(jSONObject3.toString());
                }
                JSONObject jSONObject4 = jSONObject;
                if (jSONObject4 != null) {
                    String strOptString = jSONObject4.optString("rit");
                    String strOptString2 = jSONObject.optString(InnoMain.INNO_KEY_CID);
                    int iOptInt = jSONObject.optInt("adtype");
                    String strOptString3 = jSONObject.optString("req_id");
                    String strOptString4 = jSONObject.optString("duration");
                    c10935aM53397vf.m53393t(strOptString);
                    c10935aM53397vf.m53395vf(iOptInt);
                    c10935aM53397vf.m53379dt(strOptString2);
                    c10935aM53397vf.m53399w(strOptString3);
                    c10935aM53397vf.m53385i(strOptString4);
                }
                return c10935aM53397vf;
            }
        }, str);
    }

    /* JADX INFO: renamed from: vf */
    public void m53488vf(final String str, final JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m53441a(new InterfaceC7545vf() { // from class: com.byazt.yq.h.27
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                C10935a c10935aM53397vf = C10935a.m53374a().m53397vf(str);
                JSONObject jSONObject2 = jSONObject;
                if (jSONObject2 != null) {
                    c10935aM53397vf.m53378a(jSONObject2.toString());
                }
                return c10935aM53397vf;
            }
        }, str);
    }

    /* JADX INFO: renamed from: vf */
    public void m53473vf(C7088k c7088k, String str) {
        if (c7088k == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("type", str);
            jSONObject.putOpt("req_id", c7088k.mo28151cp());
            jSONObject.putOpt(oO00OOOo.OooO0OO, c7088k.mo28335p());
            jSONObject.putOpt(InnoMain.INNO_KEY_CID, c7088k.mo28171dt());
        } catch (JSONException unused) {
        }
        m53489vf("showTime", jSONObject, (Throwable) null);
    }

    /* JADX INFO: renamed from: vf */
    public void m53487vf(String str, Throwable th) {
        m53489vf(str, (JSONObject) null, th);
    }

    /* JADX INFO: renamed from: vf */
    public void m53492vf(final JSONObject jSONObject, final JSONObject jSONObject2) {
        m53441a(new InterfaceC7545vf() { // from class: com.byazt.yq.h.28
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("request", jSONObject);
                jSONObject3.put("response", jSONObject2);
                return C10935a.m53374a().m53397vf("device_register").m53378a(jSONObject3.toString());
            }
        }, "device_register");
    }

    /* JADX INFO: renamed from: vf */
    public void m53489vf(final String str, final JSONObject jSONObject, final Throwable th) {
        if (C10945i.m53498vf(str, 1.0d)) {
            m53441a(new InterfaceC7545vf() { // from class: com.byazt.yq.h.29
                @Override // com.byazt.p331dq.InterfaceC7545vf
                /* JADX INFO: renamed from: vf */
                public InterfaceC10936vf mo27576vf() throws Exception {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.putOpt("scene", str);
                    jSONObject2.putOpt(AtomString.ATOM_object, jSONObject);
                    Throwable th2 = th;
                    if (th2 != null) {
                        jSONObject2.putOpt("exception", Log.getStackTraceString(th2));
                    }
                    return C10935a.m53374a().m53397vf("exception").m53378a(jSONObject2.toString());
                }
            }, "exception");
        }
    }

    /* JADX INFO: renamed from: a */
    public void m53443a(final String str, final JSONObject jSONObject) {
        m53441a(new InterfaceC7545vf() { // from class: com.byazt.yq.h.30
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt("scene", str);
                jSONObject2.putOpt(AtomString.ATOM_object, jSONObject);
                return C10935a.m53374a().m53397vf("soverify_result").m53378a(jSONObject2.toString());
            }
        }, "soverify_result");
    }

    /* JADX INFO: renamed from: a */
    public void m53444a(final JSONObject jSONObject) {
        m53441a(new InterfaceC7545vf() { // from class: com.byazt.yq.h.31
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                return C10935a.m53374a().m53397vf("saas_schema").m53378a(jSONObject.toString());
            }
        }, "saas_schema");
    }

    /* JADX INFO: renamed from: t */
    public void m53457t(final JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        m53441a(new InterfaceC7545vf() { // from class: com.byazt.yq.h.32
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                return C10935a.m53374a().m53397vf("saas_playable_end_card").m53378a(jSONObject.toString());
            }
        }, "saas_playable_end_card");
    }

    /* JADX INFO: renamed from: vf */
    public void m53471vf(final C7088k c7088k, final long j, final boolean z, final boolean z2) {
        m53441a(new InterfaceC7545vf() { // from class: com.byazt.yq.h.34
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("req_id", c7088k.mo28151cp());
                jSONObject.put("auth", z);
                jSONObject.put("duration", j);
                jSONObject.put("time_out", z2);
                C7068dd c7068ddMo28114C_ = c7088k.mo28114C_();
                if (c7068ddMo28114C_ != null) {
                    jSONObject.put("saas_info", c7068ddMo28114C_.m27749vf());
                }
                jSONObject.put("ext", c7088k.mo28488w_());
                return C10935a.m53374a().m53397vf("auth_time").m53378a(jSONObject.toString());
            }
        }, "auth_time");
    }

    /* JADX INFO: renamed from: vf */
    public void m53484vf(final String str, final String str2, final int i, final JSONObject jSONObject) {
        m53441a(new InterfaceC7545vf() { // from class: com.byazt.yq.h.35
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt(C4576a.a.f11990b, str2);
                jSONObject2.putOpt("event", str);
                jSONObject2.putOpt(AtomString.ATOM_object, jSONObject);
                jSONObject2.putOpt("state", Integer.valueOf(i));
                return C10935a.m53374a().m53397vf("convert_event").m53378a(jSONObject2.toString());
            }
        }, "convert_event");
    }

    /* JADX INFO: renamed from: dt */
    public void m53448dt(JSONObject jSONObject) {
        m53488vf("live_init_success", jSONObject);
    }

    /* JADX INFO: renamed from: i */
    public void m53452i(JSONObject jSONObject) {
        m53488vf("live_init_start", jSONObject);
    }

    /* JADX INFO: renamed from: vf */
    public void m53469vf(final C7088k c7088k, final int i, final int i2, final View view) {
        m53441a(new InterfaceC7545vf() { // from class: com.byazt.yq.h.36
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                C10935a c10935aM53397vf = C10935a.m53374a().m53393t(String.valueOf(C11136po.m54514l(c7088k))).m53395vf(i).m53397vf("register_info");
                C7088k c7088k2 = c7088k;
                if (c7088k2 != null) {
                    c10935aM53397vf.m53399w(c7088k2.mo28151cp());
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("result", i2);
                jSONObject.put("targetIsNull", view == null ? 1 : 0);
                C10582vf.m51640vf(jSONObject, c7088k);
                c10935aM53397vf.m53378a(jSONObject.toString());
                return c10935aM53397vf;
            }
        }, "register_info");
    }

    /* JADX INFO: renamed from: vf */
    public void m53472vf(final C7088k c7088k, final Object obj) {
        m53441a(new InterfaceC7545vf() { // from class: com.byazt.yq.h.37
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                C10935a c10935aM53397vf = C10935a.m53374a().m53397vf("upie_img_play_success");
                C7088k c7088k2 = c7088k;
                if (c7088k2 != null) {
                    c10935aM53397vf.m53399w(c7088k2.mo28151cp());
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("duration", obj);
                C10582vf.m51640vf(jSONObject, c7088k);
                c10935aM53397vf.m53378a(jSONObject.toString());
                return c10935aM53397vf;
            }
        }, "upie_img_play_success");
    }

    /* JADX INFO: renamed from: a */
    public void m53438a(final C7088k c7088k, final int i, final String str) {
        m53441a(new InterfaceC7545vf() { // from class: com.byazt.yq.h.38
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                C10935a c10935aM53397vf = C10935a.m53374a().m53397vf("upie_img_play_fail");
                C7088k c7088k2 = c7088k;
                if (c7088k2 != null) {
                    c10935aM53397vf.m53399w(c7088k2.mo28151cp());
                }
                c10935aM53397vf.m53377a(i);
                c10935aM53397vf.m53390mj(str);
                JSONObject jSONObject = new JSONObject();
                C10582vf.m51640vf(jSONObject, c7088k);
                c10935aM53397vf.m53378a(jSONObject.toString());
                return c10935aM53397vf;
            }
        }, "upie_img_play_fail");
    }

    /* JADX INFO: renamed from: a */
    public void m53439a(final C7088k c7088k, final String str) {
        m53441a(new InterfaceC7545vf() { // from class: com.byazt.yq.h.39
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                C10935a c10935aM53397vf = C10935a.m53374a().m53397vf("uttie_start");
                C7088k c7088k2 = c7088k;
                if (c7088k2 != null) {
                    c10935aM53397vf.m53399w(c7088k2.mo28151cp());
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("uttie_url", str);
                c10935aM53397vf.m53378a(jSONObject.toString());
                return c10935aM53397vf;
            }
        }, "uttie_start");
    }

    /* JADX INFO: renamed from: vf */
    public void m53474vf(final C7088k c7088k, final String str, final long j) {
        m53441a(new InterfaceC7545vf() { // from class: com.byazt.yq.h.40
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                C10935a c10935aM53397vf = C10935a.m53374a().m53397vf("uttie_played");
                C7088k c7088k2 = c7088k;
                if (c7088k2 != null) {
                    c10935aM53397vf.m53399w(c7088k2.mo28151cp());
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("uttie_url", str);
                jSONObject.put("duration", j);
                c10935aM53397vf.m53378a(jSONObject.toString());
                return c10935aM53397vf;
            }
        }, "uttie_played");
    }

    /* JADX INFO: renamed from: t */
    public void m53455t(final C7088k c7088k, final String str) {
        m53441a(new InterfaceC7545vf() { // from class: com.byazt.yq.h.41
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                C10935a c10935aM53397vf = C10935a.m53374a().m53397vf("uttie_close");
                C7088k c7088k2 = c7088k;
                if (c7088k2 != null) {
                    c10935aM53397vf.m53399w(c7088k2.mo28151cp());
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("uttie_url", str);
                c10935aM53397vf.m53378a(jSONObject.toString());
                return c10935aM53397vf;
            }
        }, "uttie_close");
    }

    /* JADX INFO: renamed from: vf */
    public void m53475vf(final C7088k c7088k, final String str, final JSONObject jSONObject) {
        m53441a(new InterfaceC7545vf() { // from class: com.byazt.yq.h.42
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                C10935a c10935aM53397vf = C10935a.m53374a().m53397vf(str);
                C7088k c7088k2 = c7088k;
                if (c7088k2 != null) {
                    c10935aM53397vf.m53399w(c7088k2.mo28151cp()).m53401y(c7088k.mo28488w_());
                }
                JSONObject jSONObject2 = jSONObject;
                if (jSONObject2 != null) {
                    c10935aM53397vf.m53378a(jSONObject2.toString());
                }
                return c10935aM53397vf;
            }
        }, str);
    }

    /* JADX INFO: renamed from: dt */
    public void m53445dt(C7088k c7088k, String str) {
        m53475vf(c7088k, str, (JSONObject) null);
    }

    /* JADX INFO: renamed from: w */
    public void m53495w(final JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        C10940a.m53409t().mo49490vf(new InterfaceC7545vf() { // from class: com.byazt.yq.h.44
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                C10935a c10935aM53397vf = C10935a.m53374a().m53397vf("device_qty_compare");
                c10935aM53397vf.m53378a(jSONObject.toString());
                return c10935aM53397vf;
            }
        }, "device_qty_compare", true);
    }

    /* JADX INFO: renamed from: mj */
    public void m53454mj(final JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        C10940a.m53409t().mo49490vf(new InterfaceC7545vf() { // from class: com.byazt.yq.h.45
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                C10935a c10935aM53397vf = C10935a.m53374a().m53397vf("device_bytebench");
                c10935aM53397vf.m53378a(jSONObject.toString());
                return c10935aM53397vf;
            }
        }, "device_bytebench", true);
    }

    /* JADX INFO: renamed from: y */
    public void m53497y(final JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        C10940a.m53409t().mo49490vf(new InterfaceC7545vf() { // from class: com.byazt.yq.h.46
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                C10935a c10935aM53397vf = C10935a.m53374a().m53397vf("render_timeout_opt");
                c10935aM53397vf.m53378a(jSONObject.toString());
                return c10935aM53397vf;
            }
        }, "render_timeout_opt", true);
    }

    /* JADX INFO: renamed from: g */
    public void m53450g(final JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        C10940a.m53409t().mo49490vf(new InterfaceC7545vf() { // from class: com.byazt.yq.h.47
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                C10935a c10935aM53397vf = C10935a.m53374a().m53397vf("landingpage_check_info");
                c10935aM53397vf.m53378a(jSONObject.toString());
                return c10935aM53397vf;
            }
        }, "landingpage_check_info", true);
    }

    /* JADX INFO: renamed from: vf */
    public static void m53431vf(final C7762a c7762a, final long j, final long j2, final long j3, final int i, final int i2, final int i3) {
        m53426vf().m53453mj(new InterfaceC7545vf() { // from class: com.byazt.yq.h.48
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                int i4 = i3 > 0 ? 2 : 1;
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("available_type", Integer.valueOf(i4));
                jSONObject.putOpt("creative_check_duration", Long.valueOf(j2));
                jSONObject.putOpt("total_duration", Long.valueOf(j3));
                jSONObject.putOpt("ad_slot_type", Integer.valueOf(i));
                jSONObject.putOpt("check_count", Integer.valueOf(i2));
                jSONObject.putOpt("success_count", Integer.valueOf(i3));
                return C10935a.m53374a().m53395vf(i).m53393t(c7762a.mo28810dt()).m53377a((int) j).m53378a(jSONObject.toString());
            }
        });
    }

    /* JADX INFO: renamed from: fo */
    public void m53449fo(final JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        C10940a.m53409t().mo49490vf(new InterfaceC7545vf() { // from class: com.byazt.yq.h.49
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                C10935a c10935aM53397vf = C10935a.m53374a().m53397vf("type_realtime_feature_cost");
                c10935aM53397vf.m53378a(jSONObject.toString());
                return c10935aM53397vf;
            }
        }, "type_realtime_feature_cost", true);
    }

    /* JADX INFO: renamed from: vf */
    public void m53468vf(final C7088k c7088k, final float f, final float f2, final float f3, final float f4, final View view) {
        m53441a(new InterfaceC7545vf() { // from class: com.byazt.yq.h.50
            /* JADX WARN: Removed duplicated region for block: B:22:0x0081  */
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public InterfaceC10936vf mo27576vf() throws Exception {
                float fAbs;
                C10935a c10935aM53397vf = C10935a.m53374a().m53397vf("video_size_gap");
                C7088k c7088k2 = c7088k;
                if (c7088k2 != null) {
                    c10935aM53397vf.m53399w(c7088k2.mo28151cp());
                }
                JSONObject jSONObject = new JSONObject();
                C10582vf.m51640vf(jSONObject, c7088k);
                C7088k c7088k3 = c7088k;
                jSONObject.put("image_mode", c7088k3 != null ? c7088k3.m28539zc() : 0);
                C7088k c7088k4 = c7088k;
                jSONObject.put("slot_type", c7088k4 != null ? C11136po.m54586z(c7088k4) : 0);
                jSONObject.put("resolution_w", f3);
                jSONObject.put("resolution_h", f4);
                jSONObject.put("container_w", f);
                jSONObject.put("container_h", f2);
                float f5 = f3;
                float fAbs2 = -1.0f;
                if (f5 != 0.0f) {
                    float f6 = f4;
                    if (f6 != 0.0f) {
                        float f7 = f;
                        if (f7 != 0.0f) {
                            float f8 = f2;
                            fAbs = f8 != 0.0f ? Math.abs((f7 / f8) - (f5 / f6)) : -1.0f;
                        }
                    }
                }
                jSONObject.put("size_gap_value", fAbs);
                float width = view != null ? r2.getWidth() : 0.0f;
                float height = view != null ? r5.getHeight() : 0.0f;
                jSONObject.put("dev_container_w", width);
                jSONObject.put("dev_container_h", height);
                float f9 = f3;
                if (f9 != 0.0f) {
                    float f10 = f4;
                    if (f10 != 0.0f && width != 0.0f && height != 0.0f) {
                        fAbs2 = Math.abs((width / height) - (f9 / f10));
                    }
                }
                jSONObject.put("dev_size_gap_value", fAbs2);
                jSONObject.put("gap_gaosi_fill", 0);
                c10935aM53397vf.m53378a(jSONObject.toString());
                return c10935aM53397vf;
            }
        }, "video_size_gap");
    }

    /* JADX INFO: renamed from: vf */
    public void m53465vf(final long j, final long j2, final int i, final int i2) {
        C10940a.m53409t().mo49490vf(new InterfaceC7545vf() { // from class: com.byazt.yq.h.51
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                C10935a c10935aM53397vf = C10935a.m53374a().m53397vf("encrypt_track");
                try {
                    JSONObject jSONObject = new JSONObject();
                    long j3 = j;
                    if (j3 >= 0) {
                        jSONObject.put("initZeusCostTime", j3);
                    }
                    long j4 = j2;
                    if (j4 > 0) {
                        jSONObject.put("loadCostTime", j4);
                    }
                    jSONObject.put("eventRes", i);
                    jSONObject.put("eventType", i2);
                    c10935aM53397vf.m53378a(jSONObject.toString());
                } catch (Throwable unused) {
                }
                return c10935aM53397vf;
            }
        }, "dex_adapter_track", true);
    }
}
