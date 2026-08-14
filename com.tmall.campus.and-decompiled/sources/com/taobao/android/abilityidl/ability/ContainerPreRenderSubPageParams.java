package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Container.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class ContainerPreRenderSubPageParams {

    @JvmField
    @NotNull
    public String pageID;

    @JvmField
    @Nullable
    public Map<String, ? extends Object> props;

    public ContainerPreRenderSubPageParams() {
        this.pageID = "";
    }

    public ContainerPreRenderSubPageParams(@Nullable Map<String, ? extends Object> map) {
        this();
        String stringValueOrDefault = MegaUtils.getStringValueOrDefault(map, "pageID", null);
        if (stringValueOrDefault == null) {
            throw new RuntimeException("pageID 参数必传！");
        }
        this.pageID = stringValueOrDefault;
        this.props = MegaUtils.getMapValueOrDefault(map, "props");
    }
}
