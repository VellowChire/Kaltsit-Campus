package com.tmall.campus.route.share;

import com.taobao.android.tbabilitykit.TAKOpenUrlAbilityImpl;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: ShareInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/route/share/ShareType;", "", "type", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Ljava/lang/String;", "POST", "LINK", "FLOWER", "CARD", "AINOTE", "campus_route_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class ShareType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ShareType[] $VALUES;

    @NotNull
    private final String type;
    public static final ShareType POST = new ShareType("POST", 0, TAKOpenUrlAbilityImpl.TYPE_OPEN_URL_METHOD_POST);
    public static final ShareType LINK = new ShareType("LINK", 1, "link");
    public static final ShareType FLOWER = new ShareType("FLOWER", 2, "flower");
    public static final ShareType CARD = new ShareType("CARD", 3, "card");
    public static final ShareType AINOTE = new ShareType("AINOTE", 4, "ainote");

    private static final /* synthetic */ ShareType[] $values() {
        return new ShareType[]{POST, LINK, FLOWER, CARD, AINOTE};
    }

    @NotNull
    public static EnumEntries<ShareType> getEntries() {
        return $ENTRIES;
    }

    public static ShareType valueOf(String str) {
        return (ShareType) Enum.valueOf(ShareType.class, str);
    }

    public static ShareType[] values() {
        return (ShareType[]) $VALUES.clone();
    }

    private ShareType(String str, int i, String str2) {
        this.type = str2;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    static {
        ShareType[] shareTypeArr$values = $values();
        $VALUES = shareTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(shareTypeArr$values);
    }
}
