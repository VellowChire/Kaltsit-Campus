package com.vivo.push.p1583c;

import android.text.TextUtils;
import com.vivo.push.AbstractRunnableC24052l;
import com.vivo.push.p1582b.C23985i;

/* JADX INFO: renamed from: com.vivo.push.c.e */
/* JADX INFO: compiled from: OnBindAppReceiveTask.java */
/* JADX INFO: loaded from: classes8.dex */
final class RunnableC24016e implements Runnable {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ String f75682a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ C23985i f75683b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ C24015d f75684c;

    public RunnableC24016e(C24015d c24015d, String str, C23985i c23985i) {
        this.f75684c = c24015d;
        this.f75682a = str;
        this.f75683b = c23985i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (!TextUtils.isEmpty(this.f75682a)) {
            C24015d c24015d = this.f75684c;
            ((AbstractC24036y) c24015d).f75710b.onReceiveRegId(((AbstractRunnableC24052l) c24015d).f75759a, this.f75682a);
        }
        C24015d c24015d2 = this.f75684c;
        ((AbstractC24036y) c24015d2).f75710b.onBind(((AbstractRunnableC24052l) c24015d2).f75759a, this.f75683b.m83429h(), this.f75683b.m83408d());
    }
}
