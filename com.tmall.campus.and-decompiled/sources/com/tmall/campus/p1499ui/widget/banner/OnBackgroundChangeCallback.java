package com.tmall.campus.p1499ui.widget.banner;

import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: OnBackgroundChangeCallback.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006H&J\b\u0010\n\u001a\u00020\u0004H&J\u001e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\rH&¨\u0006\u000e"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/banner/OnBackgroundChangeCallback;", "T", "", "onPageScrolled", "", "realPosition", "", "positionOffset", "", "positionOffsetPixels", "onPageScrolledFinish", "onPageSelected", "pageResList", "", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public interface OnBackgroundChangeCallback<T> {
    void onPageScrolled(int realPosition, float positionOffset, int positionOffsetPixels);

    void onPageScrolledFinish();

    void onPageSelected(int realPosition, @NotNull List<? extends T> pageResList);
}
