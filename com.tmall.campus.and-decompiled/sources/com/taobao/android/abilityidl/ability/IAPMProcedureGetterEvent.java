package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.ErrorResult;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: APM.kt */
/* JADX INFO: loaded from: classes6.dex */
public interface IAPMProcedureGetterEvent extends IAbilityCallback {

    /* JADX INFO: compiled from: APM.kt */
    public static final class DefaultImpls {
        public static void onError(@NotNull IAPMProcedureGetterEvent iAPMProcedureGetterEvent, @NotNull ErrorResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            IAbilityCallback.DefaultImpls.onError(iAPMProcedureGetterEvent, result);
        }
    }

    void onResult(@NotNull APMProcedureResult aPMProcedureResult);
}
