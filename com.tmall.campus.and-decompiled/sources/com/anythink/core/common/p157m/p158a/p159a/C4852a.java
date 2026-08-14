package com.anythink.core.common.p157m.p158a.p159a;

import android.os.SystemClock;
import android.text.TextUtils;
import com.anythink.core.common.p157m.p158a.InterfaceC4860d;
import com.anythink.core.common.p157m.p160b.C4869a;
import com.anythink.core.common.p157m.p160b.C4872d;
import com.anythink.core.common.p157m.p160b.C4875g;
import com.anythink.core.common.p164n.p165a.C4925c;
import com.anythink.core.common.p164n.p165a.C4928f;
import com.anythink.core.common.p164n.p165a.C4930h;
import com.anythink.core.common.p164n.p165a.C4935m;
import com.anythink.core.common.p164n.p166b.InterfaceC5025q;
import com.anythink.core.p215e.C5263b;
import com.anythink.core.p215e.C5265d;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import mtopsdk.network.impl.ResponseProtocolType;

/* JADX INFO: renamed from: com.anythink.core.common.m.a.a.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4852a {

    /* JADX INFO: renamed from: a */
    private static final String f14866a = "a";

    /* JADX INFO: renamed from: b */
    private final String f14867b;

    /* JADX INFO: renamed from: c */
    private final String f14868c;

    /* JADX INFO: renamed from: d */
    private C4869a f14869d;

    public C4852a(String str, String str2) {
        this.f14867b = str;
        this.f14868c = str2;
    }

    /* JADX INFO: renamed from: b */
    private static boolean m11550b(C4872d c4872d) {
        C5263b c5263bM15349a = C5265d.m15349a();
        return c5263bM15349a != null && c5263bM15349a.m15268g(c4872d != null ? c4872d.m11687b() : "");
    }

    /* JADX INFO: renamed from: a */
    public final C4869a m11552a() {
        return this.f14869d;
    }

    /* JADX INFO: renamed from: com.anythink.core.common.m.a.a.a$a */
    public static class a implements InterfaceC4860d {

        /* JADX INFO: renamed from: a */
        private final C4869a f14870a;

        /* JADX INFO: renamed from: b */
        private final String f14871b;

        public a(C4869a c4869a, String str) {
            this.f14870a = c4869a;
            this.f14871b = str;
        }

        @Override // com.anythink.core.common.p157m.p158a.InterfaceC4860d
        /* JADX INFO: renamed from: a */
        public final List<InetAddress> mo11555a(String str) throws UnknownHostException {
            Throwable th;
            C4869a c4869a;
            C4925c c4925cM11817a;
            long jElapsedRealtime;
            ArrayList arrayList;
            List<InetAddress> listM11553a = m11553a(str, this.f14870a);
            if (listM11553a != null && !listM11553a.isEmpty()) {
                return listM11553a;
            }
            try {
                c4869a = this.f14870a;
                c4869a.m11668p();
                c4925cM11817a = C4925c.m11817a();
                jElapsedRealtime = SystemClock.elapsedRealtime();
            } catch (Throwable th2) {
                th = th2;
                this.f14870a.m11653c(th + ResponseProtocolType.COMMENT + th.getMessage());
            }
            if (!c4925cM11817a.m11828b()) {
                throw new IllegalArgumentException("init custom dns server failed.");
            }
            C4935m c4935mM11826a = c4925cM11817a.m11826a(new C4930h(str));
            c4869a.m11652c(SystemClock.elapsedRealtime() - jElapsedRealtime);
            th = null;
            C4928f c4928fM11873b = c4935mM11826a != null ? c4935mM11826a.m11873b() : null;
            if (c4928fM11873b != null) {
                c4869a.m11646a(c4928fM11873b.m11862a());
                c4869a.m11644a(c4928fM11873b.m11863b());
                c4869a.m11645a(c4928fM11873b.m11864c());
            }
            InetAddress[] inetAddressArrM11872a = c4935mM11826a != null ? c4935mM11826a.m11872a() : null;
            if (inetAddressArrM11872a == null || inetAddressArrM11872a.length <= 0) {
                arrayList = null;
            } else {
                arrayList = new ArrayList();
                Collections.addAll(arrayList, inetAddressArrM11872a);
                c4869a.m11663k();
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                return arrayList;
            }
            if (th != null) {
                throw new UnknownHostException(th + ResponseProtocolType.COMMENT + th.getMessage());
            }
            String str2 = "cant not resolve \"" + str + "\".";
            if (TextUtils.isEmpty(this.f14870a.m11664l())) {
                this.f14870a.m11653c(str2);
            }
            throw new UnknownHostException(str2);
        }

        /* JADX INFO: renamed from: a */
        private static List<InetAddress> m11553a(String str, C4869a c4869a) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            try {
                List<InetAddress> listMo11567a = InterfaceC5025q.f16435a.mo11567a(str);
                c4869a.m11649b(SystemClock.elapsedRealtime() - jElapsedRealtime);
                if (listMo11567a == null) {
                    return null;
                }
                if (listMo11567a.isEmpty()) {
                    return null;
                }
                return listMo11567a;
            } catch (Throwable th) {
                c4869a.m11660h();
                c4869a.m11650b(th + ResponseProtocolType.COMMENT + th.getMessage());
                return null;
            }
        }

        /* JADX INFO: renamed from: b */
        private static List<InetAddress> m11554b(String str, C4869a c4869a) {
            c4869a.m11668p();
            C4925c c4925cM11817a = C4925c.m11817a();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (!c4925cM11817a.m11828b()) {
                throw new IllegalArgumentException("init custom dns server failed.");
            }
            C4935m c4935mM11826a = c4925cM11817a.m11826a(new C4930h(str));
            c4869a.m11652c(SystemClock.elapsedRealtime() - jElapsedRealtime);
            C4928f c4928fM11873b = c4935mM11826a != null ? c4935mM11826a.m11873b() : null;
            if (c4928fM11873b != null) {
                c4869a.m11646a(c4928fM11873b.m11862a());
                c4869a.m11644a(c4928fM11873b.m11863b());
                c4869a.m11645a(c4928fM11873b.m11864c());
            }
            InetAddress[] inetAddressArrM11872a = c4935mM11826a != null ? c4935mM11826a.m11872a() : null;
            if (inetAddressArrM11872a == null || inetAddressArrM11872a.length <= 0) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            Collections.addAll(arrayList, inetAddressArrM11872a);
            c4869a.m11663k();
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC4860d m11551a(C4872d c4872d) {
        C5263b c5263bM15349a = C5265d.m15349a();
        String strM11687b = c4872d != null ? c4872d.m11687b() : "";
        if (c5263bM15349a == null || !c5263bM15349a.m15268g(strM11687b)) {
            return null;
        }
        C4869a c4869a = new C4869a();
        c4869a.m11655d(this.f14867b);
        c4869a.m11657e(this.f14868c);
        c4869a.m11648b(C4875g.m11701a(c4872d.m11687b()));
        this.f14869d = c4869a;
        return new a(c4869a, c4872d.m11687b());
    }
}
