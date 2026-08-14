package com.byazt.p519mf;

import com.byazt.p675tg.InterfaceC10114vf;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.byazt.mf.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 580, 71})
public final class C8924dt {

    /* JADX INFO: renamed from: vf */
    public static final Charset f39569vf = Charset.forName("US-ASCII");

    /* JADX INFO: renamed from: a */
    public static final Charset f39568a = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: vf */
    public static void m41685vf(File file) throws IOException {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            throw new IOException("not a readable directory: ".concat(String.valueOf(file)));
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                m41685vf(file2);
            }
            if (!file2.delete()) {
                throw new IOException("failed to delete file: ".concat(String.valueOf(file2)));
            }
        }
    }
}
