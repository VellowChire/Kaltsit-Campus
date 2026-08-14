package p007cj.mobile.p013jt.core.download;

import java.io.File;
import java.io.FileFilter;

/* JADX INFO: renamed from: cj.mobile.jt.core.download.c */
/* JADX INFO: loaded from: classes.dex */
public final class C2420c implements FileFilter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ long f3555a;

    public C2420c(long j) {
        this.f3555a = j;
    }

    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        return file.lastModified() + 259200000 < this.f3555a;
    }
}
