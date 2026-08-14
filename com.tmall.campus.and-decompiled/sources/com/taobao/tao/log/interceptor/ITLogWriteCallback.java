package com.taobao.tao.log.interceptor;

import com.taobao.tao.log.LogCategory;
import com.taobao.tao.log.LogLevel;

/* JADX INFO: loaded from: classes6.dex */
public interface ITLogWriteCallback {
    void onLogWrite(long time, long pid, long tid, LogLevel logLevel, LogCategory category, String module, String tag, String content);
}
