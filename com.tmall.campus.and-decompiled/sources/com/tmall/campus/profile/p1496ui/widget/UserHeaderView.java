package com.tmall.campus.profile.p1496ui.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.StyleSpan;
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
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.R$drawable;
import com.tmall.campus.p1499ui.R$string;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.bean.PostUserInfo;
import com.tmall.campus.p1499ui.enums.AuthStatus;
import com.tmall.campus.p1499ui.util.GlideCircleBorderTransform;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.util.SocialAuthMarkUtil;
import com.tmall.campus.p1499ui.widget.ExpandTextView;
import com.tmall.campus.p1499ui.widget.flowlayout.FlowLayout;
import com.tmall.campus.photoselector.PhotoPreviewUtil;
import com.tmall.campus.profile.R$id;
import com.tmall.campus.profile.R$layout;
import com.tmall.campus.profile.bean.PostTagResourceData;
import com.tmall.campus.profile.utils.CustomVerticalAlignmentSpan;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.TextUtil;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.extensions.TextViewExtensionsKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: UserHeaderView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u001e\u0010:\u001a\u00020\u001a2\u0006\u0010;\u001a\u00020.2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020>0=H\u0002J\u001e\u0010?\u001a\u00020\u001a2\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010@\u001a\b\u0012\u0004\u0012\u00020>0AH\u0002J(\u0010B\u001a\u00020\u001a2\u0006\u0010C\u001a\u00020(2\u0006\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020IH\u0002J\u0006\u0010J\u001a\u00020\u001aJ\u0010\u0010K\u001a\u00020\u001a2\u0006\u0010;\u001a\u00020.H\u0002J\u000e\u0010L\u001a\u00020\u001a2\u0006\u0010-\u001a\u00020.J\u0010\u0010M\u001a\u00020\u001a2\u0006\u0010;\u001a\u00020.H\u0002J\u0010\u0010N\u001a\u00020\u001a2\u0006\u0010;\u001a\u00020.H\u0002J\u001e\u0010O\u001a\u00020\u001a2\u0016\u0010P\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010(\u0012\u0004\u0012\u00020\u001a\u0018\u00010'J\u0016\u0010Q\u001a\u00020\u001a2\u000e\u0010P\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019J\u0018\u0010R\u001a\u00020\u001a2\u0006\u0010C\u001a\u00020(2\u0006\u0010F\u001a\u00020GH\u0002J\u000e\u0010S\u001a\u00020\u001a2\u0006\u0010T\u001a\u00020UJ\u000e\u0010V\u001a\u00020\u001a2\u0006\u0010W\u001a\u00020UJ\u000e\u0010X\u001a\u00020\u001a2\u0006\u0010Y\u001a\u00020UJ\u0010\u0010Z\u001a\u00020\u001a2\u0006\u0010;\u001a\u00020.H\u0002R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001c\"\u0004\b!\u0010\u001eR\u0016\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010#\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001c\"\u0004\b%\u0010\u001eR*\u0010&\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010(\u0012\u0004\u0012\u00020\u001a\u0018\u00010'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u0010\u0010-\u001a\u0004\u0018\u00010.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u000200X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u000200X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u000203X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u000200X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u000200X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000200X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u000200X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000209X\u0082.¢\u0006\u0002\n\u0000¨\u0006["}, m86443d2 = {"Lcom/tmall/campus/profile/ui/widget/UserHeaderView;", "Landroid/widget/LinearLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "clEditProfile", "Landroidx/constraintlayout/widget/ConstraintLayout;", "clMask", "clProfileUser", "clRealEducation", "flowLayout", "Lcom/tmall/campus/ui/widget/flowlayout/FlowLayout;", "ivAvatar", "Landroid/widget/ImageView;", "ivOfficialAuth", "ivRealEducation", "margin1", "margin2", "onAttentionClickListener", "Lkotlin/Function0;", "", "getOnAttentionClickListener", "()Lkotlin/jvm/functions/Function0;", "setOnAttentionClickListener", "(Lkotlin/jvm/functions/Function0;)V", "onBackgroundClickListener", "getOnBackgroundClickListener", "setOnBackgroundClickListener", "onEditProfileListener", "onFansClickListener", "getOnFansClickListener", "setOnFansClickListener", "onRealEducationListener", "Lkotlin/Function1;", "", "getOnRealEducationListener", "()Lkotlin/jvm/functions/Function1;", "setOnRealEducationListener", "(Lkotlin/jvm/functions/Function1;)V", "postUserInfo", "Lcom/tmall/campus/ui/bean/PostUserInfo;", "tvAttention", "Landroid/widget/TextView;", "tvCampusName", "tvDescription", "Lcom/tmall/campus/ui/widget/ExpandTextView;", "tvFans", "tvLike", "tvNickname", "tvRealEducation", "viewBg", "Landroid/view/View;", "addAgeOrSexTag", Constants.KEY_USER_ID, "mutableList", "", "Lcom/tmall/campus/profile/bean/PostTagResourceData;", "addLabels", "data", "", "handleRegex", "content", "regex", "Lkotlin/text/Regex;", "builder", "Landroid/text/SpannableStringBuilder;", "size", "", "initView", "setAttentionContent", "setData", "setFansContent", "setLikeContent", "setOnAuthenticationListener", "listener", "setOnEditUserInfoListener", "setRichText", "updateAttentionView", "attentionStatus", "", "updateFansView", "fansStatus", "updateLikeView", "likeStatus", "updateView", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nUserHeaderView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserHeaderView.kt\ncom/tmall/campus/profile/ui/widget/UserHeaderView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,321:1\n1#2:322\n1855#3,2:323\n1313#4,2:325\n*S KotlinDebug\n*F\n+ 1 UserHeaderView.kt\ncom/tmall/campus/profile/ui/widget/UserHeaderView\n*L\n151#1:323,2\n251#1:325,2\n*E\n"})
public final class UserHeaderView extends LinearLayout {
    public ConstraintLayout clEditProfile;
    public ConstraintLayout clMask;
    public ConstraintLayout clProfileUser;
    public ConstraintLayout clRealEducation;
    public FlowLayout flowLayout;
    public ImageView ivAvatar;
    public ImageView ivOfficialAuth;
    public ImageView ivRealEducation;
    public final int margin1;
    public final int margin2;

    @Nullable
    public Function0<Unit> onAttentionClickListener;

    @Nullable
    public Function0<Unit> onBackgroundClickListener;

    @Nullable
    public Function0<Unit> onEditProfileListener;

    @Nullable
    public Function0<Unit> onFansClickListener;

    @Nullable
    public Function1<? super String, Unit> onRealEducationListener;

    @Nullable
    public PostUserInfo postUserInfo;
    public TextView tvAttention;
    public TextView tvCampusName;
    public ExpandTextView tvDescription;
    public TextView tvFans;
    public TextView tvLike;
    public TextView tvNickname;
    public TextView tvRealEducation;
    public View viewBg;

    @Nullable
    public final Function1<String, Unit> getOnRealEducationListener() {
        return this.onRealEducationListener;
    }

    public final void setOnRealEducationListener(@Nullable Function1<? super String, Unit> function1) {
        this.onRealEducationListener = function1;
    }

    @Nullable
    public final Function0<Unit> getOnBackgroundClickListener() {
        return this.onBackgroundClickListener;
    }

    public final void setOnBackgroundClickListener(@Nullable Function0<Unit> function0) {
        this.onBackgroundClickListener = function0;
    }

    @Nullable
    public final Function0<Unit> getOnAttentionClickListener() {
        return this.onAttentionClickListener;
    }

    public final void setOnAttentionClickListener(@Nullable Function0<Unit> function0) {
        this.onAttentionClickListener = function0;
    }

    @Nullable
    public final Function0<Unit> getOnFansClickListener() {
        return this.onFansClickListener;
    }

    public final void setOnFansClickListener(@Nullable Function0<Unit> function0) {
        this.onFansClickListener = function0;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UserHeaderView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UserHeaderView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserHeaderView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.margin1 = (int) Resource.getDimens(R$dimen.dp_1);
        this.margin2 = (int) Resource.getDimens(R$dimen.dp_2);
        initView();
    }

    public final void initView() {
        LayoutInflater.from(getContext()).inflate(R$layout.header_profile_user, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R$id.cl_profile_user);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.clProfileUser = (ConstraintLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.cl_mask);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.clMask = (ConstraintLayout) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.iv_avatar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.ivAvatar = (ImageView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R$id.tv_nickname);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.tvNickname = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R$id.cl_real_education);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.clRealEducation = (ConstraintLayout) viewFindViewById5;
        View viewFindViewById6 = findViewById(R$id.iv_real_education);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.ivRealEducation = (ImageView) viewFindViewById6;
        View viewFindViewById7 = findViewById(R$id.tv_real_education);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.tvRealEducation = (TextView) viewFindViewById7;
        View viewFindViewById8 = findViewById(R$id.cl_edit_profile);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.clEditProfile = (ConstraintLayout) viewFindViewById8;
        View viewFindViewById9 = findViewById(R$id.tv_campusname);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.tvCampusName = (TextView) viewFindViewById9;
        View viewFindViewById10 = findViewById(R$id.flowlayout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.flowLayout = (FlowLayout) viewFindViewById10;
        View viewFindViewById11 = findViewById(R$id.tv_personal_description);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.tvDescription = (ExpandTextView) viewFindViewById11;
        View viewFindViewById12 = findViewById(R$id.view_bg);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        this.viewBg = viewFindViewById12;
        View viewFindViewById13 = findViewById(R$id.iv_official_auth);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        this.ivOfficialAuth = (ImageView) viewFindViewById13;
        View viewFindViewById14 = findViewById(R$id.tv_attention);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        this.tvAttention = (TextView) viewFindViewById14;
        View viewFindViewById15 = findViewById(R$id.tv_fans);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
        this.tvFans = (TextView) viewFindViewById15;
        View viewFindViewById16 = findViewById(R$id.tv_like);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
        this.tvLike = (TextView) viewFindViewById16;
    }

    public final void setData(@NotNull PostUserInfo postUserInfo) {
        Intrinsics.checkNotNullParameter(postUserInfo, "postUserInfo");
        this.postUserInfo = postUserInfo;
        updateView(postUserInfo);
    }

    public final void updateView(final PostUserInfo userInfo) {
        String socialAuthType;
        String campusName;
        String avatarUrl = userInfo.getAvatarUrl();
        final String defaultAvatar = (avatarUrl == null || StringsKt__StringsJVMKt.isBlank(avatarUrl)) ? UserCenter.INSTANCE.getDefaultAvatar() : userInfo.getAvatarUrl();
        ConstraintLayout constraintLayout = null;
        if (defaultAvatar != null) {
            ImageView imageView = this.ivAvatar;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
                imageView = null;
            }
            ImageViewExtensionsKt.load(imageView, defaultAvatar, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : R$drawable.avatar_placeholder, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : new GlideCircleBorderTransform(Resource.getDimens(R$dimen.dp_1), -1, 0.0f, 4, null), (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            ImageView imageView2 = this.ivAvatar;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
                imageView2 = null;
            }
            ViewExtensionsKt.setOnThrottleClickListener(imageView2, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.widget.UserHeaderView$updateView$1$1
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
                    PhotoPreviewUtil.previewPicture$default(PhotoPreviewUtil.INSTANCE, this.this$0.getContext(), 0, CollectionsKt__CollectionsJVMKt.listOf(defaultAvatar), false, null, 16, null);
                }
            });
        }
        String campusNickName = userInfo.getCampusNickName();
        if (campusNickName != null) {
            TextView textView = this.tvNickname;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvNickname");
                textView = null;
            }
            textView.setText(campusNickName);
        }
        TextView textView2 = this.tvNickname;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvNickname");
            textView2 = null;
        }
        TextViewExtensionsKt.applyVipNicknameStyle(textView2, userInfo.getVipType());
        ConstraintLayout constraintLayout2 = this.clRealEducation;
        if (constraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clRealEducation");
            constraintLayout2 = null;
        }
        String authStatus = userInfo.getAuthStatus();
        AuthStatus authStatus2 = AuthStatus.AUTHENTICATED;
        if (Intrinsics.areEqual(authStatus, authStatus2.getValue()) && (campusName = userInfo.getCampusName()) != null && !StringsKt__StringsJVMKt.isBlank(campusName)) {
            ConstraintLayout constraintLayout3 = this.clRealEducation;
            if (constraintLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clRealEducation");
                constraintLayout3 = null;
            }
            ViewExtensionsKt.gone(constraintLayout3);
        } else {
            ImageView imageView3 = this.ivOfficialAuth;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivOfficialAuth");
                imageView3 = null;
            }
            ViewExtensionsKt.gone(imageView3);
            ConstraintLayout constraintLayout4 = this.clRealEducation;
            if (constraintLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clRealEducation");
                constraintLayout4 = null;
            }
            ViewExtensionsKt.visible(constraintLayout4);
            ConstraintLayout constraintLayout5 = this.clRealEducation;
            if (constraintLayout5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clRealEducation");
                constraintLayout5 = null;
            }
            constraintLayout5.setBackgroundResource(R$drawable.bg_post_no_education);
            ImageView imageView4 = this.ivRealEducation;
            if (imageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivRealEducation");
                imageView4 = null;
            }
            imageView4.setImageResource(R$drawable.ic_no_education);
            TextView textView3 = this.tvRealEducation;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvRealEducation");
                textView3 = null;
            }
            textView3.setText(Resource.getString(R$string.no_education));
            TextView textView4 = this.tvRealEducation;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvRealEducation");
                textView4 = null;
            }
            textView4.setTextColor(Resource.INSTANCE.getColor(R$color.color_BFBFBF));
            ViewExtensionsKt.setOnThrottleClickListener(constraintLayout2, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.widget.UserHeaderView$updateView$3$1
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
                    Function1<String, Unit> onRealEducationListener;
                    String strIsOneself = userInfo.isOneself();
                    if (strIsOneself != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(strIsOneself), Boolean.TRUE)) {
                        if (userInfo.getCampusName() == null || (onRealEducationListener = this.getOnRealEducationListener()) == null) {
                            return;
                        }
                        onRealEducationListener.invoke(null);
                        return;
                    }
                    ToastUtils.showToast$default(Resource.getString(com.tmall.campus.profile.R$string.post_no_account_tip), 0, 2, null);
                }
            });
        }
        if (Intrinsics.areEqual(userInfo.getSocialAuthStatus(), authStatus2.getValue()) && (socialAuthType = userInfo.getSocialAuthType()) != null && !StringsKt__StringsJVMKt.isBlank(socialAuthType)) {
            ConstraintLayout constraintLayout6 = this.clRealEducation;
            if (constraintLayout6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clRealEducation");
                constraintLayout6 = null;
            }
            ViewExtensionsKt.gone(constraintLayout6);
            ImageView imageView5 = this.ivOfficialAuth;
            if (imageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivOfficialAuth");
                imageView5 = null;
            }
            ViewExtensionsKt.visible(imageView5);
            SocialAuthMarkUtil socialAuthMarkUtil = SocialAuthMarkUtil.INSTANCE;
            ImageView imageView6 = this.ivOfficialAuth;
            if (imageView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivOfficialAuth");
                imageView6 = null;
            }
            socialAuthMarkUtil.setImageConfig(imageView6, userInfo.getSocialAuthType(), true);
        } else {
            ImageView imageView7 = this.ivOfficialAuth;
            if (imageView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivOfficialAuth");
                imageView7 = null;
            }
            ViewExtensionsKt.gone(imageView7);
        }
        String strIsOneself = userInfo.isOneself();
        if (strIsOneself == null || !Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(strIsOneself), Boolean.TRUE)) {
            ConstraintLayout constraintLayout7 = this.clEditProfile;
            if (constraintLayout7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clEditProfile");
                constraintLayout7 = null;
            }
            ViewExtensionsKt.gone(constraintLayout7);
        } else {
            ConstraintLayout constraintLayout8 = this.clEditProfile;
            if (constraintLayout8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clEditProfile");
                constraintLayout8 = null;
            }
            ViewExtensionsKt.visible(constraintLayout8);
        }
        ConstraintLayout constraintLayout9 = this.clEditProfile;
        if (constraintLayout9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clEditProfile");
            constraintLayout9 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(constraintLayout9, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.widget.UserHeaderView.updateView.4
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
                Function0 function0 = UserHeaderView.this.onEditProfileListener;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        });
        String campusDepartmentName = userInfo.getCampusDepartmentName();
        if (campusDepartmentName == null || StringsKt__StringsJVMKt.isBlank(campusDepartmentName) || Intrinsics.areEqual(userInfo.getAuthStatus(), AuthStatus.AUTHENTICATE_FAILED.getValue())) {
            TextView textView5 = this.tvCampusName;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvCampusName");
                textView5 = null;
            }
            ViewExtensionsKt.gone(textView5);
        } else {
            TextView textView6 = this.tvCampusName;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvCampusName");
                textView6 = null;
            }
            ViewExtensionsKt.visible(textView6);
        }
        String campusDepartmentName2 = userInfo.getCampusDepartmentName();
        if (campusDepartmentName2 != null) {
            TextView textView7 = this.tvCampusName;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvCampusName");
                textView7 = null;
            }
            textView7.setText(campusDepartmentName2);
        }
        String introduction = userInfo.getIntroduction();
        if (introduction == null || StringsKt__StringsJVMKt.isBlank(introduction)) {
            ExpandTextView expandTextView = this.tvDescription;
            if (expandTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvDescription");
                expandTextView = null;
            }
            ViewExtensionsKt.gone(expandTextView);
        } else {
            ExpandTextView expandTextView2 = this.tvDescription;
            if (expandTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvDescription");
                expandTextView2 = null;
            }
            ViewExtensionsKt.visible(expandTextView2);
        }
        String introduction2 = userInfo.getIntroduction();
        if (introduction2 != null) {
            ExpandTextView expandTextView3 = this.tvDescription;
            if (expandTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvDescription");
                expandTextView3 = null;
            }
            expandTextView3.setText(introduction2);
        }
        ArrayList arrayList = new ArrayList();
        addAgeOrSexTag(userInfo, arrayList);
        List<String> personalityLabels = userInfo.getPersonalityLabels();
        if (personalityLabels != null) {
            Iterator<T> it = personalityLabels.iterator();
            while (it.hasNext()) {
                arrayList.add(new PostTagResourceData(null, (String) it.next()));
            }
        }
        FlowLayout flowLayout = this.flowLayout;
        if (flowLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flowLayout");
            flowLayout = null;
        }
        addLabels(flowLayout, arrayList);
        setAttentionContent(userInfo);
        setFansContent(userInfo);
        setLikeContent(userInfo);
        View view = this.viewBg;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBg");
            view = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(view, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.widget.UserHeaderView.updateView.8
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
                Function0<Unit> onBackgroundClickListener = UserHeaderView.this.getOnBackgroundClickListener();
                if (onBackgroundClickListener != null) {
                    onBackgroundClickListener.invoke();
                }
            }
        });
        ConstraintLayout constraintLayout10 = this.clMask;
        if (constraintLayout10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clMask");
        } else {
            constraintLayout = constraintLayout10;
        }
        ViewExtensionsKt.setOnThrottleClickListener(constraintLayout, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.widget.UserHeaderView.updateView.9
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }
        });
    }

    public final void updateAttentionView(boolean attentionStatus) {
        Integer intOrNull;
        PostUserInfo postUserInfo = this.postUserInfo;
        if (postUserInfo != null) {
            String followCount = postUserInfo.getFollowCount();
            if (followCount != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(followCount)) != null) {
                int iIntValue = intOrNull.intValue();
                if (attentionStatus) {
                    postUserInfo.setFollowCount(String.valueOf(iIntValue + 1));
                }
                if (!attentionStatus && iIntValue > 0) {
                    postUserInfo.setFollowCount(String.valueOf(iIntValue - 1));
                }
            }
            setAttentionContent(postUserInfo);
        }
    }

    public final void updateFansView(boolean fansStatus) {
        Integer intOrNull;
        PostUserInfo postUserInfo = this.postUserInfo;
        if (postUserInfo != null) {
            String fansCount = postUserInfo.getFansCount();
            if (fansCount != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(fansCount)) != null) {
                int iIntValue = intOrNull.intValue();
                if (fansStatus) {
                    postUserInfo.setFansCount(String.valueOf(iIntValue + 1));
                }
                if (!fansStatus && iIntValue > 0) {
                    postUserInfo.setFansCount(String.valueOf(iIntValue - 1));
                }
            }
            setFansContent(postUserInfo);
        }
    }

    public final void updateLikeView(boolean likeStatus) {
        Integer intOrNull;
        PostUserInfo postUserInfo = this.postUserInfo;
        if (postUserInfo != null) {
            String postPraiseCount = postUserInfo.getPostPraiseCount();
            if (postPraiseCount != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(postPraiseCount)) != null) {
                int iIntValue = intOrNull.intValue();
                if (likeStatus) {
                    postUserInfo.setPostPraiseCount(String.valueOf(iIntValue + 1));
                }
                if (!likeStatus && iIntValue > 0) {
                    postUserInfo.setPostPraiseCount(String.valueOf(iIntValue - 1));
                }
            }
            setLikeContent(postUserInfo);
        }
    }

    private final void setAttentionContent(PostUserInfo userInfo) {
        Integer intOrNull;
        String followCount = userInfo.getFollowCount();
        String fansCount = TextUtil.INSTANCE.formatFansCount((followCount == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(followCount)) == null) ? 0 : intOrNull.intValue());
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Resource.getString(com.tmall.campus.profile.R$string.post_user_attention_content), Arrays.copyOf(new Object[]{fansCount}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        setRichText(str, spannableStringBuilder);
        TextView textView = this.tvAttention;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvAttention");
            textView = null;
        }
        textView.setText(spannableStringBuilder);
        TextView textView3 = this.tvAttention;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvAttention");
        } else {
            textView2 = textView3;
        }
        ViewExtensionsKt.setOnThrottleClickListener(textView2, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.widget.UserHeaderView.setAttentionContent.1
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
                Function0<Unit> onAttentionClickListener = UserHeaderView.this.getOnAttentionClickListener();
                if (onAttentionClickListener != null) {
                    onAttentionClickListener.invoke();
                }
            }
        });
    }

    private final void setFansContent(PostUserInfo userInfo) {
        Integer intOrNull;
        String fansCount = userInfo.getFansCount();
        String fansCount2 = TextUtil.INSTANCE.formatFansCount((fansCount == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(fansCount)) == null) ? 0 : intOrNull.intValue());
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Resource.getString(com.tmall.campus.profile.R$string.post_user_fans_content), Arrays.copyOf(new Object[]{fansCount2}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        setRichText(str, spannableStringBuilder);
        TextView textView = this.tvFans;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvFans");
            textView = null;
        }
        textView.setText(spannableStringBuilder);
        TextView textView3 = this.tvFans;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvFans");
        } else {
            textView2 = textView3;
        }
        ViewExtensionsKt.setOnThrottleClickListener(textView2, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.widget.UserHeaderView.setFansContent.1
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
                Function0<Unit> onFansClickListener = UserHeaderView.this.getOnFansClickListener();
                if (onFansClickListener != null) {
                    onFansClickListener.invoke();
                }
            }
        });
    }

    private final void setLikeContent(PostUserInfo userInfo) {
        Integer intOrNull;
        String postPraiseCount = userInfo.getPostPraiseCount();
        String fansCount = TextUtil.INSTANCE.formatFansCount((postPraiseCount == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(postPraiseCount)) == null) ? 0 : intOrNull.intValue());
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Resource.getString(com.tmall.campus.profile.R$string.post_user_like_content), Arrays.copyOf(new Object[]{fansCount}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        setRichText(str, spannableStringBuilder);
        TextView textView = this.tvLike;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLike");
            textView = null;
        }
        textView.setText(spannableStringBuilder);
    }

    public final void setRichText(String content, SpannableStringBuilder builder) {
        builder.setSpan(new CustomVerticalAlignmentSpan(Resource.INSTANCE.getColor(com.tmall.campus.profile.R$color.ct_data_empty)), 0, content.length(), 33);
        Regex regex = new Regex("\\d+(?:\\.\\d+)?");
        Regex regex2 = new Regex("万\\+?");
        handleRegex(content, regex, builder, Resource.getSpDimensPixelSize(R$dimen.sp_20));
        handleRegex(content, regex2, builder, Resource.getSpDimensPixelSize(R$dimen.sp_16));
    }

    public final void handleRegex(String content, Regex regex, SpannableStringBuilder builder, float size) {
        try {
            for (MatchResult matchResult : Regex.findAll$default(regex, content, 0, 2, null)) {
                int first = matchResult.getRange().getFirst();
                int last = matchResult.getRange().getLast() + 1;
                builder.setSpan(new StyleSpan(1), first, last, 33);
                builder.setSpan(new AbsoluteSizeSpan((int) size), first, last, 33);
                builder.setSpan(new CustomVerticalAlignmentSpan(Resource.INSTANCE.getColor(com.tmall.campus.profile.R$color.ct_care_count)), first, last, 33);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void addAgeOrSexTag(PostUserInfo userInfo, List<PostTagResourceData> mutableList) {
        String str;
        String age;
        String showBirthday = userInfo.getShowBirthday();
        Integer numValueOf = null;
        if (showBirthday == null || !Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(showBirthday), Boolean.TRUE) || (age = userInfo.getAge()) == null || StringsKt__StringsJVMKt.isBlank(age)) {
            str = null;
        } else {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            str = String.format(Resource.getString(com.tmall.campus.profile.R$string.age_unit), Arrays.copyOf(new Object[]{userInfo.getAge()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        }
        String sex = userInfo.getSex();
        if (sex != null && !StringsKt__StringsJVMKt.isBlank(sex)) {
            numValueOf = Integer.valueOf(Intrinsics.areEqual(userInfo.getSex(), "0") ? R$drawable.ic_sex_woman : R$drawable.ic_sex_man);
        }
        if (numValueOf == null && (str == null || StringsKt__StringsJVMKt.isBlank(str))) {
            return;
        }
        mutableList.add(new PostTagResourceData(numValueOf, str));
    }

    public final void addLabels(FlowLayout flowLayout, List<PostTagResourceData> data) {
        flowLayout.removeAllViews();
        int size = data.size();
        for (int i = 0; i < size; i++) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(R$layout.item_tag_flow, (ViewGroup) flowLayout, false);
            TextView textView = (TextView) viewInflate.findViewById(R$id.tv_tag);
            String tag = data.get(i).getTag();
            if (tag != null && !StringsKt__StringsJVMKt.isBlank(tag)) {
                textView.setText(data.get(i).getTag());
                Intrinsics.checkNotNull(textView);
                ViewExtensionsKt.visible(textView);
                if (data.get(i).getImageRes() != null) {
                    ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                    ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = this.margin2;
                    textView.setLayoutParams(layoutParams2);
                }
            } else {
                Intrinsics.checkNotNull(textView);
                ViewExtensionsKt.gone(textView);
            }
            if (data.get(i).getImageRes() != null) {
                ImageView imageView = (ImageView) viewInflate.findViewById(R$id.iv_tag);
                ViewGroup.LayoutParams layoutParams3 = imageView.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
                int i2 = this.margin2;
                ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin = i2;
                ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin = i2;
                int i3 = this.margin1;
                ((ViewGroup.MarginLayoutParams) layoutParams4).leftMargin = i3;
                ((ViewGroup.MarginLayoutParams) layoutParams4).rightMargin = i3;
                imageView.setLayoutParams(layoutParams4);
                Intrinsics.checkNotNull(imageView);
                ViewExtensionsKt.visible(imageView);
                Integer imageRes = data.get(i).getImageRes();
                Intrinsics.checkNotNull(imageRes);
                imageView.setImageResource(imageRes.intValue());
            }
            flowLayout.addView(viewInflate);
        }
    }

    public final void setOnAuthenticationListener(@Nullable Function1<? super String, Unit> listener) {
        this.onRealEducationListener = listener;
    }

    public final void setOnEditUserInfoListener(@Nullable Function0<Unit> listener) {
        this.onEditProfileListener = listener;
    }
}
