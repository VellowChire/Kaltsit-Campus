package p007cj.mobile.utils.videocache.file;

import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class TotalSizeLruDiskUsage extends LruDiskUsage {
    public final long maxSize;

    public TotalSizeLruDiskUsage(long j) {
        if (j <= 0) {
            throw new IllegalArgumentException("Max size must be positive number!");
        }
        this.maxSize = j;
    }

    @Override // p007cj.mobile.utils.videocache.file.LruDiskUsage
    public boolean accept(File file, long j, int i) {
        return j <= this.maxSize;
    }

    @Override // p007cj.mobile.utils.videocache.file.LruDiskUsage, p007cj.mobile.utils.videocache.file.DiskUsage
    public /* bridge */ /* synthetic */ void touch(File file) throws IOException {
        super.touch(file);
    }
}
