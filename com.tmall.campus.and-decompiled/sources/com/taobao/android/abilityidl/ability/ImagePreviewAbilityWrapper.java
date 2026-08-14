package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.AbsAbilityWrapper;
import com.alibaba.ability.callback.AbilityCallback;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.ability.result.FinishResult;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilityidl.ability.IImagePreviewShowEvents;
import com.taobao.android.abilityidl.callback.DefaultAbilityCallback;
import com.taobao.android.abilitykit.ability.EngineStorageAbility;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ImagePreview.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class ImagePreviewAbilityWrapper extends AbsAbilityWrapper<AbsImagePreviewAbility> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImagePreviewAbilityWrapper(@NotNull AbsImagePreviewAbility impl) {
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
        if (iHashCode != -934610812) {
            if (iHashCode != 3529469 || !api.equals("show")) {
                return null;
            }
            try {
                getAbilityImpl().show(context, new ImagePreviewShowParam(params), new IImagePreviewShowEvents() { // from class: com.taobao.android.abilityidl.ability.ImagePreviewAbilityWrapper.execute.1
                    @Override // com.taobao.android.abilityidl.ability.IImagePreviewShowEvents
                    public void onClose(@NotNull ImagePreviewCloseResult result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        Object json = JSON.toJSON(result);
                        if (!(json instanceof JSONObject)) {
                            json = null;
                        }
                        callback.finishCallback(new FinishResult((JSONObject) json, "onClose"));
                    }

                    @Override // com.taobao.android.abilityidl.ability.IImagePreviewShowEvents
                    public void onTapTopRight(@NotNull ImagePreviewInteractionParam result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        Object json = JSON.toJSON(result);
                        if (!(json instanceof JSONObject)) {
                            json = null;
                        }
                        callback.finishCallback(new FinishResult((JSONObject) json, "onTapTopRight"));
                    }

                    @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                    public void onError(@NotNull ErrorResult result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        IImagePreviewShowEvents.DefaultImpls.onError(this, result);
                        callback.errorCallback(result);
                    }
                });
                return null;
            } catch (Throwable th) {
                return ErrorResult.StandardError.INSTANCE.paramsInvalid(th.getMessage());
            }
        }
        if (!api.equals(EngineStorageAbility.API_REMOVE)) {
            return null;
        }
        try {
            getAbilityImpl().remove(context, new ImagePreviewRemoveParams(params), new DefaultAbilityCallback(callback));
            return null;
        } catch (Throwable th2) {
            return ErrorResult.StandardError.INSTANCE.paramsInvalid(th2.getMessage());
        }
    }
}
