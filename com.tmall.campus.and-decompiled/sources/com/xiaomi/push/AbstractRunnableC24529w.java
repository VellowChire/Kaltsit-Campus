package com.xiaomi.push;

import android.content.Context;
import java.io.File;
import java.io.IOException;

/* JADX INFO: renamed from: com.xiaomi.push.w */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractRunnableC24529w implements Runnable {

    /* JADX INFO: renamed from: a */
    public Context f78173a;

    /* JADX INFO: renamed from: a */
    public File f78174a;

    /* JADX INFO: renamed from: a */
    public Runnable f78175a;

    public AbstractRunnableC24529w(Context context, File file) {
        this.f78173a = context;
        this.f78174a = file;
    }

    public /* synthetic */ AbstractRunnableC24529w(Context context, File file, C24530x c24530x) {
        this(context, file);
    }

    /* JADX INFO: renamed from: a */
    public static void m86365a(Context context, File file, Runnable runnable) {
        new C24530x(context, file, runnable).run();
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo86366a(Context context);

    @Override // java.lang.Runnable
    public final void run() {
        C24528v c24528vM86363a = null;
        try {
            try {
                if (this.f78174a == null) {
                    this.f78174a = new File(this.f78173a.getFilesDir(), "default_locker");
                }
                c24528vM86363a = C24528v.m86363a(this.f78173a, this.f78174a);
                Runnable runnable = this.f78175a;
                if (runnable != null) {
                    runnable.run();
                }
                mo86366a(this.f78173a);
                if (c24528vM86363a == null) {
                    return;
                }
            } catch (IOException e) {
                e.printStackTrace();
                if (c24528vM86363a == null) {
                    return;
                }
            }
            c24528vM86363a.m86364a();
        } catch (Throwable th) {
            if (c24528vM86363a != null) {
                c24528vM86363a.m86364a();
            }
            throw th;
        }
    }
}
