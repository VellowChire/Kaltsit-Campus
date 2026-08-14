package p007cj.mobile.p013jt.common.utils;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.os.Environment;
import android.view.View;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import p007cj.mobile.p013jt.common.cryptor.C2149e;

/* JADX INFO: renamed from: cj.mobile.jt.common.utils.j0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2324j0 {

    /* JADX INFO: renamed from: d */
    public static volatile C2324j0 f3286d;

    /* JADX INFO: renamed from: e */
    public static Context f3287e;

    /* JADX INFO: renamed from: a */
    public final C2297a0 f3288a;

    /* JADX INFO: renamed from: b */
    public final ConcurrentHashMap f3289b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c */
    public File f3290c;

    public C2324j0(Context context) {
        f3287e = C2317h.m1491a(context);
        this.f3288a = new C2297a0(((int) (Runtime.getRuntime().maxMemory() / 1024)) / 8);
        m1517b();
    }

    /* JADX INFO: renamed from: a */
    public static C2324j0 m1511a() {
        if (f3286d != null) {
            return f3286d;
        }
        throw new IllegalStateException("ImageLoader Must call init() first");
    }

    /* JADX INFO: renamed from: b */
    public final File m1517b() {
        File file = this.f3290c;
        if (file != null && file.isDirectory() && this.f3290c.exists()) {
            return this.f3290c;
        }
        File file2 = Environment.getExternalStorageState().equals("mounted") ? new File(f3287e.getExternalCacheDir(), "jt_img_cache") : new File(f3287e.getCacheDir(), "jt_img_cache");
        if (!file2.exists()) {
            file2.mkdirs();
        }
        this.f3290c = file2;
        return file2;
    }

    /* JADX INFO: renamed from: a */
    public static void m1512a(Context context) {
        if (context != null) {
            if (f3286d == null) {
                synchronized (C2324j0.class) {
                    try {
                        if (f3286d == null) {
                            f3286d = new C2324j0(context);
                        }
                    } finally {
                    }
                }
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Context cannot be null");
    }

    /* JADX INFO: renamed from: a */
    public final boolean m1516a(String str) {
        if (C2310e1.m1476a(str)) {
            return false;
        }
        String strM1317a = C2149e.m1317a(str);
        Bitmap bitmap = (Bitmap) this.f3288a.get(strM1317a);
        if (bitmap != null && !bitmap.isRecycled()) {
            return true;
        }
        File file = new File(m1517b(), strM1317a);
        return file.exists() && file.length() > 0;
    }

    /* JADX INFO: renamed from: a */
    public final void m1515a(String str, InterfaceC2315g0 interfaceC2315g0) {
        if (C2310e1.m1476a(str)) {
            m1513a(new IllegalArgumentException("URL cannot be empty"), interfaceC2315g0);
            return;
        }
        Bitmap bitmap = (Bitmap) this.f3288a.get(C2149e.m1317a(str));
        if (bitmap != null && !bitmap.isRecycled()) {
            C2358y.f3345a.post(new RunnableC2303c0(bitmap, interfaceC2315g0));
        } else {
            RunnableC2321i0 runnableC2321i0 = new RunnableC2321i0(this, str, interfaceC2315g0);
            int i = C2340p.f3319b;
            AbstractC2338o.f3314a.f3322a.execute(runnableC2321i0);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m1514a(String str, View view, InterfaceC2315g0 interfaceC2315g0) {
        Activity activity;
        if (C2310e1.m1476a(str)) {
            m1513a(new IllegalArgumentException("URL cannot be empty"), interfaceC2315g0);
            return;
        }
        if (view == null) {
            m1513a(new IllegalArgumentException("ImageView cannot be null"), interfaceC2315g0);
            return;
        }
        Bitmap bitmap = (Bitmap) this.f3288a.get(C2149e.m1317a(str));
        if (bitmap != null && !bitmap.isRecycled()) {
            C2358y.f3345a.post(new RunnableC2303c0(bitmap, interfaceC2315g0));
            return;
        }
        RunnableC2321i0 runnableC2321i0 = new RunnableC2321i0(this, str, new WeakReference(view), interfaceC2315g0);
        Context context = view.getContext();
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                activity = null;
                break;
            } else {
                if (context instanceof Activity) {
                    activity = (Activity) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
        }
        if (activity != null && !activity.isFinishing()) {
            synchronized (this.f3289b) {
                try {
                    List arrayList = (List) this.f3289b.get(activity);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(new WeakReference(runnableC2321i0));
                    this.f3289b.put(activity, arrayList);
                } finally {
                }
            }
        }
        int i = C2340p.f3319b;
        AbstractC2338o.f3314a.f3322a.execute(runnableC2321i0);
    }

    /* JADX INFO: renamed from: a */
    public static void m1513a(Exception exc, InterfaceC2315g0 interfaceC2315g0) {
        C2358y.f3345a.post(new RunnableC2312f0(interfaceC2315g0, exc));
    }
}
