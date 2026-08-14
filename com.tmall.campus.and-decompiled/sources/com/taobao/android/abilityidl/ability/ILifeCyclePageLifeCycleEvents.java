package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.ErrorResult;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: LifeCycle.kt */
/* JADX INFO: loaded from: classes6.dex */
public interface ILifeCyclePageLifeCycleEvents extends IAbilityCallback {

    /* JADX INFO: compiled from: LifeCycle.kt */
    public static final class DefaultImpls {
        public static void onError(@NotNull ILifeCyclePageLifeCycleEvents iLifeCyclePageLifeCycleEvents, @NotNull ErrorResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            IAbilityCallback.DefaultImpls.onError(iLifeCyclePageLifeCycleEvents, result);
        }
    }

    void onPageAppear(@NotNull LifeCyclePageLifeCycleEventParams lifeCyclePageLifeCycleEventParams);

    void onPageDisappear(@NotNull LifeCyclePageLifeCycleEventParams lifeCyclePageLifeCycleEventParams);
}
