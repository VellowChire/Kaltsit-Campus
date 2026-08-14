package com.byazt.p533my;

import com.byazt.p675tg.InterfaceC10114vf;
import java.io.File;

/* JADX INFO: renamed from: com.byazt.my.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1396, 120})
public class C9033mj {
    /* JADX INFO: renamed from: vf */
    public static long m42432vf(File file) {
        if (file == null || !file.exists()) {
            return 0L;
        }
        return m42433vf(file, file.lastModified(), 0);
    }

    /* JADX INFO: renamed from: vf */
    private static long m42433vf(File file, long j, int i) {
        File[] fileArrListFiles;
        if (file != null && file.exists()) {
            j = Math.max(j, file.lastModified());
            int i2 = i + 1;
            if (i2 >= 50) {
                return j;
            }
            if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                for (File file2 : fileArrListFiles) {
                    j = Math.max(j, m42433vf(file2, j, i2));
                }
            }
        }
        return j;
    }
}
