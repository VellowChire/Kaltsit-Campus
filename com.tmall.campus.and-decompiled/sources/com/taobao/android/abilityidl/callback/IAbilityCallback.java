package com.taobao.android.abilityidl.callback;

import com.alibaba.ability.result.ErrorResult;
import com.p1574uc.webview.export.media.MessageID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: IAbilityCallback.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, m86443d2 = {"Lcom/taobao/android/abilityidl/callback/IAbilityCallback;", "", MessageID.onError, "", "result", "Lcom/alibaba/ability/result/ErrorResult;", "megability_interface_withMetaRelease"}, m86444k = 1, m86445mv = {1, 4, 1})
public interface IAbilityCallback {

    /* JADX INFO: compiled from: IAbilityCallback.kt */
    @Metadata(m86441bv = {1, 0, 3}, m86444k = 3, m86445mv = {1, 4, 1})
    public static final class DefaultImpls {
        public static void onError(@NotNull IAbilityCallback iAbilityCallback, @NotNull ErrorResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
        }
    }

    void onError(@NotNull ErrorResult result);
}
