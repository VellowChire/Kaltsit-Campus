package com.taobao.themis.kernel.utils;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TMSTraceUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ7\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ7\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010"}, m86443d2 = {"Lcom/taobao/themis/kernel/utils/TMSTraceUtils;", "", "", "sectionName", "", "id", "Lkotlin/Pair;", "arg", "", "asyncBegin", "(Ljava/lang/String;JLkotlin/Pair;)V", "asyncEnd", "generateTraceId", "()J", "<init>", "()V", "themis_kernel_release"}, m86444k = 1, m86445mv = {1, 6, 0})
public final class TMSTraceUtils {

    @NotNull
    public static final TMSTraceUtils INSTANCE = new TMSTraceUtils();

    @JvmStatic
    public static final void asyncBegin(@NotNull String sectionName, long id, @Nullable Pair<String, String> arg) {
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
    }

    @JvmStatic
    public static final void asyncEnd(@NotNull String sectionName, long id, @Nullable Pair<String, String> arg) {
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
    }

    @JvmStatic
    public static final long generateTraceId() {
        return 0L;
    }

    public static /* synthetic */ void asyncBegin$default(String str, long j, Pair pair, int i, Object obj) {
        if ((i & 4) != 0) {
            pair = null;
        }
        asyncBegin(str, j, pair);
    }

    public static /* synthetic */ void asyncEnd$default(String str, long j, Pair pair, int i, Object obj) {
        if ((i & 4) != 0) {
            pair = null;
        }
        asyncEnd(str, j, pair);
    }
}
