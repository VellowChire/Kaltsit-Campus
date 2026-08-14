package com.smartdigimkt.p1414u0;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.smartdigimkt.u0.d */
/* JADX INFO: loaded from: classes6.dex */
public final class C18978d implements InterfaceC18983i {

    /* JADX INFO: renamed from: a */
    public final AssetManager f70076a;

    /* JADX INFO: renamed from: b */
    public Uri f70077b;

    /* JADX INFO: renamed from: c */
    public InputStream f70078c;

    /* JADX INFO: renamed from: d */
    public long f70079d;

    /* JADX INFO: renamed from: e */
    public boolean f70080e;

    public C18978d(Context context) {
        this.f70076a = context.getAssets();
    }

    @Override // com.smartdigimkt.p1414u0.InterfaceC18983i
    /* JADX INFO: renamed from: a */
    public final long mo77891a(C18985k c18985k) throws C18976c {
        try {
            Uri uri = c18985k.f70090a;
            this.f70077b = uri;
            String path = uri.getPath();
            if (path.startsWith("/android_asset/")) {
                path = path.substring(15);
            } else if (path.startsWith("/")) {
                path = path.substring(1);
            }
            InputStream inputStreamOpen = this.f70076a.open(path, 1);
            this.f70078c = inputStreamOpen;
            if (inputStreamOpen.skip(c18985k.f70092c) < c18985k.f70092c) {
                throw new EOFException();
            }
            long jAvailable = this.f70078c.available();
            this.f70079d = jAvailable;
            if (jAvailable == 2147483647L) {
                this.f70079d = -1L;
            }
            this.f70080e = true;
            return this.f70079d;
        } catch (IOException e) {
            throw new C18976c(e);
        }
    }

    @Override // com.smartdigimkt.p1414u0.InterfaceC18983i
    public final void close() {
        this.f70077b = null;
        try {
            try {
                InputStream inputStream = this.f70078c;
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (IOException e) {
                throw new C18976c(e);
            }
        } finally {
            this.f70078c = null;
            if (this.f70080e) {
                this.f70080e = false;
            }
        }
    }

    @Override // com.smartdigimkt.p1414u0.InterfaceC18983i
    /* JADX INFO: renamed from: a */
    public final int mo77890a(byte[] bArr, int i, int i2) throws C18976c {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f70079d;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i2 = (int) Math.min(j, i2);
            } catch (IOException e) {
                throw new C18976c(e);
            }
        }
        int i3 = this.f70078c.read(bArr, i, i2);
        if (i3 == -1) {
            if (this.f70079d == -1) {
                return -1;
            }
            throw new C18976c(new EOFException());
        }
        long j2 = this.f70079d;
        if (j2 != -1) {
            this.f70079d = j2 - ((long) i3);
        }
        return i3;
    }

    @Override // com.smartdigimkt.p1414u0.InterfaceC18983i
    /* JADX INFO: renamed from: a */
    public final Uri mo77892a() {
        return this.f70077b;
    }
}
