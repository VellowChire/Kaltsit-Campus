package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CacheTracker.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class CacheTrackerResource {

    @JvmField
    @Nullable
    public String cacheTag;

    @JvmField
    @Nullable
    public Integer encodedBodySize;

    @JvmField
    @NotNull
    public String name;

    @JvmField
    @Nullable
    public Integer transferSize;

    public CacheTrackerResource() {
        this.name = "";
    }

    public CacheTrackerResource(@Nullable Map<String, ? extends Object> map) {
        this();
        String stringValueOrDefault = MegaUtils.getStringValueOrDefault(map, "name", null);
        if (stringValueOrDefault == null) {
            throw new RuntimeException("name 参数必传！");
        }
        this.name = stringValueOrDefault;
        this.cacheTag = MegaUtils.getStringValueOrDefault(map, "cacheTag", null);
        this.transferSize = MegaUtils.getIntValueOrDefault(map, "transferSize", null);
        this.encodedBodySize = MegaUtils.getIntValueOrDefault(map, "encodedBodySize", null);
    }
}
