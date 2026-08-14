package com.smartdigimkt.p1327g;

import com.smartdigimkt.p1321f.RunnableC17832n;
import com.smartdigimkt.p1343i3.C18076e;
import com.smartdigimkt.p1345j.AbstractC18089c;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.smartdigimkt.g.g */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17881g implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Runnable f66103a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C17889o f66104b;

    public RunnableC17881g(C17889o c17889o, RunnableC17832n runnableC17832n) {
        this.f66104b = c17889o;
        this.f66103a = runnableC17832n;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            ArrayList arrayListM76969d = this.f66104b.f66122b.m76969d();
            if (arrayListM76969d.size() == 0) {
                Runnable runnable = this.f66103a;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            }
            arrayListM76969d.size();
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < arrayListM76969d.size(); i++) {
                C18076e c18076e = (C18076e) arrayListM76969d.get(i);
                String str = c18076e.f66984w;
                File file = new File(str);
                if (file.exists()) {
                    arrayList.add(file);
                }
                int i2 = c18076e.f66985x;
                for (int i3 = 0; i3 < i2; i3++) {
                    if (new File(AbstractC18089c.m77177a(i3, str)).exists()) {
                        arrayList.add(file);
                    }
                }
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                File file2 = (File) arrayList.get(i4);
                file2.getName();
                file2.delete();
            }
            this.f66104b.f66122b.m76968c();
            Runnable runnable2 = this.f66103a;
            if (runnable2 != null) {
                runnable2.run();
            }
        } catch (Throwable th) {
            th.getMessage();
            Runnable runnable3 = this.f66103a;
            if (runnable3 != null) {
                runnable3.run();
            }
        }
    }
}
