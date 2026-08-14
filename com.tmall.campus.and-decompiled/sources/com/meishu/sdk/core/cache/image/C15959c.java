package com.meishu.sdk.core.cache.image;

import android.graphics.Bitmap;
import com.meishu.sdk.core.cache.InterfaceC15956d;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.meishu.sdk.core.cache.image.c */
/* JADX INFO: compiled from: ImageDownloadTask.java */
/* JADX INFO: loaded from: classes5.dex */
public class C15959c implements InterfaceC15957a {

    /* JADX INFO: renamed from: b */
    public final String f59825b;

    /* JADX INFO: renamed from: a */
    public final List<SoftReference<InterfaceC15956d>> f59824a = new ArrayList();

    /* JADX INFO: renamed from: c */
    public final Object f59826c = new Object();

    public C15959c(String str, InterfaceC15956d interfaceC15956d) {
        this.f59825b = str;
        mo71686a(interfaceC15956d);
    }

    @Override // com.meishu.sdk.core.cache.image.InterfaceC15957a
    /* JADX INFO: renamed from: a */
    public C15959c mo71686a(InterfaceC15956d interfaceC15956d) {
        if (interfaceC15956d == null) {
            return this;
        }
        try {
            synchronized (this.f59826c) {
                try {
                    Iterator<SoftReference<InterfaceC15956d>> it = this.f59824a.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            this.f59824a.add(new SoftReference<>(interfaceC15956d));
                            break;
                        }
                        if (it.next().get() == interfaceC15956d) {
                            break;
                        }
                    }
                } finally {
                }
            }
        } catch (Throwable unused) {
        }
        return this;
    }

    /* JADX INFO: renamed from: a */
    public static void m71688a(C15959c c15959c, Bitmap bitmap, byte[] bArr) {
        synchronized (c15959c.f59826c) {
            try {
                Iterator<SoftReference<InterfaceC15956d>> it = c15959c.f59824a.iterator();
                while (it.hasNext()) {
                    try {
                        it.next().get().mo71683a(bitmap, bArr, false);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
                c15959c.f59824a.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m71687a(C15959c c15959c, int i) {
        synchronized (c15959c.f59826c) {
            try {
                Iterator<SoftReference<InterfaceC15956d>> it = c15959c.f59824a.iterator();
                while (it.hasNext()) {
                    try {
                        it.next().get().mo71682a(i);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
                c15959c.f59824a.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
