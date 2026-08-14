package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.AbsAbilityWrapper;
import com.alibaba.ability.callback.AbilityCallback;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.ability.result.FinishResult;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilityidl.ability.ITinyAppCheckAddIconButtonEvents;
import com.taobao.android.abilityidl.ability.ITinyAppUserActiveAddIconEvents;
import com.taobao.android.abilityidl.callback.DefaultAbilityCallback;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TinyApp.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class TinyAppAbilityWrapper extends AbsAbilityWrapper<AbsTinyAppAbility> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TinyAppAbilityWrapper(@NotNull AbsTinyAppAbility impl) {
        super(impl);
        Intrinsics.checkNotNullParameter(impl, "impl");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.alibaba.ability.AbsAbilityWrapper, com.alibaba.ability.IAbility
    @Nullable
    public ExecuteResult execute(@NotNull String api, @NotNull IAbilityContext context, @NotNull Map<String, ? extends Object> params, @NotNull final AbilityCallback callback) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        switch (api.hashCode()) {
            case -1213411207:
                if (!api.equals("removeUserActiveAddIconListener")) {
                    return null;
                }
                getAbilityImpl().removeUserActiveAddIconListener(context, new DefaultAbilityCallback(callback));
                return null;
            case -1041609130:
                if (!api.equals("showICONChangeGuide")) {
                    return null;
                }
                try {
                    getAbilityImpl().showICONChangeGuide(context, new TinyAppICONChangeGuideParams(params), new DefaultAbilityCallback(callback));
                    return null;
                } catch (Throwable th) {
                    return ErrorResult.StandardError.INSTANCE.paramsInvalid(th.getMessage());
                }
            case -440088476:
                if (!api.equals("checkAddIconButton")) {
                    return null;
                }
                getAbilityImpl().checkAddIconButton(context, new ITinyAppCheckAddIconButtonEvents() { // from class: com.taobao.android.abilityidl.ability.TinyAppAbilityWrapper.execute.2
                    @Override // com.taobao.android.abilityidl.ability.ITinyAppCheckAddIconButtonEvents
                    public void onReuslt(@NotNull TinyAppCheckAddIconButtonResult result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        Object json = JSON.toJSON(result);
                        if (!(json instanceof JSONObject)) {
                            json = null;
                        }
                        callback.finishCallback(new FinishResult((JSONObject) json, "onReuslt"));
                    }

                    @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                    public void onError(@NotNull ErrorResult result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        ITinyAppCheckAddIconButtonEvents.DefaultImpls.onError(this, result);
                        callback.errorCallback(result);
                    }
                });
                return null;
            case 465996379:
                if (!api.equals("showActiveReplacePopup")) {
                    return null;
                }
                getAbilityImpl().showActiveReplacePopup(context, new DefaultAbilityCallback(callback));
                return null;
            case 1474607868:
                if (!api.equals("addUserActiveAddIconListener")) {
                    return null;
                }
                getAbilityImpl().addUserActiveAddIconListener(context, new ITinyAppUserActiveAddIconEvents() { // from class: com.taobao.android.abilityidl.ability.TinyAppAbilityWrapper.execute.1
                    @Override // com.taobao.android.abilityidl.ability.ITinyAppUserActiveAddIconEvents
                    public void onAddIcon() {
                        callback.finishCallback(new FinishResult(null, "onAddIcon"));
                    }

                    @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                    public void onError(@NotNull ErrorResult result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        ITinyAppUserActiveAddIconEvents.DefaultImpls.onError(this, result);
                        callback.errorCallback(result);
                    }
                });
                return null;
            default:
                return null;
        }
    }
}
