package com.fluid.afm.span;

/* JADX INFO: loaded from: classes4.dex */
public interface IClickableSpan {
    int getBottom();

    int getTop();

    String getType();

    String getUrl();

    default String getLiteral() {
        return "";
    }
}
