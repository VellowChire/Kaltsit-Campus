package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import com.taobao.accs.common.Constants;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NavBar.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class NavBarShareParams {

    @JvmField
    @NotNull
    public String businessId;

    @JvmField
    @Nullable
    public String image;

    @JvmField
    @Nullable
    public String text;

    @JvmField
    @Nullable
    public String title;

    @JvmField
    @NotNull
    public String url;

    public NavBarShareParams() {
        this.businessId = "";
        this.url = "";
    }

    public NavBarShareParams(@Nullable Map<String, ? extends Object> map) {
        this();
        String stringValueOrDefault = MegaUtils.getStringValueOrDefault(map, Constants.KEY_BUSINESSID, null);
        if (stringValueOrDefault == null) {
            throw new RuntimeException("businessId 参数必传！");
        }
        this.businessId = stringValueOrDefault;
        this.title = MegaUtils.getStringValueOrDefault(map, "title", null);
        this.text = MegaUtils.getStringValueOrDefault(map, "text", null);
        this.image = MegaUtils.getStringValueOrDefault(map, "image", null);
        String stringValueOrDefault2 = MegaUtils.getStringValueOrDefault(map, "url", null);
        if (stringValueOrDefault2 == null) {
            throw new RuntimeException("url 参数必传！");
        }
        this.url = stringValueOrDefault2;
    }
}
