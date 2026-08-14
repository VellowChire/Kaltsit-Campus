package com.tmall.campus.mesh;

import com.tmall.campus.logger.Logger;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: MeshLogger.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ9\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\b\"\u00020\u0002¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000f"}, m86443d2 = {"Lcom/tmall/campus/mesh/MeshLogger;", "", "", "subpoint", "", "eventId", "", "isSuccess", "", "args", "", "report", "(Ljava/lang/String;IZ[Ljava/lang/String;)V", "<init>", "()V", "biz_mesh_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class MeshLogger {

    @NotNull
    public static final MeshLogger INSTANCE = new MeshLogger();

    public final void report(@NotNull String subpoint, int eventId, boolean isSuccess, @NotNull String... args) {
        Intrinsics.checkNotNullParameter(subpoint, "subpoint");
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.INSTANCE.info("meshLight", subpoint, eventId, isSuccess, (String[]) Arrays.copyOf(args, args.length));
    }
}
