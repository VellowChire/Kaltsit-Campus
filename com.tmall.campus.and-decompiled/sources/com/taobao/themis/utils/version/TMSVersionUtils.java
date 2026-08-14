package com.taobao.themis.utils.version;

import com.taobao.themis.utils.version.Version;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: TMSVersionUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¨\u0006\b"}, m86443d2 = {"Lcom/taobao/themis/utils/version/TMSVersionUtils;", "", "()V", "compare", "", "version1", "", "version2", "themis_utils_release"}, m86444k = 1, m86445mv = {1, 6, 0}, m86447xi = 48)
public final class TMSVersionUtils {

    @NotNull
    public static final TMSVersionUtils INSTANCE = new TMSVersionUtils();

    @JvmStatic
    public static final int compare(@NotNull String version1, @NotNull String version2) {
        Intrinsics.checkNotNullParameter(version1, "version1");
        Intrinsics.checkNotNullParameter(version2, "version2");
        Version.Companion companion = Version.INSTANCE;
        return companion.fromString(version1).compareTo(companion.fromString(version2));
    }
}
