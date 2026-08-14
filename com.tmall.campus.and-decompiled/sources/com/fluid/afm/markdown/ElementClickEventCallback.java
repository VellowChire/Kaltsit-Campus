package com.fluid.afm.markdown;

import android.view.View;
import com.fluid.afm.markdown.html.SpanTextClickableSpan;
import com.fluid.afm.markdown.model.EventModel;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public interface ElementClickEventCallback {
    public static final String PARAM_KEY_LINK = "link";
    public static final String PARAM_KEY_SOURCE = "source";
    public static final String SOURCE_TYPE_ICON_LINK = "iconlink";
    public static final String SOURCE_TYPE_LINK = "link";

    default void exposureSpmBehavior(List<EventModel> list) {
    }

    default void onFootnoteClicked(String str) {
    }

    default void onImageClicked(String str, String str2) {
    }

    default boolean onLinkClicked(Map<String, Object> map) {
        return false;
    }

    default boolean onTextClickableSpanClicked(View view, String str, String str2, SpanTextClickableSpan.ClickableTextType clickableTextType) {
        return false;
    }
}
