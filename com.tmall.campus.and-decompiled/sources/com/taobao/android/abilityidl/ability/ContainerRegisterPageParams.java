package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Container.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class ContainerRegisterPageParams {

    @JvmField
    @Nullable
    public List<String> children;

    @JvmField
    @Nullable
    public ContainerPageGroupConfig groupConfig;

    @JvmField
    @NotNull
    public String pageId;

    @JvmField
    @Nullable
    public String pageType;

    @JvmField
    @NotNull
    public String renderer;

    @JvmField
    @NotNull
    public String url;

    @JvmField
    @Nullable
    public ContainerWindowConfig window;

    public ContainerRegisterPageParams() {
        this.pageId = "";
        this.url = "";
        this.renderer = "web";
    }

    public ContainerRegisterPageParams(@Nullable Map<String, ? extends Object> map) {
        ArrayList arrayList;
        this();
        ContainerWindowConfig containerWindowConfig = null;
        String stringValueOrDefault = MegaUtils.getStringValueOrDefault(map, "pageId", null);
        if (stringValueOrDefault == null) {
            throw new RuntimeException("pageId 参数必传！");
        }
        this.pageId = stringValueOrDefault;
        String stringValueOrDefault2 = MegaUtils.getStringValueOrDefault(map, "url", null);
        if (stringValueOrDefault2 == null) {
            throw new RuntimeException("url 参数必传！");
        }
        this.url = stringValueOrDefault2;
        String strCast2Enum = ContainerRendererMode.Companion.cast2Enum(MegaUtils.getStringValueOrDefault(map, "renderer", "web"));
        this.renderer = strCast2Enum != null ? strCast2Enum : "web";
        this.pageType = MegaUtils.getStringValueOrDefault(map, "pageType", null);
        List<Object> listValueOrDefault = MegaUtils.getListValueOrDefault(map, "children");
        if (listValueOrDefault != null) {
            List<Object> list = listValueOrDefault;
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (Object obj : list) {
                if (obj == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                try {
                    arrayList.add((String) obj);
                } catch (Exception e) {
                    throw new RuntimeException("children 参数类型错误，必须是 List<String> 类型！" + e.getMessage());
                }
                throw new RuntimeException("children 参数类型错误，必须是 List<String> 类型！" + e.getMessage());
            }
        }
        arrayList = null;
        this.children = arrayList;
        this.groupConfig = (map == null || !map.containsKey("groupConfig")) ? null : new ContainerPageGroupConfig(MegaUtils.getMapValueOrDefault(map, "groupConfig"));
        if (map != null && map.containsKey(AtomString.ATOM_EXT_window)) {
            containerWindowConfig = new ContainerWindowConfig(MegaUtils.getMapValueOrDefault(map, AtomString.ATOM_EXT_window));
        }
        this.window = containerWindowConfig;
    }
}
