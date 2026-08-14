package com.taobao.android.abilityidl.abilitynative;

import com.alibaba.ability.result.ErrorResult;
import com.taobao.android.abilityidl.ability.GeneralSettingOnChangeData;
import com.taobao.android.abilityidl.ability.IGeneralSettingChangeListenerEvents;
import kotlin.jvm.JvmDefault;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: MegaGeneralSetting.kt */
/* JADX INFO: loaded from: classes6.dex */
public interface IMegaGeneralSettingChangeListenerEvents extends IGeneralSettingChangeListenerEvents {
    @Override // com.taobao.android.abilityidl.ability.IGeneralSettingChangeListenerEvents
    @JvmDefault
    default void onChange(@NotNull GeneralSettingOnChangeData result) {
        Intrinsics.checkNotNullParameter(result, "result");
    }

    @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
    @JvmDefault
    default void onError(@NotNull ErrorResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        IGeneralSettingChangeListenerEvents.DefaultImpls.onError(this, result);
    }
}
