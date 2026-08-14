package com.tmall.campus.p1499ui.enums;

import com.taobao.android.weex_framework.common.expection.WXExceptionConfig;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: CommunitySourceType.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/ui/enums/CommunitySourceType;", "", "type", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Ljava/lang/String;", WXExceptionConfig.KEY_IMAGE, "VID", "LIVE", "AUD", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class CommunitySourceType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CommunitySourceType[] $VALUES;

    @NotNull
    private final String type;
    public static final CommunitySourceType IMG = new CommunitySourceType(WXExceptionConfig.KEY_IMAGE, 0, WXExceptionConfig.KEY_IMAGE);
    public static final CommunitySourceType VID = new CommunitySourceType("VID", 1, "VID");
    public static final CommunitySourceType LIVE = new CommunitySourceType("LIVE", 2, "LIVE");
    public static final CommunitySourceType AUD = new CommunitySourceType("AUD", 3, "AUD");

    private static final /* synthetic */ CommunitySourceType[] $values() {
        return new CommunitySourceType[]{IMG, VID, LIVE, AUD};
    }

    @NotNull
    public static EnumEntries<CommunitySourceType> getEntries() {
        return $ENTRIES;
    }

    public static CommunitySourceType valueOf(String str) {
        return (CommunitySourceType) Enum.valueOf(CommunitySourceType.class, str);
    }

    public static CommunitySourceType[] values() {
        return (CommunitySourceType[]) $VALUES.clone();
    }

    private CommunitySourceType(String str, int i, String str2) {
        this.type = str2;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    static {
        CommunitySourceType[] communitySourceTypeArr$values = $values();
        $VALUES = communitySourceTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(communitySourceTypeArr$values);
    }
}
