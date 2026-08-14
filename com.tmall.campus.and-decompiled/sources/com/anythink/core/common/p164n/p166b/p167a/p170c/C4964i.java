package com.anythink.core.common.p164n.p166b.p167a.p170c;

import com.anythink.core.common.p164n.p166b.C5002ad;
import com.anythink.core.common.p164n.p166b.C5030v;
import java.net.Proxy;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.a.c.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C4964i {
    private C4964i() {
    }

    /* JADX INFO: renamed from: a */
    private static String m12161a(C5002ad c5002ad, Proxy.Type type) {
        StringBuilder sb = new StringBuilder();
        sb.append(c5002ad.m12520b());
        sb.append(' ');
        if (!c5002ad.m12526g() && type == Proxy.Type.HTTP) {
            sb.append(c5002ad.m12518a());
        } else {
            sb.append(m12162a(c5002ad.m12518a()));
        }
        sb.append(" HTTP/1.1");
        return sb.toString();
    }

    /* JADX INFO: renamed from: b */
    private static boolean m12163b(C5002ad c5002ad, Proxy.Type type) {
        return !c5002ad.m12526g() && type == Proxy.Type.HTTP;
    }

    /* JADX INFO: renamed from: a */
    public static String m12162a(C5030v c5030v) {
        String strM12879h = c5030v.m12879h();
        String strM12881j = c5030v.m12881j();
        if (strM12881j == null) {
            return strM12879h;
        }
        return strM12879h + '?' + strM12881j;
    }
}
