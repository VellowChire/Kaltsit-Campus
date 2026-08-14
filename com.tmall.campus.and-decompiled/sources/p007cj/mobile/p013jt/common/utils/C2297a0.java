package p007cj.mobile.p013jt.common.utils;

import android.graphics.Bitmap;
import android.util.LruCache;

/* JADX INFO: renamed from: cj.mobile.jt.common.utils.a0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2297a0 extends LruCache {
    public C2297a0(int i) {
        super(i);
    }

    @Override // android.util.LruCache
    public final int sizeOf(Object obj, Object obj2) {
        return ((Bitmap) obj2).getByteCount() / 1024;
    }
}
