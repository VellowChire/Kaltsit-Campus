package com.tmall.campus.and.abilityidl.ability;

import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.Result;
import com.taobao.android.abilityidl.AbsAbilityLifecycle;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: Demo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/and/abilityidl/ability/AbsDemoAbility;", "Lcom/taobao/android/abilityidl/AbsAbilityLifecycle;", "()V", AtomString.ATOM_EXT_test, "Lcom/alibaba/ability/result/Result;", "", "Lcom/alibaba/ability/result/ErrorResult;", AtomString.ATOM_EXT_context, "Lcom/alibaba/ability/env/IAbilityContext;", "megability_idl_interface_for_tmall_campus_release"}, m86444k = 1, m86445mv = {1, 4, 1})
public abstract class AbsDemoAbility extends AbsAbilityLifecycle {
    @NotNull
    public abstract Result<Object, ErrorResult> test(@NotNull IAbilityContext context);
}
