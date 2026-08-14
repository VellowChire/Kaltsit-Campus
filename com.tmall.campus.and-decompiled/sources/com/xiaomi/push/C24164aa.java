package com.xiaomi.push;

import java.io.File;
import java.io.FileFilter;

/* JADX INFO: renamed from: com.xiaomi.push.aa */
/* JADX INFO: loaded from: classes8.dex */
public final class C24164aa implements FileFilter {
    @Override // java.io.FileFilter
    public boolean accept(File file) {
        return file.isDirectory();
    }
}
