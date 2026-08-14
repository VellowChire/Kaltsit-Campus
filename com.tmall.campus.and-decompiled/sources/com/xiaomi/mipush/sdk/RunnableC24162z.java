package com.xiaomi.mipush.sdk;

import com.xiaomi.mipush.sdk.MiTinyDataClient;
import com.xiaomi.push.C24355hj;

/* JADX INFO: renamed from: com.xiaomi.mipush.sdk.z */
/* JADX INFO: loaded from: classes8.dex */
public class RunnableC24162z implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MiTinyDataClient.C24114a.a f76034a;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24355hj f76035a;

    public RunnableC24162z(MiTinyDataClient.C24114a.a aVar, C24355hj c24355hj) {
        this.f76034a = aVar;
        this.f76035a = c24355hj;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f76034a.f75920a.add(this.f76035a);
        this.f76034a.m83800a();
    }
}
