package com.amap.api.col.p0933l;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.ali.user.mobile.rpc.ApiConstants;
import com.amap.api.col.p0933l.C3988gw;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.amap.api.col.3l.gc */
/* JADX INFO: compiled from: AMapLogManager.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3968gc {

    /* JADX INFO: renamed from: a */
    public Context f6990a;

    /* JADX INFO: renamed from: b */
    public C3956fr f6991b;

    /* JADX INFO: renamed from: c */
    public boolean f6992c = true;

    /* JADX INFO: renamed from: d */
    public boolean f6993d = false;

    /* JADX INFO: renamed from: e */
    public boolean f6994e = true;

    /* JADX INFO: renamed from: f */
    public boolean f6995f = false;

    /* JADX INFO: renamed from: g */
    public List<String> f6996g = new ArrayList();

    /* JADX INFO: renamed from: h */
    public C3970ge f6997h = new C3970ge((byte) 0);

    /* JADX INFO: renamed from: i */
    public C3970ge f6998i = new C3970ge();

    /* JADX INFO: renamed from: j */
    public C3988gw.a f6999j = new C3988gw.a() { // from class: com.amap.api.col.3l.gc.1
        @Override // com.amap.api.col.p0933l.C3988gw.a
        /* JADX INFO: renamed from: a */
        public final void mo4677a(int i) {
            if (i > 0 && C3968gc.m4650a(C3968gc.this) != null) {
                ((C3969gd) C3968gc.this.m4668c().f7392f).m4679a(i);
                C3968gc.m4653a(C3968gc.this, "error", String.valueOf(((C3969gd) C3968gc.this.m4668c().f7392f).m4681b()));
                C3968gc.m4650a(C3968gc.this).postDelayed(new Runnable() { // from class: com.amap.api.col.3l.gc.1.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C3968gc.this.m4670c(false);
                    }
                }, 660000L);
            }
        }
    };

    /* JADX INFO: renamed from: k */
    public C3988gw.a f7000k = new C3988gw.a() { // from class: com.amap.api.col.3l.gc.2
        @Override // com.amap.api.col.p0933l.C3988gw.a
        /* JADX INFO: renamed from: a */
        public final void mo4677a(int i) {
            if (i <= 0) {
                return;
            }
            ((C3969gd) C3968gc.this.m4673e().f7392f).m4679a(i);
            C3968gc.m4653a(C3968gc.this, ApiConstants.ApiField.INFO, String.valueOf(((C3969gd) C3968gc.this.m4673e().f7392f).m4681b()));
            if (C3968gc.m4650a(C3968gc.this) == null) {
                return;
            }
            C3968gc.m4650a(C3968gc.this).postDelayed(new Runnable() { // from class: com.amap.api.col.3l.gc.2.1
                @Override // java.lang.Runnable
                public final void run() {
                    C3968gc.this.m4672d(false);
                }
            }, 660000L);
        }
    };

    /* JADX INFO: renamed from: l */
    public Handler f7001l = null;

    /* JADX INFO: renamed from: m */
    public C4023id f7002m = null;

    /* JADX INFO: renamed from: n */
    public C4023id f7003n = null;

    /* JADX INFO: renamed from: com.amap.api.col.3l.gc$a */
    /* JADX INFO: compiled from: AMapLogManager.java */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static Map<String, C3968gc> f7008a = new HashMap();
    }

    /* JADX INFO: renamed from: a */
    public static C3968gc m4651a(C3956fr c3956fr) {
        if (c3956fr == null || TextUtils.isEmpty(c3956fr.m4505a())) {
            return null;
        }
        if (a.f7008a.get(c3956fr.m4505a()) == null) {
            a.f7008a.put(c3956fr.m4505a(), new C3968gc(c3956fr));
        }
        return a.f7008a.get(c3956fr.m4505a());
    }

    public C3968gc(C3956fr c3956fr) {
        this.f6991b = c3956fr;
    }

    /* JADX INFO: renamed from: a */
    public final void m4661a(Context context) {
        this.f6990a = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public final void m4664a(boolean z, boolean z2, boolean z3, boolean z4, List<String> list) {
        this.f6992c = z;
        this.f6993d = z2;
        this.f6994e = z3;
        this.f6995f = z4;
        this.f6996g = list;
        m4671d();
        m4674f();
    }

    /* JADX INFO: renamed from: a */
    public final void m4663a(boolean z) {
        if (m4667b()) {
            m4666b(z);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m4662a(C3967gb c3967gb) {
        if (m4667b() && this.f6992c && C3967gb.m4643a(c3967gb) && c3967gb != null) {
            List<String> list = this.f6996g;
            if (list != null && list.size() != 0) {
                for (int i = 0; i < this.f6996g.size(); i++) {
                    if (!TextUtils.isEmpty(this.f6996g.get(i)) && c3967gb.m4647b().contains(this.f6996g.get(i))) {
                        return;
                    }
                }
            }
            if (this.f6994e || c3967gb.m4646a() != C3967gb.f6984a) {
                C3970ge c3970geM4665b = m4665b(c3967gb.m4646a());
                if (c3970geM4665b.m4685a(c3967gb.m4647b())) {
                    String strM4642a = C3967gb.m4642a(c3970geM4665b.m4683a());
                    if (this.f6990a == null || TextUtils.isEmpty(strM4642a) || "[]".equals(strM4642a)) {
                        return;
                    }
                    C3988gw.m4799a(this.f6990a, this.f6991b, c3967gb.m4648c(), m4669c(c3967gb.m4646a()), strM4642a);
                    m4666b(false);
                    c3970geM4665b.m4686b();
                }
                c3970geM4665b.m4684a(c3967gb);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m4659a() {
        if (m4667b()) {
            m4660a(C3967gb.f6985b);
            m4660a(C3967gb.f6984a);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m4660a(int i) {
        Context context;
        C3970ge c3970geM4665b = m4665b(i);
        String strM4642a = C3967gb.m4642a(c3970geM4665b.m4683a());
        if (TextUtils.isEmpty(strM4642a) || "[]".equals(strM4642a) || (context = this.f6990a) == null) {
            return;
        }
        C3988gw.m4799a(context, this.f6991b, C3967gb.m4641a(i), m4669c(i), strM4642a);
        c3970geM4665b.m4686b();
    }

    /* JADX INFO: renamed from: b */
    public final boolean m4667b() {
        return this.f6990a != null;
    }

    /* JADX INFO: renamed from: b */
    public final C3970ge m4665b(int i) {
        if (i == C3967gb.f6985b) {
            return this.f6998i;
        }
        return this.f6997h;
    }

    /* JADX INFO: renamed from: b */
    public final void m4666b(boolean z) {
        m4670c(z);
        m4672d(z);
    }

    /* JADX INFO: renamed from: c */
    public final void m4670c(boolean z) {
        C4023id c4023idM4669c = m4669c(C3967gb.f6985b);
        if (z) {
            ((C3969gd) c4023idM4669c.f7392f).m4680a(z);
        }
        Context context = this.f6990a;
        if (context == null) {
            return;
        }
        C3988gw.m4800a(context, c4023idM4669c, this.f6999j);
    }

    /* JADX INFO: renamed from: d */
    public final void m4672d(boolean z) {
        C4023id c4023idM4669c = m4669c(C3967gb.f6984a);
        if (z) {
            ((C3969gd) c4023idM4669c.f7392f).m4680a(z);
        }
        Context context = this.f6990a;
        if (context == null) {
            return;
        }
        C3988gw.m4800a(context, c4023idM4669c, this.f7000k);
    }

    /* JADX INFO: renamed from: c */
    public final C4023id m4669c(int i) {
        if (i == C3967gb.f6985b) {
            if (this.f7003n == null) {
                this.f7003n = m4668c();
            }
            return this.f7003n;
        }
        if (this.f7002m == null) {
            this.f7002m = m4673e();
        }
        return this.f7002m;
    }

    /* JADX INFO: renamed from: c */
    public final C4023id m4668c() {
        C4023id c4023id = this.f7003n;
        if (c4023id != null) {
            return c4023id;
        }
        m4671d();
        return this.f7003n;
    }

    /* JADX INFO: renamed from: d */
    public final C4023id m4671d() {
        if (this.f6990a == null) {
            return null;
        }
        C4023id c4023id = new C4023id();
        this.f7003n = c4023id;
        c4023id.f7387a = m4676h();
        C4023id c4023id2 = this.f7003n;
        c4023id2.f7388b = 512000000L;
        c4023id2.f7390d = 12500;
        c4023id2.f7389c = "1";
        c4023id2.f7394h = -1;
        c4023id2.f7395i = "elkey";
        long jM4658a = m4658a("error");
        this.f7003n.f7392f = new C3969gd(true, new C4044iy(this.f6990a, this.f6993d), jM4658a, 10000000);
        C4023id c4023id3 = this.f7003n;
        c4023id3.f7393g = null;
        return c4023id3;
    }

    /* JADX INFO: renamed from: e */
    public final C4023id m4673e() {
        C4023id c4023id = this.f7002m;
        if (c4023id != null) {
            return c4023id;
        }
        m4674f();
        return this.f7002m;
    }

    /* JADX INFO: renamed from: a */
    public final long m4658a(String str) {
        try {
            String str2 = new SimpleDateFormat("yyyyMMdd").format(new Date());
            return Long.parseLong(C3971gf.m4687a(this.f6991b).m4692a(this.f6990a, "", "", str2 + str));
        } catch (Throwable unused) {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: f */
    public final C4023id m4674f() {
        if (this.f6990a == null) {
            return null;
        }
        C4023id c4023id = new C4023id();
        this.f7002m = c4023id;
        c4023id.f7387a = m4675g();
        C4023id c4023id2 = this.f7002m;
        c4023id2.f7388b = 512000000L;
        c4023id2.f7390d = 12500;
        c4023id2.f7389c = "1";
        c4023id2.f7394h = -1;
        c4023id2.f7395i = "inlkey";
        long jM4658a = m4658a(ApiConstants.ApiField.INFO);
        this.f7002m.f7392f = new C3969gd(this.f6995f, new C4044iy(this.f6990a, this.f6993d), jM4658a, 30000000);
        C4023id c4023id3 = this.f7002m;
        c4023id3.f7393g = null;
        return c4023id3;
    }

    /* JADX INFO: renamed from: g */
    public final String m4675g() {
        Context context = this.f6990a;
        if (context == null) {
            return null;
        }
        return m4652a(context, "CAF9B6B99962BF5C2264824231D7A40C", this.f6991b);
    }

    /* JADX INFO: renamed from: h */
    public final String m4676h() {
        Context context = this.f6990a;
        if (context == null) {
            return null;
        }
        return m4652a(context, "CB5E100E5A9A3E7F6D1FD97512215282", this.f6991b);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0019  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m4652a(Context context, String str, C3956fr c3956fr) {
        String strM4467b;
        if (context == null) {
            return null;
        }
        if (c3956fr != null) {
            try {
                if (!TextUtils.isEmpty(c3956fr.m4505a())) {
                    strM4467b = C3952fn.m4467b(c3956fr.m4505a());
                } else {
                    strM4467b = "a";
                }
            } catch (Throwable unused) {
                return null;
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append(context.getFilesDir().getAbsolutePath());
        String str2 = File.separator;
        sb.append(str2);
        sb.append("EBDEC84EF205FEA2DF0719DEB822869E");
        sb.append(str2);
        sb.append(str);
        sb.append(str2);
        sb.append(strM4467b);
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Handler m4650a(C3968gc c3968gc) {
        Context context = c3968gc.f6990a;
        if (context == null || context == null) {
            return null;
        }
        if (c3968gc.f7001l == null) {
            c3968gc.f7001l = new Handler(c3968gc.f6990a.getMainLooper());
        }
        return c3968gc.f7001l;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m4653a(C3968gc c3968gc, String str, String str2) {
        try {
            String str3 = new SimpleDateFormat("yyyyMMdd").format(new Date());
            C3971gf.m4687a(c3968gc.f6991b).m4693a(c3968gc.f6990a, "", "", str3 + str, str2);
        } catch (Throwable unused) {
        }
    }
}
