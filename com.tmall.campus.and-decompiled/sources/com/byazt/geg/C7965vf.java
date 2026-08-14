package com.byazt.geg;

import android.text.TextUtils;
import com.byazt.p271az.C7106po;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.C8832w;
import com.byazt.p575oy.C9390c;
import com.byazt.p595pw.C9530i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p682tq.AbstractC10149vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10182i;
import com.byazt.p720vi.AbstractC10337dt;
import com.byazt.p720vi.C10339t;
import com.byazt.p809zf.C11065a;
import com.byazt.p817zn.C11133n;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: renamed from: com.byazt.geg.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 182, 16})
public class C7965vf {

    /* JADX INFO: renamed from: a */
    public static String f34329a = "";

    /* JADX INFO: renamed from: vf */
    public static String f34330vf = "";

    /* JADX INFO: renamed from: vf */
    public static void m35507vf(final vf vfVar) {
        C7106po c7106poM52287hz = C9390c.m44357a().m52287hz();
        final String strM28738vf = c7106poM52287hz == null ? null : c7106poM52287hz.m28738vf();
        if (TextUtils.isEmpty(strM28738vf)) {
            return;
        }
        if (TextUtils.isEmpty(f34329a)) {
            f34329a = strM28738vf;
        }
        C10182i.m49719a(new AbstractRunnableC10183mj("loadPfJs") { // from class: com.byazt.geg.vf.1
            @Override // java.lang.Runnable
            public void run() {
                vf vfVar2;
                String str = strM28738vf;
                if (str != null && str.equalsIgnoreCase(C7965vf.f34329a)) {
                    if (TextUtils.isEmpty(C7965vf.f34330vf)) {
                        C7965vf.f34330vf = C11133n.m54445vf("js_pform").get(C8832w.m41168a(strM28738vf), "");
                    }
                    if (!TextUtils.isEmpty(C7965vf.f34330vf) && (vfVar2 = vfVar) != null) {
                        vfVar2.run();
                        return;
                    }
                }
                C10339t c10339tM53994t = C9530i.m45672vf().m45673a().m53994t();
                c10339tM53994t.m50510vf(strM28738vf);
                HashMap map = new HashMap();
                map.put("content-type", "application/json; charset=utf-8");
                c10339tM53994t.m50506dt(map);
                c10339tM53994t.m50524vf(new AbstractC10149vf() { // from class: com.byazt.geg.vf.1.1
                    @Override // com.byazt.p682tq.AbstractC10149vf
                    /* JADX INFO: renamed from: vf */
                    public void mo28624vf(AbstractC10337dt abstractC10337dt, IOException iOException) {
                    }

                    @Override // com.byazt.p682tq.AbstractC10149vf
                    /* JADX INFO: renamed from: vf */
                    public void mo28623vf(AbstractC10337dt abstractC10337dt, C11065a c11065a) {
                        try {
                            C7965vf.f34330vf = c11065a.m53978i();
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            C7965vf.f34329a = strM28738vf;
                            vf vfVar3 = vfVar;
                            if (vfVar3 != null) {
                                vfVar3.run();
                            }
                            C11133n.m54445vf("js_pform").clear();
                            C11133n.m54445vf("js_pform").put(C8832w.m41168a(strM28738vf), C7965vf.f34330vf);
                        } catch (Throwable th) {
                            C8826qa.m41128t("performanceH5", "TTWebViewClient : onPageFinished", th);
                        }
                    }
                });
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m35508vf(StringBuilder sb, String str, String str2) {
        int iIndexOf;
        if (sb == null || TextUtils.isEmpty(str) || (iIndexOf = sb.indexOf(str)) <= 0) {
            return;
        }
        sb.replace(iIndexOf, str.length() + iIndexOf, str2);
    }

    /* JADX INFO: renamed from: com.byazt.geg.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 182, 303})
    public static class vf implements Runnable {

        /* JADX INFO: renamed from: vf */
        public WeakReference<Runnable> f34334vf;

        public vf(Runnable runnable) {
            if (runnable != null) {
                this.f34334vf = new WeakReference<>(runnable);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            WeakReference<Runnable> weakReference = this.f34334vf;
            Runnable runnable = weakReference != null ? weakReference.get() : null;
            if (runnable != null) {
                runnable.run();
            }
        }
    }
}
