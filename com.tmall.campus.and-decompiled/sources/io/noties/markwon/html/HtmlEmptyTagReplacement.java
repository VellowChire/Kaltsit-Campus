package io.noties.markwon.html;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.meizu.cloud.pushsdk.notification.model.BrightRemindSetting;
import com.taobao.android.weex_framework.common.MUSConstants;
import com.taobao.android.weex_framework.util.AtomString;

/* JADX INFO: loaded from: classes8.dex */
public class HtmlEmptyTagReplacement {
    private static final String IFRAME_REPLACEMENT = " ";
    private static final String IMG_REPLACEMENT = "￼";

    @NonNull
    public static HtmlEmptyTagReplacement create() {
        return new HtmlEmptyTagReplacement();
    }

    @Nullable
    public String replace(@NonNull HtmlTag htmlTag) {
        String strName = htmlTag.name();
        if (BrightRemindSetting.BRIGHT_REMIND.equals(strName)) {
            return "\n";
        }
        if (AtomString.ATOM_EXT_img.equals(strName)) {
            String str = htmlTag.attributes().get(MUSConstants.ALT);
            return (str == null || str.length() == 0) ? IMG_REPLACEMENT : str;
        }
        if ("iframe".equals(strName)) {
            return IFRAME_REPLACEMENT;
        }
        return null;
    }
}
