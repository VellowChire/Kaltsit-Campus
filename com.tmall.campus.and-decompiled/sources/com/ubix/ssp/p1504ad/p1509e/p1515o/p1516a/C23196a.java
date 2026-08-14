package com.ubix.ssp.p1504ad.p1509e.p1515o.p1516a;

import android.graphics.Bitmap;
import android.util.LruCache;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.o.a.a */
/* JADX INFO: loaded from: classes7.dex */
public class C23196a {

    /* JADX INFO: renamed from: a */
    private static C23196a f72257a;

    /* JADX INFO: renamed from: b */
    LruCache<Integer, Bitmap> f72258b;

    private C23196a() {
        this.f72258b = null;
        this.f72258b = new LruCache<>((int) (Runtime.getRuntime().maxMemory() / 40));
    }

    /* JADX INFO: renamed from: a */
    public static C23196a m79344a() {
        C23196a c23196a = f72257a;
        if (c23196a != null) {
            return c23196a;
        }
        C23196a c23196a2 = new C23196a();
        f72257a = c23196a2;
        return c23196a2;
    }

    /* JADX INFO: renamed from: a */
    public Bitmap m79345a(int i) {
        return this.f72258b.get(Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: a */
    public void m79346a(int i, Bitmap bitmap) {
        this.f72258b.put(Integer.valueOf(i), bitmap);
    }

    /* JADX INFO: renamed from: a */
    public void m79347a(Bitmap bitmap) {
        this.f72258b.put(Integer.valueOf(bitmap.hashCode()), bitmap);
    }
}
