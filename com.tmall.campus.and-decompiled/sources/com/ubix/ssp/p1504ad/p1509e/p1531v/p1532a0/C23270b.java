package com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.ubix.ssp.p1504ad.p1508d.C23158b;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23312c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23330u;
import java.util.concurrent.Executors;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.b */
/* JADX INFO: loaded from: classes7.dex */
public final class C23270b {

    /* JADX INFO: renamed from: a */
    private static volatile String f72680a = "";

    /* JADX INFO: renamed from: b */
    private static Object f72681b = new Object();

    /* JADX INFO: renamed from: c */
    private static long f72682c;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.b$a */
    public static class a implements InterfaceC23271c {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ boolean f72683a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Context f72684b;

        /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.b$a$a, reason: collision with other inner class name */
        public class RunnableC26306a implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ String f72685a;

            public RunnableC26306a(String str) {
                this.f72685a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    C23330u.m80232b(a.this.f72684b, "ubix_sp_seed", "seed", Base64.encodeToString(this.f72685a.getBytes(), 10));
                    C23330u.m80227a(a.this.f72684b, "ubix_sp_seed", "seed_expired", System.currentTimeMillis() + 864000000);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }

        public a(boolean z, Context context) {
            this.f72683a = z;
            this.f72684b = context;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23271c
        /* JADX INFO: renamed from: a */
        public void mo79839a(Exception exc) {
            String strM80234d = C23330u.m80234d(this.f72684b, "ubix_sp_seed", "seed");
            if (!TextUtils.isEmpty(strM80234d)) {
                String unused = C23270b.f72680a = new String(Base64.decode(strM80234d.getBytes(), 10));
                if (C23270b.f72680a == null) {
                    String unused2 = C23270b.f72680a = "";
                    return;
                }
                return;
            }
            String strM80234d2 = C23330u.m80234d(this.f72684b, "ubix_sp_seed", "oaid");
            if (TextUtils.isEmpty(strM80234d2)) {
                String unused3 = C23270b.f72680a = "";
            } else {
                String unused4 = C23270b.f72680a = strM80234d2;
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23271c
        /* JADX INFO: renamed from: a */
        public void mo79840a(String str) {
            try {
                String unused = C23270b.f72680a = str;
                try {
                    if (C23312c.f72765d == null) {
                        C23312c.f72765d = Executors.newFixedThreadPool(1);
                    }
                    C23312c.f72765d.execute(new RunnableC26306a(str));
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            } catch (Exception unused2) {
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23271c
        /* JADX INFO: renamed from: a */
        public boolean mo79841a() {
            return this.f72683a;
        }
    }

    private C23270b() {
    }

    /* JADX INFO: renamed from: a */
    public static String m79843a(Context context) {
        try {
            if (!TextUtils.isEmpty(C23158b.f71787f)) {
                return "";
            }
            String strM80234d = C23330u.m80234d(context, "ubix_sp_seed", "android_id");
            return TextUtils.isEmpty(strM80234d) ? new String(Base64.decode(strM80234d.getBytes(), 10)) : "";
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m79844a(Context context, boolean z) {
        m79847b(context, z);
        return m79846b(context);
    }

    /* JADX INFO: renamed from: b */
    public static String m79846b(Context context) {
        String str;
        try {
            if (TextUtils.isEmpty(f72680a) || f72680a.startsWith("00000")) {
                String strM80234d = C23330u.m80234d(context, "ubix_sp_seed", "seed");
                if (TextUtils.isEmpty(strM80234d)) {
                    str = C23330u.m80234d(context, "ubix_sp_seed", "oaid");
                    if (!TextUtils.isEmpty(str)) {
                    }
                } else {
                    str = new String(Base64.decode(strM80234d.getBytes(), 10));
                }
                f72680a = str;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return f72680a;
    }

    /* JADX INFO: renamed from: b */
    public static void m79847b(Context context, boolean z) {
        synchronized (f72681b) {
            try {
                if (System.currentTimeMillis() - f72682c > C23158b.f71794m) {
                    f72682c = System.currentTimeMillis();
                    C23269a.m79838a(context, new a(z, context));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
