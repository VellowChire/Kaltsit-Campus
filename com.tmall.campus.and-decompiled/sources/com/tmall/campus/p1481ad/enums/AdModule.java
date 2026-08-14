package com.tmall.campus.p1481ad.enums;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: AdModule.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m86443d2 = {"Lcom/tmall/campus/ad/enums/AdModule;", "", "module", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getModule", "()Ljava/lang/String;", "OPEN_SCREEN_ADS", "GRIDLE_ADS", "MEMBERCODE_ADS", "AD_ITEMINFO_PAGE", "AD_ITEMFLOW_PAGE", "OPERATE_AD_BANNER", "OPERATE_AD_POP", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class AdModule {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AdModule[] $VALUES;

    @NotNull
    private final String module;
    public static final AdModule OPEN_SCREEN_ADS = new AdModule("OPEN_SCREEN_ADS", 0, "Open_screen_ads");
    public static final AdModule GRIDLE_ADS = new AdModule("GRIDLE_ADS", 1, "Gridle_ads");
    public static final AdModule MEMBERCODE_ADS = new AdModule("MEMBERCODE_ADS", 2, "Membercode_ads");
    public static final AdModule AD_ITEMINFO_PAGE = new AdModule("AD_ITEMINFO_PAGE", 3, "Ad_iteminfo_page");
    public static final AdModule AD_ITEMFLOW_PAGE = new AdModule("AD_ITEMFLOW_PAGE", 4, "Ad_itemflow_page");
    public static final AdModule OPERATE_AD_BANNER = new AdModule("OPERATE_AD_BANNER", 5, "operate_ad_banner");
    public static final AdModule OPERATE_AD_POP = new AdModule("OPERATE_AD_POP", 6, "operate_ad_pop");

    private static final /* synthetic */ AdModule[] $values() {
        return new AdModule[]{OPEN_SCREEN_ADS, GRIDLE_ADS, MEMBERCODE_ADS, AD_ITEMINFO_PAGE, AD_ITEMFLOW_PAGE, OPERATE_AD_BANNER, OPERATE_AD_POP};
    }

    @NotNull
    public static EnumEntries<AdModule> getEntries() {
        return $ENTRIES;
    }

    public static AdModule valueOf(String str) {
        return (AdModule) Enum.valueOf(AdModule.class, str);
    }

    public static AdModule[] values() {
        return (AdModule[]) $VALUES.clone();
    }

    private AdModule(String str, int i, String str2) {
        this.module = str2;
    }

    @NotNull
    public final String getModule() {
        return this.module;
    }

    static {
        AdModule[] adModuleArr$values = $values();
        $VALUES = adModuleArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(adModuleArr$values);
    }
}
