package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.ErrorResult;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: GeneralSetting.kt */
/* JADX INFO: loaded from: classes6.dex */
public interface IGeneralSettingChangeListenerEvents extends IAbilityCallback {

    /* JADX INFO: compiled from: GeneralSetting.kt */
    public static final class DefaultImpls {
        public static void onError(@NotNull IGeneralSettingChangeListenerEvents iGeneralSettingChangeListenerEvents, @NotNull ErrorResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            IAbilityCallback.DefaultImpls.onError(iGeneralSettingChangeListenerEvents, result);
        }
    }

    void onChange(@NotNull GeneralSettingOnChangeData generalSettingOnChangeData);
}
