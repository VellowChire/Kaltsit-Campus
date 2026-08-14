package com.smartdigimkt.p1414u0;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;

/* JADX INFO: renamed from: com.smartdigimkt.u0.c0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18977c0 implements InterfaceC18983i {

    /* JADX INFO: renamed from: a */
    public final Resources f70070a;

    /* JADX INFO: renamed from: b */
    public Uri f70071b;

    /* JADX INFO: renamed from: c */
    public AssetFileDescriptor f70072c;

    /* JADX INFO: renamed from: d */
    public FileInputStream f70073d;

    /* JADX INFO: renamed from: e */
    public long f70074e;

    /* JADX INFO: renamed from: f */
    public boolean f70075f;

    public C18977c0(Context context) {
        this.f70070a = context.getResources();
    }

    @Override // com.smartdigimkt.p1414u0.InterfaceC18983i
    /* JADX INFO: renamed from: a */
    public final long mo77891a(C18985k c18985k) throws C18975b0 {
        try {
            Uri uri = c18985k.f70090a;
            this.f70071b = uri;
            if (!TextUtils.equals("rawresource", uri.getScheme())) {
                throw new C18975b0("URI must use scheme rawresource");
            }
            try {
                this.f70072c = this.f70070a.openRawResourceFd(Integer.parseInt(this.f70071b.getLastPathSegment()));
                FileInputStream fileInputStream = new FileInputStream(this.f70072c.getFileDescriptor());
                this.f70073d = fileInputStream;
                fileInputStream.skip(this.f70072c.getStartOffset());
                if (this.f70073d.skip(c18985k.f70092c) < c18985k.f70092c) {
                    throw new EOFException();
                }
                long length = this.f70072c.getLength();
                long j = -1;
                if (length != -1) {
                    j = length - c18985k.f70092c;
                }
                this.f70074e = j;
                this.f70075f = true;
                return j;
            } catch (NumberFormatException unused) {
                throw new C18975b0("Resource identifier must be an integer.");
            }
        } catch (IOException e) {
            throw new C18975b0(e);
        }
    }

    @Override // com.smartdigimkt.p1414u0.InterfaceC18983i
    public final void close() {
        this.f70071b = null;
        try {
            try {
                FileInputStream fileInputStream = this.f70073d;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                this.f70073d = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.f70072c;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } catch (IOException e) {
                        throw new C18975b0(e);
                    }
                } finally {
                    this.f70072c = null;
                    if (this.f70075f) {
                        this.f70075f = false;
                    }
                }
            } catch (IOException e2) {
                throw new C18975b0(e2);
            }
        } catch (Throwable th) {
            this.f70073d = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor2 = this.f70072c;
                    if (assetFileDescriptor2 != null) {
                        assetFileDescriptor2.close();
                    }
                    this.f70072c = null;
                    if (this.f70075f) {
                        this.f70075f = false;
                    }
                    throw th;
                } catch (IOException e3) {
                    throw new C18975b0(e3);
                }
            } finally {
                this.f70072c = null;
                if (this.f70075f) {
                    this.f70075f = false;
                }
            }
        }
    }

    @Override // com.smartdigimkt.p1414u0.InterfaceC18983i
    /* JADX INFO: renamed from: a */
    public final int mo77890a(byte[] bArr, int i, int i2) throws C18975b0 {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f70074e;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i2 = (int) Math.min(j, i2);
            } catch (IOException e) {
                throw new C18975b0(e);
            }
        }
        int i3 = this.f70073d.read(bArr, i, i2);
        if (i3 == -1) {
            if (this.f70074e == -1) {
                return -1;
            }
            throw new C18975b0(new EOFException());
        }
        long j2 = this.f70074e;
        if (j2 != -1) {
            this.f70074e = j2 - ((long) i3);
        }
        return i3;
    }

    @Override // com.smartdigimkt.p1414u0.InterfaceC18983i
    /* JADX INFO: renamed from: a */
    public final Uri mo77892a() {
        return this.f70071b;
    }
}
