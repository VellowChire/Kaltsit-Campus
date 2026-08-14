package com.amap.api.col.p0933l;

import com.taobao.android.weex_framework.util.AtomString;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: renamed from: com.amap.api.col.3l.bo */
/* JADX INFO: compiled from: FileAccessI.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3847bo {

    /* JADX INFO: renamed from: a */
    public RandomAccessFile f6075a;

    public C3847bo(String str, long j) throws IOException {
        File file = new File(str);
        if (!file.exists()) {
            if (!file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }
            try {
                if (!file.exists()) {
                    file.createNewFile();
                }
            } catch (IOException e) {
                C3987gv.m4789b(e, "FileAccessI", AtomString.ATOM_EXT_create);
                e.printStackTrace();
            }
        }
        RandomAccessFile randomAccessFile = new RandomAccessFile(str, "rw");
        this.f6075a = randomAccessFile;
        randomAccessFile.seek(j);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized int m3575a(byte[] bArr) throws IOException {
        this.f6075a.write(bArr);
        return bArr.length;
    }

    /* JADX INFO: renamed from: a */
    public final void m3576a() {
        RandomAccessFile randomAccessFile = this.f6075a;
        if (randomAccessFile != null) {
            try {
                randomAccessFile.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
            this.f6075a = null;
        }
    }
}
