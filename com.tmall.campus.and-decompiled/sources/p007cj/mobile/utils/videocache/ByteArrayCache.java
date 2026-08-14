package p007cj.mobile.utils.videocache;

import java.io.ByteArrayInputStream;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class ByteArrayCache implements Cache {
    public volatile boolean completed;
    public volatile byte[] data;

    public ByteArrayCache() {
        this(new byte[0]);
    }

    @Override // p007cj.mobile.utils.videocache.Cache
    public void append(byte[] bArr, int i) throws ProxyCacheException {
        Preconditions.checkNotNull(this.data);
        Preconditions.checkArgument(i >= 0 && i <= bArr.length);
        byte[] bArrCopyOf = Arrays.copyOf(this.data, this.data.length + i);
        System.arraycopy(bArr, 0, bArrCopyOf, this.data.length, i);
        this.data = bArrCopyOf;
    }

    @Override // p007cj.mobile.utils.videocache.Cache
    public int available() throws ProxyCacheException {
        return this.data.length;
    }

    @Override // p007cj.mobile.utils.videocache.Cache
    public void close() throws ProxyCacheException {
    }

    @Override // p007cj.mobile.utils.videocache.Cache
    public void complete() {
        this.completed = true;
    }

    @Override // p007cj.mobile.utils.videocache.Cache
    public boolean isCompleted() {
        return this.completed;
    }

    @Override // p007cj.mobile.utils.videocache.Cache
    public int read(byte[] bArr, long j, int i) throws ProxyCacheException {
        if (j >= this.data.length) {
            return -1;
        }
        if (j <= 2147483647L) {
            return new ByteArrayInputStream(this.data).read(bArr, (int) j, i);
        }
        throw new IllegalArgumentException("Too long offset for memory cache " + j);
    }

    public ByteArrayCache(byte[] bArr) {
        this.data = (byte[]) Preconditions.checkNotNull(bArr);
    }
}
