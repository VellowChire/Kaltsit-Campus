package io.noties.markwon.html.tag;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.fluid.afm.utils.MDLogger;
import com.fluid.afm.utils.Utils;
import io.noties.markwon.html.CssInlineStyleParser;
import io.noties.markwon.html.CssProperty;
import io.noties.markwon.html.tag.ImageHandler;
import io.noties.markwon.image.ImageSize;
import io.noties.markwon.image.ImageSizeResolverDef;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
class ImageSizeParserImpl implements ImageHandler.ImageSizeParser {
    private final CssInlineStyleParser inlineStyleParser;

    public ImageSizeParserImpl(@NonNull CssInlineStyleParser cssInlineStyleParser) {
        this.inlineStyleParser = cssInlineStyleParser;
    }

    @Override // io.noties.markwon.html.tag.ImageHandler.ImageSizeParser
    public ImageSize parse(@NonNull Map<String, String> map) {
        ImageSize.Dimension dimension;
        ImageSize.Dimension dimension2;
        String str = map.get("style");
        if (!TextUtils.isEmpty(str)) {
            dimension = null;
            dimension2 = null;
            for (CssProperty cssProperty : this.inlineStyleParser.parse(str)) {
                String strKey = cssProperty.key();
                if ("width".equals(strKey)) {
                    dimension = dimension(cssProperty.value());
                } else if ("height".equals(strKey)) {
                    dimension2 = dimension(cssProperty.value());
                }
                if (dimension != null && dimension2 != null) {
                    break;
                }
            }
        } else {
            dimension = null;
            dimension2 = null;
        }
        if (dimension != null && dimension2 != null) {
            return new ImageSize(rpxToPx(dimension), rpxToPx(dimension2));
        }
        if (dimension == null) {
            dimension = dimension(map.get("width"));
        }
        if (dimension2 == null) {
            dimension2 = dimension(map.get("height"));
        }
        if (dimension == null && dimension2 == null) {
            return null;
        }
        return new ImageSize(rpxToPx(dimension), rpxToPx(dimension2));
    }

    private ImageSize.Dimension rpxToPx(@Nullable ImageSize.Dimension dimension) {
        MDLogger.m55712d("ImageSizeParserImpl", "parse before convert: " + dimension);
        if (dimension != null) {
            try {
                if (dimension.value != 0.0f && ImageSizeResolverDef.UNIT_RPX.equalsIgnoreCase(dimension.unit)) {
                    dimension = new ImageSize.Dimension(Utils.rpxToPx(dimension.value), ImageSizeResolverDef.UNIT_PX);
                }
            } catch (Exception e) {
                MDLogger.m55713e("ImageSizeParserImpl", "throwable e = " + e.getMessage());
            }
        }
        MDLogger.m55712d("ImageSizeParserImpl", "after convert parse: " + dimension);
        return dimension;
    }

    @Nullable
    @VisibleForTesting
    public ImageSize.Dimension dimension(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int length = str.length();
        int i = length - 1;
        int i2 = i;
        while (i2 > -1) {
            if (Character.isDigit(str.charAt(i2))) {
                int i3 = i2 + 1;
                try {
                    return new ImageSize.Dimension(Float.parseFloat(str.substring(0, i3)), i2 == i ? null : str.substring(i3, length));
                } catch (NumberFormatException unused) {
                    return null;
                }
            }
            i2--;
        }
        return null;
    }
}
