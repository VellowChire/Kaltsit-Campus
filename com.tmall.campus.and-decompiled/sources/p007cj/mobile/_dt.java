package p007cj.mobile;

import java.io.File;
import java.io.IOException;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final class _dt {

    /* JADX INFO: renamed from: cj.mobile._dt$_a */
    public static final class C1503_a implements Comparator<File> {
        @Override // java.util.Comparator
        public final int compare(File file, File file2) {
            long jLastModified = file.lastModified();
            long jLastModified2 = file2.lastModified();
            if (jLastModified < jLastModified2) {
                return -1;
            }
            return jLastModified == jLastModified2 ? 0 : 1;
        }
    }

    /* JADX INFO: renamed from: _a */
    public static void m586_a(File file) throws IOException {
        if (!file.exists()) {
            if (!file.mkdirs()) {
                throw new IOException(String.format("Directory %s can't be created", file.getAbsolutePath()));
            }
        } else {
            if (file.isDirectory()) {
                return;
            }
            throw new IOException("File " + file + " is not directory!");
        }
    }
}
