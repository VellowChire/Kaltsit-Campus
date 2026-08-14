package p007cj.mobile.p013jt.common.oaid.helper;

import android.content.Context;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.helper.b */
/* JADX INFO: loaded from: classes.dex */
public final class C2191b {

    /* JADX INFO: renamed from: a */
    public final Context f3086a;

    /* JADX INFO: renamed from: b */
    public final LinkedBlockingQueue f3087b = new LinkedBlockingQueue(1);

    /* JADX INFO: renamed from: c */
    public final ServiceConnectionC2190a f3088c = new ServiceConnectionC2190a(this);

    public C2191b(Context context) {
        this.f3086a = context;
    }
}
