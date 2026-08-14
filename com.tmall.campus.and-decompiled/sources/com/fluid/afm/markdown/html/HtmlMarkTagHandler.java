package com.fluid.afm.markdown.html;

import android.graphics.Color;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import androidx.annotation.NonNull;
import com.fluid.afm.span.AntUnderlineSupportMulLinesSpan;
import com.fluid.afm.utils.MDLogger;
import com.fluid.afm.utils.ParseUtil;
import com.taobao.android.weex_framework.util.AtomString;
import io.noties.markwon.MarkwonConfiguration;
import io.noties.markwon.RenderProps;
import io.noties.markwon.html.CssInlineStyleParser;
import io.noties.markwon.html.CssProperty;
import io.noties.markwon.html.HtmlTag;
import io.noties.markwon.html.tag.SimpleTagHandler;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class HtmlMarkTagHandler extends SimpleTagHandler {
    private static final String TAG = "HtmlMarkTagHandler";
    private int mBackgroundColor = -3405;
    private int backgroundHeight = 30;
    private String fontWeight = "normal";

    @Override // io.noties.markwon.html.tag.SimpleTagHandler
    public Object getSpans(@NonNull MarkwonConfiguration markwonConfiguration, @NonNull RenderProps renderProps, @NonNull HtmlTag htmlTag) {
        String str = htmlTag.attributes().get("style");
        String str2 = htmlTag.attributes().get(AtomString.ATOM_class);
        int color = 0;
        if (!TextUtils.isEmpty(str)) {
            int iIntValue = 0;
            for (CssProperty cssProperty : CssInlineStyleParser.create().parse(str)) {
                String strKey = cssProperty.key();
                strKey.hashCode();
                if (strKey.equals("color")) {
                    color = ParseUtil.parseColor(cssProperty.value()).intValue();
                } else if (strKey.equals("background-color")) {
                    iIntValue = ParseUtil.parseColor(cssProperty.value()).intValue();
                } else {
                    MDLogger.m55716i("unexpected CSS property: %s", cssProperty.key());
                }
            }
            ArrayList arrayList = new ArrayList(3);
            if (color != 0) {
                arrayList.add(new ForegroundColorSpan(color));
            }
            if (iIntValue != 0) {
                arrayList.add(new BackgroundColorSpan(iIntValue));
            }
            return arrayList.toArray();
        }
        if (!TextUtils.isEmpty(str2)) {
            str2.hashCode();
            switch (str2) {
                case "highlight":
                    MDLogger.m55716i(TAG, "mark---markTagStyles: ");
                    try {
                        if (!TextUtils.isEmpty("")) {
                            JSONObject jSONObject = new JSONObject("");
                            this.mBackgroundColor = ParseUtil.parseColor(jSONObject.optString("backgroundColor"), Integer.valueOf(this.mBackgroundColor)).intValue();
                            this.backgroundHeight = ParseUtil.parseDp(jSONObject.optString("backgroundHeight"), this.backgroundHeight);
                            String strOptString = jSONObject.optString("fontWeight");
                            if (!TextUtils.isEmpty(strOptString)) {
                                this.fontWeight = strOptString;
                            }
                        }
                        break;
                    } catch (Throwable th) {
                        MDLogger.m55713e(TAG, "markTagStyles error: " + th.getMessage());
                    }
                    ArrayList arrayList2 = new ArrayList();
                    if ("bold".equals(this.fontWeight)) {
                        arrayList2.add(new StyleSpan(1));
                    }
                    arrayList2.add(new AntUnderlineSupportMulLinesSpan(this.mBackgroundColor, this.backgroundHeight));
                    return arrayList2.toArray();
                case "markdown-green-color":
                case "down":
                    color = Color.parseColor("#0e9976");
                    break;
                case "up":
                case "markdown-red-color":
                    color = Color.parseColor("#e62c3b");
                    break;
            }
            ArrayList arrayList3 = new ArrayList();
            if (color == 0) {
                return null;
            }
            arrayList3.add(new ForegroundColorSpan(color));
            return arrayList3.toArray();
        }
        ArrayList arrayList4 = new ArrayList(1);
        arrayList4.add(new TextHeightBackgroundSpan(this.mBackgroundColor));
        return arrayList4.toArray();
    }

    @Override // io.noties.markwon.html.tag.SimpleTagHandler, io.noties.markwon.html.TagHandler
    @NonNull
    public Collection<String> supportedTags() {
        return Collections.singleton("mark");
    }
}
