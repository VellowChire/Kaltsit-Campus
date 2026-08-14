package com.smartdigimkt.p1414u0;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import com.kuaishou.weapon.p887p0.C13009t;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* JADX INFO: renamed from: com.smartdigimkt.u0.f */
/* JADX INFO: loaded from: classes6.dex */
public final class C18980f implements InterfaceC18983i {

    /* JADX INFO: renamed from: a */
    public final ContentResolver f70081a;

    /* JADX INFO: renamed from: b */
    public Uri f70082b;

    /* JADX INFO: renamed from: c */
    public AssetFileDescriptor f70083c;

    /* JADX INFO: renamed from: d */
    public FileInputStream f70084d;

    /* JADX INFO: renamed from: e */
    public long f70085e;

    /* JADX INFO: renamed from: f */
    public boolean f70086f;

    public C18980f(Context context) {
        this.f70081a = context.getContentResolver();
    }

    @Override // com.smartdigimkt.p1414u0.InterfaceC18983i
    /* JADX INFO: renamed from: a */
    public final long mo77891a(C18985k c18985k) throws C18979e {
        try {
            Uri uri = c18985k.f70090a;
            this.f70082b = uri;
            AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = this.f70081a.openAssetFileDescriptor(uri, C13009t.f54750k);
            this.f70083c = assetFileDescriptorOpenAssetFileDescriptor;
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                throw new FileNotFoundException("Could not open file descriptor for: " + this.f70082b);
            }
            this.f70084d = new FileInputStream(this.f70083c.getFileDescriptor());
            long startOffset = this.f70083c.getStartOffset();
            long jSkip = this.f70084d.skip(c18985k.f70092c + startOffset) - startOffset;
            if (jSkip != c18985k.f70092c) {
                throw new EOFException();
            }
            long length = this.f70083c.getLength();
            long jPosition = -1;
            if (length == -1) {
                FileChannel channel = this.f70084d.getChannel();
                long size = channel.size();
                if (size != 0) {
                    jPosition = size - channel.position();
                }
                this.f70085e = jPosition;
            } else {
                this.f70085e = length - jSkip;
            }
            this.f70086f = true;
            return this.f70085e;
        } catch (IOException e) {
            throw new C18979e(e);
        }
    }

    @Override // com.smartdigimkt.p1414u0.InterfaceC18983i
    public final void close() {
        this.f70082b = null;
        try {
            try {
                FileInputStream fileInputStream = this.f70084d;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                this.f70084d = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.f70083c;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } catch (IOException e) {
                        throw new C18979e(e);
                    }
                } finally {
                    this.f70083c = null;
                    if (this.f70086f) {
                        this.f70086f = false;
                    }
                }
            } catch (IOException e2) {
                throw new C18979e(e2);
            }
        } catch (Throwable th) {
            this.f70084d = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor2 = this.f70083c;
                    if (assetFileDescriptor2 != null) {
                        assetFileDescriptor2.close();
                    }
                    this.f70083c = null;
                    if (this.f70086f) {
                        this.f70086f = false;
                    }
                    throw th;
                } catch (IOException e3) {
                    throw new C18979e(e3);
                }
            } finally {
                this.f70083c = null;
                if (this.f70086f) {
                    this.f70086f = false;
                }
            }
        }
    }

    @Override // com.smartdigimkt.p1414u0.InterfaceC18983i
    /* JADX INFO: renamed from: a */
    public final int mo77890a(byte[] bArr, int i, int i2) throws C18979e {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f70085e;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i2 = (int) Math.min(j, i2);
            } catch (IOException e) {
                throw new C18979e(e);
            }
        }
        int i3 = this.f70084d.read(bArr, i, i2);
        if (i3 == -1) {
            if (this.f70085e == -1) {
                return -1;
            }
            throw new C18979e(new EOFException());
        }
        long j2 = this.f70085e;
        if (j2 != -1) {
            this.f70085e = j2 - ((long) i3);
        }
        return i3;
    }

    @Override // com.smartdigimkt.p1414u0.InterfaceC18983i
    /* JADX INFO: renamed from: a */
    public final Uri mo77892a() {
        return this.f70082b;
    }
}
