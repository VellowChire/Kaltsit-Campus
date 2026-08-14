package com.tmall.campus.and.main;

import androidx.fragment.app.Fragment;
import com.tmall.campus.community.community.p1487ui.CommunityFragment;
import com.tmall.campus.ecommerce.MallFragment;
import com.tmall.campus.flower.FlowerFragment;
import com.tmall.campus.home.R$string;
import com.tmall.campus.home.main.p1492ui.MainFragment;
import com.tmall.campus.members.MembersFragment;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.profile.p1496ui.ProfileFragment;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MainTab.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u0000 \u001a2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001aB1\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0010\u0010\u0006\u001a\f\u0012\u0006\b\u0001\u0012\u00020\b\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nR\u001b\u0010\u0006\u001a\f\u0012\u0006\b\u0001\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u000e\"\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019¨\u0006\u001b"}, m86443d2 = {"Lcom/tmall/campus/and/main/MainTab;", "", "index", "", "tabName", "", "fragmentClass", "Ljava/lang/Class;", "Landroidx/fragment/app/Fragment;", "sortedIndex", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/Class;I)V", "getFragmentClass", "()Ljava/lang/Class;", "getIndex", "()I", "getSortedIndex", "setSortedIndex", "(I)V", "getTabName", "()Ljava/lang/String;", "HOME", "MEMBER", "MALL", "COMMUNITY", "FLOWER", "PROFILE", "Companion", "app_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class MainTab {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MainTab[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    @Nullable
    private final Class<? extends Fragment> fragmentClass;
    private final int index;
    private int sortedIndex;

    @NotNull
    private final String tabName;
    public static final MainTab HOME = new MainTab("HOME", 0, 0, Resource.getString(R$string.tab_main_page), MainFragment.class, 0);
    public static final MainTab MEMBER = new MainTab("MEMBER", 1, 1, Resource.getString(R$string.tab_membership), MembersFragment.class, 1);
    public static final MainTab MALL = new MainTab("MALL", 2, 2, Resource.getString(R$string.tab_mall), MallFragment.class, 2);
    public static final MainTab COMMUNITY = new MainTab("COMMUNITY", 3, 3, Resource.getString(R$string.tab_community), CommunityFragment.class, 3);
    public static final MainTab FLOWER = new MainTab("FLOWER", 4, 4, Resource.getString(R$string.tab_flower), FlowerFragment.class, 4);
    public static final MainTab PROFILE = new MainTab("PROFILE", 5, 5, Resource.getString(R$string.tab_personal), ProfileFragment.class, 5);

    private static final /* synthetic */ MainTab[] $values() {
        return new MainTab[]{HOME, MEMBER, MALL, COMMUNITY, FLOWER, PROFILE};
    }

    @NotNull
    public static EnumEntries<MainTab> getEntries() {
        return $ENTRIES;
    }

    public static MainTab valueOf(String str) {
        return (MainTab) Enum.valueOf(MainTab.class, str);
    }

    public static MainTab[] values() {
        return (MainTab[]) $VALUES.clone();
    }

    private MainTab(String str, int i, int i2, String str2, Class cls, int i3) {
        this.index = i2;
        this.tabName = str2;
        this.fragmentClass = cls;
        this.sortedIndex = i3;
    }

    @Nullable
    public final Class<? extends Fragment> getFragmentClass() {
        return this.fragmentClass;
    }

    public final int getIndex() {
        return this.index;
    }

    public final int getSortedIndex() {
        return this.sortedIndex;
    }

    @NotNull
    public final String getTabName() {
        return this.tabName;
    }

    public final void setSortedIndex(int i) {
        this.sortedIndex = i;
    }

    static {
        MainTab[] mainTabArr$values = $values();
        $VALUES = mainTabArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(mainTabArr$values);
        INSTANCE = new Companion(null);
    }

    /* JADX INFO: compiled from: MainTab.kt */
    @Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m86443d2 = {"Lcom/tmall/campus/and/main/MainTab$Companion;", "", "()V", "resetSortedIndex", "", "app_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final void resetSortedIndex() {
            MainTab.HOME.setSortedIndex(0);
            MainTab.MEMBER.setSortedIndex(1);
            MainTab.MALL.setSortedIndex(2);
            MainTab.COMMUNITY.setSortedIndex(3);
            MainTab.FLOWER.setSortedIndex(4);
            MainTab.PROFILE.setSortedIndex(5);
        }
    }
}
