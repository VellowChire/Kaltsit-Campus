package com.taobao.android;

/* JADX INFO: loaded from: classes6.dex */
public interface AliImageStrategyConfigBuilderInterface {

    public enum AliSizeLimitType {
        WIDTH_LIMIT,
        HEIGHT_LIMIT,
        ALL_LIMIT
    }

    Object build();

    AliImageStrategyConfigBuilderInterface setSizeLimitType(AliSizeLimitType limitType);
}
