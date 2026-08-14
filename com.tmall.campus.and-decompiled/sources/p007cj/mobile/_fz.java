package p007cj.mobile;

/* JADX INFO: loaded from: classes.dex */
public final class _fz {
    /* JADX INFO: renamed from: _a */
    public static int m695_a(int i, byte[] bArr) {
        int i2 = i << 2;
        return (bArr[i2 + 3] & 255) | (bArr[i2] << 24) | ((bArr[i2 + 1] & 255) << 16) | ((bArr[i2 + 2] & 255) << 8);
    }
}
