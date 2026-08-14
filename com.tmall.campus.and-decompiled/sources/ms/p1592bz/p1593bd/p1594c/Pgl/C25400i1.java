package ms.p1592bz.p1593bd.p1594c.Pgl;

import java.io.File;
import java.io.FilenameFilter;

/* JADX INFO: renamed from: ms.bz.bd.c.Pgl.i1 */
/* JADX INFO: loaded from: classes8.dex */
final class C25400i1 implements FilenameFilter {

    /* JADX INFO: renamed from: vf */
    final /* synthetic */ String f78327vf;

    public C25400i1(String str) {
        this.f78327vf = str;
    }

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        return str.startsWith(this.f78327vf);
    }
}
