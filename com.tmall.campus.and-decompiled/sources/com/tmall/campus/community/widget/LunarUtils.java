package com.tmall.campus.community.widget;

import com.nlf.calendar.Lunar;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: LunarUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m86443d2 = {"Lcom/tmall/campus/community/widget/LunarUtils;", "", "()V", "getTodayLunarYMD", "", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class LunarUtils {

    @NotNull
    public static final LunarUtils INSTANCE = new LunarUtils();

    @NotNull
    public final String getTodayLunarYMD() {
        StringBuilder sb = new StringBuilder();
        Lunar lunar = new Lunar();
        sb.append(lunar.getYearInGanZhi());
        sb.append("年 ");
        sb.append(lunar.getMonthInChinese());
        sb.append("月");
        sb.append(lunar.getDayInChinese());
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
