package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.env.IAbilityContext;
import com.taobao.android.abilityidl.AbsAbilityLifecycle;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: Contacts.kt */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbsContactsAbility extends AbsAbilityLifecycle {
    public abstract void choose(@NotNull IAbilityContext iAbilityContext, @NotNull IContactsContactChooseEvents iContactsContactChooseEvents);

    public abstract void query(@NotNull IAbilityContext iAbilityContext, @NotNull ContactsQueryParam contactsQueryParam, @NotNull IContactsContactQueryEvents iContactsContactQueryEvents);
}
