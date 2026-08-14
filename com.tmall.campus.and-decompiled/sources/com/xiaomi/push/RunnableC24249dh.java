package com.xiaomi.push;

import android.util.Log;
import android.util.Pair;
import java.util.Date;

/* JADX INFO: renamed from: com.xiaomi.push.dh */
/* JADX INFO: loaded from: classes8.dex */
public class RunnableC24249dh implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24248dg f76314a;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f76315a;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Throwable f76316a;

    public RunnableC24249dh(C24248dg c24248dg, String str, Throwable th) {
        this.f76314a = c24248dg;
        this.f76315a = str;
        this.f76316a = th;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        C24248dg.f76309a.add(new Pair(String.format("%1$s %2$s %3$s ", C24248dg.f76308a.format(new Date()), this.f76314a.f76312b, this.f76315a), this.f76316a));
        if (C24248dg.f76309a.size() > 20000) {
            int size = C24248dg.f76309a.size() - 19950;
            for (int i = 0; i < size; i++) {
                try {
                    if (C24248dg.f76309a.size() > 0) {
                        C24248dg.f76309a.remove(0);
                    }
                } catch (IndexOutOfBoundsException unused) {
                }
            }
            C24248dg.f76309a.add(new Pair(String.format("%1$s %2$s %3$s ", C24248dg.f76308a.format(new Date()), this.f76314a.f76312b, "flush " + size + " lines logs."), null));
        }
        try {
            if (C24165ab.m84014d()) {
                this.f76314a.m84428a();
            } else {
                Log.w(this.f76314a.f76312b, "SDCard is unavailable.");
            }
        } catch (Exception e) {
            Log.e(this.f76314a.f76312b, "", e);
        }
    }
}
