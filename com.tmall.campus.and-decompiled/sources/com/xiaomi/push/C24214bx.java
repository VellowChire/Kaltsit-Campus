package com.xiaomi.push;

import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24173aj;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.xiaomi.push.bx */
/* JADX INFO: loaded from: classes8.dex */
public class C24214bx extends C24173aj.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24212bv f76185a;

    public C24214bx(C24212bv c24212bv) {
        this.f76185a = c24212bv;
    }

    @Override // com.xiaomi.push.C24173aj.a
    /* JADX INFO: renamed from: a */
    public String mo83747a() {
        return "10054";
    }

    @Override // java.lang.Runnable
    public void run() {
        AbstractC24090b.m83717c("exec== DbSizeControlJob");
        C24224ch.m84294a(this.f76185a.f76174a).m84298a(new RunnableC24218ca(this.f76185a.m84234c(), new WeakReference(this.f76185a.f76174a)));
        this.f76185a.m84233b("check_time");
    }
}
