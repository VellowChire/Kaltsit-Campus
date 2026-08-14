package com.kwad.framework.filedownloader.p1067e;

import com.kwad.framework.filedownloader.p1068f.C14291c;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: renamed from: com.kwad.framework.filedownloader.e.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C14284b implements InterfaceC14283a {
    private final BufferedOutputStream aDm;
    private final RandomAccessFile aDn;

    /* JADX INFO: renamed from: fd */
    private final FileDescriptor f59551fd;

    public C14284b(File file) {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        this.aDn = randomAccessFile;
        this.f59551fd = randomAccessFile.getFD();
        this.aDm = new BufferedOutputStream(new FileOutputStream(randomAccessFile.getFD()));
    }

    @Override // com.kwad.framework.filedownloader.p1067e.InterfaceC14283a
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        this.aDm.write(bArr, 0, i2);
    }

    @Override // com.kwad.framework.filedownloader.p1067e.InterfaceC14283a
    /* JADX INFO: renamed from: Du */
    public final void mo65848Du() throws IOException {
        this.aDm.flush();
        this.f59551fd.sync();
    }

    @Override // com.kwad.framework.filedownloader.p1067e.InterfaceC14283a, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.aDm.close();
        this.aDn.close();
    }

    @Override // com.kwad.framework.filedownloader.p1067e.InterfaceC14283a
    public final void seek(long j) throws IOException {
        this.aDn.seek(j);
    }

    @Override // com.kwad.framework.filedownloader.p1067e.InterfaceC14283a
    public final void setLength(long j) throws IOException {
        this.aDn.setLength(j);
    }

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.e.b$a */
    public static class a implements C14291c.e {
        @Override // com.kwad.framework.filedownloader.p1068f.C14291c.e
        /* JADX INFO: renamed from: c */
        public final InterfaceC14283a mo65849c(File file) {
            return new C14284b(file);
        }
    }
}
