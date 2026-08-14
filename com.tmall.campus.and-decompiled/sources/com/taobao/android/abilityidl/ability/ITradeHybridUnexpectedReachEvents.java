package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.ErrorResult;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: TradeHybrid.kt */
/* JADX INFO: loaded from: classes6.dex */
public interface ITradeHybridUnexpectedReachEvents extends IAbilityCallback {

    /* JADX INFO: compiled from: TradeHybrid.kt */
    public static final class DefaultImpls {
        public static void onError(@NotNull ITradeHybridUnexpectedReachEvents iTradeHybridUnexpectedReachEvents, @NotNull ErrorResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            IAbilityCallback.DefaultImpls.onError(iTradeHybridUnexpectedReachEvents, result);
        }
    }

    void onFailure(@NotNull TradeHybridFailureResult tradeHybridFailureResult);

    void onSuccess(@NotNull TradeHybridSuccessResult tradeHybridSuccessResult);
}
