package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.ErrorResult;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: Container.kt */
/* JADX INFO: loaded from: classes6.dex */
public interface IContainerTabBarClickInterceptEvents extends IAbilityCallback {

    /* JADX INFO: compiled from: Container.kt */
    public static final class DefaultImpls {
        public static void onError(@NotNull IContainerTabBarClickInterceptEvents iContainerTabBarClickInterceptEvents, @NotNull ErrorResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            IAbilityCallback.DefaultImpls.onError(iContainerTabBarClickInterceptEvents, result);
        }
    }

    void onClick(@NotNull ContainerTabSwitchDetail containerTabSwitchDetail);
}
