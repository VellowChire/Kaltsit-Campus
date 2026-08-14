package com.taobao.android.abilityidl.abilitynative;

import com.alibaba.ability.result.ErrorResult;
import com.taobao.android.abilityidl.ability.ClientPrerenderPrerenderAttachDetail;
import com.taobao.android.abilityidl.ability.IClientPrerenderAddPrerenderAttachEvents;
import kotlin.jvm.JvmDefault;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: MegaClientPrerender.kt */
/* JADX INFO: loaded from: classes6.dex */
public interface IMegaClientPrerenderAddPrerenderAttachEvents extends IClientPrerenderAddPrerenderAttachEvents {
    @Override // com.taobao.android.abilityidl.ability.IClientPrerenderAddPrerenderAttachEvents
    @JvmDefault
    default void onPrerenderAttach(@NotNull ClientPrerenderPrerenderAttachDetail result) {
        Intrinsics.checkNotNullParameter(result, "result");
    }

    @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
    @JvmDefault
    default void onError(@NotNull ErrorResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        IClientPrerenderAddPrerenderAttachEvents.DefaultImpls.onError(this, result);
    }
}
