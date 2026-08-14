package com.byazt.p817zn;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.byazt.p271az.C7063c;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7119w;
import com.byazt.p278bf.C7178y;
import com.byazt.p352eo.BinderC7664vf;
import com.byazt.p353ep.C7669a;
import com.byazt.p399gv.C8075y;
import com.byazt.p456jc.C8500vf;
import com.byazt.p468js.C8573vf;
import com.byazt.p549nr.BaseConstants;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9420y;
import com.byazt.p575oy.InterfaceC9398h;
import com.byazt.p662ss.InterfaceC10003mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10182i;
import com.byazt.p721vl.InterfaceC10342vf;
import com.byazt.p759wz.AbstractC10633vf;
import com.byazt.p794yq.C10944h;
import com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.zn.i */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 104, 73})
public class C11124i {

    /* JADX INFO: renamed from: a */
    public static InterfaceC9398h f50984a;

    /* JADX INFO: renamed from: vf */
    public static final Map<String, vf> f50985vf = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: com.byazt.zn.i$vf */
    public interface vf {
        /* JADX INFO: renamed from: a */
        void mo29385a();

        /* JADX INFO: renamed from: t */
        void mo29386t();

        /* JADX INFO: renamed from: vf */
        void mo29387vf();
    }

    /* JADX INFO: renamed from: vf */
    public static void m54377vf(Context context, String str, String str2, String str3, vf vfVar) {
        if (TextUtils.isEmpty(str) || vfVar == null) {
            return;
        }
        m54386vf(str, vfVar);
        TTDelegateActivity.m55490vf(context, str, str2, str3);
    }

    /* JADX INFO: renamed from: vf */
    public static void m54379vf(final Context context, final String str, final String str2, final String str3, final vf vfVar, final InterfaceC10003mj interfaceC10003mj, final C7088k c7088k) {
        if (TextUtils.isEmpty(str) || vfVar == null) {
            return;
        }
        if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
            return;
        }
        C8075y.m36205vf(new Runnable() { // from class: com.byazt.zn.i.1
            @Override // java.lang.Runnable
            public void run() {
                boolean zM44957vf = C9420y.m44864qa().m44957vf(true);
                if (!C7669a.m33293vf()) {
                    if (C11124i.f50985vf.containsKey(str)) {
                        return;
                    }
                    if (!C11136po.m54489dt() && !zM44957vf) {
                        return;
                    }
                }
                C11124i.m54386vf(str, vfVar);
                TTDelegateActivity.m55492vf(context, str, str2, str3, interfaceC10003mj, c7088k);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m54378vf(final Context context, final String str, final String str2, final String str3, final vf vfVar, final C7088k c7088k) {
        if (TextUtils.isEmpty(str) || vfVar == null) {
            return;
        }
        if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
            return;
        }
        C8075y.m36205vf(new Runnable() { // from class: com.byazt.zn.i.2
            @Override // java.lang.Runnable
            public void run() {
                boolean zM44957vf = C9420y.m44864qa().m44957vf(true);
                if (!C7669a.m33293vf()) {
                    if (C11124i.f50985vf.containsKey(str)) {
                        return;
                    }
                    if (!C11136po.m54489dt() && !zM44957vf) {
                        return;
                    }
                }
                C11124i.m54386vf(str, vfVar);
                TTDelegateActivity.m55491vf(context, str, str2, str3, c7088k);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m54384vf(String str) {
        Map<String, vf> map = f50985vf;
        if (map != null) {
            map.remove(str);
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m54375vf(Context context, String str, vf vfVar, String str2, C7088k c7088k) {
        if (TextUtils.isEmpty(str) || vfVar == null) {
            return;
        }
        m54386vf(str, vfVar);
        TTDelegateActivity.m55489vf(context, str, str2, c7088k);
    }

    /* JADX INFO: renamed from: vf */
    public static void m54383vf(final C7088k c7088k, String str, final Context context, final String str2) {
        if (c7088k == null || context == null || TextUtils.isEmpty(str2)) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = c7088k.m28360qr();
        }
        m54375vf(context, c7088k.mo28171dt(), new vf() { // from class: com.byazt.zn.i.3
            @Override // com.byazt.p817zn.C11124i.vf
            /* JADX INFO: renamed from: a */
            public void mo29385a() {
            }

            @Override // com.byazt.p817zn.C11124i.vf
            /* JADX INFO: renamed from: t */
            public void mo29386t() {
            }

            @Override // com.byazt.p817zn.C11124i.vf
            /* JADX INFO: renamed from: vf */
            public void mo29387vf() {
                C11124i.m54361dt(c7088k, context, str2);
            }
        }, str, c7088k);
    }

    /* JADX INFO: renamed from: vf */
    public static void m54382vf(C7088k c7088k, Context context, String str) {
        m54383vf(c7088k, (String) null, context, str);
    }

    /* JADX INFO: renamed from: vf */
    public static void m54374vf(Context context, String str, vf vfVar, String str2) {
        if (TextUtils.isEmpty(str) || vfVar == null) {
            return;
        }
        m54386vf(str, vfVar);
        TTDelegateActivity.m55463a(context, str, str2);
    }

    /* JADX INFO: renamed from: a */
    public static void m54359a(final C7088k c7088k, String str, final Context context, final String str2) {
        if (c7088k == null || context == null || TextUtils.isEmpty(str2)) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = c7088k.m28360qr();
        }
        m54374vf(context, c7088k.mo28171dt(), new vf() { // from class: com.byazt.zn.i.4
            @Override // com.byazt.p817zn.C11124i.vf
            /* JADX INFO: renamed from: a */
            public void mo29385a() {
            }

            @Override // com.byazt.p817zn.C11124i.vf
            /* JADX INFO: renamed from: t */
            public void mo29386t() {
            }

            @Override // com.byazt.p817zn.C11124i.vf
            /* JADX INFO: renamed from: vf */
            public void mo29387vf() {
                C11124i.m54361dt(c7088k, context, str2);
            }
        }, str);
    }

    /* JADX INFO: renamed from: a */
    public static void m54358a(C7088k c7088k, Context context, String str) {
        m54359a(c7088k, (String) null, context, str);
    }

    /* JADX INFO: renamed from: vf */
    public static void m54376vf(Context context, String str, String str2, vf vfVar) {
        if (TextUtils.isEmpty(str) || vfVar == null) {
            return;
        }
        m54386vf(str, vfVar);
        TTDelegateActivity.m55488vf(context, str, str2);
    }

    /* JADX INFO: renamed from: t */
    public static void m54366t(final C7088k c7088k, String str, final Context context, final String str2) {
        if (c7088k == null || context == null || TextUtils.isEmpty(str2)) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = c7088k.m28360qr();
        }
        m54376vf(context, c7088k.mo28171dt(), str, new vf() { // from class: com.byazt.zn.i.5
            @Override // com.byazt.p817zn.C11124i.vf
            /* JADX INFO: renamed from: a */
            public void mo29385a() {
            }

            @Override // com.byazt.p817zn.C11124i.vf
            /* JADX INFO: renamed from: t */
            public void mo29386t() {
            }

            @Override // com.byazt.p817zn.C11124i.vf
            /* JADX INFO: renamed from: vf */
            public void mo29387vf() {
                C11124i.m54361dt(c7088k, context, str2);
            }
        });
    }

    /* JADX INFO: renamed from: t */
    public static void m54365t(C7088k c7088k, Context context, String str) {
        m54366t(c7088k, null, context, str);
    }

    /* JADX INFO: renamed from: vf */
    public static void m54370vf(Context context, C7088k c7088k, String str) {
        m54373vf(context, (String) null, c7088k, str);
    }

    /* JADX INFO: renamed from: vf */
    public static void m54373vf(final Context context, String str, final C7088k c7088k, final String str2) {
        if (c7088k == null) {
            return;
        }
        String strMo28171dt = c7088k.mo28171dt();
        if (TextUtils.isEmpty(strMo28171dt)) {
            return;
        }
        m54386vf(strMo28171dt, new vf() { // from class: com.byazt.zn.i.6
            @Override // com.byazt.p817zn.C11124i.vf
            /* JADX INFO: renamed from: a */
            public void mo29385a() {
            }

            @Override // com.byazt.p817zn.C11124i.vf
            /* JADX INFO: renamed from: t */
            public void mo29386t() {
            }

            @Override // com.byazt.p817zn.C11124i.vf
            /* JADX INFO: renamed from: vf */
            public void mo29387vf() {
                C11124i.m54361dt(c7088k, context, str2);
            }
        });
        C7119w c7119wMo28259jq = c7088k.mo28259jq();
        if (c7119wMo28259jq == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = c7119wMo28259jq.m28931g();
        }
        TTDelegateActivity.m55477t(context, strMo28171dt, str);
    }

    /* JADX INFO: renamed from: a */
    public static void m54357a(Context context, String str, String str2, vf vfVar) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        m54386vf(str2, vfVar);
        TTDelegateActivity.m55477t(context, str2, str);
    }

    /* JADX INFO: renamed from: vf */
    public static void m54371vf(Context context, String str) {
        TTDelegateActivity.m55486vf(context, str);
        C10944h.m53426vf().m53481vf(str);
    }

    /* JADX INFO: renamed from: dt */
    public static void m54361dt(C7088k c7088k, Context context, String str) {
        int iM27633lg = C7063c.m27633lg(c7088k);
        if (c7088k == null || context == null) {
            return;
        }
        if (c7088k.mo28209g() == 4 || iM27633lg != 0) {
            AbstractC10633vf abstractC10633vfM29416vf = C7178y.m29416vf(context, c7088k, str);
            if (abstractC10633vfM29416vf instanceof AbstractC10633vf) {
                abstractC10633vfM29416vf.m51827y().m39930vf(false);
            }
            abstractC10633vfM29416vf.mo41817vf(c7088k, false);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m54380vf(Context context, String str, String str2, String str3, String str4, String str5, vf vfVar) {
        if (TextUtils.isEmpty(str) || vfVar == null) {
            return;
        }
        m54386vf(str, vfVar);
        TTDelegateActivity.m55493vf(context, str, str2, str3, str4, str5);
    }

    /* JADX INFO: renamed from: vf */
    public static void m54381vf(Context context, String str, boolean z, vf vfVar) {
        if (z) {
            TTDelegateActivity.m55494vf(context, str, z);
        } else {
            if (TextUtils.isEmpty(str) || vfVar == null) {
                return;
            }
            m54386vf(str, vfVar);
            TTDelegateActivity.m55494vf(context, str, z);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m54360a(String str) {
        m54385vf(str, 1);
    }

    /* JADX INFO: renamed from: t */
    public static void m54367t(String str) {
        m54385vf(str, 2);
    }

    /* JADX INFO: renamed from: dt */
    public static void m54362dt(String str) {
        m54385vf(str, 3);
    }

    /* JADX INFO: renamed from: vf */
    public static void m54386vf(final String str, final vf vfVar) {
        if (TextUtils.isEmpty(str) || vfVar == null) {
            return;
        }
        if (C7669a.m33293vf()) {
            C10182i.m49720a(new AbstractRunnableC10183mj("addDialogListener") { // from class: com.byazt.zn.i.7
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        C11124i.m54364t().mo44642vf(str, new BinderC7664vf(vfVar));
                    } catch (Throwable unused) {
                    }
                }
            }, 5);
        } else {
            f50985vf.put(str, vfVar);
        }
    }

    /* JADX INFO: renamed from: i */
    public static vf m54363i(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return f50985vf.remove(str);
    }

    /* JADX INFO: renamed from: vf */
    private static void m54385vf(final String str, final int i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (C7669a.m33293vf()) {
            C10182i.m49720a(new AbstractRunnableC10183mj("doHandler") { // from class: com.byazt.zn.i.8
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        C11124i.m54364t().mo44636vf(str, i);
                    } catch (Throwable unused) {
                    }
                }
            }, 5);
            return;
        }
        vf vfVarM54363i = m54363i(str);
        if (vfVarM54363i == null) {
            return;
        }
        if (i == 1) {
            vfVarM54363i.mo29387vf();
            return;
        }
        if (i == 2) {
            vfVarM54363i.mo29385a();
        } else if (i == 3) {
            vfVarM54363i.mo29386t();
        } else {
            vfVarM54363i.mo29386t();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static InterfaceC9398h m54364t() {
        if (f50984a == null) {
            f50984a = InterfaceC9398h.vf.m44647vf(C8500vf.m38931vf(C9390c.getContext()).m38934vf(2));
        }
        return f50984a;
    }

    /* JADX INFO: renamed from: vf */
    public static void m54372vf(Context context, String str, C7088k c7088k) {
        TTDelegateActivity.m55487vf(context, str, c7088k);
    }

    /* JADX INFO: renamed from: vf */
    public static void m54369vf(Context context, final C7088k c7088k) {
        if (c7088k == null) {
            return;
        }
        new C8573vf.vf().m39622i(c7088k.mo28171dt()).m39625vf("pangle_logo").m39620a("open_policy").m39621dt(c7088k.mo28488w_()).m39627vf(new InterfaceC10342vf() { // from class: com.byazt.zn.i.9
            @Override // com.byazt.p721vl.InterfaceC10342vf
            public void onSend(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("ad_info", c7088k.m28300mi());
                jSONObject2.put("ad_slot_type", C11136po.m54586z(c7088k));
                jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2.toString());
            }
        });
        TTDelegateActivity.m55462a(context, c7088k.m28300mi());
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m54387vf(C7088k c7088k) {
        if (c7088k == null || c7088k.mo28500x_() || c7088k.mo28414u_() == null || C7063c.m27631ju(c7088k) == 1 || c7088k.mo28209g() != 4 || C7063c.m27632l(c7088k) == 0) {
            return false;
        }
        int iM28244if = c7088k.m28244if();
        return iM28244if == 4 || iM28244if == 5;
    }
}
