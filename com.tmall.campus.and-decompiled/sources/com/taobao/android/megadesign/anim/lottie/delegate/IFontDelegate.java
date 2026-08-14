package com.taobao.android.megadesign.anim.lottie.delegate;

import android.graphics.Typeface;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IFontDelegate.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0007"}, m86443d2 = {"Lcom/taobao/android/megadesign/anim/lottie/delegate/IFontDelegate;", "", "fetchFont", "Landroid/graphics/Typeface;", "fontFamily", "", "getFontPath", "megaDesign_release"}, m86444k = 1, m86445mv = {1, 4, 1})
public interface IFontDelegate {
    @Nullable
    Typeface fetchFont(@Nullable String fontFamily);

    @Nullable
    String getFontPath(@Nullable String fontFamily);
}
