package com.ubix.ssp.p1504ad.p1509e.p1555w.p1556h.p1557s;

import com.kuaishou.weapon.p887p0.C13009t;
import com.ubix.ssp.p1504ad.p1509e.p1555w.p1556h.C23375n;
import com.ubix.ssp.p1504ad.p1509e.p1555w.p1556h.InterfaceC23362a;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import p007cj.mobile.utils.videocache.file.FileCache;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.h.s.b */
/* JADX INFO: loaded from: classes7.dex */
public class C23381b implements InterfaceC23362a {

    /* JADX INFO: renamed from: a */
    private final InterfaceC23380a f73250a;

    /* JADX INFO: renamed from: b */
    public File f73251b;

    /* JADX INFO: renamed from: c */
    private RandomAccessFile f73252c;

    public C23381b(File file) {
        this(file, new C23387h());
    }

    public C23381b(File file, InterfaceC23380a interfaceC23380a) throws C23375n {
        File file2;
        try {
            if (interfaceC23380a == null) {
                throw new NullPointerException();
            }
            this.f73250a = interfaceC23380a;
            C23383d.m80489b(file.getParentFile());
            boolean zExists = file.exists();
            if (zExists) {
                file2 = file;
            } else {
                file2 = new File(file.getParentFile(), file.getName() + FileCache.TEMP_POSTFIX);
            }
            this.f73251b = file2;
            this.f73252c = new RandomAccessFile(this.f73251b, zExists ? C13009t.f54750k : "rw");
        } catch (IOException e) {
            throw new C23375n("Error using file " + file + " as disc cache", e);
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m80487a(File file) {
        return file.getName().endsWith(FileCache.TEMP_POSTFIX);
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1555w.p1556h.InterfaceC23362a
    /* JADX INFO: renamed from: a */
    public synchronized int mo80391a(byte[] bArr, long j, int i) {
        try {
            this.f73252c.seek(j);
        } catch (IOException e) {
            throw new C23375n(String.format("Error reading %d bytes with offset %d from file[%d bytes] to buffer[%d bytes]", Integer.valueOf(i), Long.valueOf(j), Long.valueOf(mo80394b()), Integer.valueOf(bArr.length)), e);
        }
        return this.f73252c.read(bArr, 0, i);
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1555w.p1556h.InterfaceC23362a
    /* JADX INFO: renamed from: a */
    public synchronized void mo80392a() {
        if (mo80395c()) {
            return;
        }
        close();
        File file = new File(this.f73251b.getParentFile(), this.f73251b.getName().substring(0, this.f73251b.getName().length() - 9));
        if (!this.f73251b.renameTo(file)) {
            throw new C23375n("Error renaming file " + this.f73251b + " to " + file + " for completion!");
        }
        this.f73251b = file;
        try {
            this.f73252c = new RandomAccessFile(this.f73251b, C13009t.f54750k);
            this.f73250a.mo80486a(this.f73251b);
        } catch (IOException e) {
            throw new C23375n("Error opening " + this.f73251b + " as disc cache", e);
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1555w.p1556h.InterfaceC23362a
    /* JADX INFO: renamed from: a */
    public synchronized void mo80393a(byte[] bArr, int i) {
        try {
            if (mo80395c()) {
                throw new C23375n("Error append cache: cache file " + this.f73251b + " is completed!");
            }
            this.f73252c.seek(mo80394b());
            this.f73252c.write(bArr, 0, i);
        } catch (IOException e) {
            throw new C23375n(String.format("Error writing %d bytes to %s from buffer with size %d", Integer.valueOf(i), this.f73252c, Integer.valueOf(bArr.length)), e);
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1555w.p1556h.InterfaceC23362a
    /* JADX INFO: renamed from: b */
    public synchronized long mo80394b() {
        try {
        } catch (IOException e) {
            throw new C23375n("Error reading length of file " + this.f73251b, e);
        }
        return (int) this.f73252c.length();
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1555w.p1556h.InterfaceC23362a
    /* JADX INFO: renamed from: c */
    public synchronized boolean mo80395c() {
        return !m80487a(this.f73251b);
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1555w.p1556h.InterfaceC23362a
    public synchronized void close() {
        try {
            this.f73252c.close();
            this.f73250a.mo80486a(this.f73251b);
        } catch (IOException e) {
            throw new C23375n("Error closing file " + this.f73251b, e);
        }
    }
}
