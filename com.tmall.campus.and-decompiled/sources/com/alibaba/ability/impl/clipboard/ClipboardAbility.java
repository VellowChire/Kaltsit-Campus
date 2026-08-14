package com.alibaba.ability.impl.clipboard;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.widget.Toast;
import com.alibaba.ability.MegaUtils;
import com.alibaba.ability.base.AbsBaseAbility;
import com.alibaba.ability.callback.AbilityCallback;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.localization.Localization;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.ability.result.FinishResult;
import com.alibaba.fastjson.JSONObject;
import com.baidu.mobads.sdk.internal.C5761cm;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ClipboardAbility.kt */
/* JADX INFO: loaded from: classes2.dex */
public class ClipboardAbility extends AbsBaseAbility {

    @NotNull
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: compiled from: ClipboardAbility.kt */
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
        Context applicationContext;
        String string;
        ClipData.Item itemAt;
        CharSequence charSequenceCoerceToText;
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Context context2 = context.getAbilityEnv().getContext();
        if (context2 == null || (applicationContext = context2.getApplicationContext()) == null) {
            return new ErrorResult("400", "NoAppCtx", (Map) null, 4, (DefaultConstructorMarker) null);
        }
        int iHashCode = api.hashCode();
        if (iHashCode != 102230) {
            if (iHashCode == 113762 && api.equals("set")) {
                String stringValue = MegaUtils.getStringValue(params, "text", null);
                if (stringValue == null) {
                    stringValue = MegaUtils.getStringValue(params, "value", null);
                }
                if (stringValue == null) {
                    return new ErrorResult("400", "NoValue", (Map) null, 4, (DefaultConstructorMarker) null);
                }
                Object systemService = applicationContext.getSystemService("clipboard");
                if (systemService == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.content.ClipboardManager");
                }
                ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("commentValue", stringValue));
                Boolean bool = Boolean.TRUE;
                if (!Intrinsics.areEqual(MegaUtils.getBooleanValue(params, "silent", bool), bool)) {
                    Toast.makeText(applicationContext, Localization.localizedString(R$string.app_copy_success), 0).show();
                }
                return new FinishResult(null, null, 3, null);
            }
        } else if (api.equals("get")) {
            Object systemService2 = applicationContext.getSystemService("clipboard");
            if (systemService2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.content.ClipboardManager");
            }
            ClipData primaryClip = ((ClipboardManager) systemService2).getPrimaryClip();
            if (primaryClip == null || (itemAt = primaryClip.getItemAt(0)) == null || (charSequenceCoerceToText = itemAt.coerceToText(applicationContext)) == null || (string = charSequenceCoerceToText.toString()) == null) {
                string = "";
            }
            callback.finishCallback(new FinishResult(new JSONObject((Map<String, Object>) MapsKt__MapsJVMKt.mapOf(TuplesKt.m86450to("result", string))), "onSuccess"));
            return null;
        }
        return new ErrorResult(C5761cm.f21435b, (String) null, (Map) null, 6, (DefaultConstructorMarker) null);
    }
}
