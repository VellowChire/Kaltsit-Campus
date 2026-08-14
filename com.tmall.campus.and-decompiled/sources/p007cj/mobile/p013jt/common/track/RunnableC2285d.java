package p007cj.mobile.p013jt.common.track;

import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.common.net.C2173e;

/* JADX INFO: renamed from: cj.mobile.jt.common.track.d */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2285d implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f3196a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2282a f3197b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C2286e f3198c;

    public RunnableC2285d(C2286e c2286e, String str, C2282a c2282a) {
        this.f3198c = c2286e;
        this.f3196a = str;
        this.f3197b = c2282a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C2286e c2286e = this.f3198c;
            String str = this.f3196a;
            C2282a c2282a = this.f3197b;
            c2286e.getClass();
            C2173e c2173e = new C2173e(C2286e.m1457a(str, c2282a), this.f3198c.f3203a);
            c2173e.m1350b(c2173e.mo1353a(true));
            if (this.f3198c.f3205c.containsKey(this.f3196a)) {
                this.f3198c.f3205c.remove(this.f3196a);
            }
        } catch (Exception unused) {
            C2286e c2286e2 = this.f3198c;
            String str2 = this.f3196a;
            C2282a c2282a2 = this.f3197b;
            c2286e2.getClass();
            int i = 0;
            while (i < 3) {
                try {
                    Thread.sleep(1000L);
                    C2173e c2173e2 = new C2173e(C2286e.m1457a(str2, c2282a2), c2286e2.f3203a);
                    c2173e2.m1350b(c2173e2.mo1353a(true));
                    c2286e2.f3205c.remove(str2);
                    C2168a.m1335a("Retry success for: " + str2);
                    return;
                } catch (Exception unused2) {
                    i++;
                    C2168a.m1338b("Retry " + i + " failed for: " + str2);
                }
            }
            c2286e2.f3205c.put(str2, c2282a2);
        }
    }
}
