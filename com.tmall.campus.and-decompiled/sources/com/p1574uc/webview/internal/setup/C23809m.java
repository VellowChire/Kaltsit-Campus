package com.p1574uc.webview.internal.setup;

import android.text.TextUtils;
import com.p1574uc.webview.base.C23688b;
import com.p1574uc.webview.base.Log;
import com.p1574uc.webview.base.UCKnownException;
import com.p1574uc.webview.base.p1576io.C23699c;
import com.p1574uc.webview.base.task.C23709d;
import com.p1574uc.webview.base.timing.C23712a;
import com.p1574uc.webview.base.timing.StartupTimingKeys;
import com.p1574uc.webview.internal.setup.C23769b;
import com.p1574uc.webview.internal.setup.C23770c;
import com.p1574uc.webview.internal.setup.verify.C23817d;
import java.io.File;

/* JADX INFO: renamed from: com.uc.webview.internal.setup.m */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public final class C23809m {

    /* JADX INFO: renamed from: a */
    final C23808l f74750a;

    /* JADX INFO: renamed from: b */
    int f74751b = 0;

    /* JADX INFO: renamed from: c */
    private final String f74752c;

    /* JADX INFO: renamed from: d */
    private final boolean f74753d;

    /* JADX INFO: renamed from: e */
    private final C23810n f74754e;

    /* JADX INFO: renamed from: f */
    private final a f74755f;

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.m$a */
    /* JADX INFO: compiled from: U4Source */
    public interface a {
        /* JADX INFO: renamed from: a */
        C23808l mo82107a(C23808l c23808l, C23808l c23808l2);
    }

    /* JADX INFO: renamed from: a */
    public static C23809m m82198a(C23810n c23810n) {
        return new C23809m(c23810n, null, true);
    }

    public C23809m(C23810n c23810n, a aVar, boolean z) {
        String str = z ? "RCIDP" : "RCID";
        this.f74752c = str;
        this.f74753d = z;
        this.f74754e = c23810n;
        this.f74755f = aVar;
        C23808l c23808lM82197a = m82197a(c23810n, aVar);
        this.f74750a = c23808lM82197a;
        if (z && c23808lM82197a == null) {
            return;
        }
        if (!c23808lM82197a.m82162B()) {
            c23808lM82197a.m82168a(c23808lM82197a.m82181k());
        }
        if (z) {
            StringBuilder sb = new StringBuilder("preDecidedRCI: ");
            sb.append(c23808lM82197a != null ? c23808lM82197a.m82171b() : "null");
            sb.append(", reason:");
            sb.append(this.f74751b);
            Log.m81519i(str, sb.toString());
            return;
        }
        StringBuilder sb2 = new StringBuilder("decided");
        sb2.append(c23808lM82197a != null ? c23808lM82197a.toString() : "null");
        sb2.append(", reason:");
        sb2.append(this.f74751b);
        Log.m81519i(str, sb2.toString());
        if (!c23808lM82197a.isFirstUsed()) {
            C23770c c23770cM82215d = C23811o.m82215d();
            File fileM82191u = c23808lM82197a.m82191u();
            c23770cM82215d.m81843a();
            if (c23770cM82215d.f74364c && !C23770c.m81841a(fileM82191u)) {
                synchronized (c23770cM82215d.f74363b) {
                    c23770cM82215d.f74366e = new C23770c.a(fileM82191u);
                }
            }
            if (c23770cM82215d.m81846b()) {
                C23712a.m81691a(StartupTimingKeys.DETECT_LIBS_MAYBE_DAMAGED, 1L);
                Log.m81515d(str, "createRCI: maybe damaged");
                C23688b.m81545a("wk_ucbsMainNativeMaybeDamaged", "true");
                c23808lM82197a.m82168a(false);
                c23770cM82215d.m81847c();
                C23817d.m82283b(c23808lM82197a);
            }
        }
        C23709d.m81680a(str + "-MK", new Runnable() { // from class: com.uc.webview.internal.setup.m.1
            @Override // java.lang.Runnable
            public final void run() {
                C23699c c23699cM82192v;
                C23808l c23808l = C23809m.this.f74750a;
                if (c23808l.m82162B() && (c23699cM82192v = c23808l.m82192v()) != null) {
                    c23699cM82192v.m81631b();
                }
                String strPath = c23808l.path();
                C23688b.m81545a("wk_ucbsRCIBase", c23808l.m82173c());
                if (strPath == null) {
                    strPath = "null";
                }
                C23688b.m81545a("ucbsRCIDir", strPath);
                C23712a.m81691a(StartupTimingKeys.IS_REUSED, c23808l.isReUsed() ? 1L : 0L);
                C23712a.m81691a(StartupTimingKeys.IS_FIRST_USED, c23808l.isFirstUsed() ? 1L : 0L);
                C23712a.m81691a(StartupTimingKeys.INTEGRATION_TYPE, c23808l.integrationType());
                C23712a.m81691a(StartupTimingKeys.CAPABILITY_TYPE, c23808l.m82176f());
                C23712a.m81691a(StartupTimingKeys.NEED_VERIFY, c23808l.m82162B() ? 0L : 1L);
                C23712a.m81691a(StartupTimingKeys.DECIDE_RCI_REASON, r0.f74751b);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private C23808l m82197a(C23810n c23810n, a aVar) {
        C23808l c23808lM82158a;
        C23808l c23808lMo82107a;
        C23769b.a aVarM81832a;
        try {
            c23808lM82158a = C23808l.m82158a(c23810n);
        } catch (UCKnownException e) {
            if (!this.f74753d) {
                throw e;
            }
            c23808lM82158a = null;
        }
        if (c23808lM82158a == null || !c23808lM82158a.m82177g()) {
            C23805i c23805iM82126a = C23805i.m82126a(c23810n.f74759c);
            if (c23805iM82126a == null) {
                this.f74751b = 0;
                return c23808lM82158a;
            }
            if (!this.f74753d) {
                Log.m81515d(this.f74752c, "prepareToDecide {\n  initializingRCI: " + m82199a(c23808lM82158a) + "\n  existingRCI: " + m82199a(c23805iM82126a) + "\n}");
            }
            if (c23808lM82158a != null && c23808lM82158a.m82169a(c23805iM82126a)) {
                this.f74751b = 5;
                c23805iM82126a.m82196z();
                return c23805iM82126a;
            }
            if (aVar != null && (c23808lMo82107a = aVar.mo82107a(c23808lM82158a, c23805iM82126a)) != null) {
                this.f74751b = c23808lMo82107a == c23808lM82158a ? 3 : 4;
                return c23808lMo82107a;
            }
            if (c23808lM82158a != null && c23808lM82158a.m82182l()) {
                this.f74751b = 20;
                return c23808lM82158a;
            }
            this.f74751b = c23805iM82126a.f74679b;
            return c23805iM82126a.f74678a ? c23805iM82126a : c23808lM82158a;
        }
        C23808l c23808lM82126a = C23805i.m82126a(c23810n.f74759c);
        if (c23808lM82126a != null && c23808lM82126a.m82177g() && (aVarM81832a = C23769b.m81832a(c23810n.f74759c)) != null && TextUtils.isEmpty(aVarM81832a.mo81837c())) {
            c23808lM82126a.m82196z();
            c23808lM82126a.f74722B = c23810n.f74768l;
            c23808lM82158a = c23808lM82126a;
        }
        c23808lM82158a.m82168a(true);
        this.f74751b = 2;
        return c23808lM82158a;
    }

    /* JADX INFO: renamed from: a */
    private static String m82199a(C23808l c23808l) {
        return c23808l != null ? c23808l.m82171b() : "null";
    }
}
