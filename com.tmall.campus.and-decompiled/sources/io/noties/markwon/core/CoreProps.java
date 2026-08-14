package io.noties.markwon.core;

import com.taobao.android.weex_framework.util.AtomString;
import io.noties.markwon.Prop;

/* JADX INFO: loaded from: classes8.dex */
public abstract class CoreProps {
    public static final Prop<ListItemType> LIST_ITEM_TYPE = Prop.m86422of("list-item-type");
    public static final Prop<Integer> BULLET_LIST_ITEM_LEVEL = Prop.m86422of("bullet-list-item-level");
    public static final Prop<Integer> ORDERED_LIST_ITEM_NUMBER = Prop.m86422of("ordered-list-item-number");
    public static final Prop<Integer> HEADING_LEVEL = Prop.m86422of("heading-level");
    public static final Prop<String> LINK_DESTINATION = Prop.m86422of("link-destination");
    public static final Prop<Boolean> PARAGRAPH_IS_IN_TIGHT_LIST = Prop.m86422of("paragraph-is-in-tight-list");
    public static final Prop<String> LINK_TEXT_DESCRIPTION = Prop.m86422of("link-text-description");
    public static final Prop<String> COLOR = Prop.m86422of("style-color");
    public static final Prop<String> LINK_TEXT_DECORATION = Prop.m86422of("link-text-decoration");
    public static final Prop<String> FONT_WEIGHT = Prop.m86422of(AtomString.ATOM_EXT_UDL_font_weight);
    public static final Prop<String> SOURCE = Prop.m86422of("click-source");
    public static final Prop<String> CODE_BLOCK_INFO = Prop.m86422of("code-block-info");

    public enum ListItemType {
        BULLET,
        ORDERED
    }

    private CoreProps() {
    }
}
