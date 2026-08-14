package com.byazt.nqo;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import com.byazt.nqo.C9206vf;
import com.byazt.p271az.C7088k;
import com.byazt.p364fe.C7762a;
import com.byazt.p399gv.C8075y;
import com.byazt.p468js.C8567dt;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p817zn.C11136po;
import com.byazt.p817zn.C11144vf;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.lang.ref.WeakReference;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.nqo.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 892, 63})
public final class C9198a {
    /* JADX WARN: Removed duplicated region for block: B:16:0x0049  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m43286vf(C7762a c7762a, boolean z, final String str) {
        Boolean bool;
        String str2;
        String str3;
        String str4;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            if (C9208y.m43430vf(C9205t.m43409vf(), str)) {
                Activity activityM43282vf = m43282vf();
                Boolean bool2 = Boolean.FALSE;
                if (activityM43282vf != null) {
                    String strM43312w = C9199dt.m43312w();
                    C9209z.m43435vf(activityM43282vf);
                    CharSequence title = activityM43282vf.getTitle();
                    String name = activityM43282vf.getClass().getName();
                    Boolean boolValueOf = Boolean.valueOf(activityM43282vf.hasWindowFocus());
                    if (title != null) {
                        String string = title.toString();
                        if (TextUtils.isEmpty(string)) {
                            bool = boolValueOf;
                            str4 = strM43312w;
                            str2 = null;
                        } else {
                            bool = boolValueOf;
                            str4 = strM43312w;
                            str2 = string;
                        }
                        str3 = name;
                    }
                } else {
                    bool = bool2;
                    str2 = null;
                    str3 = null;
                    str4 = null;
                }
                String strMo28817ju = c7762a != null ? c7762a.mo28817ju() : TextNode.PADDING_TEXT;
                if (z) {
                    C9206vf.m43416vf(str, new C9206vf.vf(str2, str3, str4, bool, null, null, strMo28817ju));
                    if (C9208y.m43430vf(C9205t.m43407i(), str)) {
                        final StackTraceElement[] stackTraceElementArrM43434vf = C9208y.m43434vf();
                        final int iM43405a = C9205t.m43405a();
                        C8075y.m36204vf(new AbstractRunnableC10183mj("stage_feature") { // from class: com.byazt.nqo.a.1
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    JSONArray jSONArrayM43427vf = C9208y.m43427vf(stackTraceElementArrM43434vf, iM43405a);
                                    C9206vf.m43418vf(str, jSONArrayM43427vf, (jSONArrayM43427vf == null || jSONArrayM43427vf.length() <= 0) ? TextNode.PADDING_TEXT : C9208y.m43426vf(jSONArrayM43427vf));
                                } catch (Throwable unused) {
                                }
                            }
                        });
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m43283vf(C7088k c7088k, String str) {
        if (c7088k == null || TextUtils.isEmpty(c7088k.m28425vf())) {
            return;
        }
        try {
            if (C9208y.m43430vf(C9205t.m43409vf(), c7088k.m28425vf())) {
                JSONObject jSONObject = new JSONObject();
                C9206vf.vf vfVarM43415vf = C9206vf.m43415vf(c7088k.m28425vf());
                String strMo28817ju = TextNode.PADDING_TEXT;
                if (vfVarM43415vf != null) {
                    jSONObject.put("top_page_title", vfVarM43415vf.f40993vf);
                    jSONObject.put("top_page_name", vfVarM43415vf.f40988a);
                    jSONObject.put("t_name", vfVarM43415vf.f40992t);
                    jSONObject.put("has_window_focus", vfVarM43415vf.f40989dt.booleanValue());
                    JSONArray jSONArray = vfVarM43415vf.f40990i;
                    jSONObject.put("call_chain", jSONArray != null ? jSONArray.toString() : TextNode.PADDING_TEXT);
                    String str2 = vfVarM43415vf.f40994w;
                    if (str2 != null) {
                        strMo28817ju = str2;
                    }
                    jSONObject.put("stack_hash", strMo28817ju);
                    jSONObject.put("media_extra", vfVarM43415vf.f40991mj);
                    jSONObject.put("is_hit_chain", C9208y.m43430vf(C9205t.m43407i(), c7088k.m28425vf()));
                } else {
                    C9209z.m43437vf(jSONObject, (Activity) null);
                    C7762a c7762aM28208fy = c7088k.m28208fy();
                    if (c7762aM28208fy != null) {
                        if (!TextUtils.isEmpty(c7762aM28208fy.mo28817ju())) {
                            strMo28817ju = c7762aM28208fy.mo28817ju();
                        }
                        jSONObject.put("media_extra", strMo28817ju);
                    }
                }
                jSONObject.put("app_version", C11136po.m54494fo());
                jSONObject.put("app_no_tab", C9204mj.m43388t());
                C8567dt.m39456a(c7088k, str, "load_feature", jSONObject);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m43287vf(final String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            if (C9208y.m43430vf(C9205t.m43407i(), str)) {
                final StackTraceElement[] stackTraceElementArrM43434vf = C9208y.m43434vf();
                final int iM43405a = C9205t.m43405a();
                C8075y.m36204vf(new AbstractRunnableC10183mj("stage_feature") { // from class: com.byazt.nqo.a.2
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            C9206vf.m43417vf(str, C9208y.m43427vf(stackTraceElementArrM43434vf, iM43405a));
                        } catch (Throwable unused) {
                        }
                    }
                });
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m43285vf(C7088k c7088k, String str, View view, boolean z) {
        if (c7088k == null || view == null) {
            return;
        }
        try {
            if (C9208y.m43430vf(C9205t.m43409vf(), c7088k.m28425vf())) {
                JSONObject jSONObject = new JSONObject();
                C9209z.m43437vf(jSONObject, (Activity) null);
                JSONArray jSONArrayM43412t = C9206vf.m43412t(c7088k.m28425vf());
                if (jSONArrayM43412t != null) {
                    jSONObject.put("call_chain", jSONArrayM43412t.toString());
                    jSONObject.put("stack_hash", C9208y.m43426vf(jSONArrayM43412t));
                } else {
                    jSONObject.put("call_chain", TextNode.PADDING_TEXT);
                    jSONObject.put("stack_hash", TextNode.PADDING_TEXT);
                }
                boolean zM43430vf = C9208y.m43430vf(C9205t.m43407i(), c7088k.m28425vf());
                C9203l.m43362vf(jSONObject, view, C9205t.m43405a(), zM43430vf);
                jSONObject.put("is_preload", z);
                jSONObject.put("app_version", C11136po.m54494fo());
                jSONObject.put("is_hit_chain", zM43430vf);
                C8567dt.m39456a(c7088k, str, "show_feature", jSONObject);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m43284vf(final C7088k c7088k, final String str, Activity activity, String str2, boolean z) {
        if (c7088k == null) {
            return;
        }
        try {
            if (C9208y.m43430vf(C9205t.m43409vf(), c7088k.m28425vf())) {
                boolean zM43430vf = C9208y.m43430vf(C9205t.m43407i(), c7088k.m28425vf());
                final StackTraceElement[] stackTraceElementArrM43434vf = zM43430vf ? C9208y.m43434vf() : null;
                final int iM43405a = C9205t.m43405a();
                final JSONObject jSONObject = new JSONObject();
                C9209z.m43437vf(jSONObject, activity);
                if (TextUtils.isEmpty(str2)) {
                    str2 = TextNode.PADDING_TEXT;
                }
                jSONObject.put("rit_scene", str2);
                jSONObject.put("is_preload", z);
                jSONObject.put("app_version", C11136po.m54494fo());
                jSONObject.put("is_hit_chain", zM43430vf);
                C8075y.m36204vf(new AbstractRunnableC10183mj("stage_feature") { // from class: com.byazt.nqo.a.3
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            StackTraceElement[] stackTraceElementArr = stackTraceElementArrM43434vf;
                            if (stackTraceElementArr == null) {
                                jSONObject.put("call_chain", TextNode.PADDING_TEXT);
                                jSONObject.put("stack_hash", TextNode.PADDING_TEXT);
                            } else {
                                JSONArray jSONArrayM43427vf = C9208y.m43427vf(stackTraceElementArr, iM43405a);
                                jSONObject.put("call_chain", jSONArrayM43427vf.toString());
                                jSONObject.put("stack_hash", C9208y.m43426vf(jSONArrayM43427vf));
                            }
                            C8567dt.m39456a(c7088k, str, "show_feature", jSONObject);
                        } catch (Throwable unused) {
                        }
                    }
                });
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    private static Activity m43282vf() {
        try {
            C11144vf c11144vfM44932t = C9420y.m44864qa().m44932t();
            WeakReference<Activity> weakReferenceM54665vf = c11144vfM44932t != null ? c11144vfM44932t.m54665vf() : null;
            if (weakReferenceM54665vf != null) {
                return weakReferenceM54665vf.get();
            }
        } catch (Throwable unused) {
        }
        return null;
    }
}
