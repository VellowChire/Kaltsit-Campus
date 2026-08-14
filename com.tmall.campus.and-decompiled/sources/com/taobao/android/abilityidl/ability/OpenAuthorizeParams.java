package com.taobao.android.abilityidl.ability;

import com.ali.user.open.core.util.ParamsConstants;
import com.alibaba.ability.MegaUtils;
import com.alipay.sdk.p048m.p085s.C3770a;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Open.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class OpenAuthorizeParams {

    @JvmField
    @Nullable
    public String accountSite;

    @JvmField
    @Nullable
    public String callMethod;

    @JvmField
    @Nullable
    public Map<String, ? extends Object> extInfo;

    @JvmField
    @Nullable
    public String isvAppId;

    @JvmField
    @Nullable
    public String sceneCode;

    @JvmField
    @NotNull
    public String scopeNicks;

    public OpenAuthorizeParams() {
        this.scopeNicks = "";
    }

    public OpenAuthorizeParams(@Nullable Map<String, ? extends Object> map) {
        this();
        this.callMethod = MegaUtils.getStringValueOrDefault(map, "callMethod", null);
        String stringValueOrDefault = MegaUtils.getStringValueOrDefault(map, "scopeNicks", null);
        if (stringValueOrDefault == null) {
            throw new RuntimeException("scopeNicks 参数必传！");
        }
        this.scopeNicks = stringValueOrDefault;
        this.isvAppId = MegaUtils.getStringValueOrDefault(map, "isvAppId", null);
        this.accountSite = MegaUtils.getStringValueOrDefault(map, "accountSite", null);
        this.sceneCode = MegaUtils.getStringValueOrDefault(map, ParamsConstants.Key.PARAM_SCENE_CODE, null);
        this.extInfo = MegaUtils.getMapValueOrDefault(map, C3770a.f5523y);
    }
}
