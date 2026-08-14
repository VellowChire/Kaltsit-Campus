package com.huawei.hmf.tasks.p846a;

import com.huawei.hmf.tasks.CancellationToken;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.huawei.hmf.tasks.a.c */
/* JADX INFO: loaded from: classes4.dex */
public final class C12468c extends CancellationToken {

    /* JADX INFO: renamed from: a */
    public final List<Runnable> f52852a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public final Object f52853b = new Object();

    /* JADX INFO: renamed from: c */
    public boolean f52854c = false;

    @Override // com.huawei.hmf.tasks.CancellationToken
    public final boolean isCancellationRequested() {
        return this.f52854c;
    }

    @Override // com.huawei.hmf.tasks.CancellationToken
    public final CancellationToken register(Runnable runnable) {
        synchronized (this.f52853b) {
            try {
                if (this.f52854c) {
                    runnable.run();
                } else {
                    this.f52852a.add(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this;
    }
}
