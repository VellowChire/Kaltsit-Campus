package com.taobao.android.dinamicx.template.loader.binary;

import android.util.Log;

/* JADX INFO: loaded from: classes6.dex */
public class DXUiCodeLoader {
    private static final String TAG = "UiCodeLoader_TMTEST";
    private int endPos;

    public boolean loadFromBuffer(String str, int i, DXCodeReader dXCodeReader) {
        boolean z;
        if (dXCodeReader.seekBy(i)) {
            z = true;
        } else {
            Log.e(TAG, "seekBy error:" + i);
            z = false;
        }
        this.endPos = dXCodeReader.getPos();
        return z;
    }

    public int getEndPos() {
        return this.endPos;
    }
}
