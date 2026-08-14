package com.kwad.components.core.pfmonitor.model;

import com.kwad.components.core.pfmonitor.C13900d;
import java.io.File;

/* JADX INFO: renamed from: com.kwad.components.core.pfmonitor.model.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C13904d {
    private final boolean aiw;
    private final File file;
    private final String fileName;
    private final String filePath;
    private final long size;

    public C13904d(File file, long j, boolean z) {
        this.file = file;
        this.size = j;
        this.aiw = z;
        this.fileName = file.getName();
        this.filePath = file.getAbsolutePath();
    }

    public final File getFile() {
        return this.file;
    }

    public final boolean isDirectory() {
        return this.aiw;
    }

    public final String getFileName() {
        return this.fileName;
    }

    public final String toString() {
        Object[] objArr = new Object[3];
        objArr[0] = this.aiw ? "[DIR] " : "[FILE] ";
        objArr[1] = this.filePath;
        objArr[2] = C13900d.m64473P(this.size);
        return String.format("%s%s - %s", objArr);
    }
}
