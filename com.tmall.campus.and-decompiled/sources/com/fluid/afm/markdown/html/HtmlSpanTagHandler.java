package com.fluid.afm.markdown.html;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import androidx.annotation.NonNull;
import androidx.appcompat.content.res.AppCompatResources;
import com.fluid.afm.C11538R;
import com.fluid.afm.markdown.ElementClickEventCallback;
import com.fluid.afm.markdown.html.SpanTextClickableSpan;
import com.fluid.afm.markdown.image.SuperscriptImageSpan;
import com.fluid.afm.utils.MDLogger;
import com.fluid.afm.utils.ParseUtil;
import com.fluid.afm.utils.Utils;
import com.taobao.android.weex_framework.util.AtomString;
import io.noties.markwon.MarkwonVisitor;
import io.noties.markwon.SpannableBuilder;
import io.noties.markwon.html.CssInlineStyleParser;
import io.noties.markwon.html.CssProperty;
import io.noties.markwon.html.HtmlTag;
import io.noties.markwon.html.MarkwonHtmlRenderer;
import io.noties.markwon.html.TagHandler;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: loaded from: classes4.dex */
public class HtmlSpanTagHandler extends TagHandler {
    private static final String ATTRIBUTE_BACKGROUND_COLOR = "background-color";
    private static final String ATTRIBUTE_COLOR = "color";
    private static final String CLASS_HIGHLIGHT = "highlight";
    private static final String CLASS_POI = "poi";
    private static final String CLASS_RELATED_ENTITY = "related-entity";
    private static final String CLASS_VOICE_TEXT = "voicetext";
    private static final String DEFAULT_POI_COLOR = "#0E489A";
    private static final String TAG = "HtmlSpanTagHandler";
    private final Context context;
    private final ElementClickEventCallback mElementClickEventCallback;

    public HtmlSpanTagHandler(Context context, ElementClickEventCallback elementClickEventCallback) {
        this.context = context;
        this.mElementClickEventCallback = elementClickEventCallback;
    }

    private void handleInner(@NonNull MarkwonVisitor markwonVisitor, @NonNull MarkwonHtmlRenderer markwonHtmlRenderer, @NonNull HtmlTag htmlTag) {
        if (htmlTag.isBlock()) {
            TagHandler.visitChildren(markwonVisitor, markwonHtmlRenderer, htmlTag.getAsBlock());
        }
        handleSpans(markwonVisitor, htmlTag);
    }

    @Override // io.noties.markwon.html.TagHandler
    public void handle(@NonNull MarkwonVisitor markwonVisitor, @NonNull MarkwonHtmlRenderer markwonHtmlRenderer, @NonNull HtmlTag htmlTag) {
        handleInner(markwonVisitor, markwonHtmlRenderer, htmlTag);
    }

    public void handleSpans(@NonNull MarkwonVisitor markwonVisitor, @NonNull HtmlTag htmlTag) {
        String str = htmlTag.attributes().get("style");
        String str2 = htmlTag.attributes().get(AtomString.ATOM_class);
        int iIntValue = 0;
        if (!TextUtils.isEmpty(str)) {
            int iIntValue2 = 0;
            for (CssProperty cssProperty : CssInlineStyleParser.create().parse(str)) {
                String strKey = cssProperty.key();
                strKey.hashCode();
                if (strKey.equals("color")) {
                    iIntValue = ParseUtil.parseColor(cssProperty.value()).intValue();
                } else if (strKey.equals("background-color")) {
                    iIntValue2 = ParseUtil.parseColor(cssProperty.value()).intValue();
                } else {
                    MDLogger.m55716i("unexpected CSS property: %s", cssProperty.key());
                }
            }
            ArrayList arrayList = new ArrayList(3);
            if (iIntValue != 0) {
                arrayList.add(new ForegroundColorSpan(iIntValue));
            }
            if (iIntValue2 != 0) {
                arrayList.add(new BackgroundColorSpan(iIntValue2));
            }
            SpannableBuilder.setSpans(markwonVisitor.builder(), arrayList.toArray(), htmlTag.start(), htmlTag.end());
            return;
        }
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        str2.hashCode();
        switch (str2) {
            case "voicetext":
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(new ForegroundColorSpan(-15047169));
                arrayList2.add(new BackgroundColorSpan(-722689));
                SpannableBuilder.setSpans(markwonVisitor.builder(), arrayList2.toArray(), htmlTag.start(), htmlTag.end());
                return;
            case "highlight":
                ArrayList arrayList3 = new ArrayList(2);
                arrayList3.add(new CustomUnderlineSpan(Color.parseColor("#521677FF"), Utils.dpToPx(this.context, 11.0f)));
                SpannableBuilder.setSpans(markwonVisitor.builder(), arrayList3.toArray(), htmlTag.start(), htmlTag.end());
                return;
            case "markdown-green-color":
                iIntValue = ParseUtil.parseColor("#0e9976").intValue();
                break;
            case "poi":
                setClassPoiSpans(markwonVisitor, htmlTag);
                return;
            case "related-entity":
                setClassRelatedEntitySpans(markwonVisitor, htmlTag);
                return;
            case "markdown-red-color":
                iIntValue = ParseUtil.parseColor("#e62c3b").intValue();
                break;
        }
        ArrayList arrayList4 = new ArrayList(2);
        if (iIntValue != 0) {
            arrayList4.add(new ForegroundColorSpan(iIntValue));
            SpannableBuilder.setSpans(markwonVisitor.builder(), arrayList4.toArray(), htmlTag.start(), htmlTag.end());
        }
    }

    @Override // io.noties.markwon.html.TagHandler
    @NonNull
    public Collection<String> supportedTags() {
        return Collections.singleton(AtomString.ATOM_EXT_span);
    }

    private void setClassPoiSpans(@NonNull MarkwonVisitor markwonVisitor, @NonNull HtmlTag htmlTag) {
        int iIntValue;
        ArrayList arrayList = new ArrayList(3);
        String str = htmlTag.attributes().get("color");
        if (TextUtils.isEmpty(str)) {
            iIntValue = Color.parseColor(DEFAULT_POI_COLOR);
        } else {
            iIntValue = ParseUtil.parseColor(str).intValue();
        }
        arrayList.add(new ForegroundColorSpan(iIntValue));
        String str2 = htmlTag.attributes().get("href");
        SpanTextClickableSpan.ClickableTextType clickableTextType = SpanTextClickableSpan.ClickableTextType.TYPE_POI;
        arrayList.add(new SpanTextClickableSpan(clickableTextType, str2, null, this.mElementClickEventCallback));
        MDLogger.m55712d(TAG, "poi color:" + iIntValue + ",start:" + htmlTag.start() + ",end:" + htmlTag.end() + ",href=" + str2);
        SpannableBuilder.setSpans(markwonVisitor.builder(), arrayList.toArray(), htmlTag.start(), htmlTag.end() + (-1));
        Drawable poiSuperscriptDrawable = getPoiSuperscriptDrawable();
        if (poiSuperscriptDrawable != null) {
            int iDpToPx = Utils.dpToPx(this.context, 12.0f);
            poiSuperscriptDrawable.setBounds(0, 0, iDpToPx, iDpToPx);
            ArrayList arrayList2 = new ArrayList(2);
            arrayList2.add(new SuperscriptImageSpan(poiSuperscriptDrawable));
            arrayList2.add(new SpanTextClickableSpan(clickableTextType, str2, "", null));
            SpannableBuilder.setSpans(markwonVisitor.builder(), arrayList2.toArray(), htmlTag.end() - 1, htmlTag.end());
        }
    }

    private void setClassRelatedEntitySpans(@NonNull MarkwonVisitor markwonVisitor, @NonNull HtmlTag htmlTag) {
        int iIntValue;
        ArrayList arrayList = new ArrayList(3);
        String str = htmlTag.attributes().get("data-entity-id");
        String str2 = htmlTag.attributes().get("color");
        if (TextUtils.isEmpty(str2)) {
            iIntValue = Color.parseColor(DEFAULT_POI_COLOR);
        } else {
            iIntValue = ParseUtil.parseColor(str2).intValue();
        }
        arrayList.add(new ForegroundColorSpan(iIntValue));
        SpanTextClickableSpan.ClickableTextType clickableTextType = SpanTextClickableSpan.ClickableTextType.TYPE_RELATED_ENTITY;
        arrayList.add(new SpanTextClickableSpan(clickableTextType, null, str, this.mElementClickEventCallback));
        MDLogger.m55712d(TAG, "entity color:" + iIntValue + ",start:" + htmlTag.start() + ",end:" + htmlTag.end() + ",entityIdAttr=" + str);
        SpannableBuilder.setSpans(markwonVisitor.builder(), arrayList.toArray(), htmlTag.start(), htmlTag.end() + (-1));
        Drawable relatedEntitySuperscriptDrawable = getRelatedEntitySuperscriptDrawable();
        if (relatedEntitySuperscriptDrawable != null) {
            int iDpToPx = Utils.dpToPx(this.context, 12.0f);
            relatedEntitySuperscriptDrawable.setBounds(0, 0, iDpToPx, iDpToPx);
            ArrayList arrayList2 = new ArrayList(2);
            arrayList2.add(new SuperscriptImageSpan(relatedEntitySuperscriptDrawable));
            arrayList2.add(new SpanTextClickableSpan(clickableTextType, null, str, this.mElementClickEventCallback));
            SpannableBuilder.setSpans(markwonVisitor.builder(), arrayList2.toArray(), htmlTag.end() - 1, htmlTag.end());
        }
    }

    private Drawable getPoiSuperscriptDrawable() {
        Context context = this.context;
        if (context == null) {
            return null;
        }
        return AppCompatResources.getDrawable(context, C11538R.drawable.chat_span_poi);
    }

    private Drawable getRelatedEntitySuperscriptDrawable() {
        Context context = this.context;
        if (context == null) {
            return null;
        }
        return AppCompatResources.getDrawable(context, C11538R.drawable.chat_span_related_entity);
    }
}
