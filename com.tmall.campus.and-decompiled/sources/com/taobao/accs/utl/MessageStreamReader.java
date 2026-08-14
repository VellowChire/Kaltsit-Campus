package com.taobao.accs.utl;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class MessageStreamReader extends ByteArrayInputStream {
    public MessageStreamReader(byte[] bArr) {
        super(bArr);
    }

    public int readByte() {
        return read() & 255;
    }

    public int readShort() {
        return (readByte() << 8) | readByte();
    }

    public int readInt() {
        return (readShort() << 16) | readShort();
    }

    public long readLong() {
        return (((long) readInt()) << 32) | ((long) readInt());
    }

    public String readString(int i) throws IOException {
        byte[] bArr = new byte[i];
        int i2 = read(bArr);
        if (i2 == i) {
            return new String(bArr, SymbolExpUtil.CHARSET_UTF8);
        }
        throw new IOException("read len not match. ask for " + i + " but read for " + i2);
    }

    public String readAllString() throws IOException {
        return new String(readAll(), SymbolExpUtil.CHARSET_UTF8);
    }

    public byte[] readAll() throws IOException {
        byte[] bArr = new byte[available()];
        read(bArr);
        return bArr;
    }
}
