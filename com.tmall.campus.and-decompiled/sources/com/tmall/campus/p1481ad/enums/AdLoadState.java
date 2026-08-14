package com.tmall.campus.p1481ad.enums;

import com.taobao.android.dinamicx.widget.DXRecyclerLayout;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: AdLoadState.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m86443d2 = {"Lcom/tmall/campus/ad/enums/AdLoadState;", "", "module", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getModule", "()Ljava/lang/String;", "LOADSUCCESS", "LOADING", "LOADFAIL", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class AdLoadState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AdLoadState[] $VALUES;

    @NotNull
    private final String module;
    public static final AdLoadState LOADSUCCESS = new AdLoadState("LOADSUCCESS", 0, "loadSucess");
    public static final AdLoadState LOADING = new AdLoadState("LOADING", 1, DXRecyclerLayout.LOAD_MORE_LOADING_STRING);
    public static final AdLoadState LOADFAIL = new AdLoadState("LOADFAIL", 2, "loadFail");

    private static final /* synthetic */ AdLoadState[] $values() {
        return new AdLoadState[]{LOADSUCCESS, LOADING, LOADFAIL};
    }

    @NotNull
    public static EnumEntries<AdLoadState> getEntries() {
        return $ENTRIES;
    }

    public static AdLoadState valueOf(String str) {
        return (AdLoadState) Enum.valueOf(AdLoadState.class, str);
    }

    public static AdLoadState[] values() {
        return (AdLoadState[]) $VALUES.clone();
    }

    private AdLoadState(String str, int i, String str2) {
        this.module = str2;
    }

    @NotNull
    public final String getModule() {
        return this.module;
    }

    static {
        AdLoadState[] adLoadStateArr$values = $values();
        $VALUES = adLoadStateArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(adLoadStateArr$values);
    }
}
