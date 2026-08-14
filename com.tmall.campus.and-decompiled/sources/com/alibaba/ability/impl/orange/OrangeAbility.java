package com.alibaba.ability.impl.orange;

import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.Result;
import com.alibaba.fastjson.JSON;
import com.taobao.android.abilityidl.ability.AbsOrangeAbility;
import com.taobao.android.abilityidl.ability.OrangeBetaParams;
import com.taobao.android.abilityidl.ability.OrangeGetGroupParams;
import com.taobao.android.abilityidl.ability.OrangeGetParams;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import com.taobao.orange.ConfigCenter;
import com.taobao.orange.OrangeConfig;
import com.taobao.orange.model.NameSpaceDO;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: compiled from: OrangeAbility.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class OrangeAbility extends AbsOrangeAbility {
    @Override // com.taobao.android.abilityidl.ability.AbsOrangeAbility
    @NotNull
    public Result<String, ErrorResult> get(@NotNull IAbilityContext context, @NotNull OrangeGetParams params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        return new Result<>(OrangeConfig.getInstance().getConfig(params.group, params.key, ""), null, 2, null);
    }

    @Override // com.taobao.android.abilityidl.ability.AbsOrangeAbility
    @NotNull
    public Result<String, ErrorResult> getCustomGroup(@NotNull IAbilityContext context, @NotNull OrangeGetGroupParams params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        return new Result<>(OrangeConfig.getInstance().getCustomConfig(params.group, ""), null, 2, null);
    }

    @Override // com.taobao.android.abilityidl.ability.AbsOrangeAbility
    @NotNull
    public Result<Map<String, Object>, ErrorResult> getStandardGroup(@NotNull IAbilityContext context, @NotNull OrangeGetGroupParams params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Map<String, String> configs = OrangeConfig.getInstance().getConfigs(params.group);
        if (configs == null) {
            return new Result<>(null, new ErrorResult("500", "Configs null", (Map) null, 4, (DefaultConstructorMarker) null));
        }
        return new Result<>(configs, null, 2, null);
    }

    @Override // com.taobao.android.abilityidl.ability.AbsOrangeAbility
    @NotNull
    public Result<Map<String, Object>, ErrorResult> getIndexAndConfigs(@NotNull IAbilityContext context) {
        Result<Map<String, Object>, ErrorResult> result;
        JSONObject indexAndConfigs;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            indexAndConfigs = ConfigCenter.getInstance().getIndexAndConfigs();
        } catch (Exception e) {
            result = new Result<>(null, new ErrorResult("500", "未知错误: " + e.getMessage(), (Map) null, 4, (DefaultConstructorMarker) null));
        }
        if (indexAndConfigs == null) {
            return new Result<>(null, new ErrorResult("500", "IndexAndConfigs null", (Map) null, 4, (DefaultConstructorMarker) null));
        }
        com.alibaba.fastjson.JSONObject object = JSON.parseObject(indexAndConfigs.toString());
        Intrinsics.checkNotNullExpressionValue(object, "JSONObject.parseObject(indexAndConfigs.toString())");
        result = new Result<>(object, null, 2, null);
        return result;
    }

    @Override // com.taobao.android.abilityidl.ability.AbsOrangeAbility
    public void downloadConfigWithParams(@NotNull IAbilityContext context, @NotNull OrangeBetaParams params, @NotNull IAbilityCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            NameSpaceDO nameSpaceDO = new NameSpaceDO();
            nameSpaceDO.setChangeVersion(params.changeVersion);
            nameSpaceDO.highLazy = Integer.valueOf(params.highLazy);
            nameSpaceDO.loadLevel = params.loadLevel;
            nameSpaceDO.md5 = params.md5;
            nameSpaceDO.name = params.name;
            nameSpaceDO.resourceId = params.resourceId;
            nameSpaceDO.type = params.type;
            nameSpaceDO.version = params.version;
            if (ConfigCenter.getInstance().mIsOrangeInit.get()) {
                ConfigCenter.getInstance().loadConfig(nameSpaceDO);
            } else {
                callback.onError(new ErrorResult("500", "Orange not init", (Map) null, 4, (DefaultConstructorMarker) null));
            }
        } catch (Exception e) {
            callback.onError(new ErrorResult("500", "未知错误: " + e.getMessage(), (Map) null, 4, (DefaultConstructorMarker) null));
        }
    }
}
