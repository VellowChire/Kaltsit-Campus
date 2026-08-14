package com.byazt.p817zn;

import android.text.TextUtils;
import com.byazt.p352eo.BinderC7660a;
import com.byazt.p353ep.C7669a;
import com.byazt.p456jc.C8500vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.InterfaceC9398h;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10182i;
import com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.zn.w */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 104, 80})
public class C11145w {

    /* JADX INFO: renamed from: a */
    public static InterfaceC9398h f51129a;

    /* JADX INFO: renamed from: vf */
    public static final Map<String, vf> f51130vf = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: com.byazt.zn.w$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo46851vf();

        /* JADX INFO: renamed from: vf */
        void mo46852vf(String str);
    }

    /* JADX INFO: renamed from: vf */
    public static void m54679vf(String str, String[] strArr, vf vfVar) {
        if (TextUtils.isEmpty(str) || strArr == null || strArr.length <= 0) {
            return;
        }
        m54677vf(str, vfVar);
        TTDelegateActivity.m55508vf(str, strArr);
    }

    /* JADX INFO: renamed from: vf */
    public static void m54676vf(final String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (C7669a.m33293vf()) {
            C10182i.m49724t().execute(new AbstractRunnableC10183mj("handleYes", 5) { // from class: com.byazt.zn.w.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        C11145w.m54673a().mo44643vf(str, (String) null);
                    } catch (Throwable unused) {
                    }
                }
            });
            return;
        }
        vf vfVarM54674a = m54674a(str);
        if (vfVarM54674a == null) {
            return;
        }
        vfVarM54674a.mo46851vf();
    }

    /* JADX INFO: renamed from: vf */
    public static void m54678vf(final String str, final String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (C7669a.m33293vf()) {
            C10182i.m49724t().execute(new AbstractRunnableC10183mj("handleNo", 5) { // from class: com.byazt.zn.w.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        C11145w.m54673a().mo44643vf(str, str2);
                    } catch (Throwable unused) {
                    }
                }
            });
            return;
        }
        vf vfVarM54674a = m54674a(str);
        if (vfVarM54674a == null) {
            return;
        }
        vfVarM54674a.mo46852vf(str2);
    }

    /* JADX INFO: renamed from: vf */
    private static void m54677vf(final String str, final vf vfVar) {
        if (TextUtils.isEmpty(str) || vfVar == null) {
            return;
        }
        if (C7669a.m33293vf()) {
            C10182i.m49720a(new AbstractRunnableC10183mj("addListener") { // from class: com.byazt.zn.w.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        C8826qa.m41125dt("MultiProcess", "getListenerManager().registerPermissionListener...");
                        C11145w.m54673a().mo44639vf(str, new BinderC7660a(vfVar));
                    } catch (Throwable th) {
                        C8826qa.m41139vf(th);
                        C8826qa.m41125dt("MultiProcess", th.toString());
                    }
                }
            }, 5);
        } else {
            f51130vf.put(str, vfVar);
        }
    }

    /* JADX INFO: renamed from: a */
    private static vf m54674a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return f51130vf.remove(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static InterfaceC9398h m54673a() {
        if (f51129a == null) {
            f51129a = InterfaceC9398h.vf.m44647vf(C8500vf.m38931vf(C9390c.getContext()).m38934vf(4));
        }
        return f51129a;
    }
}
