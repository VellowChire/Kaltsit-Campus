package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.ErrorResult;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: WidgetService.kt */
/* JADX INFO: loaded from: classes6.dex */
public interface IWidgetServiceEditEvents extends IAbilityCallback {

    /* JADX INFO: compiled from: WidgetService.kt */
    public static final class DefaultImpls {
        public static void onError(@NotNull IWidgetServiceEditEvents iWidgetServiceEditEvents, @NotNull ErrorResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            IAbilityCallback.DefaultImpls.onError(iWidgetServiceEditEvents, result);
        }
    }

    void onSuccess(@NotNull WidgetServiceEditSuccessResult widgetServiceEditSuccessResult);
}
