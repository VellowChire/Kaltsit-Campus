package com.taobao.themis.kernel.utils;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: TMSAssertUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u000bB\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\f"}, m86443d2 = {"Lcom/taobao/themis/kernel/utils/TMSAssertUtils;", "", "", "condition", "", "message", "", "assertJava", "(ZLjava/lang/String;)V", "<init>", "()V", "TMSAssertError", "themis_kernel_release"}, m86444k = 1, m86445mv = {1, 6, 0})
public final class TMSAssertUtils {

    @NotNull
    public static final TMSAssertUtils INSTANCE = new TMSAssertUtils();

    @JvmStatic
    public static final void assertJava(boolean condition, @NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    /* JADX INFO: compiled from: TMSAssertUtils.kt */
    @Metadata(m86442d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, m86443d2 = {"Lcom/taobao/themis/kernel/utils/TMSAssertUtils$TMSAssertError;", "Ljava/lang/Error;", "Lkotlin/Error;", "message", "", "(Ljava/lang/String;)V", "themis_kernel_release"}, m86444k = 1, m86445mv = {1, 6, 0}, m86447xi = 48)
    public static final class TMSAssertError extends Error {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TMSAssertError(@NotNull String message) {
            super(message);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }
}
