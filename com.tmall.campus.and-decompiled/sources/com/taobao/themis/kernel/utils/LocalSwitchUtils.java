package com.taobao.themis.kernel.utils;

import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: LocalSwitchUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, m86443d2 = {"Lcom/taobao/themis/kernel/utils/LocalSwitchUtils;", "", "", "isDebugMode", "()Z", "<init>", "()V", "themis_kernel_release"}, m86444k = 1, m86445mv = {1, 6, 0})
public final class LocalSwitchUtils {

    @NotNull
    public static final LocalSwitchUtils INSTANCE = new LocalSwitchUtils();

    @JvmStatic
    public static final boolean isDebugMode() {
        return new File(Intrinsics.stringPlus("/data/local/tmp/.themis_local_switch/", ".ThemisDebugMode")).exists();
    }
}
