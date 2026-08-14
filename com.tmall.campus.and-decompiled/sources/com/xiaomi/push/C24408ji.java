package com.xiaomi.push;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: renamed from: com.xiaomi.push.ji */
/* JADX INFO: loaded from: classes8.dex */
public class C24408ji extends AbstractC24411jl {

    /* JADX INFO: renamed from: a */
    public InputStream f77777a = null;

    /* JADX INFO: renamed from: a */
    public OutputStream f77778a;

    public C24408ji(OutputStream outputStream) {
        this.f77778a = outputStream;
    }

    @Override // com.xiaomi.push.AbstractC24411jl
    /* JADX INFO: renamed from: a */
    public int mo85834a(byte[] bArr, int i, int i2) throws C24412jm {
        InputStream inputStream = this.f77777a;
        if (inputStream == null) {
            throw new C24412jm(1, "Cannot read from null inputStream");
        }
        try {
            int i3 = inputStream.read(bArr, i, i2);
            if (i3 >= 0) {
                return i3;
            }
            throw new C24412jm(4);
        } catch (IOException e) {
            throw new C24412jm(0, e);
        }
    }

    @Override // com.xiaomi.push.AbstractC24411jl
    /* JADX INFO: renamed from: a */
    public void mo85835a(byte[] bArr, int i, int i2) throws C24412jm {
        OutputStream outputStream = this.f77778a;
        if (outputStream == null) {
            throw new C24412jm(1, "Cannot write to null outputStream");
        }
        try {
            outputStream.write(bArr, i, i2);
        } catch (IOException e) {
            throw new C24412jm(0, e);
        }
    }
}
