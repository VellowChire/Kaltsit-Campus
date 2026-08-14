package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: WidgetService.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class WidgetServiceAddParam {

    @JvmField
    @NotNull
    public String channel;

    @JvmField
    @NotNull
    public String typeID;

    @JvmField
    @NotNull
    public String widgetType;

    public WidgetServiceAddParam() {
        this.typeID = "";
        this.widgetType = "";
        this.channel = "";
    }

    public WidgetServiceAddParam(@Nullable Map<String, ? extends Object> map) {
        this();
        String stringValueOrDefault = MegaUtils.getStringValueOrDefault(map, "typeID", null);
        if (stringValueOrDefault == null) {
            throw new RuntimeException("typeID 参数必传！");
        }
        this.typeID = stringValueOrDefault;
        String stringValueOrDefault2 = MegaUtils.getStringValueOrDefault(map, "widgetType", null);
        if (stringValueOrDefault2 == null) {
            throw new RuntimeException("widgetType 参数必传！");
        }
        this.widgetType = stringValueOrDefault2;
        String stringValueOrDefault3 = MegaUtils.getStringValueOrDefault(map, "channel", null);
        if (stringValueOrDefault3 == null) {
            throw new RuntimeException("channel 参数必传！");
        }
        this.channel = stringValueOrDefault3;
    }
}
