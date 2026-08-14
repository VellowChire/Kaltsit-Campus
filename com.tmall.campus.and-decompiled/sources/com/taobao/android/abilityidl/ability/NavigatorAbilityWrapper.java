package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.AbsAbilityWrapper;
import com.alibaba.ability.callback.AbilityCallback;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.ability.result.FinishResult;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilityidl.ability.INavigatorActionEvents;
import com.taobao.android.abilityidl.ability.INavigatorOpenExternalURLEvents;
import com.taobao.android.abilityidl.ability.INavigatorSystemBackBlockListener;
import com.taobao.android.abilityidl.callback.DefaultAbilityCallback;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Navigator.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class NavigatorAbilityWrapper extends AbsAbilityWrapper<AbsNavigatorAbility> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigatorAbilityWrapper(@NotNull AbsNavigatorAbility impl) {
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
            case -1947220185:
                if (!api.equals("removeSystemBackBlockListener")) {
                    return null;
                }
                getAbilityImpl().removeSystemBackBlockListener(context, new DefaultAbilityCallback(callback));
                return null;
            case -1263204667:
                if (!api.equals("openURL")) {
                    return null;
                }
                try {
                    getAbilityImpl().openURL(context, new NavigatorOpenURLParams(params), new INavigatorActionEvents() { // from class: com.taobao.android.abilityidl.ability.NavigatorAbilityWrapper.execute.1
                        @Override // com.taobao.android.abilityidl.ability.INavigatorActionEvents
                        public void onResult(@NotNull NavigatorActionResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            Object json = JSON.toJSON(result);
                            if (!(json instanceof JSONObject)) {
                                json = null;
                            }
                            callback.finishCallback(new FinishResult((JSONObject) json, "onResult"));
                        }

                        @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                        public void onError(@NotNull ErrorResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            INavigatorActionEvents.DefaultImpls.onError(this, result);
                            callback.errorCallback(result);
                        }
                    });
                    return null;
                } catch (Throwable th) {
                    return ErrorResult.StandardError.INSTANCE.paramsInvalid(th.getMessage());
                }
            case -1062762103:
                if (!api.equals("setSystemBackBlockListener")) {
                    return null;
                }
                getAbilityImpl().setSystemBackBlockListener(context, new INavigatorSystemBackBlockListener() { // from class: com.taobao.android.abilityidl.ability.NavigatorAbilityWrapper.execute.5
                    @Override // com.taobao.android.abilityidl.ability.INavigatorSystemBackBlockListener
                    public void onSuccess() {
                        callback.finishCallback(new FinishResult(null, "onSuccess"));
                    }

                    @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                    public void onError(@NotNull ErrorResult result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        INavigatorSystemBackBlockListener.DefaultImpls.onError(this, result);
                        callback.errorCallback(result);
                    }
                });
                return null;
            case 94756344:
                if (!api.equals("close")) {
                    return null;
                }
                try {
                    getAbilityImpl().close(context, new NavigatorCloseParams(params), new INavigatorActionEvents() { // from class: com.taobao.android.abilityidl.ability.NavigatorAbilityWrapper.execute.3
                        @Override // com.taobao.android.abilityidl.ability.INavigatorActionEvents
                        public void onResult(@NotNull NavigatorActionResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            Object json = JSON.toJSON(result);
                            if (!(json instanceof JSONObject)) {
                                json = null;
                            }
                            callback.finishCallback(new FinishResult((JSONObject) json, "onResult"));
                        }

                        @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                        public void onError(@NotNull ErrorResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            INavigatorActionEvents.DefaultImpls.onError(this, result);
                            callback.errorCallback(result);
                        }
                    });
                    return null;
                } catch (Throwable th2) {
                    return ErrorResult.StandardError.INSTANCE.paramsInvalid(th2.getMessage());
                }
            case 1094496948:
                if (!api.equals(AtomString.ATOM_EXT_replace)) {
                    return null;
                }
                try {
                    getAbilityImpl().replace(context, new NavigatorOpenURLParams(params), new INavigatorActionEvents() { // from class: com.taobao.android.abilityidl.ability.NavigatorAbilityWrapper.execute.4
                        @Override // com.taobao.android.abilityidl.ability.INavigatorActionEvents
                        public void onResult(@NotNull NavigatorActionResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            Object json = JSON.toJSON(result);
                            if (!(json instanceof JSONObject)) {
                                json = null;
                            }
                            callback.finishCallback(new FinishResult((JSONObject) json, "onResult"));
                        }

                        @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                        public void onError(@NotNull ErrorResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            INavigatorActionEvents.DefaultImpls.onError(this, result);
                            callback.errorCallback(result);
                        }
                    });
                    return null;
                } catch (Throwable th3) {
                    return ErrorResult.StandardError.INSTANCE.paramsInvalid(th3.getMessage());
                }
            case 1306582266:
                if (!api.equals("openExternalURL")) {
                    return null;
                }
                try {
                    getAbilityImpl().openExternalURL(context, new NavigatorOpenURLParams(params), new INavigatorOpenExternalURLEvents() { // from class: com.taobao.android.abilityidl.ability.NavigatorAbilityWrapper.execute.2
                        @Override // com.taobao.android.abilityidl.ability.INavigatorOpenExternalURLEvents
                        public void onSuccess() {
                            callback.finishCallback(new FinishResult(null, "onSuccess"));
                        }

                        @Override // com.taobao.android.abilityidl.ability.INavigatorOpenExternalURLEvents
                        public void onFailure(@NotNull NavigatorFailureResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            Object json = JSON.toJSON(result);
                            if (!(json instanceof JSONObject)) {
                                json = null;
                            }
                            callback.finishCallback(new FinishResult((JSONObject) json, "onFailure"));
                        }

                        @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                        public void onError(@NotNull ErrorResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            INavigatorOpenExternalURLEvents.DefaultImpls.onError(this, result);
                            callback.errorCallback(result);
                        }
                    });
                    return null;
                } catch (Throwable th4) {
                    return ErrorResult.StandardError.INSTANCE.paramsInvalid(th4.getMessage());
                }
            default:
                return null;
        }
    }
}
