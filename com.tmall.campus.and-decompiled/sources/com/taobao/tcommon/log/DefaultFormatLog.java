package com.taobao.tcommon.log;

import android.util.Log;

/* JADX INFO: loaded from: classes6.dex */
public class DefaultFormatLog extends FastFormatLog {
    public int mMinLevel = 5;

    @Override // com.taobao.tcommon.log.FormatLog
    public boolean isLoggable(int i) {
        return i >= this.mMinLevel;
    }

    @Override // com.taobao.tcommon.log.FormatLog
    /* JADX INFO: renamed from: d */
    public void mo78592d(String str, String str2, Object... objArr) {
        Log.d(str, fastFormat(str2, objArr));
    }

    @Override // com.taobao.tcommon.log.FormatLog
    /* JADX INFO: renamed from: i */
    public void mo78595i(String str, String str2, Object... objArr) {
        Log.i(str, fastFormat(str2, objArr));
    }

    @Override // com.taobao.tcommon.log.FormatLog
    /* JADX INFO: renamed from: w */
    public void mo78596w(String str, String str2, Object... objArr) {
        Log.w(str, fastFormat(str2, objArr));
    }

    @Override // com.taobao.tcommon.log.FormatLog
    /* JADX INFO: renamed from: e */
    public void mo78594e(String str, String str2, Object... objArr) {
        Log.e(str, fastFormat(str2, objArr));
    }

    @Override // com.taobao.tcommon.log.FormatLog
    /* JADX INFO: renamed from: e */
    public void mo78593e(int i, String str, String str2) {
        Log.e(str, str2);
    }
}
