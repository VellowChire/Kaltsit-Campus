package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.ErrorResult;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: SharePannel.kt */
/* JADX INFO: loaded from: classes6.dex */
public interface ISharePannelOpenEvent extends IAbilityCallback {

    /* JADX INFO: compiled from: SharePannel.kt */
    public static final class DefaultImpls {
        public static void onError(@NotNull ISharePannelOpenEvent iSharePannelOpenEvent, @NotNull ErrorResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            IAbilityCallback.DefaultImpls.onError(iSharePannelOpenEvent, result);
        }
    }

    void onCancel(@NotNull String str);

    void onFail(@NotNull String str);

    void onSuccess(@NotNull String str);
}
