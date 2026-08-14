package com.smartdigimkt.p1294b0;

import com.smartdigimkt.p1442y4.AbstractC19253q;
import java.io.File;

/* JADX INFO: renamed from: com.smartdigimkt.b0.c */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17521c implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f65076a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C17523e f65077b;

    public RunnableC17521c(C17523e c17523e, String str) {
        this.f65077b = c17523e;
        this.f65076a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f65077b.f65083d) {
            File file = this.f65077b.f65082c;
            if (file == null) {
                return;
            }
            try {
                if (!file.exists()) {
                    this.f65077b.f65082c.mkdirs();
                }
                File file2 = new File(this.f65077b.f65082c, "tracker_mapping.txt");
                if (file2.exists()) {
                    file2.delete();
                }
                AbstractC19253q.m78354a(this.f65076a.getBytes(), file2);
            } catch (Throwable unused) {
            }
        }
    }
}
