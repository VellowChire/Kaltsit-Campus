package com.taobao.themis.web.runtime;

import com.taobao.themis.external.embed.StartParams;
import com.taobao.themis.external.embed.WebStartParams;
import com.taobao.themis.kernel.TMSInstance;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TMSWebUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class TMSWebUtils {

    @NotNull
    public static final TMSWebUtils INSTANCE = new TMSWebUtils();

    @JvmStatic
    @Nullable
    public static final WebStartParams getWebStartEmbedParams(@NotNull TMSInstance instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        StartParams startParams = (StartParams) instance.getData(StartParams.class);
        if (startParams == null || !(startParams instanceof WebStartParams)) {
            startParams = null;
        }
        return (WebStartParams) startParams;
    }
}
