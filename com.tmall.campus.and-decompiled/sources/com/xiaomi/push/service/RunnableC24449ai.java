package com.xiaomi.push.service;

import com.xiaomi.push.C24344gz;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.xiaomi.push.service.ai */
/* JADX INFO: loaded from: classes8.dex */
public final class RunnableC24449ai implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ List f77904a;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f77905a;

    public RunnableC24449ai(List list, boolean z) {
        this.f77904a = list;
        this.f77905a = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zM86022b = C24448ah.m86022b("www.baidu.com:80");
        Iterator it = this.f77904a.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            zM86022b = zM86022b || C24448ah.m86022b((String) it.next());
            if (zM86022b && !this.f77905a) {
                break;
            }
        }
        C24344gz.m85101a(zM86022b ? 1 : 2);
    }
}
