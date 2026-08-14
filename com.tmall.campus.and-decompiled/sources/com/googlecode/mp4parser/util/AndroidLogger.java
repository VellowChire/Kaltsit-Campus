package com.googlecode.mp4parser.util;

import android.util.Log;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes4.dex */
public class AndroidLogger extends Logger {
    public String name;

    public AndroidLogger(String str) {
        this.name = str;
    }

    @Override // com.googlecode.mp4parser.util.Logger
    public void logDebug(String str) {
        Log.d("isoparser", String.valueOf(this.name) + SymbolExpUtil.SYMBOL_COLON + str);
    }
}
