package com.amap.api.col.p0933l;

import com.amap.api.col.p0933l.AbstractC4020ia;

/* JADX INFO: renamed from: com.amap.api.col.3l.hv */
/* JADX INFO: compiled from: DownloadManager.java */
/* JADX INFO: loaded from: classes2.dex */
public class C4014hv {

    /* JADX INFO: renamed from: a */
    public C4016hx f7258a;

    /* JADX INFO: renamed from: b */
    public AbstractC4020ia f7259b;

    /* JADX INFO: renamed from: c */
    public long f7260c;

    /* JADX INFO: renamed from: d */
    public long f7261d;

    /* JADX INFO: renamed from: com.amap.api.col.3l.hv$a */
    /* JADX INFO: compiled from: DownloadManager.java */
    public interface a {
        void onDownload(byte[] bArr, long j);

        void onException(Throwable th);

        void onFinish();

        void onStop();
    }

    public C4014hv(AbstractC4020ia abstractC4020ia) {
        this(abstractC4020ia, (byte) 0);
    }

    public C4014hv(AbstractC4020ia abstractC4020ia, byte b) {
        this(abstractC4020ia, 0L, -1L, false);
    }

    public C4014hv(AbstractC4020ia abstractC4020ia, long j, long j2, boolean z) {
        this.f7259b = abstractC4020ia;
        this.f7260c = j;
        this.f7261d = j2;
        abstractC4020ia.setHttpProtocol(z ? AbstractC4020ia.c.HTTPS : AbstractC4020ia.c.HTTP);
        this.f7259b.setDegradeAbility(AbstractC4020ia.a.SINGLE);
    }

    /* JADX INFO: renamed from: a */
    public final void m4983a(a aVar) {
        try {
            C4016hx c4016hx = new C4016hx();
            this.f7258a = c4016hx;
            c4016hx.m5023b(this.f7261d);
            this.f7258a.m5017a(this.f7260c);
            C4012ht.m4964a();
            if (C4012ht.m4969b(this.f7259b)) {
                this.f7259b.setDegradeType(AbstractC4020ia.b.NEVER_GRADE);
                this.f7258a.m5018a(this.f7259b, aVar);
            } else {
                this.f7259b.setDegradeType(AbstractC4020ia.b.DEGRADE_ONLY);
                this.f7258a.m5018a(this.f7259b, aVar);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m4982a() {
        C4016hx c4016hx = this.f7258a;
        if (c4016hx != null) {
            c4016hx.m5016a();
        }
    }
}
