package p007cj.mobile.p013jt.common.oaid.helper;

import android.content.Context;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.helper.q */
/* JADX INFO: loaded from: classes.dex */
public final class C2206q {

    /* JADX INFO: renamed from: a */
    public final Context f3114a;

    /* JADX INFO: renamed from: b */
    public final LinkedBlockingQueue f3115b = new LinkedBlockingQueue(1);

    /* JADX INFO: renamed from: c */
    public volatile boolean f3116c = false;

    /* JADX INFO: renamed from: d */
    public final ServiceConnectionC2205p f3117d = new ServiceConnectionC2205p(this);

    public C2206q(Context context) {
        this.f3114a = context;
    }

    /* JADX INFO: renamed from: a */
    public final void m1392a() {
        Context context;
        if (!this.f3116c || (context = this.f3114a) == null) {
            return;
        }
        try {
            context.unbindService(this.f3117d);
            this.f3116c = false;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
