package com.alibaba.ability;

import com.alibaba.ability.callback.AbilityCallback;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ExecuteResult;
import com.taobao.android.weex_framework.adapter.IMUSWeexWatchAdapter;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IAbility.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J<\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\tj\u0002`\n2\u0006\u0010\u000b\u001a\u00020\fH&¨\u0006\r"}, m86443d2 = {"Lcom/alibaba/ability/IAbility;", "", IMUSWeexWatchAdapter.RECORD_EXECUTE, "Lcom/alibaba/ability/result/ExecuteResult;", "api", "", AtomString.ATOM_EXT_context, "Lcom/alibaba/ability/env/IAbilityContext;", "params", "", "Lcom/alibaba/ability/AbilityData;", "callback", "Lcom/alibaba/ability/callback/AbilityCallback;", "megability_interface_withMetaRelease"}, m86444k = 1, m86445mv = {1, 4, 1})
public interface IAbility {
    @Nullable
    ExecuteResult execute(@NotNull String api, @NotNull IAbilityContext context, @NotNull Map<String, ? extends Object> params, @NotNull AbilityCallback callback);
}
