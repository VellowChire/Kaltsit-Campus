package com.smartdigimkt.p1383p1;

import com.smartdigimkt.p1442y4.AbstractC19253q;
import java.io.File;

/* JADX INFO: renamed from: com.smartdigimkt.p1.c */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18443c implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f68181a = "adx_optional_res.txt";

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f68182b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C18444d f68183c;

    public RunnableC18443c(C18444d c18444d, String str) {
        this.f68183c = c18444d;
        this.f68182b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f68183c.f68190f) {
            try {
                if (!this.f68183c.f68188d.exists()) {
                    this.f68183c.f68188d.mkdirs();
                }
                File file = new File(this.f68183c.f68188d, this.f68181a);
                if (file.exists()) {
                    file.delete();
                }
                AbstractC19253q.m78354a(this.f68182b.getBytes(), file);
            } catch (Throwable unused) {
            }
        }
    }
}
