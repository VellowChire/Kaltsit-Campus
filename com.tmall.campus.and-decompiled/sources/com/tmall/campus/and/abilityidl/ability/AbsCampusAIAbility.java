package com.tmall.campus.and.abilityidl.ability;

import com.alibaba.ability.env.IAbilityContext;
import com.taobao.android.abilityidl.AbsAbilityLifecycle;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: CampusAI.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/and/abilityidl/ability/AbsCampusAIAbility;", "Lcom/taobao/android/abilityidl/AbsAbilityLifecycle;", "()V", "getAnswer", "", AtomString.ATOM_EXT_context, "Lcom/alibaba/ability/env/IAbilityContext;", "params", "Lcom/tmall/campus/and/abilityidl/ability/CampusAIRequestParams;", "callback", "Lcom/tmall/campus/and/abilityidl/ability/ICampusAIRequestEvents;", "megability_idl_interface_for_tmall_campus_release"}, m86444k = 1, m86445mv = {1, 4, 1})
public abstract class AbsCampusAIAbility extends AbsAbilityLifecycle {
    public abstract void getAnswer(@NotNull IAbilityContext context, @NotNull CampusAIRequestParams params, @NotNull ICampusAIRequestEvents callback);
}
