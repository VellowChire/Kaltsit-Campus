package com.taobao.fresco.disk.p1470fs;

import com.taobao.fresco.disk.common.BinaryResource;
import com.taobao.tcommon.core.Preconditions;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
public class FileBinaryResource implements BinaryResource {
    public final File mFile;

    public FileBinaryResource(File file) {
        this.mFile = (File) Preconditions.checkNotNull(file);
    }

    public static FileBinaryResource createOrNull(File file) {
        if (file != null) {
            return new FileBinaryResource(file);
        }
        return null;
    }

    public File getFile() {
        return this.mFile;
    }

    @Override // com.taobao.fresco.disk.common.BinaryResource
    public InputStream openStream() throws IOException {
        return new FileInputStream(this.mFile);
    }

    @Override // com.taobao.fresco.disk.common.BinaryResource
    public long size() {
        return this.mFile.length();
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof FileBinaryResource)) {
            return false;
        }
        return this.mFile.equals(((FileBinaryResource) obj).mFile);
    }

    public int hashCode() {
        return this.mFile.hashCode();
    }
}
