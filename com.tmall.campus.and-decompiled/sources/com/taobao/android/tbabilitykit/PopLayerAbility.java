package com.taobao.android.tbabilitykit;

import com.alibaba.ability.IAbility;
import com.alibaba.ability.MegaUtils;
import com.alibaba.ability.callback.AbilityCallback;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.ability.result.FinishResult;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.poplayer.trigger.PopLayerTrigger;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PopLayerAbility.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class PopLayerAbility implements IAbility {

    @NotNull
    public static final String API_SHOW = "show";

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    public static final String SHOWPOPLAYER = "-7983307011926955783";
    private final String CLOSE = "onClose";
    private final String DISPLAYED = "onDisPlayed";
    private final String DISPLAY_FAILED = "onDisPlayFailed";

    /* JADX INFO: Access modifiers changed from: private */
    public final JSONObject generateData(String str, String str2, String str3, String str4) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("popIndexId", str);
        jSONObject.put(ContentProviderManager.PROVIDER_URI, str2);
        jSONObject.put("reason", str3);
        jSONObject.put("subReason", str4);
        return jSONObject;
    }

    @Override // com.alibaba.ability.IAbility
    @Nullable
    public ExecuteResult execute(@NotNull String api, @NotNull IAbilityContext context, @NotNull Map<String, ? extends Object> params, @NotNull final AbilityCallback callback) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (api.hashCode() == 3529469 && api.equals("show")) {
            Object obj = params.get(RemoteMessageConst.MessageBody.PARAM);
            if (!(obj instanceof JSONObject)) {
                obj = null;
            }
            final JSONObject jSONObject = (JSONObject) obj;
            final String stringValue = MegaUtils.getStringValue(params, "traceInfo", null);
            final String stringValue2 = MegaUtils.getStringValue(params, ContentProviderManager.PROVIDER_URI, null);
            if (stringValue2 == null || stringValue2.length() == 0) {
                callback.errorCallback(ErrorResult.StandardError.INSTANCE.paramsInvalid("Uri Is Empty"));
                return null;
            }
            PopLayerTrigger.with(stringValue2, jSONObject != null ? jSONObject.toString() : null).setTraceInfo(stringValue).setPopProcessListener(new PopLayerTrigger.ITriggerPopProcessListener() { // from class: com.taobao.android.tbabilitykit.PopLayerAbility$execute$$inlined$let$lambda$1
                public void onDisplayed(@Nullable String str, @Nullable String str2, @Nullable String str3) {
                    AbilityCallback abilityCallback = callback;
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(ContentProviderManager.PROVIDER_URI, stringValue2);
                    jSONObject2.put(str, str);
                    Unit unit = Unit.INSTANCE;
                    abilityCallback.finishCallback(new FinishResult(jSONObject2, this.this$0.DISPLAYED));
                }

                public void onClosed(@Nullable String str, boolean z, boolean z2, @Nullable String str2, @Nullable String str3) {
                    JSONObject jSONObjectGenerateData = this.this$0.generateData(str, stringValue2, str2, str3);
                    PopLayerAbility popLayerAbility = this.this$0;
                    callback.finishCallback(new FinishResult(jSONObjectGenerateData, z2 ? popLayerAbility.CLOSE : popLayerAbility.DISPLAY_FAILED));
                }

                public void onTriggerFailed(@Nullable String str) {
                    callback.finishCallback(new FinishResult(this.this$0.generateData("onTriggerFailed", stringValue2, str, null), this.this$0.DISPLAY_FAILED));
                }
            }).start();
            return null;
        }
        return ErrorResult.StandardError.INSTANCE.apiNotFound("Api Not Found");
    }

    /* JADX INFO: compiled from: PopLayerAbility.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
