package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.ErrorResult;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: HTTPRequest.kt */
/* JADX INFO: loaded from: classes6.dex */
public interface IHTTPRequestRequestEvents extends IAbilityCallback {

    /* JADX INFO: compiled from: HTTPRequest.kt */
    public static final class DefaultImpls {
        public static void onError(@NotNull IHTTPRequestRequestEvents iHTTPRequestRequestEvents, @NotNull ErrorResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            IAbilityCallback.DefaultImpls.onError(iHTTPRequestRequestEvents, result);
        }
    }

    void onClose();

    void onFail(@NotNull HTTPRequestFailResult hTTPRequestFailResult);

    void onSuccess(@NotNull HTTPRequestResponseResult hTTPRequestResponseResult);
}
