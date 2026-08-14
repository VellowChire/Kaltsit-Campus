package com.smartdigimkt.p1383p1;

import com.smartdigimkt.p1442y4.AbstractC19253q;
import java.io.File;

/* JADX INFO: renamed from: com.smartdigimkt.p1.e */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18445e implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18448h f68194a;

    public RunnableC18445e(C18448h c18448h) {
        this.f68194a = c18448h;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String strM78357c;
        C18448h c18448h = this.f68194a;
        synchronized (c18448h.f68204c) {
            strM78357c = "";
            if (c18448h.f68203b != null) {
                try {
                    File file = new File(c18448h.f68203b, "mraid_js.txt");
                    if (file.exists() && file.canRead()) {
                        strM78357c = AbstractC19253q.m78357c(file);
                    }
                } catch (Throwable unused) {
                }
            }
        }
        c18448h.f68202a = strM78357c;
    }
}
