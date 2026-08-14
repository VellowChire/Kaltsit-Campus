package com.smartdigimkt.p1383p1;

import com.smartdigimkt.p1442y4.AbstractC19253q;
import java.io.File;

/* JADX INFO: renamed from: com.smartdigimkt.p1.l */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18452l implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f68212a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f68213b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C18453m f68214c;

    public RunnableC18452l(C18453m c18453m, String str, String str2) {
        this.f68214c = c18453m;
        this.f68212a = str;
        this.f68213b = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f68214c.f68226k) {
            try {
                if (!this.f68214c.f68223h.exists()) {
                    this.f68214c.f68223h.mkdirs();
                }
                File file = new File(this.f68214c.f68223h, this.f68212a);
                if (file.exists()) {
                    file.delete();
                }
                AbstractC19253q.m78354a(this.f68213b.getBytes(), file);
            } catch (Throwable unused) {
            }
        }
    }
}
