package p007cj.mobile.utils.videocache;

import java.io.File;
import p007cj.mobile.utils.videocache.file.DiskUsage;
import p007cj.mobile.utils.videocache.file.FileNameGenerator;
import p007cj.mobile.utils.videocache.sourcestorage.SourceInfoStorage;

/* JADX INFO: loaded from: classes.dex */
public class Config {
    public final File cacheRoot;
    public final DiskUsage diskUsage;
    public final FileNameGenerator fileNameGenerator;
    public final SourceInfoStorage sourceInfoStorage;

    public Config(File file, FileNameGenerator fileNameGenerator, DiskUsage diskUsage, SourceInfoStorage sourceInfoStorage) {
        this.cacheRoot = file;
        this.fileNameGenerator = fileNameGenerator;
        this.diskUsage = diskUsage;
        this.sourceInfoStorage = sourceInfoStorage;
    }

    public File generateCacheFile(String str) {
        return new File(this.cacheRoot, this.fileNameGenerator.generate(str));
    }
}
