package org.android.agoo.assist.common;

import android.content.Context;
import org.android.agoo.assist.filter.Operator;

/* JADX INFO: loaded from: classes8.dex */
public class PhoneType {
    public final String msgSource;
    public final Operator operator;
    public final String tokenType;

    public PhoneType(String str, String str2, Operator operator) {
        this.msgSource = str;
        this.tokenType = str2;
        this.operator = operator;
    }

    public void init(Context context) {
        this.operator.init(context);
    }

    public String getMsgSource() {
        return this.msgSource;
    }

    public String getTokenType() {
        return this.tokenType;
    }

    public Operator getOperator() {
        return this.operator;
    }
}
