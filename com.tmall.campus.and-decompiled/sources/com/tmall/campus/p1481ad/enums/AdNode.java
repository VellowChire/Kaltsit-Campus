package com.tmall.campus.p1481ad.enums;

import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: AdNode.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/ad/enums/AdNode;", "", "node", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getNode", "()Ljava/lang/String;", "SPLASH", "GIRDLE", "RECOMMAND", "INLIST", "MEMBER", "PAYSUCCESS", "WASHHOME", "MINEBANNER", "MINEINSERT", "SCANBANNER", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class AdNode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AdNode[] $VALUES;

    @NotNull
    private final String node;
    public static final AdNode SPLASH = new AdNode("SPLASH", 0, MediationConstant.RIT_TYPE_SPLASH);
    public static final AdNode GIRDLE = new AdNode("GIRDLE", 1, "girdle");
    public static final AdNode RECOMMAND = new AdNode("RECOMMAND", 2, "recommand");
    public static final AdNode INLIST = new AdNode("INLIST", 3, "inlist");
    public static final AdNode MEMBER = new AdNode("MEMBER", 4, "member");
    public static final AdNode PAYSUCCESS = new AdNode("PAYSUCCESS", 5, "paySuccess");
    public static final AdNode WASHHOME = new AdNode("WASHHOME", 6, "washHome");
    public static final AdNode MINEBANNER = new AdNode("MINEBANNER", 7, "mineBanner");
    public static final AdNode MINEINSERT = new AdNode("MINEINSERT", 8, "mineInsert");
    public static final AdNode SCANBANNER = new AdNode("SCANBANNER", 9, "scanBanner");

    private static final /* synthetic */ AdNode[] $values() {
        return new AdNode[]{SPLASH, GIRDLE, RECOMMAND, INLIST, MEMBER, PAYSUCCESS, WASHHOME, MINEBANNER, MINEINSERT, SCANBANNER};
    }

    @NotNull
    public static EnumEntries<AdNode> getEntries() {
        return $ENTRIES;
    }

    public static AdNode valueOf(String str) {
        return (AdNode) Enum.valueOf(AdNode.class, str);
    }

    public static AdNode[] values() {
        return (AdNode[]) $VALUES.clone();
    }

    private AdNode(String str, int i, String str2) {
        this.node = str2;
    }

    @NotNull
    public final String getNode() {
        return this.node;
    }

    static {
        AdNode[] adNodeArr$values = $values();
        $VALUES = adNodeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(adNodeArr$values);
    }
}
