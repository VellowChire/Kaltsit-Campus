package com.tmall.campus.p1499ui.inputfilter;

import android.text.InputFilter;
import android.text.Spanned;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NoSpaceInputFilter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J>\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007H\u0016¨\u0006\r"}, m86443d2 = {"Lcom/tmall/campus/ui/inputfilter/NoSpaceInputFilter;", "Landroid/text/InputFilter;", "()V", AtomString.ATOM_EXT_filter, "", "source", "start", "", "end", "dest", "Landroid/text/Spanned;", "dstart", "dend", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nNoSpaceInputFilter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NoSpaceInputFilter.kt\ncom/tmall/campus/ui/inputfilter/NoSpaceInputFilter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,20:1\n1#2:21\n*E\n"})
public final class NoSpaceInputFilter implements InputFilter {
    @Override // android.text.InputFilter
    @Nullable
    public CharSequence filter(@Nullable CharSequence source, int start, int end, @Nullable Spanned dest, int dstart, int dend) {
        while (start < end) {
            if (source != null && Character.isWhitespace(source.charAt(start))) {
                return "";
            }
            start++;
        }
        return null;
    }
}
