package com.byazt.rzt;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.p271az.C7063c;
import com.byazt.p271az.C7083i;
import com.byazt.p271az.C7088k;
import com.byazt.p278bf.C7172g;
import com.byazt.p285bo.AbstractC7260t;
import com.byazt.p285bo.AbstractC7261vf;
import com.byazt.p353ep.C7669a;
import com.byazt.p480kh.C8612i;
import com.byazt.p480kh.C8613t;
import com.byazt.p505ln.C8806c;
import com.byazt.p505ln.C8826qa;
import com.byazt.p562oh.C9289dt;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9407ot;
import com.byazt.p575oy.C9414td;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p759wz.C10635y;
import com.byazt.p794yq.C10944h;
import com.byazt.p817zn.C11139r;
import com.byazt.uwb.InterfaceC10281mj;
import com.byazt.yej.InterfaceC10902a;
import com.byazt.zjs.C11074a;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.taobao.android.dinamicx.widget.XQRichTextView;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.Map;
import java.util.function.Function;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.rzt.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 659, 15})
public class C9870t {
    /* JADX INFO: renamed from: vf */
    public static void m47431vf(String str, String str2, C7088k c7088k, JSONObject jSONObject, int i) {
        Function<SparseArray<Object>, Object> functionM44927po = C9420y.m44864qa().m44927po();
        if (functionM44927po == null) {
            return;
        }
        if (c7088k == null) {
            m47438vf(true, functionM44927po, str2, c7088k, jSONObject, str, "", null, i);
            return;
        }
        if (TextUtils.isEmpty(str)) {
            m47438vf(true, functionM44927po, str2, c7088k, jSONObject, str, "", null, i);
            return;
        }
        String strM28255jc = c7088k.m28255jc();
        if (TextUtils.isEmpty(strM28255jc) && c7088k.mo28259jq() != null) {
            strM28255jc = c7088k.mo28259jq().m28936ju();
        }
        m47438vf(false, functionM44927po, str2, c7088k, jSONObject, str, "", strM28255jc, i);
    }

    /* JADX INFO: renamed from: vf */
    public static void m47430vf(String str, C7088k c7088k, JSONObject jSONObject, int i) {
        String str2;
        String str3;
        String strM28037dt;
        Function<SparseArray<Object>, Object> functionM44927po = C9420y.m44864qa().m44927po();
        if (functionM44927po == null) {
            return;
        }
        if (c7088k == null) {
            m47438vf(true, functionM44927po, str, c7088k, jSONObject, null, null, null, i);
            return;
        }
        C7083i c7083iMo28284lg = c7088k.mo28284lg();
        if (c7083iMo28284lg == null) {
            str2 = "";
            str3 = str2;
            strM28037dt = str3;
        } else {
            String strM28034a = c7083iMo28284lg.m28034a();
            String strM28041t = c7083iMo28284lg.m28041t();
            strM28037dt = c7083iMo28284lg.m28037dt();
            str2 = strM28034a;
            str3 = strM28041t;
        }
        m47438vf(false, functionM44927po, str, c7088k, jSONObject, str2, str3, strM28037dt, i);
    }

    /* JADX INFO: renamed from: vf */
    private static void m47438vf(boolean z, Function<SparseArray<Object>, Object> function, String str, C7088k c7088k, JSONObject jSONObject, String str2, String str3, String str4, int i) {
        String str5;
        JSONObject jSONObject2;
        String strMo28422v_;
        String strM27665a;
        boolean zM33293vf;
        if (function == null) {
            return;
        }
        if (z) {
            function.apply(C9289dt.m43885vf().m43888vf(23).m43890vf(Void.class).m43889vf(0, new C11139r().m54614vf("hashCode", Integer.valueOf(i)).m54614vf("mateIsEmpty", Boolean.valueOf(z))).m43887a());
            return;
        }
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("open_ad_sdk_download_extra", C9869a.m47414vf().m47420vf(str).m47417a(jSONObject).m47419vf(c7088k).m47418a());
        } catch (Exception unused) {
        }
        long jLongValue = Double.valueOf(c7088k.mo28171dt()).longValue();
        String strM28759vf = c7088k.m28385su() == null ? null : c7088k.m28385su().m28759vf();
        boolean zM44915mg = C9420y.m44864qa().m44915mg();
        boolean z2 = !C9420y.m44864qa().m44915mg();
        String strMo28488w_ = c7088k.mo28488w_();
        JSONObject jSONObjectM29375vf = C7172g.m29375vf();
        JSONObject jSONObject4 = new JSONObject();
        try {
            int iOptInt = jSONObjectM29375vf.optInt("notification_opt_2", 0);
            if (iOptInt != 1) {
                iOptInt = 0;
            }
            int iM27635qa = C7063c.m27635qa(c7088k);
            if (C9414td.m44762y()) {
                jSONObject2 = jSONObject3;
            } else {
                jSONObject2 = jSONObject3;
                try {
                    jSONObject4.put("cancel_pause_optimise_switch", iM27635qa);
                    jSONObject4.put("cancel_pause_optimise_wifi_retain_switch", iM27635qa);
                    jSONObject4.put("cancel_pause_optimise_apk_retain_switch", iM27635qa);
                    jSONObject4.put("cancel_pause_optimise_download_percent_retain_switch", iM27635qa);
                } catch (JSONException unused2) {
                    str5 = strMo28488w_;
                }
            }
            jSONObject4.put("show_pause_continue_toast", iM27635qa);
            str5 = strMo28488w_;
            try {
                if (iM27635qa == 1) {
                    m47436vf(true, i);
                    jSONObject4.put("download_start_toast_text", jSONObjectM29375vf.optString("download_start_toast_text", "已开始下载，再次点击可暂停或取消该下载任务。"));
                } else if (C9390c.m44357a().m52373rx()) {
                    m47436vf(true, i);
                    jSONObject4.put("enable_notification_ui", 1);
                    jSONObject4.put("download_start_toast_text", "下载中，可在通知栏暂停或取消");
                }
                jSONObject4.put("notification_opt_2", iOptInt);
                jSONObject4.put("is_use_obm_convert", C7063c.m27620a(c7088k));
            } catch (JSONException unused3) {
            }
        } catch (JSONException unused4) {
            str5 = strMo28488w_;
            jSONObject2 = jSONObject3;
        }
        String strMo28513y = "";
        if (c7088k.mo28227h() != null) {
            strM27665a = c7088k.mo28227h().m27665a();
            strMo28422v_ = c7088k.mo28422v_();
            if (c7088k.mo28227h().m27668i() != 2 || C7088k.m28108t(c7088k)) {
                if (c7088k.mo28227h().m27668i() == 1) {
                    strMo28513y = c7088k.mo28227h().m27667dt();
                } else {
                    strMo28513y = c7088k.mo28513y();
                }
            }
        } else {
            strMo28422v_ = "";
            strMo28513y = c7088k.mo28513y();
            strM27665a = strMo28422v_;
        }
        int i2 = C9414td.f41929dt;
        if (i2 >= 7000 && i2 < 7300) {
            boolean zM40980vf = C8806c.m40980vf(C9390c.getContext());
            zM33293vf = C9390c.m44357a().m52353pw();
            if (!zM40980vf) {
                zM33293vf = C7669a.m33293vf();
            }
        } else {
            zM33293vf = C7669a.m33293vf();
        }
        String strM51848vf = C10635y.m51848vf(c7088k, str2, false);
        if (!TextUtils.isEmpty(strM51848vf)) {
            C10635y.m51849vf(C7063c.m27627h(c7088k), jSONObject4);
        }
        function.apply(C9289dt.m43885vf().m43888vf(23).m43890vf(Void.class).m43889vf(0, new C11139r().m54614vf("mateIsEmpty", Boolean.FALSE).m54614vf("id", Long.valueOf(jLongValue)).m54614vf("appIcon", strM28759vf).m54614vf("isShowNotification", Boolean.valueOf(zM44915mg)).m54614vf("isAutoInstallWithoutNotification", Boolean.valueOf(z2)).m54614vf("logExtra", str5).m54614vf("extraJson", jSONObject2).m54614vf("downloadSettings", jSONObject4).m54614vf("filePath", strM51848vf).m54614vf("appName", str3).m54614vf("downloadUrl", str2).m54614vf("packageName", str4).m54614vf("isNeedIndependentProcess", Boolean.valueOf(zM33293vf)).m54614vf(XQRichTextView.E_OPEN_URL, strM27665a).m54614vf("webTitle", strMo28422v_).m54614vf("hashCode", Integer.valueOf(i)).m54614vf("webUrl", strMo28513y)).m43887a());
    }

    /* JADX INFO: renamed from: vf */
    public static void m47426vf(C7088k c7088k, int i, boolean z) {
        boolean zM28705a;
        boolean zM28708vf;
        boolean z2;
        Function<SparseArray<Object>, Object> functionM44927po = C9420y.m44864qa().m44927po();
        if (functionM44927po == null) {
            return;
        }
        int iM27624dt = C7063c.m27624dt(c7088k);
        int iM27629i = C7063c.m27629i(c7088k);
        if (c7088k != null && (!TextUtils.isEmpty(c7088k.mo28178e()) || z)) {
            iM27629i = 2;
        }
        if (c7088k == null || c7088k.m28386sv() == null) {
            zM28705a = false;
            zM28708vf = false;
            z2 = false;
        } else {
            zM28708vf = c7088k.m28386sv().m28708vf();
            zM28705a = c7088k.m28386sv().m28705a();
            z2 = true;
        }
        functionM44927po.apply(C9289dt.m43885vf().m43888vf(25).m43890vf(Void.class).m43889vf(0, new C11139r().m54614vf("autoOpen", Integer.valueOf(iM27624dt)).m54614vf("downloadMode", Integer.valueOf(iM27629i)).m54614vf("isHaveDownloadSdkConfig", Boolean.valueOf(z2)).m54614vf("hashCode", Integer.valueOf(i)).m54614vf("isEnableAH", Boolean.valueOf(zM28708vf)).m54614vf("isEnableAM", Boolean.valueOf(zM28705a))).m43887a());
    }

    /* JADX INFO: renamed from: vf */
    public static void m47425vf(int i, int i2) {
        Function<SparseArray<Object>, Object> functionM44927po = C9420y.m44864qa().m44927po();
        if (functionM44927po == null) {
            return;
        }
        functionM44927po.apply(C9289dt.m43885vf().m43888vf(26).m43890vf(Void.class).m43889vf(0, new C11139r().m54614vf("hashCode", Integer.valueOf(i2)).m54614vf("downloadMode", Integer.valueOf(i))).m43887a());
    }

    /* JADX INFO: renamed from: vf */
    public static void m47436vf(boolean z, int i) {
        Function<SparseArray<Object>, Object> functionM44927po = C9420y.m44864qa().m44927po();
        if (functionM44927po == null) {
            return;
        }
        functionM44927po.apply(C9289dt.m43885vf().m43888vf(31).m43890vf(Void.class).m43889vf(0, new C11139r().m54614vf("hashCode", Integer.valueOf(i)).m54614vf("isShowToast", Boolean.valueOf(z))).m43887a());
    }

    /* JADX INFO: renamed from: vf */
    public static int m47423vf(Function<SparseArray<Object>, Object> function, int i) {
        if (function == null) {
            return 0;
        }
        Object objApply = function.apply(C9289dt.m43885vf().m43888vf(27).m43890vf(Integer.class).m43889vf(0, new C11139r().m54614vf("hashCode", Integer.valueOf(i))).m43887a());
        if (objApply != null) {
            return ((Integer) objApply).intValue();
        }
        return 0;
    }

    /* JADX INFO: renamed from: vf */
    public static void m47437vf(boolean z, AbstractC7260t abstractC7260t, int i) {
        try {
            Function<SparseArray<Object>, Object> functionM44927po = C9420y.m44864qa().m44927po();
            if (functionM44927po == null) {
                return;
            }
            functionM44927po.apply(C9289dt.m43885vf().m43888vf(28).m43890vf(Void.class).m43889vf(0, new C11139r().m54614vf("isEnableOppoAutoDownload", Boolean.valueOf(z)).m54614vf("hashCode", Integer.valueOf(i)).m54614vf("downloadMarketInterceptor", abstractC7260t)).m43887a());
        } catch (Throwable th) {
            C8826qa.m41128t("xgc_dof", "throwable", th);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m47427vf(AbstractC7260t abstractC7260t, int i) {
        Function<SparseArray<Object>, Object> functionM44927po = C9420y.m44864qa().m44927po();
        if (functionM44927po == null) {
            return;
        }
        functionM44927po.apply(C9289dt.m43885vf().m43888vf(154).m43890vf(Void.class).m43889vf(0, new C11139r().m54614vf("hashCode", Integer.valueOf(i)).m54614vf("downloadMarketInterceptor", abstractC7260t)).m43887a());
    }

    /* JADX INFO: renamed from: vf */
    public static void m47428vf(C9871vf c9871vf, String str, int i, Bitmap bitmap) {
        Function<SparseArray<Object>, Object> functionM44927po = C9420y.m44864qa().m44927po();
        if (functionM44927po == null || c9871vf == null) {
            return;
        }
        functionM44927po.apply(C9289dt.m43885vf().m43888vf(160).m43890vf(Void.class).m43889vf(0, new C11139r().m54614vf("install_app_name", c9871vf.m47456vf()).m54614vf("install_icon_bitmap", bitmap).m54614vf("install_action_type", str).m54614vf("install_click_type", Integer.valueOf(i)).m54614vf("install_enable_target_34", Boolean.valueOf(Build.VERSION.SDK_INT >= 31 && C9390c.m44357a().m52438zc() > 0)).m54614vf("install_package_name", c9871vf.m47454t()).m54614vf("install_tag", c9871vf.m47452mj()).m54614vf("install_value", c9871vf.m47461y()).m54614vf("install_log_extra", c9871vf.m47450i()).m54614vf("install_download_id", Integer.valueOf(c9871vf.m47445dt()))).m43887a());
    }

    /* JADX INFO: renamed from: vf */
    public static AbstractC7260t m47424vf(InterfaceC10281mj interfaceC10281mj, final boolean z) {
        if (interfaceC10281mj == null) {
            return null;
        }
        String strMo28330ot = interfaceC10281mj.mo28330ot();
        if (!TextUtils.isEmpty(strMo28330ot) && C9414td.f41929dt >= 6400) {
            final String strMo28151cp = interfaceC10281mj.mo28151cp();
            final String strMo28335p = interfaceC10281mj.mo28335p();
            final C11074a c11074a = (C11074a) C9407ot.m44698vf(strMo28330ot, C11074a.class);
            if (c11074a != null && !TextUtils.isEmpty(interfaceC10281mj.mo28178e()) && interfaceC10281mj.mo28414u_().m27652w() == 1) {
                return new AbstractC7260t() { // from class: com.byazt.rzt.t.1
                    @Override // com.byazt.p756ww.DownloadMarketInterceptor
                    public Map<String, Object> interceptObmMarket(Map<String, Object> map) {
                        if (map != null) {
                            if (!z) {
                                map.put("is_button", Boolean.FALSE);
                            }
                            Object obj = map.get("is_button");
                            c11074a.m54026vf(100, map);
                            C9870t.m47435vf(map, obj, strMo28151cp, strMo28335p);
                        } else {
                            C10944h c10944hM53426vf = C10944h.m53426vf();
                            Boolean bool = Boolean.FALSE;
                            c10944hM53426vf.m53480vf(bool, bool, "param is null", strMo28151cp, strMo28335p);
                        }
                        return map;
                    }
                };
            }
            C8826qa.m41136vf("dof", "bridge something invalid");
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m47439vf(Uri uri, C7088k c7088k, Context context, String str, int i) {
        if (C9420y.m44864qa().m44927po() == null || c7088k == null) {
            return false;
        }
        m47430vf(str, c7088k, (JSONObject) null, i);
        m47426vf(c7088k, i, false);
        m47429vf(str, i);
        C11139r<String, Object> c11139rM54614vf = new C11139r().m54614vf("hashCode", Integer.valueOf(i)).m54614vf("activity", context).m54614vf("open_market_in_app", Boolean.valueOf(C7063c.m27638tn(c7088k))).m54614vf(ContentProviderManager.PROVIDER_URI, uri);
        C8613t c8613t = new C8613t(context, c7088k);
        c8613t.m39926vf(new C8612i());
        if (m47440vf(c7088k, str, c11139rM54614vf, c8613t)) {
            return true;
        }
        m47422a(c11139rM54614vf, c7088k);
        return true;
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m47440vf(final C7088k c7088k, String str, final Map<String, Object> map, C8613t c8613t) {
        if (!c8613t.m39920dt(false)) {
            return false;
        }
        c8613t.m39929vf(str, new InterfaceC10902a() { // from class: com.byazt.rzt.t.2
            @Override // com.byazt.yej.InterfaceC10902a
            /* JADX INFO: renamed from: vf */
            public void mo35801vf() {
                C9870t.m47422a((Map<String, Object>) map, c7088k);
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m47422a(final Map<String, Object> map, C7088k c7088k) {
        C7172g.m29380vf(new Runnable() { // from class: com.byazt.rzt.t.3
            @Override // java.lang.Runnable
            public void run() {
                if (C9420y.m44864qa().m44927po() != null) {
                    C9420y.m44864qa().m44927po().apply(C9289dt.m43885vf().m43888vf(12).m43890vf(Boolean.class).m43889vf(0, map).m43887a());
                }
            }
        }, c7088k);
    }

    /* JADX INFO: renamed from: vf */
    public static void m47435vf(Map<String, Object> map, Object obj, String str, String str2) {
        Object obj2 = map.get("convert_result");
        if (obj2 != null) {
            C10944h.m53426vf().m53480vf(obj, obj2, "success", str, str2);
            return;
        }
        C10944h c10944hM53426vf = C10944h.m53426vf();
        Boolean bool = Boolean.FALSE;
        c10944hM53426vf.m53480vf(bool, bool, "no intercept result", str, str2);
    }

    /* JADX INFO: renamed from: vf */
    public static void m47429vf(String str, int i) {
        Function<SparseArray<Object>, Object> functionM44927po = C9420y.m44864qa().m44927po();
        if (functionM44927po == null) {
            return;
        }
        functionM44927po.apply(C9289dt.m43885vf().m43888vf(29).m43890vf(Void.class).m43889vf(0, new C11139r().m54614vf("clickButtonTag", str).m54614vf("clickItemTag", str).m54614vf("hashCode", Integer.valueOf(i)).m54614vf("clickStartLabel", "click_start").m54614vf("clickContinueLabel", "click_continue").m54614vf("clickPauseLabel", "click_pause").m54614vf("storageDenyLabel", "download_failed").m54614vf("clickInstallLabel", "click_install").m54614vf("isEnableClickEvent", Boolean.TRUE).m54614vf("isEnableV3Event", Boolean.FALSE)).m43887a());
    }

    /* JADX INFO: renamed from: vf */
    public static void m47432vf(String str, String str2, JSONObject jSONObject, int i) {
        Function<SparseArray<Object>, Object> functionM44927po = C9420y.m44864qa().m44927po();
        if (functionM44927po == null || jSONObject == null) {
            return;
        }
        functionM44927po.apply(C9289dt.m43885vf().m43888vf(29).m43890vf(Void.class).m43889vf(0, new C11139r().m54614vf("clickButtonTag", str).m54614vf("clickItemTag", str2).m54614vf("clickStartLabel", "click_start").m54614vf("clickContinueLabel", "click_continue").m54614vf("clickPauseLabel", "click_pause").m54614vf("storageDenyLabel", "download_failed").m54614vf("clickInstallLabel", "click_install").m54614vf("isEnableClickEvent", Boolean.TRUE).m54614vf("hashCode", Integer.valueOf(i)).m54614vf("isEnableV3Event", Boolean.FALSE).m54614vf("extraEventObject", jSONObject)).m43887a());
    }

    /* JADX INFO: renamed from: a */
    public static void m47421a(int i, int i2) {
        Function<SparseArray<Object>, Object> functionM44927po = C9420y.m44864qa().m44927po();
        if (functionM44927po == null) {
            return;
        }
        functionM44927po.apply(C9289dt.m43885vf().m43888vf(30).m43890vf(Void.class).m43889vf(0, new C11139r().m54614vf("hashCode", Integer.valueOf(i2)).m54614vf("downloadScene", Integer.valueOf(i))).m43887a());
    }

    /* JADX INFO: renamed from: vf */
    public static void m47434vf(Map<String, Object> map, AbstractC7261vf abstractC7261vf) {
        if (map == null || abstractC7261vf == null || map.get("downloadButtonClickListener") != null) {
            return;
        }
        map.put("downloadButtonClickListener", abstractC7261vf);
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m47441vf(String str, String str2, C7088k c7088k, int i) {
        Function<SparseArray<Object>, Object> functionM44927po = C9420y.m44864qa().m44927po();
        if (functionM44927po == null) {
            return false;
        }
        Object objApply = functionM44927po.apply(C9289dt.m43885vf().m43888vf(2).m43890vf(Boolean.class).m43889vf(0, new C11139r().m54614vf("tagIntercept", str).m54614vf("label", str2).m54614vf("hashCode", Integer.valueOf(i)).m54614vf(AtomString.ATOM_meta, c7088k.m28288ll().toString())).m43887a());
        return objApply != null && ((Boolean) objApply).booleanValue();
    }
}
