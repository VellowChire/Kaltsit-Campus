package com.smartdigimkt.p1419v;

import com.smartdigimkt.p1396r1.C18692p;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.smartdigimkt.v.a */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC19047a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f70242a = "1";

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C18692p f70243b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C19053d f70244c;

    public RunnableC19047a(C19053d c19053d, C18692p c18692p) {
        this.f70244c = c19053d;
        this.f70243b = c18692p;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f70244c) {
            try {
                List arrayList = (List) this.f70244c.f70253a.get(this.f70242a);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    this.f70244c.f70253a.put(this.f70242a, arrayList);
                }
                arrayList.add(this.f70243b);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
