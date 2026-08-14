package com.tmall.campus.community.community.p1487ui;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.didi.drouter.annotation.Router;
import com.google.android.material.tabs.TabLayout;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.R$string;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.p1499ui.widget.SimpleTabLayout;
import com.tmall.campus.utils.TextUtil;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: FollowFansActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Router(path = "/community/followFans")
@Metadata(m86442d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 .2\u00020\u0001:\u0002./B\u0007¢\u0006\u0004\b-\u0010\u0004J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0004J\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0013\u001a\u00060\u0012R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001f\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010$\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u0017\u001a\u0004\b\"\u0010#R\"\u0010%\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0007\"\u0004\b(\u0010)R\u0016\u0010*\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010&R\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010+R\u0014\u0010,\u001a\u00020\u00058\u0002X\u0082D¢\u0006\u0006\n\u0004\b,\u0010&¨\u00060"}, m86443d2 = {"Lcom/tmall/campus/community/community/ui/FollowFansActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "", "setUpTabLayout", "()V", "", "getLayoutId", "()I", WeexContainerFragment.KEY_INIT_DATA, "initView", "", "getTrackPageName", "()Ljava/lang/Void;", "", "type", MUSMonitor.MODULE_MEASURE_KEY_COUNT, "updateCount", "(Ljava/lang/String;Ljava/lang/Integer;)V", "Lcom/tmall/campus/community/community/ui/FollowFansActivity$FragmentAdapter;", "fragmentAdapter", "Lcom/tmall/campus/community/community/ui/FollowFansActivity$FragmentAdapter;", "Lcom/tmall/campus/ui/widget/SimpleTabLayout;", "tab$delegate", "Lkotlin/Lazy;", "getTab", "()Lcom/tmall/campus/ui/widget/SimpleTabLayout;", "tab", "Landroidx/viewpager2/widget/ViewPager2;", "vp$delegate", "getVp", "()Landroidx/viewpager2/widget/ViewPager2;", "vp", "Landroid/widget/ImageView;", "ivBack$delegate", "getIvBack", "()Landroid/widget/ImageView;", "ivBack", "followerCount", "I", "getFollowerCount", "setFollowerCount", "(I)V", "fansCount", "Ljava/lang/String;", "tabCount", "<init>", "Companion", "FragmentAdapter", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class FollowFansActivity extends BaseActivity {
    public int fansCount;
    public int followerCount;

    @NotNull
    public final FragmentAdapter fragmentAdapter;

    /* JADX INFO: renamed from: ivBack$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy ivBack;

    /* JADX INFO: renamed from: tab$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy tab;
    public final int tabCount;

    @NotNull
    public String type;

    /* JADX INFO: renamed from: vp$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy vp;

    @Nullable
    /* JADX INFO: renamed from: getTrackPageName, reason: collision with other method in class */
    public Void m87256getTrackPageName() {
        return null;
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    public /* bridge */ /* synthetic */ String getTrackPageName() {
        return (String) m87256getTrackPageName();
    }

    public FollowFansActivity() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "getLifecycle(...)");
        this.fragmentAdapter = new FragmentAdapter(this, supportFragmentManager, lifecycle);
        this.tab = LazyKt__LazyJVMKt.lazy(new Function0<SimpleTabLayout>() { // from class: com.tmall.campus.community.community.ui.FollowFansActivity$tab$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final SimpleTabLayout invoke() {
                View viewFindViewById = this.this$0.findViewById(R$id.tab);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                return (SimpleTabLayout) viewFindViewById;
            }
        });
        this.vp = LazyKt__LazyJVMKt.lazy(new Function0<ViewPager2>() { // from class: com.tmall.campus.community.community.ui.FollowFansActivity$vp$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewPager2 invoke() {
                View viewFindViewById = this.this$0.findViewById(R$id.f71462vp);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                return (ViewPager2) viewFindViewById;
            }
        });
        this.ivBack = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.community.community.ui.FollowFansActivity$ivBack$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ImageView invoke() {
                View viewFindViewById = this.this$0.findViewById(R$id.iv_back);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                return (ImageView) viewFindViewById;
            }
        });
        this.type = "FOLLOW";
        this.tabCount = 2;
    }

    private final SimpleTabLayout getTab() {
        return (SimpleTabLayout) this.tab.getValue();
    }

    private final ViewPager2 getVp() {
        return (ViewPager2) this.vp.getValue();
    }

    public final ImageView getIvBack() {
        return (ImageView) this.ivBack.getValue();
    }

    public final int getFollowerCount() {
        return this.followerCount;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_followers_and_fans;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initData() {
        this.followerCount = getIntent().getIntExtra("FOLLOW", 0);
        this.fansCount = getIntent().getIntExtra("FANS", 0);
        String stringExtra = getIntent().getStringExtra("type");
        this.type = stringExtra != null ? stringExtra : "FOLLOW";
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        setUpTabLayout();
        ViewExtensionsKt.setOnThrottleClickListener(getIvBack(), new Function0<Unit>() { // from class: com.tmall.campus.community.community.ui.FollowFansActivity.initView.1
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
                FollowFansActivity.this.finish();
            }
        });
    }

    private final void setUpTabLayout() {
        StringBuilder sb = new StringBuilder();
        sb.append(getString(R$string.follow));
        sb.append(' ');
        TextUtil textUtil = TextUtil.INSTANCE;
        sb.append(textUtil.formatFansCount(this.followerCount));
        getTab().setTabContentList(CollectionsKt__CollectionsKt.arrayListOf(sb.toString(), getString(R$string.fans) + ' ' + textUtil.formatFansCount(this.fansCount)));
        getVp().setAdapter(this.fragmentAdapter);
        getVp().setOffscreenPageLimit(this.tabCount);
        getTab().setUpWithViewPager2(getVp());
        getVp().setCurrentItem(!Intrinsics.areEqual(this.type, "FOLLOW") ? 1 : 0, false);
        getTab().addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: com.tmall.campus.community.community.ui.FollowFansActivity.setUpTabLayout.1
            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabReselected(@NotNull TabLayout.Tab tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabUnselected(@NotNull TabLayout.Tab tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabSelected(@NotNull TabLayout.Tab tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                View customView = tab.getCustomView();
                if (customView != null) {
                    ViewParent parent = customView.getParent();
                    ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    ViewGroup.LayoutParams layoutParams = viewGroup != null ? viewGroup.getLayoutParams() : null;
                    if (layoutParams != null && layoutParams.height == -1 && layoutParams.width == -2) {
                        return;
                    }
                    if (layoutParams != null) {
                        layoutParams.height = -1;
                    }
                    if (layoutParams != null) {
                        layoutParams.width = -2;
                    }
                    if (viewGroup == null) {
                        return;
                    }
                    viewGroup.setLayoutParams(layoutParams);
                }
            }
        });
    }

    public final void updateCount(@NotNull String type, @Nullable Integer count) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(type, "FOLLOW")) {
            this.followerCount = count != null ? count.intValue() : 0;
            getTab().updateTabContent(0, getString(R$string.follow) + ' ' + TextUtil.INSTANCE.formatFansCount(this.followerCount));
            return;
        }
        this.fansCount = count != null ? count.intValue() : 0;
        getTab().updateTabContent(1, getString(R$string.fans) + ' ' + TextUtil.INSTANCE.formatFansCount(this.fansCount));
    }

    /* JADX INFO: compiled from: FollowFansActivity.kt */
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/community/community/ui/FollowFansActivity$FragmentAdapter;", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "lifeCycle", "Landroidx/lifecycle/Lifecycle;", "(Lcom/tmall/campus/community/community/ui/FollowFansActivity;Landroidx/fragment/app/FragmentManager;Landroidx/lifecycle/Lifecycle;)V", "createFragment", "Lcom/tmall/campus/community/community/ui/FollowFansFragment;", "position", "", "getItemCount", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class FragmentAdapter extends FragmentStateAdapter {
        public final /* synthetic */ FollowFansActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FragmentAdapter(@NotNull FollowFansActivity followFansActivity, @NotNull FragmentManager fragmentManager, Lifecycle lifeCycle) {
            super(fragmentManager, lifeCycle);
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            Intrinsics.checkNotNullParameter(lifeCycle, "lifeCycle");
            this.this$0 = followFansActivity;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.this$0.tabCount;
        }

        @Override // androidx.viewpager2.adapter.FragmentStateAdapter
        @NotNull
        public FollowFansFragment createFragment(int position) {
            if (position == 0) {
                return FollowFansFragment.INSTANCE.newInstance("FOLLOW");
            }
            return FollowFansFragment.INSTANCE.newInstance("FANS");
        }
    }
}
