package com.tmall.campus.ainote.detail;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: CenteredLineHeightSpan.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J8\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m86443d2 = {"Lcom/tmall/campus/ainote/detail/CenteredLineHeightSpan;", "Landroid/text/style/LineHeightSpan;", "height", "", "offsetDown", "(II)V", "chooseHeight", "", "text", "", "start", "end", "spanstartv", "lineHeight", "fm", "Landroid/graphics/Paint$FontMetricsInt;", "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class CenteredLineHeightSpan implements LineHeightSpan {
    public final int height;
    public final int offsetDown;

    public CenteredLineHeightSpan(int i, int i2) {
        this.height = i;
        this.offsetDown = i2;
    }

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(@NotNull CharSequence text, int start, int end, int spanstartv, int lineHeight, @NotNull Paint.FontMetricsInt fm) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(fm, "fm");
        int i = fm.descent - fm.ascent;
        int i2 = this.height;
        if (i >= i2) {
            return;
        }
        int i3 = i2 - i;
        int i4 = ((i3 + 1) / 2) + this.offsetDown;
        int iMax = Math.max(0, i3 - i4);
        int i5 = fm.ascent - i4;
        fm.ascent = i5;
        int i6 = fm.descent + iMax;
        fm.descent = i6;
        fm.top = i5;
        fm.bottom = i6;
    }
}
