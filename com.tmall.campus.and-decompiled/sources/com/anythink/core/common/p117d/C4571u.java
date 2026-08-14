package com.anythink.core.common.p117d;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.anythink.core.activity.AnyThinkGdprAuthActivity;
import com.anythink.core.api.ATGDPRAuthCallback;
import com.anythink.core.api.AdError;
import com.anythink.core.api.NetTrafficeCallback;
import com.anythink.core.common.p117d.C4570t;
import com.anythink.core.common.p143j.C4809a;
import com.anythink.core.common.p157m.C4914r;
import com.anythink.core.common.p157m.InterfaceC4915s;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.common.p202v.C5173ad;
import com.anythink.core.common.p202v.p204b.C5185d;
import com.anythink.core.p215e.C5263b;
import com.anythink.core.p215e.C5265d;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.d.u */
/* JADX INFO: loaded from: classes2.dex */
public class C4571u {

    /* JADX INFO: renamed from: a */
    public static final int f11879a = -100;

    /* JADX INFO: renamed from: e */
    private static volatile C4571u f11880e;

    /* JADX INFO: renamed from: b */
    Context f11881b;

    /* JADX INFO: renamed from: c */
    int f11882c;

    /* JADX INFO: renamed from: d */
    private final String f11883d = C4571u.class.getSimpleName();

    /* JADX INFO: renamed from: f */
    private ConcurrentHashMap<Integer, Boolean> f11884f = new ConcurrentHashMap<>(5);

    /* JADX INFO: renamed from: com.anythink.core.common.d.u$a */
    public interface a extends NetTrafficeCallback {
        /* JADX INFO: renamed from: a */
        void mo8369a(boolean z, boolean z2);
    }

    private C4571u(Context context) {
        this.f11882c = 2;
        if (context != null) {
            this.f11881b = context.getApplicationContext();
            if (C4569s.m8182b().m8317g() == null) {
                C4569s.m8182b().m8254a(this.f11881b);
            }
        }
        this.f11882c = C5173ad.m14311b(this.f11881b, C4570t.b.f11855a, C4570t.a.f11844p, 2);
    }

    /* JADX INFO: renamed from: a */
    public static C4571u m8354a(Context context) {
        if (f11880e == null) {
            synchronized (C4571u.class) {
                try {
                    if (f11880e == null) {
                        f11880e = new C4571u(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f11880e;
    }

    /* JADX INFO: renamed from: a */
    public final void m8358a(int i) {
        this.f11882c = i;
        C5173ad.m14307a(this.f11881b, C4570t.b.f11855a, C4570t.a.f11844p, i);
    }

    /* JADX INFO: renamed from: a */
    public final int m8357a() {
        return this.f11882c;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m8362b() {
        try {
            C5263b c5263bM15374b = C5265d.m15352a(this.f11881b).m15374b(C4569s.m8182b().m8334p());
            if (c5263bM15374b != null && !c5263bM15374b.m15183J()) {
                if (c5263bM15374b.m15198Y() == 0) {
                    return true;
                }
                int iM15195V = this.f11882c;
                if (c5263bM15374b.m15196W() == 1) {
                    iM15195V = c5263bM15374b.m15195V();
                }
                return iM15195V == 0;
            }
            return this.f11882c != 1;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m8365c() {
        C5263b c5263bM15374b = C5265d.m15352a(this.f11881b).m15374b(C4569s.m8182b().m8334p());
        return (c5263bM15374b == null || c5263bM15374b.m15183J()) ? this.f11882c != 1 : this.f11882c == 2 ? c5263bM15374b.m15198Y() == 0 : c5263bM15374b.m15196W() == 1 ? c5263bM15374b.m15195V() == 0 : this.f11882c == 0 || c5263bM15374b.m15198Y() == 0;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m8363b(int i) {
        if (C4809a.m11377a().m11397b()) {
            return C4809a.m11377a().m11395a(this.f11881b, i);
        }
        return m8365c();
    }

    /* JADX INFO: renamed from: d */
    public final boolean m8367d() {
        return C5173ad.m14311b(this.f11881b, C4570t.b.f11855a, C4570t.a.f11852x, -100) == 1;
    }

    /* JADX INFO: renamed from: f */
    private int m8356f() {
        return C5173ad.m14311b(this.f11881b, C4570t.b.f11855a, C4570t.a.f11852x, -100);
    }

    /* JADX INFO: renamed from: e */
    public final int m8368e() {
        return C5173ad.m14311b(this.f11881b, C4570t.b.f11855a, C4570t.a.f11853y, -100);
    }

    /* JADX INFO: renamed from: a */
    public final void m8360a(final Context context, final ATGDPRAuthCallback aTGDPRAuthCallback) {
        C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.core.common.d.u.1
            @Override // java.lang.Runnable
            public final void run() {
                AnyThinkGdprAuthActivity.mCallback = aTGDPRAuthCallback;
                Intent intent = new Intent(context, (Class<?>) AnyThinkGdprAuthActivity.class);
                intent.setFlags(268435456);
                context.startActivity(intent);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m8359a(final int i, final boolean z) {
        C5185d.m14395a().m14405a(new Runnable() { // from class: com.anythink.core.common.d.u.3
            @Override // java.lang.Runnable
            public final void run() {
                if (!C4571u.this.m8366c(i) || C4571u.this.m8364b(i, z)) {
                    C4571u c4571uM8354a = C4571u.m8354a(C4569s.m8182b().m8317g());
                    C5263b c5263bM15374b = C5265d.m15352a(C4569s.m8182b().m8317g()).m15374b(C4569s.m8182b().m8334p());
                    if (TextUtils.isEmpty(C4809a.m11377a().m11398c())) {
                        if (c4571uM8354a.f11882c == 2 && c5263bM15374b.m15198Y() == 1 && c5263bM15374b.m15185L() == 0) {
                            C5160f.m14061a(1, c4571uM8354a.f11882c, c5263bM15374b.m15198Y(), i);
                        }
                        if (c4571uM8354a.f11882c == 1 && c5263bM15374b.m15196W() == 0 && c5263bM15374b.m15198Y() == 0) {
                            C5160f.m14061a(2, c4571uM8354a.f11882c, c5263bM15374b.m15198Y(), i);
                        }
                    } else {
                        C5160f.m14061a(3, !z ? 1 : 0, c5263bM15374b.m15198Y(), i);
                    }
                    C4571u.this.f11884f.put(Integer.valueOf(i), Boolean.valueOf(z));
                }
            }
        }, 2);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m8366c(int i) {
        return this.f11884f.get(Integer.valueOf(i)) != null;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m8364b(int i, boolean z) {
        return this.f11884f.get(Integer.valueOf(i)) == null || this.f11884f.get(Integer.valueOf(i)).booleanValue() != z;
    }

    /* JADX INFO: renamed from: a */
    public final void m8361a(final NetTrafficeCallback netTrafficeCallback, String str) {
        int iM14311b = C5173ad.m14311b(this.f11881b, C4570t.b.f11855a, C4570t.a.f11852x, -100);
        int iM8368e = m8368e();
        if (iM14311b == -100 || iM8368e == -100) {
            new C4914r(str).mo7194a(0, new InterfaceC4915s() { // from class: com.anythink.core.common.d.u.2
                @Override // com.anythink.core.common.p157m.InterfaceC4915s
                public final void onLoadCanceled(int i) {
                }

                @Override // com.anythink.core.common.p157m.InterfaceC4915s
                public final void onLoadStart(int i) {
                }

                @Override // com.anythink.core.common.p157m.InterfaceC4915s
                public final void onLoadFinish(int i, Object obj) {
                    try {
                        if (!(obj instanceof JSONObject)) {
                            NetTrafficeCallback netTrafficeCallback2 = netTrafficeCallback;
                            if (netTrafficeCallback2 != null) {
                                netTrafficeCallback2.onErrorCallback("There is no result.");
                                return;
                            }
                            return;
                        }
                        JSONObject jSONObject = (JSONObject) obj;
                        if (!jSONObject.has("is_eu")) {
                            NetTrafficeCallback netTrafficeCallback3 = netTrafficeCallback;
                            if (netTrafficeCallback3 != null) {
                                netTrafficeCallback3.onErrorCallback("There is no result.");
                                return;
                            }
                            return;
                        }
                        int iOptInt = jSONObject.optInt("is_eu");
                        boolean z = true;
                        int iOptInt2 = jSONObject.optInt("pre_sw", 1);
                        NetTrafficeCallback netTrafficeCallback4 = netTrafficeCallback;
                        if (netTrafficeCallback4 != null) {
                            if (netTrafficeCallback4 instanceof a) {
                                a aVar = (a) netTrafficeCallback4;
                                boolean z2 = iOptInt == 1;
                                if (iOptInt2 != 1) {
                                    z = false;
                                }
                                aVar.mo8369a(z2, z);
                                return;
                            }
                            if (iOptInt != 1) {
                                z = false;
                            }
                            netTrafficeCallback4.onResultCallback(z);
                        }
                    } catch (Throwable unused) {
                        NetTrafficeCallback netTrafficeCallback5 = netTrafficeCallback;
                        if (netTrafficeCallback5 != null) {
                            netTrafficeCallback5.onErrorCallback("Internal error");
                        }
                    }
                }

                @Override // com.anythink.core.common.p157m.InterfaceC4915s
                public final void onLoadError(int i, String str2, AdError adError) {
                    NetTrafficeCallback netTrafficeCallback2 = netTrafficeCallback;
                    if (netTrafficeCallback2 != null) {
                        netTrafficeCallback2.onErrorCallback(adError.printStackTrace());
                    }
                }
            });
        } else if (netTrafficeCallback != null) {
            if (netTrafficeCallback instanceof a) {
                ((a) netTrafficeCallback).mo8369a(iM14311b == 1, iM8368e == 1);
            } else {
                netTrafficeCallback.onResultCallback(iM14311b == 1);
            }
        }
    }
}
