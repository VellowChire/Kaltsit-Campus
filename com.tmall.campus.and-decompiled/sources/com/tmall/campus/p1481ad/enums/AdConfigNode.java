package com.tmall.campus.p1481ad.enums;

import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: AdConfigNode.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, m86443d2 = {"Lcom/tmall/campus/ad/enums/AdConfigNode;", "", "programNode", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getProgramNode", "()Ljava/lang/String;", "POP", "HOTSPLASH", "ZM_TAKU_POP", "ZM_TAKU_HOTSPLASH", "CF_COLD_SPLASH", "CF_HOT_SPLASH", "VOC_COLD_SPLASH", "VOC_HOT_SPLASH", "INDEX_GIRDLE", "INDEX_ITEM", "PAY_SUCCESS_PAGE", "MINEBANNER", "MINEINSERT", "MEMBER", "HOMEINSERT", "SCANBANNER", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class AdConfigNode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AdConfigNode[] $VALUES;

    @NotNull
    private final String programNode;
    public static final AdConfigNode POP = new AdConfigNode("POP", 0, AtomString.ATOM_EXT_pop);
    public static final AdConfigNode HOTSPLASH = new AdConfigNode("HOTSPLASH", 1, "hotSplash");
    public static final AdConfigNode ZM_TAKU_POP = new AdConfigNode("ZM_TAKU_POP", 2, "takuPop");
    public static final AdConfigNode ZM_TAKU_HOTSPLASH = new AdConfigNode("ZM_TAKU_HOTSPLASH", 3, "takuHotSplash");
    public static final AdConfigNode CF_COLD_SPLASH = new AdConfigNode("CF_COLD_SPLASH", 4, "cfColdSplash");
    public static final AdConfigNode CF_HOT_SPLASH = new AdConfigNode("CF_HOT_SPLASH", 5, "cfHotSplash");
    public static final AdConfigNode VOC_COLD_SPLASH = new AdConfigNode("VOC_COLD_SPLASH", 6, "vocColdSplash");
    public static final AdConfigNode VOC_HOT_SPLASH = new AdConfigNode("VOC_HOT_SPLASH", 7, "vocHotSplash");
    public static final AdConfigNode INDEX_GIRDLE = new AdConfigNode("INDEX_GIRDLE", 8, "index_girdle");
    public static final AdConfigNode INDEX_ITEM = new AdConfigNode("INDEX_ITEM", 9, "index_item");
    public static final AdConfigNode PAY_SUCCESS_PAGE = new AdConfigNode("PAY_SUCCESS_PAGE", 10, "pay_success_page");
    public static final AdConfigNode MINEBANNER = new AdConfigNode("MINEBANNER", 11, "mineBanner");
    public static final AdConfigNode MINEINSERT = new AdConfigNode("MINEINSERT", 12, "mineInsert");
    public static final AdConfigNode MEMBER = new AdConfigNode("MEMBER", 13, "member");
    public static final AdConfigNode HOMEINSERT = new AdConfigNode("HOMEINSERT", 14, "homeInsert");
    public static final AdConfigNode SCANBANNER = new AdConfigNode("SCANBANNER", 15, "scanBanner");

    private static final /* synthetic */ AdConfigNode[] $values() {
        return new AdConfigNode[]{POP, HOTSPLASH, ZM_TAKU_POP, ZM_TAKU_HOTSPLASH, CF_COLD_SPLASH, CF_HOT_SPLASH, VOC_COLD_SPLASH, VOC_HOT_SPLASH, INDEX_GIRDLE, INDEX_ITEM, PAY_SUCCESS_PAGE, MINEBANNER, MINEINSERT, MEMBER, HOMEINSERT, SCANBANNER};
    }

    @NotNull
    public static EnumEntries<AdConfigNode> getEntries() {
        return $ENTRIES;
    }

    public static AdConfigNode valueOf(String str) {
        return (AdConfigNode) Enum.valueOf(AdConfigNode.class, str);
    }

    public static AdConfigNode[] values() {
        return (AdConfigNode[]) $VALUES.clone();
    }

    private AdConfigNode(String str, int i, String str2) {
        this.programNode = str2;
    }

    @NotNull
    public final String getProgramNode() {
        return this.programNode;
    }

    static {
        AdConfigNode[] adConfigNodeArr$values = $values();
        $VALUES = adConfigNodeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(adConfigNodeArr$values);
    }
}
