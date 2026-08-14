package com.tmall.campus.community.community.p1487ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager2.widget.ViewPager2;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.didi.drouter.api.DRouter;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.community.CommunityUtils;
import com.tmall.campus.community.PostDetailUtils;
import com.tmall.campus.community.PostUtils;
import com.tmall.campus.community.R$drawable;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.community.adapter.CommunityFragmentAdapter;
import com.tmall.campus.community.community.adapter.CommunityTaskHelper;
import com.tmall.campus.community.community.bean.CommunityTabResourceCode;
import com.tmall.campus.community.community.bean.CommunityTabSelectEvent;
import com.tmall.campus.community.community.bean.RefreshInnerEvent;
import com.tmall.campus.community.community.bean.RefreshOuterEvent;
import com.tmall.campus.community.community.widget.CommunityHomeTabLayout;
import com.tmall.campus.community.post.p1489ui.PublishChoiceDialog;
import com.tmall.campus.community.topic.detail.TopicDetailTabFragment;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.messager.Messager;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseFragment;
import com.tmall.campus.p1499ui.bean.CommunityTabClickEvent;
import com.tmall.campus.p1499ui.enums.AuthStatus;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.GlideCircleBorderTransform;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.route.INavigator;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.user.biz.CertificationResult;
import com.tmall.campus.user.biz.UserInfo;
import com.tmall.campus.utils.StatusBarUtil;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.campus.utils.extensions.ViewPager2ExtensionsKt;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CommunityFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 B2\u00020\u0001:\u0001BB\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 H\u0002J\b\u0010#\u001a\u00020$H\u0016J\b\u0010%\u001a\u00020&H\u0016J\b\u0010'\u001a\u00020(H\u0002J\u0010\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020\u0004H\u0016J\b\u0010+\u001a\u00020\nH\u0016J\u0018\u0010,\u001a\u00020(2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020&H\u0002J\b\u00100\u001a\u00020(H\u0016J\u0016\u00101\u001a\u00020(2\u0006\u00102\u001a\u00020\nH\u0096@¢\u0006\u0002\u00103J\b\u00104\u001a\u00020(H\u0002J\u0010\u00105\u001a\u00020(2\u0006\u0010-\u001a\u00020.H\u0002J\b\u00106\u001a\u00020(H\u0002J\u0016\u00107\u001a\u00020(2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 H\u0002J\b\u00108\u001a\u00020(H\u0002J\u0010\u00109\u001a\u00020(2\u0006\u0010:\u001a\u00020;H\u0002J\b\u0010<\u001a\u00020(H\u0002J\b\u0010=\u001a\u00020(H\u0002J\b\u0010>\u001a\u00020(H\u0002J\u0016\u0010?\u001a\u00020(2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 H\u0002J\u0010\u0010@\u001a\u00020(2\u0006\u0010A\u001a\u00020!H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0017\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001aR\u000e\u0010\u001d\u001a\u00020\u001eX\u0082.¢\u0006\u0002\n\u0000¨\u0006C"}, m86443d2 = {"Lcom/tmall/campus/community/community/ui/CommunityFragment;", "Lcom/tmall/campus/ui/base/BaseFragment;", "()V", "chatContainer", "Landroid/view/View;", "flLogin", "Landroid/widget/FrameLayout;", "fragmentAdapter", "Lcom/tmall/campus/community/community/adapter/CommunityFragmentAdapter;", "isFirstResumed", "", "isRefreshing", "ivBgTop", "Landroid/widget/ImageView;", "ivCommunityTitle", "ivProfile", "refreshJob", "Lkotlinx/coroutines/Job;", "tabCommunity", "Lcom/tmall/campus/community/community/widget/CommunityHomeTabLayout;", "unreadMessageCountTv", "Landroid/widget/TextView;", "viewBgTop", "viewModel", "Lcom/tmall/campus/community/community/ui/CommunityViewModel;", "getViewModel", "()Lcom/tmall/campus/community/community/ui/CommunityViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "vpCommunity", "Landroidx/viewpager2/widget/ViewPager2;", "filterInvalidTabs", "", "Lcom/tmall/campus/community/community/bean/CommunityTabResourceCode$CommunityTabInfo;", "tabs", "getFragmentLayoutId", "", "getPageName", "", "initTabAndViewPager", "", "initView", "contentView", "isSupportMultiPageEvent", "navigate", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "uriStr", "onResume", "refresh", "force", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "registerEventListeners", "registerListeners", "registerPageDataChange", "registerTabSelectEvent", "registerUnReadMessageCount", "showPublishChoice", "activity", "Landroidx/fragment/app/FragmentActivity;", "showStudentAuth", "showSwitchTabGuide", "updateLoginStatus", "updateTabUI", "updateTopBgUI", "tabInfo", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nCommunityFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommunityFragment.kt\ncom/tmall/campus/community/community/ui/CommunityFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,338:1\n1#2:339\n819#3:340\n847#3,2:341\n1549#3:343\n1620#3,3:344\n*S KotlinDebug\n*F\n+ 1 CommunityFragment.kt\ncom/tmall/campus/community/community/ui/CommunityFragment\n*L\n263#1:340\n263#1:341,2\n106#1:343\n106#1:344,3\n*E\n"})
public final class CommunityFragment extends BaseFragment {
    public View chatContainer;
    public FrameLayout flLogin;
    public CommunityFragmentAdapter fragmentAdapter;
    public boolean isFirstResumed;
    public boolean isRefreshing;
    public ImageView ivBgTop;
    public ImageView ivCommunityTitle;
    public ImageView ivProfile;

    @Nullable
    public Job refreshJob;
    public CommunityHomeTabLayout tabCommunity;
    public TextView unreadMessageCountTv;
    public View viewBgTop;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel = LazyKt__LazyJVMKt.lazy(new Function0<CommunityViewModel>() { // from class: com.tmall.campus.community.community.ui.CommunityFragment$viewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final CommunityViewModel invoke() {
            return (CommunityViewModel) new ViewModelProvider(this.this$0).get(CommunityViewModel.class);
        }
    });
    public ViewPager2 vpCommunity;

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public boolean isSupportMultiPageEvent() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CommunityViewModel getViewModel() {
        return (CommunityViewModel) this.viewModel.getValue();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public int getFragmentLayoutId() {
        return R$layout.fragment_community;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void initView(@NotNull View contentView) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        View viewFindViewById = contentView.findViewById(R$id.tab_community);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tabCommunity = (CommunityHomeTabLayout) viewFindViewById;
        View viewFindViewById2 = contentView.findViewById(R$id.vp_community);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.vpCommunity = (ViewPager2) viewFindViewById2;
        View viewFindViewById3 = contentView.findViewById(R$id.fl_login);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.flLogin = (FrameLayout) viewFindViewById3;
        View viewFindViewById4 = contentView.findViewById(R$id.iv_profile);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.ivProfile = (ImageView) viewFindViewById4;
        View viewFindViewById5 = contentView.findViewById(R$id.fl_chat);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.chatContainer = viewFindViewById5;
        View viewFindViewById6 = contentView.findViewById(R$id.iv_bg_top);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.ivBgTop = (ImageView) viewFindViewById6;
        View viewFindViewById7 = contentView.findViewById(R$id.view_bg);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.viewBgTop = viewFindViewById7;
        View viewFindViewById8 = contentView.findViewById(R$id.iv_find_partner_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.ivCommunityTitle = (ImageView) viewFindViewById8;
        View viewFindViewById9 = contentView.findViewById(R$id.unread_message_count_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.unreadMessageCountTv = (TextView) viewFindViewById9;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            StatusBarUtil statusBarUtil = StatusBarUtil.INSTANCE;
            Intrinsics.checkNotNull(activity);
            statusBarUtil.setStatusBarDarkTheme(activity, true);
        }
        initTabAndViewPager();
        Context context = contentView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        registerListeners(context);
        registerEventListeners();
        registerPageDataChange();
        registerUnReadMessageCount();
    }

    public final void registerTabSelectEvent(final List<CommunityTabResourceCode.CommunityTabInfo> tabs) {
        LiveEventBus.Bus.observe$default(LiveEventBus.INSTANCE.m78653on(CommunityTabSelectEvent.class), this, null, true, new Observer() { // from class: com.tmall.campus.community.community.ui.CommunityFragment$$ExternalSyntheticLambda4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CommunityFragment.registerTabSelectEvent$lambda$3(this.f$0, tabs, (CommunityTabSelectEvent) obj);
            }
        }, 2, null);
    }

    public static final void registerTabSelectEvent$lambda$3(CommunityFragment this$0, List tabs, CommunityTabSelectEvent communityTabSelectEvent) {
        Integer targetIndex;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(tabs, "$tabs");
        CommunityHomeTabLayout communityHomeTabLayout = this$0.tabCommunity;
        if (communityHomeTabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabCommunity");
            communityHomeTabLayout = null;
        }
        if (communityHomeTabLayout.getTabCount() <= 0) {
            return;
        }
        String targetTabName = communityTabSelectEvent.getTargetTabName();
        if (targetTabName != null && !StringsKt__StringsJVMKt.isBlank(targetTabName)) {
            List list = tabs;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((CommunityTabResourceCode.CommunityTabInfo) it.next()).getTabName());
            }
            targetIndex = Integer.valueOf(arrayList.indexOf(communityTabSelectEvent.getTargetTabName()));
        } else {
            Integer targetIndex2 = communityTabSelectEvent.getTargetIndex();
            if (targetIndex2 != null && targetIndex2.intValue() < 0) {
                return;
            }
            Integer targetIndex3 = communityTabSelectEvent.getTargetIndex();
            int iIntValue = targetIndex3 != null ? targetIndex3.intValue() : 0;
            CommunityHomeTabLayout communityHomeTabLayout2 = this$0.tabCommunity;
            if (communityHomeTabLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabCommunity");
                communityHomeTabLayout2 = null;
            }
            targetIndex = iIntValue > communityHomeTabLayout2.getTabCount() ? 0 : communityTabSelectEvent.getTargetIndex();
        }
        if (targetIndex == null || targetIndex.intValue() < 0) {
            return;
        }
        CommunityHomeTabLayout communityHomeTabLayout3 = this$0.tabCommunity;
        if (communityHomeTabLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabCommunity");
            communityHomeTabLayout3 = null;
        }
        CommunityHomeTabLayout communityHomeTabLayout4 = this$0.tabCommunity;
        if (communityHomeTabLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabCommunity");
            communityHomeTabLayout4 = null;
        }
        communityHomeTabLayout3.selectTab(communityHomeTabLayout4.getTabAt(targetIndex.intValue()));
        ViewPager2 viewPager2 = this$0.vpCommunity;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vpCommunity");
            viewPager2 = null;
        }
        FragmentManager childFragmentManager = this$0.getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        Fragment currentFragment = ViewPager2ExtensionsKt.getCurrentFragment(viewPager2, childFragmentManager);
        if (currentFragment == null) {
            CommunityTaskHelper communityTaskHelper = CommunityTaskHelper.INSTANCE;
            communityTaskHelper.setTargetIndex(targetIndex.intValue());
            communityTaskHelper.setBrowseTaskId(communityTabSelectEvent.getBrowseTaskId());
            communityTaskHelper.setBrowseTaskTime(communityTabSelectEvent.getBrowseTime());
            return;
        }
        BaseFragment baseFragment = currentFragment instanceof BaseFragment ? (BaseFragment) currentFragment : null;
        if (baseFragment != null) {
            baseFragment.onBrowseTaskStart(communityTabSelectEvent.getBrowseTaskId(), communityTabSelectEvent.getBrowseTime());
        }
    }

    public final void initTabAndViewPager() {
        CommunityHomeTabLayout communityHomeTabLayout = this.tabCommunity;
        CommunityFragmentAdapter communityFragmentAdapter = null;
        if (communityHomeTabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabCommunity");
            communityHomeTabLayout = null;
        }
        communityHomeTabLayout.setOnTabSelectedListener(new Function2<Integer, CommunityTabResourceCode.CommunityTabInfo, Unit>() { // from class: com.tmall.campus.community.community.ui.CommunityFragment.initTabAndViewPager.1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo86887invoke(Integer num, CommunityTabResourceCode.CommunityTabInfo communityTabInfo) {
                invoke(num.intValue(), communityTabInfo);
                return Unit.INSTANCE;
            }

            public final void invoke(int i, @NotNull CommunityTabResourceCode.CommunityTabInfo tabInfo) {
                Intrinsics.checkNotNullParameter(tabInfo, "tabInfo");
                CommunityUtils communityUtils = CommunityUtils.INSTANCE;
                communityUtils.setCurTabIndex(i);
                communityUtils.setCurTabInfo(tabInfo);
                CommunityFragment.this.updateTopBgUI(tabInfo);
            }
        });
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "getLifecycle(...)");
        this.fragmentAdapter = new CommunityFragmentAdapter(childFragmentManager, lifecycle);
        ViewPager2 viewPager2 = this.vpCommunity;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vpCommunity");
            viewPager2 = null;
        }
        CommunityFragmentAdapter communityFragmentAdapter2 = this.fragmentAdapter;
        if (communityFragmentAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentAdapter");
        } else {
            communityFragmentAdapter = communityFragmentAdapter2;
        }
        viewPager2.setAdapter(communityFragmentAdapter);
    }

    public final void showSwitchTabGuide() {
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag("switch_tab_guide");
        if (CommunityUtils.INSTANCE.hasAlreadyShowTabGuide() || !isResumed()) {
            return;
        }
        if (fragmentFindFragmentByTag == null || !fragmentFindFragmentByTag.isResumed()) {
            SwitchTabGuideDialog switchTabGuideDialog = new SwitchTabGuideDialog();
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            switchTabGuideDialog.show(childFragmentManager, "switch_tab_guide");
        }
    }

    public final void updateTopBgUI(CommunityTabResourceCode.CommunityTabInfo tabInfo) {
        ImageView imageView;
        CommunityTabResourceCode.CommunityTabInfo.TopUiParams topUIParams = tabInfo.getTopUIParams();
        ImageView imageView2 = null;
        if (topUIParams != null) {
            String backGroundUrl = topUIParams.getBackGroundUrl();
            if (backGroundUrl != null && !StringsKt__StringsJVMKt.isBlank(backGroundUrl)) {
                ImageView imageView3 = this.ivBgTop;
                if (imageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivBgTop");
                    imageView3 = null;
                }
                ViewExtensionsKt.visible(imageView3);
                View view = this.viewBgTop;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBgTop");
                    view = null;
                }
                ViewExtensionsKt.gone(view);
                ImageView imageView4 = this.ivBgTop;
                if (imageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivBgTop");
                    imageView = null;
                } else {
                    imageView = imageView4;
                }
                ImageViewExtensionsKt.load(imageView, topUIParams.getBackGroundUrl(), (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            } else {
                String backGroundColor = topUIParams.getBackGroundColor();
                if (backGroundColor != null && !StringsKt__StringsJVMKt.isBlank(backGroundColor)) {
                    ImageView imageView5 = this.ivBgTop;
                    if (imageView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("ivBgTop");
                        imageView5 = null;
                    }
                    ViewExtensionsKt.gone(imageView5);
                    View view2 = this.viewBgTop;
                    if (view2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewBgTop");
                        view2 = null;
                    }
                    ViewExtensionsKt.visible(view2);
                    View view3 = this.viewBgTop;
                    if (view3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewBgTop");
                        view3 = null;
                    }
                    view3.setBackgroundColor(Resource.safeParseColor$default(Resource.INSTANCE, topUIParams.getBackGroundColor(), 0, 2, null));
                } else {
                    ImageView imageView6 = this.ivBgTop;
                    if (imageView6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("ivBgTop");
                        imageView6 = null;
                    }
                    ViewExtensionsKt.visible(imageView6);
                    View view4 = this.viewBgTop;
                    if (view4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewBgTop");
                        view4 = null;
                    }
                    ViewExtensionsKt.gone(view4);
                    Integer backGroundResourceId = topUIParams.getBackGroundResourceId();
                    if (backGroundResourceId != null) {
                        int iIntValue = backGroundResourceId.intValue();
                        ImageView imageView7 = this.ivBgTop;
                        if (imageView7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("ivBgTop");
                            imageView7 = null;
                        }
                        imageView7.setImageResource(iIntValue);
                    }
                }
            }
        }
        ImageView imageView8 = this.ivCommunityTitle;
        if (imageView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivCommunityTitle");
        } else {
            imageView2 = imageView8;
        }
        imageView2.setImageResource(!Intrinsics.areEqual(tabInfo.getWhiteMode(), Boolean.TRUE) ? R$drawable.ic_community_title_dark : R$drawable.ic_community_title_white);
    }

    public final void registerListeners(final Context context) {
        View view = this.chatContainer;
        ImageView imageView = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatContainer");
            view = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(view, new Function0<Unit>() { // from class: com.tmall.campus.community.community.ui.CommunityFragment.registerListeners.1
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
                Messager.INSTANCE.openMessager(context, "Page_zdz_homepage");
            }
        });
        FrameLayout frameLayout = this.flLogin;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flLogin");
            frameLayout = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(frameLayout, new Function0<Unit>() { // from class: com.tmall.campus.community.community.ui.CommunityFragment.registerListeners.2
            {
                super(0);
            }

            /* JADX INFO: renamed from: com.tmall.campus.community.community.ui.CommunityFragment$registerListeners$2$1, reason: invalid class name */
            /* JADX INFO: compiled from: CommunityFragment.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.community.community.ui.CommunityFragment$registerListeners$2$1", m86453f = "CommunityFragment.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_ABR_SWITCH_COUNT}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int label;

                public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new AnonymousClass1(continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                @Nullable
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        UserCenter userCenter = UserCenter.INSTANCE;
                        if (userCenter.isLoginSync()) {
                            return Unit.INSTANCE;
                        }
                        this.label = 1;
                        if (userCenter.startLogin(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                CoroutineExtensionsKt.launch$default(CommunityFragment.this, Dispatchers.getMain(), (CoroutineStart) null, new AnonymousClass1(null), 2, (Object) null);
            }
        });
        ImageView imageView2 = this.ivProfile;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivProfile");
        } else {
            imageView = imageView2;
        }
        ViewExtensionsKt.setOnThrottleClickListener(imageView, new Function0<Unit>() { // from class: com.tmall.campus.community.community.ui.CommunityFragment.registerListeners.3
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
                PostDetailUtils.goProfilePostPage$default(PostDetailUtils.INSTANCE, context, true, null, null, 12, null);
            }
        });
    }

    public final void registerEventListeners() {
        LiveEventBus liveEventBus = LiveEventBus.INSTANCE;
        LiveEventBus.Bus.observe$default(liveEventBus.m78653on(CommunityTabClickEvent.class), this, null, false, new Observer() { // from class: com.tmall.campus.community.community.ui.CommunityFragment$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CommunityFragment.registerEventListeners$lambda$10(this.f$0, (CommunityTabClickEvent) obj);
            }
        }, 6, null);
        LiveEventBus.Bus.observe$default(liveEventBus.m78653on(RefreshOuterEvent.class), this, null, false, new Observer() { // from class: com.tmall.campus.community.community.ui.CommunityFragment$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CommunityFragment.registerEventListeners$lambda$11(this.f$0, (RefreshOuterEvent) obj);
            }
        }, 6, null);
        LiveEventBus.Bus.observe$default(liveEventBus.m78653on(RefreshInnerEvent.class), this, null, false, new Observer() { // from class: com.tmall.campus.community.community.ui.CommunityFragment$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CommunityFragment.registerEventListeners$lambda$12(this.f$0, (RefreshInnerEvent) obj);
            }
        }, 6, null);
    }

    public static final void registerEventListeners$lambda$10(CommunityFragment this$0, CommunityTabClickEvent communityTabClickEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Logger.viewClick$default(Logger.INSTANCE, "Page_zdz_homepage", BlockEnum.COMMUNITY_PUBLISH_BUTTON.getBlock(), null, 4, null);
        FragmentActivity activity = this$0.getActivity();
        if (activity != null) {
            CommunityUtils communityUtils = CommunityUtils.INSTANCE;
            if (!communityUtils.isCommunityActivityClicked()) {
                communityUtils.setCommunityActivityClicked(true);
                String activityJumpUrl = communityTabClickEvent.getActivityJumpUrl();
                if (activityJumpUrl != null) {
                    String activityImageUrl = communityTabClickEvent.getActivityImageUrl();
                    if (activityImageUrl != null) {
                        KVPreferences.INSTANCE.put("community_activity_image_url", activityImageUrl);
                    }
                    KVPreferences.INSTANCE.put("community_activity_jumped", Boolean.TRUE);
                    this$0.navigate(activity, activityJumpUrl);
                    return;
                }
                return;
            }
            this$0.showPublishChoice(activity);
        }
    }

    public static final void registerEventListeners$lambda$11(CommunityFragment this$0, RefreshOuterEvent refreshOuterEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.isRefreshing) {
            return;
        }
        Job job = this$0.refreshJob;
        if (job == null || (job != null && job.isCompleted())) {
            this$0.refreshJob = CoroutineExtensionsKt.launch$default(this$0, Dispatchers.getMain(), (CoroutineStart) null, new CommunityFragment$registerEventListeners$2$1(this$0, null), 2, (Object) null);
        }
    }

    public static final void registerEventListeners$lambda$12(CommunityFragment this$0, RefreshInnerEvent refreshInnerEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.isRefreshing = refreshInnerEvent.getRefreshing();
    }

    private final void showPublishChoice(final FragmentActivity activity) {
        ViewPager2 viewPager2 = this.vpCommunity;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vpCommunity");
            viewPager2 = null;
        }
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        final Fragment currentFragment = ViewPager2ExtensionsKt.getCurrentFragment(viewPager2, childFragmentManager);
        PublishChoiceDialog publishChoiceDialogNewInstance = PublishChoiceDialog.INSTANCE.newInstance();
        publishChoiceDialogNewInstance.setOnDialogDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.community.community.ui.CommunityFragment$showPublishChoice$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke2(bool);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable Boolean bool) {
                if (bool != null) {
                    Fragment fragment = currentFragment;
                    FragmentActivity fragmentActivity = activity;
                    if (bool.booleanValue()) {
                        Logger.viewClick$default(Logger.INSTANCE, "Page_zdz_homepage", BlockEnum.COMMUNITY_POST_MOMENT.getBlock(), null, 4, null);
                        CommunityTabResourceCode.CommunityTabInfo curTabInfo = CommunityUtils.INSTANCE.getCurTabInfo();
                        if (Intrinsics.areEqual(curTabInfo != null ? curTabInfo.getTabType() : null, "TOPIC_DETAIL")) {
                            TopicDetailTabFragment topicDetailTabFragment = fragment instanceof TopicDetailTabFragment ? (TopicDetailTabFragment) fragment : null;
                            if (topicDetailTabFragment != null) {
                                topicDetailTabFragment.onPublishClick();
                                return;
                            }
                            return;
                        }
                        PostUtils.openPostPage$default(PostUtils.INSTANCE, fragmentActivity, null, 2, null);
                        return;
                    }
                    Logger.viewClick$default(Logger.INSTANCE, "Page_zdz_homepage", BlockEnum.COMMUNITY_POST_MAKE_MONEY.getBlock(), null, 4, null);
                    PostUtils.INSTANCE.openTradePostPage(fragmentActivity);
                }
            }
        });
        FragmentManager childFragmentManager2 = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager2, "getChildFragmentManager(...)");
        publishChoiceDialogNewInstance.show(childFragmentManager2, (String) null);
    }

    private final void registerPageDataChange() {
        MutableLiveData<List<CommunityTabResourceCode.CommunityTabInfo>> communityTabs = getViewModel().getCommunityTabs();
        final Function1<List<? extends CommunityTabResourceCode.CommunityTabInfo>, Unit> function1 = new Function1<List<? extends CommunityTabResourceCode.CommunityTabInfo>, Unit>() { // from class: com.tmall.campus.community.community.ui.CommunityFragment.registerPageDataChange.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends CommunityTabResourceCode.CommunityTabInfo> list) {
                invoke2((List<CommunityTabResourceCode.CommunityTabInfo>) list);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<CommunityTabResourceCode.CommunityTabInfo> list) {
                CommunityFragment communityFragment = CommunityFragment.this;
                Intrinsics.checkNotNull(list);
                communityFragment.updateTabUI(list);
            }
        };
        communityTabs.observe(this, new Observer() { // from class: com.tmall.campus.community.community.ui.CommunityFragment$$ExternalSyntheticLambda5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CommunityFragment.registerPageDataChange$lambda$14(function1, obj);
            }
        });
        MutableLiveData<CertificationResult> communityUserAuthInfo = UserCenter.INSTANCE.getCommunityUserAuthInfo();
        final Function1<CertificationResult, Unit> function12 = new Function1<CertificationResult, Unit>() { // from class: com.tmall.campus.community.community.ui.CommunityFragment.registerPageDataChange.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(CertificationResult certificationResult) {
                invoke2(certificationResult);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable CertificationResult certificationResult) {
                FragmentActivity activity;
                if (!CommunityFragment.this.isResumed() || certificationResult == null || !Intrinsics.areEqual(certificationResult.getBootstrapAuthentication(), Boolean.TRUE) || (activity = CommunityFragment.this.getActivity()) == null) {
                    return;
                }
                CommunityUtils.INSTANCE.showStudentAuthDialog(certificationResult, activity);
                KVPreferences.INSTANCE.put("last_student_auth_time", Long.valueOf(System.currentTimeMillis()));
            }
        };
        communityUserAuthInfo.observe(this, new Observer() { // from class: com.tmall.campus.community.community.ui.CommunityFragment$$ExternalSyntheticLambda6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CommunityFragment.registerPageDataChange$lambda$15(function12, obj);
            }
        });
    }

    public static final void registerPageDataChange$lambda$14(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void registerPageDataChange$lambda$15(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void updateTabUI(List<CommunityTabResourceCode.CommunityTabInfo> tabs) {
        List<CommunityTabResourceCode.CommunityTabInfo> listFilterInvalidTabs = filterInvalidTabs(tabs);
        CommunityHomeTabLayout communityHomeTabLayout = this.tabCommunity;
        ViewPager2 viewPager2 = null;
        if (communityHomeTabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabCommunity");
            communityHomeTabLayout = null;
        }
        if (Intrinsics.areEqual(listFilterInvalidTabs, communityHomeTabLayout.getData())) {
            return;
        }
        CommunityHomeTabLayout communityHomeTabLayout2 = this.tabCommunity;
        if (communityHomeTabLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabCommunity");
            communityHomeTabLayout2 = null;
        }
        communityHomeTabLayout2.setData(listFilterInvalidTabs);
        CommunityFragmentAdapter communityFragmentAdapter = this.fragmentAdapter;
        if (communityFragmentAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentAdapter");
            communityFragmentAdapter = null;
        }
        communityFragmentAdapter.setData(listFilterInvalidTabs);
        CommunityHomeTabLayout communityHomeTabLayout3 = this.tabCommunity;
        if (communityHomeTabLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabCommunity");
            communityHomeTabLayout3 = null;
        }
        ViewPager2 viewPager22 = this.vpCommunity;
        if (viewPager22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vpCommunity");
        } else {
            viewPager2 = viewPager22;
        }
        communityHomeTabLayout3.setUpWithViewPager2(viewPager2);
        registerTabSelectEvent(listFilterInvalidTabs);
        showSwitchTabGuide();
    }

    public final List<CommunityTabResourceCode.CommunityTabInfo> filterInvalidTabs(List<CommunityTabResourceCode.CommunityTabInfo> tabs) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : tabs) {
            CommunityTabResourceCode.CommunityTabInfo communityTabInfo = (CommunityTabResourceCode.CommunityTabInfo) obj;
            if (Intrinsics.areEqual(communityTabInfo.getTabType(), "WEB")) {
                CommunityTabResourceCode.CommunityTabInfo.TabExtraInfo extra = communityTabInfo.getExtra();
                String linkUrl = extra != null ? extra.getLinkUrl() : null;
                if (linkUrl == null || StringsKt__StringsJVMKt.isBlank(linkUrl)) {
                }
            }
            if (Intrinsics.areEqual(communityTabInfo.getTabType(), "TOPIC_DETAIL")) {
                CommunityTabResourceCode.CommunityTabInfo.TabExtraInfo extra2 = communityTabInfo.getExtra();
                String topicId = extra2 != null ? extra2.getTopicId() : null;
                if (topicId == null || StringsKt__StringsJVMKt.isBlank(topicId)) {
                }
            }
            arrayList.add(obj);
        }
        return arrayList;
    }

    public static final void registerUnReadMessageCount$lambda$17(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void registerUnReadMessageCount() {
        MutableLiveData<Integer> unReadMessageCount = Messager.INSTANCE.getUnReadMessageCount();
        final Function1<Integer, Unit> function1 = new Function1<Integer, Unit>() { // from class: com.tmall.campus.community.community.ui.CommunityFragment.registerUnReadMessageCount.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke2(num);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer num) {
                TextView textView = null;
                if (num != null && num.intValue() == 0) {
                    TextView textView2 = CommunityFragment.this.unreadMessageCountTv;
                    if (textView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("unreadMessageCountTv");
                    } else {
                        textView = textView2;
                    }
                    ViewExtensionsKt.gone(textView);
                    return;
                }
                Intrinsics.checkNotNull(num);
                int iIntValue = num.intValue();
                if (1 > iIntValue || iIntValue >= 10) {
                    TextView textView3 = CommunityFragment.this.unreadMessageCountTv;
                    if (textView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("unreadMessageCountTv");
                        textView3 = null;
                    }
                    textView3.setBackground(Resource.INSTANCE.getDrawable(com.tmall.campus.p1499ui.R$drawable.bg_tab_badge));
                } else {
                    TextView textView4 = CommunityFragment.this.unreadMessageCountTv;
                    if (textView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("unreadMessageCountTv");
                        textView4 = null;
                    }
                    textView4.setBackground(Resource.INSTANCE.getDrawable(com.tmall.campus.p1499ui.R$drawable.bg_circle_tab_badge));
                }
                TextView textView5 = CommunityFragment.this.unreadMessageCountTv;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("unreadMessageCountTv");
                    textView5 = null;
                }
                textView5.setText(num.intValue() > 99 ? "99+" : String.valueOf(num));
                TextView textView6 = CommunityFragment.this.unreadMessageCountTv;
                if (textView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("unreadMessageCountTv");
                } else {
                    textView = textView6;
                }
                ViewExtensionsKt.visible(textView);
            }
        };
        unReadMessageCount.observe(this, new Observer() { // from class: com.tmall.campus.community.community.ui.CommunityFragment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CommunityFragment.registerUnReadMessageCount$lambda$17(function1, obj);
            }
        });
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.community.ui.CommunityFragment$onResume$1 */
    /* JADX INFO: compiled from: CommunityFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.community.ui.CommunityFragment$onResume$1", m86453f = "CommunityFragment.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_UPDATE_TIMESTAMP_MODE}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C215971 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C215971(Continuation<? super C215971> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return CommunityFragment.this.new C215971(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C215971) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (!CommunityFragment.this.isFirstResumed) {
                    CommunityFragment.this.getViewModel().loadCommunityTabCache();
                    CommunityFragment communityFragment = CommunityFragment.this;
                    this.label = 1;
                    if (communityFragment.refresh(true, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CommunityFragment.this.isFirstResumed = true;
            return Unit.INSTANCE;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() throws IllegalAccessException, InstantiationException {
        super.onResume();
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C215971(null), 2, (Object) null);
        updateLoginStatus();
        showStudentAuth();
    }

    public final void updateLoginStatus() {
        String defaultAvatar;
        ImageView imageView;
        UserCenter userCenter = UserCenter.INSTANCE;
        FrameLayout frameLayout = null;
        if (userCenter.isLoginSync()) {
            FrameLayout frameLayout2 = this.flLogin;
            if (frameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flLogin");
                frameLayout2 = null;
            }
            ViewExtensionsKt.gone(frameLayout2);
            ImageView imageView2 = this.ivProfile;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivProfile");
                imageView2 = null;
            }
            ViewExtensionsKt.visible(imageView2);
            UserInfo value = userCenter.getUserLiveData().getValue();
            String avatarUrl = value != null ? value.getAvatarUrl() : null;
            if (avatarUrl == null || StringsKt__StringsJVMKt.isBlank(avatarUrl) || value == null || (defaultAvatar = value.getAvatarUrl()) == null) {
                defaultAvatar = userCenter.getDefaultAvatar();
            }
            String str = defaultAvatar;
            ImageView imageView3 = this.ivProfile;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivProfile");
                imageView = null;
            } else {
                imageView = imageView3;
            }
            ImageViewExtensionsKt.load(imageView, str, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : com.tmall.campus.p1499ui.R$drawable.avatar_placeholder, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : new GlideCircleBorderTransform(Resource.getDimens(R$dimen.dp_1), -1, 0.0f, 4, null), (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            return;
        }
        ImageView imageView4 = this.ivProfile;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivProfile");
            imageView4 = null;
        }
        ViewExtensionsKt.gone(imageView4);
        FrameLayout frameLayout3 = this.flLogin;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flLogin");
        } else {
            frameLayout = frameLayout3;
        }
        ViewExtensionsKt.visible(frameLayout);
    }

    public final void showStudentAuth() {
        CommunityUtils communityUtils = CommunityUtils.INSTANCE;
        if (communityUtils.hasAlreadyShowTabGuide() && communityUtils.enableInviteCertificate()) {
            UserCenter userCenter = UserCenter.INSTANCE;
            if (userCenter.isLoginSync() && communityUtils.lastIsMoreThan7days() && CollectionsKt___CollectionsKt.contains(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{AuthStatus.NOT_AUTHENTICATE.getValue(), AuthStatus.AUTHENTICATE_FAILED.getValue(), AuthStatus.AUTH_EXPIRE.getValue()}), userCenter.getStudentAuthStatus())) {
                getViewModel().updateStudentAuthInfo();
            }
        }
    }

    private final void navigate(Context context, String uriStr) {
        try {
            Uri uri = Uri.parse(uriStr);
            INavigator iNavigator = (INavigator) DRouter.build(INavigator.class).getService(new Object[0]);
            if (iNavigator != null) {
                Intrinsics.checkNotNull(uri);
                iNavigator.openPage(context, uri);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment, com.tmall.campus.ui.widget.StateView.Refresher
    @Nullable
    public Object refresh(boolean z, @NotNull Continuation<? super Unit> continuation) {
        Object objRefreshCommunityTabs = getViewModel().refreshCommunityTabs(continuation);
        return objRefreshCommunityTabs == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRefreshCommunityTabs : Unit.INSTANCE;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    @NotNull
    /* JADX INFO: renamed from: getPageName */
    public String getWebTitle() {
        return "Page_zdz_homepage";
    }
}
