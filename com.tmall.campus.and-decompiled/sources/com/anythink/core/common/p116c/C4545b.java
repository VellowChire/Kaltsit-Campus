package com.anythink.core.common.p116c;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.api.ATSDKGlobalSetting;
import com.anythink.core.common.p116c.C4549f;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p117d.C4570t;
import com.anythink.core.common.p157m.C4902f;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.common.p202v.C5173ad;
import com.anythink.core.common.p202v.C5202p;
import com.anythink.core.common.p202v.p204b.C5185d;
import com.anythink.core.p215e.C5263b;
import com.anythink.core.p215e.C5265d;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.anythink.core.common.c.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4545b {

    /* JADX INFO: renamed from: f */
    private static C4545b f11156f;

    /* JADX INFO: renamed from: a */
    Runnable f11157a;

    /* JADX INFO: renamed from: b */
    JSONArray[] f11158b;

    /* JADX INFO: renamed from: g */
    private long f11162g;

    /* JADX INFO: renamed from: k */
    private String f11166k;

    /* JADX INFO: renamed from: l */
    private String f11167l;

    /* JADX INFO: renamed from: c */
    private final String f11159c = getClass().getSimpleName();

    /* JADX INFO: renamed from: d */
    private final String f11160d = C4902f.f15163am;

    /* JADX INFO: renamed from: e */
    private final String f11161e = C4902f.f15215bl;

    /* JADX INFO: renamed from: j */
    private final Object f11165j = new Object();

    /* JADX INFO: renamed from: m */
    private final Object f11168m = new Object();

    /* JADX INFO: renamed from: h */
    private ConcurrentLinkedQueue<InterfaceC4548e> f11163h = new ConcurrentLinkedQueue<>();

    /* JADX INFO: renamed from: i */
    private ConcurrentHashMap<String, String> f11164i = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: d */
    private static void m8037d() {
    }

    /* JADX INFO: renamed from: a */
    public static C4545b m8025a() {
        if (f11156f == null) {
            synchronized (C4545b.class) {
                try {
                    if (f11156f == null) {
                        f11156f = new C4545b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f11156f;
    }

    public C4545b() {
        C5263b c5263bM15374b;
        this.f11162g = 0L;
        this.f11162g = Math.max(0L, ATSDKGlobalSetting.mInspectInterval);
        if (!TextUtils.isEmpty(C4569s.m8182b().m8334p()) && (c5263bM15374b = C5265d.m15352a(C4569s.m8182b().m8317g()).m15374b(C4569s.m8182b().m8334p())) != null && !c5263bM15374b.m15183J()) {
            this.f11162g = c5263bM15374b.m15244ap();
        }
        m8030a(new Runnable() { // from class: com.anythink.core.common.c.b.1
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (C4545b.this.f11168m) {
                    C4545b c4545b = C4545b.this;
                    if (c4545b.f11158b == null) {
                        c4545b.f11166k = C5173ad.m14317c(C4569s.m8182b().m8317g(), C4570t.b.f11855a, C4902f.f15163am, "");
                        C4545b.this.f11167l = C5173ad.m14317c(C4569s.m8182b().m8317g(), C4570t.b.f11855a, C4902f.f15215bl, "");
                        if (!TextUtils.isEmpty(C4545b.this.f11166k) && !TextUtils.isEmpty(C4545b.this.f11167l)) {
                            C4545b c4545b2 = C4545b.this;
                            JSONArray[] jSONArrayArr = new JSONArray[2];
                            c4545b2.f11158b = jSONArrayArr;
                            try {
                                jSONArrayArr[0] = new JSONArray(c4545b2.f11166k);
                                C4545b c4545b3 = C4545b.this;
                                c4545b3.f11158b[1] = new JSONArray(c4545b3.f11167l);
                            } catch (Throwable unused) {
                            }
                        }
                    }
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m8045a(long j) {
        this.f11162g = j;
        C4569s.m8182b().m8303c(C4902f.f15184bG);
    }

    /* JADX INFO: renamed from: a */
    public final void m8046a(final Context context, final String str, final C4549f.a aVar) {
        m8030a(new Runnable() { // from class: com.anythink.core.common.c.b.2
            @Override // java.lang.Runnable
            public final void run() {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new C4549f(context, str, aVar));
                C4545b.m8029a(C4545b.this, arrayList);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private void m8032a(List<InterfaceC4548e> list) {
        synchronized (this.f11165j) {
            if (list != null) {
                try {
                    if (list.size() > 0) {
                        this.f11163h.addAll(list);
                        m8039e();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m8039e() {
        synchronized (this.f11165j) {
            try {
                if (this.f11162g >= 0 && this.f11163h.size() > 0 && this.f11157a == null) {
                    InterfaceC4548e interfaceC4548ePoll = this.f11163h.poll();
                    if (interfaceC4548ePoll != null) {
                        Runnable runnableM8027a = m8027a(interfaceC4548ePoll);
                        this.f11157a = runnableM8027a;
                        m8030a(runnableM8027a);
                    } else {
                        m8039e();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private Runnable m8027a(final InterfaceC4548e interfaceC4548e) {
        return new Runnable() { // from class: com.anythink.core.common.c.b.3
            @Override // java.lang.Runnable
            public final void run() {
                C4546c c4546cMo8060b;
                synchronized (C4545b.this.f11165j) {
                    try {
                        try {
                            InterfaceC4548e interfaceC4548e2 = interfaceC4548e;
                            if (interfaceC4548e2 != null && ((c4546cMo8060b = interfaceC4548e2.mo8060b()) == null || c4546cMo8060b.m8056a())) {
                                if (C4545b.this.f11162g > 0) {
                                    try {
                                        Thread.sleep(C4545b.this.f11162g);
                                    } catch (Throwable unused) {
                                    }
                                }
                            }
                            C4545b.m8041f(C4545b.this);
                            C4545b.this.m8039e();
                        } catch (Throwable th) {
                            StackTraceElement[] stackTrace = th.getStackTrace();
                            StringBuilder sb = new StringBuilder("queue size=");
                            sb.append(C4545b.this.f11163h != null ? C4545b.this.f11163h.size() : -1);
                            sb.append(" , ");
                            sb.append(C5202p.m14647a(stackTrace));
                            C5160f.m14180b("inspect error", sb.toString(), C4569s.m8182b().m8338r());
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        };
    }

    /* JADX INFO: renamed from: f */
    private void m8040f() {
        synchronized (this.f11165j) {
            try {
                if (this.f11157a != null) {
                    this.f11157a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private static int m8042g() {
        return C5173ad.m14311b(C4569s.m8182b().m8317g(), C4570t.b.f11855a, C4570t.a.f11817E, 0);
    }

    /* JADX INFO: renamed from: b */
    public final JSONArray[] m8049b() {
        JSONArray[] jSONArrayArr;
        synchronized (this.f11168m) {
            jSONArrayArr = this.f11158b;
        }
        return jSONArrayArr;
    }

    /* JADX INFO: renamed from: c */
    public final Map<String, String> m8050c() {
        ConcurrentHashMap<String, String> concurrentHashMap;
        synchronized (this.f11168m) {
            concurrentHashMap = this.f11164i;
        }
        return concurrentHashMap;
    }

    /* JADX INFO: renamed from: a */
    public final void m8047a(Map<String, String> map) {
        synchronized (this.f11168m) {
            if (map == null) {
                return;
            }
            try {
                if (map.isEmpty()) {
                    return;
                }
                this.f11164i.clear();
                this.f11164i.putAll(map);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m8030a(Runnable runnable) {
        C5185d.m14395a().m14405a(runnable, 17);
    }

    /* JADX INFO: renamed from: a */
    private static void m8031a(Runnable runnable, long j) {
        C5185d.m14395a().m14407a(runnable, j, 17);
    }

    /* JADX INFO: renamed from: a */
    public final void m8048a(final JSONArray[] jSONArrayArr) {
        synchronized (this.f11168m) {
            this.f11158b = jSONArrayArr;
        }
        C5185d.m14395a().m14405a(new Runnable() { // from class: com.anythink.core.common.c.b.4
            @Override // java.lang.Runnable
            public final void run() {
                JSONArray[] jSONArrayArr2 = jSONArrayArr;
                if (jSONArrayArr2 == null || jSONArrayArr2.length != 2) {
                    return;
                }
                try {
                    JSONArray jSONArray = jSONArrayArr2[0];
                    if (jSONArray != null) {
                        String string = jSONArray.toString();
                        if (!TextUtils.equals(string, C4545b.this.f11166k)) {
                            C4545b.this.f11166k = string;
                            C5173ad.m14315b(C4569s.m8182b().m8317g(), C4570t.b.f11855a, C4902f.f15163am, C4545b.this.f11166k);
                        }
                    }
                    JSONArray jSONArray2 = jSONArrayArr[1];
                    if (jSONArray2 != null) {
                        String string2 = jSONArray2.toString();
                        if (TextUtils.equals(string2, C4545b.this.f11167l)) {
                            return;
                        }
                        C4545b.this.f11167l = string2;
                        C5173ad.m14315b(C4569s.m8182b().m8317g(), C4570t.b.f11855a, C4902f.f15215bl, C4545b.this.f11167l);
                    }
                } catch (Throwable unused) {
                }
            }
        }, 17);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m8029a(C4545b c4545b, List list) {
        synchronized (c4545b.f11165j) {
            try {
                if (list.size() > 0) {
                    c4545b.f11163h.addAll(list);
                    c4545b.m8039e();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m8041f(C4545b c4545b) {
        synchronized (c4545b.f11165j) {
            try {
                if (c4545b.f11157a != null) {
                    c4545b.f11157a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
