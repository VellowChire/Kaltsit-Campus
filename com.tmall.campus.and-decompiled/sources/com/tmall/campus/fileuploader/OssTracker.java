package com.tmall.campus.fileuploader;

import com.taobao.tao.log.TLogConstant;
import com.tmall.campus.logger.Logger;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: OssTracker.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ!\u0010\u0006\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\b\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\b\u0010\u0007¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/fileuploader/OssTracker;", "", "", "", "args", "", "success", "([Ljava/lang/String;)V", "fail", "<init>", "()V", "campus_fileuploader_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class OssTracker {

    @NotNull
    public static final OssTracker INSTANCE = new OssTracker();

    public final void success(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.INSTANCE.info(TLogConstant.TOKEN_TYPE_OSS, "upload", 1000, true, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void fail(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.INSTANCE.info(TLogConstant.TOKEN_TYPE_OSS, "upload", 1001, false, (String[]) Arrays.copyOf(args, args.length));
    }
}
