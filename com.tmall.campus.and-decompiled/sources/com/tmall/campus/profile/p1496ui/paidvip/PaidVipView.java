package com.tmall.campus.profile.p1496ui.paidvip;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.didi.drouter.api.DRouter;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.profile.R$drawable;
import com.tmall.campus.profile.R$id;
import com.tmall.campus.profile.R$layout;
import com.tmall.campus.profile.R$string;
import com.tmall.campus.profile.bean.ProfileFrameworkV2Info;
import com.tmall.campus.route.INavigator;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.user.biz.UserInfo;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PaidVipView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000 X2\u00020\u0001:\u0001XB%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u000e\u00104\u001a\u0002052\u0006\u00106\u001a\u00020!J\b\u00107\u001a\u000205H\u0002J \u00108\u001a\u0002032\u0006\u00106\u001a\u0002092\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020\u0007H\u0002J \u0010=\u001a\u0002032\u0006\u00106\u001a\u0002092\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020\u0007H\u0002J \u0010>\u001a\u0002032\u0006\u00106\u001a\u0002092\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020\u0007H\u0002J\"\u0010?\u001a\u0004\u0018\u0001032\u0006\u00106\u001a\u0002092\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020\u0007H\u0002J\u001c\u0010@\u001a\u0002052\b\u0010A\u001a\u0004\u0018\u00010;2\b\u0010B\u001a\u0004\u0018\u00010;H\u0002J\u0012\u0010C\u001a\u0002052\b\u0010B\u001a\u0004\u0018\u00010;H\u0002J\b\u0010D\u001a\u000205H\u0014J\b\u0010E\u001a\u000205H\u0014J\u0012\u0010F\u001a\u00020\u000e2\b\u0010G\u001a\u0004\u0018\u00010HH\u0002J\u0012\u0010I\u001a\u00020\u00102\b\u0010G\u001a\u0004\u0018\u00010HH\u0002J\u0012\u0010J\u001a\u00020\u00122\b\u0010G\u001a\u0004\u0018\u00010HH\u0002J\u0012\u0010K\u001a\u00020\u00142\b\u0010G\u001a\u0004\u0018\u00010HH\u0002J\u0012\u0010L\u001a\u0004\u0018\u00010;2\u0006\u00106\u001a\u000209H\u0002J\n\u0010M\u001a\u0004\u0018\u00010;H\u0002J\b\u0010N\u001a\u000205H\u0002J\b\u0010O\u001a\u000205H\u0002J\b\u0010P\u001a\u000205H\u0002J\b\u0010Q\u001a\u000205H\u0002J\b\u0010R\u001a\u000205H\u0002J\u001a\u0010S\u001a\u0002052\u0006\u00106\u001a\u00020!2\b\u0010G\u001a\u0004\u0018\u00010HH\u0002J\u001a\u0010T\u001a\u0002052\u0006\u0010U\u001a\u00020\u00162\b\u0010G\u001a\u0004\u0018\u00010HH\u0002J\u001a\u0010V\u001a\u0002052\u0006\u0010U\u001a\u00020\u00162\b\u0010G\u001a\u0004\u0018\u00010HH\u0002J\u0010\u0010W\u001a\u0002052\u0006\u0010U\u001a\u00020\u0016H\u0002R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010(\u001a\u0004\u0018\u00010)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b*\u0010+R\u000e\u0010.\u001a\u00020/X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020/X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020/X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u000203X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006Y"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/paidvip/PaidVipView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "benefitSpacing", "carouselHelpers", "", "Lcom/tmall/campus/profile/ui/paidvip/BenefitCarouselHelper;", "currentCampusMallTheme", "Lcom/tmall/campus/profile/ui/paidvip/CampusMallTheme;", "currentDailyCouponTheme", "Lcom/tmall/campus/profile/ui/paidvip/DailyCouponTheme;", "currentExclusiveTheme", "Lcom/tmall/campus/profile/ui/paidvip/ExclusiveTheme;", "currentOtherBenefitsTheme", "Lcom/tmall/campus/profile/ui/paidvip/OtherBenefitsTheme;", "isMoveLineAnimationEnabled", "", "ivActionRight", "Landroid/widget/ImageView;", "ivAuthIcon", "ivAuthTriple", "ivLevelIcon", "ivMember", "llAuth", "Landroid/widget/LinearLayout;", "llBenefits", "memberBenefitNew", "Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$MemberBenefitNew;", "moveLineAnimator", "Landroid/animation/ObjectAnimator;", "moveLineJob", "Lkotlinx/coroutines/Job;", "moveLinePaddingLeft", "moveLinePaddingRight", "navigator", "Lcom/tmall/campus/route/INavigator;", "getNavigator", "()Lcom/tmall/campus/route/INavigator;", "navigator$delegate", "Lkotlin/Lazy;", "tvAction", "Landroid/widget/TextView;", "tvAuth", "tvExpireInfo", "vMoveLine", "Landroid/view/View;", "bindData", "", "data", "cancelMoveLineAnimation", "createCampusMallView", "Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$BenefitSection;", "moduleType", "", "position", "createDailyCouponView", "createExclusiveView", "createOtherBenefitsView", "handleBenefitItemClick", "itemJumpUrl", "sectionJumpUrl", "handleSectionClick", "onAttachedToWindow", "onDetachedFromWindow", "resolveCampusMallTheme", "memberInfo", "Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$MemberInfo;", "resolveDailyCouponTheme", "resolveExclusiveTheme", "resolveOtherBenefitsTheme", "resolveSectionJumpUrl", "resolveViewJumpUrl", "scheduleMoveLineAnimation", "setupClickListeners", "startAllCarousels", "startMoveLineAnimation", "stopAllCarousels", "updateBenefits", "updateBgAndBottom", "isMemberActive", "updateMemberInfo", "updateMoveLineAnimation", "Companion", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nPaidVipView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaidVipView.kt\ncom/tmall/campus/profile/ui/paidvip/PaidVipView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,851:1\n1#2:852\n766#3:853\n857#3,2:854\n1855#3,2:856\n1864#3,3:858\n1855#3,2:863\n1855#3,2:865\n1855#3,2:867\n29#4:861\n29#4:862\n*S KotlinDebug\n*F\n+ 1 PaidVipView.kt\ncom/tmall/campus/profile/ui/paidvip/PaidVipView\n*L\n300#1:853\n300#1:854,2\n307#1:856,2\n319#1:858,3\n827#1:863,2\n834#1:865,2\n848#1:867,2\n737#1:861\n749#1:862\n*E\n"})
public final class PaidVipView extends ConstraintLayout {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public final int benefitSpacing;

    @NotNull
    public final List<BenefitCarouselHelper> carouselHelpers;

    @NotNull
    public CampusMallTheme currentCampusMallTheme;

    @NotNull
    public DailyCouponTheme currentDailyCouponTheme;

    @NotNull
    public ExclusiveTheme currentExclusiveTheme;

    @NotNull
    public OtherBenefitsTheme currentOtherBenefitsTheme;
    public boolean isMoveLineAnimationEnabled;

    @NotNull
    public final ImageView ivActionRight;

    @NotNull
    public final ImageView ivAuthIcon;

    @NotNull
    public final ImageView ivAuthTriple;

    @NotNull
    public final ImageView ivLevelIcon;

    @NotNull
    public final ImageView ivMember;

    @NotNull
    public final LinearLayout llAuth;

    @NotNull
    public final LinearLayout llBenefits;

    @Nullable
    public ProfileFrameworkV2Info.MemberBenefitNew memberBenefitNew;

    @Nullable
    public ObjectAnimator moveLineAnimator;

    @Nullable
    public Job moveLineJob;
    public final int moveLinePaddingLeft;
    public final int moveLinePaddingRight;

    /* JADX INFO: renamed from: navigator$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy navigator;

    @NotNull
    public final TextView tvAction;

    @NotNull
    public final TextView tvAuth;

    @NotNull
    public final TextView tvExpireInfo;

    @NotNull
    public final View vMoveLine;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PaidVipView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PaidVipView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ PaidVipView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PaidVipView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.navigator = LazyKt__LazyJVMKt.lazy(new Function0<INavigator>() { // from class: com.tmall.campus.profile.ui.paidvip.PaidVipView$navigator$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final INavigator invoke() {
                return (INavigator) DRouter.build(INavigator.class).getService(new Object[0]);
            }
        });
        this.benefitSpacing = (int) Resource.getDimens(R$dimen.dp_8);
        this.currentDailyCouponTheme = DailyCouponTheme.UNAUTHED;
        this.currentCampusMallTheme = CampusMallTheme.UNAUTHED;
        this.currentExclusiveTheme = ExclusiveTheme.UNAUTHED;
        this.currentOtherBenefitsTheme = OtherBenefitsTheme.UNAUTHED;
        this.carouselHelpers = new ArrayList();
        this.moveLinePaddingLeft = (int) Resource.getDimens(R$dimen.dp_8);
        this.moveLinePaddingRight = (int) Resource.getDimens(R$dimen.dp_12);
        LayoutInflater.from(context).inflate(R$layout.layout_paid_vip_view, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R$id.iv_level_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.ivLevelIcon = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.tv_expire_info);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tvExpireInfo = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.ll_benefits);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.llBenefits = (LinearLayout) viewFindViewById3;
        View viewFindViewById4 = findViewById(R$id.tv_action);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.tvAction = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R$id.iv_action_right);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.ivActionRight = (ImageView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R$id.iv_member);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.ivMember = (ImageView) viewFindViewById6;
        View viewFindViewById7 = findViewById(R$id.ll_auth);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.llAuth = (LinearLayout) viewFindViewById7;
        View viewFindViewById8 = findViewById(R$id.tv_auth);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.tvAuth = (TextView) viewFindViewById8;
        View viewFindViewById9 = findViewById(R$id.iv_auth_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.ivAuthIcon = (ImageView) viewFindViewById9;
        View viewFindViewById10 = findViewById(R$id.iv_auth_triple);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.ivAuthTriple = (ImageView) viewFindViewById10;
        View viewFindViewById11 = findViewById(R$id.v_move_line);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.vMoveLine = viewFindViewById11;
        setClipChildren(false);
        setClipToPadding(false);
        setupClickListeners();
    }

    /* JADX INFO: compiled from: PaidVipView.kt */
    @Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¨\u0006\u0007"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/paidvip/PaidVipView$Companion;", "", "()V", "resolveViewJumpUrl", "", "data", "Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$MemberBenefitNew;", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nPaidVipView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaidVipView.kt\ncom/tmall/campus/profile/ui/paidvip/PaidVipView$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,851:1\n1#2:852\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x006c  */
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final String resolveViewJumpUrl(@Nullable ProfileFrameworkV2Info.MemberBenefitNew data) {
            ProfileFrameworkV2Info.BenefitSection benefitSection;
            String jumpUrl;
            if (data == null) {
                return null;
            }
            String jumpUrl2 = data.getJumpUrl();
            if (jumpUrl2 != null) {
                if (!(!StringsKt__StringsJVMKt.isBlank(jumpUrl2))) {
                    jumpUrl2 = null;
                }
                if (jumpUrl2 != null) {
                    return jumpUrl2;
                }
            }
            Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.m86450to("dailyCoupon", data.getDailyCoupon()), TuplesKt.m86450to("campusMall", data.getCampusMall()), TuplesKt.m86450to("exclusivePrivilege", data.getExclusivePrivilege()), TuplesKt.m86450to("otherBenefits", data.getOtherBenefits()));
            List<String> moduleSorts = data.getModuleSorts();
            if (moduleSorts != null) {
                Iterator<T> it = moduleSorts.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        benefitSection = null;
                        break;
                    }
                    benefitSection = (ProfileFrameworkV2Info.BenefitSection) mapMapOf.get((String) it.next());
                    if (benefitSection != null) {
                        break;
                    }
                }
                if (benefitSection == null) {
                    benefitSection = (ProfileFrameworkV2Info.BenefitSection) CollectionsKt___CollectionsKt.firstOrNull(CollectionsKt__CollectionsKt.listOfNotNull((Object[]) new ProfileFrameworkV2Info.BenefitSection[]{data.getDailyCoupon(), data.getCampusMall(), data.getExclusivePrivilege(), data.getOtherBenefits()}));
                }
            }
            if (benefitSection == null || (jumpUrl = benefitSection.getJumpUrl()) == null || !(!StringsKt__StringsJVMKt.isBlank(jumpUrl))) {
                return null;
            }
            return jumpUrl;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final INavigator getNavigator() {
        return (INavigator) this.navigator.getValue();
    }

    private final void setupClickListeners() {
        ViewExtensionsKt.setOnThrottleClickListener(this, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.paidvip.PaidVipView.setupClickListeners.1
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
                INavigator navigator;
                ProfileFrameworkV2Info.MemberBenefitNew memberBenefitNew;
                ProfileFrameworkV2Info.MemberInfo memberInfo;
                ProfileFrameworkV2Info.MemberBenefitNew memberBenefitNew2 = PaidVipView.this.memberBenefitNew;
                Logger.viewClick$default(Logger.INSTANCE, "Page_Mine", (((memberBenefitNew2 != null ? memberBenefitNew2.getMemberInfo() : null) == null || (memberBenefitNew = PaidVipView.this.memberBenefitNew) == null || (memberInfo = memberBenefitNew.getMemberInfo()) == null || !Intrinsics.areEqual(memberInfo.getExpired(), Boolean.FALSE)) ? BlockEnum.PAID_VIP_UNLOCK : BlockEnum.PAID_VIP_MORE_BENEFITS).getBlock(), null, 4, null);
                String strResolveViewJumpUrl = PaidVipView.this.resolveViewJumpUrl();
                if (strResolveViewJumpUrl == null || strResolveViewJumpUrl.length() == 0 || (navigator = PaidVipView.this.getNavigator()) == null) {
                    return;
                }
                Context context = PaidVipView.this.getContext();
                Uri uri = Uri.parse(strResolveViewJumpUrl);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
                navigator.openPage(context, uri);
            }
        });
    }

    public final void bindData(@NotNull ProfileFrameworkV2Info.MemberBenefitNew data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.memberBenefitNew = data;
        boolean z = data.getMemberInfo() != null && Intrinsics.areEqual(data.getMemberInfo().getExpired(), Boolean.FALSE);
        ProfileFrameworkV2Info.MemberInfo memberInfo = data.getMemberInfo();
        this.currentDailyCouponTheme = resolveDailyCouponTheme(memberInfo);
        this.currentCampusMallTheme = resolveCampusMallTheme(memberInfo);
        this.currentExclusiveTheme = resolveExclusiveTheme(memberInfo);
        this.currentOtherBenefitsTheme = resolveOtherBenefitsTheme(memberInfo);
        updateBgAndBottom(z, memberInfo);
        updateMemberInfo(z, memberInfo);
        updateBenefits(data, memberInfo);
        updateMoveLineAnimation(z);
    }

    public final DailyCouponTheme resolveDailyCouponTheme(ProfileFrameworkV2Info.MemberInfo memberInfo) {
        boolean z = memberInfo != null && Intrinsics.areEqual(memberInfo.getExpired(), Boolean.FALSE);
        if (z) {
            if (Intrinsics.areEqual(memberInfo != null ? memberInfo.getCardType() : null, "PREMIUM")) {
                return DailyCouponTheme.SVIP;
            }
        }
        if (z) {
            if (Intrinsics.areEqual(memberInfo != null ? memberInfo.getCardType() : null, "BASIC")) {
                return DailyCouponTheme.VIP;
            }
        }
        UserInfo value = UserCenter.INSTANCE.getUserLiveData().getValue();
        return (value == null || !value.isStudentOrSeniorAuthed()) ? DailyCouponTheme.UNAUTHED : DailyCouponTheme.AUTHED;
    }

    public final CampusMallTheme resolveCampusMallTheme(ProfileFrameworkV2Info.MemberInfo memberInfo) {
        boolean z = memberInfo != null && Intrinsics.areEqual(memberInfo.getExpired(), Boolean.FALSE);
        if (z) {
            if (Intrinsics.areEqual(memberInfo != null ? memberInfo.getCardType() : null, "PREMIUM")) {
                return CampusMallTheme.SVIP;
            }
        }
        if (z) {
            if (Intrinsics.areEqual(memberInfo != null ? memberInfo.getCardType() : null, "BASIC")) {
                return CampusMallTheme.VIP;
            }
        }
        UserInfo value = UserCenter.INSTANCE.getUserLiveData().getValue();
        return (value == null || !value.isStudentOrSeniorAuthed()) ? CampusMallTheme.UNAUTHED : CampusMallTheme.AUTHED;
    }

    public final ExclusiveTheme resolveExclusiveTheme(ProfileFrameworkV2Info.MemberInfo memberInfo) {
        if (memberInfo != null && Intrinsics.areEqual(memberInfo.getExpired(), Boolean.FALSE)) {
            if (Intrinsics.areEqual(memberInfo != null ? memberInfo.getCardType() : null, "PREMIUM")) {
                return ExclusiveTheme.SVIP;
            }
        }
        UserInfo value = UserCenter.INSTANCE.getUserLiveData().getValue();
        return (value == null || !value.isStudentOrSeniorAuthed()) ? ExclusiveTheme.UNAUTHED : ExclusiveTheme.AUTHED;
    }

    public final OtherBenefitsTheme resolveOtherBenefitsTheme(ProfileFrameworkV2Info.MemberInfo memberInfo) {
        boolean z = memberInfo != null && Intrinsics.areEqual(memberInfo.getExpired(), Boolean.FALSE);
        if (z) {
            if (Intrinsics.areEqual(memberInfo != null ? memberInfo.getCardType() : null, "PREMIUM")) {
                return OtherBenefitsTheme.SVIP;
            }
        }
        if (z) {
            if (Intrinsics.areEqual(memberInfo != null ? memberInfo.getCardType() : null, "BASIC")) {
                return OtherBenefitsTheme.VIP;
            }
        }
        UserInfo value = UserCenter.INSTANCE.getUserLiveData().getValue();
        return (value == null || !value.isStudentOrSeniorAuthed()) ? OtherBenefitsTheme.UNAUTHED : OtherBenefitsTheme.AUTHED;
    }

    public final void updateMemberInfo(boolean isMemberActive, ProfileFrameworkV2Info.MemberInfo memberInfo) {
        String expireTime;
        Date date;
        if (isMemberActive) {
            String str = null;
            String cardType = memberInfo != null ? memberInfo.getCardType() : null;
            if (Intrinsics.areEqual(cardType, "PREMIUM")) {
                this.ivLevelIcon.setImageResource(R$drawable.ic_svip_name);
            } else if (Intrinsics.areEqual(cardType, "BASIC")) {
                this.ivLevelIcon.setImageResource(R$drawable.ic_vip_name);
            }
            ViewExtensionsKt.visible(this.ivLevelIcon);
            try {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
                SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy.MM.dd", Locale.getDefault());
                if (memberInfo != null && (expireTime = memberInfo.getExpireTime()) != null && (date = simpleDateFormat.parse(expireTime)) != null) {
                    str = simpleDateFormat2.format(date);
                }
            } catch (Exception unused) {
            }
            TextView textView = this.tvExpireInfo;
            Context context = getContext();
            int i = R$string.paid_vip_expire_date;
            Object[] objArr = new Object[1];
            if (str == null) {
                str = "";
            }
            objArr[0] = str;
            textView.setText(context.getString(i, objArr));
            ViewExtensionsKt.visible(this.tvExpireInfo);
            ViewExtensionsKt.gone(this.ivMember);
            ViewExtensionsKt.gone(this.llAuth);
            ViewExtensionsKt.gone(this.ivAuthTriple);
            return;
        }
        ViewExtensionsKt.gone(this.ivLevelIcon);
        ViewExtensionsKt.gone(this.tvExpireInfo);
        ViewExtensionsKt.visible(this.ivMember);
        ViewExtensionsKt.visible(this.llAuth);
        ViewExtensionsKt.visible(this.ivAuthTriple);
        this.tvAuth.setText(getContext().getString(R$string.paid_vip_unlock_privilege));
        this.ivAuthIcon.setImageResource(0);
        if (UserCenter.INSTANCE.isStudentOrSeniorAuthed()) {
            this.ivMember.setImageResource(R$drawable.ic_member_auth);
            this.llAuth.setBackgroundResource(R$drawable.bg_auth_collage_btn);
            this.ivAuthTriple.setImageResource(R$drawable.ic_auth_collage_triple);
        } else {
            this.ivMember.setImageResource(R$drawable.ic_member_not_auth);
            this.llAuth.setBackgroundResource(R$drawable.bg_auth_btn);
            this.ivAuthTriple.setImageResource(R$drawable.ic_auth_triple);
        }
    }

    public final void updateBgAndBottom(boolean isMemberActive, ProfileFrameworkV2Info.MemberInfo memberInfo) {
        if (isMemberActive) {
            this.tvAction.setText(getContext().getString(R$string.paid_vip_claim_benefits));
            if (Intrinsics.areEqual(memberInfo != null ? memberInfo.getCardType() : null, "PREMIUM")) {
                this.tvAction.setTextColor(-1844481);
                this.ivActionRight.setImageResource(R$drawable.ic_e3daff_right_arrow);
                setBackgroundResource(R$drawable.bg_paid_vip_border);
            } else {
                this.tvAction.setTextColor(-4390);
                this.ivActionRight.setImageResource(R$drawable.ic_gold_right_arrow);
                setBackgroundResource(R$drawable.bg_paid_vip_border);
            }
        } else {
            this.tvAction.setText(getContext().getString(R$string.paid_vip_more_benefits));
            this.tvAction.setTextColor(-1);
            this.ivActionRight.setImageResource(com.tmall.campus.p1499ui.R$drawable.ic_right_arrow);
            if (UserCenter.INSTANCE.isStudentOrSeniorAuthed()) {
                setBackgroundResource(R$drawable.bg_rec_ff4669_ff738e);
            } else {
                setBackgroundResource(R$drawable.bg_rec_ffa3a7b3_to_ff7b859b);
            }
        }
        ViewExtensionsKt.visible(this.tvAction);
        ViewExtensionsKt.visible(this.ivActionRight);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void updateBenefits(ProfileFrameworkV2Info.MemberBenefitNew data, ProfileFrameworkV2Info.MemberInfo memberInfo) {
        Collection<String> moduleSorts;
        View viewCreateCampusMallView;
        ProfileFrameworkV2Info.BenefitSection campusMall;
        ProfileFrameworkV2Info.BenefitSection dailyCoupon;
        ProfileFrameworkV2Info.BenefitSection exclusivePrivilege;
        ProfileFrameworkV2Info.BenefitSection otherBenefits;
        stopAllCarousels();
        this.llBenefits.removeAllViews();
        if (Intrinsics.areEqual(memberInfo != null ? memberInfo.getCardType() : null, "BASIC")) {
            List<String> moduleSorts2 = data.getModuleSorts();
            if (moduleSorts2 != null) {
                moduleSorts = new ArrayList();
                for (Object obj : moduleSorts2) {
                    if (!Intrinsics.areEqual((String) obj, "exclusivePrivilege")) {
                        moduleSorts.add(obj);
                    }
                }
            } else {
                moduleSorts = null;
            }
        } else {
            moduleSorts = data.getModuleSorts();
        }
        ArrayList arrayList = new ArrayList();
        if (moduleSorts != null) {
            for (String str : moduleSorts) {
                switch (str.hashCode()) {
                    case -737222765:
                        viewCreateCampusMallView = (str.equals("campusMall") && (campusMall = data.getCampusMall()) != null) ? createCampusMallView(campusMall, str, arrayList.size()) : null;
                        break;
                    case -709629025:
                        viewCreateCampusMallView = (str.equals("dailyCoupon") && (dailyCoupon = data.getDailyCoupon()) != null) ? createDailyCouponView(dailyCoupon, str, arrayList.size()) : null;
                        break;
                    case 604957107:
                        viewCreateCampusMallView = (str.equals("exclusivePrivilege") && (exclusivePrivilege = data.getExclusivePrivilege()) != null) ? createExclusiveView(exclusivePrivilege, str, arrayList.size()) : null;
                        break;
                    case 872526316:
                        viewCreateCampusMallView = (str.equals("otherBenefits") && (otherBenefits = data.getOtherBenefits()) != null) ? createOtherBenefitsView(otherBenefits, str, arrayList.size()) : null;
                        break;
                    default:
                        viewCreateCampusMallView = null;
                        break;
                }
                if (viewCreateCampusMallView != null) {
                    arrayList.add(viewCreateCampusMallView);
                }
            }
        }
        int i = 0;
        for (Object obj2 : arrayList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            View view = (View) obj2;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 == null) {
                layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            }
            layoutParams2.setMarginStart(this.benefitSpacing);
            if (i == arrayList.size() - 1) {
                layoutParams2.setMarginEnd(this.benefitSpacing);
            }
            this.llBenefits.addView(view, layoutParams2);
            i = i2;
        }
    }

    public final View createDailyCouponView(ProfileFrameworkV2Info.BenefitSection data, String moduleType, int position) {
        int i;
        ProfileFrameworkV2Info.BenefitItem benefitItem;
        ProfileFrameworkV2Info.BenefitItem benefitItem2;
        ProfileFrameworkV2Info.BenefitItem benefitItem3;
        List<ProfileFrameworkV2Info.BenefitItem> items = data.getItems();
        int size = items != null ? items.size() : 0;
        if (size >= 2) {
            i = R$layout.item_paid_vip_daily_coupon_2;
        } else {
            i = R$layout.item_paid_vip_daily_coupon_1;
        }
        View viewInflate = LayoutInflater.from(getContext()).inflate(i, (ViewGroup) this.llBenefits, false);
        DailyCouponTheme dailyCouponTheme = this.currentDailyCouponTheme;
        View viewFindViewById = viewInflate.findViewById(R$id.card_root);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        View viewFindViewById2 = viewInflate.findViewById(R$id.ll_card_root);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        View viewFindViewById3 = viewInflate.findViewById(R$id.iv_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        View viewFindViewById4 = viewInflate.findViewById(R$id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById4;
        ((CardView) viewFindViewById).setBackgroundResource(dailyCouponTheme.getCardBackgroundRes());
        ((ConstraintLayout) viewFindViewById2).setBackgroundResource(dailyCouponTheme.getCardBackgroundRes());
        textView.setTextColor(dailyCouponTheme.getTitleColor());
        ((ImageView) viewFindViewById3).setImageResource(dailyCouponTheme.getTitleIconRes());
        final String strResolveSectionJumpUrl = resolveSectionJumpUrl(data);
        Intrinsics.checkNotNull(viewInflate);
        ViewExtensionsKt.setOnThrottleClickListener(viewInflate, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.paidvip.PaidVipView.createDailyCouponView.1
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
                PaidVipView.this.handleSectionClick(strResolveSectionJumpUrl);
                Logger.viewClick$default(Logger.INSTANCE, "Page_Mine", BlockEnum.PAID_VIP_DAILY_COUPON.getBlock(), null, 4, null);
            }
        });
        String title = data.getTitle();
        if (title == null) {
            title = getContext().getString(R$string.paid_vip_daily_coupon_title);
        }
        textView.setText(title);
        if (size >= 2) {
            View viewFindViewById5 = viewInflate.findViewById(R$id.ll_coupon_item_1);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            final ConstraintLayout constraintLayout = (ConstraintLayout) viewFindViewById5;
            View viewFindViewById6 = viewInflate.findViewById(R$id.iv_product_1);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            final ImageView imageView = (ImageView) viewFindViewById6;
            View viewFindViewById7 = viewInflate.findViewById(R$id.tv_coupon_name_1);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            final TextView textView2 = (TextView) viewFindViewById7;
            View viewFindViewById8 = viewInflate.findViewById(R$id.tv_coupon_count_1);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
            final TextView textView3 = (TextView) viewFindViewById8;
            View viewFindViewById9 = viewInflate.findViewById(R$id.ll_coupon_item_2);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
            final ConstraintLayout constraintLayout2 = (ConstraintLayout) viewFindViewById9;
            View viewFindViewById10 = viewInflate.findViewById(R$id.iv_product_2);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
            final ImageView imageView2 = (ImageView) viewFindViewById10;
            View viewFindViewById11 = viewInflate.findViewById(R$id.tv_coupon_name_2);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
            final TextView textView4 = (TextView) viewFindViewById11;
            View viewFindViewById12 = viewInflate.findViewById(R$id.tv_coupon_count_2);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
            final TextView textView5 = (TextView) viewFindViewById12;
            constraintLayout.setBackgroundResource(dailyCouponTheme.getCouponItemBackgroundRes());
            constraintLayout2.setBackgroundResource(dailyCouponTheme.getCouponItemBackgroundRes());
            textView2.setTextColor(dailyCouponTheme.getCouponNameColor());
            textView4.setTextColor(dailyCouponTheme.getCouponNameColor());
            textView3.setTextColor(dailyCouponTheme.getCouponCountColor());
            textView5.setTextColor(dailyCouponTheme.getCouponCountColor());
            Function2<ProfileFrameworkV2Info.BenefitItem, ProfileFrameworkV2Info.BenefitItem, Unit> function2 = new Function2<ProfileFrameworkV2Info.BenefitItem, ProfileFrameworkV2Info.BenefitItem, Unit>() { // from class: com.tmall.campus.profile.ui.paidvip.PaidVipView$createDailyCouponView$bindDailyCouponGroup$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo86887invoke(ProfileFrameworkV2Info.BenefitItem benefitItem4, ProfileFrameworkV2Info.BenefitItem benefitItem5) {
                    invoke2(benefitItem4, benefitItem5);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@Nullable final ProfileFrameworkV2Info.BenefitItem benefitItem4, @Nullable final ProfileFrameworkV2Info.BenefitItem benefitItem5) {
                    String icon;
                    String title2;
                    String desc;
                    String title3;
                    String desc2;
                    String icon2;
                    ImageView imageView3 = imageView;
                    String str = "";
                    if (benefitItem4 == null || (icon = benefitItem4.getIcon()) == null) {
                        icon = "";
                    }
                    ImageViewExtensionsKt.load(imageView3, icon, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                    TextView textView6 = textView2;
                    if (benefitItem4 == null || (title2 = benefitItem4.getTitle()) == null) {
                        title2 = "";
                    }
                    textView6.setText(title2);
                    TextView textView7 = textView3;
                    if (benefitItem4 == null || (desc = benefitItem4.getDesc()) == null) {
                        desc = "";
                    }
                    textView7.setText(desc);
                    ConstraintLayout constraintLayout3 = constraintLayout;
                    final PaidVipView paidVipView = this;
                    final String str2 = strResolveSectionJumpUrl;
                    ViewExtensionsKt.setOnThrottleClickListener(constraintLayout3, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.paidvip.PaidVipView$createDailyCouponView$bindDailyCouponGroup$1.1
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
                            PaidVipView paidVipView2 = paidVipView;
                            ProfileFrameworkV2Info.BenefitItem benefitItem6 = benefitItem4;
                            paidVipView2.handleBenefitItemClick(benefitItem6 != null ? benefitItem6.getJumpUrl() : null, str2);
                            Logger.viewClick$default(Logger.INSTANCE, "Page_Mine", BlockEnum.PAID_VIP_DAILY_COUPON.getBlock(), null, 4, null);
                        }
                    });
                    ImageViewExtensionsKt.load(imageView2, (benefitItem5 == null || (icon2 = benefitItem5.getIcon()) == null) ? "" : icon2, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                    TextView textView8 = textView4;
                    if (benefitItem5 == null || (title3 = benefitItem5.getTitle()) == null) {
                        title3 = "";
                    }
                    textView8.setText(title3);
                    TextView textView9 = textView5;
                    if (benefitItem5 != null && (desc2 = benefitItem5.getDesc()) != null) {
                        str = desc2;
                    }
                    textView9.setText(str);
                    ConstraintLayout constraintLayout4 = constraintLayout2;
                    final PaidVipView paidVipView2 = this;
                    final String str3 = strResolveSectionJumpUrl;
                    ViewExtensionsKt.setOnThrottleClickListener(constraintLayout4, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.paidvip.PaidVipView$createDailyCouponView$bindDailyCouponGroup$1.2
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
                            PaidVipView paidVipView3 = paidVipView2;
                            ProfileFrameworkV2Info.BenefitItem benefitItem6 = benefitItem5;
                            paidVipView3.handleBenefitItemClick(benefitItem6 != null ? benefitItem6.getJumpUrl() : null, str3);
                            Logger.viewClick$default(Logger.INSTANCE, "Page_Mine", BlockEnum.PAID_VIP_DAILY_COUPON.getBlock(), null, 4, null);
                        }
                    });
                }
            };
            if (size > 2 && items != null) {
                BenefitCarouselHelper benefitCarouselHelper = new BenefitCarouselHelper(items, constraintLayout, constraintLayout2, function2);
                benefitCarouselHelper.bindFirstGroup();
                this.carouselHelpers.add(benefitCarouselHelper);
            } else if (items != null && (benefitItem2 = (ProfileFrameworkV2Info.BenefitItem) CollectionsKt___CollectionsKt.getOrNull(items, 0)) != null && (benefitItem3 = (ProfileFrameworkV2Info.BenefitItem) CollectionsKt___CollectionsKt.getOrNull(items, 1)) != null) {
                function2.mo86887invoke(benefitItem2, benefitItem3);
            }
            return viewInflate;
        }
        View viewFindViewById13 = viewInflate.findViewById(R$id.iv_coupon_bg);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        ImageView imageView3 = (ImageView) viewFindViewById13;
        View viewFindViewById14 = viewInflate.findViewById(R$id.tv_coupon_name);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        TextView textView6 = (TextView) viewFindViewById14;
        View viewFindViewById15 = viewInflate.findViewById(R$id.tv_coupon_count);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
        TextView textView7 = (TextView) viewFindViewById15;
        textView6.setTextColor(dailyCouponTheme.getCouponNameColor1());
        textView7.setTextColor(dailyCouponTheme.getCouponCountColor1());
        if (items == null || (benefitItem = (ProfileFrameworkV2Info.BenefitItem) CollectionsKt___CollectionsKt.getOrNull(items, 0)) == null) {
            return viewInflate;
        }
        String icon = benefitItem.getIcon();
        ImageViewExtensionsKt.load(imageView3, icon == null ? "" : icon, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
        String title2 = benefitItem.getTitle();
        if (title2 == null) {
            title2 = "";
        }
        textView6.setText(title2);
        String desc = benefitItem.getDesc();
        textView7.setText(desc != null ? desc : "");
        return viewInflate;
    }

    public final View createCampusMallView(ProfileFrameworkV2Info.BenefitSection data, String moduleType, int position) {
        int i;
        ProfileFrameworkV2Info.BenefitItem benefitItem;
        ProfileFrameworkV2Info.BenefitItem benefitItem2;
        ProfileFrameworkV2Info.BenefitItem benefitItem3;
        List<ProfileFrameworkV2Info.BenefitItem> items = data.getItems();
        int size = items != null ? items.size() : 0;
        if (size >= 2) {
            i = R$layout.item_paid_vip_campus_mall_2;
        } else {
            i = R$layout.item_paid_vip_campus_mall_1;
        }
        View viewInflate = LayoutInflater.from(getContext()).inflate(i, (ViewGroup) this.llBenefits, false);
        CampusMallTheme campusMallTheme = this.currentCampusMallTheme;
        View viewFindViewById = viewInflate.findViewById(R$id.card_root);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        View viewFindViewById2 = viewInflate.findViewById(R$id.ll_card_root);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        View viewFindViewById3 = viewInflate.findViewById(R$id.iv_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        View viewFindViewById4 = viewInflate.findViewById(R$id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById4;
        ((CardView) viewFindViewById).setBackgroundResource(campusMallTheme.getCardBackgroundRes());
        ((ConstraintLayout) viewFindViewById2).setBackgroundResource(campusMallTheme.getCardBackgroundRes());
        textView.setTextColor(campusMallTheme.getTitleColor());
        ((ImageView) viewFindViewById3).setImageResource(campusMallTheme.getTitleIconRes());
        final String strResolveSectionJumpUrl = resolveSectionJumpUrl(data);
        Intrinsics.checkNotNull(viewInflate);
        ViewExtensionsKt.setOnThrottleClickListener(viewInflate, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.paidvip.PaidVipView.createCampusMallView.1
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
                PaidVipView.this.handleSectionClick(strResolveSectionJumpUrl);
                Logger.viewClick$default(Logger.INSTANCE, "Page_Mine", BlockEnum.PAID_VIP_CAMPUS_MALL.getBlock(), null, 4, null);
            }
        });
        String title = data.getTitle();
        if (title == null) {
            title = getContext().getString(R$string.paid_vip_campus_mall_title);
        }
        textView.setText(title);
        if (size >= 2) {
            View viewFindViewById5 = viewInflate.findViewById(R$id.ll_coupon_item_1);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            final ConstraintLayout constraintLayout = (ConstraintLayout) viewFindViewById5;
            View viewFindViewById6 = viewInflate.findViewById(R$id.iv_product_1);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            final ImageView imageView = (ImageView) viewFindViewById6;
            View viewFindViewById7 = viewInflate.findViewById(R$id.tv_coupon_name_1);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            final TextView textView2 = (TextView) viewFindViewById7;
            View viewFindViewById8 = viewInflate.findViewById(R$id.tv_coupon_count_1);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
            final TextView textView3 = (TextView) viewFindViewById8;
            View viewFindViewById9 = viewInflate.findViewById(R$id.ll_coupon_item_2);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
            final ConstraintLayout constraintLayout2 = (ConstraintLayout) viewFindViewById9;
            View viewFindViewById10 = viewInflate.findViewById(R$id.iv_product_2);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
            final ImageView imageView2 = (ImageView) viewFindViewById10;
            View viewFindViewById11 = viewInflate.findViewById(R$id.tv_coupon_name_2);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
            final TextView textView4 = (TextView) viewFindViewById11;
            View viewFindViewById12 = viewInflate.findViewById(R$id.tv_coupon_count_2);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
            final TextView textView5 = (TextView) viewFindViewById12;
            constraintLayout.setBackgroundResource(campusMallTheme.getCouponItemBackgroundRes());
            constraintLayout2.setBackgroundResource(campusMallTheme.getCouponItemBackgroundRes());
            textView2.setTextColor(campusMallTheme.getCouponNameColor());
            textView4.setTextColor(campusMallTheme.getCouponNameColor());
            textView3.setTextColor(campusMallTheme.getCouponCountColor());
            textView5.setTextColor(campusMallTheme.getCouponCountColor());
            Function2<ProfileFrameworkV2Info.BenefitItem, ProfileFrameworkV2Info.BenefitItem, Unit> function2 = new Function2<ProfileFrameworkV2Info.BenefitItem, ProfileFrameworkV2Info.BenefitItem, Unit>() { // from class: com.tmall.campus.profile.ui.paidvip.PaidVipView$createCampusMallView$bindCampusMallGroup$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo86887invoke(ProfileFrameworkV2Info.BenefitItem benefitItem4, ProfileFrameworkV2Info.BenefitItem benefitItem5) {
                    invoke2(benefitItem4, benefitItem5);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@Nullable final ProfileFrameworkV2Info.BenefitItem benefitItem4, @Nullable final ProfileFrameworkV2Info.BenefitItem benefitItem5) {
                    String icon;
                    String title2;
                    String desc;
                    String title3;
                    String desc2;
                    String icon2;
                    ImageView imageView3 = imageView;
                    String str = "";
                    if (benefitItem4 == null || (icon = benefitItem4.getIcon()) == null) {
                        icon = "";
                    }
                    ImageViewExtensionsKt.load(imageView3, icon, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                    TextView textView6 = textView2;
                    if (benefitItem4 == null || (title2 = benefitItem4.getTitle()) == null) {
                        title2 = "";
                    }
                    textView6.setText(title2);
                    TextView textView7 = textView3;
                    if (benefitItem4 == null || (desc = benefitItem4.getDesc()) == null) {
                        desc = "";
                    }
                    textView7.setText(desc);
                    ConstraintLayout constraintLayout3 = constraintLayout;
                    final PaidVipView paidVipView = this;
                    final String str2 = strResolveSectionJumpUrl;
                    ViewExtensionsKt.setOnThrottleClickListener(constraintLayout3, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.paidvip.PaidVipView$createCampusMallView$bindCampusMallGroup$1.1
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
                            PaidVipView paidVipView2 = paidVipView;
                            ProfileFrameworkV2Info.BenefitItem benefitItem6 = benefitItem4;
                            paidVipView2.handleBenefitItemClick(benefitItem6 != null ? benefitItem6.getJumpUrl() : null, str2);
                            Logger.viewClick$default(Logger.INSTANCE, "Page_Mine", BlockEnum.PAID_VIP_CAMPUS_MALL.getBlock(), null, 4, null);
                        }
                    });
                    ImageViewExtensionsKt.load(imageView2, (benefitItem5 == null || (icon2 = benefitItem5.getIcon()) == null) ? "" : icon2, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                    TextView textView8 = textView4;
                    if (benefitItem5 == null || (title3 = benefitItem5.getTitle()) == null) {
                        title3 = "";
                    }
                    textView8.setText(title3);
                    TextView textView9 = textView5;
                    if (benefitItem5 != null && (desc2 = benefitItem5.getDesc()) != null) {
                        str = desc2;
                    }
                    textView9.setText(str);
                    ConstraintLayout constraintLayout4 = constraintLayout2;
                    final PaidVipView paidVipView2 = this;
                    final String str3 = strResolveSectionJumpUrl;
                    ViewExtensionsKt.setOnThrottleClickListener(constraintLayout4, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.paidvip.PaidVipView$createCampusMallView$bindCampusMallGroup$1.2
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
                            PaidVipView paidVipView3 = paidVipView2;
                            ProfileFrameworkV2Info.BenefitItem benefitItem6 = benefitItem5;
                            paidVipView3.handleBenefitItemClick(benefitItem6 != null ? benefitItem6.getJumpUrl() : null, str3);
                            Logger.viewClick$default(Logger.INSTANCE, "Page_Mine", BlockEnum.PAID_VIP_CAMPUS_MALL.getBlock(), null, 4, null);
                        }
                    });
                }
            };
            if (size > 2 && items != null) {
                BenefitCarouselHelper benefitCarouselHelper = new BenefitCarouselHelper(items, constraintLayout, constraintLayout2, function2);
                benefitCarouselHelper.bindFirstGroup();
                this.carouselHelpers.add(benefitCarouselHelper);
            } else if (items != null && (benefitItem2 = (ProfileFrameworkV2Info.BenefitItem) CollectionsKt___CollectionsKt.getOrNull(items, 0)) != null && (benefitItem3 = (ProfileFrameworkV2Info.BenefitItem) CollectionsKt___CollectionsKt.getOrNull(items, 1)) != null) {
                function2.mo86887invoke(benefitItem2, benefitItem3);
            }
            return viewInflate;
        }
        View viewFindViewById13 = viewInflate.findViewById(R$id.iv_coupon_bg);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        ImageView imageView3 = (ImageView) viewFindViewById13;
        View viewFindViewById14 = viewInflate.findViewById(R$id.tv_coupon_name);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        TextView textView6 = (TextView) viewFindViewById14;
        View viewFindViewById15 = viewInflate.findViewById(R$id.tv_coupon_count);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
        TextView textView7 = (TextView) viewFindViewById15;
        textView6.setTextColor(campusMallTheme.getCouponNameColor1());
        textView7.setTextColor(campusMallTheme.getCouponCountColor1());
        if (items == null || (benefitItem = (ProfileFrameworkV2Info.BenefitItem) CollectionsKt___CollectionsKt.getOrNull(items, 0)) == null) {
            return viewInflate;
        }
        String icon = benefitItem.getIcon();
        ImageViewExtensionsKt.load(imageView3, icon == null ? "" : icon, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : campusMallTheme.getMallOffRes(), (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
        String title2 = benefitItem.getTitle();
        if (title2 == null) {
            title2 = "";
        }
        textView6.setText(title2);
        String desc = benefitItem.getDesc();
        textView7.setText(desc != null ? desc : "");
        return viewInflate;
    }

    public final View createExclusiveView(ProfileFrameworkV2Info.BenefitSection data, String moduleType, int position) {
        int i;
        ProfileFrameworkV2Info.BenefitItem benefitItem;
        ProfileFrameworkV2Info.BenefitItem benefitItem2;
        ProfileFrameworkV2Info.BenefitItem benefitItem3;
        List<ProfileFrameworkV2Info.BenefitItem> items = data.getItems();
        int size = items != null ? items.size() : 0;
        if (size >= 2) {
            i = R$layout.item_paid_vip_exclusive_2;
        } else {
            i = R$layout.item_paid_vip_exclusive_1;
        }
        View viewInflate = LayoutInflater.from(getContext()).inflate(i, (ViewGroup) this.llBenefits, false);
        ExclusiveTheme exclusiveTheme = this.currentExclusiveTheme;
        View viewFindViewById = viewInflate.findViewById(R$id.card_root);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        View viewFindViewById2 = viewInflate.findViewById(R$id.ll_card_root);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        View viewFindViewById3 = viewInflate.findViewById(R$id.iv_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        ((CardView) viewFindViewById).setBackgroundResource(exclusiveTheme.getCardBackgroundRes());
        ((ConstraintLayout) viewFindViewById2).setBackgroundResource(exclusiveTheme.getCardBackgroundRes());
        ((ImageView) viewFindViewById3).setImageResource(exclusiveTheme.getTitleIconRes());
        final String strResolveSectionJumpUrl = resolveSectionJumpUrl(data);
        Intrinsics.checkNotNull(viewInflate);
        ViewExtensionsKt.setOnThrottleClickListener(viewInflate, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.paidvip.PaidVipView.createExclusiveView.1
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
                PaidVipView.this.handleSectionClick(strResolveSectionJumpUrl);
                Logger.viewClick$default(Logger.INSTANCE, "Page_Mine", BlockEnum.PAID_VIP_EXCLUSIVE_PRIVILEGE.getBlock(), null, 4, null);
            }
        });
        if (size >= 2) {
            View viewFindViewById4 = viewInflate.findViewById(R$id.ll_privilege_list);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            View viewFindViewById5 = viewInflate.findViewById(R$id.ll_privilege_item_1);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            final ConstraintLayout constraintLayout = (ConstraintLayout) viewFindViewById5;
            View viewFindViewById6 = viewInflate.findViewById(R$id.iv_privilege_icon_1);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            final ImageView imageView = (ImageView) viewFindViewById6;
            View viewFindViewById7 = viewInflate.findViewById(R$id.tv_privilege_name_1);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            final TextView textView = (TextView) viewFindViewById7;
            View viewFindViewById8 = viewInflate.findViewById(R$id.tv_privilege_desc_1);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
            final TextView textView2 = (TextView) viewFindViewById8;
            View viewFindViewById9 = viewInflate.findViewById(R$id.ll_privilege_item_2);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
            final ConstraintLayout constraintLayout2 = (ConstraintLayout) viewFindViewById9;
            View viewFindViewById10 = viewInflate.findViewById(R$id.iv_privilege_icon_2);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
            final ImageView imageView2 = (ImageView) viewFindViewById10;
            View viewFindViewById11 = viewInflate.findViewById(R$id.tv_privilege_name_2);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
            final TextView textView3 = (TextView) viewFindViewById11;
            View viewFindViewById12 = viewInflate.findViewById(R$id.tv_privilege_desc_2);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
            final TextView textView4 = (TextView) viewFindViewById12;
            constraintLayout.setBackgroundResource(exclusiveTheme.getPrivilegeItemBackgroundRes());
            constraintLayout2.setBackgroundResource(exclusiveTheme.getPrivilegeItemBackgroundRes());
            textView.setTextColor(exclusiveTheme.getPrivilegeNameColor());
            textView3.setTextColor(exclusiveTheme.getPrivilegeNameColor());
            textView2.setTextColor(exclusiveTheme.getPrivilegeDescColor());
            textView4.setTextColor(exclusiveTheme.getPrivilegeDescColor());
            ViewExtensionsKt.visible((LinearLayout) viewFindViewById4);
            Function2<ProfileFrameworkV2Info.BenefitItem, ProfileFrameworkV2Info.BenefitItem, Unit> function2 = new Function2<ProfileFrameworkV2Info.BenefitItem, ProfileFrameworkV2Info.BenefitItem, Unit>() { // from class: com.tmall.campus.profile.ui.paidvip.PaidVipView$createExclusiveView$bindExclusiveGroup$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo86887invoke(ProfileFrameworkV2Info.BenefitItem benefitItem4, ProfileFrameworkV2Info.BenefitItem benefitItem5) {
                    invoke2(benefitItem4, benefitItem5);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@Nullable final ProfileFrameworkV2Info.BenefitItem benefitItem4, @Nullable final ProfileFrameworkV2Info.BenefitItem benefitItem5) {
                    String icon;
                    String title;
                    String desc;
                    String title2;
                    String desc2;
                    String icon2;
                    ImageView imageView3 = imageView;
                    String str = "";
                    if (benefitItem4 == null || (icon = benefitItem4.getIcon()) == null) {
                        icon = "";
                    }
                    ImageViewExtensionsKt.load(imageView3, icon, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                    TextView textView5 = textView;
                    if (benefitItem4 == null || (title = benefitItem4.getTitle()) == null) {
                        title = "";
                    }
                    textView5.setText(title);
                    TextView textView6 = textView2;
                    if (benefitItem4 == null || (desc = benefitItem4.getDesc()) == null) {
                        desc = "";
                    }
                    textView6.setText(desc);
                    ConstraintLayout constraintLayout3 = constraintLayout;
                    final PaidVipView paidVipView = this;
                    final String str2 = strResolveSectionJumpUrl;
                    ViewExtensionsKt.setOnThrottleClickListener(constraintLayout3, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.paidvip.PaidVipView$createExclusiveView$bindExclusiveGroup$1.1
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
                            PaidVipView paidVipView2 = paidVipView;
                            ProfileFrameworkV2Info.BenefitItem benefitItem6 = benefitItem4;
                            paidVipView2.handleBenefitItemClick(benefitItem6 != null ? benefitItem6.getJumpUrl() : null, str2);
                            Logger.viewClick$default(Logger.INSTANCE, "Page_Mine", BlockEnum.PAID_VIP_EXCLUSIVE_PRIVILEGE.getBlock(), null, 4, null);
                        }
                    });
                    ImageViewExtensionsKt.load(imageView2, (benefitItem5 == null || (icon2 = benefitItem5.getIcon()) == null) ? "" : icon2, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                    TextView textView7 = textView3;
                    if (benefitItem5 == null || (title2 = benefitItem5.getTitle()) == null) {
                        title2 = "";
                    }
                    textView7.setText(title2);
                    TextView textView8 = textView4;
                    if (benefitItem5 != null && (desc2 = benefitItem5.getDesc()) != null) {
                        str = desc2;
                    }
                    textView8.setText(str);
                    ConstraintLayout constraintLayout4 = constraintLayout2;
                    final PaidVipView paidVipView2 = this;
                    final String str3 = strResolveSectionJumpUrl;
                    ViewExtensionsKt.setOnThrottleClickListener(constraintLayout4, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.paidvip.PaidVipView$createExclusiveView$bindExclusiveGroup$1.2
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
                            PaidVipView paidVipView3 = paidVipView2;
                            ProfileFrameworkV2Info.BenefitItem benefitItem6 = benefitItem5;
                            paidVipView3.handleBenefitItemClick(benefitItem6 != null ? benefitItem6.getJumpUrl() : null, str3);
                            Logger.viewClick$default(Logger.INSTANCE, "Page_Mine", BlockEnum.PAID_VIP_EXCLUSIVE_PRIVILEGE.getBlock(), null, 4, null);
                        }
                    });
                }
            };
            if (size > 2 && items != null) {
                BenefitCarouselHelper benefitCarouselHelper = new BenefitCarouselHelper(items, constraintLayout, constraintLayout2, function2);
                benefitCarouselHelper.bindFirstGroup();
                this.carouselHelpers.add(benefitCarouselHelper);
            } else if (items != null && (benefitItem2 = (ProfileFrameworkV2Info.BenefitItem) CollectionsKt___CollectionsKt.getOrNull(items, 0)) != null && (benefitItem3 = (ProfileFrameworkV2Info.BenefitItem) CollectionsKt___CollectionsKt.getOrNull(items, 1)) != null) {
                function2.mo86887invoke(benefitItem2, benefitItem3);
            }
            return viewInflate;
        }
        View viewFindViewById13 = viewInflate.findViewById(R$id.iv_privilege_icon_1);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        ImageView imageView3 = (ImageView) viewFindViewById13;
        View viewFindViewById14 = viewInflate.findViewById(R$id.tv_privilege_name_1);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        TextView textView5 = (TextView) viewFindViewById14;
        View viewFindViewById15 = viewInflate.findViewById(R$id.tv_privilege_desc_1);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
        TextView textView6 = (TextView) viewFindViewById15;
        textView5.setTextColor(exclusiveTheme.getPrivilegeNameColor1());
        textView6.setTextColor(exclusiveTheme.getPrivilegeDescColor1());
        if (items == null || (benefitItem = (ProfileFrameworkV2Info.BenefitItem) CollectionsKt___CollectionsKt.getOrNull(items, 0)) == null) {
            return viewInflate;
        }
        String icon = benefitItem.getIcon();
        ImageViewExtensionsKt.load(imageView3, icon == null ? "" : icon, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
        String title = benefitItem.getTitle();
        if (title == null) {
            title = "";
        }
        textView5.setText(title);
        String desc = benefitItem.getDesc();
        textView6.setText(desc != null ? desc : "");
        return viewInflate;
    }

    public final View createOtherBenefitsView(ProfileFrameworkV2Info.BenefitSection data, String moduleType, int position) {
        int i;
        String str;
        TextView textView;
        TextView textView2;
        LinearLayout linearLayout;
        List<ProfileFrameworkV2Info.BenefitItem> items = data.getItems();
        List<ProfileFrameworkV2Info.BenefitItem> list = items;
        if (list == null || list.isEmpty()) {
            return null;
        }
        int size = items.size();
        if (size == 2) {
            i = R$layout.item_paid_vip_other_2;
        } else if (size == 3) {
            i = R$layout.item_paid_vip_other_3;
        } else {
            i = (size == 4 || items.size() > 4) ? R$layout.item_paid_vip_other_4 : R$layout.item_paid_vip_other_2;
        }
        View viewInflate = LayoutInflater.from(getContext()).inflate(i, (ViewGroup) this.llBenefits, false);
        OtherBenefitsTheme otherBenefitsTheme = this.currentOtherBenefitsTheme;
        View viewFindViewById = viewInflate.findViewById(R$id.card_root);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        View viewFindViewById2 = viewInflate.findViewById(R$id.ll_card_root);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        ImageView imageView = (ImageView) viewInflate.findViewById(R$id.iv_icon);
        TextView textView3 = (TextView) viewInflate.findViewById(R$id.tv_title);
        LinearLayout linearLayout2 = (LinearLayout) viewInflate.findViewById(R$id.ll_benefit_item_1);
        ImageView imageView2 = (ImageView) viewInflate.findViewById(R$id.iv_benefit_icon_1);
        TextView textView4 = (TextView) viewInflate.findViewById(R$id.tv_benefit_name_1);
        LinearLayout linearLayout3 = (LinearLayout) viewInflate.findViewById(R$id.ll_benefit_item_2);
        ImageView imageView3 = (ImageView) viewInflate.findViewById(R$id.iv_benefit_icon_2);
        TextView textView5 = (TextView) viewInflate.findViewById(R$id.tv_benefit_name_2);
        LinearLayout linearLayout4 = (LinearLayout) viewInflate.findViewById(R$id.ll_benefit_item_3);
        ImageView imageView4 = (ImageView) viewInflate.findViewById(R$id.iv_benefit_icon_3);
        TextView textView6 = (TextView) viewInflate.findViewById(R$id.tv_benefit_name_3);
        LinearLayout linearLayout5 = (LinearLayout) viewInflate.findViewById(R$id.ll_benefit_item_4);
        ImageView imageView5 = (ImageView) viewInflate.findViewById(R$id.iv_benefit_icon_4);
        TextView textView7 = (TextView) viewInflate.findViewById(R$id.tv_benefit_name_4);
        ((CardView) viewFindViewById).setBackgroundResource(otherBenefitsTheme.getCardBackgroundRes());
        ((ConstraintLayout) viewFindViewById2).setBackgroundResource(otherBenefitsTheme.getCardBackgroundRes());
        if (imageView != null) {
            imageView.setImageResource(otherBenefitsTheme.getTitleIconRes());
        }
        if (textView3 != null) {
            textView3.setTextColor(otherBenefitsTheme.getTitleColor());
        }
        if (linearLayout2 != null) {
            linearLayout2.setBackgroundResource(otherBenefitsTheme.getBenefitItemBackgroundRes());
        }
        if (linearLayout3 != null) {
            linearLayout3.setBackgroundResource(otherBenefitsTheme.getBenefitItemBackgroundRes());
        }
        if (linearLayout4 != null) {
            linearLayout4.setBackgroundResource(otherBenefitsTheme.getBenefitItemBackgroundRes());
        }
        if (linearLayout5 != null) {
            linearLayout5.setBackgroundResource(otherBenefitsTheme.getBenefitItemBackgroundRes());
        }
        if (textView4 != null) {
            textView4.setTextColor(otherBenefitsTheme.getBenefitNameColor());
        }
        if (textView5 != null) {
            textView5.setTextColor(otherBenefitsTheme.getBenefitNameColor());
        }
        if (textView6 != null) {
            textView6.setTextColor(otherBenefitsTheme.getBenefitNameColor());
        }
        if (textView7 != null) {
            textView7.setTextColor(otherBenefitsTheme.getBenefitNameColor());
        }
        final String strResolveSectionJumpUrl = resolveSectionJumpUrl(data);
        Intrinsics.checkNotNull(viewInflate);
        ViewExtensionsKt.setOnThrottleClickListener(viewInflate, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.paidvip.PaidVipView.createOtherBenefitsView.1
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
                PaidVipView.this.handleSectionClick(strResolveSectionJumpUrl);
                Logger.viewClick$default(Logger.INSTANCE, "Page_Mine", BlockEnum.PAID_VIP_OTHER_BENEFITS.getBlock(), null, 4, null);
            }
        });
        if (textView3 != null) {
            String title = data.getTitle();
            if (title == null) {
                title = "";
            }
            textView3.setText(title);
        }
        final ProfileFrameworkV2Info.BenefitItem benefitItem = (ProfileFrameworkV2Info.BenefitItem) CollectionsKt___CollectionsKt.getOrNull(items, 0);
        if (benefitItem != null) {
            if (imageView2 == null) {
                str = "";
                textView = textView7;
                textView2 = textView5;
                linearLayout = linearLayout3;
            } else {
                String icon = benefitItem.getIcon();
                if (icon == null) {
                    icon = "";
                }
                textView = textView7;
                str = "";
                textView2 = textView5;
                String str2 = icon;
                linearLayout = linearLayout3;
                ImageViewExtensionsKt.load(imageView2, str2, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            }
            if (textView4 != null) {
                String title2 = benefitItem.getTitle();
                if (title2 == null) {
                    title2 = str;
                }
                textView4.setText(title2);
            }
            if (linearLayout2 != null) {
                ViewExtensionsKt.setOnThrottleClickListener(linearLayout2, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.paidvip.PaidVipView$createOtherBenefitsView$2$1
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
                        this.this$0.handleBenefitItemClick(benefitItem.getJumpUrl(), strResolveSectionJumpUrl);
                        Logger.viewClick$default(Logger.INSTANCE, "Page_Mine", BlockEnum.PAID_VIP_OTHER_BENEFITS.getBlock(), null, 4, null);
                    }
                });
            }
        } else {
            str = "";
            textView = textView7;
            textView2 = textView5;
            linearLayout = linearLayout3;
        }
        final ProfileFrameworkV2Info.BenefitItem benefitItem2 = (ProfileFrameworkV2Info.BenefitItem) CollectionsKt___CollectionsKt.getOrNull(items, 1);
        if (benefitItem2 != null) {
            if (imageView3 != null) {
                String icon2 = benefitItem2.getIcon();
                ImageViewExtensionsKt.load(imageView3, icon2 == null ? str : icon2, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            }
            if (textView2 != null) {
                String title3 = benefitItem2.getTitle();
                if (title3 == null) {
                    title3 = str;
                }
                textView2.setText(title3);
            }
            if (linearLayout != null) {
                ViewExtensionsKt.setOnThrottleClickListener(linearLayout, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.paidvip.PaidVipView$createOtherBenefitsView$3$1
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
                        this.this$0.handleBenefitItemClick(benefitItem2.getJumpUrl(), strResolveSectionJumpUrl);
                        Logger.viewClick$default(Logger.INSTANCE, "Page_Mine", BlockEnum.PAID_VIP_OTHER_BENEFITS.getBlock(), null, 4, null);
                    }
                });
            }
        }
        final ProfileFrameworkV2Info.BenefitItem benefitItem3 = (ProfileFrameworkV2Info.BenefitItem) CollectionsKt___CollectionsKt.getOrNull(items, 2);
        if (benefitItem3 != null) {
            if (imageView4 != null) {
                String icon3 = benefitItem3.getIcon();
                ImageViewExtensionsKt.load(imageView4, icon3 == null ? str : icon3, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            }
            if (textView6 != null) {
                String title4 = benefitItem3.getTitle();
                if (title4 == null) {
                    title4 = str;
                }
                textView6.setText(title4);
            }
            if (linearLayout4 != null) {
                ViewExtensionsKt.setOnThrottleClickListener(linearLayout4, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.paidvip.PaidVipView$createOtherBenefitsView$4$1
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
                        this.this$0.handleBenefitItemClick(benefitItem3.getJumpUrl(), strResolveSectionJumpUrl);
                        Logger.viewClick$default(Logger.INSTANCE, "Page_Mine", BlockEnum.PAID_VIP_OTHER_BENEFITS.getBlock(), null, 4, null);
                    }
                });
            }
        }
        final ProfileFrameworkV2Info.BenefitItem benefitItem4 = (ProfileFrameworkV2Info.BenefitItem) CollectionsKt___CollectionsKt.getOrNull(items, 3);
        if (benefitItem4 != null) {
            if (imageView5 != null) {
                String icon4 = benefitItem4.getIcon();
                ImageViewExtensionsKt.load(imageView5, icon4 == null ? str : icon4, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            }
            TextView textView8 = textView;
            if (textView8 != null) {
                String title5 = benefitItem4.getTitle();
                if (title5 == null) {
                    title5 = str;
                }
                textView8.setText(title5);
            }
            if (linearLayout5 != null) {
                ViewExtensionsKt.setOnThrottleClickListener(linearLayout5, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.paidvip.PaidVipView$createOtherBenefitsView$5$1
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
                        this.this$0.handleBenefitItemClick(benefitItem4.getJumpUrl(), strResolveSectionJumpUrl);
                        Logger.viewClick$default(Logger.INSTANCE, "Page_Mine", BlockEnum.PAID_VIP_OTHER_BENEFITS.getBlock(), null, 4, null);
                    }
                });
            }
        }
        return viewInflate;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void handleBenefitItemClick(String itemJumpUrl, String sectionJumpUrl) {
        INavigator navigator;
        String str = null;
        if (itemJumpUrl != null) {
            if (!(!StringsKt__StringsJVMKt.isBlank(itemJumpUrl))) {
                itemJumpUrl = null;
            }
            if (itemJumpUrl == null) {
            }
        } else {
            if (sectionJumpUrl != null) {
                if (!(!StringsKt__StringsJVMKt.isBlank(sectionJumpUrl))) {
                    sectionJumpUrl = null;
                }
                str = sectionJumpUrl;
            }
            itemJumpUrl = str == null ? resolveViewJumpUrl() : str;
        }
        if (itemJumpUrl == null || StringsKt__StringsJVMKt.isBlank(itemJumpUrl) || (navigator = getNavigator()) == null) {
            return;
        }
        Context context = getContext();
        Uri uri = Uri.parse(itemJumpUrl);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
        navigator.openPage(context, uri);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void handleSectionClick(String sectionJumpUrl) {
        INavigator navigator;
        if (sectionJumpUrl != null) {
            if (!(!StringsKt__StringsJVMKt.isBlank(sectionJumpUrl))) {
                sectionJumpUrl = null;
            }
            if (sectionJumpUrl == null) {
            }
        } else {
            sectionJumpUrl = resolveViewJumpUrl();
        }
        if (sectionJumpUrl == null || StringsKt__StringsJVMKt.isBlank(sectionJumpUrl) || (navigator = getNavigator()) == null) {
            return;
        }
        Context context = getContext();
        Uri uri = Uri.parse(sectionJumpUrl);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
        navigator.openPage(context, uri);
    }

    public final String resolveSectionJumpUrl(ProfileFrameworkV2Info.BenefitSection data) {
        String jumpUrl = data.getJumpUrl();
        if (jumpUrl == null || !(!StringsKt__StringsJVMKt.isBlank(jumpUrl))) {
            return null;
        }
        return jumpUrl;
    }

    public final String resolveViewJumpUrl() {
        return INSTANCE.resolveViewJumpUrl(this.memberBenefitNew);
    }

    public final void updateMoveLineAnimation(boolean isMemberActive) {
        if (isMemberActive) {
            this.isMoveLineAnimationEnabled = true;
            ViewExtensionsKt.visible(this.vMoveLine);
            if (isAttachedToWindow()) {
                scheduleMoveLineAnimation();
                return;
            }
            return;
        }
        this.isMoveLineAnimationEnabled = false;
        ViewExtensionsKt.gone(this.vMoveLine);
        cancelMoveLineAnimation();
    }

    public final void startMoveLineAnimation() {
        ObjectAnimator objectAnimator = this.moveLineAnimator;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        final float width = getWidth();
        if (width <= 0.0f) {
            return;
        }
        final float dimens = Resource.getDimens(R$dimen.dp_60);
        final int i = (int) dimens;
        final int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(this.vMoveLine.getHeight(), 1);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.vMoveLine, (Property<View, Float>) View.TRANSLATION_X, this.moveLinePaddingLeft - dimens, width - this.moveLinePaddingRight);
        objectAnimatorOfFloat.setDuration(2000L);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tmall.campus.profile.ui.paidvip.PaidVipView$$ExternalSyntheticLambda0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                PaidVipView.startMoveLineAnimation$lambda$28$lambda$27(this.f$0, dimens, width, i, iCoerceAtLeast, valueAnimator);
            }
        });
        objectAnimatorOfFloat.start();
        this.moveLineAnimator = objectAnimatorOfFloat;
    }

    public static final void startMoveLineAnimation$lambda$28$lambda$27(PaidVipView this$0, float f, float f2, int i, int i2, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        float translationX = this$0.vMoveLine.getTranslationX();
        this$0.vMoveLine.setClipBounds(new Rect((int) RangesKt___RangesKt.coerceIn(this$0.moveLinePaddingLeft - translationX, 0.0f, f), 0, i - ((int) RangesKt___RangesKt.coerceIn((translationX + f) - (f2 - this$0.moveLinePaddingRight), 0.0f, f)), i2));
    }

    /* JADX INFO: renamed from: com.tmall.campus.profile.ui.paidvip.PaidVipView$scheduleMoveLineAnimation$1 */
    /* JADX INFO: compiled from: PaidVipView.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.paidvip.PaidVipView$scheduleMoveLineAnimation$1", m86453f = "PaidVipView.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_RTC_ENABLE_DTLS}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C227151 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C227151(Continuation<? super C227151> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return PaidVipView.this.new C227151(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C227151) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0 && i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            do {
                PaidVipView.this.startMoveLineAnimation();
                this.label = 1;
            } while (DelayKt.delay(5000L, this) != coroutine_suspended);
            return coroutine_suspended;
        }
    }

    public final void scheduleMoveLineAnimation() {
        cancelMoveLineAnimation();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.moveLineJob = CoroutineExtensionsKt.launch$default(context, Dispatchers.getMain(), (CoroutineStart) null, new C227151(null), 2, (Object) null);
    }

    public final void cancelMoveLineAnimation() {
        Job job = this.moveLineJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, null, 1, null);
        }
        this.moveLineJob = null;
        ObjectAnimator objectAnimator = this.moveLineAnimator;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        this.moveLineAnimator = null;
    }

    public final void startAllCarousels() {
        Iterator<T> it = this.carouselHelpers.iterator();
        while (it.hasNext()) {
            ((BenefitCarouselHelper) it.next()).startCarousel();
        }
    }

    public final void stopAllCarousels() {
        Iterator<T> it = this.carouselHelpers.iterator();
        while (it.hasNext()) {
            ((BenefitCarouselHelper) it.next()).stopCarousel();
        }
        this.carouselHelpers.clear();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        startAllCarousels();
        if (this.isMoveLineAnimationEnabled) {
            scheduleMoveLineAnimation();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Iterator<T> it = this.carouselHelpers.iterator();
        while (it.hasNext()) {
            ((BenefitCarouselHelper) it.next()).stopCarousel();
        }
        cancelMoveLineAnimation();
    }
}
