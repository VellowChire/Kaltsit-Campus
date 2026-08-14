package com.tmall.campus.and.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CampusAI.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B%\b\u0010\u0012\u001c\u0010\u0002\u001a\u0018\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`\u0005¢\u0006\u0002\u0010\u0006B\u0005¢\u0006\u0002\u0010\u0007R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\"\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/and/abilityidl/ability/CampusAIRequestParams;", "", "data", "", "", "Lcom/alibaba/ability/AbilityData;", "(Ljava/util/Map;)V", "()V", "headers", "method", "url", "megability_idl_interface_for_tmall_campus_release"}, m86444k = 1, m86445mv = {1, 4, 1})
public final class CampusAIRequestParams {

    @JvmField
    @Nullable
    public String data;

    @JvmField
    @Nullable
    public Map<String, ? extends Object> headers;

    @JvmField
    @Nullable
    public String method;

    @JvmField
    @NotNull
    public String url;

    public CampusAIRequestParams() {
        this.url = "";
    }

    public CampusAIRequestParams(@Nullable Map<String, ? extends Object> map) {
        this();
        String stringValueOrDefault = MegaUtils.getStringValueOrDefault(map, "url", null);
        if (stringValueOrDefault == null) {
            throw new RuntimeException("url 参数必传！");
        }
        this.url = stringValueOrDefault;
        this.headers = MegaUtils.getMapValueOrDefault(map, "headers");
        this.data = MegaUtils.getStringValueOrDefault(map, "data", null);
        this.method = MegaUtils.getStringValueOrDefault(map, "method", null);
    }
}
