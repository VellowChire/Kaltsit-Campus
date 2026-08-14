package com.taobao.android.dinamicx.template.loader.binary;

import com.taobao.android.dinamicx.DXRuntimeContext;

/* JADX INFO: loaded from: classes6.dex */
public class DXExtensionLoader {
    private static final int VERSION_1 = 1;
    private byte eventChainType = 1;
    private int length;
    private int startPos;
    private int version;

    public void setStartPos(int i) {
        this.startPos = i;
    }

    public void setLength(int i) {
        this.length = i;
    }

    public boolean loadFromBuffer(DXCodeReader dXCodeReader, DXRuntimeContext dXRuntimeContext) {
        dXCodeReader.seek(this.startPos);
        short s = dXCodeReader.readShort();
        this.version = s;
        if (s >= 1) {
            loaderVersion1(dXCodeReader, dXRuntimeContext);
        }
        return true;
    }

    private boolean loaderVersion1(DXCodeReader dXCodeReader, DXRuntimeContext dXRuntimeContext) {
        this.eventChainType = dXCodeReader.readByte();
        return true;
    }

    public byte getEventChainType() {
        return this.eventChainType;
    }
}
