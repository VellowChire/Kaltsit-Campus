package com.alibaba.appmonitor.offline;

import com.alibaba.analytics.core.p032db.annotation.Column;
import com.alibaba.analytics.core.p032db.annotation.TableName;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: loaded from: classes2.dex */
@TableName("counter_temp")
public class TempCounter extends TempEvent {

    @Column("arg")
    public String arg;

    @Column("value")
    public double value;

    public TempCounter(String str, String str2, String str3, double d, String str4, String str5) {
        super(str, str2, str4, str5);
        this.arg = str3;
        this.value = d;
    }

    public TempCounter() {
    }

    @Override // com.alibaba.appmonitor.offline.TempEvent
    public String toString() {
        return "TempCounter{arg='" + this.arg + DinamicTokenizer.TokenSQ + ", value=" + this.value + DinamicTokenizer.TokenRBR;
    }
}
