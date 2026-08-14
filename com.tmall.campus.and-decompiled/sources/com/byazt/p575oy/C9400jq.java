package com.byazt.p575oy;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.byazt.ckr.C7386i;
import com.byazt.ckr.C7387t;
import com.byazt.cxp.C7460a;
import com.byazt.cxp.C7461dt;
import com.byazt.kmn.C8661a;
import com.byazt.p301ch.C7344a;
import com.byazt.p331dq.InterfaceC7545vf;
import com.byazt.p336dv.C7567vf;
import com.byazt.p346eh.C7632vf;
import com.byazt.p353ep.C7669a;
import com.byazt.p397gs.C8056t;
import com.byazt.p397gs.C8057vf;
import com.byazt.p404hb.C8102a;
import com.byazt.p505ln.C8819lg;
import com.byazt.p505ln.C8826qa;
import com.byazt.p595pw.C9529dt;
import com.byazt.p595pw.C9530i;
import com.byazt.p644rz.InterfaceC9855a;
import com.byazt.p650sf.C9914vf;
import com.byazt.p650sf.InterfaceC9910a;
import com.byazt.p650sf.InterfaceC9911dt;
import com.byazt.p650sf.InterfaceC9912i;
import com.byazt.p650sf.InterfaceC9913t;
import com.byazt.p670ta.C10095a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p720vi.C10336a;
import com.byazt.p720vi.C10339t;
import com.byazt.p772xn.InterfaceC10779cp;
import com.byazt.p772xn.InterfaceC10787h;
import com.byazt.p794yq.C10940a;
import com.byazt.p794yq.C10944h;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11128lg;
import com.byazt.p817zn.C11136po;
import com.byazt.xlh.InterfaceC10751t;
import com.byazt.yly.C10935a;
import com.byazt.yly.InterfaceC10936vf;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.byazt.oy.jq */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 37, 181})
public class C9400jq {

    /* JADX INFO: renamed from: vf */
    public static volatile boolean f41844vf = false;

    /* JADX INFO: renamed from: w */
    public static volatile Handler f41845w;

    /* JADX INFO: renamed from: a */
    public static AtomicBoolean f41840a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: t */
    public static AtomicBoolean f41843t = new AtomicBoolean(false);

    /* JADX INFO: renamed from: dt */
    public static AtomicBoolean f41841dt = new AtomicBoolean(false);

    /* JADX INFO: renamed from: i */
    public static final long f41842i = SystemClock.elapsedRealtime();

    /* JADX INFO: renamed from: vf */
    public static void m44655vf() {
        Context context;
        if (f41841dt.get() || !C9390c.m44357a().m52338o() || (context = C9390c.getContext()) == null) {
            return;
        }
        try {
            C9530i.m45672vf().m45673a().m53997vf(context, true, (InterfaceC9855a) new C9529dt(context));
        } catch (Exception unused) {
        }
        f41841dt.set(true);
    }

    /* JADX INFO: renamed from: a */
    public static void m44650a() {
        C9390c.m44357a().m52407vf(1);
        if (!f41841dt.get()) {
            m44655vf();
        }
        Context context = C9390c.getContext();
        if (context == null) {
            return;
        }
        try {
            C9530i.m45672vf().m45673a().m53996vf(context, C7669a.m33293vf());
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m44654t() {
        InterfaceC10751t interfaceC10751tM44356vf = C9389a.m44356vf();
        long jCurrentTimeMillis = interfaceC10751tM44356vf.get("sdk_first_init_timestamp", 0L);
        if (jCurrentTimeMillis == 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
            interfaceC10751tM44356vf.put("sdk_first_init_timestamp", jCurrentTimeMillis);
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        String strM54472a = C11136po.m54472a(jCurrentTimeMillis, jCurrentTimeMillis2);
        long j = interfaceC10751tM44356vf.get("sdk_init_timestamp", 0L);
        StringBuilder sb = new StringBuilder();
        sb.append(j != 0 ? (jCurrentTimeMillis2 - j) / 1000 : 0L);
        C10944h.m53426vf().m53483vf(strM54472a, sb.toString());
        interfaceC10751tM44356vf.put("sdk_init_timestamp", System.currentTimeMillis());
    }

    /* JADX INFO: renamed from: mj */
    private static void m44653mj() {
        if (Build.VERSION.SDK_INT < 28) {
            return;
        }
        try {
            Class.forName("android.content.pm.PackageParser$Package").getDeclaredConstructor(String.class).setAccessible(true);
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Method declaredMethod = cls.getDeclaredMethod("currentActivityThread", new Class[0]);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, new Object[0]);
            Field declaredField = cls.getDeclaredField("mHiddenApiWarningShown");
            declaredField.setAccessible(true);
            declaredField.setBoolean(objInvoke, true);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m44656vf(Context context) {
        f41840a.set(true);
        f41843t.set(true);
        m44653mj();
        C11112ab.m54267vf(context);
        m44658y();
        String strM54407vf = C11128lg.m54407vf();
        C8826qa.m41136vf("appLogID", strM54407vf);
        if (!TextUtils.isEmpty(strM54407vf)) {
            C10940a.m53416vf(strM54407vf);
        }
        if (C7632vf.m33062vf() != null) {
            C7632vf.m33062vf().m33067vf(strM54407vf);
        }
        C8102a.m36395vf();
        new C10095a(256).m49109vf(new Runnable() { // from class: com.byazt.oy.jq.1
            @Override // java.lang.Runnable
            public void run() {
                C7344a.m31008a();
            }
        });
    }

    /* JADX INFO: renamed from: dt */
    public static void m44651dt() {
        C9914vf.m47892vf().m47900vf(new InterfaceC9913t() { // from class: com.byazt.oy.jq.2
            @Override // com.byazt.p650sf.InterfaceC9913t
            /* JADX INFO: renamed from: h */
            public ExecutorService mo44663h() {
                return null;
            }

            @Override // com.byazt.p650sf.InterfaceC9913t
            /* JADX INFO: renamed from: ju */
            public ExecutorService mo44665ju() {
                return null;
            }

            @Override // com.byazt.p650sf.InterfaceC9913t
            /* JADX INFO: renamed from: mj */
            public int mo44668mj() {
                return 0;
            }

            @Override // com.byazt.p650sf.InterfaceC9913t
            /* JADX INFO: renamed from: vf */
            public int mo44670vf() {
                if (C9390c.m44357a() == null) {
                    return 0;
                }
                return C9390c.m44357a().m52382sz();
            }

            @Override // com.byazt.p650sf.InterfaceC9913t
            public Context getContext() {
                return C9390c.getContext();
            }

            @Override // com.byazt.p650sf.InterfaceC9913t
            /* JADX INFO: renamed from: a */
            public Handler mo44659a() {
                return C9400jq.m44657w();
            }

            @Override // com.byazt.p650sf.InterfaceC9913t
            /* JADX INFO: renamed from: t */
            public C8057vf mo44669t() {
                return C9390c.m44358vf().mo44451vf(1);
            }

            @Override // com.byazt.p650sf.InterfaceC9913t
            /* JADX INFO: renamed from: dt */
            public C10336a mo44660dt() {
                return C9530i.m45672vf().m45673a().m53992dt();
            }

            @Override // com.byazt.p650sf.InterfaceC9913t
            /* JADX INFO: renamed from: i */
            public C10339t mo44664i() {
                return C9530i.m45672vf().m45673a().m53994t();
            }

            @Override // com.byazt.p650sf.InterfaceC9913t
            /* JADX INFO: renamed from: w */
            public String mo44671w() {
                return C9420y.m44864qa().m44925ot();
            }

            @Override // com.byazt.p650sf.InterfaceC9913t
            /* JADX INFO: renamed from: y */
            public int mo44672y() {
                return C9390c.m44357a().m52256et();
            }

            @Override // com.byazt.p650sf.InterfaceC9913t
            /* JADX INFO: renamed from: g */
            public int mo44662g() {
                return C9390c.m44357a().m52351pr();
            }

            @Override // com.byazt.p650sf.InterfaceC9913t
            /* JADX INFO: renamed from: fo */
            public int mo44661fo() {
                return C9420y.m44864qa().m44905if();
            }

            @Override // com.byazt.p650sf.InterfaceC9913t
            /* JADX INFO: renamed from: z */
            public int mo44673z() {
                return C9390c.m44357a().m52361qr();
            }

            @Override // com.byazt.p650sf.InterfaceC9913t
            /* JADX INFO: renamed from: l */
            public boolean mo44666l() {
                return C7669a.m33293vf();
            }

            @Override // com.byazt.p650sf.InterfaceC9913t
            /* JADX INFO: renamed from: lg */
            public int mo44667lg() {
                return C11112ab.m54234dt(C9390c.getContext());
            }
        });
        C8819lg.m41045vf(new C8819lg.vf() { // from class: com.byazt.oy.jq.3
            @Override // com.byazt.p505ln.C8819lg.vf
            /* JADX INFO: renamed from: vf */
            public String mo41049vf() {
                return C7387t.m31143vf("");
            }

            @Override // com.byazt.p505ln.C8819lg.vf
            /* JADX INFO: renamed from: a */
            public String mo41048a() {
                return C7386i.m31136vf().m31140dt();
            }
        });
    }

    /* JADX INFO: renamed from: i */
    public static void m44652i() {
        C9914vf.m47892vf().m47897vf(new InterfaceC9910a() { // from class: com.byazt.oy.jq.4
            @Override // com.byazt.p650sf.InterfaceC9910a
            public int update(String str, ContentValues contentValues, String str2, String[] strArr) {
                return C7567vf.update(C9390c.getContext(), str, contentValues, str2, strArr);
            }

            @Override // com.byazt.p650sf.InterfaceC9910a
            public Cursor query(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
                return C7567vf.query(C9390c.getContext(), str, strArr, str2, strArr2, str3, str4, str5);
            }

            @Override // com.byazt.p650sf.InterfaceC9910a
            public int delete(String str, String str2, String[] strArr) {
                return C7567vf.delete(C9390c.getContext(), str, str2, strArr);
            }

            @Override // com.byazt.p650sf.InterfaceC9910a
            public void insert(String str, ContentValues contentValues) {
                C7567vf.insert(C9390c.getContext(), str, contentValues);
            }
        });
        C9914vf.m47892vf().m47898vf(new InterfaceC9911dt() { // from class: com.byazt.oy.jq.5
            @Override // com.byazt.p650sf.InterfaceC9911dt
            /* JADX INFO: renamed from: vf */
            public void mo44674vf(final int i) {
                C10944h.m53426vf().m53451i(new InterfaceC7545vf() { // from class: com.byazt.oy.jq.5.1
                    @Override // com.byazt.p331dq.InterfaceC7545vf
                    /* JADX INFO: renamed from: vf */
                    public InterfaceC10936vf mo27576vf() throws Exception {
                        return C10935a.m53374a().m53377a(i).m53390mj(C9405mj.m44681vf(i));
                    }
                });
            }
        });
        C9914vf.m47892vf().m47901vf(new vf());
        C9914vf.m47892vf().m47899vf(new InterfaceC9912i() { // from class: com.byazt.oy.jq.6
            @Override // com.byazt.p650sf.InterfaceC9912i
            public void delete(String str, String str2) {
                C7460a.m31658vf().m31664vf(str, str2);
            }

            @Override // com.byazt.p650sf.InterfaceC9912i
            public void update(String str, C8056t c8056t) {
                C7460a.m31658vf().m31663vf(str, c8056t);
            }
        });
    }

    /* JADX INFO: renamed from: com.byazt.oy.jq$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 37, 1077})
    public static final class vf implements InterfaceC10779cp {
        private vf() {
        }

        @Override // com.byazt.p772xn.InterfaceC10779cp
        public InterfaceC10787h from(String str) {
            return C8661a.m40080a().from(str);
        }

        @Override // com.byazt.p772xn.InterfaceC10779cp
        public void clearCache(double d) {
            C8661a.m40080a().clearCache(d);
        }

        @Override // com.byazt.p772xn.InterfaceC10779cp
        public void clearMemoryCache(double d) {
            C8661a.m40080a().clearMemoryCache(d);
        }

        @Override // com.byazt.p772xn.InterfaceC10779cp
        public void clearDiskCache(double d) {
            C8661a.m40080a().clearDiskCache(d);
        }

        @Override // com.byazt.p772xn.InterfaceC10779cp
        public void clearAllCache() {
            C8661a.m40080a().clearAllCache();
        }

        @Override // com.byazt.p772xn.InterfaceC10779cp
        public InputStream getCacheStream(String str, String str2) {
            return C8661a.m40080a().getCacheStream(str, str2);
        }

        @Override // com.byazt.p772xn.InterfaceC10779cp
        public InputStream getDiskCacheStream(String str, String str2, String str3) {
            return C8661a.m40080a().getDiskCacheStream(str, str2, str3);
        }

        @Override // com.byazt.p772xn.InterfaceC10779cp
        public boolean hasDiskCache(String str, String str2, String str3) {
            return C8661a.m40080a().hasDiskCache(str, str2, str3);
        }
    }

    /* JADX INFO: renamed from: y */
    private static void m44658y() {
        C7461dt.m31667vf().m31673a(UUID.randomUUID().toString());
    }

    /* JADX INFO: renamed from: w */
    public static Handler m44657w() {
        if (f41845w == null) {
            synchronized (C9400jq.class) {
                try {
                    if (f41845w == null) {
                        f41845w = new Handler(Looper.getMainLooper());
                    }
                } finally {
                }
            }
        }
        return f41845w;
    }
}
