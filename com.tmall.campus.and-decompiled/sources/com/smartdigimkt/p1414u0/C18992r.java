package com.smartdigimkt.p1414u0;

import android.net.Uri;
import com.kuaishou.weapon.p887p0.C13009t;
import java.io.EOFException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: renamed from: com.smartdigimkt.u0.r */
/* JADX INFO: loaded from: classes6.dex */
public final class C18992r implements InterfaceC18983i {

    /* JADX INFO: renamed from: a */
    public RandomAccessFile f70129a;

    /* JADX INFO: renamed from: b */
    public Uri f70130b;

    /* JADX INFO: renamed from: c */
    public long f70131c;

    /* JADX INFO: renamed from: d */
    public boolean f70132d;

    @Override // com.smartdigimkt.p1414u0.InterfaceC18983i
    /* JADX INFO: renamed from: a */
    public final long mo77891a(C18985k c18985k) throws C18991q {
        try {
            this.f70130b = c18985k.f70090a;
            RandomAccessFile randomAccessFile = new RandomAccessFile(c18985k.f70090a.getPath(), C13009t.f54750k);
            this.f70129a = randomAccessFile;
            randomAccessFile.seek(c18985k.f70092c);
            long length = this.f70129a.length() - c18985k.f70092c;
            this.f70131c = length;
            if (length < 0) {
                throw new EOFException();
            }
            this.f70132d = true;
            return length;
        } catch (IOException e) {
            throw new C18991q(e);
        }
    }

    @Override // com.smartdigimkt.p1414u0.InterfaceC18983i
    public final void close() {
        this.f70130b = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.f70129a;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
            } catch (IOException e) {
                throw new C18991q(e);
            }
        } finally {
            this.f70129a = null;
            if (this.f70132d) {
                this.f70132d = false;
            }
        }
    }

    @Override // com.smartdigimkt.p1414u0.InterfaceC18983i
    /* JADX INFO: renamed from: a */
    public final int mo77890a(byte[] bArr, int i, int i2) throws C18991q {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f70131c;
        if (j == 0) {
            return -1;
        }
        try {
            int i3 = this.f70129a.read(bArr, i, (int) Math.min(j, i2));
            if (i3 > 0) {
                this.f70131c -= (long) i3;
            }
            return i3;
        } catch (IOException e) {
            throw new C18991q(e);
        }
    }

    @Override // com.smartdigimkt.p1414u0.InterfaceC18983i
    /* JADX INFO: renamed from: a */
    public final Uri mo77892a() {
        return this.f70130b;
    }
}
