package com.taobao.themis.kernel.utils;

import android.content.Context;
import com.p1580ut.device.UTDevice;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.themis.kernel.basic.TMSLogger;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: TMSABTestUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m86443d2 = {"Lcom/taobao/themis/kernel/utils/TMSABBucketGenerator;", "", "()V", "sBucketMap", "Ljava/util/concurrent/ConcurrentHashMap;", "", "", "getBucketId", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "bucketName", "themis_kernel_release"}, m86444k = 1, m86445mv = {1, 6, 0}, m86447xi = 48)
public final class TMSABBucketGenerator {

    @NotNull
    public static final TMSABBucketGenerator INSTANCE = new TMSABBucketGenerator();

    @NotNull
    public static final ConcurrentHashMap<String, Integer> sBucketMap = new ConcurrentHashMap<>();

    public final int getBucketId(@NotNull Context context, @NotNull String bucketName) {
        double dAbs;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bucketName, "bucketName");
        ConcurrentHashMap<String, Integer> concurrentHashMap = sBucketMap;
        Integer num = concurrentHashMap.get(bucketName);
        if (num != null) {
            return num.intValue();
        }
        String utdid = UTDevice.getUtdid(context);
        if (utdid == null || utdid.length() == 0) {
            return -1;
        }
        if (TMSConfigUtils.enableFixExpBucketIsolate()) {
            dAbs = Math.abs((Intrinsics.stringPlus(utdid, bucketName).hashCode() % 49993) % 100);
        } else {
            dAbs = Math.abs((utdid.hashCode() % 49993) % 100);
        }
        int i = (int) dAbs;
        concurrentHashMap.put(bucketName, Integer.valueOf(i));
        TMSLogger.m78603e("TMSBucket", "bucketName: " + bucketName + " BucketId: " + i);
        return i;
    }
}
