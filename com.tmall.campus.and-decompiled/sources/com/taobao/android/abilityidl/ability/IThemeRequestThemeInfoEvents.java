package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.ErrorResult;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: Theme.kt */
/* JADX INFO: loaded from: classes6.dex */
public interface IThemeRequestThemeInfoEvents extends IAbilityCallback {

    /* JADX INFO: compiled from: Theme.kt */
    public static final class DefaultImpls {
        public static void onError(@NotNull IThemeRequestThemeInfoEvents iThemeRequestThemeInfoEvents, @NotNull ErrorResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            IAbilityCallback.DefaultImpls.onError(iThemeRequestThemeInfoEvents, result);
        }
    }

    void onCallback(@NotNull ThemeInfoResult themeInfoResult);
}
