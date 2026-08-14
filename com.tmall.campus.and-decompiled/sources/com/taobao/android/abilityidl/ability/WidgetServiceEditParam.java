package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: WidgetService.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class WidgetServiceEditParam {

    @JvmField
    @NotNull
    public String typeID;

    @JvmField
    @NotNull
    public String widgetID;

    public WidgetServiceEditParam() {
        this.typeID = "";
        this.widgetID = "";
    }

    public WidgetServiceEditParam(@Nullable Map<String, ? extends Object> map) {
        this();
        String stringValueOrDefault = MegaUtils.getStringValueOrDefault(map, "typeID", null);
        if (stringValueOrDefault == null) {
            throw new RuntimeException("typeID 参数必传！");
        }
        this.typeID = stringValueOrDefault;
        String stringValueOrDefault2 = MegaUtils.getStringValueOrDefault(map, "widgetID", null);
        if (stringValueOrDefault2 == null) {
            throw new RuntimeException("widgetID 参数必传！");
        }
        this.widgetID = stringValueOrDefault2;
    }
}
