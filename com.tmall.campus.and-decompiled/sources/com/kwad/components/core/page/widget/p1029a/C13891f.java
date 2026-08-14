package com.kwad.components.core.page.widget.p1029a;

import android.net.Uri;
import android.text.TextUtils;
import com.kwad.components.core.p1037t.C13975r;
import com.kwad.components.core.p1037t.C13978u;
import com.kwad.sdk.core.p1107d.C14994c;

/* JADX INFO: renamed from: com.kwad.components.core.page.widget.a.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C13891f implements InterfaceC13892g {
    @Override // com.kwad.components.core.page.widget.p1029a.InterfaceC13892g
    /* JADX INFO: renamed from: bc */
    public final C13890e mo64443bc(String str) {
        C13890e c13890e = new C13890e();
        if (TextUtils.isEmpty(str)) {
            return c13890e;
        }
        Uri uri = Uri.parse(str);
        c13890e.ahx = C13975r.m64735a(C13978u.m64750a(uri, "heightRatio", "0"), 0.0f);
        c13890e.ahy = C13975r.m64735a(C13978u.m64750a(uri, "absoluteHeight", "0"), 0.0f);
        c13890e.ahA = C13975r.m64736m(C13978u.m64750a(uri, "topRadius", "0"), 0);
        c13890e.ahz = C13975r.m64735a(C13978u.m64750a(uri, "maskAlpha", "0"), 0.0f);
        c13890e.ahB = m64442bd(C13978u.m64750a(uri, "disableClickOutsideDismiss", "false"));
        c13890e.ahC = m64442bd(C13978u.m64750a(uri, "enableDragHalfToFull", "false"));
        c13890e.ahD = m64442bd(C13978u.m64750a(uri, "showStatusBar", "false"));
        c13890e.ahF = m64442bd(C13978u.m64750a(uri, "isAdjustKeyBoard", "true"));
        c13890e.ahH = C13978u.m64751a(uri);
        return c13890e;
    }

    /* JADX INFO: renamed from: bd */
    private static boolean m64442bd(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            return Boolean.parseBoolean(str);
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
            return false;
        }
    }
}
