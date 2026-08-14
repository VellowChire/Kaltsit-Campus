package com.taobao.android.dinamicx_v4.loader;

import android.util.SparseArray;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.template.loader.binary.DXCodeReader;

/* JADX INFO: loaded from: classes6.dex */
public class DXConstantSectionLoader implements ISectionLoader {
    private SparseArray<Object> constantContent;
    private DXIndexSectionLoader indexSectionLoader;

    public DXConstantSectionLoader(DXIndexSectionLoader dXIndexSectionLoader) {
        this.indexSectionLoader = dXIndexSectionLoader;
    }

    @Override // com.taobao.android.dinamicx_v4.loader.ISectionLoader
    public boolean loadFromBuffer(DXCodeReader dXCodeReader, DXRuntimeContext dXRuntimeContext) {
        String str;
        dXCodeReader.seek(this.indexSectionLoader.getConstantStart());
        int i = dXCodeReader.readInt();
        for (int i2 = 0; i2 < i; i2++) {
            short s = dXCodeReader.readShort();
            if (s == 4) {
                int strLen = readStrLen(dXCodeReader);
                if (strLen > 0) {
                    str = new String(dXCodeReader.getCode(), dXCodeReader.getPos(), strLen);
                    dXCodeReader.seek(dXCodeReader.getPos() + strLen);
                } else if (strLen == 0) {
                    str = "";
                } else {
                    throw new DXLoaderException("字符串长度有问题: " + strLen);
                }
                if (this.constantContent == null) {
                    this.constantContent = new SparseArray<>();
                }
                this.constantContent.put(i2, str);
            } else {
                throw new DXLoaderException("不认识的常量类型" + ((int) s));
            }
        }
        return true;
    }

    private int readStrLen(DXCodeReader dXCodeReader) {
        byte b = dXCodeReader.readByte();
        if (b >= 0 && b <= 125) {
            return b;
        }
        if (b == 126) {
            return dXCodeReader.readShort();
        }
        if (b == 127) {
            return dXCodeReader.readInt();
        }
        if (DinamicXEngine.isDebug()) {
            throw new DXLoaderException("字符串过长, 已经超出最大长度2147483647");
        }
        return -1;
    }

    public SparseArray<Object> getConstantContent() {
        return this.constantContent;
    }

    public String getStringByIndex(int i) {
        SparseArray<Object> sparseArray = this.constantContent;
        if (sparseArray == null) {
            return null;
        }
        return String.valueOf(sparseArray.valueAt(i));
    }
}
