package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.ErrorResult;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: Navigator.kt */
/* JADX INFO: loaded from: classes6.dex */
public interface INavigatorOpenExternalURLEvents extends IAbilityCallback {

    /* JADX INFO: compiled from: Navigator.kt */
    public static final class DefaultImpls {
        public static void onError(@NotNull INavigatorOpenExternalURLEvents iNavigatorOpenExternalURLEvents, @NotNull ErrorResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            IAbilityCallback.DefaultImpls.onError(iNavigatorOpenExternalURLEvents, result);
        }
    }

    void onFailure(@NotNull NavigatorFailureResult navigatorFailureResult);

    void onSuccess();
}
