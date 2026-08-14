package com.tmall.campus.and.main;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager2.widget.ViewPager2;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.orange.util.MD5Util;
import com.tmall.campus.and.R;
import com.tmall.campus.and.main.manager.MainTabManager;
import com.tmall.campus.and.main.manager.TabBadgeManager;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.community.CommunityUtils;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.course.CourseOnlineConfigs;
import com.tmall.campus.home.bean.MainTabInfo;
import com.tmall.campus.home.main.bean.HomeTabClickEvent;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.p1481ad.ubixad.insertad.InsertAdHandler;
import com.tmall.campus.p1499ui.R$drawable;
import com.tmall.campus.p1499ui.R$id;
import com.tmall.campus.p1499ui.R$layout;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.bean.CommunityTabClickEvent;
import com.tmall.campus.p1499ui.enums.TabSorted;
import com.tmall.campus.p1499ui.event.TabChangeEvent;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.route.RouterExtensionsKt;
import com.tmall.campus.utils.FileUtils;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.io.File;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MainTabLayout.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u0000 N2\u00020\u00012\u00020\u0002:\u0001NB\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u0015\u0010*\u001a\u0004\u0018\u00010\n2\u0006\u0010+\u001a\u00020\n¢\u0006\u0002\u0010,J\b\u0010-\u001a\u00020\u001cH\u0002J\u0018\u0010.\u001a\u00020\u001c2\u0006\u0010/\u001a\u00020#2\u0006\u0010+\u001a\u00020\nH\u0002J*\u00100\u001a\u00020\u001c2\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u0001062\u0006\u0010+\u001a\u00020\nH\u0002J\u0012\u00107\u001a\u00020\u001c2\b\u0010/\u001a\u0004\u0018\u00010#H\u0016J\u0012\u00108\u001a\u00020\u001c2\b\u0010/\u001a\u0004\u0018\u00010#H\u0016J\u0012\u00109\u001a\u00020\u001c2\b\u0010/\u001a\u0004\u0018\u00010#H\u0016J*\u0010:\u001a\u00020\u001c2\u0006\u00101\u001a\u0002022\u0006\u0010+\u001a\u00020\n2\u0006\u0010;\u001a\u00020\r2\b\u00105\u001a\u0004\u0018\u000106H\u0002J\u0012\u0010:\u001a\u00020\u001c2\b\u0010/\u001a\u0004\u0018\u00010#H\u0016J\u0016\u0010<\u001a\u00020\u001c2\u0006\u0010=\u001a\u00020\n2\u0006\u0010>\u001a\u00020\nJ\u0010\u0010?\u001a\u00020\u001c2\b\u0010@\u001a\u0004\u0018\u00010\u0015J\u0010\u0010A\u001a\u00020\u001c2\u0006\u0010B\u001a\u00020\u0001H\u0002J\u000e\u0010C\u001a\u00020\u001c2\u0006\u0010D\u001a\u00020)J\u0010\u0010E\u001a\u00020\r2\u0006\u0010+\u001a\u00020\nH\u0002J\u001a\u0010F\u001a\u00020\u001c2\u0006\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u000106H\u0002J)\u0010G\u001a\u00020\u001c2\u0006\u00103\u001a\u0002042\u0006\u0010>\u001a\u00020\n2\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0002\u0010HJ\u0006\u0010I\u001a\u00020\u001cJ\u000e\u0010J\u001a\u00020\u001c2\u0006\u0010\f\u001a\u00020\rJ\u0018\u0010K\u001a\u00020\u001c2\u0006\u0010/\u001a\u00020#2\u0006\u0010+\u001a\u00020\nH\u0002J\u0018\u0010L\u001a\u00020\u001c2\u0006\u0010/\u001a\u00020#2\u0006\u0010;\u001a\u00020\rH\u0002J\u0018\u0010M\u001a\u00020\u001c2\u0006\u0010/\u001a\u00020#2\u0006\u0010;\u001a\u00020\rH\u0002R\u0012\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R<\u0010\u0019\u001a$\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001aj\u0004\u0018\u0001`\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001c\u0010\"\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006O"}, m86443d2 = {"Lcom/tmall/campus/and/main/MainTabLayout;", "Lcom/google/android/material/tabs/TabLayout;", "Lcom/google/android/material/tabs/TabLayout$OnTabSelectedListener;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "downward", "", "Ljava/lang/Boolean;", "lastSelectedIndex", "getLastSelectedIndex", "()I", "setLastSelectedIndex", "(I)V", "mainTabBar", "Lcom/tmall/campus/home/bean/MainTabInfo;", "openNewPage", "tabLayoutMediator", "Lcom/google/android/material/tabs/TabLayoutMediator;", "tabRouter", "Lkotlin/Function2;", "Lkotlin/Function0;", "", "Lcom/tmall/campus/and/main/tabRouter;", "getTabRouter", "()Lkotlin/jvm/functions/Function2;", "setTabRouter", "(Lkotlin/jvm/functions/Function2;)V", "unSelectTab", "Lcom/google/android/material/tabs/TabLayout$Tab;", "getUnSelectTab", "()Lcom/google/android/material/tabs/TabLayout$Tab;", "setUnSelectTab", "(Lcom/google/android/material/tabs/TabLayout$Tab;)V", "viewPager", "Landroidx/viewpager2/widget/ViewPager2;", "getTabSorted", "position", "(I)Ljava/lang/Integer;", "init", "initTabContent", "tab", "loadOnlineTabConfig", "ivTab", "Landroid/widget/ImageView;", "tvBadge", "Landroid/widget/TextView;", "tabInfo", "Lcom/tmall/campus/home/bean/MainTabInfo$TabInfo;", "onTabReselected", "onTabSelected", "onTabUnselected", "selectTab", "isSelected", "setTabBadgeCount", "tabIndex", MUSMonitor.MODULE_MEASURE_KEY_COUNT, "setTabConfig", "data", "setTabIndicatorClipChildren", "tabLayout", "setUpWithViewPager2", "viewPager2", "tabConfigExist", "unSelectCommunityShowTvBadge", "updateBadge", "(Landroid/widget/TextView;ILjava/lang/Integer;)V", "updateCommunityTab", "updateTabBySlide", "updateTabContent", "updateTabSelectByOnlineConfig", "updateTabSelectStatus", "Companion", "app_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nMainTabLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainTabLayout.kt\ncom/tmall/campus/and/main/MainTabLayout\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,565:1\n1#2:566\n*E\n"})
public final class MainTabLayout extends TabLayout implements TabLayout.OnTabSelectedListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public Boolean downward;
    public int lastSelectedIndex;

    @Nullable
    public MainTabInfo mainTabBar;
    public boolean openNewPage;

    @Nullable
    public TabLayoutMediator tabLayoutMediator;

    @Nullable
    public Function2<? super Integer, ? super Function0<Unit>, Unit> tabRouter;

    @Nullable
    public TabLayout.Tab unSelectTab;

    @Nullable
    public ViewPager2 viewPager;

    @Nullable
    public final Function2<Integer, Function0<Unit>, Unit> getTabRouter() {
        return this.tabRouter;
    }

    public final void setTabRouter(@Nullable Function2<? super Integer, ? super Function0<Unit>, Unit> function2) {
        this.tabRouter = function2;
    }

    public final int getLastSelectedIndex() {
        return this.lastSelectedIndex;
    }

    public final void setLastSelectedIndex(int i) {
        this.lastSelectedIndex = i;
    }

    @Nullable
    public final TabLayout.Tab getUnSelectTab() {
        return this.unSelectTab;
    }

    public final void setUnSelectTab(@Nullable TabLayout.Tab tab) {
        this.unSelectTab = tab;
    }

    /* JADX INFO: compiled from: MainTabLayout.kt */
    @Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J/\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\fH\u0002¢\u0006\u0002\u0010\rJ\u001f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m86443d2 = {"Lcom/tmall/campus/and/main/MainTabLayout$Companion;", "", "()V", "FLOWER_MAX_DISPLAY_COUNT", "", "KEY_CLICK_MALL_OPEN_NEW_PAGE", "", "handleData", "", "Lcom/tmall/campus/and/main/MainTab;", "tabList", "tabEnumList", "", "([Lcom/tmall/campus/and/main/MainTab;Ljava/util/List;)[Lcom/tmall/campus/and/main/MainTab;", "rearrangeTabList", "([Lcom/tmall/campus/and/main/MainTab;)[Lcom/tmall/campus/and/main/MainTab;", "app_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nMainTabLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainTabLayout.kt\ncom/tmall/campus/and/main/MainTabLayout$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,565:1\n1855#2:566\n1856#2:574\n3792#3:567\n4307#3,2:568\n13309#3,2:572\n37#4,2:570\n*S KotlinDebug\n*F\n+ 1 MainTabLayout.kt\ncom/tmall/campus/and/main/MainTabLayout$Companion\n*L\n90#1:566\n90#1:574\n93#1:567\n93#1:568,2\n94#1:572,2\n93#1:570,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final MainTab[] rearrangeTabList(@NotNull MainTab[] tabList) {
            Intrinsics.checkNotNullParameter(tabList, "tabList");
            MainTab.INSTANCE.resetSortedIndex();
            MainTabManager mainTabManager = MainTabManager.INSTANCE;
            boolean zEnableCommunityTab = mainTabManager.enableCommunityTab();
            boolean zEnableWdTab = mainTabManager.enableWdTab();
            if (!zEnableCommunityTab && !zEnableWdTab) {
                return handleData(tabList, CollectionsKt__CollectionsKt.listOf((Object[]) new MainTab[]{MainTab.COMMUNITY, MainTab.MALL}));
            }
            if (zEnableCommunityTab && zEnableWdTab) {
                return handleData(tabList, CollectionsKt__CollectionsJVMKt.listOf(MainTab.MEMBER));
            }
            return handleData(tabList, CollectionsKt__CollectionsJVMKt.listOf(zEnableCommunityTab ? MainTab.MALL : MainTab.COMMUNITY));
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r12v6, types: [T, java.lang.Object[]] */
        public final MainTab[] handleData(MainTab[] tabList, List<? extends MainTab> tabEnumList) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = tabList;
            for (MainTab mainTab : tabEnumList) {
                mainTab.setSortedIndex(-1);
                int index = mainTab.getIndex();
                Object[] objArr = (Object[]) objectRef.element;
                ArrayList arrayList = new ArrayList();
                for (Object obj : objArr) {
                    if (!Intrinsics.areEqual(((MainTab) obj).getTabName(), mainTab.getTabName())) {
                        arrayList.add(obj);
                    }
                }
                ?? array = arrayList.toArray(new MainTab[0]);
                objectRef.element = array;
                for (Object obj2 : (Object[]) array) {
                    MainTab mainTab2 = (MainTab) obj2;
                    if (mainTab2.getIndex() > index) {
                        mainTab2.setSortedIndex(mainTab2.getSortedIndex() - 1);
                    }
                }
            }
            return (MainTab[]) objectRef.element;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MainTabLayout(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MainTabLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainTabLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.lastSelectedIndex = MainTab.HOME.getSortedIndex();
        this.openNewPage = ConfigUtils.readBoolConfig("click_mall_open_new_page", false);
        init();
    }

    public final void init() {
        setTabIndicatorClipChildren(this);
        addOnTabSelectedListener((TabLayout.OnTabSelectedListener) this);
    }

    private final void initTabContent(TabLayout.Tab tab, int position) {
        Integer numValueOf;
        TabLayout.Tab tabAt;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R$layout.item_main_tab, (ViewGroup) this, false);
        ImageView imageView = (ImageView) viewInflate.findViewById(R$id.iv_tab);
        TextView textView = (TextView) viewInflate.findViewById(R$id.tv_badge);
        MainTab mainTab = MainTab.FLOWER;
        if (position != mainTab.getSortedIndex() && position != MainTab.COMMUNITY.getSortedIndex()) {
            Intrinsics.checkNotNull(textView);
            ViewExtensionsKt.gone(textView);
        }
        MainTab mainTab2 = MainTab.HOME;
        if (position == mainTab2.getSortedIndex()) {
            numValueOf = Integer.valueOf(R.drawable.ic_unselect_home);
        } else if (position == mainTab.getSortedIndex()) {
            numValueOf = Integer.valueOf(R.drawable.ic_unselect_flower);
        } else if (position == MainTab.MALL.getSortedIndex()) {
            numValueOf = Integer.valueOf(R.drawable.ic_unselect_mall);
        } else if (position == MainTab.PROFILE.getSortedIndex()) {
            numValueOf = Integer.valueOf(R.drawable.ic_unselect_profile);
        } else {
            numValueOf = position == MainTab.COMMUNITY.getSortedIndex() ? Integer.valueOf(R.drawable.ic_unselect_community) : null;
        }
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            Intrinsics.checkNotNull(imageView);
            ImageViewExtensionsKt.load(imageView, iIntValue, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
        }
        tab.setCustomView(viewInflate);
        if (position == mainTab2.getSortedIndex() && (tabAt = getTabAt(position)) != null) {
            tabAt.select();
        }
        setBackground(new ColorDrawable(-1));
    }

    public final void setUpWithViewPager2(@NotNull ViewPager2 viewPager2) {
        Intrinsics.checkNotNullParameter(viewPager2, "viewPager2");
        this.viewPager = viewPager2;
        Intrinsics.checkNotNull(viewPager2);
        TabLayoutMediator tabLayoutMediator = new TabLayoutMediator(this, viewPager2, new TabLayoutMediator.TabConfigurationStrategy() { // from class: com.tmall.campus.and.main.MainTabLayout$$ExternalSyntheticLambda0
            @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
            public final void onConfigureTab(TabLayout.Tab tab, int i) {
                MainTabLayout.setUpWithViewPager2$lambda$1(this.f$0, tab, i);
            }
        });
        this.tabLayoutMediator = tabLayoutMediator;
        tabLayoutMediator.attach();
    }

    public static final void setUpWithViewPager2$lambda$1(MainTabLayout this$0, TabLayout.Tab tab, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(tab, "tab");
        if (this$0.tabConfigExist(i)) {
            this$0.updateTabContent(tab, i);
        } else {
            this$0.initTabContent(tab, i);
        }
    }

    public final void setTabConfig(@Nullable MainTabInfo data) {
        MainTabInfo.TabInfo community;
        this.mainTabBar = data;
        if (data != null) {
            String activityImageUrl = (data == null || (community = data.getCommunity()) == null) ? null : community.getActivityImageUrl();
            KVPreferences kVPreferences = KVPreferences.INSTANCE;
            String str = (String) kVPreferences.get("community_activity_image_url", "");
            if (activityImageUrl == null || StringsKt__StringsJVMKt.isBlank(activityImageUrl) || Intrinsics.areEqual(str, activityImageUrl)) {
                return;
            }
            CommunityUtils.INSTANCE.setCommunityActivityClicked(false);
            kVPreferences.put("community_activity_jumped", Boolean.FALSE);
            kVPreferences.put("community_activity_image_url", activityImageUrl);
        }
    }

    public final void setTabBadgeCount(int tabIndex, int count) {
        MainTabInfo.TabInfo community;
        MainTabInfo.TabInfo profile;
        MainTabInfo.TabInfo flower;
        MainTabInfo.TabInfo mall;
        View customView;
        MainTabInfo.TabInfo home;
        if (tabIndex >= getTabCount()) {
            return;
        }
        String tag = null;
        if (tabIndex == MainTab.HOME.getSortedIndex()) {
            MainTabInfo mainTabInfo = this.mainTabBar;
            if (mainTabInfo != null && (home = mainTabInfo.getHome()) != null) {
                tag = home.getTag();
            }
            if (tag != null && !StringsKt__StringsJVMKt.isBlank(tag)) {
                return;
            }
        } else if (tabIndex == MainTab.MALL.getSortedIndex()) {
            MainTabInfo mainTabInfo2 = this.mainTabBar;
            if (mainTabInfo2 != null && (mall = mainTabInfo2.getMall()) != null) {
                tag = mall.getTag();
            }
            if (tag != null && !StringsKt__StringsJVMKt.isBlank(tag)) {
                return;
            }
        } else if (tabIndex == MainTab.FLOWER.getSortedIndex()) {
            MainTabInfo mainTabInfo3 = this.mainTabBar;
            if (mainTabInfo3 != null && (flower = mainTabInfo3.getFlower()) != null) {
                tag = flower.getTag();
            }
            if (tag != null && !StringsKt__StringsJVMKt.isBlank(tag)) {
                return;
            }
        } else if (tabIndex == MainTab.PROFILE.getSortedIndex()) {
            MainTabInfo mainTabInfo4 = this.mainTabBar;
            if (mainTabInfo4 != null && (profile = mainTabInfo4.getProfile()) != null) {
                tag = profile.getTag();
            }
            if (tag != null && !StringsKt__StringsJVMKt.isBlank(tag)) {
                return;
            }
        } else if (tabIndex == MainTab.COMMUNITY.getSortedIndex()) {
            MainTabInfo mainTabInfo5 = this.mainTabBar;
            if (mainTabInfo5 != null && (community = mainTabInfo5.getCommunity()) != null) {
                tag = community.getTag();
            }
            if (tag != null && !StringsKt__StringsJVMKt.isBlank(tag)) {
                return;
            }
        }
        TabLayout.Tab tabAt = getTabAt(tabIndex);
        if (tabAt == null || (customView = tabAt.getCustomView()) == null) {
            return;
        }
        TextView textView = (TextView) customView.findViewById(R$id.tv_badge);
        Intrinsics.checkNotNull(textView);
        updateBadge(textView, count, Integer.valueOf(tabIndex));
    }

    public static /* synthetic */ void updateBadge$default(MainTabLayout mainTabLayout, TextView textView, int i, Integer num, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            num = null;
        }
        mainTabLayout.updateBadge(textView, i, num);
    }

    public final void updateBadge(TextView tvBadge, int count, Integer tabIndex) {
        if (1 <= count && count < 10) {
            tvBadge.setBackground(Resource.INSTANCE.getDrawable(R$drawable.bg_circle_tab_badge));
        } else if (count >= 10) {
            tvBadge.setBackground(Resource.INSTANCE.getDrawable(R$drawable.bg_tab_badge));
        }
        if (count > 0) {
            tvBadge.setText(String.valueOf(count > 99 ? "99+" : Integer.valueOf(count)));
            int i = this.lastSelectedIndex;
            if (tabIndex != null && tabIndex.intValue() == i) {
                ViewExtensionsKt.gone(tvBadge);
                return;
            } else {
                ViewExtensionsKt.visible(tvBadge);
                return;
            }
        }
        tvBadge.setText("");
        ViewExtensionsKt.gone(tvBadge);
    }

    private final void updateTabSelectStatus(TabLayout.Tab tab, boolean isSelected) throws Exception {
        MainTabInfo.TabInfo community;
        String activityImageUrl;
        MainTabInfo.TabInfo community2;
        View customView = tab.getCustomView();
        if (customView != null) {
            ImageView imageView = (ImageView) customView.findViewById(R$id.iv_tab);
            ImageView imageView2 = (ImageView) customView.findViewById(R$id.iv_tab_mark);
            TextView textView = (TextView) customView.findViewById(R$id.tv_badge);
            int position = tab.getPosition();
            MainTab mainTab = MainTab.FLOWER;
            if (position == mainTab.getSortedIndex()) {
                Intrinsics.checkNotNull(textView);
                ViewExtensionsKt.gone(textView);
            }
            int position2 = tab.getPosition();
            MainTab mainTab2 = MainTab.HOME;
            if (position2 == mainTab2.getSortedIndex()) {
                if (isSelected) {
                    boolean zAreEqual = Intrinsics.areEqual(this.downward, Boolean.TRUE);
                    Intrinsics.checkNotNull(imageView);
                    ImageViewExtensionsKt.loadTabResource$default(imageView, zAreEqual ? R.drawable.ic_home_back_top : R.drawable.ic_select_home, null, 0, 0, 0, false, 0, null, false, 510, null);
                } else {
                    Intrinsics.checkNotNull(imageView);
                    ImageViewExtensionsKt.load(imageView, R.drawable.ic_unselect_home, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                }
            } else if (position2 == mainTab.getSortedIndex()) {
                Intrinsics.checkNotNull(imageView);
                if (isSelected) {
                    ImageViewExtensionsKt.loadTabResource$default(imageView, R.drawable.ic_select_flower, null, 0, 0, 0, false, 0, null, false, 510, null);
                } else {
                    ImageViewExtensionsKt.load(imageView, R.drawable.ic_unselect_flower, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                }
            } else if (position2 == MainTab.MALL.getSortedIndex()) {
                Intrinsics.checkNotNull(imageView);
                if (isSelected) {
                    ImageViewExtensionsKt.loadTabResource$default(imageView, R.drawable.ic_select_mall, null, 0, 0, 0, false, 0, null, false, 510, null);
                } else {
                    ImageViewExtensionsKt.load(imageView, R.drawable.ic_unselect_mall, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                }
            } else if (position2 == MainTab.PROFILE.getSortedIndex()) {
                Intrinsics.checkNotNull(imageView);
                if (isSelected) {
                    ImageViewExtensionsKt.loadTabResource$default(imageView, R.drawable.ic_select_profile, null, 0, 0, 0, false, 0, null, false, 510, null);
                } else {
                    ImageViewExtensionsKt.load(imageView, R.drawable.ic_unselect_profile, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                }
            } else if (position2 == MainTab.COMMUNITY.getSortedIndex()) {
                activityImageUrl = null;
                String activityImageUrl2 = null;
                if (isSelected) {
                    MainTabInfo mainTabInfo = this.mainTabBar;
                    if (mainTabInfo != null && (community2 = mainTabInfo.getCommunity()) != null) {
                        activityImageUrl2 = community2.getActivityImageUrl();
                    }
                    if (activityImageUrl2 != null && !StringsKt__StringsJVMKt.isBlank(activityImageUrl2)) {
                        if (!CommunityUtils.INSTANCE.isCommunityActivityClicked()) {
                            Intrinsics.checkNotNull(imageView2);
                            ViewExtensionsKt.visible(imageView2);
                            MainTabInfo mainTabInfo2 = this.mainTabBar;
                            if (mainTabInfo2 != null && (community = mainTabInfo2.getCommunity()) != null && (activityImageUrl = community.getActivityImageUrl()) != null) {
                                ImageViewExtensionsKt.load(imageView2, activityImageUrl, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                            }
                        } else {
                            Intrinsics.checkNotNull(imageView2);
                            ViewExtensionsKt.gone(imageView2);
                        }
                    } else {
                        CommunityUtils.INSTANCE.setCommunityActivityClicked(true);
                        Intrinsics.checkNotNull(imageView2);
                        ViewExtensionsKt.gone(imageView2);
                    }
                    Intrinsics.checkNotNull(imageView);
                    ImageViewExtensionsKt.loadTabResource$default(imageView, R.drawable.ic_select_community, null, 0, 0, 0, false, 0, null, false, 510, null);
                    Intrinsics.checkNotNull(textView);
                    ViewExtensionsKt.gone(textView);
                } else {
                    Intrinsics.checkNotNull(imageView2);
                    ViewExtensionsKt.gone(imageView2);
                    Intrinsics.checkNotNull(imageView);
                    ImageViewExtensionsKt.load(imageView, R.drawable.ic_unselect_community, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                    Intrinsics.checkNotNull(textView);
                    MainTabInfo mainTabInfo3 = this.mainTabBar;
                    unSelectCommunityShowTvBadge(textView, mainTabInfo3 != null ? mainTabInfo3.getCommunity() : null);
                }
            }
            Log.d("MainTabLayout", "updateTabSelectStatus: " + tab.getPosition() + ' ' + isSelected + ' ' + this.downward);
            if (isSelected) {
                if (Intrinsics.areEqual(this.downward, Boolean.TRUE) && tab.getPosition() == mainTab2.getSortedIndex()) {
                    Intrinsics.checkNotNull(imageView);
                    ImageViewExtensionsKt.loadTabResource$default(imageView, R.drawable.ic_select_home, null, 0, 0, 0, false, 0, null, false, 510, null);
                    return;
                }
                return;
            }
            if (tab.getPosition() == mainTab2.getSortedIndex()) {
                Intrinsics.checkNotNull(imageView);
                ImageViewExtensionsKt.load(imageView, R.drawable.ic_unselect_home, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateTabContent(TabLayout.Tab tab, int position) {
        String mineTabBadge;
        MainTabInfo.TabInfo profile;
        MainTabInfo.TabInfo profile2;
        TabLayout.Tab tabAt;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R$layout.item_main_tab, (ViewGroup) this, false);
        ImageView imageView = (ImageView) viewInflate.findViewById(R$id.iv_tab);
        TextView textView = (TextView) viewInflate.findViewById(R$id.tv_badge);
        MainTab mainTab = MainTab.HOME;
        if (position == mainTab.getSortedIndex()) {
            Intrinsics.checkNotNull(imageView);
            Intrinsics.checkNotNull(textView);
            MainTabInfo mainTabInfo = this.mainTabBar;
            loadOnlineTabConfig(imageView, textView, mainTabInfo != null ? mainTabInfo.getHome() : null, position);
        } else if (position == MainTab.FLOWER.getSortedIndex()) {
            Intrinsics.checkNotNull(imageView);
            Intrinsics.checkNotNull(textView);
            MainTabInfo mainTabInfo2 = this.mainTabBar;
            loadOnlineTabConfig(imageView, textView, mainTabInfo2 != null ? mainTabInfo2.getFlower() : null, position);
        } else if (position == MainTab.PROFILE.getSortedIndex()) {
            MainTabInfo mainTabInfo3 = this.mainTabBar;
            if (mainTabInfo3 == null || (profile2 = mainTabInfo3.getProfile()) == null || (mineTabBadge = profile2.getTag()) == null) {
                mineTabBadge = CourseOnlineConfigs.INSTANCE.getMineTabBadge();
                MainTabInfo mainTabInfo4 = this.mainTabBar;
                profile = mainTabInfo4 == null ? mainTabInfo4.getProfile() : null;
                if (profile != null) {
                    profile.setTag(mineTabBadge);
                }
                Intrinsics.checkNotNull(imageView);
                Intrinsics.checkNotNull(textView);
                MainTabInfo mainTabInfo5 = this.mainTabBar;
                loadOnlineTabConfig(imageView, textView, mainTabInfo5 == null ? mainTabInfo5.getProfile() : null, position);
            } else {
                if (mineTabBadge.length() <= 0) {
                    mineTabBadge = null;
                }
                if (mineTabBadge == null) {
                }
                MainTabInfo mainTabInfo42 = this.mainTabBar;
                if (mainTabInfo42 == null) {
                }
                if (profile != null) {
                }
                Intrinsics.checkNotNull(imageView);
                Intrinsics.checkNotNull(textView);
                MainTabInfo mainTabInfo52 = this.mainTabBar;
                loadOnlineTabConfig(imageView, textView, mainTabInfo52 == null ? mainTabInfo52.getProfile() : null, position);
            }
        } else if (position == MainTab.COMMUNITY.getSortedIndex()) {
            Intrinsics.checkNotNull(imageView);
            Intrinsics.checkNotNull(textView);
            MainTabInfo mainTabInfo6 = this.mainTabBar;
            loadOnlineTabConfig(imageView, textView, mainTabInfo6 != null ? mainTabInfo6.getCommunity() : null, position);
        } else if (position == MainTab.MALL.getSortedIndex()) {
            Intrinsics.checkNotNull(imageView);
            Intrinsics.checkNotNull(textView);
            MainTabInfo mainTabInfo7 = this.mainTabBar;
            loadOnlineTabConfig(imageView, textView, mainTabInfo7 != null ? mainTabInfo7.getMall() : null, position);
        }
        tab.setCustomView(viewInflate);
        View customView = tab.getCustomView();
        ViewParent parent = customView != null ? customView.getParent() : null;
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.setClipChildren(false);
        }
        if (position != mainTab.getSortedIndex() || (tabAt = getTabAt(position)) == null) {
            return;
        }
        tabAt.select();
    }

    public final void loadOnlineTabConfig(ImageView ivTab, TextView tvBadge, MainTabInfo.TabInfo tabInfo, int position) {
        Integer communityBadge;
        Integer flowerBadge;
        FileUtils fileUtils = FileUtils.INSTANCE;
        String tab_base_path = MainTabManager.INSTANCE.getTAB_BASE_PATH();
        String strMd5 = MD5Util.md5(tabInfo != null ? tabInfo.getUnselectUrl() : null);
        Intrinsics.checkNotNullExpressionValue(strMd5, "md5(...)");
        File fileFindFile = fileUtils.findFile(tab_base_path, strMd5);
        String unselectUrl = tabInfo != null ? tabInfo.getUnselectUrl() : null;
        if (unselectUrl != null && !StringsKt__StringsJVMKt.isBlank(unselectUrl) && fileFindFile != null) {
            ImageViewExtensionsKt.load(ivTab, fileFindFile, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
        } else if (position == MainTab.HOME.getSortedIndex()) {
            ImageViewExtensionsKt.load(ivTab, R.drawable.ic_unselect_home, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
        } else if (position == MainTab.FLOWER.getSortedIndex()) {
            ImageViewExtensionsKt.load(ivTab, R.drawable.ic_unselect_flower, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
        } else if (position == MainTab.PROFILE.getSortedIndex()) {
            ImageViewExtensionsKt.load(ivTab, R.drawable.ic_unselect_profile, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
        } else if (position == MainTab.COMMUNITY.getSortedIndex()) {
            ImageViewExtensionsKt.load(ivTab, R.drawable.ic_unselect_community, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
        } else if (position == MainTab.MALL.getSortedIndex()) {
            ImageViewExtensionsKt.load(ivTab, R.drawable.ic_unselect_mall, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
        }
        String tag = tabInfo != null ? tabInfo.getTag() : null;
        if (tag != null && !StringsKt__StringsJVMKt.isBlank(tag)) {
            ViewExtensionsKt.visible(tvBadge);
            tvBadge.setText(tabInfo != null ? tabInfo.getTag() : null);
            return;
        }
        if (position == MainTab.FLOWER.getSortedIndex() && (flowerBadge = TabBadgeManager.INSTANCE.getFlowerBadge()) != null) {
            updateBadge$default(this, tvBadge, flowerBadge.intValue(), null, 4, null);
        }
        if (position != MainTab.COMMUNITY.getSortedIndex() || (communityBadge = TabBadgeManager.INSTANCE.getCommunityBadge()) == null) {
            return;
        }
        updateBadge$default(this, tvBadge, communityBadge.intValue(), null, 4, null);
    }

    public final void updateTabSelectByOnlineConfig(TabLayout.Tab tab, boolean isSelected) throws Exception {
        MainTabInfo.TabInfo community;
        String activityImageUrl;
        MainTabInfo.TabInfo community2;
        MainTabInfo.TabInfo flower;
        View customView = tab.getCustomView();
        if (customView != null) {
            ImageView imageView = (ImageView) customView.findViewById(R$id.iv_tab);
            ImageView imageView2 = (ImageView) customView.findViewById(R$id.iv_tab_mark);
            TextView textView = (TextView) customView.findViewById(R$id.tv_badge);
            int position = tab.getPosition();
            String tag = null;
            if (position == MainTab.HOME.getSortedIndex()) {
                Intrinsics.checkNotNull(imageView);
                int position2 = tab.getPosition();
                MainTabInfo mainTabInfo = this.mainTabBar;
                selectTab(imageView, position2, isSelected, mainTabInfo != null ? mainTabInfo.getHome() : null);
            } else if (position == MainTab.FLOWER.getSortedIndex()) {
                Intrinsics.checkNotNull(imageView);
                int position3 = tab.getPosition();
                MainTabInfo mainTabInfo2 = this.mainTabBar;
                selectTab(imageView, position3, isSelected, mainTabInfo2 != null ? mainTabInfo2.getFlower() : null);
            } else if (position == MainTab.MALL.getSortedIndex()) {
                Intrinsics.checkNotNull(imageView);
                int position4 = tab.getPosition();
                MainTabInfo mainTabInfo3 = this.mainTabBar;
                selectTab(imageView, position4, isSelected, mainTabInfo3 != null ? mainTabInfo3.getMall() : null);
            } else if (position == MainTab.PROFILE.getSortedIndex()) {
                Intrinsics.checkNotNull(imageView);
                int position5 = tab.getPosition();
                MainTabInfo mainTabInfo4 = this.mainTabBar;
                selectTab(imageView, position5, isSelected, mainTabInfo4 != null ? mainTabInfo4.getProfile() : null);
            } else if (position == MainTab.COMMUNITY.getSortedIndex()) {
                Intrinsics.checkNotNull(imageView);
                int position6 = tab.getPosition();
                MainTabInfo mainTabInfo5 = this.mainTabBar;
                selectTab(imageView, position6, isSelected, mainTabInfo5 != null ? mainTabInfo5.getCommunity() : null);
                if (isSelected) {
                    MainTabInfo mainTabInfo6 = this.mainTabBar;
                    String activityImageUrl2 = (mainTabInfo6 == null || (community2 = mainTabInfo6.getCommunity()) == null) ? null : community2.getActivityImageUrl();
                    if (activityImageUrl2 != null && !StringsKt__StringsJVMKt.isBlank(activityImageUrl2)) {
                        if (!CommunityUtils.INSTANCE.isCommunityActivityClicked()) {
                            Intrinsics.checkNotNull(imageView2);
                            ViewExtensionsKt.visible(imageView2);
                            MainTabInfo mainTabInfo7 = this.mainTabBar;
                            if (mainTabInfo7 != null && (community = mainTabInfo7.getCommunity()) != null && (activityImageUrl = community.getActivityImageUrl()) != null) {
                                ImageViewExtensionsKt.load(imageView2, activityImageUrl, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                            }
                        } else {
                            Intrinsics.checkNotNull(imageView2);
                            ViewExtensionsKt.gone(imageView2);
                        }
                    } else {
                        CommunityUtils.INSTANCE.setCommunityActivityClicked(true);
                        Intrinsics.checkNotNull(imageView2);
                        ViewExtensionsKt.gone(imageView2);
                    }
                    Intrinsics.checkNotNull(textView);
                    ViewExtensionsKt.gone(textView);
                } else {
                    Intrinsics.checkNotNull(imageView2);
                    ViewExtensionsKt.gone(imageView2);
                    Intrinsics.checkNotNull(textView);
                    MainTabInfo mainTabInfo8 = this.mainTabBar;
                    unSelectCommunityShowTvBadge(textView, mainTabInfo8 != null ? mainTabInfo8.getCommunity() : null);
                }
            }
            if (tab.getPosition() == MainTab.FLOWER.getSortedIndex()) {
                MainTabInfo mainTabInfo9 = this.mainTabBar;
                if (mainTabInfo9 != null && (flower = mainTabInfo9.getFlower()) != null) {
                    tag = flower.getTag();
                }
                if (tag == null || StringsKt__StringsJVMKt.isBlank(tag)) {
                    Intrinsics.checkNotNull(textView);
                    ViewExtensionsKt.gone(textView);
                }
            }
            Log.d("MainTabLayout", "updateTabSelectByOnlineConfig: " + isSelected + ' ' + this.downward);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void selectTab(ImageView ivTab, int position, boolean isSelected, MainTabInfo.TabInfo tabInfo) throws Exception {
        MainTabInfo mainTabInfo;
        if (tabInfo == null) {
            return;
        }
        if (isSelected) {
            String highPrioritySelectUrl = tabInfo.getHighPrioritySelectUrl();
            if (highPrioritySelectUrl == null) {
                highPrioritySelectUrl = tabInfo.getSelectUrl();
            } else {
                if (!(!StringsKt__StringsJVMKt.isBlank(highPrioritySelectUrl))) {
                    highPrioritySelectUrl = null;
                }
                if (highPrioritySelectUrl == null) {
                }
            }
            FileUtils fileUtils = FileUtils.INSTANCE;
            String tab_base_path = MainTabManager.INSTANCE.getTAB_BASE_PATH();
            String strMd5 = MD5Util.md5(highPrioritySelectUrl);
            Intrinsics.checkNotNullExpressionValue(strMd5, "md5(...)");
            File fileFindFile = fileUtils.findFile(tab_base_path, strMd5);
            if (highPrioritySelectUrl != null && !StringsKt__StringsJVMKt.isBlank(highPrioritySelectUrl) && fileFindFile != null) {
                ImageViewExtensionsKt.loadTabResource$default(ivTab, 0, fileFindFile, 0, 0, 0, false, 0, null, false, 509, null);
                return;
            }
            if (position == MainTab.HOME.getSortedIndex()) {
                if (Intrinsics.areEqual(this.downward, Boolean.TRUE) && (mainTabInfo = this.mainTabBar) != null && mainTabInfo.isHomeUrlsEmpty()) {
                    ImageViewExtensionsKt.loadTabResource$default(ivTab, R.drawable.ic_home_back_top, null, 0, 0, 0, false, 0, null, false, 510, null);
                    return;
                } else {
                    ImageViewExtensionsKt.loadTabResource$default(ivTab, R.drawable.ic_select_home, null, 0, 0, 0, false, 0, null, false, 510, null);
                    return;
                }
            }
            if (position == MainTab.FLOWER.getSortedIndex()) {
                ImageViewExtensionsKt.loadTabResource$default(ivTab, R.drawable.ic_select_flower, null, 0, 0, 0, false, 0, null, false, 510, null);
                return;
            }
            if (position == MainTab.MALL.getSortedIndex()) {
                ImageViewExtensionsKt.loadTabResource$default(ivTab, R.drawable.ic_select_mall, null, 0, 0, 0, false, 0, null, false, 510, null);
                return;
            } else if (position == MainTab.PROFILE.getSortedIndex()) {
                ImageViewExtensionsKt.loadTabResource$default(ivTab, R.drawable.ic_select_profile, null, 0, 0, 0, false, 0, null, false, 510, null);
                return;
            } else {
                if (position == MainTab.COMMUNITY.getSortedIndex()) {
                    ImageViewExtensionsKt.loadTabResource$default(ivTab, R.drawable.ic_select_community, null, 0, 0, 0, false, 0, null, false, 510, null);
                    return;
                }
                return;
            }
        }
        FileUtils fileUtils2 = FileUtils.INSTANCE;
        String tab_base_path2 = MainTabManager.INSTANCE.getTAB_BASE_PATH();
        String strMd52 = MD5Util.md5(tabInfo.getUnselectUrl());
        Intrinsics.checkNotNullExpressionValue(strMd52, "md5(...)");
        File fileFindFile2 = fileUtils2.findFile(tab_base_path2, strMd52);
        String unselectUrl = tabInfo.getUnselectUrl();
        if (unselectUrl != null && !StringsKt__StringsJVMKt.isBlank(unselectUrl) && fileFindFile2 != null) {
            ImageViewExtensionsKt.load(ivTab, fileFindFile2, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            return;
        }
        if (position == MainTab.HOME.getSortedIndex()) {
            ImageViewExtensionsKt.load(ivTab, R.drawable.ic_unselect_home, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            return;
        }
        if (position == MainTab.FLOWER.getSortedIndex()) {
            ImageViewExtensionsKt.load(ivTab, R.drawable.ic_unselect_flower, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            return;
        }
        if (position == MainTab.MALL.getSortedIndex()) {
            ImageViewExtensionsKt.load(ivTab, R.drawable.ic_unselect_mall, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
        } else if (position == MainTab.PROFILE.getSortedIndex()) {
            ImageViewExtensionsKt.load(ivTab, R.drawable.ic_unselect_profile, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
        } else if (position == MainTab.COMMUNITY.getSortedIndex()) {
            ImageViewExtensionsKt.load(ivTab, R.drawable.ic_unselect_community, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
        }
    }

    public final void updateTabBySlide(boolean downward) throws Exception {
        View customView;
        MainTabInfo.TabInfo home;
        TabLayout.Tab tabAt = getTabAt(MainTab.HOME.getSortedIndex());
        if (tabAt == null) {
            return;
        }
        this.downward = Boolean.valueOf(downward);
        if (!tabAt.isSelected() || (customView = tabAt.getCustomView()) == null) {
            return;
        }
        ImageView imageView = (ImageView) customView.findViewById(R$id.iv_tab);
        if (downward) {
            MainTabInfo mainTabInfo = this.mainTabBar;
            if (mainTabInfo == null || mainTabInfo.isHomeUrlsEmpty()) {
                Intrinsics.checkNotNull(imageView);
                ImageViewExtensionsKt.loadTabResource$default(imageView, R.drawable.ic_home_back_top, null, 0, 0, 0, false, 0, null, false, 510, null);
                return;
            }
            return;
        }
        MainTabInfo mainTabInfo2 = this.mainTabBar;
        String selectUrl = (mainTabInfo2 == null || (home = mainTabInfo2.getHome()) == null) ? null : home.getSelectUrl();
        FileUtils fileUtils = FileUtils.INSTANCE;
        String tab_base_path = MainTabManager.INSTANCE.getTAB_BASE_PATH();
        String strMd5 = MD5Util.md5(selectUrl);
        Intrinsics.checkNotNullExpressionValue(strMd5, "md5(...)");
        File fileFindFile = fileUtils.findFile(tab_base_path, strMd5);
        if (selectUrl != null && !StringsKt__StringsJVMKt.isBlank(selectUrl) && fileFindFile != null) {
            Intrinsics.checkNotNull(imageView);
            ImageViewExtensionsKt.loadTabResource$default(imageView, 0, fileFindFile, 0, 0, 0, false, 0, null, false, 509, null);
        } else {
            Intrinsics.checkNotNull(imageView);
            ImageViewExtensionsKt.loadTabResource$default(imageView, R.drawable.ic_select_home, null, 0, 0, 0, false, 0, null, false, 510, null);
        }
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public void onTabSelected(@Nullable TabLayout.Tab tab) throws Exception {
        if (tab != null) {
            this.lastSelectedIndex = tab.getPosition();
            if (tabConfigExist(tab.getPosition())) {
                updateTabSelectByOnlineConfig(tab, true);
            } else {
                updateTabSelectStatus(tab, true);
            }
            if (this.openNewPage && tab.getPosition() == MainTab.MALL.getSortedIndex()) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                RouterExtensionsKt.openWebViewUrl(context, ConfigUtils.readStringConfig("mall_home_url", ""));
            } else {
                ViewPager2 viewPager2 = this.viewPager;
                if (viewPager2 != null) {
                    viewPager2.setCurrentItem(tab.getPosition(), false);
                }
            }
            LiveEventBus.send$default(LiveEventBus.INSTANCE, new TabChangeEvent(getTabSorted(tab.getPosition())), false, false, 6, null);
            InsertAdHandler.INSTANCE.setMainTabCurrentItem(tab.getPosition());
        }
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public void onTabUnselected(@Nullable TabLayout.Tab tab) throws Exception {
        if (tab != null) {
            this.unSelectTab = tab;
            if (tabConfigExist(tab.getPosition())) {
                updateTabSelectByOnlineConfig(tab, false);
            } else {
                updateTabSelectStatus(tab, false);
            }
        }
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public void onTabReselected(@Nullable TabLayout.Tab tab) {
        MainTabInfo.TabInfo community;
        MainTabInfo.TabInfo community2;
        if (tab != null && tab.getPosition() == MainTab.HOME.getSortedIndex()) {
            LiveEventBus.send$default(LiveEventBus.INSTANCE, new HomeTabClickEvent(), false, false, 6, null);
            return;
        }
        if (tab == null || tab.getPosition() != MainTab.COMMUNITY.getSortedIndex()) {
            return;
        }
        LiveEventBus liveEventBus = LiveEventBus.INSTANCE;
        MainTabInfo mainTabInfo = this.mainTabBar;
        String activityJumpUrl = null;
        String activityImageUrl = (mainTabInfo == null || (community2 = mainTabInfo.getCommunity()) == null) ? null : community2.getActivityImageUrl();
        MainTabInfo mainTabInfo2 = this.mainTabBar;
        if (mainTabInfo2 != null && (community = mainTabInfo2.getCommunity()) != null) {
            activityJumpUrl = community.getActivityJumpUrl();
        }
        LiveEventBus.send$default(liveEventBus, new CommunityTabClickEvent(activityImageUrl, activityJumpUrl), false, false, 4, null);
    }

    @Nullable
    public final Integer getTabSorted(int position) {
        if (position == MainTab.HOME.getSortedIndex()) {
            return Integer.valueOf(TabSorted.HOME.getSorted());
        }
        if (position == MainTab.MALL.getSortedIndex()) {
            return Integer.valueOf(TabSorted.MALL.getSorted());
        }
        if (position == MainTab.COMMUNITY.getSortedIndex()) {
            return Integer.valueOf(TabSorted.COMMUNITY.getSorted());
        }
        if (position == MainTab.FLOWER.getSortedIndex()) {
            return Integer.valueOf(TabSorted.FLOWER.getSorted());
        }
        if (position == MainTab.PROFILE.getSortedIndex()) {
            return Integer.valueOf(TabSorted.PROFILE.getSorted());
        }
        return null;
    }

    @Override // com.google.android.material.tabs.TabLayout
    public void selectTab(@Nullable final TabLayout.Tab tab) {
        Function2<? super Integer, ? super Function0<Unit>, Unit> function2 = this.tabRouter;
        if (function2 != null) {
            function2.mo86887invoke(tab != null ? Integer.valueOf(tab.getPosition()) : null, new Function0<Unit>() { // from class: com.tmall.campus.and.main.MainTabLayout.selectTab.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    MainTabLayout.super.selectTab(tab);
                }
            });
            obj = Unit.INSTANCE;
        }
        if (obj == null) {
            super.selectTab(tab);
        }
    }

    public final boolean tabConfigExist(int position) {
        if (position == MainTab.HOME.getSortedIndex()) {
            MainTabInfo mainTabInfo = this.mainTabBar;
            return (mainTabInfo != null ? mainTabInfo.getHome() : null) != null;
        }
        if (position == MainTab.MALL.getSortedIndex()) {
            MainTabInfo mainTabInfo2 = this.mainTabBar;
            return (mainTabInfo2 != null ? mainTabInfo2.getMall() : null) != null;
        }
        if (position == MainTab.FLOWER.getSortedIndex()) {
            MainTabInfo mainTabInfo3 = this.mainTabBar;
            return (mainTabInfo3 != null ? mainTabInfo3.getFlower() : null) != null;
        }
        if (position == MainTab.PROFILE.getSortedIndex()) {
            MainTabInfo mainTabInfo4 = this.mainTabBar;
            return (mainTabInfo4 != null ? mainTabInfo4.getProfile() : null) != null;
        }
        if (position != MainTab.COMMUNITY.getSortedIndex()) {
            return false;
        }
        MainTabInfo mainTabInfo5 = this.mainTabBar;
        return (mainTabInfo5 != null ? mainTabInfo5.getCommunity() : null) != null;
    }

    public final void unSelectCommunityShowTvBadge(TextView tvBadge, MainTabInfo.TabInfo tabInfo) {
        String tag = tabInfo != null ? tabInfo.getTag() : null;
        if (tag != null && !StringsKt__StringsJVMKt.isBlank(tag)) {
            ViewExtensionsKt.visible(tvBadge);
            tvBadge.setText(tabInfo != null ? tabInfo.getTag() : null);
        } else {
            Integer communityBadge = TabBadgeManager.INSTANCE.getCommunityBadge();
            if (communityBadge != null) {
                updateBadge$default(this, tvBadge, communityBadge.intValue(), null, 4, null);
            }
        }
    }

    public final void updateCommunityTab() {
        View customView;
        if (CommunityUtils.INSTANCE.isCommunityActivityClicked()) {
            TabLayout.Tab tabAt = getTabAt(2);
            ImageView imageView = (tabAt == null || (customView = tabAt.getCustomView()) == null) ? null : (ImageView) customView.findViewById(R$id.iv_tab_mark);
            if (imageView != null) {
                ViewExtensionsKt.gone(imageView);
            }
        }
    }

    private final void setTabIndicatorClipChildren(TabLayout tabLayout) {
        try {
            Field declaredField = TabLayout.class.getDeclaredField("slidingTabIndicator");
            Intrinsics.checkNotNullExpressionValue(declaredField, "getDeclaredField(...)");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(tabLayout);
            LinearLayout linearLayout = obj instanceof LinearLayout ? (LinearLayout) obj : null;
            if (linearLayout == null) {
                return;
            }
            linearLayout.setClipChildren(false);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (NoSuchFieldException e2) {
            e2.printStackTrace();
        }
    }
}
