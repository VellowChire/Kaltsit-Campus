package com.alibaba.appmonitor.offline;

import com.alibaba.analytics.core.p032db.annotation.Column;
import com.alibaba.analytics.core.p032db.annotation.TableName;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: loaded from: classes2.dex */
@TableName("alarm_temp")
public class TempAlarm extends TempEvent {

    @Column("arg")
    public String arg;

    @Column("err_code")
    public String errCode;

    @Column("err_msg")
    public String errMsg;

    @Column("success")
    public String success;

    public TempAlarm() {
    }

    public TempAlarm(String str, String str2, String str3, String str4, String str5, boolean z, String str6, String str7) {
        super(str, str2, str6, str7);
        this.arg = str3;
        this.errCode = str4;
        this.errMsg = str5;
        this.success = z ? "1" : "0";
    }

    public boolean isSuccessEvent() {
        return "1".equalsIgnoreCase(this.success);
    }

    @Override // com.alibaba.appmonitor.offline.TempEvent
    public String toString() {
        return "TempAlarm{ module='" + this.module + DinamicTokenizer.TokenSQ + ", monitorPoint='" + this.monitorPoint + DinamicTokenizer.TokenSQ + ", commitTime=" + this.commitTime + ", access='" + this.access + DinamicTokenizer.TokenSQ + ", accessSubType='" + this.accessSubType + DinamicTokenizer.TokenSQ + ", arg='" + this.arg + DinamicTokenizer.TokenSQ + ", errCode='" + this.errCode + DinamicTokenizer.TokenSQ + ", errMsg='" + this.errMsg + DinamicTokenizer.TokenSQ + ", success='" + this.success + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }
}
