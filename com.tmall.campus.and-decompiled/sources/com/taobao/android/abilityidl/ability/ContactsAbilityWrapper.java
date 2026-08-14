package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.AbsAbilityWrapper;
import com.alibaba.ability.callback.AbilityCallback;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.ability.result.FinishResult;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.huawei.hms.actions.SearchIntents;
import com.taobao.android.abilityidl.ability.IContactsContactChooseEvents;
import com.taobao.android.abilityidl.ability.IContactsContactQueryEvents;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Contacts.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class ContactsAbilityWrapper extends AbsAbilityWrapper<AbsContactsAbility> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContactsAbilityWrapper(@NotNull AbsContactsAbility impl) {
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
        int iHashCode = api.hashCode();
        if (iHashCode == -1361218025) {
            if (!api.equals("choose")) {
                return null;
            }
            getAbilityImpl().choose(context, new IContactsContactChooseEvents() { // from class: com.taobao.android.abilityidl.ability.ContactsAbilityWrapper.execute.1
                @Override // com.taobao.android.abilityidl.ability.IContactsContactChooseEvents
                public void onChosen(@NotNull ContactsResult result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    Object json = JSON.toJSON(result);
                    if (!(json instanceof JSONObject)) {
                        json = null;
                    }
                    callback.finishCallback(new FinishResult((JSONObject) json, "onChosen"));
                }

                @Override // com.taobao.android.abilityidl.ability.IContactsContactChooseEvents
                public void onCancelled() {
                    callback.finishCallback(new FinishResult(null, "onCancelled"));
                }

                @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                public void onError(@NotNull ErrorResult result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    IContactsContactChooseEvents.DefaultImpls.onError(this, result);
                    callback.errorCallback(result);
                }
            });
            return null;
        }
        if (iHashCode != 107944136 || !api.equals(SearchIntents.EXTRA_QUERY)) {
            return null;
        }
        try {
            getAbilityImpl().query(context, new ContactsQueryParam(params), new IContactsContactQueryEvents() { // from class: com.taobao.android.abilityidl.ability.ContactsAbilityWrapper.execute.2
                @Override // com.taobao.android.abilityidl.ability.IContactsContactQueryEvents
                public void onFound(@NotNull ContactsQueryResult result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    Object json = JSON.toJSON(result);
                    if (!(json instanceof JSONObject)) {
                        json = null;
                    }
                    callback.finishCallback(new FinishResult((JSONObject) json, "onFound"));
                }

                @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                public void onError(@NotNull ErrorResult result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    IContactsContactQueryEvents.DefaultImpls.onError(this, result);
                    callback.errorCallback(result);
                }
            });
            return null;
        } catch (Throwable th) {
            return ErrorResult.StandardError.INSTANCE.paramsInvalid(th.getMessage());
        }
    }
}
