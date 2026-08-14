package com.xiaomi.mipush.sdk;

import com.xiaomi.mipush.sdk.MiTinyDataClient;

/* JADX INFO: renamed from: com.xiaomi.mipush.sdk.aa */
/* JADX INFO: loaded from: classes8.dex */
public class RunnableC24117aa implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MiTinyDataClient.C24114a.a f75929a;

    public RunnableC24117aa(MiTinyDataClient.C24114a.a aVar) {
        this.f75929a = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f75929a.f75920a.size() != 0) {
            this.f75929a.m83802b();
        } else if (this.f75929a.f75921a != null) {
            this.f75929a.f75921a.cancel(false);
            this.f75929a.f75921a = null;
        }
    }
}
