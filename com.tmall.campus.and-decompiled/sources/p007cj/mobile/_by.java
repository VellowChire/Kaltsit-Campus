package p007cj.mobile;

import android.media.MediaDataSource;

/* JADX INFO: loaded from: classes.dex */
public final class _by extends MediaDataSource {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _bz f419_a;

    public _by(_bz _bzVar) {
        this.f419_a = _bzVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // android.media.MediaDataSource
    public final long getSize() {
        return this.f419_a.f425_f.length;
    }

    @Override // android.media.MediaDataSource
    public final int readAt(long j, byte[] bArr, int i, int i2) {
        byte[] bArr2 = this.f419_a.f425_f;
        if (j >= bArr2.length) {
            return -1;
        }
        int i3 = (int) j;
        int iMin = Math.min(bArr2.length - i3, i2);
        System.arraycopy(this.f419_a.f425_f, i3, bArr, i, iMin);
        return iMin;
    }
}
