package com.google.common.base;

/* JADX INFO: loaded from: classes4.dex */
public interface PatternCompiler {
    CommonPattern compile(String str);

    boolean isPcreLike();
}
