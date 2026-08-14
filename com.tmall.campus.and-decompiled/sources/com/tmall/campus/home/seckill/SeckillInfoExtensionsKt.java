package com.tmall.campus.home.seckill;

import com.tmall.campus.home.seckill.bean.SeckillInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SeckillInfoExtensions.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0002\u001a\u0011\u0010\u0004\u001a\u00020\u0005*\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, m86443d2 = {"isContentValid", "", "Lcom/tmall/campus/home/seckill/bean/SeckillInfo;", "isTimerValid", "second", "", "(Ljava/lang/Long;)J", "biz_home_release"}, m86444k = 2, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class SeckillInfoExtensionsKt {
    public static final boolean isTimerValid(@NotNull SeckillInfo seckillInfo) {
        Intrinsics.checkNotNullParameter(seckillInfo, "<this>");
        return (seckillInfo.getActiveTime() == null || seckillInfo.getEndTime() == null) ? false : true;
    }

    public static final boolean isContentValid(@NotNull SeckillInfo seckillInfo) {
        Intrinsics.checkNotNullParameter(seckillInfo, "<this>");
        String imgUrl = seckillInfo.getImgUrl();
        return !(imgUrl == null || StringsKt__StringsJVMKt.isBlank(imgUrl));
    }

    public static final long second(@Nullable Long l) {
        return (l != null ? l.longValue() : 0L) / ((long) 1000);
    }
}
