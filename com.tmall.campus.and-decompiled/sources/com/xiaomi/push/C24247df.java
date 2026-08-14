package com.xiaomi.push;

import com.xiaomi.channel.commonutils.logger.LoggerInterface;

/* JADX INFO: renamed from: com.xiaomi.push.df */
/* JADX INFO: loaded from: classes8.dex */
public class C24247df implements LoggerInterface {

    /* JADX INFO: renamed from: a */
    public LoggerInterface f76305a;

    /* JADX INFO: renamed from: b */
    public LoggerInterface f76306b;

    public C24247df(LoggerInterface loggerInterface, LoggerInterface loggerInterface2) {
        this.f76305a = loggerInterface;
        this.f76306b = loggerInterface2;
    }

    @Override // com.xiaomi.channel.commonutils.logger.LoggerInterface
    public void log(String str) {
        LoggerInterface loggerInterface = this.f76305a;
        if (loggerInterface != null) {
            loggerInterface.log(str);
        }
        LoggerInterface loggerInterface2 = this.f76306b;
        if (loggerInterface2 != null) {
            loggerInterface2.log(str);
        }
    }

    @Override // com.xiaomi.channel.commonutils.logger.LoggerInterface
    public void log(String str, Throwable th) {
        LoggerInterface loggerInterface = this.f76305a;
        if (loggerInterface != null) {
            loggerInterface.log(str, th);
        }
        LoggerInterface loggerInterface2 = this.f76306b;
        if (loggerInterface2 != null) {
            loggerInterface2.log(str, th);
        }
    }
}
