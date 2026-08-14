package com.byazt.p659sp;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.byazt.p479kg.C8607vf;
import com.byazt.p479kg.InterfaceC8604i;
import com.byazt.p600qa.C9549fo;
import com.byazt.p659sp.C9966g;
import com.byazt.p659sp.InterfaceC9962cz;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.sp.qa */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 4, 50})
public final class C9977qa {

    /* JADX INFO: renamed from: a */
    public static final String f44873a;

    /* JADX INFO: renamed from: dt */
    public static final List<InterfaceC8604i> f44874dt;

    /* JADX INFO: renamed from: fo */
    public static String f44875fo;

    /* JADX INFO: renamed from: l */
    public static boolean f44876l;

    /* JADX INFO: renamed from: vf */
    public static final String f44877vf;

    /* JADX INFO: renamed from: z */
    public static long f44878z;

    /* JADX INFO: renamed from: h */
    public Long f44880h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC9962cz f44881i;

    /* JADX INFO: renamed from: ju */
    public Map<String, String> f44882ju;

    /* JADX INFO: renamed from: mj */
    public final C9960c f44883mj;

    /* JADX INFO: renamed from: w */
    public final boolean f44885w;

    /* JADX INFO: renamed from: y */
    public final Context f44886y;

    /* JADX INFO: renamed from: t */
    public final ReentrantLock f44884t = new ReentrantLock();

    /* JADX INFO: renamed from: g */
    public final AtomicBoolean f44879g = new AtomicBoolean(false);

    static {
        String str = C9977qa.class.getSimpleName() + "#";
        f44873a = str;
        f44877vf = str;
        f44874dt = new ArrayList();
    }

    public C9977qa(Context context) {
        this.f44886y = context.getApplicationContext();
        InterfaceC9962cz interfaceC9962czM48123vf = C9969jq.m48123vf(context);
        this.f44881i = interfaceC9962czM48123vf;
        if (interfaceC9962czM48123vf != null) {
            this.f44885w = interfaceC9962czM48123vf.mo48100a(context);
        } else {
            this.f44885w = false;
        }
        this.f44883mj = new C9960c(context);
    }

    @Nullable
    @WorkerThread
    /* JADX INFO: renamed from: vf */
    public Map<String, String> m48152vf(long j) {
        if (!this.f44885w) {
            return null;
        }
        if (!C8607vf.f38159a) {
            C9979tn c9979tnM48096vf = this.f44883mj.m48096vf();
            if (c9979tnM48096vf != null) {
                return c9979tnM48096vf.m48158vf();
            }
            return null;
        }
        m48150a();
        if (this.f44882ju == null) {
            SystemClock.elapsedRealtime();
            try {
                if (this.f44884t.tryLock(j, TimeUnit.MILLISECONDS)) {
                    this.f44884t.unlock();
                }
            } catch (InterruptedException e) {
                C9549fo.m45788vf(e);
            }
        }
        return this.f44882ju;
    }

    @AnyThread
    /* JADX INFO: renamed from: vf */
    public static void m48145vf(@Nullable InterfaceC8604i interfaceC8604i) {
        List<InterfaceC8604i> list = f44874dt;
        synchronized (list) {
            list.add(interfaceC8604i);
        }
        String str = f44875fo;
        if (str != null) {
            m48144vf(new InterfaceC8604i.vf(str, f44876l, f44878z), new Object[]{interfaceC8604i});
        }
    }

    /* JADX INFO: renamed from: vf */
    public InterfaceC9962cz m48151vf() {
        return this.f44881i;
    }

    /* JADX INFO: renamed from: t */
    private static Object[] m48142t() {
        Object[] array;
        List<InterfaceC8604i> list = f44874dt;
        synchronized (list) {
            try {
                array = list.size() > 0 ? list.toArray() : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        return array;
    }

    /* JADX INFO: renamed from: vf */
    private static void m48144vf(@Nullable InterfaceC8604i.vf vfVar, Object[] objArr) {
        if (vfVar == null || objArr == null) {
            return;
        }
        for (Object obj : objArr) {
            ((InterfaceC8604i) obj).mo39816vf(vfVar);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m48149vf(JSONObject jSONObject, String str, Object obj) {
        if (TextUtils.isEmpty(str) || obj == null) {
            return;
        }
        try {
            jSONObject.put(str, obj);
        } catch (JSONException e) {
            C9549fo.m45788vf(e);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static <K, V> void m48148vf(Map<K, V> map, K k, V v) {
        if (k == null || v == null) {
            return;
        }
        map.put(k, v);
    }

    /* JADX INFO: renamed from: a */
    public void m48150a() {
        if (this.f44879g.compareAndSet(false, true)) {
            m48147vf(new Runnable() { // from class: com.byazt.sp.qa.1
                @Override // java.lang.Runnable
                public void run() {
                    C9977qa.this.m48141dt();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dt */
    public void m48141dt() {
        int iIntValue;
        try {
            this.f44884t.lock();
            C9979tn c9979tnM48096vf = this.f44883mj.m48096vf();
            long jLongValue = -1;
            boolean z = false;
            if (c9979tnM48096vf != null) {
                f44875fo = c9979tnM48096vf.f44896vf;
                Boolean bool = c9979tnM48096vf.f44895t;
                f44876l = bool != null && bool.booleanValue();
                Long l = c9979tnM48096vf.f44894mj;
                f44878z = l == null ? -1L : l.longValue();
                this.f44882ju = c9979tnM48096vf.m48158vf();
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            Pair<String, Boolean> pairM48143vf = m48143vf(this.f44886y);
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
            C9979tn c9979tn = null;
            String string = null;
            if (pairM48143vf.first != null) {
                if (c9979tnM48096vf != null) {
                    string = c9979tnM48096vf.f44891a;
                    iIntValue = c9979tnM48096vf.f44897w.intValue() + 1;
                } else {
                    iIntValue = -1;
                }
                if (TextUtils.isEmpty(string)) {
                    string = UUID.randomUUID().toString();
                }
                String str = string;
                if (iIntValue <= 0) {
                    iIntValue = 1;
                }
                C9979tn c9979tn2 = new C9979tn((String) pairM48143vf.first, str, (Boolean) pairM48143vf.second, Long.valueOf(jElapsedRealtime2), Long.valueOf(System.currentTimeMillis()), Integer.valueOf(iIntValue), this.f44880h);
                this.f44883mj.m48097vf(c9979tn2);
                c9979tn = c9979tn2;
            }
            if (c9979tn != null) {
                f44875fo = c9979tn.f44896vf;
                Boolean bool2 = c9979tn.f44895t;
                if (bool2 != null && bool2.booleanValue()) {
                    z = true;
                }
                f44876l = z;
                Long l2 = c9979tn.f44894mj;
                if (l2 != null) {
                    jLongValue = l2.longValue();
                }
                f44878z = jLongValue;
                this.f44882ju = c9979tn.m48158vf();
            }
            this.f44884t.unlock();
            m48144vf(new InterfaceC8604i.vf(f44875fo, f44876l, f44878z), m48142t());
        } catch (Throwable th) {
            this.f44884t.unlock();
            m48144vf(new InterfaceC8604i.vf(f44875fo, f44876l, f44878z), m48142t());
            throw th;
        }
    }

    @NonNull
    @WorkerThread
    /* JADX INFO: renamed from: vf */
    private Pair<String, Boolean> m48143vf(Context context) {
        String str;
        Boolean boolValueOf;
        InterfaceC9962cz.vf vfVarMo48101t;
        InterfaceC9962cz interfaceC9962cz = this.f44881i;
        if (interfaceC9962cz == null || (vfVarMo48101t = interfaceC9962cz.mo48101t(context)) == null) {
            str = null;
            boolValueOf = null;
        } else {
            str = vfVarMo48101t.f44846a;
            boolValueOf = Boolean.valueOf(vfVarMo48101t.f44847t);
            if (vfVarMo48101t instanceof C9966g.vf) {
                this.f44880h = Long.valueOf(((C9966g.vf) vfVarMo48101t).f44854vf);
            }
        }
        return new Pair<>(str, boolValueOf);
    }

    /* JADX INFO: renamed from: vf */
    private static void m48147vf(Runnable runnable) {
        C9983y.m48164vf(f44877vf + "-query", runnable);
    }
}
