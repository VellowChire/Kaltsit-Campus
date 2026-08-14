package com.tmall.campus.and.abilityidl.ability;

import com.alibaba.ability.AbsAbilityWrapper;
import com.alibaba.ability.callback.AbilityCallback;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.ExecuteResult;
import com.taobao.android.weex_framework.adapter.IMUSWeexWatchAdapter;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.and.abilityidl.ability.ICampusAIRequestEvents;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CampusAI.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0002\u0010\u0004J<\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\r0\fj\u0002`\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/and/abilityidl/ability/CampusAIAbilityWrapper;", "Lcom/alibaba/ability/AbsAbilityWrapper;", "Lcom/tmall/campus/and/abilityidl/ability/AbsCampusAIAbility;", "impl", "(Lcom/tmall/campus/and/abilityidl/ability/AbsCampusAIAbility;)V", IMUSWeexWatchAdapter.RECORD_EXECUTE, "Lcom/alibaba/ability/result/ExecuteResult;", "api", "", AtomString.ATOM_EXT_context, "Lcom/alibaba/ability/env/IAbilityContext;", "params", "", "", "Lcom/alibaba/ability/AbilityData;", "callback", "Lcom/alibaba/ability/callback/AbilityCallback;", "megability_idl_interface_for_tmall_campus_release"}, m86444k = 1, m86445mv = {1, 4, 1})
public final class CampusAIAbilityWrapper extends AbsAbilityWrapper<AbsCampusAIAbility> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CampusAIAbilityWrapper(@NotNull AbsCampusAIAbility impl) {
        super(impl);
        Intrinsics.checkNotNullParameter(impl, "impl");
    }

    @Override // com.alibaba.ability.AbsAbilityWrapper, com.alibaba.ability.IAbility
    @Nullable
    public ExecuteResult execute(@NotNull String api, @NotNull IAbilityContext context, @NotNull Map<String, ? extends Object> params, @NotNull final AbilityCallback callback) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (api.hashCode() != 283206324 || !api.equals("getAnswer")) {
            return null;
        }
        try {
            getAbilityImpl().getAnswer(context, new CampusAIRequestParams(params), new ICampusAIRequestEvents() { // from class: com.tmall.campus.and.abilityidl.ability.CampusAIAbilityWrapper.execute.1
                @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                public void onError(@NotNull ErrorResult result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    ICampusAIRequestEvents.DefaultImpls.onError(this, result);
                    callback.errorCallback(result);
                }
            });
            return null;
        } catch (Throwable th) {
            return ErrorResult.StandardError.INSTANCE.paramsInvalid(th.getMessage());
        }
    }
}
