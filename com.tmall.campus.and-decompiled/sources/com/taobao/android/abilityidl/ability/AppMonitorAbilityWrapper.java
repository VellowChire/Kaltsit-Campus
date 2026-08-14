package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.AbsAbilityWrapper;
import com.alibaba.ability.callback.AbilityCallback;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.ExecuteResult;
import com.taobao.android.abilityidl.callback.DefaultAbilityCallback;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AppMonitor.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class AppMonitorAbilityWrapper extends AbsAbilityWrapper<AbsAppMonitorAbility> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppMonitorAbilityWrapper(@NotNull AbsAppMonitorAbility impl) {
        super(impl);
        Intrinsics.checkNotNullParameter(impl, "impl");
    }

    @Override // com.alibaba.ability.AbsAbilityWrapper, com.alibaba.ability.IAbility
    @Nullable
    public ExecuteResult execute(@NotNull String api, @NotNull IAbilityContext context, @NotNull Map<String, ? extends Object> params, @NotNull AbilityCallback callback) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        int iHashCode = api.hashCode();
        if (iHashCode == -724355825) {
            if (!api.equals("alarmFail")) {
                return null;
            }
            try {
                getAbilityImpl().alarmFail(context, new AppMonitorAlarmFailParams(params), new DefaultAbilityCallback(callback));
                return null;
            } catch (Throwable th) {
                return ErrorResult.StandardError.INSTANCE.paramsInvalid(th.getMessage());
            }
        }
        if (iHashCode != 957830652) {
            if (iHashCode != 2145800306 || !api.equals("alarmSuccess")) {
                return null;
            }
            try {
                getAbilityImpl().alarmSuccess(context, new AppMonitorAlarmSuccessParams(params), new DefaultAbilityCallback(callback));
                return null;
            } catch (Throwable th2) {
                return ErrorResult.StandardError.INSTANCE.paramsInvalid(th2.getMessage());
            }
        }
        if (!api.equals("counter")) {
            return null;
        }
        try {
            getAbilityImpl().counter(context, new AppMonitorAlarmCountParams(params), new DefaultAbilityCallback(callback));
            return null;
        } catch (Throwable th3) {
            return ErrorResult.StandardError.INSTANCE.paramsInvalid(th3.getMessage());
        }
    }
}
