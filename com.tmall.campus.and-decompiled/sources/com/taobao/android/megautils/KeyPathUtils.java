package com.taobao.android.megautils;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import java.util.Map;
import java.util.StringTokenizer;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: KeyPathUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J.\u0010\u0005\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00012\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0007J\u001c\u0010\f\u001a\u0004\u0018\u00010\u00012\u0006\u0010\r\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0007J$\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m86443d2 = {"Lcom/taobao/android/megautils/KeyPathUtils;", "", "()V", "DELIMITER", "", "getOrSetValue", "tokens", "Ljava/util/StringTokenizer;", "src", "isSet", "", "value", "getValue", "keyPath", "setValue", "megaUtils_release"}, m86444k = 1, m86445mv = {1, 4, 1})
public final class KeyPathUtils {

    @NotNull
    public static final String DELIMITER = " .[]";

    @NotNull
    public static final KeyPathUtils INSTANCE = new KeyPathUtils();

    private KeyPathUtils() {
    }

    @JvmStatic
    @Nullable
    public static final Object getValue(@NotNull String keyPath, @Nullable Object src) {
        Intrinsics.checkNotNullParameter(keyPath, "keyPath");
        return getOrSetValue(new StringTokenizer(keyPath, DELIMITER, false), src, false, null);
    }

    @JvmStatic
    public static final boolean setValue(@NotNull String keyPath, @Nullable Object src, @Nullable Object value) {
        Intrinsics.checkNotNullParameter(keyPath, "keyPath");
        return Intrinsics.areEqual(getOrSetValue(new StringTokenizer(keyPath, DELIMITER, false), src, true, value), Boolean.TRUE);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0066  */
    @JvmStatic
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object getOrSetValue(@NotNull StringTokenizer tokens, @Nullable Object src, boolean isSet, @Nullable Object value) {
        Intrinsics.checkNotNullParameter(tokens, "tokens");
        if (src == null || !tokens.hasMoreTokens()) {
            return src;
        }
        do {
            String token = tokens.nextToken();
            if (src instanceof JSONObject) {
                if (isSet && !tokens.hasMoreTokens()) {
                    ((Map) src).put(token, value);
                    return Boolean.TRUE;
                }
                src = ((JSONObject) src).get(token);
            } else if (src instanceof JSONArray) {
                Intrinsics.checkNotNullExpressionValue(token, "token");
                Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(token);
                if (intOrNull != null) {
                    JSONArray jSONArray = (JSONArray) src;
                    if (jSONArray.size() <= intOrNull.intValue()) {
                        src = null;
                    } else {
                        if (isSet && !tokens.hasMoreTokens()) {
                            jSONArray.set(intOrNull.intValue(), value);
                            return Boolean.TRUE;
                        }
                        src = jSONArray.get(intOrNull.intValue());
                    }
                }
            }
            if (src == null) {
                break;
            }
        } while (tokens.hasMoreTokens());
        return isSet ? Boolean.FALSE : src;
    }
}
