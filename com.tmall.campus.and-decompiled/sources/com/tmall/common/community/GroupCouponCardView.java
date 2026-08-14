package com.tmall.common.community;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.bumptech.glide.request.RequestListener;
import com.didi.drouter.api.DRouter;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.bean.PostInfo;
import com.tmall.campus.p1499ui.util.GlideCircleBorderTransform;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.route.INavigator;
import com.tmall.campus.route.IUserCenter;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: GroupCouponCardView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u000e\u00102\u001a\u00020\u001f2\u0006\u00103\u001a\u00020\u0010J\u0012\u00104\u001a\u00020\u001c2\b\u00105\u001a\u0004\u0018\u00010\u001cH\u0002J\u0010\u00106\u001a\u00020\u001c2\u0006\u00107\u001a\u00020\u0014H\u0002J\u0010\u00108\u001a\u00020\u001f2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0010\u00109\u001a\u00020\u001f2\u0006\u0010:\u001a\u00020\u001cH\u0002J\b\u0010;\u001a\u00020\u001fH\u0014J\b\u0010<\u001a\u00020\u001fH\u0002J\b\u0010=\u001a\u00020\u001fH\u0014J(\u0010>\u001a\u00020\u001f2\u0006\u0010?\u001a\u00020\t2\u0006\u0010@\u001a\u00020\t2\u0006\u0010A\u001a\u00020\t2\u0006\u0010B\u001a\u00020\tH\u0014J\u0012\u0010C\u001a\u00020\u00142\b\u0010D\u001a\u0004\u0018\u00010\u001cH\u0002J$\u0010E\u001a\u00020\u001f2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020\u001c0G2\u0006\u0010H\u001a\u00020\t2\u0006\u0010I\u001a\u00020\tJ\u0016\u0010J\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020\t2\u0006\u0010K\u001a\u00020\u001cJ\u0012\u0010L\u001a\u00020\u001f2\b\u0010D\u001a\u0004\u0018\u00010\u001cH\u0002J\b\u0010M\u001a\u00020\u001fH\u0002J\u0010\u0010N\u001a\u00020\u001f2\u0006\u0010O\u001a\u00020PH\u0002R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u000e\u0010$\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020&X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020&X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020&X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020&X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020&X\u0082.¢\u0006\u0002\n\u0000R\u001d\u0010,\u001a\u0004\u0018\u00010-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b.\u0010/¨\u0006Q"}, m86443d2 = {"Lcom/tmall/common/community/GroupCouponCardView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "avatarList", "Landroid/view/View;", "countdownJob", "Lkotlinx/coroutines/Job;", "currentPostInfo", "Lcom/tmall/campus/ui/bean/PostInfo;", "dateFormat", "Ljava/text/SimpleDateFormat;", "endTimeMillis", "", "ivAvatar1", "Landroid/widget/ImageView;", "ivAvatar2", "ivAvatar3", "ivBg2", "ivJoinHelp", "lastEndTime", "", "onJoinGroupClick", "Lkotlin/Function0;", "", "getOnJoinGroupClick", "()Lkotlin/jvm/functions/Function0;", "setOnJoinGroupClick", "(Lkotlin/jvm/functions/Function0;)V", "remainCount", "tvCountdown", "Landroid/widget/TextView;", "tvPrice", "tvRight", "tvStatus", "tvSubtitle", "tvTitle", "userCenter", "Lcom/tmall/campus/route/IUserCenter;", "getUserCenter", "()Lcom/tmall/campus/route/IUserCenter;", "userCenter$delegate", "Lkotlin/Lazy;", "bindData", "postInfo", "formatAmount", "amount", "formatMillisToCountdown", "diffMillis", "initView", "navigate", "uriStr", "onAttachedToWindow", "onCountdownFinished", "onDetachedFromWindow", "onSizeChanged", "w", IAdInterListener.AdReqParam.HEIGHT, "oldw", "oldh", "parseEndTimeMillis", "endTime", "setAvatarList", "avatarUrlList", "", "totalCount", "currentCount", "setCountdown", "countdown", "startCountdown", "stopCountdown", "updateCouponViewsAlpha", "isUnfinished", "", "common_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class GroupCouponCardView extends ConstraintLayout {
    public View avatarList;

    @Nullable
    public Job countdownJob;

    @Nullable
    public PostInfo currentPostInfo;

    @NotNull
    public final SimpleDateFormat dateFormat;
    public long endTimeMillis;
    public ImageView ivAvatar1;
    public ImageView ivAvatar2;
    public ImageView ivAvatar3;
    public ImageView ivBg2;
    public ImageView ivJoinHelp;

    @Nullable
    public String lastEndTime;

    @Nullable
    public Function0<Unit> onJoinGroupClick;
    public int remainCount;
    public TextView tvCountdown;
    public TextView tvPrice;
    public TextView tvRight;
    public TextView tvStatus;
    public TextView tvSubtitle;
    public TextView tvTitle;

    /* JADX INFO: renamed from: userCenter$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy userCenter;

    /* JADX INFO: Access modifiers changed from: private */
    public final IUserCenter getUserCenter() {
        return (IUserCenter) this.userCenter.getValue();
    }

    @Nullable
    public final Function0<Unit> getOnJoinGroupClick() {
        return this.onJoinGroupClick;
    }

    public final void setOnJoinGroupClick(@Nullable Function0<Unit> function0) {
        this.onJoinGroupClick = function0;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GroupCouponCardView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GroupCouponCardView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupCouponCardView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.userCenter = LazyKt__LazyJVMKt.lazy(new Function0<IUserCenter>() { // from class: com.tmall.common.community.GroupCouponCardView$userCenter$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final IUserCenter invoke() {
                return (IUserCenter) DRouter.build(IUserCenter.class).getService(new Object[0]);
            }
        });
        this.dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
        initView(context);
    }

    private final void initView(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.layout_group_coupon_card, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R$id.tv_price);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tvPrice = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tvTitle = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R$id.tv_subtitle);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.tvSubtitle = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R$id.iv_avatar_1);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.ivAvatar1 = (ImageView) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R$id.iv_avatar_2);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.ivAvatar2 = (ImageView) viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(R$id.iv_avatar_3);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.ivAvatar3 = (ImageView) viewFindViewById6;
        View viewFindViewById7 = viewInflate.findViewById(R$id.tv_countdown);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.tvCountdown = (TextView) viewFindViewById7;
        View viewFindViewById8 = viewInflate.findViewById(R$id.iv_join_help);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.ivJoinHelp = (ImageView) viewFindViewById8;
        View viewFindViewById9 = viewInflate.findViewById(R$id.tv_status);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.tvStatus = (TextView) viewFindViewById9;
        View viewFindViewById10 = viewInflate.findViewById(R$id.tv_right);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.tvRight = (TextView) viewFindViewById10;
        View viewFindViewById11 = viewInflate.findViewById(R$id.ib_bg2);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.ivBg2 = (ImageView) viewFindViewById11;
        View viewFindViewById12 = viewInflate.findViewById(R$id.fl_avatar_list);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        this.avatarList = viewFindViewById12;
        ImageView imageView = this.ivJoinHelp;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivJoinHelp");
            imageView = null;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.common.community.GroupCouponCardView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GroupCouponCardView.initView$lambda$1(this.f$0, view);
            }
        });
    }

    public static final void initView$lambda$1(GroupCouponCardView this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function0<Unit> function0 = this$0.onJoinGroupClick;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:312:0x04cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void bindData(@NotNull PostInfo postInfo) {
        String uIDSync;
        PostInfo.CouponInfo memberCouponInfo;
        String couponName;
        String uIDSync2;
        String uIDSync3;
        String uIDSync4;
        Intrinsics.checkNotNullParameter(postInfo, "postInfo");
        final PostInfo.GroupBuyInfo groupBuyInfo = postInfo.getGroupBuyInfo();
        if (!postInfo.isGroupBuyPost() || groupBuyInfo == null) {
            ViewExtensionsKt.gone(this);
            return;
        }
        ViewExtensionsKt.visible(this);
        stopCountdown();
        this.currentPostInfo = postInfo;
        Integer currentCount = groupBuyInfo.getCurrentCount();
        int iIntValue = currentCount != null ? currentCount.intValue() : 0;
        Integer totalCount = groupBuyInfo.getTotalCount();
        int iIntValue2 = totalCount != null ? totalCount.intValue() : 0;
        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(iIntValue2 - iIntValue, 0);
        IUserCenter userCenter = getUserCenter();
        String str = "";
        if (userCenter == null || (uIDSync = userCenter.getUIDSync()) == null) {
            uIDSync = "";
        }
        if (((!StringsKt__StringsJVMKt.isBlank(uIDSync)) && Intrinsics.areEqual(uIDSync, groupBuyInfo.getOrganizerId())) || (memberCouponInfo = groupBuyInfo.getMemberCouponInfo()) == null) {
            memberCouponInfo = groupBuyInfo.getOrganizerCouponInfo();
        }
        TextView textView = null;
        String amount = formatAmount(memberCouponInfo != null ? memberCouponInfo.getCouponDenomination() : null);
        TextView textView2 = this.tvPrice;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPrice");
            textView2 = null;
        }
        textView2.setText(StringsKt__StringsJVMKt.isBlank(amount) ^ true ? getContext().getString(R$string.coupon_price_format, amount) : "");
        TextView textView3 = this.tvTitle;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            textView3 = null;
        }
        if (memberCouponInfo == null || (couponName = memberCouponInfo.getCouponName()) == null) {
            couponName = "";
        }
        textView3.setText(couponName);
        String amount2 = formatAmount(memberCouponInfo != null ? memberCouponInfo.getCouponStartFee() : null);
        TextView textView4 = this.tvSubtitle;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSubtitle");
            textView4 = null;
        }
        textView4.setText(StringsKt__StringsJVMKt.isBlank(amount2) ^ true ? getContext().getString(R$string.coupon_start_fee_format, amount2) : "");
        List<String> avatarUrlList = groupBuyInfo.getAvatarUrlList();
        if (avatarUrlList == null) {
            avatarUrlList = CollectionsKt__CollectionsKt.emptyList();
        }
        setAvatarList(avatarUrlList, iIntValue2, iIntValue);
        this.remainCount = iCoerceAtLeast;
        updateCouponViewsAlpha(Intrinsics.areEqual(groupBuyInfo.getResultStatus(), "UNFINISHED"));
        String resultStatus = groupBuyInfo.getResultStatus();
        if (resultStatus != null) {
            switch (resultStatus.hashCode()) {
                case -1149187101:
                    if (!resultStatus.equals("SUCCESS")) {
                        TextView textView5 = this.tvCountdown;
                        if (textView5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tvCountdown");
                            textView5 = null;
                        }
                        ViewExtensionsKt.gone(textView5);
                        TextView textView6 = this.tvStatus;
                        if (textView6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tvStatus");
                            textView6 = null;
                        }
                        ViewExtensionsKt.visible(textView6);
                        TextView textView7 = this.tvRight;
                        if (textView7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tvRight");
                            textView7 = null;
                        }
                        ViewExtensionsKt.gone(textView7);
                        ImageView imageView = this.ivJoinHelp;
                        if (imageView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("ivJoinHelp");
                            imageView = null;
                        }
                        ViewExtensionsKt.gone(imageView);
                        TextView textView8 = this.tvStatus;
                        if (textView8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tvStatus");
                            textView8 = null;
                        }
                        textView8.setText(getContext().getString(R$string.finished));
                        Unit unit = Unit.INSTANCE;
                    } else {
                        ImageView imageView2 = this.ivJoinHelp;
                        if (imageView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("ivJoinHelp");
                            imageView2 = null;
                        }
                        ViewExtensionsKt.gone(imageView2);
                        IUserCenter userCenter2 = getUserCenter();
                        if (userCenter2 != null && (uIDSync2 = userCenter2.getUIDSync()) != null) {
                            str = uIDSync2;
                        }
                        List<String> memberIdList = groupBuyInfo.getMemberIdList();
                        if (memberIdList == null || !memberIdList.contains(str)) {
                            TextView textView9 = this.tvCountdown;
                            if (textView9 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tvCountdown");
                                textView9 = null;
                            }
                            ViewExtensionsKt.gone(textView9);
                            TextView textView10 = this.tvStatus;
                            if (textView10 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tvStatus");
                                textView10 = null;
                            }
                            ViewExtensionsKt.visible(textView10);
                            TextView textView11 = this.tvRight;
                            if (textView11 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tvRight");
                                textView11 = null;
                            }
                            ViewExtensionsKt.gone(textView11);
                            PostInfo.CouponInfo memberCouponInfo2 = groupBuyInfo.getMemberCouponInfo();
                            String couponDenomination = memberCouponInfo2 != null ? memberCouponInfo2.getCouponDenomination() : null;
                            if (couponDenomination == null || StringsKt__StringsJVMKt.isBlank(couponDenomination)) {
                                TextView textView12 = this.tvStatus;
                                if (textView12 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("tvStatus");
                                    textView12 = null;
                                }
                                textView12.setText(getContext().getString(R$string.succeed));
                            } else {
                                TextView textView13 = this.tvStatus;
                                if (textView13 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("tvStatus");
                                    textView13 = null;
                                }
                                textView13.setText(getContext().getString(R$string.group_success));
                            }
                        } else {
                            PostInfo.CouponInfo memberCouponInfo3 = groupBuyInfo.getMemberCouponInfo();
                            String couponDenomination2 = memberCouponInfo3 != null ? memberCouponInfo3.getCouponDenomination() : null;
                            if (couponDenomination2 == null || StringsKt__StringsJVMKt.isBlank(couponDenomination2)) {
                                TextView textView14 = this.tvCountdown;
                                if (textView14 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("tvCountdown");
                                    textView14 = null;
                                }
                                ViewExtensionsKt.gone(textView14);
                                TextView textView15 = this.tvStatus;
                                if (textView15 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("tvStatus");
                                    textView15 = null;
                                }
                                ViewExtensionsKt.visible(textView15);
                                TextView textView16 = this.tvRight;
                                if (textView16 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("tvRight");
                                    textView16 = null;
                                }
                                ViewExtensionsKt.gone(textView16);
                                TextView textView17 = this.tvStatus;
                                if (textView17 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("tvStatus");
                                    textView17 = null;
                                }
                                textView17.setText(getContext().getString(R$string.thank_to_group_success));
                            } else {
                                TextView textView18 = this.tvCountdown;
                                if (textView18 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("tvCountdown");
                                    textView18 = null;
                                }
                                ViewExtensionsKt.visible(textView18);
                                TextView textView19 = this.tvStatus;
                                if (textView19 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("tvStatus");
                                    textView19 = null;
                                }
                                ViewExtensionsKt.gone(textView19);
                                TextView textView20 = this.tvRight;
                                if (textView20 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("tvRight");
                                    textView20 = null;
                                }
                                ViewExtensionsKt.visible(textView20);
                                TextView textView21 = this.tvCountdown;
                                if (textView21 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("tvCountdown");
                                    textView21 = null;
                                }
                                textView21.setText(getContext().getString(R$string.happy_to_group_success));
                                TextView textView22 = this.tvRight;
                                if (textView22 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("tvRight");
                                    textView22 = null;
                                }
                                textView22.setText(getContext().getString(R$string.see_group));
                                TextView textView23 = this.tvRight;
                                if (textView23 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("tvRight");
                                    textView23 = null;
                                }
                                textView23.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, com.tmall.campus.p1499ui.R$drawable.ic_arrow_red, 0);
                            }
                        }
                        Unit unit2 = Unit.INSTANCE;
                    }
                    break;
                case -643332222:
                    if (resultStatus.equals("BEFORE_START")) {
                        TextView textView24 = this.tvCountdown;
                        if (textView24 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tvCountdown");
                            textView24 = null;
                        }
                        ViewExtensionsKt.gone(textView24);
                        TextView textView25 = this.tvStatus;
                        if (textView25 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tvStatus");
                            textView25 = null;
                        }
                        ViewExtensionsKt.visible(textView25);
                        TextView textView26 = this.tvRight;
                        if (textView26 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tvRight");
                            textView26 = null;
                        }
                        ViewExtensionsKt.gone(textView26);
                        ImageView imageView3 = this.ivJoinHelp;
                        if (imageView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("ivJoinHelp");
                            imageView3 = null;
                        }
                        ViewExtensionsKt.gone(imageView3);
                        TextView textView27 = this.tvStatus;
                        if (textView27 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tvStatus");
                            textView27 = null;
                        }
                        textView27.setText(getContext().getString(R$string.not_started));
                        Unit unit3 = Unit.INSTANCE;
                        break;
                    }
                    break;
                case -604548089:
                    if (resultStatus.equals("IN_PROGRESS")) {
                        IUserCenter userCenter3 = getUserCenter();
                        if (userCenter3 != null && (uIDSync3 = userCenter3.getUIDSync()) != null) {
                            str = uIDSync3;
                        }
                        List<String> memberIdList2 = groupBuyInfo.getMemberIdList();
                        if (memberIdList2 == null || !memberIdList2.contains(str)) {
                            TextView textView28 = this.tvCountdown;
                            if (textView28 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tvCountdown");
                                textView28 = null;
                            }
                            ViewExtensionsKt.visible(textView28);
                            TextView textView29 = this.tvStatus;
                            if (textView29 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tvStatus");
                                textView29 = null;
                            }
                            ViewExtensionsKt.gone(textView29);
                            TextView textView30 = this.tvRight;
                            if (textView30 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tvRight");
                                textView30 = null;
                            }
                            ViewExtensionsKt.gone(textView30);
                            ImageView imageView4 = this.ivJoinHelp;
                            if (imageView4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("ivJoinHelp");
                                imageView4 = null;
                            }
                            ViewExtensionsKt.visible(imageView4);
                            startCountdown(groupBuyInfo.getEndTime());
                            PostInfo.CouponInfo memberCouponInfo4 = groupBuyInfo.getMemberCouponInfo();
                            String couponDenomination3 = memberCouponInfo4 != null ? memberCouponInfo4.getCouponDenomination() : null;
                            if (couponDenomination3 == null || StringsKt__StringsJVMKt.isBlank(couponDenomination3)) {
                                ImageView imageView5 = this.ivJoinHelp;
                                if (imageView5 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("ivJoinHelp");
                                    imageView5 = null;
                                }
                                imageView5.setImageResource(R$drawable.ic_help_ta);
                            } else {
                                ImageView imageView6 = this.ivJoinHelp;
                                if (imageView6 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("ivJoinHelp");
                                    imageView6 = null;
                                }
                                imageView6.setImageResource(R$drawable.ic_join_group);
                            }
                        } else {
                            ImageView imageView7 = this.ivJoinHelp;
                            if (imageView7 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("ivJoinHelp");
                                imageView7 = null;
                            }
                            ViewExtensionsKt.gone(imageView7);
                            PostInfo.CouponInfo memberCouponInfo5 = groupBuyInfo.getMemberCouponInfo();
                            String couponDenomination4 = memberCouponInfo5 != null ? memberCouponInfo5.getCouponDenomination() : null;
                            if ((couponDenomination4 == null || StringsKt__StringsJVMKt.isBlank(couponDenomination4)) && !Intrinsics.areEqual(groupBuyInfo.getOrganizerId(), str)) {
                                TextView textView31 = this.tvCountdown;
                                if (textView31 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("tvCountdown");
                                    textView31 = null;
                                }
                                ViewExtensionsKt.gone(textView31);
                                TextView textView32 = this.tvStatus;
                                if (textView32 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("tvStatus");
                                    textView32 = null;
                                }
                                ViewExtensionsKt.visible(textView32);
                                TextView textView33 = this.tvRight;
                                if (textView33 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("tvRight");
                                    textView33 = null;
                                }
                                ViewExtensionsKt.gone(textView33);
                                TextView textView34 = this.tvStatus;
                                if (textView34 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("tvStatus");
                                    textView34 = null;
                                }
                                textView34.setText(getContext().getString(R$string.helped));
                            } else {
                                TextView textView35 = this.tvCountdown;
                                if (textView35 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("tvCountdown");
                                    textView35 = null;
                                }
                                ViewExtensionsKt.visible(textView35);
                                TextView textView36 = this.tvStatus;
                                if (textView36 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("tvStatus");
                                    textView36 = null;
                                }
                                ViewExtensionsKt.gone(textView36);
                                TextView textView37 = this.tvRight;
                                if (textView37 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("tvRight");
                                    textView37 = null;
                                }
                                ViewExtensionsKt.visible(textView37);
                                TextView textView38 = this.tvRight;
                                if (textView38 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("tvRight");
                                    textView38 = null;
                                }
                                textView38.setText(getContext().getString(R$string.see_group));
                                startCountdown(groupBuyInfo.getEndTime());
                                TextView textView39 = this.tvRight;
                                if (textView39 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("tvRight");
                                    textView39 = null;
                                }
                                textView39.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, com.tmall.campus.p1499ui.R$drawable.ic_arrow_red, 0);
                            }
                        }
                        Unit unit4 = Unit.INSTANCE;
                        break;
                    }
                    break;
                case 1337659915:
                    if (resultStatus.equals("UNFINISHED")) {
                        ImageView imageView8 = this.ivJoinHelp;
                        if (imageView8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("ivJoinHelp");
                            imageView8 = null;
                        }
                        ViewExtensionsKt.gone(imageView8);
                        IUserCenter userCenter4 = getUserCenter();
                        if (userCenter4 != null && (uIDSync4 = userCenter4.getUIDSync()) != null) {
                            str = uIDSync4;
                        }
                        List<String> memberIdList3 = groupBuyInfo.getMemberIdList();
                        if (memberIdList3 == null || !memberIdList3.contains(str)) {
                            TextView textView40 = this.tvCountdown;
                            if (textView40 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tvCountdown");
                                textView40 = null;
                            }
                            ViewExtensionsKt.gone(textView40);
                            TextView textView41 = this.tvStatus;
                            if (textView41 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tvStatus");
                                textView41 = null;
                            }
                            ViewExtensionsKt.visible(textView41);
                            TextView textView42 = this.tvRight;
                            if (textView42 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tvRight");
                                textView42 = null;
                            }
                            ViewExtensionsKt.gone(textView42);
                            TextView textView43 = this.tvStatus;
                            if (textView43 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tvStatus");
                                textView43 = null;
                            }
                            textView43.setText(getContext().getString(R$string.finished));
                        } else {
                            TextView textView44 = this.tvCountdown;
                            if (textView44 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tvCountdown");
                                textView44 = null;
                            }
                            ViewExtensionsKt.visible(textView44);
                            TextView textView45 = this.tvStatus;
                            if (textView45 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tvStatus");
                                textView45 = null;
                            }
                            ViewExtensionsKt.gone(textView45);
                            TextView textView46 = this.tvRight;
                            if (textView46 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tvRight");
                                textView46 = null;
                            }
                            ViewExtensionsKt.visible(textView46);
                            TextView textView47 = this.tvCountdown;
                            if (textView47 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tvCountdown");
                                textView47 = null;
                            }
                            textView47.setText(getContext().getString(R$string.group_fail_reason));
                            PostInfo.CouponInfo memberCouponInfo6 = groupBuyInfo.getMemberCouponInfo();
                            String couponDenomination5 = memberCouponInfo6 != null ? memberCouponInfo6.getCouponDenomination() : null;
                            if (couponDenomination5 == null || StringsKt__StringsJVMKt.isBlank(couponDenomination5)) {
                                TextView textView48 = this.tvRight;
                                if (textView48 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("tvRight");
                                    textView48 = null;
                                }
                                textView48.setText(getContext().getString(R$string.helped));
                                TextView textView49 = this.tvRight;
                                if (textView49 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("tvRight");
                                    textView49 = null;
                                }
                                textView49.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, 0, 0);
                            } else {
                                TextView textView50 = this.tvRight;
                                if (textView50 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("tvRight");
                                    textView50 = null;
                                }
                                textView50.setText(getContext().getString(R$string.see_group));
                                TextView textView51 = this.tvRight;
                                if (textView51 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("tvRight");
                                    textView51 = null;
                                }
                                textView51.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, com.tmall.campus.p1499ui.R$drawable.ic_arrow_red, 0);
                            }
                        }
                        Unit unit5 = Unit.INSTANCE;
                        break;
                    }
                    break;
            }
        }
        ImageView imageView9 = this.ivJoinHelp;
        if (imageView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivJoinHelp");
            imageView9 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(imageView9, new Function0<Unit>() { // from class: com.tmall.common.community.GroupCouponCardView.bindData.1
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
                GroupCouponCardView groupCouponCardView = GroupCouponCardView.this;
                String jumpGroupCouponDetailUrl = groupBuyInfo.getJumpGroupCouponDetailUrl();
                if (jumpGroupCouponDetailUrl == null) {
                    return;
                }
                groupCouponCardView.navigate(jumpGroupCouponDetailUrl);
            }
        });
        TextView textView52 = this.tvRight;
        if (textView52 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvRight");
        } else {
            textView = textView52;
        }
        ViewExtensionsKt.setOnThrottleClickListener(textView, new Function0<Unit>() { // from class: com.tmall.common.community.GroupCouponCardView.bindData.2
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
                GroupCouponCardView groupCouponCardView = GroupCouponCardView.this;
                String jumpGroupCouponDetailUrl = groupBuyInfo.getJumpGroupCouponDetailUrl();
                if (jumpGroupCouponDetailUrl == null) {
                    return;
                }
                groupCouponCardView.navigate(jumpGroupCouponDetailUrl);
            }
        });
    }

    /* JADX INFO: renamed from: com.tmall.common.community.GroupCouponCardView$navigate$1 */
    /* JADX INFO: compiled from: GroupCouponCardView.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.common.community.GroupCouponCardView$navigate$1", m86453f = "GroupCouponCardView.kt", m86454i = {}, m86455l = {com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_RANGE_SIZE, com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_OPTION_HIJACK_EXIT}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nGroupCouponCardView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GroupCouponCardView.kt\ncom/tmall/common/community/GroupCouponCardView$navigate$1\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,457:1\n29#2:458\n*S KotlinDebug\n*F\n+ 1 GroupCouponCardView.kt\ncom/tmall/common/community/GroupCouponCardView$navigate$1\n*L\n250#1:458\n*E\n"})
    public static final class C231001 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $uriStr;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C231001(String str, Continuation<? super C231001> continuation) {
            super(2, continuation);
            this.$uriStr = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return GroupCouponCardView.this.new C231001(this.$uriStr, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C231001) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:26:0x0069 A[Catch: Exception -> 0x0075, TryCatch #0 {Exception -> 0x0075, blocks: (B:6:0x000e, B:29:0x0072, B:10:0x001a, B:18:0x0032, B:24:0x0061, B:26:0x0069, B:21:0x003b, B:23:0x0057, B:13:0x0021, B:15:0x0029), top: B:34:0x0008 }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            IUserCenter userCenter;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    IUserCenter userCenter2 = GroupCouponCardView.this.getUserCenter();
                    if (userCenter2 != null) {
                        this.label = 1;
                        obj = userCenter2.isLogin(this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    userCenter = GroupCouponCardView.this.getUserCenter();
                    if (userCenter != null) {
                        this.label = 2;
                        if (userCenter.startLogin(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                }
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            } catch (Exception unused) {
            }
            if (((Boolean) obj).booleanValue()) {
                Uri uri = Uri.parse(this.$uriStr);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
                INavigator iNavigator = (INavigator) DRouter.build(INavigator.class).getService(new Object[0]);
                if (iNavigator != null) {
                    iNavigator.openPage(GroupCouponCardView.this.getContext(), uri);
                }
                return Unit.INSTANCE;
            }
            userCenter = GroupCouponCardView.this.getUserCenter();
            if (userCenter != null) {
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigate(String uriStr) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CoroutineExtensionsKt.launch$default(context, Dispatchers.getMain(), (CoroutineStart) null, new C231001(uriStr, null), 2, (Object) null);
    }

    public final void startCountdown(String endTime) {
        stopCountdown();
        this.lastEndTime = endTime;
        long endTimeMillis = parseEndTimeMillis(endTime);
        this.endTimeMillis = endTimeMillis;
        if (endTimeMillis <= 0) {
            int i = this.remainCount;
            String string = getContext().getString(R$string.countdown_default);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            setCountdown(i, string);
            return;
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.countdownJob = CoroutineExtensionsKt.launch$default(context, Dispatchers.getMain(), (CoroutineStart) null, new C231011(null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.common.community.GroupCouponCardView$startCountdown$1 */
    /* JADX INFO: compiled from: GroupCouponCardView.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.common.community.GroupCouponCardView$startCountdown$1", m86453f = "GroupCouponCardView.kt", m86454i = {}, m86455l = {com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_OPTION_SET_FFMPEG_LOG_LEVEL}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C231011 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C231011(Continuation<? super C231011> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return GroupCouponCardView.this.new C231011(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C231011) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            long jCurrentTimeMillis;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0 && i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            do {
                jCurrentTimeMillis = System.currentTimeMillis();
                long j = GroupCouponCardView.this.endTimeMillis - jCurrentTimeMillis;
                if (j <= 0) {
                    GroupCouponCardView groupCouponCardView = GroupCouponCardView.this;
                    int i2 = groupCouponCardView.remainCount;
                    String string = GroupCouponCardView.this.getContext().getString(R$string.countdown_default);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    groupCouponCardView.setCountdown(i2, string);
                    GroupCouponCardView.this.onCountdownFinished();
                    return Unit.INSTANCE;
                }
                GroupCouponCardView groupCouponCardView2 = GroupCouponCardView.this;
                groupCouponCardView2.setCountdown(groupCouponCardView2.remainCount, GroupCouponCardView.this.formatMillisToCountdown(j));
                this.label = 1;
            } while (DelayKt.delay(1000 - (jCurrentTimeMillis % 1000), this) != coroutine_suspended);
            return coroutine_suspended;
        }
    }

    public final void stopCountdown() {
        Job job = this.countdownJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, null, 1, null);
        }
        this.countdownJob = null;
        this.lastEndTime = null;
    }

    public final void onCountdownFinished() {
        PostInfo.GroupBuyInfo groupBuyInfo;
        PostInfo postInfo = this.currentPostInfo;
        if (postInfo == null || (groupBuyInfo = postInfo.getGroupBuyInfo()) == null || !Intrinsics.areEqual(groupBuyInfo.getResultStatus(), "IN_PROGRESS")) {
            return;
        }
        groupBuyInfo.setResultStatus("UNFINISHED");
        bindData(postInfo);
    }

    public final long parseEndTimeMillis(String endTime) {
        if (endTime == null || StringsKt__StringsJVMKt.isBlank(endTime)) {
            return 0L;
        }
        try {
            Date date = this.dateFormat.parse(endTime);
            if (date != null) {
                return date.getTime();
            }
            return 0L;
        } catch (Exception unused) {
            return 0L;
        }
    }

    public final String formatMillisToCountdown(long diffMillis) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long hours = timeUnit.toHours(diffMillis);
        long j = 60;
        long minutes = timeUnit.toMinutes(diffMillis) % j;
        long seconds = timeUnit.toSeconds(diffMillis) % j;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.getDefault(), "%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(hours), Long.valueOf(minutes), Long.valueOf(seconds)}, 3));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final String formatAmount(String amount) {
        if (amount == null || StringsKt__StringsJVMKt.isBlank(amount)) {
            return "";
        }
        Double doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(amount);
        if (doubleOrNull == null) {
            return amount;
        }
        double dDoubleValue = doubleOrNull.doubleValue();
        return dDoubleValue % 1.0d == 0.0d ? String.valueOf((long) dDoubleValue) : amount;
    }

    public final void updateCouponViewsAlpha(boolean isUnfinished) {
        float f = isUnfinished ? 0.5f : 1.0f;
        TextView textView = this.tvPrice;
        View view = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPrice");
            textView = null;
        }
        textView.setAlpha(f);
        TextView textView2 = this.tvTitle;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            textView2 = null;
        }
        textView2.setAlpha(f);
        View view2 = this.avatarList;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avatarList");
        } else {
            view = view2;
        }
        view.setAlpha(f);
    }

    @Override // android.view.View
    public void onSizeChanged(int w, int h, int oldw, int oldh) {
        int i;
        super.onSizeChanged(w, h, oldw, oldh);
        if (w != oldw) {
            if (w < ((int) Resource.getDimens(R$dimen.dp_300))) {
                i = R$drawable.bg_group_coupon_short;
            } else {
                i = R$drawable.bg_group_coupon_long;
            }
            ImageView imageView = this.ivBg2;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivBg2");
                imageView = null;
            }
            imageView.setImageResource(i);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.lastEndTime;
        if (str == null || this.countdownJob != null) {
            return;
        }
        startCountdown(str);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        stopCountdown();
    }

    public final void setCountdown(int remainCount, @NotNull String countdown) {
        Intrinsics.checkNotNullParameter(countdown, "countdown");
        String strValueOf = String.valueOf(remainCount);
        String string = getContext().getString(R$string.countdown_remain_format, strValueOf, countdown);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) string, strValueOf, 0, false, 6, (Object) null);
        if (iIndexOf$default >= 0) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(-55230), iIndexOf$default, strValueOf.length() + iIndexOf$default, 33);
        }
        int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) string, countdown, 0, false, 6, (Object) null);
        if (iIndexOf$default2 >= 0) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(-55230), iIndexOf$default2, countdown.length() + iIndexOf$default2, 33);
        }
        ArrayList<Pair> arrayList = new ArrayList();
        arrayList.add(TuplesKt.m86450to(0, Integer.valueOf(RangesKt___RangesKt.coerceAtLeast(iIndexOf$default, 0))));
        if (iIndexOf$default >= 0) {
            arrayList.add(TuplesKt.m86450to(Integer.valueOf(iIndexOf$default + strValueOf.length()), Integer.valueOf(RangesKt___RangesKt.coerceAtLeast(iIndexOf$default2, 0))));
        }
        if (iIndexOf$default2 >= 0) {
            arrayList.add(TuplesKt.m86450to(Integer.valueOf(iIndexOf$default2 + countdown.length()), Integer.valueOf(string.length())));
        }
        for (Pair pair : arrayList) {
            int iIntValue = ((Number) pair.component1()).intValue();
            int iIntValue2 = ((Number) pair.component2()).intValue();
            if (iIntValue < iIntValue2) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(-27744), iIntValue, iIntValue2, 33);
            }
        }
        TextView textView = this.tvCountdown;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCountdown");
            textView = null;
        }
        textView.setText(spannableStringBuilder);
    }

    public final void setAvatarList(@NotNull List<String> avatarUrlList, int totalCount, int currentCount) {
        int i;
        Intrinsics.checkNotNullParameter(avatarUrlList, "avatarUrlList");
        ImageView[] imageViewArr = new ImageView[3];
        ImageView imageView = this.ivAvatar1;
        ImageView imageView2 = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAvatar1");
            imageView = null;
        }
        imageViewArr[0] = imageView;
        ImageView imageView3 = this.ivAvatar2;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAvatar2");
            imageView3 = null;
        }
        imageViewArr[1] = imageView3;
        ImageView imageView4 = this.ivAvatar3;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAvatar3");
        } else {
            imageView2 = imageView4;
        }
        imageViewArr[2] = imageView2;
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) imageViewArr);
        GlideCircleBorderTransform glideCircleBorderTransform = new GlideCircleBorderTransform(Resource.getDimens(R$dimen.dp_0_5), -1, 0.0f, 4, null);
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(totalCount, 3);
        int iCoerceAtMost2 = RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast(currentCount - (totalCount - iCoerceAtMost), 0), avatarUrlList.size());
        int size = listListOf.size();
        int i2 = 0;
        while (i2 < size) {
            ImageView imageView5 = (ImageView) listListOf.get(i2);
            if (i2 < iCoerceAtMost) {
                imageView5.setVisibility(0);
                if (i2 < iCoerceAtMost2) {
                    int size2 = (avatarUrlList.size() - iCoerceAtMost2) + i2;
                    if (size2 >= 0 && size2 < avatarUrlList.size()) {
                        i = i2;
                        ImageViewExtensionsKt.load(imageView5, avatarUrlList.get(size2), (com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : com.tmall.campus.p1499ui.R$drawable.avatar_placeholder, (com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : glideCircleBorderTransform, (RequestListener<Drawable>) ((com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                    } else {
                        i = i2;
                        imageView5.setImageResource(com.tmall.campus.p1499ui.R$drawable.avatar_placeholder);
                    }
                } else {
                    i = i2;
                    imageView5.setImageResource(R$drawable.ic_orange_unknown);
                }
            } else {
                i = i2;
                imageView5.setVisibility(8);
            }
            i2 = i + 1;
        }
    }
}
