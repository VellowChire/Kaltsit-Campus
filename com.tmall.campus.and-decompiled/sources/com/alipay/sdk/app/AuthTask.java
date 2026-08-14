package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p067j.C3712a;
import com.alipay.sdk.p048m.p067j.C3713b;
import com.alipay.sdk.p048m.p067j.EnumC3714c;
import com.alipay.sdk.p048m.p069k.C3718a;
import com.alipay.sdk.p048m.p069k.C3719b;
import com.alipay.sdk.p048m.p071l.C3723c;
import com.alipay.sdk.p048m.p073m.C3731a;
import com.alipay.sdk.p048m.p081q.C3759a;
import com.alipay.sdk.p048m.p083r.C3767b;
import com.alipay.sdk.p048m.p083r.EnumC3766a;
import com.alipay.sdk.p048m.p085s.C3770a;
import com.alipay.sdk.p048m.p085s.C3771b;
import com.alipay.sdk.p048m.p087u.C3777e;
import com.alipay.sdk.p048m.p087u.C3780h;
import com.alipay.sdk.p048m.p087u.C3784l;
import com.alipay.sdk.p048m.p087u.C3786n;
import com.alipay.sdk.p048m.p090x.C3790a;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class AuthTask {

    /* JADX INFO: renamed from: c */
    public static final Object f4847c = C3780h.class;

    /* JADX INFO: renamed from: a */
    public Activity f4848a;

    /* JADX INFO: renamed from: b */
    public C3790a f4849b;

    /* JADX INFO: renamed from: com.alipay.sdk.app.AuthTask$a */
    public class C3633a implements C3780h.f {
        public C3633a() {
        }

        @Override // com.alipay.sdk.p048m.p087u.C3780h.f
        /* JADX INFO: renamed from: a */
        public void mo2359a() {
            AuthTask.this.m2354a();
        }

        @Override // com.alipay.sdk.p048m.p087u.C3780h.f
        /* JADX INFO: renamed from: b */
        public void mo2360b() {
        }
    }

    public AuthTask(Activity activity) {
        this.f4848a = activity;
        C3771b.m2902d().m2905a(this.f4848a);
        this.f4849b = new C3790a(activity, C3790a.f5657k);
    }

    /* JADX INFO: renamed from: b */
    private C3780h.f m2356b() {
        return new C3633a();
    }

    /* JADX INFO: renamed from: c */
    private void m2358c() {
        C3790a c3790a = this.f4849b;
        if (c3790a != null) {
            c3790a.m3077d();
        }
    }

    public synchronized String auth(String str, boolean z) {
        return innerAuth(new C3770a(this.f4848a, str, "auth"), str, z);
    }

    public synchronized Map<String, String> authV2(String str, boolean z) {
        C3770a c3770a;
        c3770a = new C3770a(this.f4848a, str, "authV2");
        return C3784l.m2991a(c3770a, innerAuth(c3770a, str, z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00c5 A[Catch: all -> 0x0007, PHI: r9
  0x00c5: PHI (r9v11 java.lang.String) = (r9v2 java.lang.String), (r9v13 java.lang.String) binds: [B:18:0x00c3, B:11:0x006f] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0007, blocks: (B:4:0x0003, B:7:0x000a, B:10:0x0024, B:20:0x00ce, B:19:0x00c5, B:23:0x00da, B:25:0x0127, B:26:0x0130, B:27:0x013a, B:17:0x0078, B:9:0x001e, B:16:0x0075), top: B:32:0x0003, inners: #0 }] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v5, types: [android.app.Activity, android.content.Context] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized String innerAuth(C3770a c3770a, String str, boolean z) {
        String strM2575a;
        if (z) {
            try {
                m2358c();
            } catch (Throwable th) {
                throw th;
            }
        }
        C3771b.m2902d().m2905a(this.f4848a);
        strM2575a = C3713b.m2575a();
        C3712a.m2573a("");
        int i = 1;
        i = 1;
        boolean z2 = 0;
        z2 = 0;
        try {
            try {
                strM2575a = m2352a(this.f4848a, str, c3770a);
                C3718a.m2601a(c3770a, C3719b.f5131l, C3719b.f5114V, "" + SystemClock.elapsedRealtime());
                C3718a.m2601a(c3770a, C3719b.f5131l, C3719b.f5115W, C3784l.m2989a(strM2575a, C3784l.f5616a) + "|" + C3784l.m2989a(strM2575a, C3784l.f5617b));
            } catch (Throwable th2) {
                C3718a.m2601a(c3770a, C3719b.f5131l, C3719b.f5114V, "" + SystemClock.elapsedRealtime());
                C3718a.m2601a(c3770a, C3719b.f5131l, C3719b.f5115W, C3784l.m2989a(strM2575a, C3784l.f5616a) + "|" + C3784l.m2989a(strM2575a, C3784l.f5617b));
                if (!C3731a.m2683z().m2702p()) {
                    C3731a.m2683z().m2685a(c3770a, this.f4848a, z2, i);
                }
                m2354a();
                C3718a.m2605b(this.f4848a, c3770a, str, c3770a.f5528d);
                throw th2;
            }
        } catch (Exception e) {
            C3777e.m2955a(e);
            C3718a.m2601a(c3770a, C3719b.f5131l, C3719b.f5114V, "" + SystemClock.elapsedRealtime());
            C3718a.m2601a(c3770a, C3719b.f5131l, C3719b.f5115W, C3784l.m2989a(strM2575a, C3784l.f5616a) + "|" + C3784l.m2989a(strM2575a, C3784l.f5617b));
            if (!C3731a.m2683z().m2702p()) {
            }
        }
        if (!C3731a.m2683z().m2702p()) {
            C3731a.m2683z().m2685a(c3770a, this.f4848a, false, 1);
        }
        m2354a();
        i = this.f4848a;
        z2 = c3770a.f5528d;
        C3718a.m2605b((Context) i, c3770a, str, (String) z2);
        return strM2575a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m2354a() {
        C3790a c3790a = this.f4849b;
        if (c3790a != null) {
            c3790a.m3072a();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0070  */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String m2357b(Activity activity, String str, C3770a c3770a) {
        List<C3767b> listM2854a;
        int i;
        m2358c();
        EnumC3714c enumC3714cM2583b = null;
        try {
            try {
                listM2854a = C3767b.m2854a(new C3759a().mo2814a(c3770a, activity, str).m2798c().optJSONObject(C3723c.f5224c).optJSONObject(C3723c.f5225d));
                m2354a();
            } catch (Throwable th) {
                m2354a();
                throw th;
            }
        } catch (IOException e) {
            enumC3714cM2583b = EnumC3714c.m2583b(EnumC3714c.NETWORK_ERROR.m2587b());
            C3718a.m2604a(c3770a, "net", e);
            m2354a();
        } catch (Throwable th2) {
            C3718a.m2602a(c3770a, C3719b.f5131l, C3719b.f5093C, th2);
            m2354a();
        }
        for (i = 0; i < listM2854a.size(); i++) {
            if (listM2854a.get(i).m2858a() == EnumC3766a.WapPay) {
                String strM2353a = m2353a(c3770a, listM2854a.get(i));
                m2354a();
                return strM2353a;
            }
            if (enumC3714cM2583b == null) {
                enumC3714cM2583b = EnumC3714c.m2583b(EnumC3714c.FAILED.m2587b());
            }
            return C3713b.m2576a(enumC3714cM2583b.m2587b(), enumC3714cM2583b.m2584a(), "");
        }
        m2354a();
        if (enumC3714cM2583b == null) {
        }
        return C3713b.m2576a(enumC3714cM2583b.m2587b(), enumC3714cM2583b.m2584a(), "");
    }

    /* JADX INFO: renamed from: a */
    private String m2352a(Activity activity, String str, C3770a c3770a) {
        String strM2888a = c3770a.m2888a(str);
        List<C3731a.b> listM2696j = C3731a.m2683z().m2696j();
        if (!C3731a.m2683z().f5315g || listM2696j == null) {
            listM2696j = C3712a.f5053d;
        }
        if (C3786n.m3019a(c3770a, (Context) this.f4848a, listM2696j, true)) {
            C3780h c3780h = new C3780h(activity, c3770a, m2356b());
            String strM2976a = c3780h.m2976a(strM2888a, false);
            c3780h.m2977a();
            if (!TextUtils.equals(strM2976a, "failed") && !TextUtils.equals(strM2976a, C3780h.f5587j)) {
                return TextUtils.isEmpty(strM2976a) ? C3713b.m2575a() : strM2976a;
            }
            C3718a.m2600a(c3770a, C3719b.f5131l, C3719b.f5127i0);
            return m2357b(activity, strM2888a, c3770a);
        }
        C3718a.m2600a(c3770a, C3719b.f5131l, C3719b.f5128j0);
        return m2357b(activity, strM2888a, c3770a);
    }

    /* JADX INFO: renamed from: a */
    private String m2353a(C3770a c3770a, C3767b c3767b) {
        String[] strArrM2860c = c3767b.m2860c();
        Bundle bundle = new Bundle();
        bundle.putString("url", strArrM2860c[0]);
        Intent intent = new Intent(this.f4848a, (Class<?>) H5AuthActivity.class);
        intent.putExtras(bundle);
        C3770a.a.m2900a(c3770a, intent);
        this.f4848a.startActivity(intent);
        Object obj = f4847c;
        synchronized (obj) {
            try {
                obj.wait();
            } catch (InterruptedException unused) {
                return C3713b.m2575a();
            }
        }
        String strM2581d = C3713b.m2581d();
        return TextUtils.isEmpty(strM2581d) ? C3713b.m2575a() : strM2581d;
    }
}
