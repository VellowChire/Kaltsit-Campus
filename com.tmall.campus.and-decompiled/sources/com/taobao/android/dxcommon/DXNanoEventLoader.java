package com.taobao.android.dxcommon;

import com.taobao.android.dinamicx.template.loader.binary.DXCodeReader;
import com.taobao.android.dxcommon.expression.DXExprException;
import com.taobao.android.dxcommon.expression.DXExprSectionLoader;
import com.taobao.android.dxcommon.func.DXFuncIndexToNameSectionLoader;
import com.taobao.android.dxcommon.func.DXFuncSectionLoader;

/* JADX INFO: loaded from: classes6.dex */
public class DXNanoEventLoader {
    private int flags;
    private int len;
    private int start;
    private short version;
    DXConstantSectionLoader constantSectionLoader = new DXConstantSectionLoader();
    DXExprSectionLoader dxExprSectionLoader = new DXExprSectionLoader();
    DXFuncSectionLoader dxFuncSectionLoader = new DXFuncSectionLoader(this.constantSectionLoader);
    DXFuncIndexToNameSectionLoader funcIndexToNameSectionLoader = new DXFuncIndexToNameSectionLoader(this.constantSectionLoader);

    public DXConstantSectionLoader getConstantSectionLoader() {
        return this.constantSectionLoader;
    }

    public DXFuncSectionLoader getDxFuncSectionLoader() {
        return this.dxFuncSectionLoader;
    }

    public DXExprSectionLoader getDxExprSectionLoader() {
        return this.dxExprSectionLoader;
    }

    public DXFuncIndexToNameSectionLoader getFuncIndexToNameSectionLoader() {
        return this.funcIndexToNameSectionLoader;
    }

    public void setStart(int i) {
        this.start = i;
    }

    public void setLen(int i) {
        this.len = i;
    }

    public boolean loadFromBuffer(DXCodeReader dXCodeReader) {
        int i = this.start;
        dXCodeReader.seek(i);
        this.version = dXCodeReader.readShort();
        this.flags = dXCodeReader.readInt();
        byte b = dXCodeReader.readByte();
        dXCodeReader.getPos();
        for (int i2 = 0; i2 < b; i2++) {
            byte b2 = dXCodeReader.readByte();
            if (b2 == 0) {
                this.constantSectionLoader.setStartPos(dXCodeReader.readInt() + i);
                this.constantSectionLoader.setLen(dXCodeReader.readInt());
                int pos = dXCodeReader.getPos();
                this.constantSectionLoader.loadFromBuffer(dXCodeReader);
                dXCodeReader.seek(pos);
            } else if (b2 == 1) {
                this.dxFuncSectionLoader.setStart(dXCodeReader.readInt() + i);
                this.dxFuncSectionLoader.setLen(dXCodeReader.readInt());
                int pos2 = dXCodeReader.getPos();
                this.dxFuncSectionLoader.loadFromBuffer(dXCodeReader);
                dXCodeReader.seek(pos2);
            } else if (b2 == 2) {
                this.dxExprSectionLoader.setExprStart(dXCodeReader.readInt() + i);
                this.dxExprSectionLoader.setSectionLen(dXCodeReader.readInt());
                int pos3 = dXCodeReader.getPos();
                this.dxExprSectionLoader.loadFromBuffer(dXCodeReader);
                dXCodeReader.seek(pos3);
            } else if (b2 == 3) {
                this.funcIndexToNameSectionLoader.setStart(dXCodeReader.readInt() + i);
                this.funcIndexToNameSectionLoader.setLen(dXCodeReader.readInt());
                this.funcIndexToNameSectionLoader.loadFromBuffer(dXCodeReader);
            }
        }
        if (this.len == dXCodeReader.getPos() - this.start) {
            return true;
        }
        throw new DXExprException("读取方法区失败，读取的长度跟写入的长度对不上 ");
    }
}
