package com.taobao.android.dinamicx.widget;

import android.content.Context;
import com.taobao.android.dinamicx.widget.richtext.DXImageSpanWidgetNode;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public interface IDXNewRichTextImageInterface extends IDXRichTextImageInterface {
    void downloadImage(Context context, String str, RichTextImageOption richTextImageOption, DXImageSpanWidgetNode.ImageLoadCallback imageLoadCallback);

    public static class RichTextImageOption {
        Map<String, String> extendParams;

        public Map<String, String> getExtendParams() {
            return this.extendParams;
        }

        public void setExtendParams(Map<String, String> map) {
            this.extendParams = map;
        }
    }
}
