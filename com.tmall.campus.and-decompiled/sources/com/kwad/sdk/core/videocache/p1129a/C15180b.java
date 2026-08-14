package com.kwad.sdk.core.videocache.p1129a;

import com.kuaishou.weapon.p887p0.C13009t;
import com.kwad.sdk.core.videocache.InterfaceC15178a;
import com.kwad.sdk.core.videocache.ProxyCacheException;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import p007cj.mobile.utils.videocache.file.FileCache;

/* JADX INFO: renamed from: com.kwad.sdk.core.videocache.a.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C15180b implements InterfaceC15178a {
    private final InterfaceC15179a aZM;
    private RandomAccessFile baD;
    public File file;

    public C15180b(File file, InterfaceC15179a interfaceC15179a) throws ProxyCacheException {
        File file2;
        try {
            if (interfaceC15179a == null) {
                throw new NullPointerException();
            }
            this.aZM = interfaceC15179a;
            C15182d.m69333u(file.getParentFile());
            boolean zExists = file.exists();
            if (zExists) {
                file2 = file;
            } else {
                file2 = new File(file.getParentFile(), file.getName() + FileCache.TEMP_POSTFIX);
            }
            this.file = file2;
            this.baD = new RandomAccessFile(this.file, zExists ? C13009t.f54750k : "rw");
        } catch (IOException e) {
            throw new ProxyCacheException("Error using file " + file + " as disc cache", e);
        }
    }

    @Override // com.kwad.sdk.core.videocache.InterfaceC15178a
    /* JADX INFO: renamed from: OV */
    public final synchronized long mo69328OV() {
        try {
        } catch (IOException e) {
            throw new ProxyCacheException("Error reading length of file " + this.file, e);
        }
        return (int) this.baD.length();
    }

    @Override // com.kwad.sdk.core.videocache.InterfaceC15178a
    /* JADX INFO: renamed from: a */
    public final synchronized int mo69329a(byte[] bArr, long j, int i) {
        try {
            this.baD.seek(j);
        } catch (IOException e) {
            throw new ProxyCacheException(String.format("Error reading %d bytes with offset %d from file[%d bytes] to buffer[%d bytes]", Integer.valueOf(i), Long.valueOf(j), Long.valueOf(mo69328OV()), Integer.valueOf(bArr.length)), e);
        }
        return this.baD.read(bArr, 0, i);
    }

    @Override // com.kwad.sdk.core.videocache.InterfaceC15178a
    /* JADX INFO: renamed from: d */
    public final synchronized void mo69330d(byte[] bArr, int i) {
        try {
            if (isCompleted()) {
                throw new ProxyCacheException("Error append cache: cache file " + this.file + " is completed!");
            }
            this.baD.seek(mo69328OV());
            this.baD.write(bArr, 0, i);
        } catch (IOException e) {
            throw new ProxyCacheException(String.format("Error writing %d bytes to %s from buffer with size %d", Integer.valueOf(i), this.baD, 1024), e);
        }
    }

    @Override // com.kwad.sdk.core.videocache.InterfaceC15178a
    public final synchronized void close() {
        try {
            this.baD.close();
            this.aZM.mo69331s(this.file);
        } catch (IOException e) {
            throw new ProxyCacheException("Error closing file " + this.file, e);
        }
    }

    @Override // com.kwad.sdk.core.videocache.InterfaceC15178a
    public final synchronized void complete() {
        if (isCompleted()) {
            return;
        }
        close();
        File file = new File(this.file.getParentFile(), this.file.getName().substring(0, this.file.getName().length() - 9));
        if (!this.file.renameTo(file)) {
            throw new ProxyCacheException("Error renaming file " + this.file + " to " + file + " for completion!");
        }
        this.file = file;
        try {
            this.baD = new RandomAccessFile(this.file, C13009t.f54750k);
            this.aZM.mo69331s(this.file);
        } catch (IOException e) {
            throw new ProxyCacheException("Error opening " + this.file + " as disc cache", e);
        }
    }

    @Override // com.kwad.sdk.core.videocache.InterfaceC15178a
    public final synchronized boolean isCompleted() {
        return !m69332t(this.file);
    }

    /* JADX INFO: renamed from: t */
    private static boolean m69332t(File file) {
        return file.getName().endsWith(FileCache.TEMP_POSTFIX);
    }
}
