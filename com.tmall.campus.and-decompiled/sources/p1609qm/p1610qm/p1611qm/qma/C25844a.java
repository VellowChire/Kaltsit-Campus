package p1609qm.p1610qm.p1611qm.qma;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.qumeng.advlib.common.C17418e;
import com.qumeng.advlib.core.C17425c;
import java.util.HashMap;
import java.util.Map;
import p1609qm.p1610qm.qma.C25852h;

/* JADX INFO: renamed from: qm.qm.qm.qma.a */
/* JADX INFO: loaded from: classes9.dex */
public class C25844a {

    /* JADX INFO: renamed from: a */
    private Map<String, e> f78992a;

    /* JADX INFO: renamed from: b */
    private boolean f78993b = true;

    /* JADX INFO: renamed from: c */
    private boolean f78994c = false;

    /* JADX INFO: renamed from: qm.qm.qm.qma.a$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f78995a;

        public a(Context context) {
            this.f78995a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            C25844a.this.m86797b(this.f78995a);
        }
    }

    /* JADX INFO: renamed from: qm.qm.qm.qma.a$b */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f78997a;

        public b(Context context) {
            this.f78997a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C25844a.this.m86793a(this.f78997a);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: qm.qm.qm.qma.a$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        private static final C25844a f78999a = new C25844a();

        private c() {
        }
    }

    /* JADX INFO: renamed from: qm.qm.qm.qma.a$d */
    public interface d {

        /* JADX INFO: renamed from: a */
        public static final String f79000a = "sdkInit";

        /* JADX INFO: renamed from: b */
        public static final String f79001b = "loadD";

        /* JADX INFO: renamed from: c */
        public static final String f79002c = "loadR";

        /* JADX INFO: renamed from: d */
        public static final String f79003d = "unzip";

        /* JADX INFO: renamed from: e */
        public static final String f79004e = "remoteInit";
    }

    /* JADX INFO: renamed from: qm.qm.qm.qma.a$e */
    public static class e {

        /* JADX INFO: renamed from: b */
        private long f79006b = 0;

        /* JADX INFO: renamed from: c */
        private long f79007c = 0;

        /* JADX INFO: renamed from: d */
        private int f79008d = 1;

        /* JADX INFO: renamed from: a */
        private long f79005a = System.currentTimeMillis();

        /* JADX INFO: renamed from: d */
        public static /* synthetic */ int m86811d(e eVar) {
            int i = eVar.f79008d;
            eVar.f79008d = i + 1;
            return i;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m86803c(Context context) {
        if (!m86799c() || context == null) {
            return;
        }
        m86802b(d.f79000a);
        new Handler(Looper.getMainLooper()).postDelayed(new a(context), 10000L);
    }

    /* JADX INFO: renamed from: a */
    public static C25844a m86792a() {
        return c.f78999a;
    }

    /* JADX INFO: renamed from: b */
    public void m86802b(String str) {
        Map<String, e> map;
        e eVar;
        e eVar2;
        try {
            if (!m86799c() || (map = this.f78992a) == null || map.isEmpty() || (eVar = m86796b().get(str)) == null) {
                return;
            }
            eVar.f79006b = (System.currentTimeMillis() - eVar.f79005a) + eVar.f79006b;
            if (TextUtils.equals(str, d.f79000a) || (eVar2 = m86796b().get(d.f79000a)) == null) {
                return;
            }
            eVar.f79007c = eVar.f79005a - eVar2.f79005a;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m86801a(boolean z, boolean z2) {
        this.f78994c = z2;
        this.f78993b = z;
        if (m86799c()) {
            m86800a(d.f79000a);
            C17418e.m76356c();
        }
    }

    /* JADX INFO: renamed from: c */
    private boolean m86799c() {
        return C17418e.m76355b() || this.f78994c;
    }

    /* JADX INFO: renamed from: a */
    public void m86800a(String str) {
        try {
            if (m86799c()) {
                e eVar = m86796b().get(str);
                if (eVar != null && eVar.f79006b > 0) {
                    eVar.f79005a = System.currentTimeMillis();
                    e.m86811d(eVar);
                } else {
                    m86796b().put(str, new e());
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m86797b(Context context) {
        if (m86799c()) {
            C17418e.m76351a(new b(context));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m86793a(Context context) {
        HashMap map = new HashMap();
        for (Map.Entry<String, e> entry : m86796b().entrySet()) {
            map.put("opt_ct_" + entry.getKey(), String.valueOf(entry.getValue().f79006b));
            if (entry.getValue().f79008d > 1) {
                map.put("opt_ct_" + entry.getKey() + "_count", String.valueOf(entry.getValue().f79008d));
            }
            if (entry.getValue().f79007c > 0) {
                map.put("opt_ct_" + entry.getKey() + "_fst", String.valueOf(entry.getValue().f79007c));
            }
        }
        map.put("opt_isSyncInit", this.f78993b ? "1" : "0");
        map.put("opt_real_lib_v", C17425c.m76396e());
        m86794a(map);
        C17418e.m76354b(context, "SDK_INIT_TRACE", map);
        Map<String, e> map2 = this.f78992a;
        if (map2 == null || map2.isEmpty()) {
            return;
        }
        this.f78992a.clear();
    }

    /* JADX INFO: renamed from: b */
    private Map<String, e> m86796b() {
        if (this.f78992a == null) {
            this.f78992a = new HashMap();
        }
        return this.f78992a;
    }

    /* JADX INFO: renamed from: a */
    private void m86794a(Map<String, String> map) {
        try {
            Map<String, String> mapM86866d = C25852h.m86866d();
            if (mapM86866d != null) {
                map.putAll(mapM86866d);
            }
        } catch (Throwable unused) {
        }
    }
}
