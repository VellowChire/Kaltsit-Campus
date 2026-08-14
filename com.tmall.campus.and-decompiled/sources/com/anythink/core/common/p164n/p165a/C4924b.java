package com.anythink.core.common.p164n.p165a;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.IDN;

/* JADX INFO: renamed from: com.anythink.core.common.n.a.b */
/* JADX INFO: loaded from: classes2.dex */
final class C4924b extends C4923a {

    /* JADX INFO: renamed from: i */
    private final int f15404i;

    /* JADX INFO: renamed from: j */
    private final String f15405j;

    /* JADX INFO: renamed from: a */
    public final int m11815a() {
        return this.f15404i;
    }

    /* JADX INFO: renamed from: c */
    private String m11814c() {
        return this.f15405j;
    }

    public C4924b(short s, int i, String str) {
        this(s, i, str, (byte) 0);
    }

    private C4924b(short s, int i, String str, byte b) {
        this.f15400e = s;
        this.f15401f = 0;
        this.f15402g = 1;
        this.f15404i = i;
        this.f15405j = str;
    }

    /* JADX INFO: renamed from: b */
    public final byte[] m11816b() throws IOException {
        String str = this.f15405j;
        if (str == null || str.length() == 0) {
            throw new IOException("host can not empty");
        }
        int i = this.f15401f;
        if (i != 0 && i != 1 && i != 2 && i != 5) {
            throw new IOException("opCode is not valid");
        }
        int i2 = this.f15402g;
        if (i2 != 0 && i2 != 1) {
            throw new IOException("rd is not valid");
        }
        int i3 = this.f15404i;
        if (i3 != 1 && i3 != 28 && i3 != 5 && i3 != 16) {
            throw new IOException("recordType is not valid");
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        dataOutputStream.writeShort(this.f15400e);
        dataOutputStream.writeByte((this.f15401f << 3) + this.f15402g);
        dataOutputStream.writeByte(0);
        dataOutputStream.writeByte(0);
        dataOutputStream.writeByte(1);
        dataOutputStream.writeByte(0);
        dataOutputStream.writeByte(0);
        dataOutputStream.writeByte(0);
        dataOutputStream.writeByte(0);
        dataOutputStream.writeByte(0);
        dataOutputStream.writeByte(0);
        for (String str2 : this.f15405j.split("[.。．｡]")) {
            if (str2.length() > 63) {
                throw new IOException("host part is too long");
            }
            byte[] bytes = IDN.toASCII(str2).getBytes();
            dataOutputStream.write(bytes.length);
            dataOutputStream.write(bytes, 0, bytes.length);
        }
        dataOutputStream.writeByte(0);
        dataOutputStream.writeByte(0);
        dataOutputStream.writeByte(this.f15404i);
        dataOutputStream.writeByte(0);
        dataOutputStream.writeByte(1);
        return byteArrayOutputStream.toByteArray();
    }
}
