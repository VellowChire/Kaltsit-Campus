package com.alibaba.ability.result;

import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ExecuteResult.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0013B9\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u001e\b\u0002\u0010\u0007\u001a\u0018\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\bj\u0004\u0018\u0001`\n¢\u0006\u0002\u0010\u000bBA\b\u0017\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u001e\b\u0002\u0010\u0007\u001a\u0018\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\bj\u0004\u0018\u0001`\n\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\rB9\b\u0017\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u001e\b\u0002\u0010\u0007\u001a\u0018\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\bj\u0004\u0018\u0001`\n¢\u0006\u0002\u0010\u000eJ\u001a\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\t0\bj\u0002`\nH\u0016R\u0011\u0010\f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u0014"}, m86443d2 = {"Lcom/alibaba/ability/result/ErrorResult;", "Lcom/alibaba/ability/result/ExecuteResult;", "Lcom/alibaba/ability/result/IErrorResult;", "statusCode", "", "msg", "", "data", "", "", "Lcom/alibaba/ability/AbilityData;", "(ILjava/lang/String;Ljava/util/Map;)V", "code", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;I)V", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getCode", "()Ljava/lang/String;", "getMsg", "toFormattedData", "StandardError", "megability_interface_withMetaRelease"}, m86444k = 1, m86445mv = {1, 4, 1})
public final class ErrorResult extends ExecuteResult implements IErrorResult {

    @NotNull
    private final String code;

    @NotNull
    private final String msg;

    @JvmOverloads
    public ErrorResult(@NotNull String str) {
        this(str, (String) null, (Map) null, 6, (DefaultConstructorMarker) null);
    }

    @JvmOverloads
    public ErrorResult(@NotNull String str, int i) {
        this(str, null, null, i, 6, null);
    }

    @JvmOverloads
    public ErrorResult(@NotNull String str, @NotNull String str2) {
        this(str, str2, (Map) null, 4, (DefaultConstructorMarker) null);
    }

    @JvmOverloads
    public ErrorResult(@NotNull String str, @NotNull String str2, int i) {
        this(str, str2, null, i, 4, null);
    }

    /* JADX INFO: compiled from: ExecuteResult.kt */
    @Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m86443d2 = {"Lcom/alibaba/ability/result/ErrorResult$StandardError;", "", "Companion", "megability_interface_withMetaRelease"}, m86444k = 1, m86445mv = {1, 4, 1})
    public static final class StandardError {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @JvmStatic
        @NotNull
        public static final ErrorResult containerExtensionNotFound(@Nullable String str) {
            return INSTANCE.containerExtensionNotFound(str);
        }

        @JvmStatic
        @NotNull
        public static final ErrorResult containerInstanceNotFound(@Nullable String str) {
            return INSTANCE.containerInstanceNotFound(str);
        }

        @JvmStatic
        @NotNull
        public static final ErrorResult containerPageNotFound(@Nullable String str) {
            return INSTANCE.containerPageNotFound(str);
        }

        @JvmStatic
        @NotNull
        public static final ErrorResult forbidden(@Nullable String str) {
            return INSTANCE.forbidden(str);
        }

        @JvmStatic
        @NotNull
        public static final ErrorResult megaException(@Nullable String str) {
            return INSTANCE.megaException(str);
        }

        @JvmStatic
        @NotNull
        public static final ErrorResult paramsInvalid(@Nullable String str) {
            return INSTANCE.paramsInvalid(str);
        }

        /* JADX INFO: compiled from: ExecuteResult.kt */
        @Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007J\u0012\u0010\t\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007J\u0012\u0010\u000b\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007J\u0012\u0010\f\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007¨\u0006\r"}, m86443d2 = {"Lcom/alibaba/ability/result/ErrorResult$StandardError$Companion;", "", "()V", "apiNotFound", "Lcom/alibaba/ability/result/ErrorResult;", "msg", "", "containerExtensionNotFound", "containerInstanceNotFound", "containerPageNotFound", "forbidden", "megaException", "paramsInvalid", "megability_interface_withMetaRelease"}, m86444k = 1, m86445mv = {1, 4, 1})
        public static final class Companion {
            public Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            public final ErrorResult apiNotFound(@Nullable String msg) {
                if (msg == null) {
                    msg = "";
                }
                return new ErrorResult(405, msg, (Map) null, 4, (DefaultConstructorMarker) null);
            }

            @JvmStatic
            @NotNull
            public final ErrorResult paramsInvalid(@Nullable String msg) {
                if (msg == null) {
                    msg = "";
                }
                return new ErrorResult(500, msg, (Map) null, 4, (DefaultConstructorMarker) null);
            }

            @JvmStatic
            @NotNull
            public final ErrorResult forbidden(@Nullable String msg) {
                if (msg == null) {
                    msg = "";
                }
                return new ErrorResult(403, msg, (Map) null, 4, (DefaultConstructorMarker) null);
            }

            @JvmStatic
            @NotNull
            public final ErrorResult megaException(@Nullable String msg) {
                if (msg == null) {
                    msg = "";
                }
                return new ErrorResult(199, msg, (Map) null, 4, (DefaultConstructorMarker) null);
            }

            @JvmStatic
            @NotNull
            public final ErrorResult containerInstanceNotFound(@Nullable String msg) {
                if (msg == null) {
                    msg = "";
                }
                return new ErrorResult(100, msg, (Map) null, 4, (DefaultConstructorMarker) null);
            }

            @JvmStatic
            @NotNull
            public final ErrorResult containerPageNotFound(@Nullable String msg) {
                if (msg == null) {
                    msg = "";
                }
                return new ErrorResult(101, msg, (Map) null, 4, (DefaultConstructorMarker) null);
            }

            @JvmStatic
            @NotNull
            public final ErrorResult containerExtensionNotFound(@Nullable String msg) {
                if (msg == null) {
                    msg = "";
                }
                return new ErrorResult(102, msg, (Map) null, 4, (DefaultConstructorMarker) null);
            }
        }
    }

    @NotNull
    public final String getCode() {
        return this.code;
    }

    @NotNull
    public final String getMsg() {
        return this.msg;
    }

    public /* synthetic */ ErrorResult(int i, String str, Map map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? "" : str, (Map<String, ? extends Object>) ((i2 & 4) != 0 ? null : map));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ErrorResult(int i, @NotNull String msg, @Nullable Map<String, ? extends Object> map) {
        super(map, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.code = MegaStatusCode.INSTANCE.statusCode2ErrorCode(i);
        this.msg = msg;
        this.mStatusCode = i;
    }

    public /* synthetic */ ErrorResult(String str, String str2, Map map, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? null : map, i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ErrorResult(@NotNull String code, @NotNull String msg, @Nullable Map<String, ? extends Object> map, int i) {
        this(code, msg, map);
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.mStatusCode = 1000 + ((i < 0 || i > 2147482647) ? 0 : i);
    }

    public /* synthetic */ ErrorResult(String str, String str2, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? "" : str2, (Map<String, ? extends Object>) ((i & 4) != 0 ? null : map));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public ErrorResult(@NotNull String code, @NotNull String msg, @Nullable Map<String, ? extends Object> map) {
        super(map, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.code = code;
        this.msg = msg;
        this.mStatusCode = 1000;
    }

    @Override // com.alibaba.ability.result.ExecuteResult
    @NotNull
    public Map<String, Object> toFormattedData() {
        Map<String, Object> mutableMap = MapsKt__MapsKt.toMutableMap(super.toFormattedData());
        mutableMap.put("code", this.code);
        mutableMap.put("msg", this.msg);
        return mutableMap;
    }
}
