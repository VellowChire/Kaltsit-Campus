package com.tmall.campus.route.share;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: ShareInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/route/share/ShareCardAction;", "", "action", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getAction", "()Ljava/lang/String;", "GIVE", "REQUEST", "campus_route_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class ShareCardAction {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ShareCardAction[] $VALUES;
    public static final ShareCardAction GIVE = new ShareCardAction("GIVE", 0, "give");
    public static final ShareCardAction REQUEST = new ShareCardAction("REQUEST", 1, "request");

    @NotNull
    private final String action;

    private static final /* synthetic */ ShareCardAction[] $values() {
        return new ShareCardAction[]{GIVE, REQUEST};
    }

    @NotNull
    public static EnumEntries<ShareCardAction> getEntries() {
        return $ENTRIES;
    }

    public static ShareCardAction valueOf(String str) {
        return (ShareCardAction) Enum.valueOf(ShareCardAction.class, str);
    }

    public static ShareCardAction[] values() {
        return (ShareCardAction[]) $VALUES.clone();
    }

    private ShareCardAction(String str, int i, String str2) {
        this.action = str2;
    }

    @NotNull
    public final String getAction() {
        return this.action;
    }

    static {
        ShareCardAction[] shareCardActionArr$values = $values();
        $VALUES = shareCardActionArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(shareCardActionArr$values);
    }
}
