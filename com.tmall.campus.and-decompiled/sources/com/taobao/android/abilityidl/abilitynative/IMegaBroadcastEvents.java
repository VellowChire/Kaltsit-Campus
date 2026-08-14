package com.taobao.android.abilityidl.abilitynative;

import com.alibaba.ability.result.ErrorResult;
import com.taobao.android.abilityidl.ability.BroadcastAddListenerEventResult;
import com.taobao.android.abilityidl.ability.BroadcastEventResult;
import com.taobao.android.abilityidl.ability.IBroadcastEvents;
import kotlin.jvm.JvmDefault;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: MegaBroadcast.kt */
/* JADX INFO: loaded from: classes6.dex */
public interface IMegaBroadcastEvents extends IBroadcastEvents {
    @Override // com.taobao.android.abilityidl.ability.IBroadcastEvents
    @JvmDefault
    default void onAdd(@NotNull BroadcastAddListenerEventResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
    }

    @Override // com.taobao.android.abilityidl.ability.IBroadcastEvents
    @JvmDefault
    default void onEvent(@NotNull BroadcastEventResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
    }

    @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
    @JvmDefault
    default void onError(@NotNull ErrorResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        IBroadcastEvents.DefaultImpls.onError(this, result);
    }
}
