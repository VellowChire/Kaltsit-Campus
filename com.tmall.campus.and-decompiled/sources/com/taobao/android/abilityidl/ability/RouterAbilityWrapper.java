package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.AbsAbilityWrapper;
import com.alibaba.ability.callback.AbilityCallback;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.ability.result.FinishResult;
import com.alibaba.ability.result.Result;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilityidl.callback.DefaultAbilityCallback;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Router.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class RouterAbilityWrapper extends AbsAbilityWrapper<AbsRouterAbility> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RouterAbilityWrapper(@NotNull AbsRouterAbility impl) {
        super(impl);
        Intrinsics.checkNotNullParameter(impl, "impl");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.alibaba.ability.AbsAbilityWrapper, com.alibaba.ability.IAbility
    @Nullable
    public ExecuteResult execute(@NotNull String api, @NotNull IAbilityContext context, @NotNull Map<String, ? extends Object> params, @NotNull AbilityCallback callback) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        switch (api.hashCode()) {
            case -1561908306:
                if (api.equals("popToRoot")) {
                    getAbilityImpl().popToRoot(context, new DefaultAbilityCallback(callback));
                }
                return null;
            case -749616679:
                if (api.equals("resetToPage")) {
                    try {
                        getAbilityImpl().resetToPage(context, new RouterPushPageParams(params), new DefaultAbilityCallback(callback));
                    } catch (Throwable th) {
                        return ErrorResult.StandardError.INSTANCE.paramsInvalid(th.getMessage());
                    }
                }
                return null;
            case -395052928:
                if (api.equals("popPage")) {
                    getAbilityImpl().popPage(context, new DefaultAbilityCallback(callback));
                }
                return null;
            case 430051171:
                if (api.equals("replacePage")) {
                    try {
                        getAbilityImpl().replacePage(context, new RouterPushPageParams(params), new DefaultAbilityCallback(callback));
                    } catch (Throwable th2) {
                        return ErrorResult.StandardError.INSTANCE.paramsInvalid(th2.getMessage());
                    }
                }
                return null;
            case 860367211:
                if (api.equals("getPageProps")) {
                    Result<Map<String, Object>, ErrorResult> pageProps = getAbilityImpl().getPageProps(context);
                    ErrorResult errorResult = (ErrorResult) pageProps.getError();
                    return errorResult != null ? errorResult : new FinishResult(new JSONObject((Map<String, Object>) MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("result", pageProps.getData()))), null, 2, null);
                }
                return null;
            case 1092796681:
                if (api.equals("closeApp")) {
                    getAbilityImpl().closeApp(context, new DefaultAbilityCallback(callback));
                }
                return null;
            case 1775855817:
                if (api.equals("pushPage")) {
                    try {
                        getAbilityImpl().pushPage(context, new RouterPushPageParams(params), new DefaultAbilityCallback(callback));
                    } catch (Throwable th3) {
                        return ErrorResult.StandardError.INSTANCE.paramsInvalid(th3.getMessage());
                    }
                }
                return null;
            default:
                return null;
        }
    }
}
