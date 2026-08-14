package com.tmall.campus.profile.p1496ui;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.anythink.interstitial.api.ATInterstitial;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.didi.drouter.api.DRouter;
import com.meizu.cloud.pushsdk.notification.model.AdvanceSetting;
import com.mxchip.nordicscanner.ScanResult;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import com.taobao.accs.common.Constants;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.apicenter.ErrorCodeExtensionsKt;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.apicenter.bean.ErrorCode;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.baseschool.bean.CampusInfo;
import com.tmall.campus.bizwebview.plugin.Navigator;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.messager.Messager;
import com.tmall.campus.p1481ad.CampusAd;
import com.tmall.campus.p1481ad.enums.AdConfigNode;
import com.tmall.campus.p1481ad.enums.AdNode;
import com.tmall.campus.p1481ad.takuad.insertad.TakuInsertAdManager;
import com.tmall.campus.p1481ad.ubixad.insertad.InsertAdHandler;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.R$drawable;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseFragment;
import com.tmall.campus.p1499ui.enums.AuthStatus;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.enums.TabSorted;
import com.tmall.campus.p1499ui.event.TabChangeEvent;
import com.tmall.campus.p1499ui.util.GlideCircleBorderTransform;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.MainRefreshHeader;
import com.tmall.campus.profile.R$id;
import com.tmall.campus.profile.R$layout;
import com.tmall.campus.profile.bean.ProfileFrameworkV2Info;
import com.tmall.campus.profile.bean.ProfileRecyclerItem;
import com.tmall.campus.profile.mapper.ProfileRecyclerItemMapper;
import com.tmall.campus.profile.p1496ui.GetVipDialog;
import com.tmall.campus.profile.p1496ui.IdentitySelectionDialogFragment;
import com.tmall.campus.profile.p1496ui.paidvip.PaidVipView;
import com.tmall.campus.profile.p1496ui.profilepost.ProfilePostActivity;
import com.tmall.campus.route.INavigator;
import com.tmall.campus.route.LocalUrlConfig;
import com.tmall.campus.route.Router;
import com.tmall.campus.route.RouterExtensionsKt;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.user.biz.UserInfo;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.BaseMapper;
import com.tmall.campus.utils.StatusBarUtil;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.campus.utils.extensions.FragmentExtensionsKt;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000.BrightnessUtils;

/* JADX INFO: compiled from: ProfileFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 m2\u00020\u0001:\u0001mB\u0005¢\u0006\u0002\u0010\u0002J\b\u00105\u001a\u000206H\u0016J\b\u00107\u001a\u000208H\u0016J\n\u00109\u001a\u0004\u0018\u00010:H\u0014J\b\u0010;\u001a\u00020<H\u0002J\b\u0010=\u001a\u00020<H\u0002J\b\u0010>\u001a\u00020<H\u0002J\u0010\u0010?\u001a\u00020<2\u0006\u0010@\u001a\u00020AH\u0002J\u0010\u0010B\u001a\u00020<2\u0006\u0010@\u001a\u00020AH\u0002J\u0010\u0010C\u001a\u00020<2\u0006\u0010D\u001a\u00020EH\u0017J\b\u0010F\u001a\u00020<H\u0016J\b\u0010G\u001a\u00020<H\u0002J\u0016\u0010H\u001a\u00020<2\u0006\u0010I\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010JJ\b\u0010K\u001a\u00020<H\u0002J\b\u0010L\u001a\u00020<H\u0002J\b\u0010M\u001a\u00020<H\u0002J\b\u0010N\u001a\u00020<H\u0002J\u0018\u0010O\u001a\u00020<2\u0006\u0010P\u001a\u00020\u00102\u0006\u0010Q\u001a\u00020\u0004H\u0002J\u0018\u0010R\u001a\u00020<2\u0006\u0010S\u001a\u0002022\u0006\u0010T\u001a\u000206H\u0002J\u0012\u0010U\u001a\u00020<2\b\u0010V\u001a\u0004\u0018\u00010\u001cH\u0002J\u0010\u0010W\u001a\u00020<2\u0006\u0010@\u001a\u00020AH\u0002J\u0010\u0010X\u001a\u00020<2\u0006\u0010@\u001a\u00020AH\u0002J\b\u0010Y\u001a\u00020<H\u0002J\b\u0010Z\u001a\u00020<H\u0016J\b\u0010[\u001a\u00020<H\u0002J\b\u0010\\\u001a\u00020<H\u0002J\b\u0010]\u001a\u00020<H\u0002J\b\u0010^\u001a\u00020<H\u0002J\b\u0010_\u001a\u00020\u000bH\u0002J\b\u0010`\u001a\u00020<H\u0002J\u0010\u0010a\u001a\u00020<2\u0006\u0010b\u001a\u000206H\u0002J\u0012\u0010c\u001a\u00020<2\b\u0010d\u001a\u0004\u0018\u00010\u001aH\u0002J \u0010e\u001a\u00020<2\f\u0010f\u001a\b\u0012\u0004\u0012\u00020h0g2\b\u0010i\u001a\u0004\u0018\u00010jH\u0002J\b\u0010k\u001a\u00020<H\u0002J\u0012\u0010l\u001a\u00020<2\b\u0010d\u001a\u0004\u0018\u00010\u001aH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001f\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b!\u0010\"R\u001b\u0010%\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010$\u001a\u0004\b'\u0010(R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u000200X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u000202X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000202X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u000202X\u0082.¢\u0006\u0002\n\u0000¨\u0006n"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/ProfileFragment;", "Lcom/tmall/campus/ui/base/BaseFragment;", "()V", "adjustOffsetX", "", "clMask", "Landroidx/constraintlayout/widget/ConstraintLayout;", "clMessage", "clSetting", "clTopComponent", "currentAlpha", "", "fixedDis", "isRefreshHeadDragging", "isVipDialogShown", "ivBg", "Landroid/widget/ImageView;", "ivComponentMemberCode", "ivComponentMessage", "ivComponentSetting", "ivHeader", "ivMemberCode", "ivMessage", "ivSetting", "lastAlpha", "lastUserInfo", "Lcom/tmall/campus/user/biz/UserInfo;", "pendingVipDialogData", "Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$MemberBenefitNew;", "profileAdapter", "Lcom/tmall/campus/profile/ui/ProfileAdapter;", "profileRecyclerMapper", "Lcom/tmall/campus/profile/mapper/ProfileRecyclerItemMapper;", "getProfileRecyclerMapper", "()Lcom/tmall/campus/profile/mapper/ProfileRecyclerItemMapper;", "profileRecyclerMapper$delegate", "Lkotlin/Lazy;", "profileViewModel", "Lcom/tmall/campus/profile/ui/ProfileViewModel;", "getProfileViewModel", "()Lcom/tmall/campus/profile/ui/ProfileViewModel;", "profileViewModel$delegate", "refreshHeader", "Lcom/tmall/campus/ui/widget/MainRefreshHeader;", "rvProfile", "Landroidx/recyclerview/widget/RecyclerView;", "showAdSuccess", "smartRefresh", "Lcom/scwang/smart/refresh/layout/SmartRefreshLayout;", "tvComponentUnreadMessageCount", "Landroid/widget/TextView;", "tvNickname", "tvUnreadMessageCount", "getFragmentLayoutId", "", "getPageName", "", "getStateViewContainer", "Landroid/view/ViewGroup;", "hideTopComponent", "", "identitySelect", "initListener", "initRecyclerView", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "initRefreshLayout", "initView", "contentView", "Landroid/view/View;", "onResume", "openMessage", "refresh", "force", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "registerCampusChangeEvent", "registerDataListener", "registerHeaderPullEvent", "registerUnReadMessageCount", "scaleImageFromTopCenter", "imageView", "scaleFactor", "showCount", "textView", AdvanceSetting.NETWORK_TYPE, "showGetVipDialogWhenFragmentAppear", "memberBenefitNew", "showInsertAd", "showInsertAdCache", "showTopComponent", "startWork", "stopRefresh", "toEditUserInfo", "toMemberCodeTab", "toSetting", "toStudentAuthenticate", "tryShowPendingVipDialog", "updateBgProductBanner", TypedValues.CycleType.S_WAVE_OFFSET, "updateProfileIcon", Constants.KEY_USER_ID, "updateProfileView", "profileList", "", "Lcom/tmall/campus/profile/bean/ProfileRecyclerItem;", "socialInfo", "Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$SocialInfo;", "updateStatusBarByVipState", "updateUserInfo", "Companion", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nProfileFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileFragment.kt\ncom/tmall/campus/profile/ui/ProfileFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,637:1\n1#2:638\n*E\n"})
public final class ProfileFragment extends BaseFragment {
    public ConstraintLayout clMask;
    public ConstraintLayout clMessage;
    public ConstraintLayout clSetting;
    public ConstraintLayout clTopComponent;
    public boolean currentAlpha;
    public boolean isRefreshHeadDragging;
    public boolean isVipDialogShown;
    public ImageView ivBg;
    public ImageView ivComponentMemberCode;
    public ImageView ivComponentMessage;
    public ImageView ivComponentSetting;
    public ImageView ivHeader;
    public ImageView ivMemberCode;
    public ImageView ivMessage;
    public ImageView ivSetting;
    public boolean lastAlpha;

    @Nullable
    public UserInfo lastUserInfo;

    @Nullable
    public ProfileFrameworkV2Info.MemberBenefitNew pendingVipDialogData;

    @Nullable
    public ProfileAdapter profileAdapter;

    @Nullable
    public MainRefreshHeader refreshHeader;
    public RecyclerView rvProfile;
    public boolean showAdSuccess;
    public SmartRefreshLayout smartRefresh;
    public TextView tvComponentUnreadMessageCount;
    public TextView tvNickname;
    public TextView tvUnreadMessageCount;

    /* JADX INFO: renamed from: profileRecyclerMapper$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy profileRecyclerMapper = LazyKt__LazyJVMKt.lazy(new Function0<ProfileRecyclerItemMapper>() { // from class: com.tmall.campus.profile.ui.ProfileFragment$profileRecyclerMapper$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ProfileRecyclerItemMapper invoke() {
            return new ProfileRecyclerItemMapper();
        }
    });

    /* JADX INFO: renamed from: profileViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy profileViewModel = LazyKt__LazyJVMKt.lazy(new Function0<ProfileViewModel>() { // from class: com.tmall.campus.profile.ui.ProfileFragment$profileViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ProfileViewModel invoke() {
            return (ProfileViewModel) new ViewModelProvider(this.this$0).get(ProfileViewModel.class);
        }
    });
    public final float fixedDis = Resource.getDimens(R$dimen.dp_50);
    public final float adjustOffsetX = Resource.getDimens(R$dimen.dp_240);

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListener$lambda$2(View view) {
    }

    public final ProfileRecyclerItemMapper getProfileRecyclerMapper() {
        return (ProfileRecyclerItemMapper) this.profileRecyclerMapper.getValue();
    }

    public final ProfileViewModel getProfileViewModel() {
        return (ProfileViewModel) this.profileViewModel.getValue();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public int getFragmentLayoutId() {
        return R$layout.fragment_profile;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    @SuppressLint({"ClickableViewAccessibility"})
    public void initView(@NotNull View contentView) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        setLoadingBgColor(R.color.transparent);
        View viewFindViewById = contentView.findViewById(R$id.smart_refresh);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.smartRefresh = (SmartRefreshLayout) viewFindViewById;
        View viewFindViewById2 = contentView.findViewById(R$id.rv_profile);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.rvProfile = (RecyclerView) viewFindViewById2;
        View viewFindViewById3 = contentView.findViewById(R$id.cl_mask);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.clMask = (ConstraintLayout) viewFindViewById3;
        View viewFindViewById4 = contentView.findViewById(R$id.iv_header);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.ivHeader = (ImageView) viewFindViewById4;
        View viewFindViewById5 = contentView.findViewById(R$id.tv_nickname);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.tvNickname = (TextView) viewFindViewById5;
        View viewFindViewById6 = contentView.findViewById(R$id.cl_setting);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.clSetting = (ConstraintLayout) viewFindViewById6;
        View viewFindViewById7 = contentView.findViewById(R$id.iv_member_code);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.ivMemberCode = (ImageView) viewFindViewById7;
        View viewFindViewById8 = contentView.findViewById(R$id.iv_setting);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.ivSetting = (ImageView) viewFindViewById8;
        View viewFindViewById9 = contentView.findViewById(R$id.iv_message);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.ivMessage = (ImageView) viewFindViewById9;
        View viewFindViewById10 = contentView.findViewById(R$id.iv_bg);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.ivBg = (ImageView) viewFindViewById10;
        View viewFindViewById11 = contentView.findViewById(R$id.cl_top_component);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.clTopComponent = (ConstraintLayout) viewFindViewById11;
        View viewFindViewById12 = contentView.findViewById(R$id.iv_component_setting);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        this.ivComponentSetting = (ImageView) viewFindViewById12;
        View viewFindViewById13 = contentView.findViewById(R$id.iv_component_member_code);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        this.ivComponentMemberCode = (ImageView) viewFindViewById13;
        View viewFindViewById14 = contentView.findViewById(R$id.cl_message);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        this.clMessage = (ConstraintLayout) viewFindViewById14;
        View viewFindViewById15 = contentView.findViewById(R$id.unread_message_count_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
        this.tvUnreadMessageCount = (TextView) viewFindViewById15;
        View viewFindViewById16 = contentView.findViewById(R$id.iv_component_message);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
        this.ivComponentMessage = (ImageView) viewFindViewById16;
        View viewFindViewById17 = contentView.findViewById(R$id.unread_message_count_component_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById17, "findViewById(...)");
        this.tvComponentUnreadMessageCount = (TextView) viewFindViewById17;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            StatusBarUtil statusBarUtil = StatusBarUtil.INSTANCE;
            Intrinsics.checkNotNull(activity);
            statusBarUtil.setStatusBarDarkTheme(activity, true);
        }
        initListener();
        Context context = contentView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        initRefreshLayout(context);
        Context context2 = contentView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        initRecyclerView(context2);
        registerHeaderPullEvent();
        registerDataListener();
        registerCampusChangeEvent();
        registerUnReadMessageCount();
        updateUserInfo(UserCenter.INSTANCE.getUserLiveData().getValue());
    }

    private final void initListener() {
        ConstraintLayout constraintLayout = this.clSetting;
        ImageView imageView = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clSetting");
            constraintLayout = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(constraintLayout, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.ProfileFragment.initListener.1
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
                ProfileFragment.this.toSetting();
            }
        });
        ImageView imageView2 = this.ivComponentSetting;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivComponentSetting");
            imageView2 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(imageView2, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.ProfileFragment.initListener.2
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
                ProfileFragment.this.toSetting();
            }
        });
        RecyclerView recyclerView = this.rvProfile;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvProfile");
            recyclerView = null;
        }
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.tmall.campus.profile.ui.ProfileFragment.initListener.3
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(@NotNull RecyclerView recyclerView2, int dx, int dy) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                super.onScrolled(recyclerView2, dx, dy);
                RecyclerView recyclerView3 = ProfileFragment.this.rvProfile;
                ConstraintLayout constraintLayout2 = null;
                if (recyclerView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rvProfile");
                    recyclerView3 = null;
                }
                int iComputeVerticalScrollOffset = recyclerView3.computeVerticalScrollOffset();
                ConstraintLayout constraintLayout3 = ProfileFragment.this.clMask;
                if (constraintLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clMask");
                    constraintLayout3 = null;
                }
                constraintLayout3.setAlpha(iComputeVerticalScrollOffset / ProfileFragment.this.fixedDis);
                ProfileFragment profileFragment = ProfileFragment.this;
                ConstraintLayout constraintLayout4 = profileFragment.clMask;
                if (constraintLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clMask");
                } else {
                    constraintLayout2 = constraintLayout4;
                }
                profileFragment.currentAlpha = constraintLayout2.getAlpha() >= 1.0f;
                if (ProfileFragment.this.currentAlpha != ProfileFragment.this.lastAlpha) {
                    if (ProfileFragment.this.currentAlpha) {
                        ProfileFragment.this.showTopComponent();
                    } else {
                        ProfileFragment.this.hideTopComponent();
                    }
                }
                ProfileFragment profileFragment2 = ProfileFragment.this;
                profileFragment2.lastAlpha = profileFragment2.currentAlpha;
            }
        });
        ConstraintLayout constraintLayout2 = this.clMask;
        if (constraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clMask");
            constraintLayout2 = null;
        }
        constraintLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.profile.ui.ProfileFragment$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProfileFragment.initListener$lambda$2(view);
            }
        });
        ImageView imageView3 = this.ivMemberCode;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivMemberCode");
            imageView3 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(imageView3, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.ProfileFragment.initListener.5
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
                ProfileFragment.this.toMemberCodeTab();
            }
        });
        ImageView imageView4 = this.ivComponentMemberCode;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivComponentMemberCode");
            imageView4 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(imageView4, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.ProfileFragment.initListener.6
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
                ProfileFragment.this.toMemberCodeTab();
            }
        });
        ConstraintLayout constraintLayout3 = this.clMessage;
        if (constraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clMessage");
            constraintLayout3 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(constraintLayout3, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.ProfileFragment.initListener.7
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
                ProfileFragment.this.openMessage();
            }
        });
        ImageView imageView5 = this.ivComponentMessage;
        if (imageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivComponentMessage");
        } else {
            imageView = imageView5;
        }
        ViewExtensionsKt.setOnThrottleClickListener(imageView, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.ProfileFragment.initListener.8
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
                ProfileFragment.this.openMessage();
            }
        });
    }

    public final void openMessage() {
        Logger.viewClick$default(Logger.INSTANCE, getWebTitle(), BlockEnum.MESSAGE_BUTTON.getBlock(), null, 4, null);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Messager.INSTANCE.openMessager(activity, "Page_Mine");
        }
    }

    private final void registerUnReadMessageCount() {
        MutableLiveData<Integer> unReadMessageCount = Messager.INSTANCE.getUnReadMessageCount();
        final Function1<Integer, Unit> function1 = new Function1<Integer, Unit>() { // from class: com.tmall.campus.profile.ui.ProfileFragment.registerUnReadMessageCount.1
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
                ProfileFragment profileFragment = ProfileFragment.this;
                TextView textView = profileFragment.tvUnreadMessageCount;
                TextView textView2 = null;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvUnreadMessageCount");
                    textView = null;
                }
                Intrinsics.checkNotNull(num);
                profileFragment.showCount(textView, num.intValue());
                ProfileFragment profileFragment2 = ProfileFragment.this;
                TextView textView3 = profileFragment2.tvComponentUnreadMessageCount;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvComponentUnreadMessageCount");
                } else {
                    textView2 = textView3;
                }
                profileFragment2.showCount(textView2, num.intValue());
            }
        };
        unReadMessageCount.observe(this, new Observer() { // from class: com.tmall.campus.profile.ui.ProfileFragment$$ExternalSyntheticLambda6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ProfileFragment.registerUnReadMessageCount$lambda$4(function1, obj);
            }
        });
    }

    public static final void registerUnReadMessageCount$lambda$4(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void showCount(TextView textView, int it) {
        if (it == 0) {
            ViewExtensionsKt.gone(textView);
            return;
        }
        if (1 <= it && it < 10) {
            textView.setBackground(Resource.INSTANCE.getDrawable(R$drawable.bg_circle_tab_badge));
        } else {
            textView.setBackground(Resource.INSTANCE.getDrawable(R$drawable.bg_tab_badge));
        }
        textView.setText(it > 99 ? "99+" : String.valueOf(it));
        ViewExtensionsKt.visible(textView);
    }

    public final void showTopComponent() {
        ConstraintLayout constraintLayout = this.clSetting;
        ConstraintLayout constraintLayout2 = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clSetting");
            constraintLayout = null;
        }
        ViewExtensionsKt.gone(constraintLayout);
        ImageView imageView = this.ivMemberCode;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivMemberCode");
            imageView = null;
        }
        ViewExtensionsKt.gone(imageView);
        ConstraintLayout constraintLayout3 = this.clMessage;
        if (constraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clMessage");
            constraintLayout3 = null;
        }
        ViewExtensionsKt.gone(constraintLayout3);
        ConstraintLayout constraintLayout4 = this.clTopComponent;
        if (constraintLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clTopComponent");
        } else {
            constraintLayout2 = constraintLayout4;
        }
        ViewExtensionsKt.visible(constraintLayout2);
    }

    public final void hideTopComponent() {
        ConstraintLayout constraintLayout = this.clSetting;
        ConstraintLayout constraintLayout2 = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clSetting");
            constraintLayout = null;
        }
        ViewExtensionsKt.visible(constraintLayout);
        ImageView imageView = this.ivMemberCode;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivMemberCode");
            imageView = null;
        }
        ViewExtensionsKt.visible(imageView);
        ConstraintLayout constraintLayout3 = this.clMessage;
        if (constraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clMessage");
            constraintLayout3 = null;
        }
        ViewExtensionsKt.visible(constraintLayout3);
        ConstraintLayout constraintLayout4 = this.clTopComponent;
        if (constraintLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clTopComponent");
        } else {
            constraintLayout2 = constraintLayout4;
        }
        ViewExtensionsKt.gone(constraintLayout2);
    }

    public final void toSetting() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            SettingsActivity.INSTANCE.start(activity);
        }
    }

    public final void toMemberCodeTab() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Router.INSTANCE.navigation(activity, LocalUrlConfig.INSTANCE.getMainTabPath("membercode"), new Pair[0]);
        }
    }

    public final void initRefreshLayout(Context context) {
        MainRefreshHeader mainRefreshHeader = new MainRefreshHeader(context);
        mainRefreshHeader.setRefreshPagPath("assets://pag/profile_refresh.pag");
        this.refreshHeader = mainRefreshHeader;
        SmartRefreshLayout smartRefreshLayout = this.smartRefresh;
        SmartRefreshLayout smartRefreshLayout2 = null;
        if (smartRefreshLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("smartRefresh");
            smartRefreshLayout = null;
        }
        smartRefreshLayout.setRefreshHeader(mainRefreshHeader);
        SmartRefreshLayout smartRefreshLayout3 = this.smartRefresh;
        if (smartRefreshLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("smartRefresh");
        } else {
            smartRefreshLayout2 = smartRefreshLayout3;
        }
        smartRefreshLayout2.setOnRefreshListener(new OnRefreshListener() { // from class: com.tmall.campus.profile.ui.ProfileFragment$$ExternalSyntheticLambda4
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout refreshLayout) {
                ProfileFragment.initRefreshLayout$lambda$7(this.f$0, refreshLayout);
            }
        });
    }

    public static final void initRefreshLayout$lambda$7(ProfileFragment this$0, RefreshLayout it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        CoroutineExtensionsKt.launch$default(this$0, Dispatchers.getMain(), (CoroutineStart) null, new ProfileFragment$initRefreshLayout$1$1(this$0, null), 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void toEditUserInfo() {
        RouterExtensionsKt.openWebViewUrl(this, LocalUrlConfig.INSTANCE.getSTUDENT_EDIT_INFO_URL());
    }

    public final boolean toStudentAuthenticate() {
        UserCenter userCenter = UserCenter.INSTANCE;
        String studentAuthStatus = userCenter.getStudentAuthStatus();
        AuthStatus authStatus = AuthStatus.AUTHENTICATED;
        if (Intrinsics.areEqual(studentAuthStatus, authStatus.getValue())) {
            return true;
        }
        String studentAuthStatus2 = userCenter.getStudentAuthStatus();
        AuthStatus authStatus2 = AuthStatus.NOT_AUTHENTICATE;
        if ((Intrinsics.areEqual(studentAuthStatus2, authStatus2.getValue()) || Intrinsics.areEqual(userCenter.getStudentAuthStatus(), AuthStatus.AUTHENTICATE_FAILED.getValue())) && (Intrinsics.areEqual(userCenter.getSeniorStudentAuthStatus(), authStatus2.getValue()) || Intrinsics.areEqual(userCenter.getSeniorStudentAuthStatus(), AuthStatus.AUTHENTICATE_FAILED.getValue()))) {
            identitySelect();
            return false;
        }
        if (Intrinsics.areEqual(userCenter.getSeniorStudentAuthStatus(), authStatus.getValue())) {
            RouterExtensionsKt.openWebViewUrl(this, LocalUrlConfig.INSTANCE.getSTUDENT_AUTHENTICATE_URL());
            return false;
        }
        String studentAuthStatus3 = userCenter.getStudentAuthStatus();
        AuthStatus authStatus3 = AuthStatus.AUTH_EXPIRE;
        if (Intrinsics.areEqual(studentAuthStatus3, authStatus3.getValue()) || Intrinsics.areEqual(userCenter.getSeniorStudentAuthStatus(), authStatus3.getValue())) {
            RouterExtensionsKt.openWebViewUrl(this, LocalUrlConfig.INSTANCE.getSTUDENT_AUTHENTICATE_URL());
            return false;
        }
        String studentAuthStatus4 = userCenter.getStudentAuthStatus();
        AuthStatus authStatus4 = AuthStatus.UNDER_REVIEW;
        if (Intrinsics.areEqual(studentAuthStatus4, authStatus4.getValue())) {
            RouterExtensionsKt.openWebViewUrl(this, LocalUrlConfig.INSTANCE.getSTUDENT_AUTHENTICATE_URL());
            return false;
        }
        if (Intrinsics.areEqual(userCenter.getSeniorStudentAuthStatus(), authStatus4.getValue())) {
            RouterExtensionsKt.openWebViewUrl(this, LocalUrlConfig.INSTANCE.getSENIOR_CERTIFICATION_URL());
            return false;
        }
        identitySelect();
        return false;
    }

    public final void identitySelect() {
        IdentitySelectionDialogFragment.Companion companion = IdentitySelectionDialogFragment.INSTANCE;
        FragmentManager parentFragmentManager = getParentFragmentManager();
        Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "getParentFragmentManager(...)");
        final IdentitySelectionDialogFragment identitySelectionDialogFragmentCreate = companion.create(parentFragmentManager);
        identitySelectionDialogFragmentCreate.setOnIdentitySelectedListener(new Function1<IdentitySelectionDialogFragment.IdentityType, Unit>() { // from class: com.tmall.campus.profile.ui.ProfileFragment$identitySelect$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(IdentitySelectionDialogFragment.IdentityType identityType) {
                invoke2(identityType);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull IdentitySelectionDialogFragment.IdentityType it) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (it == IdentitySelectionDialogFragment.IdentityType.STUDENT) {
                    RouterExtensionsKt.openWebViewUrl(identitySelectionDialogFragmentCreate, LocalUrlConfig.INSTANCE.getSTUDENT_AUTHENTICATE_URL());
                } else {
                    RouterExtensionsKt.openWebViewUrl(identitySelectionDialogFragmentCreate, LocalUrlConfig.INSTANCE.getSENIOR_CERTIFICATION_URL());
                }
            }
        });
        identitySelectionDialogFragmentCreate.show();
    }

    private final void registerDataListener() {
        getProfileViewModel().setOnRefreshStart(new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.ProfileFragment.registerDataListener.1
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
                BaseFragment.showLoading$default(ProfileFragment.this, null, null, null, null, null, null, null, ScanResult.TX_POWER_NOT_PRESENT, null);
            }
        });
        MutableLiveData<BaseResponse<ProfileFrameworkV2Info>> profileFrameworkInfo = getProfileViewModel().getProfileFrameworkInfo();
        final Function1<BaseResponse<ProfileFrameworkV2Info>, Unit> function1 = new Function1<BaseResponse<ProfileFrameworkV2Info>, Unit>() { // from class: com.tmall.campus.profile.ui.ProfileFragment.registerDataListener.2
            {
                super(1);
            }

            /* JADX INFO: renamed from: com.tmall.campus.profile.ui.ProfileFragment$registerDataListener$2$1, reason: invalid class name */
            /* JADX INFO: compiled from: ProfileFragment.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.ProfileFragment$registerDataListener$2$1", m86453f = "ProfileFragment.kt", m86454i = {}, m86455l = {312}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            @SourceDebugExtension({"SMAP\nProfileFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileFragment.kt\ncom/tmall/campus/profile/ui/ProfileFragment$registerDataListener$2$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,637:1\n1#2:638\n*E\n"})
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ BaseResponse<ProfileFrameworkV2Info> $response;
                int label;
                final /* synthetic */ ProfileFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(BaseResponse<ProfileFrameworkV2Info> baseResponse, ProfileFragment profileFragment, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.$response = baseResponse;
                    this.this$0 = profileFragment;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new AnonymousClass1(this.$response, this.this$0, continuation);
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
                    String strName;
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Log.d("ProfileFragment", "registerDataListener: response: " + this.$response);
                        this.this$0.stopRefresh();
                        BaseResponse<ProfileFrameworkV2Info> baseResponse = this.$response;
                        if (baseResponse == null) {
                            return Unit.INSTANCE;
                        }
                        if (baseResponse.getIsSuccessful()) {
                            ProfileFrameworkV2Info data = this.$response.getData();
                            if (data != null) {
                                ProfileFragment profileFragment = this.this$0;
                                profileFragment.updateProfileView((List) BaseMapper.transform$default(profileFragment.getProfileRecyclerMapper(), data, 0, 2, null), data.getSocialInfo());
                                profileFragment.showGetVipDialogWhenFragmentAppear(data.getMemberBenefitNew());
                            }
                            return Unit.INSTANCE;
                        }
                        String message = this.$response.getMessage();
                        if (message != null) {
                            ToastUtils.showToast$default(message, 0, 2, null);
                        }
                        ProfileViewModel profileViewModel = this.this$0.getProfileViewModel();
                        this.label = 1;
                        obj = profileViewModel.hasCache(this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    if (((Boolean) obj).booleanValue()) {
                        Logger logger = Logger.INSTANCE;
                        String webTitle = this.this$0.getWebTitle();
                        StringBuilder sb = new StringBuilder();
                        ErrorCode code = this.$response.getCode();
                        if (code == null || (strName = code.name()) == null) {
                            strName = "";
                        }
                        sb.append(strName);
                        sb.append(this.$response.getMessage());
                        logger.hitCache(webTitle, "mtop.tmall.campus.guide.app.userprofile.framework", sb.toString());
                        return Unit.INSTANCE;
                    }
                    ErrorCode code2 = this.$response.getCode();
                    if (code2 != null) {
                        this.this$0.showErrorView(ErrorCodeExtensionsKt.getErrorIcon(code2), ErrorCodeExtensionsKt.getErrorMsg(code2), ErrorCodeExtensionsKt.getErrorTip(code2), ErrorCodeExtensionsKt.enableRetry(code2));
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BaseResponse<ProfileFrameworkV2Info> baseResponse) {
                invoke2(baseResponse);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable BaseResponse<ProfileFrameworkV2Info> baseResponse) {
                CoroutineExtensionsKt.launch$default(ProfileFragment.this, Dispatchers.getMain(), (CoroutineStart) null, new AnonymousClass1(baseResponse, ProfileFragment.this, null), 2, (Object) null);
            }
        };
        profileFrameworkInfo.observe(this, new Observer() { // from class: com.tmall.campus.profile.ui.ProfileFragment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ProfileFragment.registerDataListener$lambda$9(function1, obj);
            }
        });
        LiveData<UserInfo> userLiveData = UserCenter.INSTANCE.getUserLiveData();
        final Function1<UserInfo, Unit> function12 = new Function1<UserInfo, Unit>() { // from class: com.tmall.campus.profile.ui.ProfileFragment.registerDataListener.3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(UserInfo userInfo) {
                invoke2(userInfo);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable UserInfo userInfo) {
                Log.d("ProfileFragment", "registerDataListener: " + userInfo + " lastUserInfo: " + ProfileFragment.this.lastUserInfo);
                if (userInfo == null) {
                    ProfileFragment.this.stopRefresh();
                    ProfileAdapter profileAdapter = ProfileFragment.this.profileAdapter;
                    if (profileAdapter != null) {
                        profileAdapter.setHeaderData(null);
                    }
                    ProfileFragment.this.lastUserInfo = null;
                    ProfileFragment.this.isVipDialogShown = false;
                    return;
                }
                ProfileFragment.this.lastUserInfo = userInfo;
                CoroutineExtensionsKt.launch$default(ProfileFragment.this, Dispatchers.getMain(), (CoroutineStart) null, new AnonymousClass1(ProfileFragment.this, userInfo, null), 2, (Object) null);
            }

            /* JADX INFO: renamed from: com.tmall.campus.profile.ui.ProfileFragment$registerDataListener$3$1, reason: invalid class name */
            /* JADX INFO: compiled from: ProfileFragment.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.ProfileFragment$registerDataListener$3$1", m86453f = "ProfileFragment.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEO_DEVICE_WAIT_START_TIME}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ UserInfo $it;
                int label;
                final /* synthetic */ ProfileFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(ProfileFragment profileFragment, UserInfo userInfo, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = profileFragment;
                    this.$it = userInfo;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, this.$it, continuation);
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
                        ProfileAdapter profileAdapter = this.this$0.profileAdapter;
                        if (profileAdapter != null) {
                            profileAdapter.setHeaderData(this.$it);
                        }
                        ProfileViewModel profileViewModel = this.this$0.getProfileViewModel();
                        this.label = 1;
                        if (profileViewModel.refreshProfilePageInfo(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    this.this$0.updateUserInfo(this.$it);
                    return Unit.INSTANCE;
                }
            }
        };
        userLiveData.observe(this, new Observer() { // from class: com.tmall.campus.profile.ui.ProfileFragment$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ProfileFragment.registerDataListener$lambda$10(function12, obj);
            }
        });
        LiveEventBus.Bus.observe$default(LiveEventBus.INSTANCE.m78653on(TabChangeEvent.class), this, null, false, new Observer() { // from class: com.tmall.campus.profile.ui.ProfileFragment$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ProfileFragment.registerDataListener$lambda$12(this.f$0, (TabChangeEvent) obj);
            }
        }, 6, null);
    }

    public static final void registerDataListener$lambda$9(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void registerDataListener$lambda$10(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void registerDataListener$lambda$12(ProfileFragment this$0, TabChangeEvent tabChangeEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Integer sorted = tabChangeEvent.getSorted();
        int sorted2 = TabSorted.PROFILE.getSorted();
        if (sorted != null && sorted.intValue() == sorted2) {
            FragmentActivity activity = this$0.getActivity();
            if (activity != null) {
                this$0.showInsertAd(activity);
            }
            this$0.tryShowPendingVipDialog();
        }
    }

    private final void initRecyclerView(final Context context) {
        ProfileAdapter profileAdapter = new ProfileAdapter(context, this);
        profileAdapter.setOnEditUserInfoClickListener(new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.ProfileFragment$initRecyclerView$1$1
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
                this.this$0.toEditUserInfo();
            }
        });
        profileAdapter.setOnStudentAuthClickListener(new Function0<Boolean>() { // from class: com.tmall.campus.profile.ui.ProfileFragment$initRecyclerView$1$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                return Boolean.valueOf(this.this$0.toStudentAuthenticate());
            }
        });
        profileAdapter.setToProfilePostClickListener(new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.ProfileFragment$initRecyclerView$1$3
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
                ProfilePostActivity.Companion.start$default(ProfilePostActivity.INSTANCE, context, null, null, 6, null);
            }
        });
        profileAdapter.setOnProfileBannerItemClick(new Function1<String, Unit>() { // from class: com.tmall.campus.profile.ui.ProfileFragment$initRecyclerView$1$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Navigator navigator = Navigator.INSTANCE;
                Context context2 = context;
                Uri uri = Uri.parse(it);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
                Navigator.openPage$default(navigator, context2, uri, null, 4, null);
            }
        });
        profileAdapter.setOnModuleClickListener(new Function1<String, Unit>() { // from class: com.tmall.campus.profile.ui.ProfileFragment$initRecyclerView$1$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Navigator navigator = Navigator.INSTANCE;
                Context context2 = context;
                Uri uri = Uri.parse(it);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
                Navigator.openPage$default(navigator, context2, uri, null, 4, null);
            }
        });
        profileAdapter.setOnToolsClickListener(new Function1<String, Unit>() { // from class: com.tmall.campus.profile.ui.ProfileFragment$initRecyclerView$1$6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Navigator navigator = Navigator.INSTANCE;
                Context context2 = context;
                Uri uri = Uri.parse(it);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
                Navigator.openPage$default(navigator, context2, uri, null, 4, null);
            }
        });
        profileAdapter.setOnOrderClickListener(new Function1<String, Unit>() { // from class: com.tmall.campus.profile.ui.ProfileFragment$initRecyclerView$1$7
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Navigator navigator = Navigator.INSTANCE;
                Context context2 = context;
                Uri uri = Uri.parse(it);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
                Navigator.openPage$default(navigator, context2, uri, null, 4, null);
            }
        });
        profileAdapter.setOnViewAllOrderClickListener(new Function1<String, Unit>() { // from class: com.tmall.campus.profile.ui.ProfileFragment$initRecyclerView$1$8
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Navigator navigator = Navigator.INSTANCE;
                Context context2 = context;
                Uri uri = Uri.parse(it);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
                Navigator.openPage$default(navigator, context2, uri, null, 4, null);
            }
        });
        profileAdapter.setOnSaveMoneyClickListener(new Function1<String, Unit>() { // from class: com.tmall.campus.profile.ui.ProfileFragment$initRecyclerView$1$9
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Navigator navigator = Navigator.INSTANCE;
                Context context2 = context;
                Uri uri = Uri.parse(it);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
                Navigator.openPage$default(navigator, context2, uri, null, 4, null);
            }
        });
        profileAdapter.setOnViewMoreClickListener(new Function1<String, Unit>() { // from class: com.tmall.campus.profile.ui.ProfileFragment$initRecyclerView$1$10
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Navigator navigator = Navigator.INSTANCE;
                Context context2 = context;
                Uri uri = Uri.parse(it);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
                Navigator.openPage$default(navigator, context2, uri, null, 4, null);
            }
        });
        profileAdapter.setOnMemberItemClickListener(new Function1<String, Unit>() { // from class: com.tmall.campus.profile.ui.ProfileFragment$initRecyclerView$1$11
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String uri) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                try {
                    Navigator navigator = Navigator.INSTANCE;
                    Context context2 = context;
                    Uri uri2 = Uri.parse(uri);
                    Intrinsics.checkNotNullExpressionValue(uri2, "parse(this)");
                    Navigator.openPage$default(navigator, context2, uri2, null, 4, null);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        this.profileAdapter = profileAdapter;
        try {
            RecyclerView recyclerView = this.rvProfile;
            RecyclerView recyclerView2 = null;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvProfile");
                recyclerView = null;
            }
            recyclerView.setLayoutManager(new LinearLayoutManager(context) { // from class: com.tmall.campus.profile.ui.ProfileFragment.initRecyclerView.2
                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public void onLayoutChildren(@Nullable RecyclerView.Recycler recycler, @Nullable RecyclerView.State state) {
                    try {
                        super.onLayoutChildren(recycler, state);
                    } catch (Exception e) {
                        e.printStackTrace();
                        Logger.e$default(Logger.INSTANCE, "ProfileFragment", "onLayoutChildren:Exception：" + e.getMessage(), null, 4, null);
                    }
                }
            });
            RecyclerView recyclerView3 = this.rvProfile;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvProfile");
                recyclerView3 = null;
            }
            recyclerView3.setAdapter(this.profileAdapter);
            RecyclerView recyclerView4 = this.rvProfile;
            if (recyclerView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvProfile");
            } else {
                recyclerView2 = recyclerView4;
            }
            recyclerView2.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.tmall.campus.profile.ui.ProfileFragment.initRecyclerView.3
                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public void onScrolled(@NotNull RecyclerView recyclerView5, int dx, int dy) {
                    Intrinsics.checkNotNullParameter(recyclerView5, "recyclerView");
                    super.onScrolled(recyclerView5, dx, dy);
                    RecyclerView recyclerView6 = ProfileFragment.this.rvProfile;
                    if (recyclerView6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rvProfile");
                        recyclerView6 = null;
                    }
                    ProfileFragment.this.updateBgProductBanner(recyclerView6.computeVerticalScrollOffset());
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateBgProductBanner(int offset) {
        if (this.isRefreshHeadDragging) {
            return;
        }
        ImageView imageView = this.ivBg;
        ImageView imageView2 = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivBg");
            imageView = null;
        }
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = -offset;
        ImageView imageView3 = this.ivBg;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivBg");
        } else {
            imageView2 = imageView3;
        }
        imageView2.setLayoutParams(layoutParams2);
    }

    private final void registerHeaderPullEvent() {
        MainRefreshHeader mainRefreshHeader = this.refreshHeader;
        if (mainRefreshHeader == null) {
            return;
        }
        mainRefreshHeader.setOnScrollDistanceListener(new Function2<Integer, Integer, Unit>() { // from class: com.tmall.campus.profile.ui.ProfileFragment.registerHeaderPullEvent.1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo86887invoke(Integer num, Integer num2) {
                invoke(num.intValue(), num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i, int i2) {
                ProfileFragment.this.isRefreshHeadDragging = i != 0;
                float f = 1 + (i / ProfileFragment.this.adjustOffsetX);
                ProfileFragment profileFragment = ProfileFragment.this;
                ImageView imageView = profileFragment.ivBg;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivBg");
                    imageView = null;
                }
                profileFragment.scaleImageFromTopCenter(imageView, f);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void scaleImageFromTopCenter(ImageView imageView, float scaleFactor) {
        Drawable drawable = imageView.getDrawable();
        if (drawable == null || imageView.getWidth() == 0 || imageView.getHeight() == 0) {
            return;
        }
        float intrinsicWidth = drawable.getIntrinsicWidth();
        Matrix matrix = new Matrix();
        matrix.setScale(scaleFactor, scaleFactor, intrinsicWidth / 2, 0.0f);
        imageView.setImageMatrix(matrix);
        imageView.setScaleType(ImageView.ScaleType.MATRIX);
    }

    public final void updateUserInfo(UserInfo userInfo) {
        if (userInfo != null) {
            String avatarUrl = userInfo.getAvatarUrl();
            String defaultAvatar = (avatarUrl == null || StringsKt__StringsJVMKt.isBlank(avatarUrl)) ? UserCenter.INSTANCE.getDefaultAvatar() : userInfo.getAvatarUrl();
            TextView textView = null;
            if (defaultAvatar != null) {
                ImageView imageView = this.ivHeader;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivHeader");
                    imageView = null;
                }
                ImageViewExtensionsKt.load(imageView, defaultAvatar, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : R$drawable.avatar_placeholder, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : new GlideCircleBorderTransform(Resource.getDimens(R$dimen.dp_1), -1, 0.0f, 4, null), (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            }
            TextView textView2 = this.tvNickname;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvNickname");
            } else {
                textView = textView2;
            }
            String campusNickName = userInfo.getCampusNickName();
            if (campusNickName == null) {
                campusNickName = userInfo.getMidNickName();
            }
            textView.setText(campusNickName);
            updateProfileIcon(userInfo);
        }
    }

    public final void updateProfileIcon(UserInfo userInfo) {
        ImageView imageView = null;
        UserInfo.MemberInfo memberInfo = userInfo != null ? userInfo.getMemberInfo() : null;
        boolean z = memberInfo != null && Intrinsics.areEqual(memberInfo.getExpired(), Boolean.FALSE);
        if (z) {
            if (Intrinsics.areEqual(memberInfo != null ? memberInfo.getCardType() : null, "PREMIUM")) {
                ImageView imageView2 = this.ivBg;
                if (imageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivBg");
                    imageView2 = null;
                }
                imageView2.setImageResource(com.tmall.campus.profile.R$drawable.bg_paid_svip);
                ImageView imageView3 = this.ivMemberCode;
                if (imageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivMemberCode");
                    imageView3 = null;
                }
                imageView3.setImageResource(com.tmall.campus.profile.R$drawable.ic_member_code_svip);
                ImageView imageView4 = this.ivSetting;
                if (imageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivSetting");
                    imageView4 = null;
                }
                imageView4.setImageResource(com.tmall.campus.profile.R$drawable.ic_white_setting);
                ImageView imageView5 = this.ivMessage;
                if (imageView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivMessage");
                } else {
                    imageView = imageView5;
                }
                imageView.setImageResource(com.tmall.campus.profile.R$drawable.ic_white_message);
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    StatusBarUtil.INSTANCE.setStatusBarDarkTheme(activity, false);
                    return;
                }
                return;
            }
        }
        if (z) {
            if (Intrinsics.areEqual(memberInfo != null ? memberInfo.getCardType() : null, "BASIC")) {
                ImageView imageView6 = this.ivBg;
                if (imageView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivBg");
                    imageView6 = null;
                }
                imageView6.setImageResource(com.tmall.campus.profile.R$drawable.bg_paid_vip);
                ImageView imageView7 = this.ivMemberCode;
                if (imageView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivMemberCode");
                    imageView7 = null;
                }
                imageView7.setImageResource(com.tmall.campus.profile.R$drawable.ic_member_code_vip);
                ImageView imageView8 = this.ivSetting;
                if (imageView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivSetting");
                    imageView8 = null;
                }
                imageView8.setImageResource(com.tmall.campus.profile.R$drawable.ic_white_setting);
                ImageView imageView9 = this.ivMessage;
                if (imageView9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivMessage");
                } else {
                    imageView = imageView9;
                }
                imageView.setImageResource(com.tmall.campus.profile.R$drawable.ic_white_message);
                FragmentActivity activity2 = getActivity();
                if (activity2 != null) {
                    StatusBarUtil.INSTANCE.setStatusBarDarkTheme(activity2, false);
                    return;
                }
                return;
            }
        }
        if (userInfo != null && userInfo.isStudentOrSeniorAuthed()) {
            ImageView imageView10 = this.ivBg;
            if (imageView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivBg");
                imageView10 = null;
            }
            imageView10.setImageResource(com.tmall.campus.profile.R$drawable.bg_student_member);
            ImageView imageView11 = this.ivMemberCode;
            if (imageView11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivMemberCode");
                imageView11 = null;
            }
            imageView11.setImageResource(com.tmall.campus.profile.R$drawable.ic_member_code_authed);
            ImageView imageView12 = this.ivSetting;
            if (imageView12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivSetting");
                imageView12 = null;
            }
            imageView12.setImageResource(com.tmall.campus.profile.R$drawable.ic_black_setting);
            ImageView imageView13 = this.ivMessage;
            if (imageView13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivMessage");
            } else {
                imageView = imageView13;
            }
            imageView.setImageResource(com.tmall.campus.profile.R$drawable.ic_black_message);
            FragmentActivity activity3 = getActivity();
            if (activity3 != null) {
                StatusBarUtil.INSTANCE.setStatusBarDarkTheme(activity3, true);
                return;
            }
            return;
        }
        ImageView imageView14 = this.ivBg;
        if (imageView14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivBg");
            imageView14 = null;
        }
        imageView14.setImageResource(com.tmall.campus.profile.R$drawable.bg_mengxin_member);
        ImageView imageView15 = this.ivMemberCode;
        if (imageView15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivMemberCode");
            imageView15 = null;
        }
        imageView15.setImageResource(com.tmall.campus.profile.R$drawable.ic_member_code_unauth);
        ImageView imageView16 = this.ivSetting;
        if (imageView16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivSetting");
            imageView16 = null;
        }
        imageView16.setImageResource(com.tmall.campus.profile.R$drawable.ic_black_setting);
        ImageView imageView17 = this.ivMessage;
        if (imageView17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivMessage");
        } else {
            imageView = imageView17;
        }
        imageView.setImageResource(com.tmall.campus.profile.R$drawable.ic_black_message);
        FragmentActivity activity4 = getActivity();
        if (activity4 != null) {
            StatusBarUtil.INSTANCE.setStatusBarDarkTheme(activity4, true);
        }
    }

    private final void registerCampusChangeEvent() {
        LiveEventBus.Bus.observe$default(LiveEventBus.INSTANCE.m78653on(CampusInfo.class), this, null, false, new Observer() { // from class: com.tmall.campus.profile.ui.ProfileFragment$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ProfileFragment.registerCampusChangeEvent$lambda$20(this.f$0, (CampusInfo) obj);
            }
        }, 6, null);
    }

    public static final void registerCampusChangeEvent$lambda$20(ProfileFragment this$0, CampusInfo campusInfo) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        CoroutineExtensionsKt.launch$default(this$0, Dispatchers.getMain(), (CoroutineStart) null, new ProfileFragment$registerCampusChangeEvent$1$1(this$0, null), 2, (Object) null);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() throws IllegalAccessException, InstantiationException {
        super.onResume();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            BrightnessUtils.INSTANCE.restoreLastBrightness(activity);
            showInsertAdCache(activity);
            updateStatusBarByVipState();
        }
        View view = getView();
        if (view != null) {
            view.post(new Runnable() { // from class: com.tmall.campus.profile.ui.ProfileFragment$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    ProfileFragment.onResume$lambda$22(this.f$0);
                }
            });
        }
    }

    public static final void onResume$lambda$22(ProfileFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.tryShowPendingVipDialog();
    }

    public final void updateStatusBarByVipState() {
        UserInfo userInfo = this.lastUserInfo;
        UserInfo.MemberInfo memberInfo = userInfo != null ? userInfo.getMemberInfo() : null;
        boolean z = memberInfo != null && Intrinsics.areEqual(memberInfo.getExpired(), Boolean.FALSE) && (Intrinsics.areEqual(memberInfo.getCardType(), "PREMIUM") || Intrinsics.areEqual(memberInfo.getCardType(), "BASIC"));
        FragmentActivity activity = getActivity();
        if (activity != null) {
            StatusBarUtil.INSTANCE.setStatusBarDarkTheme(activity, !z);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.profile.ui.ProfileFragment$showInsertAd$1 */
    /* JADX INFO: compiled from: ProfileFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.ProfileFragment$showInsertAd$1", m86453f = "ProfileFragment.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_FEED_PACKET_UNTIL_EMPTY, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_AUDIOTRACK_SMOOTH_CLOCK}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C226621 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C226621(Context context, Continuation<? super C226621> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return ProfileFragment.this.new C226621(this.$context, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C226621) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:38:0x00b9 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            MainCoroutineDispatcher main;
            AnonymousClass3 anonymousClass3;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (AppInfo.INSTANCE.isFirstLaunch()) {
                    return Unit.INSTANCE;
                }
                InsertAdHandler insertAdHandler = InsertAdHandler.INSTANCE;
                if (insertAdHandler.getProfileShowState()) {
                    return Unit.INSTANCE;
                }
                String adid$default = CampusAd.getAdid$default(AdNode.MINEINSERT.getNode(), null, null, null, 14, null);
                if (adid$default != null && !StringsKt__StringsJVMKt.isBlank(adid$default)) {
                    FragmentActivity activity = ProfileFragment.this.getActivity();
                    if (activity != null) {
                        CampusAd.INSTANCE.show(activity, null, adid$default, (32 & 8) != 0 ? null : null, (32 & 16) != 0 ? null : activity.getSupportFragmentManager(), (32 & 32) != 0 ? null : null, (32 & 64) != 0 ? null : null);
                    }
                    insertAdHandler.recordProfileInsertAd();
                    return Unit.INSTANCE;
                }
                String adid$default2 = CampusAd.getAdid$default(null, AdConfigNode.MINEINSERT.getProgramNode(), null, null, 13, null);
                if (adid$default2 != null && !StringsKt__StringsJVMKt.isBlank(adid$default2)) {
                    CoroutineDispatcher io2 = Dispatchers.getIO();
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$context, null);
                    this.label = 1;
                    if (BuildersKt.withContext(io2, anonymousClass2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    main = Dispatchers.getMain();
                    anonymousClass3 = new AnonymousClass3(this.$context, ProfileFragment.this, null);
                    this.label = 2;
                    if (BuildersKt.withContext(main, anonymousClass3, this) == coroutine_suspended) {
                    }
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
                main = Dispatchers.getMain();
                anonymousClass3 = new AnonymousClass3(this.$context, ProfileFragment.this, null);
                this.label = 2;
                if (BuildersKt.withContext(main, anonymousClass3, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.tmall.campus.profile.ui.ProfileFragment$showInsertAd$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: ProfileFragment.kt */
        @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.ProfileFragment$showInsertAd$1$2", m86453f = "ProfileFragment.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DEMUX_NONBLOCK_READ}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Context $context;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(Context context, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$context = context;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new AnonymousClass2(this.$context, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    TakuInsertAdManager takuInsertAdManager = TakuInsertAdManager.INSTANCE;
                    String programNode = AdConfigNode.MINEINSERT.getProgramNode();
                    Context context = this.$context;
                    this.label = 1;
                    if (takuInsertAdManager.preloadNativeInsertAd(programNode, context, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                InsertAdHandler.INSTANCE.recordProfileInsertAd();
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.tmall.campus.profile.ui.ProfileFragment$showInsertAd$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: ProfileFragment.kt */
        @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.ProfileFragment$showInsertAd$1$3", m86453f = "ProfileFragment.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
        public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Context $context;
            int label;
            final /* synthetic */ ProfileFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(Context context, ProfileFragment profileFragment, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.$context = context;
                this.this$0 = profileFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new AnonymousClass3(this.$context, this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (InsertAdHandler.INSTANCE.getCurrentItem() == TabSorted.PROFILE.getSorted()) {
                    TakuInsertAdManager.INSTANCE.showInsertAdCache(AdConfigNode.MINEINSERT.getProgramNode(), this.$context);
                    this.this$0.showAdSuccess = true;
                }
                return Unit.INSTANCE;
            }
        }
    }

    public final void showInsertAd(Context context) {
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C226621(context, null), 2, (Object) null);
    }

    public final void showInsertAdCache(Context context) {
        if (this.showAdSuccess || InsertAdHandler.INSTANCE.getCurrentItem() != TabSorted.PROFILE.getSorted()) {
            return;
        }
        TakuInsertAdManager takuInsertAdManager = TakuInsertAdManager.INSTANCE;
        ConcurrentHashMap<String, ATInterstitial> insertAdCache = takuInsertAdManager.getInsertAdCache();
        AdConfigNode adConfigNode = AdConfigNode.MINEINSERT;
        if (insertAdCache.containsKey(adConfigNode.getProgramNode())) {
            takuInsertAdManager.showInsertAdCache(adConfigNode.getProgramNode(), context);
            this.showAdSuccess = true;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    @NotNull
    /* JADX INFO: renamed from: getPageName */
    public String getWebTitle() {
        return "Page_Mine";
    }

    public final void showGetVipDialogWhenFragmentAppear(ProfileFrameworkV2Info.MemberBenefitNew memberBenefitNew) {
        ProfileFrameworkV2Info.MemberInfo memberInfo;
        String cardType;
        if (memberBenefitNew == null || (memberInfo = memberBenefitNew.getMemberInfo()) == null || (cardType = memberInfo.getCardType()) == null || !GetVipDialog.INSTANCE.shouldShow(cardType, memberInfo.getExpired())) {
            return;
        }
        this.pendingVipDialogData = memberBenefitNew;
        tryShowPendingVipDialog();
    }

    public final void tryShowPendingVipDialog() {
        ProfileFrameworkV2Info.MemberBenefitNew memberBenefitNew;
        ProfileFrameworkV2Info.MemberInfo memberInfo;
        String cardType;
        if (this.isVipDialogShown || !FragmentExtensionsKt.isAlive(this) || getParentFragmentManager().isStateSaved() || getParentFragmentManager().findFragmentByTag("GetVipDialog") != null || InsertAdHandler.INSTANCE.getCurrentItem() != TabSorted.PROFILE.getSorted() || (memberBenefitNew = this.pendingVipDialogData) == null || (memberInfo = memberBenefitNew.getMemberInfo()) == null || (cardType = memberInfo.getCardType()) == null) {
            return;
        }
        GetVipDialog.Companion companion = GetVipDialog.INSTANCE;
        if (companion.shouldShow(cardType, memberInfo.getExpired())) {
            final ProfileFrameworkV2Info.MemberBenefitNew memberBenefitNew2 = this.pendingVipDialogData;
            this.pendingVipDialogData = null;
            final GetVipDialog getVipDialogNewInstance = companion.newInstance(cardType, memberInfo.getExpireTime());
            getVipDialogNewInstance.setOnVipBgBottomClickListener(new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.ProfileFragment$tryShowPendingVipDialog$1$1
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
                    INavigator iNavigator;
                    String strResolveViewJumpUrl = PaidVipView.Companion.resolveViewJumpUrl(memberBenefitNew2);
                    if (strResolveViewJumpUrl == null || StringsKt__StringsJVMKt.isBlank(strResolveViewJumpUrl) || (iNavigator = (INavigator) DRouter.build(INavigator.class).getService(new Object[0])) == null) {
                        return;
                    }
                    Context context = getVipDialogNewInstance.getContext();
                    Uri uri = Uri.parse(strResolveViewJumpUrl);
                    Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
                    iNavigator.openPage(context, uri);
                }
            });
            FragmentManager parentFragmentManager = getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "getParentFragmentManager(...)");
            getVipDialogNewInstance.show(parentFragmentManager, "GetVipDialog");
            this.isVipDialogShown = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stopRefresh() {
        hideLoading();
        SmartRefreshLayout smartRefreshLayout = this.smartRefresh;
        SmartRefreshLayout smartRefreshLayout2 = null;
        if (smartRefreshLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("smartRefresh");
            smartRefreshLayout = null;
        }
        if (smartRefreshLayout.isRefreshing()) {
            SmartRefreshLayout smartRefreshLayout3 = this.smartRefresh;
            if (smartRefreshLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("smartRefresh");
            } else {
                smartRefreshLayout2 = smartRefreshLayout3;
            }
            smartRefreshLayout2.finishRefresh();
        }
    }

    public final void updateProfileView(List<ProfileRecyclerItem> profileList, ProfileFrameworkV2Info.SocialInfo socialInfo) {
        ProfileAdapter profileAdapter = this.profileAdapter;
        if (profileAdapter != null) {
            profileAdapter.setSocialInfo(socialInfo);
        }
        ProfileAdapter profileAdapter2 = this.profileAdapter;
        if (profileAdapter2 != null) {
            profileAdapter2.setData(profileList);
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    @Nullable
    public ViewGroup getStateViewContainer() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            return (ViewGroup) activity.findViewById(R$id.cl_loading);
        }
        return null;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment, com.tmall.campus.ui.widget.StateView.Refresher
    @Nullable
    public Object refresh(boolean z, @NotNull Continuation<? super Unit> continuation) {
        Object objRefreshProfileFragment = getProfileViewModel().refreshProfileFragment(continuation);
        return objRefreshProfileFragment == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRefreshProfileFragment : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.tmall.campus.profile.ui.ProfileFragment$startWork$1 */
    /* JADX INFO: compiled from: ProfileFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.ProfileFragment$startWork$1", m86453f = "ProfileFragment.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_FRAME_DROPPING_TERMINATED_DTS, 634}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C226631 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C226631(Continuation<? super C226631> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return ProfileFragment.this.new C226631(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C226631) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BaseFragment.showLoading$default(ProfileFragment.this, null, null, null, null, null, null, null, ScanResult.TX_POWER_NOT_PRESENT, null);
                ProfileViewModel profileViewModel = ProfileFragment.this.getProfileViewModel();
                this.label = 1;
                if (profileViewModel.loadProfilePageFrameworkInfoCache(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            ProfileFragment profileFragment = ProfileFragment.this;
            this.label = 2;
            if (profileFragment.refresh(true, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void startWork() {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getMain(), null, new C226631(null), 2, null);
    }
}
