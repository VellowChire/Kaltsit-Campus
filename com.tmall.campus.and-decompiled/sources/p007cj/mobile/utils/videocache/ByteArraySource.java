package p007cj.mobile.utils.videocache;

import java.io.ByteArrayInputStream;

/* JADX INFO: loaded from: classes.dex */
public class ByteArraySource implements Source {
    public ByteArrayInputStream arrayInputStream;
    public final byte[] data;

    public ByteArraySource(byte[] bArr) {
        this.data = bArr;
    }

    @Override // p007cj.mobile.utils.videocache.Source
    public void close() throws ProxyCacheException {
    }

    @Override // p007cj.mobile.utils.videocache.Source
    public int length() throws ProxyCacheException {
        return this.data.length;
    }

    @Override // p007cj.mobile.utils.videocache.Source
    public void open(int i) throws ProxyCacheException {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(this.data);
        this.arrayInputStream = byteArrayInputStream;
        byteArrayInputStream.skip(i);
    }

    @Override // p007cj.mobile.utils.videocache.Source
    public int read(byte[] bArr) throws ProxyCacheException {
        return this.arrayInputStream.read(bArr, 0, bArr.length);
    }
}
