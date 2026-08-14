package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Accs.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class AccsSendParams {

    @JvmField
    @NotNull
    public Map<String, ? extends Object> data;

    @JvmField
    @Nullable
    public Map<String, ? extends Object> options;

    @JvmField
    @NotNull
    public String serviceID;

    @JvmField
    @Nullable
    public String tag;

    @JvmField
    @Nullable
    public String userID;

    public AccsSendParams() {
        this.serviceID = "";
        this.data = MapsKt__MapsKt.emptyMap();
    }

    public AccsSendParams(@Nullable Map<String, ? extends Object> map) {
        this();
        String stringValueOrDefault = MegaUtils.getStringValueOrDefault(map, "serviceID", null);
        if (stringValueOrDefault == null) {
            throw new RuntimeException("serviceID 参数必传！");
        }
        this.serviceID = stringValueOrDefault;
        Map<String, ? extends Object> mapValueOrDefault = MegaUtils.getMapValueOrDefault(map, "data");
        if (mapValueOrDefault == null) {
            throw new RuntimeException("data 参数必传！");
        }
        this.data = mapValueOrDefault;
        this.userID = MegaUtils.getStringValueOrDefault(map, "userID", null);
        this.tag = MegaUtils.getStringValueOrDefault(map, "tag", null);
        this.options = MegaUtils.getMapValueOrDefault(map, WeexContainerFragment.KEY_OPTIONS);
    }
}
