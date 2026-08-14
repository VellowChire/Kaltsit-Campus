package com.byazt.bfn;

import com.byazt.p675tg.InterfaceC10114vf;
import java.io.DataInput;
import java.io.IOException;

/* JADX INFO: renamed from: com.byazt.bfn.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1112, 80})
public abstract class AbstractC7188w implements DataInput {

    /* JADX INFO: renamed from: vf */
    public final C7182g f30013vf;

    public AbstractC7188w(C7182g c7182g) {
        this.f30013vf = c7182g;
    }

    @Override // java.io.DataInput
    public int skipBytes(int i) throws IOException {
        return this.f30013vf.skipBytes(i);
    }

    @Override // java.io.DataInput
    public int readUnsignedShort() throws IOException {
        return this.f30013vf.readUnsignedShort();
    }

    @Override // java.io.DataInput
    public int readUnsignedByte() throws IOException {
        return this.f30013vf.readUnsignedByte();
    }

    @Override // java.io.DataInput
    public String readUTF() throws IOException {
        return this.f30013vf.readUTF();
    }

    @Override // java.io.DataInput
    public short readShort() throws IOException {
        return this.f30013vf.readShort();
    }

    @Override // java.io.DataInput
    public long readLong() throws IOException {
        return this.f30013vf.readLong();
    }

    @Override // java.io.DataInput
    public String readLine() throws IOException {
        return this.f30013vf.readLine();
    }

    @Override // java.io.DataInput
    public int readInt() throws IOException {
        return this.f30013vf.readInt();
    }

    @Override // java.io.DataInput
    public void readFully(byte[] bArr, int i, int i2) throws IOException {
        this.f30013vf.readFully(bArr, i, i2);
    }

    @Override // java.io.DataInput
    public void readFully(byte[] bArr) throws IOException {
        this.f30013vf.readFully(bArr);
    }

    @Override // java.io.DataInput
    public float readFloat() throws IOException {
        return this.f30013vf.readFloat();
    }

    @Override // java.io.DataInput
    public double readDouble() throws IOException {
        return this.f30013vf.readDouble();
    }

    @Override // java.io.DataInput
    public char readChar() throws IOException {
        return this.f30013vf.readChar();
    }

    @Override // java.io.DataInput
    public byte readByte() throws IOException {
        return this.f30013vf.readByte();
    }

    @Override // java.io.DataInput
    public boolean readBoolean() throws IOException {
        return this.f30013vf.readBoolean();
    }
}
