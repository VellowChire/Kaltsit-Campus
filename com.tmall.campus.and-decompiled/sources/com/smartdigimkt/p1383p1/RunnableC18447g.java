package com.smartdigimkt.p1383p1;

import com.smartdigimkt.p1442y4.AbstractC19253q;
import java.io.File;

/* JADX INFO: renamed from: com.smartdigimkt.p1.g */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18447g implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f68198a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C18448h f68199b;

    public RunnableC18447g(C18448h c18448h, String str) {
        this.f68199b = c18448h;
        this.f68198a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f68199b.f68204c) {
            File file = this.f68199b.f68203b;
            if (file == null) {
                return;
            }
            try {
                if (!file.exists()) {
                    this.f68199b.f68203b.mkdirs();
                }
                File file2 = new File(this.f68199b.f68203b, "mraid_js.txt");
                if (file2.exists()) {
                    file2.delete();
                }
                AbstractC19253q.m78354a(this.f68198a.getBytes(), file2);
            } catch (Throwable unused) {
            }
        }
    }
}
