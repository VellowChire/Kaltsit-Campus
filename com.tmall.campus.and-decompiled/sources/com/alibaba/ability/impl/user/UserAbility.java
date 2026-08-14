package com.alibaba.ability.impl.user;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.alibaba.ability.base.AbsBaseAbility;
import com.alibaba.ability.callback.AbilityCallback;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.ability.result.FinishResult;
import com.alibaba.fastjson.JSONObject;
import com.mobile.auth.gatewayauth.Constant;
import com.taobao.login4android.Login;
import com.taobao.login4android.broadcast.LoginAction;
import com.taobao.login4android.broadcast.LoginBroadcastHelper;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: UserAbility.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class UserAbility extends AbsBaseAbility {

    @NotNull
    public static final Companion Companion = new Companion(null);
    public final AtomicBoolean isRegistered = new AtomicBoolean(false);
    public Context mContext;
    public UserBroadCastReceiver mReceiver;

    /* JADX INFO: compiled from: UserAbility.kt */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // com.alibaba.ability.IAbility
    @Nullable
    public ExecuteResult execute(@NotNull String api, @NotNull IAbilityContext context, @NotNull Map<String, ? extends Object> params, @NotNull AbilityCallback callback) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        int iHashCode = api.hashCode();
        if (iHashCode != 103149417) {
            if (iHashCode == 2064555103 && api.equals("isLogin")) {
                return new FinishResult(new JSONObject((Map<String, Object>) MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("result", Boolean.valueOf(isLogin())))), null, 2, null);
            }
        } else if (api.equals("login")) {
            Context context2 = context.getAbilityEnv().getContext();
            if (context2 == null) {
                return ErrorResult.StandardError.INSTANCE.paramsInvalid("context 为空");
            }
            login(context2, callback);
            return null;
        }
        return ErrorResult.StandardError.INSTANCE.apiNotFound(api + " 没找到");
    }

    public final boolean isLogin() {
        return Login.checkSessionValid();
    }

    public final void login(Context context, AbilityCallback abilityCallback) {
        this.mContext = context;
        if (isLogin()) {
            abilityCallback.finishCallback(new FinishResult(new JSONObject((Map<String, Object>) MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("result", Boolean.TRUE))), "onSuccess"));
            return;
        }
        if (this.isRegistered.compareAndSet(false, true)) {
            UserBroadCastReceiver userBroadCastReceiver = new UserBroadCastReceiver(abilityCallback);
            this.mReceiver = userBroadCastReceiver;
            LoginBroadcastHelper.registerLoginReceiver(context, userBroadCastReceiver);
        }
        UserBroadCastReceiver userBroadCastReceiver2 = this.mReceiver;
        if (userBroadCastReceiver2 != null) {
            userBroadCastReceiver2.setCallback(abilityCallback);
        }
        Login.login(true);
    }

    @Override // com.alibaba.ability.base.AbsBaseAbility
    public void onDestroy() {
        super.onDestroy();
        if (this.isRegistered.compareAndSet(true, false)) {
            UserBroadCastReceiver userBroadCastReceiver = this.mReceiver;
            if (userBroadCastReceiver != null) {
                LoginBroadcastHelper.unregisterLoginReceiver(this.mContext, userBroadCastReceiver);
            }
            this.mReceiver = null;
            this.mContext = null;
        }
    }

    /* JADX INFO: compiled from: UserAbility.kt */
    public static final class UserBroadCastReceiver extends BroadcastReceiver {

        @NotNull
        public AbilityCallback callback;

        public final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[LoginAction.values().length];
                $EnumSwitchMapping$0 = iArr;
                iArr[LoginAction.NOTIFY_LOGIN_SUCCESS.ordinal()] = 1;
                iArr[LoginAction.NOTIFY_LOGIN_CANCEL.ordinal()] = 2;
                iArr[LoginAction.NOTIFY_LOGIN_FAILED.ordinal()] = 3;
                iArr[LoginAction.NOTIFY_LOGOUT.ordinal()] = 4;
            }
        }

        public UserBroadCastReceiver(@NotNull AbilityCallback callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.callback = callback;
        }

        public final void setCallback(@NotNull AbilityCallback abilityCallback) {
            Intrinsics.checkNotNullParameter(abilityCallback, "<set-?>");
            this.callback = abilityCallback;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(@Nullable Context context, @Nullable Intent intent) {
            if (intent == null) {
                return;
            }
            try {
                String action = intent.getAction();
                Intrinsics.checkNotNull(action);
                Intrinsics.checkNotNullExpressionValue(action, "intent.action!!");
                int i = WhenMappings.$EnumSwitchMapping$0[LoginAction.valueOf(action).ordinal()];
                if (i == 1) {
                    this.callback.finishCallback(new FinishResult(new JSONObject((Map<String, Object>) MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("result", Boolean.TRUE))), "onSuccess"));
                } else if (i == 2) {
                    this.callback.errorCallback(new ErrorResult("LOGIN_ERROR", Constant.MSG_ERROR_USER_CANCEL, (Map) null, 4, (DefaultConstructorMarker) null));
                } else if (i == 3) {
                    this.callback.errorCallback(new ErrorResult("LOGIN_ERROR", "登录失败", (Map) null, 4, (DefaultConstructorMarker) null));
                }
            } catch (Throwable th) {
                this.callback.errorCallback(new ErrorResult("LOGIN_ERROR", "登录失败，错误信息：" + Log.getStackTraceString(th), (Map) null, 4, (DefaultConstructorMarker) null));
            }
        }
    }
}
