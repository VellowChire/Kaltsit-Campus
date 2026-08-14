package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.AbsAbilityWrapper;
import com.alibaba.ability.callback.AbilityCallback;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.ability.result.FinishResult;
import com.alibaba.fastjson.JSONObject;
import com.alipay.sdk.p048m.p090x.C3793d;
import com.taobao.android.abilityidl.ability.INavBarSetRightItemEvents;
import com.taobao.android.abilityidl.ability.INavBarSetShareConfigEvents;
import com.taobao.android.abilityidl.callback.DefaultAbilityCallback;
import com.taobao.android.abilitykit.utils.AKConst;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NavBar.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class NavBarAbilityWrapper extends AbsAbilityWrapper<AbsNavBarAbility> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavBarAbilityWrapper(@NotNull AbsNavBarAbility impl) {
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
            case -1821121633:
                if (!api.equals("hideStatusBar")) {
                    return null;
                }
                getAbilityImpl().hideStatusBar(context, new DefaultAbilityCallback(callback));
                return null;
            case -1617961863:
                if (!api.equals("setImmersive")) {
                    return null;
                }
                try {
                    getAbilityImpl().setImmersive(context, new NavBarImmersiveParams(params), new DefaultAbilityCallback(callback));
                    return null;
                } catch (Throwable th) {
                    return ErrorResult.StandardError.INSTANCE.paramsInvalid(th.getMessage());
                }
            case -1526161572:
                if (!api.equals("setBgColor")) {
                    return null;
                }
                try {
                    getAbilityImpl().setBgColor(context, new NavBarColor(params), new DefaultAbilityCallback(callback));
                    return null;
                } catch (Throwable th2) {
                    return ErrorResult.StandardError.INSTANCE.paramsInvalid(th2.getMessage());
                }
            case -1322984979:
                if (!api.equals("setTitleColor")) {
                    return null;
                }
                try {
                    getAbilityImpl().setTitleColor(context, new NavBarColor(params), new DefaultAbilityCallback(callback));
                    return null;
                } catch (Throwable th3) {
                    return ErrorResult.StandardError.INSTANCE.paramsInvalid(th3.getMessage());
                }
            case -1320333267:
                if (!api.equals("hideRightItem")) {
                    return null;
                }
                getAbilityImpl().hideRightItem(context, new DefaultAbilityCallback(callback));
                return null;
            case -1317514267:
                if (!api.equals("setTitleImage")) {
                    return null;
                }
                try {
                    getAbilityImpl().setTitleImage(context, new NavBarTitleImage(params), new DefaultAbilityCallback(callback));
                    return null;
                } catch (Throwable th4) {
                    return ErrorResult.StandardError.INSTANCE.paramsInvalid(th4.getMessage());
                }
            case -794464810:
                if (!api.equals(C3793d.f5686q)) {
                    return null;
                }
                getAbilityImpl().showBackButton(context, new DefaultAbilityCallback(callback));
                return null;
            case -30051059:
                if (!api.equals("setRightItem")) {
                    return null;
                }
                try {
                    getAbilityImpl().setRightItem(context, new NavBarSetRightItemParams(params), new INavBarSetRightItemEvents() { // from class: com.taobao.android.abilityidl.ability.NavBarAbilityWrapper.execute.2
                        @Override // com.taobao.android.abilityidl.ability.INavBarSetRightItemEvents
                        public void onClick() {
                            callback.finishCallback(new FinishResult(null, AtomString.ATOM_EXT_onClick));
                        }

                        @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                        public void onError(@NotNull ErrorResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            INavBarSetRightItemEvents.DefaultImpls.onError(this, result);
                            callback.errorCallback(result);
                        }
                    });
                    return null;
                } catch (Throwable th5) {
                    return ErrorResult.StandardError.INSTANCE.paramsInvalid(th5.getMessage());
                }
            case 3202370:
                if (!api.equals(AKConst.API_HIDE)) {
                    return null;
                }
                try {
                    getAbilityImpl().hide(context, new NavBarToggleNavBarVisibilityParams(params), new DefaultAbilityCallback(callback));
                    return null;
                } catch (Throwable th6) {
                    return ErrorResult.StandardError.INSTANCE.paramsInvalid(th6.getMessage());
                }
            case 3529469:
                if (!api.equals("show")) {
                    return null;
                }
                try {
                    getAbilityImpl().show(context, new NavBarToggleNavBarVisibilityParams(params), new DefaultAbilityCallback(callback));
                    return null;
                } catch (Throwable th7) {
                    return ErrorResult.StandardError.INSTANCE.paramsInvalid(th7.getMessage());
                }
            case 1038753243:
                if (!api.equals("hideBackButton")) {
                    return null;
                }
                getAbilityImpl().hideBackButton(context, new DefaultAbilityCallback(callback));
                return null;
            case 1405040263:
                if (!api.equals("setTheme")) {
                    return null;
                }
                try {
                    getAbilityImpl().setTheme(context, new NavBarTheme(params), new DefaultAbilityCallback(callback));
                    return null;
                } catch (Throwable th8) {
                    return ErrorResult.StandardError.INSTANCE.paramsInvalid(th8.getMessage());
                }
            case 1405084438:
                if (!api.equals(C3793d.f5684o)) {
                    return null;
                }
                try {
                    getAbilityImpl().setTitle(context, new NavBarTitle(params), new DefaultAbilityCallback(callback));
                    return null;
                } catch (Throwable th9) {
                    return ErrorResult.StandardError.INSTANCE.paramsInvalid(th9.getMessage());
                }
            case 1484510783:
                if (!api.equals("setShareConfig")) {
                    return null;
                }
                try {
                    getAbilityImpl().setShareConfig(context, new NavBarShareParams(params), new INavBarSetShareConfigEvents() { // from class: com.taobao.android.abilityidl.ability.NavBarAbilityWrapper.execute.1
                        @Override // com.taobao.android.abilityidl.ability.INavBarSetShareConfigEvents
                        public void onResult(boolean z) {
                            callback.finishCallback(new FinishResult(new JSONObject((Map<String, Object>) MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("result", Boolean.valueOf(z)))), "onResult"));
                        }

                        @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                        public void onError(@NotNull ErrorResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            INavBarSetShareConfigEvents.DefaultImpls.onError(this, result);
                            callback.errorCallback(result);
                        }
                    });
                    return null;
                } catch (Throwable th10) {
                    return ErrorResult.StandardError.INSTANCE.paramsInvalid(th10.getMessage());
                }
            case 1583425604:
                if (!api.equals("showStatusBar")) {
                    return null;
                }
                getAbilityImpl().showStatusBar(context, new DefaultAbilityCallback(callback));
                return null;
            default:
                return null;
        }
    }
}
