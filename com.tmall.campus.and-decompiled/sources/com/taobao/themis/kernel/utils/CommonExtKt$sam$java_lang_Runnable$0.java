package com.taobao.themis.kernel.utils;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: CommonExt.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86444k = 3, m86445mv = {1, 6, 0}, m86447xi = 48)
public final class CommonExtKt$sam$java_lang_Runnable$0 implements Runnable {
    public final /* synthetic */ Function0 function;

    public CommonExtKt$sam$java_lang_Runnable$0(Function0 function0) {
        this.function = function0;
    }

    @Override // java.lang.Runnable
    public final /* synthetic */ void run() {
        this.function.invoke();
    }
}
