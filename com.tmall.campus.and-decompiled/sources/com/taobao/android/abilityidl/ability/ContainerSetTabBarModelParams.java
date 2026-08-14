package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Container.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class ContainerSetTabBarModelParams {

    @JvmField
    @Nullable
    public String iconNormal;

    @JvmField
    @Nullable
    public String iconSelected;

    @JvmField
    public int index;

    @JvmField
    @Nullable
    public String label;

    @JvmField
    @Nullable
    public String pageId;

    @JvmField
    @Nullable
    public ContainerQueryPass queryPass;

    public ContainerSetTabBarModelParams() {
    }

    public ContainerSetTabBarModelParams(@Nullable Map<String, ? extends Object> map) {
        this();
        Integer intValueOrDefault = MegaUtils.getIntValueOrDefault(map, "index", null);
        if (intValueOrDefault == null) {
            throw new RuntimeException("index 参数必传！");
        }
        this.index = intValueOrDefault.intValue();
        this.pageId = MegaUtils.getStringValueOrDefault(map, "pageId", null);
        this.iconNormal = MegaUtils.getStringValueOrDefault(map, "iconNormal", null);
        this.iconSelected = MegaUtils.getStringValueOrDefault(map, "iconSelected", null);
        this.queryPass = (map == null || !map.containsKey("queryPass")) ? null : new ContainerQueryPass(MegaUtils.getMapValueOrDefault(map, "queryPass"));
        this.label = MegaUtils.getStringValueOrDefault(map, "label", null);
    }
}
