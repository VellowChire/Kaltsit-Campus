package com.tmall.campus.home.seckill.timer;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: TimerUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0006¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/home/seckill/timer/TimerUtils;", "", "()V", "formatMillisecond", "", "millisecond", "", "formatNum", "time", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class TimerUtils {

    @NotNull
    public static final TimerUtils INSTANCE = new TimerUtils();

    @NotNull
    public final String formatNum(int time) {
        if (time >= 10) {
            return String.valueOf(time);
        }
        StringBuilder sb = new StringBuilder();
        sb.append('0');
        sb.append(time);
        return sb.toString();
    }

    @NotNull
    public final String formatMillisecond(int millisecond) {
        if (millisecond > 99) {
            return String.valueOf(millisecond / 10);
        }
        if (millisecond <= 9) {
            StringBuilder sb = new StringBuilder();
            sb.append('0');
            sb.append(millisecond);
            return sb.toString();
        }
        return String.valueOf(millisecond);
    }
}
