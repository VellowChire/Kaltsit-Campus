package com.huawei.hmf.tasks;

import com.huawei.hmf.tasks.p846a.C12468c;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class CancellationTokenSource {
    private C12468c impl = new C12468c();

    public void cancel() {
        C12468c c12468c = this.impl;
        if (c12468c.f52854c) {
            return;
        }
        synchronized (c12468c.f52853b) {
            try {
                c12468c.f52854c = true;
                Iterator<Runnable> it = c12468c.f52852a.iterator();
                while (it.hasNext()) {
                    it.next().run();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public CancellationToken getToken() {
        return this.impl;
    }
}
