package com.taobao.android.dinamicx.expression.expr_v2;

import com.taobao.android.dinamicx.expression.expr_v2.utils.ByteUtil;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes6.dex */
public class DXExprBinaryDecoder {
    private static final int SECTION_COUNT_OFFSET = 12;
    private static final int SECTION_INDEX_LEN = 12;
    private static final int SECTION_INDEX_OFFSET = 16;
    private static final int SECTION_TYPE_CONST = 1;
    private static final int SECTION_TYPE_HEADER = 0;
    private static final int SECTION_TYPE_OP_CODE = 2;
    private static final int SUPPORT_BINARY_FORMAT = 1;
    private static final boolean VERBOSE = true;
    private byte[] bytes;
    private int constNumber;
    private int[] constOffsets;
    private int constSectionOffset;
    private int exprCount;
    private int[] exprLengths;
    private int[] exprOffsets;
    private int fileLen;
    private int offset;

    public void init(byte[] bArr, int i) {
        this.bytes = bArr;
        this.offset = i;
        checkValid();
        int iB4toi = ByteUtil.b4toi(bArr, i + 12);
        int i2 = 0;
        while (true) {
            if (i2 >= iB4toi) {
                break;
            }
            int i3 = i + 16 + (i2 * 12);
            if (ByteUtil.b4toi(bArr, i3) == 1) {
                this.constSectionOffset = ByteUtil.b4toi(bArr, i3 + 4);
                break;
            }
            i2++;
        }
        if (this.constSectionOffset == 0) {
            throw new IllegalArgumentException("Invalid binary, no const section");
        }
        int i4 = i + 16 + (iB4toi * 12);
        int iB4toi2 = ByteUtil.b4toi(bArr, i4);
        this.exprCount = iB4toi2;
        if (iB4toi2 == 0) {
            throw new IllegalArgumentException("Empty binary, 0 expression");
        }
        this.exprOffsets = new int[iB4toi2];
        this.exprLengths = new int[iB4toi2];
        for (int i5 = 0; i5 < this.exprCount; i5++) {
            int i6 = i5 * 8;
            this.exprOffsets[i5] = ByteUtil.b4toi(bArr, i4 + 4 + i6);
            this.exprLengths[i5] = ByteUtil.b4toi(bArr, i4 + 8 + i6);
        }
        int iB4toi3 = ByteUtil.b4toi(bArr, this.constSectionOffset + i);
        this.constNumber = iB4toi3;
        this.constOffsets = new int[iB4toi3];
        for (int i7 = 0; i7 < this.constNumber; i7++) {
            this.constOffsets[i7] = ByteUtil.b4toi(bArr, this.constSectionOffset + i + 4 + (i7 * 4));
        }
    }

    private void checkValid() {
        if (ByteUtil.b4toi(this.bytes, this.offset) != 1718843492) {
            throw new IllegalArgumentException("Invalid binary, invalid magic number");
        }
        int iB2toi = ByteUtil.b2toi(this.bytes, this.offset + 4);
        if (iB2toi > 1) {
            throw new IllegalArgumentException("Invalid binary, newer format not support: " + iB2toi);
        }
        int iB4toi = ByteUtil.b4toi(this.bytes, this.offset + 8);
        this.fileLen = iB4toi;
        if (this.offset + iB4toi <= this.bytes.length) {
            return;
        }
        throw new IllegalArgumentException("Invalid binary, offset: " + this.offset + "+ fileLen: " + this.fileLen + " > bytes.length: " + this.bytes.length);
    }

    public DXExprVar getConst(int i) {
        int i2 = this.constOffsets[i];
        int iB4toi = ByteUtil.b4toi(this.bytes, this.offset + i2);
        if (iB4toi == 0) {
            return DXExprVar.ofString(new String(this.bytes, this.offset + i2 + 8, ByteUtil.b4toi(this.bytes, (this.offset + i2) + 4) - 1, Charset.forName("UTF-8")));
        }
        throw new IllegalArgumentException("not support const type:" + iB4toi);
    }

    public int getExprOffset(int i) {
        return this.exprOffsets[i] + this.offset;
    }

    public int getExprLength(int i) {
        return this.exprLengths[i];
    }

    public int getConstTableSize() {
        return this.constNumber;
    }

    public int getExprCount() {
        return this.exprCount;
    }

    public byte[] getBytes() {
        return this.bytes;
    }

    public int getOffset() {
        return this.offset;
    }
}
