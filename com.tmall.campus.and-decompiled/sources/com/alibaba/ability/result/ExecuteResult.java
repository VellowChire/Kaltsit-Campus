package com.alibaba.ability.result;

import com.taobao.android.dinamic.property.DAttrConstant;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ExecuteResult.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B/\b\u0002\u0012\u001c\u0010\u0002\u001a\u0018\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003j\u0004\u0018\u0001`\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004¢\u0006\u0002\u0010\bJ\u0006\u0010\u0011\u001a\u00020\fJ\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u0013J\u0006\u0010\u0015\u001a\u00020\u0013J\u0006\u0010\u0016\u001a\u00020\u0013J\u001a\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003j\u0002`\u0006H\u0016R*\u0010\u0002\u001a\u0018\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003j\u0004\u0018\u0001`\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0012\u0010\u000b\u001a\u00020\f8\u0004@\u0004X\u0085\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f\u0082\u0001\u0004\u0019\u001a\u001b\u001c¨\u0006\u001d"}, m86443d2 = {"Lcom/alibaba/ability/result/ExecuteResult;", "Lcom/alibaba/ability/result/IAbilityResult;", "data", "", "", "", "Lcom/alibaba/ability/AbilityData;", "type", "(Ljava/util/Map;Ljava/lang/String;)V", "getData", "()Ljava/util/Map;", "mStatusCode", "", "modType", "getModType", "()Ljava/lang/String;", "getType", "getStatusCode", "isFailure", "", "isFinish", "isNone", "isSuccess", "toFormattedData", "Companion", "Lcom/alibaba/ability/result/ErrorResult;", "Lcom/alibaba/ability/result/FinishResult;", "Lcom/alibaba/ability/result/ExecutingResult;", "Lcom/alibaba/ability/result/InternalResult;", "megability_interface_withMetaRelease"}, m86444k = 1, m86445mv = {1, 4, 1})
public abstract class ExecuteResult implements IAbilityResult {

    @NotNull
    public static final String DATA = "data";

    @NotNull
    public static final String DEFAULT_TYPE = "result";

    @NotNull
    public static final String ERR_CODE = "code";

    @NotNull
    public static final String ERR_MSG = "msg";

    @NotNull
    public static final String STATUS_CODE = "statusCode";

    @NotNull
    public static final String TYPE = "type";

    @Nullable
    private final Map<String, Object> data;

    @JvmField
    protected int mStatusCode;

    @NotNull
    private final String type;

    private ExecuteResult(Map<String, ? extends Object> map, String str) {
        this.data = map;
        this.type = str;
    }

    public /* synthetic */ ExecuteResult(Map map, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(map, str);
    }

    @Nullable
    public Map<String, Object> getData() {
        return this.data;
    }

    public /* synthetic */ ExecuteResult(Map map, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(map, (i & 2) != 0 ? "result" : str);
    }

    @NotNull
    public String getType() {
        return this.type;
    }

    @NotNull
    public final String getModType() {
        if (StringsKt__StringsJVMKt.startsWith$default(getType(), DAttrConstant.VIEW_EVENT_FLAG, false, 2, null)) {
            return getType();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(DAttrConstant.VIEW_EVENT_FLAG);
        String type = getType();
        if (type == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String strSubstring = type.substring(0, 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        if (strSubstring == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String upperCase = strSubstring.toUpperCase();
        Intrinsics.checkNotNullExpressionValue(upperCase, "(this as java.lang.String).toUpperCase()");
        sb.append(upperCase);
        String type2 = getType();
        if (type2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String strSubstring2 = type2.substring(1);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "(this as java.lang.String).substring(startIndex)");
        sb.append(strSubstring2);
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().append(\"….substring(1)).toString()");
        return string;
    }

    /* JADX INFO: renamed from: getStatusCode, reason: from getter */
    public final int getMStatusCode() {
        return this.mStatusCode;
    }

    @NotNull
    public Map<String, Object> toFormattedData() {
        HashMap map = new HashMap();
        if (getData() != null) {
            map.put("data", getData());
        }
        if (this.mStatusCode <= 99) {
            String type = getType();
            if (StringsKt__StringsJVMKt.isBlank(type)) {
                type = "result";
            }
            map.put("type", type);
        }
        map.put("statusCode", Integer.valueOf(this.mStatusCode));
        return map;
    }

    public final boolean isSuccess() {
        return this.mStatusCode < 99;
    }

    public final boolean isNone() {
        return this.mStatusCode == 2;
    }

    public final boolean isFinish() {
        return this.mStatusCode == 99;
    }

    public final boolean isFailure() {
        return this.mStatusCode > 99;
    }
}
