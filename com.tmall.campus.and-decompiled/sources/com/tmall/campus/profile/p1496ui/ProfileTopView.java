package com.tmall.campus.profile.p1496ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.accs.common.Constants;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.enums.AuthStatus;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.GlideCircleBorderTransform;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.profile.R$drawable;
import com.tmall.campus.profile.R$id;
import com.tmall.campus.profile.R$layout;
import com.tmall.campus.profile.bean.ProfileFrameworkV2Info;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.user.biz.UserInfo;
import com.tmall.campus.utils.TextUtil;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ProfileTopView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u00102\u001a\u00020\u001aH\u0002J\b\u00103\u001a\u00020\u001aH\u0002J\b\u00104\u001a\u00020\u001aH\u0002J\u0010\u00105\u001a\u00020\u001a2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0010\u00106\u001a\u00020\u001a2\u0006\u00107\u001a\u00020\u0010H\u0002J\b\u00108\u001a\u00020\u001aH\u0002J\u001a\u00109\u001a\u00020\u001a2\u0012\u0010:\u001a\u000e\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020\u001a0;J\u0010\u0010=\u001a\u00020\u001a2\b\u0010>\u001a\u0004\u0018\u00010?J\u0010\u0010@\u001a\u00020\u001a2\b\u00107\u001a\u0004\u0018\u00010\u0010J\u0010\u0010A\u001a\u00020\u001a2\u0006\u00107\u001a\u00020\u0010H\u0002J\b\u0010B\u001a\u00020\u001aH\u0002J\u0010\u0010C\u001a\u00020\u001a2\u0006\u00107\u001a\u00020\u0010H\u0002J\b\u0010D\u001a\u00020\u001aH\u0002J\u0012\u0010E\u001a\u00020\u001a2\b\u0010F\u001a\u0004\u0018\u00010GH\u0002J\u0010\u0010H\u001a\u00020\u001a2\u0006\u00107\u001a\u00020\u0010H\u0002R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\"\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001c\"\u0004\b\"\u0010\u001eR\"\u0010#\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001c\"\u0004\b%\u0010\u001eR\u000e\u0010&\u001a\u00020'X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020'X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020'X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020'X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020'X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020'X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020'X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020'X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020'X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020'X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020'X\u0082.¢\u0006\u0002\n\u0000¨\u0006I"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/ProfileTopView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "clAuthCapsule", "Landroid/widget/LinearLayout;", "currentMemberType", "Lcom/tmall/campus/profile/ui/ProfileMemberType;", "currentUserInfo", "Lcom/tmall/campus/user/biz/UserInfo;", "ivAuthCapsuleArrow", "Landroid/widget/ImageView;", "ivAvatar", "ivAvatarVip", "ivProfile", "ivSeniorAuthGuideArrow", "llSeniorAuthGuide", "onEditUserInfoClickListener", "Lkotlin/Function0;", "", "getOnEditUserInfoClickListener", "()Lkotlin/jvm/functions/Function0;", "setOnEditUserInfoClickListener", "(Lkotlin/jvm/functions/Function0;)V", "onStudentAuthClickListener", "", "getOnStudentAuthClickListener", "setOnStudentAuthClickListener", "onToProfilePostClickListener", "getOnToProfilePostClickListener", "setOnToProfilePostClickListener", "tvAuthCapsuleText", "Landroid/widget/TextView;", "tvCampusName", "tvFansLabel", "tvFansNum", "tvFollowLabel", "tvFollowNum", "tvSeniorAuthGuideText", "tvSeniorIdentity", "tvThumbLabel", "tvThumbNum", "tvUserName", "adjustUserNameWidth", "applyMemberTheme", "clearUserUI", "initView", "loadAvatar", Constants.KEY_USER_ID, "registerListener", "setOnItemClickListener", "listener", "Lkotlin/Function1;", "", "setSocialInfo", "socialInfo", "Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$SocialInfo;", "setUserInfo", "showAuthenticatedUI", "showUnauthenticatedUI", "updateAuthStatus", "updateAvatarVipIcon", "updateMemberType", "memberInfo", "Lcom/tmall/campus/user/biz/UserInfo$MemberInfo;", "updateUserInfo", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nProfileTopView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileTopView.kt\ncom/tmall/campus/profile/ui/ProfileTopView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,291:1\n1#2:292\n*E\n"})
public final class ProfileTopView extends ConstraintLayout {
    public LinearLayout clAuthCapsule;

    @NotNull
    public ProfileMemberType currentMemberType;

    @Nullable
    public UserInfo currentUserInfo;
    public ImageView ivAuthCapsuleArrow;
    public ImageView ivAvatar;
    public ImageView ivAvatarVip;
    public ImageView ivProfile;
    public ImageView ivSeniorAuthGuideArrow;
    public LinearLayout llSeniorAuthGuide;

    @Nullable
    public Function0<Unit> onEditUserInfoClickListener;

    @Nullable
    public Function0<Boolean> onStudentAuthClickListener;

    @Nullable
    public Function0<Unit> onToProfilePostClickListener;
    public TextView tvAuthCapsuleText;
    public TextView tvCampusName;
    public TextView tvFansLabel;
    public TextView tvFansNum;
    public TextView tvFollowLabel;
    public TextView tvFollowNum;
    public TextView tvSeniorAuthGuideText;
    public TextView tvSeniorIdentity;
    public TextView tvThumbLabel;
    public TextView tvThumbNum;
    public TextView tvUserName;

    /* JADX INFO: compiled from: ProfileTopView.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProfileMemberType.values().length];
            try {
                iArr[ProfileMemberType.VIP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProfileMemberType.SVIP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final void setOnItemClickListener(@NotNull Function1<? super String, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Nullable
    public final Function0<Unit> getOnEditUserInfoClickListener() {
        return this.onEditUserInfoClickListener;
    }

    public final void setOnEditUserInfoClickListener(@Nullable Function0<Unit> function0) {
        this.onEditUserInfoClickListener = function0;
    }

    @Nullable
    public final Function0<Boolean> getOnStudentAuthClickListener() {
        return this.onStudentAuthClickListener;
    }

    public final void setOnStudentAuthClickListener(@Nullable Function0<Boolean> function0) {
        this.onStudentAuthClickListener = function0;
    }

    @Nullable
    public final Function0<Unit> getOnToProfilePostClickListener() {
        return this.onToProfilePostClickListener;
    }

    public final void setOnToProfilePostClickListener(@Nullable Function0<Unit> function0) {
        this.onToProfilePostClickListener = function0;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProfileTopView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProfileTopView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileTopView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.currentMemberType = ProfileMemberType.NONE;
        initView(context);
    }

    private final void initView(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.view_profile_top, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R$id.iv_avatar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.ivAvatar = (ImageView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.iv_avatar_vip);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.ivAvatarVip = (ImageView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R$id.tv_user_name);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.tvUserName = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R$id.cl_auth_capsule);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.clAuthCapsule = (LinearLayout) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R$id.tv_auth_capsule_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.tvAuthCapsuleText = (TextView) viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(R$id.iv_auth_capsule_arrow);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.ivAuthCapsuleArrow = (ImageView) viewFindViewById6;
        View viewFindViewById7 = viewInflate.findViewById(R$id.tv_campus_name);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.tvCampusName = (TextView) viewFindViewById7;
        View viewFindViewById8 = viewInflate.findViewById(R$id.iv_profile);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.ivProfile = (ImageView) viewFindViewById8;
        View viewFindViewById9 = viewInflate.findViewById(R$id.tv_senior_identity);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.tvSeniorIdentity = (TextView) viewFindViewById9;
        View viewFindViewById10 = viewInflate.findViewById(R$id.ll_senior_auth_guide);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.llSeniorAuthGuide = (LinearLayout) viewFindViewById10;
        View viewFindViewById11 = viewInflate.findViewById(R$id.tv_senior_auth_guide_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.tvSeniorAuthGuideText = (TextView) viewFindViewById11;
        View viewFindViewById12 = viewInflate.findViewById(R$id.iv_senior_auth_guide_arrow);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        this.ivSeniorAuthGuideArrow = (ImageView) viewFindViewById12;
        View viewFindViewById13 = viewInflate.findViewById(R$id.tv_follow_num);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        this.tvFollowNum = (TextView) viewFindViewById13;
        View viewFindViewById14 = viewInflate.findViewById(R$id.tv_follow_label);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        this.tvFollowLabel = (TextView) viewFindViewById14;
        View viewFindViewById15 = viewInflate.findViewById(R$id.tv_fans_num);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
        this.tvFansNum = (TextView) viewFindViewById15;
        View viewFindViewById16 = viewInflate.findViewById(R$id.tv_fans_label);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
        this.tvFansLabel = (TextView) viewFindViewById16;
        View viewFindViewById17 = viewInflate.findViewById(R$id.tv_thumb_num);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById17, "findViewById(...)");
        this.tvThumbNum = (TextView) viewFindViewById17;
        View viewFindViewById18 = viewInflate.findViewById(R$id.tv_thumb_label);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById18, "findViewById(...)");
        this.tvThumbLabel = (TextView) viewFindViewById18;
        registerListener();
    }

    private final void registerListener() {
        TextView textView = this.tvUserName;
        LinearLayout linearLayout = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvUserName");
            textView = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(textView, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.ProfileTopView.registerListener.1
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
                Function0<Unit> onEditUserInfoClickListener = ProfileTopView.this.getOnEditUserInfoClickListener();
                if (onEditUserInfoClickListener != null) {
                    onEditUserInfoClickListener.invoke();
                }
            }
        });
        LinearLayout linearLayout2 = this.clAuthCapsule;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clAuthCapsule");
            linearLayout2 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(linearLayout2, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.ProfileTopView.registerListener.2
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
                Logger.viewClick$default(Logger.INSTANCE, "Page_Mine", BlockEnum.PAID_VIP_CERTIFICATION.getBlock(), null, 4, null);
                Function0<Boolean> onStudentAuthClickListener = ProfileTopView.this.getOnStudentAuthClickListener();
                if (onStudentAuthClickListener != null) {
                    onStudentAuthClickListener.invoke();
                }
            }
        });
        LinearLayout linearLayout3 = this.llSeniorAuthGuide;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llSeniorAuthGuide");
        } else {
            linearLayout = linearLayout3;
        }
        ViewExtensionsKt.setOnThrottleClickListener(linearLayout, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.ProfileTopView.registerListener.3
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
                Logger.viewClick$default(Logger.INSTANCE, "Page_Mine", BlockEnum.PAID_VIP_CERTIFICATION.getBlock(), null, 4, null);
                Function0<Boolean> onStudentAuthClickListener = ProfileTopView.this.getOnStudentAuthClickListener();
                if (onStudentAuthClickListener != null) {
                    onStudentAuthClickListener.invoke();
                }
            }
        });
        ViewExtensionsKt.setOnThrottleClickListener(this, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.ProfileTopView.registerListener.4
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
                Logger.viewClick$default(Logger.INSTANCE, "Page_Mine", BlockEnum.POST_PERSONAL_PAGE.getBlock(), null, 4, null);
                Function0<Unit> onToProfilePostClickListener = ProfileTopView.this.getOnToProfilePostClickListener();
                if (onToProfilePostClickListener != null) {
                    onToProfilePostClickListener.invoke();
                }
            }
        });
    }

    public final void setUserInfo(@Nullable UserInfo userInfo) {
        if (userInfo == null) {
            clearUserUI();
            return;
        }
        updateMemberType(userInfo.getMemberInfo());
        updateUserInfo(userInfo);
        updateAuthStatus(userInfo);
    }

    public final void updateMemberType(UserInfo.MemberInfo memberInfo) {
        ProfileMemberType profileMemberType;
        if (memberInfo != null && Intrinsics.areEqual(memberInfo.getExpired(), Boolean.FALSE) && Intrinsics.areEqual(memberInfo.getCardType(), "PREMIUM")) {
            profileMemberType = ProfileMemberType.SVIP;
        } else {
            profileMemberType = (memberInfo != null && Intrinsics.areEqual(memberInfo.getExpired(), Boolean.FALSE) && Intrinsics.areEqual(memberInfo.getCardType(), "BASIC")) ? ProfileMemberType.VIP : ProfileMemberType.NONE;
        }
        this.currentMemberType = profileMemberType;
    }

    private final void updateUserInfo(UserInfo userInfo) {
        this.currentUserInfo = userInfo;
        TextView textView = this.tvUserName;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvUserName");
            textView = null;
        }
        String campusNickName = userInfo.getCampusNickName();
        if (campusNickName == null) {
            campusNickName = userInfo.getMidNickName();
        }
        textView.setText(campusNickName);
        adjustUserNameWidth();
    }

    public final void adjustUserNameWidth() {
        TextView textView = this.tvUserName;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvUserName");
            textView = null;
        }
        textView.post(new Runnable() { // from class: com.tmall.campus.profile.ui.ProfileTopView$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                ProfileTopView.adjustUserNameWidth$lambda$1(this.f$0);
            }
        });
    }

    public static final void adjustUserNameWidth$lambda$1(ProfileTopView this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        TextView textView = this$0.tvUserName;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvUserName");
            textView = null;
        }
        Layout layout = textView.getLayout();
        if (layout == null) {
            return;
        }
        float lineWidth = layout.getLineWidth(0);
        TextView textView3 = this$0.tvUserName;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvUserName");
            textView3 = null;
        }
        int compoundPaddingStart = textView3.getCompoundPaddingStart();
        TextView textView4 = this$0.tvUserName;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvUserName");
            textView4 = null;
        }
        int compoundPaddingEnd = (int) (lineWidth + compoundPaddingStart + textView4.getCompoundPaddingEnd() + 0.5f);
        TextView textView5 = this$0.tvUserName;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvUserName");
            textView5 = null;
        }
        if (compoundPaddingEnd < textView5.getWidth()) {
            TextView textView6 = this$0.tvUserName;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvUserName");
                textView6 = null;
            }
            ViewGroup.LayoutParams layoutParams = textView6.getLayoutParams();
            layoutParams.width = compoundPaddingEnd;
            TextView textView7 = this$0.tvUserName;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvUserName");
            } else {
                textView2 = textView7;
            }
            textView2.setLayoutParams(layoutParams);
        }
    }

    public final void updateAuthStatus(UserInfo userInfo) {
        loadAvatar(userInfo);
        if (userInfo.isStudentOrSeniorAuthed()) {
            showAuthenticatedUI(userInfo);
        } else {
            showUnauthenticatedUI();
        }
        applyMemberTheme();
    }

    public final void showAuthenticatedUI(UserInfo userInfo) {
        LinearLayout linearLayout = this.clAuthCapsule;
        View view = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clAuthCapsule");
            linearLayout = null;
        }
        ViewExtensionsKt.gone(linearLayout);
        UserInfo.StudentAuth studentAuth = userInfo.getStudentAuth();
        String authStatus = studentAuth != null ? studentAuth.getAuthStatus() : null;
        AuthStatus authStatus2 = AuthStatus.AUTHENTICATED;
        boolean zAreEqual = Intrinsics.areEqual(authStatus, authStatus2.getValue());
        UserInfo.StudentAuth seniorStudentAuth = userInfo.getSeniorStudentAuth();
        boolean zAreEqual2 = Intrinsics.areEqual(seniorStudentAuth != null ? seniorStudentAuth.getAuthStatus() : null, authStatus2.getValue());
        if (!zAreEqual) {
            if (zAreEqual2) {
                TextView textView = this.tvCampusName;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvCampusName");
                    textView = null;
                }
                ViewExtensionsKt.gone(textView);
                TextView textView2 = this.tvSeniorIdentity;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvSeniorIdentity");
                    textView2 = null;
                }
                ViewExtensionsKt.visible(textView2);
                LinearLayout linearLayout2 = this.llSeniorAuthGuide;
                if (linearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("llSeniorAuthGuide");
                } else {
                    view = linearLayout2;
                }
                ViewExtensionsKt.visible(view);
                return;
            }
            return;
        }
        TextView textView3 = this.tvSeniorIdentity;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSeniorIdentity");
            textView3 = null;
        }
        ViewExtensionsKt.gone(textView3);
        LinearLayout linearLayout3 = this.llSeniorAuthGuide;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llSeniorAuthGuide");
            linearLayout3 = null;
        }
        ViewExtensionsKt.gone(linearLayout3);
        UserInfo.StudentAuth studentAuth2 = userInfo.getStudentAuth();
        String campusName = studentAuth2 != null ? studentAuth2.getCampusName() : null;
        if (campusName != null && !StringsKt__StringsJVMKt.isBlank(campusName)) {
            TextView textView4 = this.tvCampusName;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvCampusName");
                textView4 = null;
            }
            textView4.setText(campusName);
            TextView textView5 = this.tvCampusName;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvCampusName");
            } else {
                view = textView5;
            }
            ViewExtensionsKt.visible(view);
            return;
        }
        TextView textView6 = this.tvCampusName;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCampusName");
        } else {
            view = textView6;
        }
        ViewExtensionsKt.gone(view);
    }

    public final void showUnauthenticatedUI() {
        TextView textView = this.tvCampusName;
        LinearLayout linearLayout = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCampusName");
            textView = null;
        }
        ViewExtensionsKt.gone(textView);
        TextView textView2 = this.tvSeniorIdentity;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSeniorIdentity");
            textView2 = null;
        }
        ViewExtensionsKt.gone(textView2);
        LinearLayout linearLayout2 = this.llSeniorAuthGuide;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llSeniorAuthGuide");
            linearLayout2 = null;
        }
        ViewExtensionsKt.gone(linearLayout2);
        LinearLayout linearLayout3 = this.clAuthCapsule;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clAuthCapsule");
        } else {
            linearLayout = linearLayout3;
        }
        ViewExtensionsKt.visible(linearLayout);
    }

    public final void applyMemberTheme() {
        ProfileMemberType profileMemberType = this.currentMemberType;
        UserInfo userInfo = this.currentUserInfo;
        int nicknameColor = (userInfo != null && userInfo.isStudentOrSeniorAuthed() && profileMemberType == ProfileMemberType.NONE) ? -11914969 : profileMemberType.getNicknameColor();
        TextView textView = this.tvUserName;
        ImageView imageView = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvUserName");
            textView = null;
        }
        textView.setTextColor(nicknameColor);
        TextView textView2 = this.tvFollowNum;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvFollowNum");
            textView2 = null;
        }
        textView2.setTextColor(profileMemberType.getNumberColor());
        TextView textView3 = this.tvFansNum;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvFansNum");
            textView3 = null;
        }
        textView3.setTextColor(profileMemberType.getNumberColor());
        TextView textView4 = this.tvThumbNum;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvThumbNum");
            textView4 = null;
        }
        textView4.setTextColor(profileMemberType.getNumberColor());
        TextView textView5 = this.tvFollowLabel;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvFollowLabel");
            textView5 = null;
        }
        textView5.setTextColor(profileMemberType.getLabelColor());
        TextView textView6 = this.tvFansLabel;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvFansLabel");
            textView6 = null;
        }
        textView6.setTextColor(profileMemberType.getLabelColor());
        TextView textView7 = this.tvThumbLabel;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvThumbLabel");
            textView7 = null;
        }
        textView7.setTextColor(profileMemberType.getLabelColor());
        TextView textView8 = this.tvCampusName;
        if (textView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCampusName");
            textView8 = null;
        }
        textView8.setTextColor(profileMemberType.getCampusNameColor());
        TextView textView9 = this.tvSeniorIdentity;
        if (textView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSeniorIdentity");
            textView9 = null;
        }
        textView9.setTextColor(profileMemberType.getCampusNameColor());
        LinearLayout linearLayout = this.clAuthCapsule;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clAuthCapsule");
            linearLayout = null;
        }
        linearLayout.setBackgroundResource(profileMemberType.getCapsuleBackgroundRes());
        TextView textView10 = this.tvAuthCapsuleText;
        if (textView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvAuthCapsuleText");
            textView10 = null;
        }
        textView10.setTextColor(profileMemberType.getCapsuleTextColor());
        ImageView imageView2 = this.ivAuthCapsuleArrow;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAuthCapsuleArrow");
            imageView2 = null;
        }
        imageView2.setImageResource(profileMemberType.getAuthArrowRes());
        if (profileMemberType == ProfileMemberType.NONE) {
            LinearLayout linearLayout2 = this.llSeniorAuthGuide;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llSeniorAuthGuide");
                linearLayout2 = null;
            }
            linearLayout2.setBackgroundResource(R$drawable.bg_senior_auth_guide);
            TextView textView11 = this.tvSeniorAuthGuideText;
            if (textView11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvSeniorAuthGuideText");
                textView11 = null;
            }
            textView11.setTextColor(-1);
            ImageView imageView3 = this.ivSeniorAuthGuideArrow;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivSeniorAuthGuideArrow");
                imageView3 = null;
            }
            imageView3.setImageResource(com.tmall.campus.p1499ui.R$drawable.ic_right_arrow);
        } else {
            LinearLayout linearLayout3 = this.llSeniorAuthGuide;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llSeniorAuthGuide");
                linearLayout3 = null;
            }
            linearLayout3.setBackgroundResource(profileMemberType.getCapsuleBackgroundRes());
            TextView textView12 = this.tvSeniorAuthGuideText;
            if (textView12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvSeniorAuthGuideText");
                textView12 = null;
            }
            textView12.setTextColor(profileMemberType.getCapsuleTextColor());
            ImageView imageView4 = this.ivSeniorAuthGuideArrow;
            if (imageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivSeniorAuthGuideArrow");
                imageView4 = null;
            }
            imageView4.setImageResource(profileMemberType.getAuthArrowRes());
        }
        ImageView imageView5 = this.ivProfile;
        if (imageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivProfile");
        } else {
            imageView = imageView5;
        }
        imageView.setImageResource(profileMemberType.getProfileArrowRes());
        updateAvatarVipIcon();
        UserInfo userInfo2 = this.currentUserInfo;
        if (userInfo2 != null) {
            loadAvatar(userInfo2);
        }
    }

    public final void updateAvatarVipIcon() {
        int i = WhenMappings.$EnumSwitchMapping$0[this.currentMemberType.ordinal()];
        ImageView imageView = null;
        if (i == 1) {
            ImageView imageView2 = this.ivAvatarVip;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivAvatarVip");
                imageView2 = null;
            }
            imageView2.setImageResource(R$drawable.ic_avatar_vip);
            ImageView imageView3 = this.ivAvatarVip;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivAvatarVip");
            } else {
                imageView = imageView3;
            }
            ViewExtensionsKt.visible(imageView);
            return;
        }
        if (i == 2) {
            ImageView imageView4 = this.ivAvatarVip;
            if (imageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivAvatarVip");
                imageView4 = null;
            }
            imageView4.setImageResource(R$drawable.ic_avatar_svip);
            ImageView imageView5 = this.ivAvatarVip;
            if (imageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivAvatarVip");
            } else {
                imageView = imageView5;
            }
            ViewExtensionsKt.visible(imageView);
            return;
        }
        ImageView imageView6 = this.ivAvatarVip;
        if (imageView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAvatarVip");
        } else {
            imageView = imageView6;
        }
        ViewExtensionsKt.gone(imageView);
    }

    public final void loadAvatar(UserInfo userInfo) {
        String avatarUrl = userInfo.getAvatarUrl();
        String defaultAvatar = (avatarUrl == null || StringsKt__StringsJVMKt.isBlank(avatarUrl)) ? UserCenter.INSTANCE.getDefaultAvatar() : userInfo.getAvatarUrl();
        if (defaultAvatar != null) {
            ImageView imageView = this.ivAvatar;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
                imageView = null;
            }
            ImageViewExtensionsKt.load(imageView, defaultAvatar, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : com.tmall.campus.p1499ui.R$drawable.avatar_placeholder, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : new GlideCircleBorderTransform(Resource.getDimens(R$dimen.dp_1), this.currentMemberType.getAvatarBorderColor(), 0.0f, 4, null), (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
        }
    }

    public final void clearUserUI() {
        LinearLayout linearLayout = null;
        this.currentUserInfo = null;
        this.currentMemberType = ProfileMemberType.NONE;
        TextView textView = this.tvUserName;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvUserName");
            textView = null;
        }
        textView.setText("");
        ImageView imageView = this.ivAvatar;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
            imageView = null;
        }
        imageView.setImageDrawable(null);
        LinearLayout linearLayout2 = this.clAuthCapsule;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clAuthCapsule");
            linearLayout2 = null;
        }
        ViewExtensionsKt.gone(linearLayout2);
        TextView textView2 = this.tvCampusName;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCampusName");
            textView2 = null;
        }
        ViewExtensionsKt.gone(textView2);
        TextView textView3 = this.tvSeniorIdentity;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSeniorIdentity");
            textView3 = null;
        }
        ViewExtensionsKt.gone(textView3);
        LinearLayout linearLayout3 = this.llSeniorAuthGuide;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llSeniorAuthGuide");
        } else {
            linearLayout = linearLayout3;
        }
        ViewExtensionsKt.gone(linearLayout);
        applyMemberTheme();
    }

    public final void setSocialInfo(@Nullable ProfileFrameworkV2Info.SocialInfo socialInfo) {
        String postPraiseCount;
        Integer intOrNull;
        String fansCount;
        Integer intOrNull2;
        String followCount;
        Integer intOrNull3;
        TextView textView = this.tvFollowNum;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvFollowNum");
            textView = null;
        }
        TextUtil textUtil = TextUtil.INSTANCE;
        int iIntValue = 0;
        textView.setText(textUtil.formatFansCount((socialInfo == null || (followCount = socialInfo.getFollowCount()) == null || (intOrNull3 = StringsKt__StringNumberConversionsKt.toIntOrNull(followCount)) == null) ? 0 : intOrNull3.intValue()));
        TextView textView3 = this.tvFansNum;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvFansNum");
            textView3 = null;
        }
        textView3.setText(textUtil.formatFansCount((socialInfo == null || (fansCount = socialInfo.getFansCount()) == null || (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(fansCount)) == null) ? 0 : intOrNull2.intValue()));
        TextView textView4 = this.tvThumbNum;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvThumbNum");
        } else {
            textView2 = textView4;
        }
        if (socialInfo != null && (postPraiseCount = socialInfo.getPostPraiseCount()) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(postPraiseCount)) != null) {
            iIntValue = intOrNull.intValue();
        }
        textView2.setText(textUtil.formatFansCount(iIntValue));
    }
}
