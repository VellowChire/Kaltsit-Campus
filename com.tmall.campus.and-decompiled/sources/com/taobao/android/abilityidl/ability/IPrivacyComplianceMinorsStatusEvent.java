package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.ErrorResult;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: PrivacyCompliance.kt */
/* JADX INFO: loaded from: classes6.dex */
public interface IPrivacyComplianceMinorsStatusEvent extends IAbilityCallback {

    /* JADX INFO: compiled from: PrivacyCompliance.kt */
    public static final class DefaultImpls {
        public static void onError(@NotNull IPrivacyComplianceMinorsStatusEvent iPrivacyComplianceMinorsStatusEvent, @NotNull ErrorResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            IAbilityCallback.DefaultImpls.onError(iPrivacyComplianceMinorsStatusEvent, result);
        }
    }

    void onData(@NotNull PrivacyComplianceMinorsStatusResult privacyComplianceMinorsStatusResult);
}
