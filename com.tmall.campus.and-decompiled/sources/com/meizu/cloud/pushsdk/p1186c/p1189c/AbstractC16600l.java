package com.meizu.cloud.pushsdk.p1186c.p1189c;

import com.meizu.cloud.pushsdk.p1186c.p1193g.InterfaceC16611d;
import java.io.Closeable;
import java.io.InputStream;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.c.c.l */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC16600l implements Closeable {
    /* JADX INFO: renamed from: a */
    public abstract InterfaceC16611d mo72582a();

    /* JADX INFO: renamed from: b */
    public final InputStream m72682b() {
        return mo72582a().mo72728d();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        C16601m.m72689a(mo72582a());
    }
}
