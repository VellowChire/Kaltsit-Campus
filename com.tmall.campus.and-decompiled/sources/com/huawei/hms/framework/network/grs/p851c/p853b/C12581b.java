package com.huawei.hms.framework.network.grs.p851c.p853b;

import android.os.SystemClock;
import com.huawei.hms.framework.network.grs.p851c.C12587f;
import java.util.concurrent.Future;

/* JADX INFO: renamed from: com.huawei.hms.framework.network.grs.c.b.b */
/* JADX INFO: loaded from: classes5.dex */
public class C12581b {

    /* JADX INFO: renamed from: a */
    private Future<C12587f> f53172a;

    /* JADX INFO: renamed from: b */
    private long f53173b = SystemClock.elapsedRealtime();

    public C12581b(Future<C12587f> future) {
        this.f53172a = future;
    }

    /* JADX INFO: renamed from: a */
    public Future<C12587f> m56541a() {
        return this.f53172a;
    }

    /* JADX INFO: renamed from: b */
    public boolean m56542b() {
        return SystemClock.elapsedRealtime() - this.f53173b <= 300000;
    }
}
