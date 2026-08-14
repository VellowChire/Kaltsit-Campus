package com.tmall.campus.p1499ui.util;

import com.alibaba.fastjson.JSON;
import com.tmall.campus.utils.DateUtil;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: UTDataUtil.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ+\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/ui/util/UTDataUtil;", "", "", "index", "data", "", "", "getArgsData", "(Ljava/lang/Integer;Ljava/lang/Object;)Ljava/util/Map;", "<init>", "()V", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class UTDataUtil {

    @NotNull
    public static final UTDataUtil INSTANCE = new UTDataUtil();

    @NotNull
    public final Map<String, String> getArgsData(@Nullable Integer index, @NotNull Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        HashMap map = new HashMap();
        if (index != null) {
            try {
                map.put("index", "tmindex" + index);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        String jSONString = JSON.toJSONString(data);
        Intrinsics.checkNotNullExpressionValue(jSONString, "toJSONString(...)");
        map.put("data", jSONString);
        map.put("timeUserTrack", DateUtil.INSTANCE.getCurrentTime());
        return map;
    }
}
