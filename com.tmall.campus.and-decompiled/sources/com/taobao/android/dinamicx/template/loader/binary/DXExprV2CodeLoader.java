package com.taobao.android.dinamicx.template.loader.binary;

import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.log.DXLog;

/* JADX INFO: loaded from: classes6.dex */
public class DXExprV2CodeLoader {
    private static final String TAG = "DXExprScriptCodeLoader";
    byte[] exprBytes;
    private int length;
    private int startPos;

    public void setStartPos(int i) {
        this.startPos = i;
    }

    public void setLength(int i) {
        this.length = i;
    }

    public boolean loadFromBuffer(DXCodeReader dXCodeReader, DXRuntimeContext dXRuntimeContext) {
        int i = this.length;
        if (i < 0) {
            DXLog.m78473e("读取新表达式相关逻辑失败");
            return false;
        }
        this.exprBytes = new byte[i];
        dXCodeReader.seek(this.startPos);
        for (int i2 = 0; i2 < this.length; i2++) {
            this.exprBytes[i2] = dXCodeReader.readByte();
        }
        return true;
    }

    public byte[] getExprBytes() {
        return this.exprBytes;
    }
}
