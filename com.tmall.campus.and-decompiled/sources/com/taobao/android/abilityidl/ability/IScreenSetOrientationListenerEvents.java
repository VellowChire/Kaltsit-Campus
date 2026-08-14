package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.ErrorResult;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: Screen.kt */
/* JADX INFO: loaded from: classes6.dex */
public interface IScreenSetOrientationListenerEvents extends IAbilityCallback {

    /* JADX INFO: compiled from: Screen.kt */
    public static final class DefaultImpls {
        public static void onError(@NotNull IScreenSetOrientationListenerEvents iScreenSetOrientationListenerEvents, @NotNull ErrorResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            IAbilityCallback.DefaultImpls.onError(iScreenSetOrientationListenerEvents, result);
        }
    }

    void onChange(@NotNull ScreenOrientationChangeResult screenOrientationChangeResult);
}
