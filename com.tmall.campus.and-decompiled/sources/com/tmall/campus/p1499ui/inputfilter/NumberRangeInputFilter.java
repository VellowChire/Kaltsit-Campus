package com.tmall.campus.p1499ui.inputfilter;

import android.text.InputFilter;
import android.text.Spanned;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NumberRangeInputFilter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nJ>\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0003H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/ui/inputfilter/NumberRangeInputFilter;", "Landroid/text/InputFilter;", "minValue", "", "maxValue", "maxDigits", "allowTemporaryExceed", "", "(IIIZ)V", "correctValue", "", "inputText", AtomString.ATOM_EXT_filter, "", "source", "start", "end", "dest", "Landroid/text/Spanned;", "dstart", "dend", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class NumberRangeInputFilter implements InputFilter {
    public final boolean allowTemporaryExceed;
    public final int maxDigits;
    public final int maxValue;
    public final int minValue;

    public NumberRangeInputFilter(int i, int i2, int i3, boolean z) {
        this.minValue = i;
        this.maxValue = i2;
        this.maxDigits = i3;
        this.allowTemporaryExceed = z;
    }

    public /* synthetic */ NumberRangeInputFilter(int i, int i2, int i3, boolean z, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, (i4 & 4) != 0 ? 3 : i3, (i4 & 8) != 0 ? true : z);
    }

    @Override // android.text.InputFilter
    @Nullable
    public CharSequence filter(@Nullable CharSequence source, int start, int end, @Nullable Spanned dest, int dstart, int dend) {
        String strSubstring;
        Integer intOrNull;
        if (source != null) {
            if (source.length() != 0) {
                String strValueOf = String.valueOf(dest);
                StringBuilder sb = new StringBuilder();
                String strSubstring2 = strValueOf.substring(0, dstart);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                sb.append(strSubstring2);
                sb.append((Object) source.subSequence(start, end));
                String strSubstring3 = strValueOf.substring(dend);
                Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                sb.append(strSubstring3);
                String string = sb.toString();
                if (string.length() == 0) {
                    return null;
                }
                if (Intrinsics.areEqual(string, "-") && this.minValue < 0) {
                    return null;
                }
                if (StringsKt__StringsJVMKt.startsWith$default(string, "-", false, 2, null)) {
                    strSubstring = string.substring(1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                } else {
                    strSubstring = string;
                }
                if (strSubstring.length() > (this.minValue < 0 ? this.maxDigits + 1 : this.maxDigits) || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(string)) == null) {
                    return "";
                }
                if (this.allowTemporaryExceed) {
                    if (intOrNull.intValue() >= this.minValue) {
                        return null;
                    }
                    return "";
                }
                if (new IntRange(this.minValue, this.maxValue).contains(intOrNull.intValue())) {
                    return null;
                }
                return "";
            }
        }
        return null;
    }

    @NotNull
    public final String correctValue(@NotNull String inputText) {
        Intrinsics.checkNotNullParameter(inputText, "inputText");
        if (inputText.length() == 0) {
            return inputText;
        }
        try {
            Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(inputText);
            if (intOrNull != null) {
                int iIntValue = intOrNull.intValue();
                int i = this.maxValue;
                if (iIntValue > i) {
                    inputText = String.valueOf(i);
                } else {
                    int i2 = this.minValue;
                    if (iIntValue < i2) {
                        inputText = String.valueOf(i2);
                    }
                }
            }
        } catch (Exception unused) {
        }
        return inputText;
    }
}
