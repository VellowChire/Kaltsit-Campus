package com.taobao.android.megautils;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.alibaba.fastjson.JSONObject;
import java.io.Serializable;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: DataAssemblyUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007J\u001e\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007H\u0007¨\u0006\f"}, m86443d2 = {"Lcom/taobao/android/megautils/DataAssemblyUtils;", "", "()V", "addJson2Bundle", "Landroid/os/Bundle;", "target", "paramsJson", "Lcom/alibaba/fastjson/JSONObject;", "assembleUrlParams", "", "url", "queryParams", "megaUtils_release"}, m86444k = 1, m86445mv = {1, 4, 1})
public final class DataAssemblyUtils {

    @NotNull
    public static final DataAssemblyUtils INSTANCE = new DataAssemblyUtils();

    private DataAssemblyUtils() {
    }

    @JvmStatic
    @Nullable
    public static final String assembleUrlParams(@Nullable String url, @Nullable JSONObject queryParams) {
        if (TextUtils.isEmpty(url) || queryParams == null) {
            return url;
        }
        Uri.Builder builderBuildUpon = Uri.parse(url).buildUpon();
        for (Map.Entry<String, Object> entry : queryParams.entrySet()) {
            if (!TextUtils.isEmpty(entry.getKey()) && entry.getValue() != null) {
                builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue().toString());
            }
        }
        return builderBuildUpon.build().toString();
    }

    @JvmStatic
    @NotNull
    public static final Bundle addJson2Bundle(@Nullable Bundle target, @Nullable JSONObject paramsJson) {
        if (target == null) {
            target = new Bundle();
        }
        if (paramsJson != null) {
            Set<String> setKeySet = paramsJson.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "paramsJson.keys");
            for (String str : setKeySet) {
                if (!TextUtils.isEmpty(str)) {
                    Object obj = paramsJson.get(str);
                    if (obj instanceof Boolean) {
                        target.putBoolean(str, ((Boolean) obj).booleanValue());
                    } else if (obj instanceof Integer) {
                        target.putInt(str, ((Number) obj).intValue());
                    } else if (obj instanceof Double) {
                        target.putDouble(str, ((Number) obj).doubleValue());
                    } else if (obj instanceof Long) {
                        target.putLong(str, ((Number) obj).longValue());
                    } else if (obj instanceof String) {
                        target.putString(str, (String) obj);
                    } else if (obj instanceof Serializable) {
                        target.putSerializable(str, (Serializable) obj);
                    }
                }
            }
        }
        return target;
    }
}
