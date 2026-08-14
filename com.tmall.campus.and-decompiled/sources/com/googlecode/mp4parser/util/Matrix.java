package com.googlecode.mp4parser.util;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class Matrix {

    /* JADX INFO: renamed from: a */
    public double f52582a;

    /* JADX INFO: renamed from: b */
    public double f52583b;

    /* JADX INFO: renamed from: c */
    public double f52584c;

    /* JADX INFO: renamed from: d */
    public double f52585d;

    /* JADX INFO: renamed from: tx */
    public double f52586tx;

    /* JADX INFO: renamed from: ty */
    public double f52587ty;

    /* JADX INFO: renamed from: u */
    public double f52588u;

    /* JADX INFO: renamed from: v */
    public double f52589v;

    /* JADX INFO: renamed from: w */
    public double f52590w;
    public static final Matrix ROTATE_0 = new Matrix(1.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d);
    public static final Matrix ROTATE_90 = new Matrix(0.0d, 1.0d, -1.0d, 0.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d);
    public static final Matrix ROTATE_180 = new Matrix(-1.0d, 0.0d, 0.0d, -1.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d);
    public static final Matrix ROTATE_270 = new Matrix(0.0d, -1.0d, 1.0d, 0.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d);

    public Matrix(double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9) {
        this.f52588u = d5;
        this.f52589v = d6;
        this.f52590w = d7;
        this.f52582a = d;
        this.f52583b = d2;
        this.f52584c = d3;
        this.f52585d = d4;
        this.f52586tx = d8;
        this.f52587ty = d9;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Matrix matrix = (Matrix) obj;
        return Double.compare(matrix.f52582a, this.f52582a) == 0 && Double.compare(matrix.f52583b, this.f52583b) == 0 && Double.compare(matrix.f52584c, this.f52584c) == 0 && Double.compare(matrix.f52585d, this.f52585d) == 0 && Double.compare(matrix.f52586tx, this.f52586tx) == 0 && Double.compare(matrix.f52587ty, this.f52587ty) == 0 && Double.compare(matrix.f52588u, this.f52588u) == 0 && Double.compare(matrix.f52589v, this.f52589v) == 0 && Double.compare(matrix.f52590w, this.f52590w) == 0;
    }

    public int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.f52588u);
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.f52589v);
        int i = (((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) * 31) + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)));
        long jDoubleToLongBits3 = Double.doubleToLongBits(this.f52590w);
        int i2 = (i * 31) + ((int) (jDoubleToLongBits3 ^ (jDoubleToLongBits3 >>> 32)));
        long jDoubleToLongBits4 = Double.doubleToLongBits(this.f52582a);
        int i3 = (i2 * 31) + ((int) (jDoubleToLongBits4 ^ (jDoubleToLongBits4 >>> 32)));
        long jDoubleToLongBits5 = Double.doubleToLongBits(this.f52583b);
        int i4 = (i3 * 31) + ((int) (jDoubleToLongBits5 ^ (jDoubleToLongBits5 >>> 32)));
        long jDoubleToLongBits6 = Double.doubleToLongBits(this.f52584c);
        int i5 = (i4 * 31) + ((int) (jDoubleToLongBits6 ^ (jDoubleToLongBits6 >>> 32)));
        long jDoubleToLongBits7 = Double.doubleToLongBits(this.f52585d);
        int i6 = (i5 * 31) + ((int) (jDoubleToLongBits7 ^ (jDoubleToLongBits7 >>> 32)));
        long jDoubleToLongBits8 = Double.doubleToLongBits(this.f52586tx);
        int i7 = (i6 * 31) + ((int) (jDoubleToLongBits8 ^ (jDoubleToLongBits8 >>> 32)));
        long jDoubleToLongBits9 = Double.doubleToLongBits(this.f52587ty);
        return (i7 * 31) + ((int) ((jDoubleToLongBits9 >>> 32) ^ jDoubleToLongBits9));
    }

    public String toString() {
        if (equals(ROTATE_0)) {
            return "Rotate 0°";
        }
        if (equals(ROTATE_90)) {
            return "Rotate 90°";
        }
        if (equals(ROTATE_180)) {
            return "Rotate 180°";
        }
        if (equals(ROTATE_270)) {
            return "Rotate 270°";
        }
        return "Matrix{u=" + this.f52588u + ", v=" + this.f52589v + ", w=" + this.f52590w + ", a=" + this.f52582a + ", b=" + this.f52583b + ", c=" + this.f52584c + ", d=" + this.f52585d + ", tx=" + this.f52586tx + ", ty=" + this.f52587ty + DinamicTokenizer.TokenRBR;
    }

    public static Matrix fromFileOrder(double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9) {
        return new Matrix(d, d2, d4, d5, d3, d6, d9, d7, d8);
    }

    public static Matrix fromByteBuffer(ByteBuffer byteBuffer) {
        return fromFileOrder(IsoTypeReader.readFixedPoint1616(byteBuffer), IsoTypeReader.readFixedPoint1616(byteBuffer), IsoTypeReader.readFixedPoint0230(byteBuffer), IsoTypeReader.readFixedPoint1616(byteBuffer), IsoTypeReader.readFixedPoint1616(byteBuffer), IsoTypeReader.readFixedPoint0230(byteBuffer), IsoTypeReader.readFixedPoint1616(byteBuffer), IsoTypeReader.readFixedPoint1616(byteBuffer), IsoTypeReader.readFixedPoint0230(byteBuffer));
    }

    public void getContent(ByteBuffer byteBuffer) {
        IsoTypeWriter.writeFixedPoint1616(byteBuffer, this.f52582a);
        IsoTypeWriter.writeFixedPoint1616(byteBuffer, this.f52583b);
        IsoTypeWriter.writeFixedPoint0230(byteBuffer, this.f52588u);
        IsoTypeWriter.writeFixedPoint1616(byteBuffer, this.f52584c);
        IsoTypeWriter.writeFixedPoint1616(byteBuffer, this.f52585d);
        IsoTypeWriter.writeFixedPoint0230(byteBuffer, this.f52589v);
        IsoTypeWriter.writeFixedPoint1616(byteBuffer, this.f52586tx);
        IsoTypeWriter.writeFixedPoint1616(byteBuffer, this.f52587ty);
        IsoTypeWriter.writeFixedPoint0230(byteBuffer, this.f52590w);
    }
}
