package com.taobao.android.dxcommon.func;

import com.taobao.android.dinamicx.template.loader.binary.DXCodeReader;
import com.taobao.android.dxcommon.DXConstantSectionLoader;
import com.taobao.android.dxcommon.expression.DXExprException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXFuncIndexToNameSectionLoader {
    private DXConstantSectionLoader constantSectionLoader;
    Map<String, Short> funNameToIndexMap;
    private int len;
    private int start;

    public DXFuncIndexToNameSectionLoader(DXConstantSectionLoader dXConstantSectionLoader) {
        this.constantSectionLoader = dXConstantSectionLoader;
    }

    public void setStart(int i) {
        this.start = i;
    }

    public void setLen(int i) {
        this.len = i;
    }

    public boolean loadFromBuffer(DXCodeReader dXCodeReader) {
        dXCodeReader.seek(this.start);
        short s = dXCodeReader.readShort();
        if (s > 0) {
            this.funNameToIndexMap = new HashMap();
            for (int i = 0; i < s; i++) {
                short s2 = dXCodeReader.readShort();
                this.funNameToIndexMap.put(this.constantSectionLoader.getStringByIndex(dXCodeReader.readInt()), Short.valueOf(s2));
            }
        }
        if (dXCodeReader.getPos() - this.start == this.len) {
            return true;
        }
        throw new DXExprException("DXFuncIndexToNameSectionLoader 长度无法对上");
    }

    public Map<String, Short> getFunNameToIndexMap() {
        return this.funNameToIndexMap;
    }
}
