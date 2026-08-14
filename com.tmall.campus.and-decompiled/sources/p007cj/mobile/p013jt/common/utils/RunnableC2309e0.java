package p007cj.mobile.p013jt.common.utils;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: cj.mobile.jt.common.utils.e0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2309e0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2324j0 f3247a;

    public RunnableC2309e0(C2324j0 c2324j0) {
        this.f3247a = c2324j0;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0024 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        File[] fileArrListFiles;
        try {
            String absolutePath = this.f3247a.m1517b().getAbsolutePath();
            int i = C2356x.f3344a;
            try {
                fileArrListFiles = new File(absolutePath).listFiles();
            } catch (Throwable unused) {
            }
            if (fileArrListFiles != null) {
                Arrays.sort(fileArrListFiles, new C2354w());
                if (fileArrListFiles == null) {
                    try {
                        if (fileArrListFiles.length != 0) {
                            ArrayList arrayList = new ArrayList(Arrays.asList(fileArrListFiles));
                            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                File file = (File) arrayList.get(i2);
                                if (arrayList.size() <= 50) {
                                    return;
                                }
                                if (file.exists()) {
                                    file.delete();
                                    arrayList.remove(file);
                                }
                            }
                            return;
                        }
                        return;
                    } catch (Throwable unused2) {
                        return;
                    }
                }
                return;
            }
            fileArrListFiles = null;
            if (fileArrListFiles == null) {
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
