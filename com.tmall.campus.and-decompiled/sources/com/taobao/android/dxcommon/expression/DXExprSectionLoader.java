package com.taobao.android.dxcommon.expression;

import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.taobao.android.dinamicx.template.loader.binary.DXCodeReader;
import com.taobao.android.dinamicx_v4.loader.DXLoaderException;

/* JADX INFO: loaded from: classes6.dex */
public class DXExprSectionLoader {
    private static final int MAGIC_NUMBER_SIZE = 4;
    private static final int SECTION_COUNT_OFFSET = 4;
    private static final int SECTION_INDEX_OFFSET = 8;
    private SparseArray<byte[]> exprGroupArray;
    private int exprStart;
    private int sectionLen;

    public void setExprStart(int i) {
        this.exprStart = i;
    }

    public void setSectionLen(int i) {
        this.sectionLen = i;
    }

    @Nullable
    public SparseArray<byte[]> getExprGroupArray() {
        return this.exprGroupArray;
    }

    public boolean loadFromBuffer(DXCodeReader dXCodeReader) {
        dXCodeReader.seek(this.exprStart);
        try {
            checkValid(dXCodeReader, this.exprStart, this.sectionLen);
            decode(dXCodeReader, this.exprStart);
            return true;
        } catch (Exception e) {
            throw new DXLoaderException("error load expr " + e.getMessage());
        }
    }

    private void decode(DXCodeReader dXCodeReader, int i) {
        dXCodeReader.seek(i + 8);
        int i2 = i + 12 + (dXCodeReader.readInt() * 12);
        dXCodeReader.seek(i2);
        int i3 = dXCodeReader.readInt();
        if (i3 == 0) {
            return;
        }
        this.exprGroupArray = new SparseArray<>();
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = i4 * 8;
            dXCodeReader.seek(i2 + 4 + i5);
            int i6 = dXCodeReader.readInt();
            dXCodeReader.seek(i2 + 8 + i5);
            int i7 = i6 + i;
            this.exprGroupArray.put(i4, dXCodeReader.getSubBytes(i7, dXCodeReader.readInt() + i7));
        }
    }

    private void checkValid(DXCodeReader dXCodeReader, int i, int i2) {
        dXCodeReader.seek(i);
        if (dXCodeReader.readInt() != 5566) {
            throw new DXLoaderException("Invalid binary, invalid magic number");
        }
        int i3 = dXCodeReader.readInt();
        if (i3 <= i2) {
            return;
        }
        throw new DXLoaderException("Invalid binary, offset: " + i + "+ fileLen: " + i3 + " > bytes.length: " + i2);
    }
}
