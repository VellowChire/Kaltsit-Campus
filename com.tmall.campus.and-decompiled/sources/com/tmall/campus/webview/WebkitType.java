package com.tmall.campus.webview;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: WebkitType.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, m86443d2 = {"Lcom/tmall/campus/webview/WebkitType;", "", "(Ljava/lang/String;I)V", "UC", "CHROMIUM", "campus_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class WebkitType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ WebkitType[] $VALUES;

    /* JADX INFO: renamed from: UC */
    public static final WebkitType f71544UC = new WebkitType("UC", 0);
    public static final WebkitType CHROMIUM = new WebkitType("CHROMIUM", 1);

    private static final /* synthetic */ WebkitType[] $values() {
        return new WebkitType[]{f71544UC, CHROMIUM};
    }

    @NotNull
    public static EnumEntries<WebkitType> getEntries() {
        return $ENTRIES;
    }

    public static WebkitType valueOf(String str) {
        return (WebkitType) Enum.valueOf(WebkitType.class, str);
    }

    public static WebkitType[] values() {
        return (WebkitType[]) $VALUES.clone();
    }

    private WebkitType(String str, int i) {
    }

    static {
        WebkitType[] webkitTypeArr$values = $values();
        $VALUES = webkitTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(webkitTypeArr$values);
    }
}
