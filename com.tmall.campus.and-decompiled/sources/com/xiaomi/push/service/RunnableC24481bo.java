package com.xiaomi.push.service;

import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.service.C24480bn;
import java.util.Iterator;

/* JADX INFO: renamed from: com.xiaomi.push.service.bo */
/* JADX INFO: loaded from: classes8.dex */
public class RunnableC24481bo implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24480bn f78056a;

    public RunnableC24481bo(C24480bn c24480bn) {
        this.f78056a = c24480bn;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            Iterator it = this.f78056a.f78052a.values().iterator();
            while (it.hasNext()) {
                ((C24480bn.a) it.next()).run();
            }
        } catch (Exception e) {
            AbstractC24090b.m83710a("Sync job exception :" + e.getMessage());
        }
        this.f78056a.f78053a = false;
    }
}
