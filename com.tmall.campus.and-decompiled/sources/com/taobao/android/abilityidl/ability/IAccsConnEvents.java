package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.ErrorResult;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: Accs.kt */
/* JADX INFO: loaded from: classes6.dex */
public interface IAccsConnEvents extends IAbilityCallback {

    /* JADX INFO: compiled from: Accs.kt */
    public static final class DefaultImpls {
        public static void onError(@NotNull IAccsConnEvents iAccsConnEvents, @NotNull ErrorResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            IAbilityCallback.DefaultImpls.onError(iAccsConnEvents, result);
        }
    }

    void onConnectFail(@NotNull AccsConnectFailResult accsConnectFailResult);

    void onConnected(@NotNull AccsConnectCommonResult accsConnectCommonResult);

    void onDisconnected(@NotNull AccsConnectCommonResult accsConnectCommonResult);

    void onListenerKey(@NotNull AccsListenerKeyResult accsListenerKeyResult);
}
