package com.tmall.campus.p1499ui.widget;

import android.content.Context;
import android.text.Layout;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.util.PaintUtils;
import com.tmall.campus.p1499ui.util.Resource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ExpandTextView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000M\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u000f\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u001c\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\u0010\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\fH\u0002J\u0006\u0010\u001d\u001a\u00020\u0017R\u000e\u0010\u000b\u001a\u00020\fX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\fX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/ExpandTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "DEFAULT_CLOSE_SUFFIX", "", "DEFAULT_OPEN_SUFFIX", "clickableSpan", "com/tmall/campus/ui/widget/ExpandTextView$clickableSpan$1", "Lcom/tmall/campus/ui/widget/ExpandTextView$clickableSpan$1;", "ellipsis", "isExpand", "", "maxLines", "orginText", "setText", "", "text", "", "type", "Landroid/widget/TextView$BufferType;", "setTextInternal", "toggleText", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nExpandTextView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExpandTextView.kt\ncom/tmall/campus/ui/widget/ExpandTextView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n1#1,113:1\n1#2:114\n141#3:115\n130#3,5:116\n*S KotlinDebug\n*F\n+ 1 ExpandTextView.kt\ncom/tmall/campus/ui/widget/ExpandTextView\n*L\n75#1:115\n75#1:116,5\n*E\n"})
public final class ExpandTextView extends AppCompatTextView {

    @NotNull
    public final String DEFAULT_CLOSE_SUFFIX;

    @NotNull
    public final String DEFAULT_OPEN_SUFFIX;

    @NotNull
    public final ExpandTextView$clickableSpan$1 clickableSpan;

    @NotNull
    public final String ellipsis;
    public boolean isExpand;
    public int maxLines;

    @Nullable
    public String orginText;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExpandTextView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExpandTextView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v5, types: [com.tmall.campus.ui.widget.ExpandTextView$clickableSpan$1] */
    public ExpandTextView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.maxLines = 5;
        this.DEFAULT_OPEN_SUFFIX = "更多";
        this.DEFAULT_CLOSE_SUFFIX = " 收起";
        this.ellipsis = "...";
        this.clickableSpan = new ClickableSpan() { // from class: com.tmall.campus.ui.widget.ExpandTextView$clickableSpan$1
            @Override // android.text.style.ClickableSpan
            public void onClick(@NotNull View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                this.this$0.toggleText();
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(@NotNull TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                ds.setUnderlineText(false);
            }
        };
    }

    public final void toggleText() {
        this.isExpand = !this.isExpand;
        String str = this.orginText;
        if (str != null) {
            setTextInternal(str);
        }
    }

    @Override // android.widget.TextView
    public void setText(@Nullable CharSequence text, @Nullable TextView.BufferType type) {
        if (text == null || StringsKt__StringsJVMKt.isBlank(text)) {
            super.setText(text, type);
        }
        this.orginText = String.valueOf(text);
        post(new Runnable() { // from class: com.tmall.campus.ui.widget.ExpandTextView$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                ExpandTextView.setText$lambda$2(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setText$lambda$2(ExpandTextView this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String str = this$0.orginText;
        if (str != null) {
            this$0.setTextInternal(str);
        }
    }

    private final void setTextInternal(String text) {
        CharSequence charSequenceSubSequence;
        if (getLayout() == null || StringsKt__StringsJVMKt.isBlank(text)) {
            return;
        }
        try {
            if (!this.isExpand) {
                StaticLayout staticLayout = new StaticLayout(text, getPaint(), (getWidth() - getPaddingLeft()) - getPaddingRight(), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                int lineCount = staticLayout.getLineCount();
                int i = this.maxLines;
                if (lineCount <= i) {
                    super.setText(text, TextView.BufferType.NORMAL);
                } else {
                    int lineEnd = staticLayout.getLineEnd(i - 1);
                    PaintUtils paintUtils = PaintUtils.INSTANCE;
                    TextPaint paint = getPaint();
                    if (getLayout().getLineRight(this.maxLines - 1) + paintUtils.getTheTextNeedWidth(paint, this.ellipsis + this.DEFAULT_OPEN_SUFFIX) >= getLayout().getWidth()) {
                        lineEnd -= 8;
                    }
                    StringBuilder sb = new StringBuilder();
                    String strSubstring = text.substring(0, lineEnd);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    int length = strSubstring.length() - 1;
                    if (length >= 0) {
                        while (true) {
                            int i2 = length - 1;
                            if (Intrinsics.compare((int) strSubstring.charAt(length), 32) > 0) {
                                charSequenceSubSequence = strSubstring.subSequence(0, length + 1);
                                break;
                            } else if (i2 < 0) {
                                break;
                            } else {
                                length = i2;
                            }
                        }
                        charSequenceSubSequence = "";
                        sb.append(charSequenceSubSequence.toString());
                        sb.append(this.ellipsis);
                        sb.append(this.DEFAULT_OPEN_SUFFIX);
                        String string = sb.toString();
                        SpannableString spannableString = new SpannableString(string);
                        spannableString.setSpan(this.clickableSpan, (string.length() - this.DEFAULT_OPEN_SUFFIX.length()) - this.ellipsis.length(), string.length(), 33);
                        spannableString.setSpan(new ForegroundColorSpan(Resource.INSTANCE.getColor(R$color.ct_ai_warning)), (string.length() - this.DEFAULT_OPEN_SUFFIX.length()) - this.ellipsis.length(), string.length(), 33);
                        super.setText(spannableString, TextView.BufferType.SPANNABLE);
                    } else {
                        charSequenceSubSequence = "";
                        sb.append(charSequenceSubSequence.toString());
                        sb.append(this.ellipsis);
                        sb.append(this.DEFAULT_OPEN_SUFFIX);
                        String string2 = sb.toString();
                        SpannableString spannableString2 = new SpannableString(string2);
                        spannableString2.setSpan(this.clickableSpan, (string2.length() - this.DEFAULT_OPEN_SUFFIX.length()) - this.ellipsis.length(), string2.length(), 33);
                        spannableString2.setSpan(new ForegroundColorSpan(Resource.INSTANCE.getColor(R$color.ct_ai_warning)), (string2.length() - this.DEFAULT_OPEN_SUFFIX.length()) - this.ellipsis.length(), string2.length(), 33);
                        super.setText(spannableString2, TextView.BufferType.SPANNABLE);
                    }
                }
            } else {
                SpannableString spannableString3 = new SpannableString(text + this.DEFAULT_CLOSE_SUFFIX);
                spannableString3.setSpan(this.clickableSpan, text.length(), text.length() + this.DEFAULT_CLOSE_SUFFIX.length(), 33);
                spannableString3.setSpan(new ForegroundColorSpan(Resource.INSTANCE.getColor(R$color.ct_ai_warning)), text.length(), text.length() + this.DEFAULT_CLOSE_SUFFIX.length(), 33);
                super.setText(spannableString3, TextView.BufferType.SPANNABLE);
            }
            setMovementMethod(LinkMovementMethod.getInstance());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
