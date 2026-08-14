package com.tmall.campus.and.share.user;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.didi.drouter.api.DRouter;
import com.google.android.material.tabs.TabLayout;
import com.taobao.android.abilitykit.ability.pop.render.IAKPopRender;
import com.tmall.campus.and.share.R$id;
import com.tmall.campus.and.share.R$layout;
import com.tmall.campus.and.share.R$string;
import com.tmall.campus.and.share.user.api.ShareUser;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.SimpleTabLayout;
import com.tmall.campus.p1499ui.widget.dialog.IMessageProvider;
import com.tmall.campus.route.share.ShareData;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ShareUserListActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\u0018\u0000 02\u00020\u0001:\u000201B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010#\u001a\u00020\nH\u0016J\n\u0010$\u001a\u0004\u0018\u00010%H\u0016J\b\u0010&\u001a\u00020'H\u0016J\u001e\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020\f2\u0006\u0010*\u001a\u00020\u00072\u0006\u0010+\u001a\u00020\nJ\u0016\u0010,\u001a\u00020'2\u0006\u0010-\u001a\u00020\b2\u0006\u0010*\u001a\u00020\u0007J\b\u0010.\u001a\u00020'H\u0002J\b\u0010/\u001a\u00020'H\u0002R\u0012\u0010\u0003\u001a\u00060\u0004R\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\r\u001a\u0004\u0018\u00010\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0018\u001a\u00020\nX\u0082D¢\u0006\u0002\n\u0000R\u001b\u0010\u0019\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0012\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\u001e\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u0012\u001a\u0004\b \u0010!¨\u00062"}, m86443d2 = {"Lcom/tmall/campus/and/share/user/ShareUserListActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "()V", "fragmentAdapter", "Lcom/tmall/campus/and/share/user/ShareUserListActivity$FragmentAdapter;", "fragments", "", "", "Lcom/tmall/campus/and/share/user/UserListFragment;", "globalSelectedPosition", "", "globalSelectedUser", "Lcom/tmall/campus/and/share/user/api/ShareUser;", "messageProvider", "Lcom/tmall/campus/ui/widget/dialog/IMessageProvider;", "getMessageProvider", "()Lcom/tmall/campus/ui/widget/dialog/IMessageProvider;", "messageProvider$delegate", "Lkotlin/Lazy;", "tab", "Lcom/tmall/campus/ui/widget/SimpleTabLayout;", "getTab", "()Lcom/tmall/campus/ui/widget/SimpleTabLayout;", "tab$delegate", "tabCount", "tvConfirm", "Landroid/widget/TextView;", "getTvConfirm", "()Landroid/widget/TextView;", "tvConfirm$delegate", "vp", "Landroidx/viewpager2/widget/ViewPager2;", "getVp", "()Landroidx/viewpager2/widget/ViewPager2;", "vp$delegate", "getLayoutId", "getTrackPageName", "", "initView", "", "onGlobalUserSelected", "user", "type", "position", "registerFragment", IAKPopRender.RenderType.FRAGMENT, "setUpConfirmButton", "setUpTabLayout", "Companion", "FragmentAdapter", "campus_share_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nShareUserListActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareUserListActivity.kt\ncom/tmall/campus/and/share/user/ShareUserListActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,161:1\n1855#2,2:162\n*S KotlinDebug\n*F\n+ 1 ShareUserListActivity.kt\ncom/tmall/campus/and/share/user/ShareUserListActivity\n*L\n131#1:162,2\n*E\n"})
public final class ShareUserListActivity extends BaseActivity {

    @NotNull
    public final FragmentAdapter fragmentAdapter;

    @NotNull
    public final Map<String, UserListFragment> fragments;
    public int globalSelectedPosition;

    @Nullable
    public ShareUser globalSelectedUser;

    /* JADX INFO: renamed from: messageProvider$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy messageProvider;

    /* JADX INFO: renamed from: tab$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy tab;
    public final int tabCount;

    /* JADX INFO: renamed from: tvConfirm$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvConfirm;

    /* JADX INFO: renamed from: vp$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy vp;

    @Nullable
    /* JADX INFO: renamed from: getTrackPageName, reason: collision with other method in class */
    public Void m87193getTrackPageName() {
        return null;
    }

    public ShareUserListActivity() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "getLifecycle(...)");
        this.fragmentAdapter = new FragmentAdapter(this, supportFragmentManager, lifecycle);
        this.tab = LazyKt__LazyJVMKt.lazy(new Function0<SimpleTabLayout>() { // from class: com.tmall.campus.and.share.user.ShareUserListActivity$tab$2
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
        this.vp = LazyKt__LazyJVMKt.lazy(new Function0<ViewPager2>() { // from class: com.tmall.campus.and.share.user.ShareUserListActivity$vp$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewPager2 invoke() {
                View viewFindViewById = this.this$0.findViewById(R$id.f71443vp);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                return (ViewPager2) viewFindViewById;
            }
        });
        this.tvConfirm = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.and.share.user.ShareUserListActivity$tvConfirm$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final TextView invoke() {
                View viewFindViewById = this.this$0.findViewById(R$id.tv_confirm);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                return (TextView) viewFindViewById;
            }
        });
        this.messageProvider = LazyKt__LazyJVMKt.lazy(new Function0<IMessageProvider>() { // from class: com.tmall.campus.and.share.user.ShareUserListActivity$messageProvider$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final IMessageProvider invoke() {
                return (IMessageProvider) DRouter.build(IMessageProvider.class).getService(new Object[0]);
            }
        });
        this.tabCount = 3;
        this.globalSelectedPosition = -1;
        this.fragments = new LinkedHashMap();
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    public /* bridge */ /* synthetic */ String getTrackPageName() {
        return (String) m87193getTrackPageName();
    }

    public final SimpleTabLayout getTab() {
        return (SimpleTabLayout) this.tab.getValue();
    }

    public final ViewPager2 getVp() {
        return (ViewPager2) this.vp.getValue();
    }

    public final TextView getTvConfirm() {
        return (TextView) this.tvConfirm.getValue();
    }

    public final IMessageProvider getMessageProvider() {
        return (IMessageProvider) this.messageProvider.getValue();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_share_user_list;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        setUpTabLayout();
        setUpConfirmButton();
    }

    private final void setUpTabLayout() {
        getTab().setTabContentList(CollectionsKt__CollectionsKt.arrayListOf(Resource.getString(R$string.contact_recent), Resource.getString(R$string.followed_user), Resource.getString(R$string.my_fans)));
        getVp().setAdapter(this.fragmentAdapter);
        getVp().setOffscreenPageLimit(this.tabCount);
        getTab().setUpWithViewPager2(getVp());
        getTab().addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: com.tmall.campus.and.share.user.ShareUserListActivity.setUpTabLayout.1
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

    public final void setUpConfirmButton() {
        ViewExtensionsKt.setOnThrottleClickListener(getTvConfirm(), new Function0<Unit>() { // from class: com.tmall.campus.and.share.user.ShareUserListActivity.setUpConfirmButton.1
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
                Logger.viewClick$default(Logger.INSTANCE, "Page_Share", BlockEnum.SHARE_MORE_CONFIRM.getBlock(), null, 4, null);
                ShareUser shareUser = ShareUserListActivity.this.globalSelectedUser;
                if (shareUser != null) {
                    ShareUserListActivity shareUserListActivity = ShareUserListActivity.this;
                    Serializable serializableExtra = shareUserListActivity.getIntent().getSerializableExtra("share_data");
                    ShareData shareData = serializableExtra instanceof ShareData ? (ShareData) serializableExtra : null;
                    if (shareData == null) {
                        return;
                    }
                    CoroutineExtensionsKt.launch$default((AppCompatActivity) shareUserListActivity, (CoroutineContext) null, (CoroutineStart) null, (Function2) new ShareUserListActivity$setUpConfirmButton$1$1$1(shareUser, shareData, shareUserListActivity, null), 3, (Object) null);
                }
            }
        });
    }

    public final void registerFragment(@NotNull UserListFragment fragment, @NotNull String type) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(type, "type");
        this.fragments.put(type, fragment);
    }

    public final void onGlobalUserSelected(@NotNull ShareUser user, @NotNull String type, int position) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(type, "type");
        this.globalSelectedUser = user;
        this.globalSelectedPosition = position;
        for (UserListFragment userListFragment : this.fragments.values()) {
            if (!Intrinsics.areEqual(userListFragment, this.fragments.get(type))) {
                userListFragment.clearSelection();
            }
        }
    }

    /* JADX INFO: compiled from: ShareUserListActivity.kt */
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/and/share/user/ShareUserListActivity$FragmentAdapter;", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "lifeCycle", "Landroidx/lifecycle/Lifecycle;", "(Lcom/tmall/campus/and/share/user/ShareUserListActivity;Landroidx/fragment/app/FragmentManager;Landroidx/lifecycle/Lifecycle;)V", "createFragment", "Lcom/tmall/campus/and/share/user/UserListFragment;", "position", "", "getItemCount", "campus_share_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class FragmentAdapter extends FragmentStateAdapter {
        public final /* synthetic */ ShareUserListActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FragmentAdapter(@NotNull ShareUserListActivity shareUserListActivity, @NotNull FragmentManager fragmentManager, Lifecycle lifeCycle) {
            super(fragmentManager, lifeCycle);
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            Intrinsics.checkNotNullParameter(lifeCycle, "lifeCycle");
            this.this$0 = shareUserListActivity;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.this$0.tabCount;
        }

        @Override // androidx.viewpager2.adapter.FragmentStateAdapter
        @NotNull
        public UserListFragment createFragment(int position) {
            if (position == 0) {
                return UserListFragment.INSTANCE.newInstance("RECENT");
            }
            if (position == 1) {
                return UserListFragment.INSTANCE.newInstance("FOLLOW");
            }
            return UserListFragment.INSTANCE.newInstance("FANS");
        }
    }
}
