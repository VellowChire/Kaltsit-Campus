package com.anythink.core.common.p191u;

import android.text.TextUtils;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p117d.InterfaceC4562l;
import com.anythink.core.common.p121h.AbstractC4651bw;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p191u.p199b.C5152d;
import com.anythink.core.common.p191u.p199b.C5153e;
import com.anythink.core.common.p191u.p199b.C5154f;
import com.anythink.core.common.p191u.p199b.InterfaceC5149a;
import com.anythink.core.common.p202v.p204b.C5185d;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.anythink.core.common.u.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5148b {

    /* JADX INFO: renamed from: a */
    private static final String f17343a = "b";

    /* JADX INFO: renamed from: b */
    private final Map<String, C5153e> f17344b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c */
    private final Map<String, InterfaceC5149a> f17345c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: d */
    private final C5154f f17346d;

    /* JADX INFO: renamed from: e */
    private final C5152d f17347e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC4562l f17348f;

    public C5148b() {
        InterfaceC4562l interfaceC4562l = new InterfaceC4562l() { // from class: com.anythink.core.common.u.b.1
            @Override // com.anythink.core.common.p117d.InterfaceC4562l
            /* JADX INFO: renamed from: a */
            public final void mo7177a(boolean z) {
                if (z || C5148b.this.f17344b.isEmpty()) {
                    return;
                }
                try {
                    for (Map.Entry entry : C5148b.this.f17344b.entrySet()) {
                        C5153e c5153e = (C5153e) entry.getValue();
                        InterfaceC5149a interfaceC5149a = (InterfaceC5149a) C5148b.this.f17345c.get(entry.getKey());
                        if (c5153e != null && interfaceC5149a != null) {
                            interfaceC5149a.mo14007d(c5153e);
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        };
        this.f17348f = interfaceC4562l;
        C5154f c5154f = new C5154f(C5185d.m14395a().m14402a(9));
        this.f17346d = c5154f;
        this.f17347e = new C5152d(c5154f);
        C4569s.m8182b().m8261a(interfaceC4562l);
    }

    /* JADX INFO: renamed from: a */
    private void m13994a() {
        try {
            C4569s.m8182b().m8291b(this.f17348f);
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0051  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m13998a(AbstractC4651bw abstractC4651bw) {
        byte b;
        try {
            if ((abstractC4651bw instanceof C4672n) || !TextUtils.isEmpty(abstractC4651bw.m9534aQ())) {
                String strM9534aQ = abstractC4651bw.m9534aQ();
                switch (strM9534aQ.hashCode()) {
                    case 48:
                        b = !strM9534aQ.equals("0") ? (byte) -1 : (byte) 1;
                        break;
                    case 49:
                        if (strM9534aQ.equals("1")) {
                            b = 4;
                            break;
                        }
                        break;
                    case 50:
                        if (strM9534aQ.equals("2")) {
                            b = 0;
                            break;
                        }
                        break;
                    case 51:
                        if (strM9534aQ.equals("3")) {
                            b = 2;
                            break;
                        }
                        break;
                    case 52:
                        if (strM9534aQ.equals("4")) {
                            b = 3;
                            break;
                        }
                        break;
                    default:
                        break;
                }
                if (b == 0 || b == 1) {
                    if (abstractC4651bw instanceof C4672n) {
                        C4672n c4672n = (C4672n) abstractC4651bw;
                        String strM13992a = m13992a(c4672n);
                        if (TextUtils.isEmpty(strM13992a)) {
                            return;
                        }
                        C5153e c5153e = new C5153e();
                        c5153e.f17359a = strM13992a;
                        c5153e.f17360b = c4672n.m10210ag();
                        c5153e.f17361c = abstractC4651bw.m9534aQ();
                        InterfaceC5149a interfaceC5149aM14016b = this.f17347e.m14016b();
                        this.f17344b.put(strM13992a, c5153e);
                        this.f17345c.put(strM13992a, interfaceC5149aM14016b);
                        interfaceC5149aM14016b.mo14003a(c5153e);
                        return;
                    }
                    return;
                }
                if ((b == 2 || b == 3 || b == 4) && (abstractC4651bw instanceof C4672n)) {
                    C4672n c4672n2 = (C4672n) abstractC4651bw;
                    String strM13992a2 = m13992a(c4672n2);
                    if (TextUtils.isEmpty(strM13992a2)) {
                        return;
                    }
                    C5153e c5153e2 = new C5153e();
                    c5153e2.f17359a = strM13992a2;
                    c5153e2.f17360b = c4672n2.m10210ag();
                    c5153e2.f17361c = abstractC4651bw.m9534aQ();
                    InterfaceC5149a interfaceC5149aM14015a = this.f17347e.m14015a();
                    this.f17344b.put(strM13992a2, c5153e2);
                    this.f17345c.put(strM13992a2, interfaceC5149aM14015a);
                    interfaceC5149aM14015a.mo14003a(c5153e2);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: f */
    private void m13996f(AbstractC4651bw abstractC4651bw) {
        if (abstractC4651bw instanceof C4672n) {
            try {
                C4672n c4672n = (C4672n) abstractC4651bw;
                String strM13992a = m13992a(c4672n);
                if (TextUtils.isEmpty(strM13992a)) {
                    return;
                }
                C5153e c5153e = new C5153e();
                c5153e.f17359a = strM13992a;
                c5153e.f17360b = c4672n.m10210ag();
                c5153e.f17361c = abstractC4651bw.m9534aQ();
                InterfaceC5149a interfaceC5149aM14015a = this.f17347e.m14015a();
                this.f17344b.put(strM13992a, c5153e);
                this.f17345c.put(strM13992a, interfaceC5149aM14015a);
                interfaceC5149aM14015a.mo14003a(c5153e);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private void m13997g(AbstractC4651bw abstractC4651bw) {
        if (abstractC4651bw instanceof C4672n) {
            try {
                C4672n c4672n = (C4672n) abstractC4651bw;
                String strM13992a = m13992a(c4672n);
                if (TextUtils.isEmpty(strM13992a)) {
                    return;
                }
                C5153e c5153e = new C5153e();
                c5153e.f17359a = strM13992a;
                c5153e.f17360b = c4672n.m10210ag();
                c5153e.f17361c = abstractC4651bw.m9534aQ();
                InterfaceC5149a interfaceC5149aM14016b = this.f17347e.m14016b();
                this.f17344b.put(strM13992a, c5153e);
                this.f17345c.put(strM13992a, interfaceC5149aM14016b);
                interfaceC5149aM14016b.mo14003a(c5153e);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m13999b(AbstractC4651bw abstractC4651bw) {
        if (abstractC4651bw instanceof C4672n) {
            String strM13992a = m13992a((C4672n) abstractC4651bw);
            if (TextUtils.isEmpty(strM13992a)) {
                return;
            }
            C5153e c5153e = this.f17344b.get(strM13992a);
            InterfaceC5149a interfaceC5149a = this.f17345c.get(strM13992a);
            if (c5153e == null || interfaceC5149a == null) {
                return;
            }
            interfaceC5149a.mo14005b(c5153e);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m14000c(AbstractC4651bw abstractC4651bw) {
        if (abstractC4651bw instanceof C4672n) {
            try {
                String strM13992a = m13992a((C4672n) abstractC4651bw);
                if (TextUtils.isEmpty(strM13992a)) {
                    return;
                }
                C5153e c5153eRemove = this.f17344b.remove(strM13992a);
                InterfaceC5149a interfaceC5149aRemove = this.f17345c.remove(strM13992a);
                if (c5153eRemove != null && interfaceC5149aRemove != null) {
                    interfaceC5149aRemove.mo14008e(c5153eRemove);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m13992a(C4672n c4672n) {
        if (c4672n == null) {
            return null;
        }
        return c4672n.m9532aO() + "_" + (!TextUtils.isEmpty(c4672n.m10357z()) ? r3.hashCode() & Integer.MAX_VALUE : 0L);
    }

    /* JADX INFO: renamed from: d */
    public final void m14001d(AbstractC4651bw abstractC4651bw) {
        C4672n c4672n;
        if (abstractC4651bw instanceof C4672n) {
            String strM13992a = m13992a((C4672n) abstractC4651bw);
            if (TextUtils.isEmpty(strM13992a)) {
                return;
            }
            try {
                C5153e c5153eRemove = this.f17344b.remove(strM13992a);
                InterfaceC5149a interfaceC5149aRemove = this.f17345c.remove(strM13992a);
                if (c5153eRemove != null && (c4672n = c5153eRemove.f17360b) != null) {
                    C5132a.m13903a(c4672n.m10357z());
                }
                if (interfaceC5149aRemove != null) {
                    interfaceC5149aRemove.mo14004a(strM13992a);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m14002e(AbstractC4651bw abstractC4651bw) {
        if (abstractC4651bw instanceof C4672n) {
            try {
                String strM13992a = m13992a((C4672n) abstractC4651bw);
                if (TextUtils.isEmpty(strM13992a)) {
                    return;
                }
                C5153e c5153e = this.f17344b.get(strM13992a);
                InterfaceC5149a interfaceC5149a = this.f17345c.get(strM13992a);
                if (c5153e == null || interfaceC5149a == null) {
                    return;
                }
                interfaceC5149a.mo14006c(c5153e);
            } catch (Throwable unused) {
            }
        }
    }
}
