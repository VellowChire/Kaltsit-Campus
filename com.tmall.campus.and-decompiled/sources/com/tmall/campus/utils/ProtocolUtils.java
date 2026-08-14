package com.tmall.campus.utils;

import android.graphics.Color;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.View;
import android.widget.TextView;
import com.taobao.android.dinamicx.DXMsgConstant;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ProtocolUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0010B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JF\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\n2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/utils/ProtocolUtils;", "", "()V", "generateProtocol", "", "displayTv", "Landroid/widget/TextView;", "content", "", "keywords", "", "color", "setUserLine", "", "clickListener", "Lcom/tmall/campus/utils/ProtocolClickListener;", "UrlClickableSpan", "campus_utils_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class ProtocolUtils {

    @NotNull
    public static final ProtocolUtils INSTANCE = new ProtocolUtils();

    public final void generateProtocol(@Nullable TextView displayTv, @Nullable String content, @NotNull Map<String, String> keywords, @NotNull final String color, final boolean setUserLine, @NotNull ProtocolClickListener clickListener) {
        Intrinsics.checkNotNullParameter(keywords, "keywords");
        Intrinsics.checkNotNullParameter(color, "color");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        if (displayTv == null || content == null) {
            return;
        }
        try {
            SpannableString spannableString = new SpannableString(content);
            for (Map.Entry<String, String> entry : keywords.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                for (MatchResult matchResult : Regex.findAll$default(new Regex(Regex.INSTANCE.escape(key)), content, 0, 2, null)) {
                    int first = matchResult.getRange().getFirst();
                    int last = matchResult.getRange().getLast() + 1;
                    spannableString.setSpan(new UrlClickableSpan(value, key, clickListener), first, last, 290);
                    spannableString.setSpan(new ClickableSpan() { // from class: com.tmall.campus.utils.ProtocolUtils.generateProtocol.1
                        @Override // android.text.style.ClickableSpan
                        public void onClick(@NotNull View view) {
                            Intrinsics.checkNotNullParameter(view, "view");
                        }

                        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                        public void updateDrawState(@NotNull TextPaint ds) {
                            Intrinsics.checkNotNullParameter(ds, "ds");
                            super.updateDrawState(ds);
                            if (color.length() > 0) {
                                ds.setColor(Color.parseColor(color));
                            }
                            ds.setUnderlineText(setUserLine);
                        }
                    }, first, last, 290);
                }
            }
            displayTv.setText(spannableString);
            displayTv.setMovementMethod(LinkMovementMethod.getInstance());
            displayTv.setVisibility(0);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: compiled from: ProtocolUtils.kt */
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/utils/ProtocolUtils$UrlClickableSpan;", "Landroid/text/style/URLSpan;", "url", "", "keyword", "clickListener", "Lcom/tmall/campus/utils/ProtocolClickListener;", "(Ljava/lang/String;Ljava/lang/String;Lcom/tmall/campus/utils/ProtocolClickListener;)V", AtomString.ATOM_EXT_onClick, "", DXMsgConstant.DX_MSG_WIDGET, "Landroid/view/View;", "campus_utils_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class UrlClickableSpan extends URLSpan {

        @NotNull
        private final ProtocolClickListener clickListener;

        @NotNull
        private final String keyword;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UrlClickableSpan(@Nullable String str, @NotNull String keyword, @NotNull ProtocolClickListener clickListener) {
            super(str);
            Intrinsics.checkNotNullParameter(keyword, "keyword");
            Intrinsics.checkNotNullParameter(clickListener, "clickListener");
            this.keyword = keyword;
            this.clickListener = clickListener;
        }

        @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
        public void onClick(@NotNull View widget) {
            Intrinsics.checkNotNullParameter(widget, "widget");
            if (widget.getContext() != null) {
                ProtocolClickListener protocolClickListener = this.clickListener;
                String url = getURL();
                Intrinsics.checkNotNullExpressionValue(url, "getURL(...)");
                protocolClickListener.onKeywordClick(url, this.keyword);
            }
        }
    }
}
