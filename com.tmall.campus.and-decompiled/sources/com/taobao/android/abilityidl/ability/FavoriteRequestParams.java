package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Favorite.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class FavoriteRequestParams {

    @JvmField
    @Nullable
    public Map<String, ? extends Object> ext;

    /* JADX INFO: renamed from: id */
    @JvmField
    @NotNull
    public String f71192id;

    @JvmField
    @NotNull
    public String type;

    public FavoriteRequestParams() {
        this.f71192id = "";
        this.type = "";
    }

    public FavoriteRequestParams(@Nullable Map<String, ? extends Object> map) {
        this();
        String stringValueOrDefault = MegaUtils.getStringValueOrDefault(map, "id", null);
        if (stringValueOrDefault == null) {
            throw new RuntimeException("id 参数必传！");
        }
        this.f71192id = stringValueOrDefault;
        String strCast2Enum = FavoriteItemType.Companion.cast2Enum(MegaUtils.getStringValueOrDefault(map, "type", null));
        if (strCast2Enum == null) {
            throw new RuntimeException("type 参数必传！");
        }
        this.type = strCast2Enum;
        this.ext = MegaUtils.getMapValueOrDefault(map, "ext");
    }
}
