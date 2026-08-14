package com.taobao.android.dinamicx.widget;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.text.DynamicLayout;
import android.text.Html;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.AliImageFailEvent;
import com.taobao.android.AliImageInterface;
import com.taobao.android.AliImageListener;
import com.taobao.android.AliImageServiceFetcher;
import com.taobao.android.AliImageSuccEvent;
import com.taobao.android.AliNavServiceFetcher;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class XQRichTextView extends DXTextViewWidgetNode {
    public static final long DX_WIDGET_ID = -911702450770524810L;
    public static final String EVENT = "event";
    public static final String E_OPEN_URL = "openUrl";
    public static final String IMAGE_DESCRIPTION = "description";
    public static final String IMAGE_URL = "imageUrl";
    private static final String NAME = "TBXQRichText";
    public static final String STYLE = "style";
    private static final String TAG = "TBXQRichText";
    private static final long TAG_PROP_HTML_TEXT = 3234380036921181282L;
    private static final long TAG_PROP_RICH_TEXT = 6166534142713395027L;
    public static final long TAG_SPAN_USE_AP = -2338107240079086442L;
    public static final String TEXT = "text";
    public static final String TYPE_IMAGE = "image";
    public static final String TYPE_KEY = "type";
    public boolean mSpanFontUseAp;
    public SpannableString mSpannableString;
    public JSONArray mRichText = new JSONArray();
    public HashMap<String, ImageLoadInfo> needLoadMap = new HashMap<>();
    public ImageSpanGenerator imageSpanGenerator = new ImageSpanGenerator();
    public TextSpanGenerator textSpanGenerator = new TextSpanGenerator();

    public static class ImageLoadInfo {
        public Span span;
        public boolean isLoading = false;
        public boolean loadComplete = false;
        public float ratio = 0.0f;
        public float height = 0.0f;
        public String url = "";
    }

    public static class Span {
        public int end;
        public int flags = 33;
        public List<Object> spans = new ArrayList();
        public int start;
        public String type;
    }

    public interface SpanGenerator {
        Span generateStyleSpan(XQRichTextView xQRichTextView, JSONObject jSONObject, String str, String str2, boolean z);
    }

    @Override // com.taobao.android.dinamicx.widget.DXTextViewWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode, com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
    public DXWidgetNode build(@Nullable Object obj) {
        return new XQRichTextView();
    }

    @Override // com.taobao.android.dinamicx.widget.DXTextViewWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onClone(DXWidgetNode dXWidgetNode, boolean z) {
        super.onClone(dXWidgetNode, z);
        if (dXWidgetNode instanceof XQRichTextView) {
            XQRichTextView xQRichTextView = (XQRichTextView) dXWidgetNode;
            this.mRichText = (JSONArray) xQRichTextView.mRichText.clone();
            this.mSpanFontUseAp = xQRichTextView.mSpanFontUseAp;
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXTextViewWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetStringAttribute(long j, String str) {
        Spanned spannedFromHtml;
        super.onSetStringAttribute(j, str);
        if (TAG_PROP_HTML_TEXT == j) {
            try {
                spannedFromHtml = Html.fromHtml(str);
            } catch (Throwable th) {
                Log.e("TBXQRichText", th.toString());
                spannedFromHtml = null;
            }
            setText(spannedFromHtml);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetObjAttribute(long j, Object obj) {
        super.onSetObjAttribute(j, obj);
        if (TAG_PROP_RICH_TEXT == j) {
            if (obj instanceof JSONArray) {
                this.mRichText = (JSONArray) obj;
            } else {
                this.mRichText = getRichArray(obj.toString());
            }
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXTextViewWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetIntAttribute(long j, int i) {
        if (TAG_SPAN_USE_AP == j) {
            this.mSpanFontUseAp = i != 0;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXTextViewWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public int getDefaultValueForIntAttr(long j) {
        if (TAG_SPAN_USE_AP == j) {
            return 0;
        }
        return super.getDefaultValueForIntAttr(j);
    }

    private JSONArray getRichArray(String str) {
        JSONArray jSONArray = new JSONArray();
        try {
            return JSON.parseArray(str);
        } catch (Throwable th) {
            Log.e("TBXQRichText", th.toString());
            return jSONArray;
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXTextViewWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onMeasure(int i, int i2) {
        setText(getRichText(this.mRichText, DXWidgetNode.DXMeasureSpec.getSize(i)));
        setAccessibilityText(getRichAccessibilityText(this.mRichText));
        super.onMeasure(i, i2);
    }

    @Override // com.taobao.android.dinamicx.widget.DXTextViewWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onRenderView(Context context, final View view) {
        super.onRenderView(context, view);
        HashMap<String, ImageLoadInfo> map = this.needLoadMap;
        if (map != null) {
            for (final Map.Entry<String, ImageLoadInfo> entry : map.entrySet()) {
                if (!entry.getValue().isLoading && !entry.getValue().loadComplete) {
                    try {
                        AliImageInterface aliImageInterface = AliImageServiceFetcher.getImageService().getAliImageInterface(getDXRuntimeContext().getContext());
                        entry.getValue().isLoading = true;
                        aliImageInterface.load(entry.getKey()).succListener(new AliImageListener<AliImageSuccEvent>() { // from class: com.taobao.android.dinamicx.widget.XQRichTextView.2
                            @Override // com.taobao.android.AliImageListener
                            public boolean onHappen(AliImageSuccEvent aliImageSuccEvent) {
                                BitmapDrawable drawable;
                                if (aliImageSuccEvent != null && (drawable = aliImageSuccEvent.getDrawable()) != null) {
                                    drawable.setBounds(0, 0, (int) (((ImageLoadInfo) entry.getValue()).height * ((ImageLoadInfo) entry.getValue()).ratio), (int) ((ImageLoadInfo) entry.getValue()).height);
                                    CenterAlignImageSpan centerAlignImageSpan = new CenterAlignImageSpan(drawable, ((ImageLoadInfo) entry.getValue()).height);
                                    ((ImageLoadInfo) entry.getValue()).span.spans.clear();
                                    ((ImageLoadInfo) entry.getValue()).span.spans.add(centerAlignImageSpan);
                                    Iterator<Object> it = ((ImageLoadInfo) entry.getValue()).span.spans.iterator();
                                    while (it.hasNext()) {
                                        XQRichTextView.this.mSpannableString.setSpan(it.next(), ((ImageLoadInfo) entry.getValue()).span.start, ((ImageLoadInfo) entry.getValue()).span.end, ((ImageLoadInfo) entry.getValue()).span.flags);
                                    }
                                    View view2 = view;
                                    if (view2 instanceof TextView) {
                                        ((TextView) view2).setText(XQRichTextView.this.mSpannableString);
                                    }
                                    ((ImageLoadInfo) entry.getValue()).loadComplete = true;
                                }
                                return false;
                            }
                        }).failListener(new AliImageListener<AliImageFailEvent>() { // from class: com.taobao.android.dinamicx.widget.XQRichTextView.1
                            @Override // com.taobao.android.AliImageListener
                            public boolean onHappen(AliImageFailEvent aliImageFailEvent) {
                                ((ImageLoadInfo) entry.getValue()).loadComplete = true;
                                return false;
                            }
                        }).fetch();
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXTextViewWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public View onCreateView(Context context) {
        RichTextViewImpl richTextViewImpl = new RichTextViewImpl(context);
        richTextViewImpl.setMovementMethod(LinkMovementMethod.getInstance());
        return richTextViewImpl;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x02cc, code lost:
    
        r0 = (com.taobao.android.dinamicx.widget.XQRichTextView.Span) r9.get(r13);
        r0.start -= r5;
        r0.end -= r5;
        r13 = r13 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x02e1, code lost:
    
        return r30.mSpannableString;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x02c4, code lost:
    
        if (r13 < 0) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x02ca, code lost:
    
        if (r13 >= r9.size()) goto L123;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public SpannableString getRichText(JSONArray jSONArray, int i) {
        String str;
        String str2;
        int i2;
        String str3;
        int i3;
        String str4;
        Iterator it;
        String str5;
        int i4;
        String str6;
        JSONArray jSONArray2 = jSONArray;
        String str7 = "";
        if (jSONArray2 != null) {
            ArrayList arrayList = new ArrayList();
            int size = jSONArray.size();
            int i5 = -1;
            int size2 = -1;
            int size3 = -1;
            String str8 = "";
            String str9 = str8;
            String str10 = str9;
            int i6 = 0;
            while (true) {
                str = "text";
                if (i6 >= size) {
                    break;
                }
                JSONObject jSONObject = jSONArray2.getJSONObject(i6);
                if (jSONObject == null) {
                    str5 = str7;
                    i4 = size;
                    str6 = str10;
                    str10 = str6;
                } else if ("image".equals(jSONObject.getString("type"))) {
                    String string = jSONObject.getString(IMAGE_URL);
                    if (!TextUtils.isEmpty(string)) {
                        String str11 = str8 + string;
                        if (i5 >= 0) {
                            str9 = str9 + string;
                        }
                        String str12 = str9;
                        str5 = str7;
                        i4 = size;
                        String str13 = str10;
                        Span spanGenerateStyleSpan = this.imageSpanGenerator.generateStyleSpan(this, getStyleObj(jSONObject), str11, string, this.mSpanFontUseAp);
                        if (spanGenerateStyleSpan != null) {
                            arrayList.add(spanGenerateStyleSpan);
                        }
                        Span eventSpan = getEventSpan(jSONObject, str11, string, spanGenerateStyleSpan);
                        if (eventSpan != null) {
                            arrayList.add(eventSpan);
                        }
                        str8 = str11;
                        str10 = str13;
                        str9 = str12;
                    }
                    str5 = str7;
                    i4 = size;
                    str6 = str10;
                    str10 = str6;
                } else {
                    str5 = str7;
                    i4 = size;
                    str6 = str10;
                    String string2 = jSONObject.getString("text");
                    if (TextUtils.isEmpty(string2)) {
                        str10 = str6;
                    } else {
                        JSONObject styleObj = getStyleObj(jSONObject);
                        boolean tailIndent = this.textSpanGenerator.getTailIndent(styleObj);
                        if (i5 >= 0) {
                            str9 = str9 + string2;
                        }
                        String str14 = str9;
                        if (tailIndent) {
                            size3 = arrayList.size();
                            str6 = str8;
                            i5 = i6;
                        }
                        String str15 = str8 + string2;
                        String str16 = str6;
                        Span spanGenerateStyleSpan2 = this.textSpanGenerator.generateStyleSpan(this, styleObj, str15, string2, this.mSpanFontUseAp);
                        if (spanGenerateStyleSpan2 != null) {
                            arrayList.add(spanGenerateStyleSpan2);
                        }
                        Span eventSpan2 = getEventSpan(jSONObject, str15, string2, spanGenerateStyleSpan2);
                        if (eventSpan2 != null) {
                            arrayList.add(eventSpan2);
                        }
                        if (tailIndent) {
                            size2 = arrayList.size();
                        }
                        str8 = str15;
                        str9 = str14;
                        str10 = str16;
                    }
                }
                i6++;
                str7 = str5;
                size = i4;
            }
            String str17 = str10;
            String str18 = str7;
            if (arrayList.size() > 0) {
                this.mSpannableString = new SpannableString(str8);
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Span span = (Span) it2.next();
                    Iterator<Object> it3 = span.spans.iterator();
                    while (it3.hasNext()) {
                        this.mSpannableString.setSpan(it3.next(), span.start, span.end, span.flags);
                        it2 = it2;
                    }
                }
                TextPaint textPaint = new TextPaint();
                SpannableString spannableString = this.mSpannableString;
                DynamicLayout dynamicLayout = new DynamicLayout(spannableString, spannableString, textPaint, i, Layout.Alignment.ALIGN_OPPOSITE, 1.0f, 0.0f, true);
                int i7 = 0;
                int i8 = 0;
                while (true) {
                    if (dynamicLayout.getLineCount() <= getMaxLines()) {
                        break;
                    }
                    if (i5 < 0) {
                        return this.mSpannableString;
                    }
                    JSONObject jSONObject2 = jSONArray2.getJSONObject(i5);
                    if (jSONObject2 == null) {
                        return this.mSpannableString;
                    }
                    String string3 = jSONObject2.getString(str);
                    if (string3 == null) {
                        return this.mSpannableString;
                    }
                    int i9 = i7 + 1;
                    if (i9 >= string3.length()) {
                        i2 = i9;
                        str2 = str18;
                    } else {
                        str2 = string3.substring(0, string3.length() - i9) + "...";
                        i2 = i7 - 2;
                    }
                    this.mSpannableString = new SpannableString(str17 + str2 + str9);
                    Iterator it4 = arrayList.iterator();
                    int i10 = 0;
                    while (it4.hasNext()) {
                        String str19 = str9;
                        Span span2 = (Span) it4.next();
                        if (i10 >= size2) {
                            str3 = str;
                            Iterator<Object> it5 = span2.spans.iterator();
                            while (it5.hasNext()) {
                                this.mSpannableString.setSpan(it5.next(), span2.start - i2, span2.end - i2, span2.flags);
                                it5 = it5;
                                it4 = it4;
                                str17 = str17;
                                i2 = i2;
                            }
                            i3 = i2;
                            str4 = str17;
                            it = it4;
                        } else {
                            str3 = str;
                            i3 = i2;
                            str4 = str17;
                            it = it4;
                            if (i10 >= size3 && i10 < size2) {
                                span2.end = span2.start + str2.length();
                                for (Iterator<Object> it6 = span2.spans.iterator(); it6.hasNext(); it6 = it6) {
                                    this.mSpannableString.setSpan(it6.next(), span2.start, span2.end, span2.flags);
                                }
                            } else {
                                for (Iterator<Object> it7 = span2.spans.iterator(); it7.hasNext(); it7 = it7) {
                                    this.mSpannableString.setSpan(it7.next(), span2.start, span2.end, span2.flags);
                                }
                            }
                        }
                        i10++;
                        str = str3;
                        str9 = str19;
                        it4 = it;
                        str17 = str4;
                        i2 = i3;
                    }
                    String str20 = str9;
                    String str21 = str;
                    int i11 = i2;
                    String str22 = str17;
                    DynamicLayout dynamicLayout2 = new DynamicLayout(this.mSpannableString, textPaint, i, Layout.Alignment.ALIGN_OPPOSITE, 1.0f, 0.0f, true);
                    if (i9 >= string3.length()) {
                        i8 = i11;
                        break;
                    }
                    jSONArray2 = jSONArray;
                    dynamicLayout = dynamicLayout2;
                    i7 = i9;
                    str = str21;
                    str9 = str20;
                    str17 = str22;
                    i8 = i11;
                }
            } else {
                str7 = str8;
            }
        }
        SpannableString spannableString2 = new SpannableString(str7);
        this.mSpannableString = spannableString2;
        return spannableString2;
    }

    public String getRichAccessibilityText(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < jSONArray.size(); i++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            if (jSONObject != null) {
                if ("image".equals(jSONObject.getString("type"))) {
                    String string = jSONObject.getString("description");
                    if (!TextUtils.isEmpty(string)) {
                        sb.append(string);
                    }
                } else {
                    String string2 = jSONObject.getString("text");
                    if (!TextUtils.isEmpty(string2)) {
                        sb.append(string2);
                    }
                }
            }
        }
        return sb.toString();
    }

    public void updateSpan(Span span) {
        if (span != null) {
            Iterator<Object> it = span.spans.iterator();
            while (it.hasNext()) {
                this.mSpannableString.setSpan(it.next(), span.start, span.end, span.flags);
            }
            setNeedLayout();
            setText(this.mSpannableString);
        }
    }

    public void updateImageLoadList(String str, Span span, float f, float f2) {
        if (this.needLoadMap.get(str) != null) {
            ImageLoadInfo imageLoadInfo = this.needLoadMap.get(str);
            imageLoadInfo.ratio = f;
            imageLoadInfo.span = span;
            imageLoadInfo.height = f2;
            return;
        }
        ImageLoadInfo imageLoadInfo2 = new ImageLoadInfo();
        imageLoadInfo2.ratio = f;
        imageLoadInfo2.span = span;
        imageLoadInfo2.height = f2;
        this.needLoadMap.put(str, imageLoadInfo2);
    }

    public JSONObject getStyleObj(JSONObject jSONObject) {
        return jSONObject.getJSONObject("style");
    }

    public JSONObject getEventObj(JSONObject jSONObject) {
        return jSONObject.getJSONObject("event");
    }

    public Object getOpenUrlSpan(JSONObject jSONObject, int i) {
        if (jSONObject == null) {
            return null;
        }
        String string = jSONObject.getString(E_OPEN_URL);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        return new UrlSpan(string, i);
    }

    public Span getEventSpan(JSONObject jSONObject, String str, String str2, Span span) {
        if (jSONObject == null) {
            return null;
        }
        JSONObject eventObj = getEventObj(jSONObject);
        Span span2 = new Span();
        int iIndexOf = str.indexOf(str2);
        span2.start = iIndexOf;
        span2.end = iIndexOf + str2.length();
        ForegroundColorSpan richTextColor = getRichTextColor(span);
        int textColor = getTextColor();
        if (richTextColor != null) {
            textColor = richTextColor.getForegroundColor();
        }
        Object openUrlSpan = getOpenUrlSpan(eventObj, textColor);
        if (openUrlSpan != null) {
            span2.spans.add(openUrlSpan);
        }
        if (span2.spans.size() > 0) {
            return span2;
        }
        return null;
    }

    private ForegroundColorSpan getRichTextColor(Span span) {
        List<Object> list;
        if (span != null && (list = span.spans) != null && list.size() > 0) {
            for (Object obj : span.spans) {
                if (obj instanceof ForegroundColorSpan) {
                    return (ForegroundColorSpan) obj;
                }
            }
        }
        return null;
    }

    public static class UrlSpan extends ClickableSpan {
        private int mRichColor;
        private String mUrl;

        public UrlSpan(String str, int i) {
            this.mUrl = str;
            this.mRichColor = i;
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            textPaint.setColor(this.mRichColor);
            textPaint.setUnderlineText(false);
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            try {
                AliNavServiceFetcher.getNavService().from(view.getContext()).toUri(this.mUrl);
            } catch (Throwable th) {
                Log.e("TBXQRichText", th.toString());
            }
        }
    }

    public static class Builder implements IDXBuilderWidgetNode {
        @Override // com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
        public DXWidgetNode build(@Nullable Object obj) {
            return new XQRichTextView();
        }
    }
}
