package p007cj.mobile.utils.videocache.file;

import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class TotalCountLruDiskUsage extends LruDiskUsage {
    public final int maxCount;

    public TotalCountLruDiskUsage(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("Max count must be positive number!");
        }
        this.maxCount = i;
    }

    @Override // p007cj.mobile.utils.videocache.file.LruDiskUsage
    public boolean accept(File file, long j, int i) {
        return i <= this.maxCount;
    }

    @Override // p007cj.mobile.utils.videocache.file.LruDiskUsage, p007cj.mobile.utils.videocache.file.DiskUsage
    public /* bridge */ /* synthetic */ void touch(File file) throws IOException {
        super.touch(file);
    }
}
