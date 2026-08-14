package com.alibaba.ability.impl.telephone;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.alibaba.ability.MegaUtils;
import com.alibaba.ability.base.AbsBaseAbility;
import com.alibaba.ability.callback.AbilityCallback;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.ability.result.FinishResult;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.taobao.android.weex_framework.common.MUSConstants;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TelePhoneAbility.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class TelePhoneAbility extends AbsBaseAbility {

    @NotNull
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: compiled from: TelePhoneAbility.kt */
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
        Context context2 = context.getAbilityEnv().getContext();
        if (context2 == null) {
            return ErrorResult.StandardError.INSTANCE.paramsInvalid("NoCtx");
        }
        if (api.hashCode() == 3045982 && api.equals("call")) {
            Intent intent = new Intent("android.intent.action.DIAL");
            String stringValue = MegaUtils.getStringValue(params, ContentProviderManager.PROVIDER_URI, null);
            if ((stringValue == null || stringValue.length() == 0) && (stringValue = MegaUtils.getStringValue(params, MUSConstants.TEL, null)) == null) {
                return ErrorResult.StandardError.INSTANCE.paramsInvalid("Empty Tel");
            }
            intent.setData(Uri.parse(stringValue));
            try {
                context2.startActivity(intent);
                return new FinishResult(null, null, 3, null);
            } catch (ActivityNotFoundException unused) {
                return ErrorResult.StandardError.INSTANCE.paramsInvalid("Device Not Support");
            }
        }
        return ErrorResult.StandardError.INSTANCE.apiNotFound("Api Not Found");
    }
}
