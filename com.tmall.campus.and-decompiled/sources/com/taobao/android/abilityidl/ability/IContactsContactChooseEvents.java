package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.ErrorResult;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: Contacts.kt */
/* JADX INFO: loaded from: classes6.dex */
public interface IContactsContactChooseEvents extends IAbilityCallback {

    /* JADX INFO: compiled from: Contacts.kt */
    public static final class DefaultImpls {
        public static void onError(@NotNull IContactsContactChooseEvents iContactsContactChooseEvents, @NotNull ErrorResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            IAbilityCallback.DefaultImpls.onError(iContactsContactChooseEvents, result);
        }
    }

    void onCancelled();

    void onChosen(@NotNull ContactsResult contactsResult);
}
