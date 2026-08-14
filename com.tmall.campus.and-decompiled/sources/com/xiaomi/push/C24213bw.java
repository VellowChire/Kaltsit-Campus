package com.xiaomi.push;

import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24173aj;

/* JADX INFO: renamed from: com.xiaomi.push.bw */
/* JADX INFO: loaded from: classes8.dex */
public class C24213bw extends C24173aj.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24212bv f76184a;

    public C24213bw(C24212bv c24212bv) {
        this.f76184a = c24212bv;
    }

    @Override // com.xiaomi.push.C24173aj.a
    /* JADX INFO: renamed from: a */
    public String mo83747a() {
        return "10052";
    }

    @Override // java.lang.Runnable
    public void run() {
        AbstractC24090b.m83717c("exec== mUploadJob");
        C24212bv.m84223a(this.f76184a);
    }
}
