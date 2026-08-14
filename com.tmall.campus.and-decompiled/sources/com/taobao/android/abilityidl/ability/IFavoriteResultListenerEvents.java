package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.ErrorResult;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: Favorite.kt */
/* JADX INFO: loaded from: classes6.dex */
public interface IFavoriteResultListenerEvents extends IAbilityCallback {

    /* JADX INFO: compiled from: Favorite.kt */
    public static final class DefaultImpls {
        public static void onError(@NotNull IFavoriteResultListenerEvents iFavoriteResultListenerEvents, @NotNull ErrorResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            IAbilityCallback.DefaultImpls.onError(iFavoriteResultListenerEvents, result);
        }
    }

    void onSuccess(@NotNull FavoriteResultData favoriteResultData);
}
