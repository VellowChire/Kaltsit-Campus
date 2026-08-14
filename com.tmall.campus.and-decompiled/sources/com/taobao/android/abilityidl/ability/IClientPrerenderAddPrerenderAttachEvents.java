package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.ErrorResult;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ClientPrerender.kt */
/* JADX INFO: loaded from: classes6.dex */
public interface IClientPrerenderAddPrerenderAttachEvents extends IAbilityCallback {

    /* JADX INFO: compiled from: ClientPrerender.kt */
    public static final class DefaultImpls {
        public static void onError(@NotNull IClientPrerenderAddPrerenderAttachEvents iClientPrerenderAddPrerenderAttachEvents, @NotNull ErrorResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            IAbilityCallback.DefaultImpls.onError(iClientPrerenderAddPrerenderAttachEvents, result);
        }
    }

    void onPrerenderAttach(@NotNull ClientPrerenderPrerenderAttachDetail clientPrerenderPrerenderAttachDetail);
}
