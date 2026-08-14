package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.ErrorResult;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: Detail.kt */
/* JADX INFO: loaded from: classes6.dex */
public interface IDetailEvents extends IAbilityCallback {

    /* JADX INFO: compiled from: Detail.kt */
    public static final class DefaultImpls {
        public static void onError(@NotNull IDetailEvents iDetailEvents, @NotNull ErrorResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            IAbilityCallback.DefaultImpls.onError(iDetailEvents, result);
        }
    }

    void onFailed(@NotNull DetailError detailError);

    void onSuccess(@NotNull DetailResult detailResult);
}
