package com.tmall.campus.messager.service;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CustomerServiceChatDetailsInterceptor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.messager.service.CustomerServiceChatDetailsInterceptor", m86453f = "CustomerServiceChatDetailsInterceptor.kt", m86454i = {0, 0, 1, 1, 1, 1, 1, 2, 2}, m86455l = {18, 42, 42}, m86456m = "handleRoute", m86457n = {"this", "request", "this", "request", "targetUserId", "bizType", "extensionMap", "this", "request"}, m86458s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1"})
final class CustomerServiceChatDetailsInterceptor$handleRoute$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CustomerServiceChatDetailsInterceptor this$0;

    public CustomerServiceChatDetailsInterceptor$handleRoute$1(CustomerServiceChatDetailsInterceptor customerServiceChatDetailsInterceptor, Continuation<? super CustomerServiceChatDetailsInterceptor$handleRoute$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        throw null;
    }
}
