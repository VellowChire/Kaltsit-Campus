package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.ErrorResult;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: NextRPC.kt */
/* JADX INFO: loaded from: classes6.dex */
public interface INextRPCRequestNextRPCEvents extends IAbilityCallback {

    /* JADX INFO: compiled from: NextRPC.kt */
    public static final class DefaultImpls {
        public static void onError(@NotNull INextRPCRequestNextRPCEvents iNextRPCRequestNextRPCEvents, @NotNull ErrorResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            IAbilityCallback.DefaultImpls.onError(iNextRPCRequestNextRPCEvents, result);
        }
    }

    void onCreateRequest(@NotNull NextRPCRequest nextRPCRequest);

    void onFailure(@NotNull NextRPCReceiveDataResult nextRPCReceiveDataResult);

    void onFinish(@NotNull NextRPCFinishResult nextRPCFinishResult);

    void onReceiveAttachedResponse(@NotNull NextRPCReceiveDataResult nextRPCReceiveDataResult);

    void onReceiveData(@NotNull NextRPCReceiveDataResult nextRPCReceiveDataResult);
}
