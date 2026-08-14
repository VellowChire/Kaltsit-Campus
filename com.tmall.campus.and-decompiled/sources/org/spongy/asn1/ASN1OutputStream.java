package org.spongy.asn1;

import com.mxchip.nordicscanner.ScanResult;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes8.dex */
public class ASN1OutputStream {

    /* JADX INFO: renamed from: os */
    public OutputStream f78681os;

    public ASN1OutputStream(OutputStream outputStream) {
        this.f78681os = outputStream;
    }

    public void writeLength(int i) throws IOException {
        if (i > 127) {
            int i2 = i;
            int i3 = 1;
            while (true) {
                i2 >>>= 8;
                if (i2 == 0) {
                    break;
                } else {
                    i3++;
                }
            }
            write((byte) (i3 | 128));
            for (int i4 = (i3 - 1) * 8; i4 >= 0; i4 -= 8) {
                write((byte) (i >> i4));
            }
            return;
        }
        write((byte) i);
    }

    public void write(int i) throws IOException {
        this.f78681os.write(i);
    }

    public void write(byte[] bArr) throws IOException {
        this.f78681os.write(bArr);
    }

    public void write(byte[] bArr, int i, int i2) throws IOException {
        this.f78681os.write(bArr, i, i2);
    }

    public void writeEncoded(int i, byte[] bArr) throws IOException {
        write(i);
        writeLength(bArr.length);
        write(bArr);
    }

    public void writeTag(int i, int i2) throws IOException {
        if (i2 < 31) {
            write(i | i2);
            return;
        }
        write(i | 31);
        if (i2 < 128) {
            write(i2);
            return;
        }
        byte[] bArr = new byte[5];
        int i3 = 4;
        bArr[4] = (byte) (i2 & ScanResult.TX_POWER_NOT_PRESENT);
        do {
            i2 >>= 7;
            i3--;
            bArr[i3] = (byte) ((i2 & ScanResult.TX_POWER_NOT_PRESENT) | 128);
        } while (i2 > 127);
        write(bArr, i3, 5 - i3);
    }

    public void writeEncoded(int i, int i2, byte[] bArr) throws IOException {
        writeTag(i, i2);
        writeLength(bArr.length);
        write(bArr);
    }

    public void writeObject(ASN1Encodable aSN1Encodable) throws IOException {
        if (aSN1Encodable != null) {
            aSN1Encodable.toASN1Primitive().encode(this);
            return;
        }
        throw new IOException("null object detected");
    }

    public void writeImplicitObject(ASN1Primitive aSN1Primitive) throws IOException {
        if (aSN1Primitive != null) {
            aSN1Primitive.encode(new ImplicitOutputStream(this.f78681os));
            return;
        }
        throw new IOException("null object detected");
    }

    public ASN1OutputStream getDERSubStream() {
        return new DEROutputStream(this.f78681os);
    }

    public ASN1OutputStream getDLSubStream() {
        return new DLOutputStream(this.f78681os);
    }

    public class ImplicitOutputStream extends ASN1OutputStream {
        public boolean first;

        public ImplicitOutputStream(OutputStream outputStream) {
            super(outputStream);
            this.first = true;
        }

        @Override // org.spongy.asn1.ASN1OutputStream
        public void write(int i) throws IOException {
            if (this.first) {
                this.first = false;
            } else {
                super.write(i);
            }
        }
    }
}
