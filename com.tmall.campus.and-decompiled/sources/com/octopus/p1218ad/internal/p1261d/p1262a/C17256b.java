package com.octopus.p1218ad.internal.p1261d.p1262a;

import com.kuaishou.weapon.p887p0.C13009t;
import com.octopus.p1218ad.internal.p1261d.C17280p;
import com.octopus.p1218ad.internal.p1261d.InterfaceC17254a;
import java.io.File;
import java.io.RandomAccessFile;
import p007cj.mobile.utils.videocache.file.FileCache;

/* JADX INFO: renamed from: com.octopus.ad.internal.d.a.b */
/* JADX INFO: compiled from: FileCache.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17256b implements InterfaceC17254a {

    /* JADX INFO: renamed from: a */
    public File f63814a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC17255a f63815b;

    /* JADX INFO: renamed from: c */
    private RandomAccessFile f63816c;

    public C17256b(File file, InterfaceC17255a interfaceC17255a) throws C17280p {
        File file2;
        try {
            if (interfaceC17255a == null) {
                throw new NullPointerException();
            }
            this.f63815b = interfaceC17255a;
            C17258d.m75208a(file.getParentFile());
            boolean zExists = file.exists();
            if (zExists) {
                file2 = file;
            } else {
                file2 = new File(file.getParentFile(), file.getName() + FileCache.TEMP_POSTFIX);
            }
            this.f63814a = file2;
            this.f63816c = new RandomAccessFile(this.f63814a, zExists ? C13009t.f54750k : "rw");
        } catch (Exception e) {
            throw new C17280p("Error using file " + file + " as disc cache", e);
        }
    }

    @Override // com.octopus.p1218ad.internal.p1261d.InterfaceC17254a
    /* JADX INFO: renamed from: a */
    public synchronized long mo75200a() throws C17280p {
        try {
        } catch (Exception e) {
            throw new C17280p("Error reading length of file " + this.f63814a, e);
        }
        return (int) this.f63816c.length();
    }

    @Override // com.octopus.p1218ad.internal.p1261d.InterfaceC17254a
    /* JADX INFO: renamed from: a */
    public synchronized int mo75199a(byte[] bArr, long j, int i) throws C17280p {
        try {
            this.f63816c.seek(j);
        } catch (Exception e) {
            throw new C17280p(String.format("Error reading %d bytes with offset %d from file[%d bytes] to buffer[%d bytes]", Integer.valueOf(i), Long.valueOf(j), Long.valueOf(mo75200a()), Integer.valueOf(bArr.length)), e);
        }
        return this.f63816c.read(bArr, 0, i);
    }

    @Override // com.octopus.p1218ad.internal.p1261d.InterfaceC17254a
    /* JADX INFO: renamed from: a */
    public synchronized void mo75201a(byte[] bArr, int i) throws C17280p {
        try {
            if (mo75204d()) {
                throw new C17280p("Error append cache: cache file " + this.f63814a + " is completed!");
            }
            this.f63816c.seek(mo75200a());
            this.f63816c.write(bArr, 0, i);
        } catch (Exception e) {
            throw new C17280p(String.format("Error writing %d bytes to %s from buffer with size %d", Integer.valueOf(i), this.f63816c, Integer.valueOf(bArr.length)), e);
        }
    }

    @Override // com.octopus.p1218ad.internal.p1261d.InterfaceC17254a
    /* JADX INFO: renamed from: b */
    public synchronized void mo75202b() throws C17280p {
        try {
            this.f63816c.close();
            this.f63815b.mo75205a(this.f63814a);
        } catch (Exception e) {
            throw new C17280p("Error closing file " + this.f63814a, e);
        }
    }

    @Override // com.octopus.p1218ad.internal.p1261d.InterfaceC17254a
    /* JADX INFO: renamed from: c */
    public synchronized void mo75203c() throws C17280p {
        if (mo75204d()) {
            return;
        }
        mo75202b();
        File file = new File(this.f63814a.getParentFile(), this.f63814a.getName().substring(0, this.f63814a.getName().length() - 9));
        if (!this.f63814a.renameTo(file)) {
            throw new C17280p("Error renaming file " + this.f63814a + " to " + file + " for completion!");
        }
        this.f63814a = file;
        try {
            this.f63816c = new RandomAccessFile(this.f63814a, C13009t.f54750k);
            this.f63815b.mo75205a(this.f63814a);
        } catch (Exception e) {
            throw new C17280p("Error opening " + this.f63814a + " as disc cache", e);
        }
    }

    @Override // com.octopus.p1218ad.internal.p1261d.InterfaceC17254a
    /* JADX INFO: renamed from: d */
    public synchronized boolean mo75204d() {
        return !m75206a(this.f63814a);
    }

    /* JADX INFO: renamed from: a */
    private boolean m75206a(File file) {
        return file.getName().endsWith(FileCache.TEMP_POSTFIX);
    }
}
