package com.tmall.campus.profile.p1496ui.profilepost;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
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
import com.tmall.campus.p1499ui.adapter.BaseSingleItemAdapter;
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

/* JADX INFO: compiled from: UserHeaderAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u0000 J2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002JKB\u0007¢\u0006\u0004\bH\u0010IJ'\u0010\n\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u00022\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016¢\u0006\u0004\b\u000f\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0018\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0019\u0010\u0017J\u001f\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ/\u0010$\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J%\u0010)\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00022\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&H\u0002¢\u0006\u0004\b)\u0010*J%\u0010.\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020+2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020'0\u0011H\u0002¢\u0006\u0004\b.\u0010/R2\u00101\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0012\u0004\u0012\u00020\u000e\u0018\u0001008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R*\u00108\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u0001078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R*\u0010>\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u0001078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u00109\u001a\u0004\b?\u0010;\"\u0004\b@\u0010=R*\u0010A\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u0001078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u00109\u001a\u0004\bB\u0010;\"\u0004\bC\u0010=R\u001e\u0010D\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u00109R\u0014\u0010E\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010G\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010F¨\u0006L"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/profilepost/UserHeaderAdapter;", "Lcom/tmall/campus/ui/adapter/BaseSingleItemAdapter;", "Lcom/tmall/campus/ui/bean/PostUserInfo;", "Lcom/tmall/campus/profile/ui/profilepost/UserHeaderAdapter$VH;", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/content/Context;Landroid/view/ViewGroup;I)Lcom/tmall/campus/profile/ui/profilepost/UserHeaderAdapter$VH;", "holder", "item", "", "onBindViewHolder", "(Lcom/tmall/campus/profile/ui/profilepost/UserHeaderAdapter$VH;Lcom/tmall/campus/ui/bean/PostUserInfo;)V", "", "", "payloads", "(Lcom/tmall/campus/profile/ui/profilepost/UserHeaderAdapter$VH;Lcom/tmall/campus/ui/bean/PostUserInfo;Ljava/util/List;)V", Constants.KEY_USER_ID, "setAttentionContent", "(Lcom/tmall/campus/ui/bean/PostUserInfo;Lcom/tmall/campus/profile/ui/profilepost/UserHeaderAdapter$VH;)V", "setFansContent", "setLikeContent", "", "content", "Landroid/text/SpannableStringBuilder;", "builder", "setRichText", "(Ljava/lang/String;Landroid/text/SpannableStringBuilder;)V", "Lkotlin/text/Regex;", "regex", "", "size", "handleRegex", "(Ljava/lang/String;Lkotlin/text/Regex;Landroid/text/SpannableStringBuilder;F)V", "", "Lcom/tmall/campus/profile/bean/PostTagResourceData;", "mutableList", "addAgeOrSexTag", "(Lcom/tmall/campus/ui/bean/PostUserInfo;Ljava/util/List;)V", "Lcom/tmall/campus/ui/widget/flowlayout/FlowLayout;", "flowLayout", "data", "addLabels", "(Lcom/tmall/campus/ui/widget/flowlayout/FlowLayout;Ljava/util/List;)V", "Lkotlin/Function1;", "onRealEducationListener", "Lkotlin/jvm/functions/Function1;", "getOnRealEducationListener", "()Lkotlin/jvm/functions/Function1;", "setOnRealEducationListener", "(Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function0;", "onBackgroundClickListener", "Lkotlin/jvm/functions/Function0;", "getOnBackgroundClickListener", "()Lkotlin/jvm/functions/Function0;", "setOnBackgroundClickListener", "(Lkotlin/jvm/functions/Function0;)V", "onAttentionClickListener", "getOnAttentionClickListener", "setOnAttentionClickListener", "onFansClickListener", "getOnFansClickListener", "setOnFansClickListener", "onEditProfileListener", "margin1", "I", "margin2", "<init>", "()V", "Companion", "VH", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nUserHeaderAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserHeaderAdapter.kt\ncom/tmall/campus/profile/ui/profilepost/UserHeaderAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,316:1\n1#2:317\n1855#3,2:318\n1313#4,2:320\n*S KotlinDebug\n*F\n+ 1 UserHeaderAdapter.kt\ncom/tmall/campus/profile/ui/profilepost/UserHeaderAdapter\n*L\n133#1:318,2\n249#1:320,2\n*E\n"})
public final class UserHeaderAdapter extends BaseSingleItemAdapter<PostUserInfo, C22783VH> {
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

    public UserHeaderAdapter() {
        super(null, 1, null);
        this.margin1 = (int) Resource.getDimens(R$dimen.dp_1);
        this.margin2 = (int) Resource.getDimens(R$dimen.dp_2);
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseSingleItemAdapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, PostUserInfo postUserInfo, List list) {
        onBindViewHolder((C22783VH) viewHolder, postUserInfo, (List<? extends Object>) list);
    }

    @Nullable
    public final Function1<String, Unit> getOnRealEducationListener() {
        return this.onRealEducationListener;
    }

    @Nullable
    public final Function0<Unit> getOnBackgroundClickListener() {
        return this.onBackgroundClickListener;
    }

    @Nullable
    public final Function0<Unit> getOnAttentionClickListener() {
        return this.onAttentionClickListener;
    }

    @Nullable
    public final Function0<Unit> getOnFansClickListener() {
        return this.onFansClickListener;
    }

    /* JADX INFO: renamed from: com.tmall.campus.profile.ui.profilepost.UserHeaderAdapter$VH */
    /* JADX INFO: compiled from: UserHeaderAdapter.kt */
    @Metadata(m86442d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0015\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001b\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0011\u0010\u001d\u001a\u00020\u001e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010!\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001aR\u0011\u0010#\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001aR\u0011\u0010%\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001aR\u0011\u0010'\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001aR\u0011\u0010)\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+¨\u0006,"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/profilepost/UserHeaderAdapter$VH;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "clEditProfile", "Landroidx/constraintlayout/widget/ConstraintLayout;", "getClEditProfile", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "clRealEducation", "getClRealEducation", "flowLayout", "Lcom/tmall/campus/ui/widget/flowlayout/FlowLayout;", "getFlowLayout", "()Lcom/tmall/campus/ui/widget/flowlayout/FlowLayout;", "ivAvatar", "Landroid/widget/ImageView;", "getIvAvatar", "()Landroid/widget/ImageView;", "ivOfficialAuth", "getIvOfficialAuth", "ivRealEducation", "getIvRealEducation", "tvAttention", "Landroid/widget/TextView;", "getTvAttention", "()Landroid/widget/TextView;", "tvCampusName", "getTvCampusName", "tvDescription", "Lcom/tmall/campus/ui/widget/ExpandTextView;", "getTvDescription", "()Lcom/tmall/campus/ui/widget/ExpandTextView;", "tvFans", "getTvFans", "tvLike", "getTvLike", "tvNickname", "getTvNickname", "tvRealEducation", "getTvRealEducation", "viewBg", "getViewBg", "()Landroid/view/View;", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class C22783VH extends RecyclerView.ViewHolder {

        @NotNull
        public final ConstraintLayout clEditProfile;

        @NotNull
        public final ConstraintLayout clRealEducation;

        @NotNull
        public final FlowLayout flowLayout;

        @NotNull
        public final ImageView ivAvatar;

        @NotNull
        public final ImageView ivOfficialAuth;

        @NotNull
        public final ImageView ivRealEducation;

        @NotNull
        public final TextView tvAttention;

        @NotNull
        public final TextView tvCampusName;

        @NotNull
        public final ExpandTextView tvDescription;

        @NotNull
        public final TextView tvFans;

        @NotNull
        public final TextView tvLike;

        @NotNull
        public final TextView tvNickname;

        @NotNull
        public final TextView tvRealEducation;

        @NotNull
        public final View viewBg;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22783VH(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            View viewFindViewById = view.findViewById(R$id.iv_avatar);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.ivAvatar = (ImageView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R$id.tv_nickname);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.tvNickname = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R$id.cl_real_education);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.clRealEducation = (ConstraintLayout) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(R$id.iv_real_education);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.ivRealEducation = (ImageView) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(R$id.tv_real_education);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.tvRealEducation = (TextView) viewFindViewById5;
            View viewFindViewById6 = view.findViewById(R$id.cl_edit_profile);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.clEditProfile = (ConstraintLayout) viewFindViewById6;
            View viewFindViewById7 = view.findViewById(R$id.tv_campusname);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            this.tvCampusName = (TextView) viewFindViewById7;
            View viewFindViewById8 = view.findViewById(R$id.flowlayout);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
            this.flowLayout = (FlowLayout) viewFindViewById8;
            View viewFindViewById9 = view.findViewById(R$id.tv_personal_description);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
            this.tvDescription = (ExpandTextView) viewFindViewById9;
            View viewFindViewById10 = view.findViewById(R$id.view_bg);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
            this.viewBg = viewFindViewById10;
            View viewFindViewById11 = view.findViewById(R$id.iv_official_auth);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
            this.ivOfficialAuth = (ImageView) viewFindViewById11;
            View viewFindViewById12 = view.findViewById(R$id.tv_attention);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
            this.tvAttention = (TextView) viewFindViewById12;
            View viewFindViewById13 = view.findViewById(R$id.tv_fans);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
            this.tvFans = (TextView) viewFindViewById13;
            View viewFindViewById14 = view.findViewById(R$id.tv_like);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
            this.tvLike = (TextView) viewFindViewById14;
        }

        @NotNull
        public final ImageView getIvAvatar() {
            return this.ivAvatar;
        }

        @NotNull
        public final TextView getTvNickname() {
            return this.tvNickname;
        }

        @NotNull
        public final ConstraintLayout getClRealEducation() {
            return this.clRealEducation;
        }

        @NotNull
        public final ImageView getIvRealEducation() {
            return this.ivRealEducation;
        }

        @NotNull
        public final TextView getTvRealEducation() {
            return this.tvRealEducation;
        }

        @NotNull
        public final ConstraintLayout getClEditProfile() {
            return this.clEditProfile;
        }

        @NotNull
        public final TextView getTvCampusName() {
            return this.tvCampusName;
        }

        @NotNull
        public final FlowLayout getFlowLayout() {
            return this.flowLayout;
        }

        @NotNull
        public final ExpandTextView getTvDescription() {
            return this.tvDescription;
        }

        @NotNull
        public final View getViewBg() {
            return this.viewBg;
        }

        @NotNull
        public final ImageView getIvOfficialAuth() {
            return this.ivOfficialAuth;
        }

        @NotNull
        public final TextView getTvAttention() {
            return this.tvAttention;
        }

        @NotNull
        public final TextView getTvFans() {
            return this.tvFans;
        }

        @NotNull
        public final TextView getTvLike() {
            return this.tvLike;
        }
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    @NotNull
    public C22783VH onCreateViewHolder(@NotNull Context context, @NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.header_profile_user, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new C22783VH(viewInflate);
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseSingleItemAdapter
    public void onBindViewHolder(@NotNull C22783VH holder, @Nullable final PostUserInfo item) {
        String socialAuthType;
        String campusName;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (item != null) {
            String avatarUrl = item.getAvatarUrl();
            final String defaultAvatar = (avatarUrl == null || StringsKt__StringsJVMKt.isBlank(avatarUrl)) ? UserCenter.INSTANCE.getDefaultAvatar() : item.getAvatarUrl();
            if (defaultAvatar != null) {
                ImageViewExtensionsKt.load(holder.getIvAvatar(), defaultAvatar, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : R$drawable.avatar_placeholder, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : new GlideCircleBorderTransform(Resource.getDimens(R$dimen.dp_1), -1, 0.0f, 4, null), (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                ViewExtensionsKt.setOnThrottleClickListener(holder.getIvAvatar(), new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.UserHeaderAdapter$onBindViewHolder$1$1$1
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
            String campusNickName = item.getCampusNickName();
            if (campusNickName != null) {
                holder.getTvNickname().setText(campusNickName);
            }
            TextViewExtensionsKt.applyVipNicknameStyle(holder.getTvNickname(), item.getVipType());
            ConstraintLayout clRealEducation = holder.getClRealEducation();
            String authStatus = item.getAuthStatus();
            AuthStatus authStatus2 = AuthStatus.AUTHENTICATED;
            if (Intrinsics.areEqual(authStatus, authStatus2.getValue()) && (campusName = item.getCampusName()) != null && !StringsKt__StringsJVMKt.isBlank(campusName)) {
                ViewExtensionsKt.gone(holder.getClRealEducation());
            } else {
                ViewExtensionsKt.gone(holder.getIvOfficialAuth());
                ViewExtensionsKt.visible(holder.getClRealEducation());
                holder.getClRealEducation().setBackgroundResource(R$drawable.bg_post_no_education);
                holder.getIvRealEducation().setImageResource(R$drawable.ic_no_education);
                holder.getTvRealEducation().setText(Resource.getString(R$string.no_education));
                holder.getTvRealEducation().setTextColor(Resource.INSTANCE.getColor(R$color.color_BFBFBF));
                ViewExtensionsKt.setOnThrottleClickListener(clRealEducation, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.UserHeaderAdapter$onBindViewHolder$1$3$1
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
                        String strIsOneself = item.isOneself();
                        if (strIsOneself != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(strIsOneself), Boolean.TRUE)) {
                            if (item.getCampusName() == null || (onRealEducationListener = this.getOnRealEducationListener()) == null) {
                                return;
                            }
                            onRealEducationListener.invoke(null);
                            return;
                        }
                        ToastUtils.showToast$default(Resource.getString(com.tmall.campus.profile.R$string.post_no_account_tip), 0, 2, null);
                    }
                });
            }
            if (Intrinsics.areEqual(item.getSocialAuthStatus(), authStatus2.getValue()) && (socialAuthType = item.getSocialAuthType()) != null && !StringsKt__StringsJVMKt.isBlank(socialAuthType)) {
                ViewExtensionsKt.gone(holder.getClRealEducation());
                ViewExtensionsKt.visible(holder.getIvOfficialAuth());
                SocialAuthMarkUtil.INSTANCE.setImageConfig(holder.getIvOfficialAuth(), item.getSocialAuthType(), true);
            } else {
                ViewExtensionsKt.gone(holder.getIvOfficialAuth());
            }
            String strIsOneself = item.isOneself();
            if (strIsOneself == null || !Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(strIsOneself), Boolean.TRUE)) {
                ViewExtensionsKt.gone(holder.getClEditProfile());
            } else {
                ViewExtensionsKt.visible(holder.getClEditProfile());
            }
            ViewExtensionsKt.setOnThrottleClickListener(holder.getClEditProfile(), new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.UserHeaderAdapter$onBindViewHolder$1$4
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
                    Function0 function0 = this.this$0.onEditProfileListener;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
            });
            String campusDepartmentName = item.getCampusDepartmentName();
            if (campusDepartmentName == null || StringsKt__StringsJVMKt.isBlank(campusDepartmentName) || Intrinsics.areEqual(item.getAuthStatus(), AuthStatus.AUTHENTICATE_FAILED.getValue())) {
                ViewExtensionsKt.gone(holder.getTvCampusName());
            } else {
                ViewExtensionsKt.visible(holder.getTvCampusName());
            }
            String campusDepartmentName2 = item.getCampusDepartmentName();
            if (campusDepartmentName2 != null) {
                holder.getTvCampusName().setText(campusDepartmentName2);
            }
            String introduction = item.getIntroduction();
            if (introduction == null || StringsKt__StringsJVMKt.isBlank(introduction)) {
                ViewExtensionsKt.gone(holder.getTvDescription());
            } else {
                ViewExtensionsKt.visible(holder.getTvDescription());
            }
            String introduction2 = item.getIntroduction();
            if (introduction2 != null) {
                holder.getTvDescription().setText(introduction2);
            }
            ArrayList arrayList = new ArrayList();
            addAgeOrSexTag(item, arrayList);
            List<String> personalityLabels = item.getPersonalityLabels();
            if (personalityLabels != null) {
                Iterator<T> it = personalityLabels.iterator();
                while (it.hasNext()) {
                    arrayList.add(new PostTagResourceData(null, (String) it.next()));
                }
            }
            addLabels(holder.getFlowLayout(), arrayList);
            setAttentionContent(item, holder);
            setFansContent(item, holder);
            setLikeContent(item, holder);
            ViewExtensionsKt.setOnThrottleClickListener(holder.getViewBg(), new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.UserHeaderAdapter$onBindViewHolder$1$8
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
                    Function0<Unit> onBackgroundClickListener = this.this$0.getOnBackgroundClickListener();
                    if (onBackgroundClickListener != null) {
                        onBackgroundClickListener.invoke();
                    }
                }
            });
        }
    }

    public void onBindViewHolder(@NotNull C22783VH holder, @Nullable PostUserInfo item, @NotNull List<? extends Object> payloads) {
        Integer intOrNull;
        Integer intOrNull2;
        Integer intOrNull3;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            super.onBindViewHolder(holder, item, payloads);
            return;
        }
        try {
            Object obj = payloads.get(0);
            Bundle bundle = obj instanceof Bundle ? (Bundle) obj : null;
            if (bundle == null) {
                return;
            }
            for (String str : bundle.keySet()) {
                if (str != null) {
                    int iHashCode = str.hashCode();
                    if (iHashCode != -1407545538) {
                        if (iHashCode != 500700576) {
                            if (iHashCode == 500886903 && str.equals("key_like") && item != null) {
                                boolean z = bundle.getBoolean("key_like", false);
                                String postPraiseCount = item.getPostPraiseCount();
                                if (postPraiseCount != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(postPraiseCount)) != null) {
                                    int iIntValue = intOrNull.intValue();
                                    if (z) {
                                        item.setPostPraiseCount(String.valueOf(iIntValue + 1));
                                    }
                                    if (!z && iIntValue > 0) {
                                        item.setPostPraiseCount(String.valueOf(iIntValue - 1));
                                    }
                                }
                                setLikeContent(item, holder);
                            }
                        } else if (str.equals("key_fans") && item != null) {
                            boolean z2 = bundle.getBoolean("key_fans", false);
                            String fansCount = item.getFansCount();
                            if (fansCount != null && (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(fansCount)) != null) {
                                int iIntValue2 = intOrNull2.intValue();
                                if (z2) {
                                    item.setFansCount(String.valueOf(iIntValue2 + 1));
                                }
                                if (!z2 && iIntValue2 > 0) {
                                    item.setFansCount(String.valueOf(iIntValue2 - 1));
                                }
                            }
                            setFansContent(item, holder);
                        }
                    } else if (str.equals("key_attention") && item != null) {
                        boolean z3 = bundle.getBoolean("key_attention", false);
                        String followCount = item.getFollowCount();
                        if (followCount != null && (intOrNull3 = StringsKt__StringNumberConversionsKt.toIntOrNull(followCount)) != null) {
                            int iIntValue3 = intOrNull3.intValue();
                            if (z3) {
                                item.setFollowCount(String.valueOf(iIntValue3 + 1));
                            }
                            if (!z3 && iIntValue3 > 0) {
                                item.setFollowCount(String.valueOf(iIntValue3 - 1));
                            }
                        }
                        setAttentionContent(item, holder);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void setAttentionContent(PostUserInfo userInfo, C22783VH holder) {
        Integer intOrNull;
        String followCount = userInfo.getFollowCount();
        String fansCount = TextUtil.INSTANCE.formatFansCount((followCount == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(followCount)) == null) ? 0 : intOrNull.intValue());
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Resource.getString(com.tmall.campus.profile.R$string.post_user_attention_content), Arrays.copyOf(new Object[]{fansCount}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        setRichText(str, spannableStringBuilder);
        holder.getTvAttention().setText(spannableStringBuilder);
        ViewExtensionsKt.setOnThrottleClickListener(holder.getTvAttention(), new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.UserHeaderAdapter.setAttentionContent.1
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
                Function0<Unit> onAttentionClickListener = UserHeaderAdapter.this.getOnAttentionClickListener();
                if (onAttentionClickListener != null) {
                    onAttentionClickListener.invoke();
                }
            }
        });
    }

    public final void setFansContent(PostUserInfo userInfo, C22783VH holder) {
        Integer intOrNull;
        String fansCount = userInfo.getFansCount();
        String fansCount2 = TextUtil.INSTANCE.formatFansCount((fansCount == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(fansCount)) == null) ? 0 : intOrNull.intValue());
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Resource.getString(com.tmall.campus.profile.R$string.post_user_fans_content), Arrays.copyOf(new Object[]{fansCount2}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        setRichText(str, spannableStringBuilder);
        holder.getTvFans().setText(spannableStringBuilder);
        ViewExtensionsKt.setOnThrottleClickListener(holder.getTvFans(), new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.UserHeaderAdapter.setFansContent.1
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
                Function0<Unit> onFansClickListener = UserHeaderAdapter.this.getOnFansClickListener();
                if (onFansClickListener != null) {
                    onFansClickListener.invoke();
                }
            }
        });
    }

    public final void setLikeContent(PostUserInfo userInfo, C22783VH holder) {
        Integer intOrNull;
        String postPraiseCount = userInfo.getPostPraiseCount();
        String fansCount = TextUtil.INSTANCE.formatFansCount((postPraiseCount == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(postPraiseCount)) == null) ? 0 : intOrNull.intValue());
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Resource.getString(com.tmall.campus.profile.R$string.post_user_like_content), Arrays.copyOf(new Object[]{fansCount}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        setRichText(str, spannableStringBuilder);
        holder.getTvLike().setText(spannableStringBuilder);
    }

    public final void setRichText(String content, SpannableStringBuilder builder) {
        builder.setSpan(new CustomVerticalAlignmentSpan(Resource.INSTANCE.getColor(com.tmall.campus.profile.R$color.ct_data_empty)), 0, content.length(), 33);
        Regex regex = new Regex("\\d+(?:\\.\\d+)?");
        Regex regex2 = new Regex("万\\+?");
        handleRegex(content, regex, builder, Resource.getSpDimensPixelSize(R$dimen.sp_20));
        handleRegex(content, regex2, builder, Resource.getSpDimensPixelSize(R$dimen.sp_16));
    }

    public final void handleRegex(String content, Regex regex, SpannableStringBuilder builder, float size) {
        for (MatchResult matchResult : Regex.findAll$default(regex, content, 0, 2, null)) {
            int first = matchResult.getRange().getFirst();
            int last = matchResult.getRange().getLast() + 1;
            builder.setSpan(new StyleSpan(1), first, last, 33);
            builder.setSpan(new AbsoluteSizeSpan((int) size), first, last, 33);
            builder.setSpan(new CustomVerticalAlignmentSpan(Resource.INSTANCE.getColor(com.tmall.campus.profile.R$color.ct_care_count)), first, last, 33);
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
}
