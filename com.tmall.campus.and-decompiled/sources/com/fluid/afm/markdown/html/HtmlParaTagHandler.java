package com.fluid.afm.markdown.html;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.fluid.afm.utils.MDLogger;
import com.fluid.afm.utils.Utils;
import com.kuaishou.weapon.p887p0.C13009t;
import io.noties.markwon.MarkwonConfiguration;
import io.noties.markwon.RenderProps;
import io.noties.markwon.html.CssInlineStyleParser;
import io.noties.markwon.html.CssProperty;
import io.noties.markwon.html.HtmlTag;
import io.noties.markwon.html.tag.SimpleTagHandler;
import io.noties.markwon.image.ImageSizeResolverDef;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: loaded from: classes4.dex */
public class HtmlParaTagHandler extends SimpleTagHandler {
    private static final String ATTRIBUTE_FIRST_LINE_INDENT = "first-line-indent";
    private static final String ATTRIBUTE_INDENT = "indent";
    private static final String TAG = "HtmlParaTagHandler";
    private final Context context;

    public HtmlParaTagHandler(Context context) {
        this.context = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005d  */
    @Override // io.noties.markwon.html.tag.SimpleTagHandler
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getSpans(@NonNull MarkwonConfiguration markwonConfiguration, @NonNull RenderProps renderProps, @NonNull HtmlTag htmlTag) {
        byte b;
        try {
            String str = htmlTag.attributes().get("style");
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            int iRpxToPx = -1;
            int iRpxToPx2 = -1;
            for (CssProperty cssProperty : CssInlineStyleParser.create().parse(str)) {
                String strKey = cssProperty.key();
                int iHashCode = strKey.hashCode();
                if (iHashCode != -1184239444) {
                    b = (iHashCode == 1244523784 && strKey.equals(ATTRIBUTE_FIRST_LINE_INDENT)) ? (byte) 1 : (byte) -1;
                } else if (strKey.equals(ATTRIBUTE_INDENT)) {
                    b = 0;
                }
                if (b == 0) {
                    String strValue = cssProperty.value();
                    if (strValue.endsWith(ImageSizeResolverDef.UNIT_RPX)) {
                        iRpxToPx = (int) Utils.rpxToPx(Float.parseFloat(strValue.substring(0, strValue.length() - 3)), this.context);
                    } else if (strValue.endsWith(C13009t.f54756q)) {
                        iRpxToPx = Utils.dpToPx(this.context, Float.parseFloat(strValue.substring(0, strValue.length() - 2)));
                    } else if (!strValue.endsWith(ImageSizeResolverDef.UNIT_PX)) {
                        MDLogger.m55716i(TAG, "Unexpected unit: key=" + cssProperty.key() + ", value=" + strValue);
                    } else {
                        iRpxToPx = Integer.parseInt(strValue.substring(0, strValue.length() - 2));
                    }
                } else if (b != 1) {
                    MDLogger.m55716i(TAG, "Unexpected CSS property: key=" + cssProperty.key());
                } else {
                    String strValue2 = cssProperty.value();
                    if (strValue2.endsWith(ImageSizeResolverDef.UNIT_RPX)) {
                        iRpxToPx2 = (int) Utils.rpxToPx(Float.parseFloat(strValue2.substring(0, strValue2.length() - 3)), this.context);
                    } else if (strValue2.endsWith(C13009t.f54756q)) {
                        iRpxToPx2 = Utils.dpToPx(this.context, Float.parseFloat(strValue2.substring(0, strValue2.length() - 2)));
                    } else if (!strValue2.endsWith(ImageSizeResolverDef.UNIT_PX)) {
                        MDLogger.m55716i(TAG, "Unexpected unit: key=" + cssProperty.key() + ", value=" + strValue2);
                    } else {
                        iRpxToPx2 = Integer.parseInt(strValue2.substring(0, strValue2.length() - 2));
                    }
                }
            }
            MDLogger.m55712d(TAG, "handleSpans: style=" + str + ", indent=" + iRpxToPx);
            ArrayList arrayList = new ArrayList(3);
            if (iRpxToPx >= 0 && iRpxToPx2 >= 0) {
                arrayList.add(new CustomIndentSpan(iRpxToPx, iRpxToPx2));
            } else if (iRpxToPx >= 0) {
                arrayList.add(new CustomIndentSpan(iRpxToPx));
            }
            return arrayList.toArray();
        } catch (Exception e) {
            MDLogger.m55713e(TAG, "handleSpans error: " + e.getMessage());
            return null;
        }
    }

    @Override // io.noties.markwon.html.tag.SimpleTagHandler, io.noties.markwon.html.TagHandler
    @NonNull
    public Collection<String> supportedTags() {
        return Collections.singleton("para");
    }
}
