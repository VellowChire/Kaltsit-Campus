package com.smartdigimkt.p1398r3;

import android.graphics.Bitmap;
import java.lang.ref.SoftReference;

/* JADX INFO: renamed from: com.smartdigimkt.r3.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C18800a {

    /* JADX INFO: renamed from: a */
    public final SoftReference f68806a;

    /* JADX INFO: renamed from: b */
    public final boolean f68807b;

    public C18800a(Bitmap bitmap, int i, int i2) {
        this.f68806a = new SoftReference(bitmap);
        this.f68807b = i <= 0 || i2 <= 0 || bitmap.getWidth() * 2 < i || bitmap.getHeight() * 2 < i2;
    }
}
