package com.tmall.campus.p1499ui.util;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: BannerUtil.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/ui/util/BannerUtil;", "", "()V", "getRealPosition", "", "isInfiniteLoop", "", "position", "realCount", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class BannerUtil {

    @NotNull
    public static final BannerUtil INSTANCE = new BannerUtil();

    public final int getRealPosition(boolean isInfiniteLoop, int position, int realCount) {
        if (!isInfiniteLoop) {
            return position;
        }
        if (position == 0) {
            return realCount - 1;
        }
        if (position == realCount + 1) {
            return 0;
        }
        return position - 1;
    }
}
