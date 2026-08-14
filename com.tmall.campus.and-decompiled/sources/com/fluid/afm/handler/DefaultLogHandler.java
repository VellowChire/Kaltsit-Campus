package com.fluid.afm.handler;

import android.util.Log;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes4.dex */
public class DefaultLogHandler implements LogHandler {
    @Override // com.fluid.afm.handler.LogHandler
    /* JADX INFO: renamed from: i */
    public void mo55706i(String str, String str2) {
        Log.i(str, str2);
    }

    @Override // com.fluid.afm.handler.LogHandler
    /* JADX INFO: renamed from: e */
    public void mo55703e(String str, String str2) {
        Log.e(str, str2);
    }

    @Override // com.fluid.afm.handler.LogHandler
    /* JADX INFO: renamed from: e */
    public void mo55705e(String str, Throwable th) {
        Log.e(str, th.toString());
    }

    @Override // com.fluid.afm.handler.LogHandler
    /* JADX INFO: renamed from: e */
    public void mo55704e(String str, String str2, Throwable th) {
        Log.e(str, str2 + SymbolExpUtil.SYMBOL_COLON, th);
    }

    @Override // com.fluid.afm.handler.LogHandler
    /* JADX INFO: renamed from: d */
    public void mo55702d(String str, String str2) {
        Log.d(str, str2);
    }

    @Override // com.fluid.afm.handler.LogHandler
    /* JADX INFO: renamed from: v */
    public void mo55707v(String str, String str2) {
        Log.v(str, str2);
    }

    @Override // com.fluid.afm.handler.LogHandler
    /* JADX INFO: renamed from: w */
    public void mo55708w(String str, String str2) {
        Log.w(str, str2);
    }

    @Override // com.fluid.afm.handler.LogHandler
    /* JADX INFO: renamed from: w */
    public void mo55709w(String str, Throwable th) {
        Log.w(str, th);
    }
}
