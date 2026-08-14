package com.taobao.android.abilityidl.callback;

import com.alibaba.ability.result.ErrorResult;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import kotlin.Metadata;
import kotlin.jvm.JvmDefault;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: IMegaAbilityCallback.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0017ø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u0091(0\u0001¨\u0006\u0006"}, m86443d2 = {"Lcom/taobao/android/abilityidl/callback/IMegaAbilityCallback;", "Lcom/taobao/android/abilityidl/callback/IAbilityCallback;", MessageID.onError, "", "result", "Lcom/alibaba/ability/result/ErrorResult;", "megability_interface_withMetaRelease"}, m86444k = 1, m86445mv = {1, 4, 1})
public interface IMegaAbilityCallback extends IAbilityCallback {
    @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
    @JvmDefault
    default void onError(@NotNull ErrorResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        IAbilityCallback.DefaultImpls.onError(this, result);
    }
}
