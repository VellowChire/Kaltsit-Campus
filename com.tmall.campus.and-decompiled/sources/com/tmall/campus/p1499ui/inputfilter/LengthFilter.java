package com.tmall.campus.p1499ui.inputfilter;

import android.text.InputFilter;
import android.text.Spanned;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: LengthFilter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J:\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m86443d2 = {"Lcom/tmall/campus/ui/inputfilter/LengthFilter;", "Landroid/text/InputFilter;", "maxLen", "", "(I)V", AtomString.ATOM_EXT_filter, "", "source", "start", "end", "dest", "Landroid/text/Spanned;", "dstart", "dend", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class LengthFilter implements InputFilter {
    public final int maxLen;

    public LengthFilter(int i) {
        this.maxLen = i;
    }

    @Override // android.text.InputFilter
    @NotNull
    public CharSequence filter(@NotNull CharSequence source, int start, int end, @Nullable Spanned dest, int dstart, int dend) {
        Intrinsics.checkNotNullParameter(source, "source");
        int length = this.maxLen - (dest != null ? dest.length() - (dend - dstart) : 0);
        if (length <= 0) {
            return "";
        }
        if (length >= end - start) {
            return source;
        }
        int i = length + start;
        if (Character.isHighSurrogate(source.charAt(i - 1)) && i - 1 == start) {
            return "";
        }
        return source.subSequence(start, i);
    }
}
