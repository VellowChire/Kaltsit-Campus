package com.mxchip.sdk.mesh.util;

import com.taobao.login4android.biz.alipaysso.AlipayConstant;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MeshMessageUtil.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\fJ\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m86443d2 = {"Lcom/mxchip/sdk/mesh/util/MeshMessageUtil;", "", "", "getNextMeshMessageTid", "()Ljava/lang/String;", "tid", AlipayConstant.SSO_ALIPAY_UUID_KEY, "generateCallbackKey$lib_mesh_release", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "generateCallbackKey", "", "initTid", "()V", "Ljava/util/concurrent/atomic/AtomicInteger;", "tidAtomic", "Ljava/util/concurrent/atomic/AtomicInteger;", "<init>", "lib-mesh_release"}, m86444k = 1, m86445mv = {1, 8, 0})
public final class MeshMessageUtil {

    @NotNull
    public static final MeshMessageUtil INSTANCE = new MeshMessageUtil();

    @Nullable
    public static AtomicInteger tidAtomic;

    public final void initTid() {
        tidAtomic = new AtomicInteger();
        long jCurrentTimeMillis = (System.currentTimeMillis() / ((long) 1000)) % ((long) 255);
        AtomicInteger atomicInteger = tidAtomic;
        Intrinsics.checkNotNull(atomicInteger);
        atomicInteger.set((int) jCurrentTimeMillis);
    }

    @NotNull
    public final String getNextMeshMessageTid() {
        int iIncrementAndGet;
        if (tidAtomic == null) {
            initTid();
        }
        AtomicInteger atomicInteger = tidAtomic;
        Intrinsics.checkNotNull(atomicInteger);
        if (atomicInteger.get() == 255) {
            AtomicInteger atomicInteger2 = tidAtomic;
            Intrinsics.checkNotNull(atomicInteger2);
            atomicInteger2.set(1);
            AtomicInteger atomicInteger3 = tidAtomic;
            Intrinsics.checkNotNull(atomicInteger3);
            iIncrementAndGet = atomicInteger3.get();
        } else {
            AtomicInteger atomicInteger4 = tidAtomic;
            Intrinsics.checkNotNull(atomicInteger4);
            iIncrementAndGet = atomicInteger4.incrementAndGet();
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%02X", Arrays.copyOf(new Object[]{Integer.valueOf(iIncrementAndGet)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        return str;
    }

    @NotNull
    public final String generateCallbackKey$lib_mesh_release(@NotNull String tid, @NotNull String uuid) {
        Intrinsics.checkNotNullParameter(tid, "tid");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        String upperCase = uuid.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        return tid + "_" + upperCase;
    }
}
