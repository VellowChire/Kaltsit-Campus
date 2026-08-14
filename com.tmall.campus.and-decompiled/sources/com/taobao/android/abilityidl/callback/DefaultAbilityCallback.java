package com.taobao.android.abilityidl.callback;

import com.alibaba.ability.callback.AbilityCallback;
import com.alibaba.ability.result.ErrorResult;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: IAbilityCallback.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000b"}, m86443d2 = {"Lcom/taobao/android/abilityidl/callback/DefaultAbilityCallback;", "Lcom/taobao/android/abilityidl/callback/IAbilityCallback;", "callback", "Lcom/alibaba/ability/callback/AbilityCallback;", "(Lcom/alibaba/ability/callback/AbilityCallback;)V", "getCallback", "()Lcom/alibaba/ability/callback/AbilityCallback;", MessageID.onError, "", "result", "Lcom/alibaba/ability/result/ErrorResult;", "megability_interface_withMetaRelease"}, m86444k = 1, m86445mv = {1, 4, 1})
public final class DefaultAbilityCallback implements IAbilityCallback {

    @NotNull
    private final AbilityCallback callback;

    public DefaultAbilityCallback(@NotNull AbilityCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.callback = callback;
    }

    @NotNull
    public final AbilityCallback getCallback() {
        return this.callback;
    }

    @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
    public void onError(@NotNull ErrorResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        IAbilityCallback.DefaultImpls.onError(this, result);
        this.callback.errorCallback(result);
    }
}
