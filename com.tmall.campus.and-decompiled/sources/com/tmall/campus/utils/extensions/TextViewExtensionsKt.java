package com.tmall.campus.utils.extensions;

import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.utils.textview.LinkTouchMovementMethod;
import com.tmall.campus.utils.textview.SpannableTextView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TextViewExtensions.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000>\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\u0014\u0010\u0003\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u001a\u0012\u0010\u0006\u001a\u00020\u0007*\u00020\u00022\u0006\u0010\b\u001a\u00020\u0005\u001a\u001c\u0010\t\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\f\u001a\u001a\u0010\r\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0007\u001a\u001a\u0010\u0010\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007\u001a\"\u0010\u0013\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005\u001a@\u0010\u0018\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\f2\u0014\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001b\u001a@\u0010\u0018\u001a\u00020\u001d*\u00020\u001e2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\f2\u0014\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001b¨\u0006\u001f"}, m86443d2 = {"addStrikeThrough", "", "Landroid/widget/TextView;", "applyVipNicknameStyle", "vipType", "", "calculateWidthForText", "", "text", "setBoldKeyword", "keyword", AtomString.ATOM_EXT_ignoreCase, "", "setBoldText", "start", "end", "setGradientTextColor", "startColor", "endColor", "setHighlight", "fullText", "", "highlightText", "highlightColor", "setHighlightClick", "isBold", AtomString.ATOM_EXT_onClick, "Lkotlin/Function1;", "Landroid/view/View;", "Landroid/text/SpannableStringBuilder;", "Lcom/tmall/campus/utils/textview/SpannableTextView;", "campus_utils_release"}, m86444k = 2, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class TextViewExtensionsKt {
    public static final void addStrikeThrough(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setPaintFlags(textView.getPaintFlags() | 16);
    }

    @NotNull
    public static final SpannableStringBuilder setHighlightClick(@NotNull SpannableTextView spannableTextView, @NotNull CharSequence fullText, @NotNull String highlightText, @NotNull final String highlightColor, final boolean z, @Nullable final Function1<? super View, Unit> function1) {
        Intrinsics.checkNotNullParameter(spannableTextView, "<this>");
        Intrinsics.checkNotNullParameter(fullText, "fullText");
        Intrinsics.checkNotNullParameter(highlightText, "highlightText");
        Intrinsics.checkNotNullParameter(highlightColor, "highlightColor");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fullText);
        if (StringsKt__StringsKt.contains$default(fullText, (CharSequence) highlightText, false, 2, (Object) null)) {
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default(fullText, highlightText, 0, false, 6, (Object) null);
            spannableStringBuilder.setSpan(new ClickableSpan() { // from class: com.tmall.campus.utils.extensions.TextViewExtensionsKt$setHighlightClick$span$1
                @Override // android.text.style.ClickableSpan
                public void onClick(@NotNull View widget) {
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    Function1<View, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(widget);
                    }
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(@NotNull TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    super.updateDrawState(ds);
                    ds.setUnderlineText(false);
                    ds.setColor(Color.parseColor(highlightColor));
                    ds.setFakeBoldText(z);
                }
            }, iIndexOf$default, highlightText.length() + iIndexOf$default, 33);
            spannableTextView.setText(spannableStringBuilder);
            LinkTouchMovementMethod linkTouchMovementMethod = new LinkTouchMovementMethod();
            spannableTextView.setLinkTouchMovementMethod(linkTouchMovementMethod);
            spannableTextView.setMovementMethod(linkTouchMovementMethod);
        }
        return spannableStringBuilder;
    }

    public static final void setHighlightClick(@NotNull TextView textView, @NotNull CharSequence fullText, @NotNull String highlightText, @NotNull final String highlightColor, final boolean z, @Nullable final Function1<? super View, Unit> function1) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(fullText, "fullText");
        Intrinsics.checkNotNullParameter(highlightText, "highlightText");
        Intrinsics.checkNotNullParameter(highlightColor, "highlightColor");
        if (StringsKt__StringsKt.contains$default(fullText, (CharSequence) highlightText, false, 2, (Object) null)) {
            SpannableString spannableString = new SpannableString(fullText);
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default(fullText, highlightText, 0, false, 6, (Object) null);
            spannableString.setSpan(new ClickableSpan() { // from class: com.tmall.campus.utils.extensions.TextViewExtensionsKt$setHighlightClick$span$2
                @Override // android.text.style.ClickableSpan
                public void onClick(@NotNull View widget) {
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    Function1<View, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(widget);
                    }
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(@NotNull TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    super.updateDrawState(ds);
                    ds.setUnderlineText(false);
                    ds.setColor(Color.parseColor(highlightColor));
                    ds.setFakeBoldText(z);
                }
            }, iIndexOf$default, highlightText.length() + iIndexOf$default, 33);
            textView.setText(spannableString);
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        }
    }

    public static final void setHighlight(@NotNull TextView textView, @NotNull CharSequence fullText, @NotNull String highlightText, @NotNull String highlightColor) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(fullText, "fullText");
        Intrinsics.checkNotNullParameter(highlightText, "highlightText");
        Intrinsics.checkNotNullParameter(highlightColor, "highlightColor");
        if (StringsKt__StringsKt.contains$default(fullText, (CharSequence) highlightText, false, 2, (Object) null)) {
            SpannableString spannableString = new SpannableString(fullText);
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default(fullText, highlightText, 0, false, 6, (Object) null);
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor(highlightColor)), iIndexOf$default, highlightText.length() + iIndexOf$default, 33);
            textView.setText(spannableString);
        }
    }

    public static final int calculateWidthForText(@NotNull TextView textView, @NotNull String text) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(text, "text");
        TextPaint paint = textView.getPaint();
        Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
        return (int) paint.measureText(text);
    }

    public static final void setBoldText(@NotNull TextView textView, int i, int i2) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        String string = textView.getText().toString();
        if (i < 0 || i2 > string.length() || i >= i2) {
            return;
        }
        SpannableString spannableString = new SpannableString(string);
        spannableString.setSpan(new StyleSpan(1), i, i2, 33);
        textView.setText(spannableString);
    }

    public static /* synthetic */ void setBoldKeyword$default(TextView textView, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        setBoldKeyword(textView, str, z);
    }

    public static final void setBoldKeyword(@NotNull TextView textView, @NotNull String keyword, boolean z) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default(textView.getText().toString(), keyword, 0, z, 2, (Object) null);
        if (iIndexOf$default != -1) {
            setBoldText(textView, iIndexOf$default, keyword.length() + iIndexOf$default);
        }
    }

    public static final void setGradientTextColor(@NotNull final TextView textView, final int i, final int i2) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (textView.getWidth() > 0) {
            textView.getPaint().setShader(new LinearGradient(0.0f, 0.0f, textView.getWidth(), 0.0f, i, i2, Shader.TileMode.CLAMP));
            textView.invalidate();
        } else {
            textView.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: com.tmall.campus.utils.extensions.TextViewExtensionsKt.setGradientTextColor.1
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public boolean onPreDraw() {
                    try {
                        textView.getViewTreeObserver().removeOnPreDrawListener(this);
                        if (textView.getWidth() <= 0) {
                            return true;
                        }
                        textView.getPaint().setShader(new LinearGradient(0.0f, 0.0f, textView.getWidth(), 0.0f, i, i2, Shader.TileMode.CLAMP));
                        textView.invalidate();
                        return true;
                    } catch (Exception unused) {
                        return true;
                    }
                }
            });
        }
    }

    public static final void applyVipNicknameStyle(@NotNull TextView textView, @Nullable String str) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.getPaint().setShader(null);
        if (Intrinsics.areEqual(str, "PREMIUM")) {
            textView.setTextColor(-2196789);
            setGradientTextColor(textView, -2196789, -6914335);
        } else if (Intrinsics.areEqual(str, "BASIC")) {
            textView.setTextColor(-1000025);
            setGradientTextColor(textView, -1000025, -1923701);
        } else {
            textView.setTextColor(-15132391);
            textView.invalidate();
        }
    }
}
