package io.noties.markwon.html.jsoup.parser;

import mtopsdk.network.impl.ResponseProtocolType;

/* JADX INFO: loaded from: classes8.dex */
public class ParseError {
    private String errorMsg;
    private int pos;

    public ParseError(int i, String str) {
        this.pos = i;
        this.errorMsg = str;
    }

    public ParseError(int i, String str, Object... objArr) {
        this.errorMsg = String.format(str, objArr);
        this.pos = i;
    }

    public String getErrorMessage() {
        return this.errorMsg;
    }

    public int getPosition() {
        return this.pos;
    }

    public String toString() {
        return this.pos + ResponseProtocolType.COMMENT + this.errorMsg;
    }
}
