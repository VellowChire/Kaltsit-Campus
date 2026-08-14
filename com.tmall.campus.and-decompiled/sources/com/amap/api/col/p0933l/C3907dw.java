package com.amap.api.col.p0933l;

import com.amap.api.col.p0933l.ThreadFactoryC4045iz;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: renamed from: com.amap.api.col.3l.dw */
/* JADX INFO: compiled from: ThreadUtilPoolFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3907dw {
    /* JADX INFO: renamed from: a */
    public static C4047ja m3922a(String str) {
        return C4047ja.m5150a(new ThreadFactoryC4045iz.a().m5137a(str).m5139b());
    }

    /* JADX INFO: renamed from: a */
    public static C4047ja m3921a(int i, BlockingQueue<Runnable> blockingQueue, String str) {
        return C4047ja.m5150a(new ThreadFactoryC4045iz.a().m5135a().m5136a(i).m5138a(blockingQueue).m5137a(str).m5139b());
    }
}
