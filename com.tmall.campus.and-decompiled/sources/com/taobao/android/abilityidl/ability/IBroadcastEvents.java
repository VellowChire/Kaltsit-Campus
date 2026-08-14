package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.ErrorResult;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: Broadcast.kt */
/* JADX INFO: loaded from: classes6.dex */
public interface IBroadcastEvents extends IAbilityCallback {

    /* JADX INFO: compiled from: Broadcast.kt */
    public static final class DefaultImpls {
        public static void onError(@NotNull IBroadcastEvents iBroadcastEvents, @NotNull ErrorResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            IAbilityCallback.DefaultImpls.onError(iBroadcastEvents, result);
        }
    }

    void onAdd(@NotNull BroadcastAddListenerEventResult broadcastAddListenerEventResult);

    void onEvent(@NotNull BroadcastEventResult broadcastEventResult);
}
