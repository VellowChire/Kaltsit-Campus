package com.tmall.campus.community.recommend.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.community.DimensionExtensionsKt;
import com.tmall.campus.community.PostDetailUtils;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.recommend.adapter.UserTagAdapter;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.PAGViewExtensionsKt;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.bean.PostUserInfo;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.UTDataUtil;
import com.tmall.campus.utils.extensions.UnitExtensionsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libpag.PAGView;

/* JADX INFO: compiled from: UserRecommendView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 d2\u00020\u0001:\u0001dB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b^\u0010\u0006B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010`\u001a\u0004\u0018\u00010_¢\u0006\u0004\b^\u0010aB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010`\u001a\u0004\u0018\u00010_\u0012\u0006\u0010b\u001a\u00020\f¢\u0006\u0004\b^\u0010cJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ7\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\tJ\u000f\u0010\u001a\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\tJ\u0017\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010 \u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\fH\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010\"\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\fH\u0002¢\u0006\u0004\b\"\u0010!J\u001f\u0010#\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\fH\u0002¢\u0006\u0004\b#\u0010!J\u001f\u0010$\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\fH\u0002¢\u0006\u0004\b$\u0010!J\u000f\u0010%\u001a\u00020\u0004H\u0002¢\u0006\u0004\b%\u0010\tJ\u0017\u0010(\u001a\u00020\n2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)R6\u0010,\u001a\u0016\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u0004\u0018\u00010*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R$\u00103\u001a\u0004\u0018\u0001028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u0018\u0010:\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010<\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010>\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010@\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010?R\u0016\u0010A\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010?R\u0016\u0010B\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010E\u001a\u00020D8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010G\u001a\u00020D8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bG\u0010FR\u0016\u0010I\u001a\u00020H8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010K\u001a\u00020H8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bK\u0010JR\u0016\u0010L\u001a\u00020H8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bL\u0010JR\u0016\u0010M\u001a\u00020D8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bM\u0010FR\u0016\u0010N\u001a\u00020D8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bN\u0010FR\u0016\u0010O\u001a\u00020D8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bO\u0010FR\u0016\u0010P\u001a\u00020D8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bP\u0010FR\u0016\u0010R\u001a\u00020Q8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010U\u001a\u00020T8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010W\u001a\u00020D8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bW\u0010FR\u001b\u0010]\u001a\u00020X8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\¨\u0006e"}, m86443d2 = {"Lcom/tmall/campus/community/recommend/widget/UserRecommendView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "", "initView", "(Landroid/content/Context;)V", "registerListeners", "initPAGView", "()V", "", "changed", "", "left", "top", "right", "bottom", "onLayout", "(ZIIII)V", "w", IAdInterListener.AdReqParam.HEIGHT, "oldw", "oldh", "onSizeChanged", "(IIII)V", "initLayoutParams", "initTags", "newWidth", "updateViewChange", "(I)V", "maxDeltaWidth", "deltaWidth", "updateAvatarLayoutParams", "(II)V", "updateCampsAndNickname", "updateFollowLayoutParams", "updateIntroduction", "resetView", "Landroid/view/View;", "view", "isTotalOnScreen", "(Landroid/view/View;)Z", "Lkotlin/Function2;", "", "onFollowListener", "Lkotlin/jvm/functions/Function2;", "getOnFollowListener", "()Lkotlin/jvm/functions/Function2;", "setOnFollowListener", "(Lkotlin/jvm/functions/Function2;)V", "Lcom/tmall/campus/ui/bean/PostUserInfo;", "data", "Lcom/tmall/campus/ui/bean/PostUserInfo;", "getData", "()Lcom/tmall/campus/ui/bean/PostUserInfo;", "setData", "(Lcom/tmall/campus/ui/bean/PostUserInfo;)V", "Lcom/tmall/campus/community/recommend/adapter/UserTagAdapter;", "tagAdapter", "Lcom/tmall/campus/community/recommend/adapter/UserTagAdapter;", "inited", "Z", "shrinkWidth", "I", "expandWidth", "ivAvatarLeftMargin", "mRootView", "Landroid/view/View;", "Landroid/widget/TextView;", "tvFollowShrink", "Landroid/widget/TextView;", "tvFollowExpand", "Landroid/widget/ImageView;", "ivTitle", "Landroid/widget/ImageView;", "ivAvatar", "ivStar", "tvShrinkNickName", "tvShrinkCampusName", "tvExpandNickName", "tvExpandCampusName", "Landroidx/recyclerview/widget/RecyclerView;", "rvTags", "Landroidx/recyclerview/widget/RecyclerView;", "Landroidx/constraintlayout/widget/Group;", "groupIntroduce", "Landroidx/constraintlayout/widget/Group;", "tvIntroduce", "Lorg/libpag/PAGView;", "pagAvatar$delegate", "Lkotlin/Lazy;", "getPagAvatar", "()Lorg/libpag/PAGView;", "pagAvatar", "<init>", "Landroid/util/AttributeSet;", "attributeSet", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nUserRecommendView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserRecommendView.kt\ncom/tmall/campus/community/recommend/widget/UserRecommendView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,334:1\n1#2:335\n*E\n"})
public final class UserRecommendView extends ConstraintLayout {

    @Nullable
    public PostUserInfo data;
    public int expandWidth;
    public Group groupIntroduce;
    public boolean inited;
    public ImageView ivAvatar;
    public int ivAvatarLeftMargin;
    public ImageView ivStar;
    public ImageView ivTitle;
    public View mRootView;

    @Nullable
    public Function2<? super String, ? super String, Unit> onFollowListener;

    /* JADX INFO: renamed from: pagAvatar$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy pagAvatar;
    public RecyclerView rvTags;
    public int shrinkWidth;

    @Nullable
    public UserTagAdapter tagAdapter;
    public TextView tvExpandCampusName;
    public TextView tvExpandNickName;
    public TextView tvFollowExpand;
    public TextView tvFollowShrink;
    public TextView tvIntroduce;
    public TextView tvShrinkCampusName;
    public TextView tvShrinkNickName;

    @Nullable
    public final Function2<String, String, Unit> getOnFollowListener() {
        return this.onFollowListener;
    }

    public final void setOnFollowListener(@Nullable Function2<? super String, ? super String, Unit> function2) {
        this.onFollowListener = function2;
    }

    @Nullable
    public final PostUserInfo getData() {
        return this.data;
    }

    public final void setData(@Nullable PostUserInfo postUserInfo) {
        this.data = postUserInfo;
    }

    private final PAGView getPagAvatar() {
        return (PAGView) this.pagAvatar.getValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UserRecommendView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UserRecommendView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserRecommendView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.pagAvatar = LazyKt__LazyJVMKt.lazy(new Function0<PAGView>() { // from class: com.tmall.campus.community.recommend.widget.UserRecommendView$pagAvatar$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final PAGView invoke() {
                View view = this.this$0.mRootView;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRootView");
                    view = null;
                }
                View viewFindViewById = view.findViewById(R$id.pag_avatar);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                return (PAGView) viewFindViewById;
            }
        });
        initView(context);
    }

    private final void initView(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.view_user_recommend, (ViewGroup) this, true);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.mRootView = viewInflate;
        if (viewInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            viewInflate = null;
        }
        View viewFindViewById = viewInflate.findViewById(R$id.rv_tags);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.rvTags = (RecyclerView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.tv_introduce);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tvIntroduce = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R$id.group_introduce);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.groupIntroduce = (Group) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R$id.tv_follow_shrink);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.tvFollowShrink = (TextView) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R$id.tv_follow_expand);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.tvFollowExpand = (TextView) viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(R$id.iv_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.ivTitle = (ImageView) viewFindViewById6;
        View viewFindViewById7 = viewInflate.findViewById(R$id.iv_avatar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.ivAvatar = (ImageView) viewFindViewById7;
        View viewFindViewById8 = viewInflate.findViewById(R$id.iv_star);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.ivStar = (ImageView) viewFindViewById8;
        View viewFindViewById9 = viewInflate.findViewById(R$id.tv_nickname_shrink);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.tvShrinkNickName = (TextView) viewFindViewById9;
        View viewFindViewById10 = viewInflate.findViewById(R$id.tv_campus_shrink);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.tvShrinkCampusName = (TextView) viewFindViewById10;
        View viewFindViewById11 = viewInflate.findViewById(R$id.tv_nickname_expand);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.tvExpandNickName = (TextView) viewFindViewById11;
        View viewFindViewById12 = viewInflate.findViewById(R$id.tv_campus_expand);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        this.tvExpandCampusName = (TextView) viewFindViewById12;
        initLayoutParams();
        initTags();
        registerListeners(context);
    }

    public final void initLayoutParams() {
        ImageView imageView = this.ivAvatar;
        TextView textView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
            imageView = null;
        }
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        this.ivAvatarLeftMargin = ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams)).leftMargin;
        TextView textView2 = this.tvExpandCampusName;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvExpandCampusName");
            textView2 = null;
        }
        textView2.setAlpha(0.0f);
        TextView textView3 = this.tvExpandNickName;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvExpandNickName");
        } else {
            textView = textView3;
        }
        textView.setAlpha(0.0f);
    }

    private final void registerListeners(final Context context) {
        TextView textView = this.tvFollowShrink;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvFollowShrink");
            textView = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(textView, new Function0<Unit>() { // from class: com.tmall.campus.community.recommend.widget.UserRecommendView.registerListeners.1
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
                String followedStatus;
                Function2<String, String, Unit> onFollowListener;
                PostUserInfo data = UserRecommendView.this.getData();
                if (data != null) {
                    UserRecommendView userRecommendView = UserRecommendView.this;
                    String id = data.getId();
                    if (id == null || (followedStatus = data.getFollowedStatus()) == null || (onFollowListener = userRecommendView.getOnFollowListener()) == null) {
                        return;
                    }
                    onFollowListener.mo86887invoke(id, followedStatus);
                }
            }
        });
        TextView textView3 = this.tvFollowExpand;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvFollowExpand");
        } else {
            textView2 = textView3;
        }
        ViewExtensionsKt.setOnThrottleClickListener(textView2, new Function0<Unit>() { // from class: com.tmall.campus.community.recommend.widget.UserRecommendView.registerListeners.2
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
                String followedStatus;
                Function2<String, String, Unit> onFollowListener;
                PostUserInfo data = UserRecommendView.this.getData();
                if (data != null) {
                    UserRecommendView userRecommendView = UserRecommendView.this;
                    String id = data.getId();
                    if (id == null || (followedStatus = data.getFollowedStatus()) == null || (onFollowListener = userRecommendView.getOnFollowListener()) == null) {
                        return;
                    }
                    onFollowListener.mo86887invoke(id, followedStatus);
                }
            }
        });
        ViewExtensionsKt.setOnThrottleClickListener(this, new Function0<Unit>() { // from class: com.tmall.campus.community.recommend.widget.UserRecommendView.registerListeners.3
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
                String id;
                PostUserInfo data = UserRecommendView.this.getData();
                if (data != null) {
                    Logger.INSTANCE.viewClick("Page_zdz_homepage", BlockEnum.RECOMMEND_CARD.getBlock(), UTDataUtil.INSTANCE.getArgsData(null, data));
                }
                PostUserInfo data2 = UserRecommendView.this.getData();
                if (data2 == null || (id = data2.getId()) == null) {
                    return;
                }
                PostDetailUtils.goProfilePostPage$default(PostDetailUtils.INSTANCE, context, false, id, null, 8, null);
            }
        });
    }

    private final void initPAGView() {
        getPagAvatar().setPath("assets://pag/recommend_avatar.pag");
        getPagAvatar().setRepeatCount(0);
    }

    public final void initTags() {
        RecyclerView recyclerView = this.rvTags;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvTags");
            recyclerView = null;
        }
        UserTagAdapter userTagAdapter = new UserTagAdapter();
        this.tagAdapter = userTagAdapter;
        recyclerView.setAdapter(userTagAdapter);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(recyclerView.getContext());
        linearLayoutManager.setOrientation(0);
        recyclerView.setLayoutManager(linearLayoutManager);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int left, int top2, int right, int bottom) {
        super.onLayout(changed, left, top2, right, bottom);
        if (isTotalOnScreen(getPagAvatar())) {
            if (!getPagAvatar().isPlaying()) {
                initPAGView();
                PAGViewExtensionsKt.safePlay(getPagAvatar());
            }
        } else {
            PAGViewExtensionsKt.stopAndReset(getPagAvatar());
        }
        if (this.inited) {
            return;
        }
        int i = right - left;
        int i2 = this.expandWidth;
        if (i == i2) {
            updateViewChange(i2);
        }
        this.inited = true;
    }

    @Override // android.view.View
    public void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        updateViewChange(w);
    }

    public final void updateViewChange(final int newWidth) {
        post(new Runnable() { // from class: com.tmall.campus.community.recommend.widget.UserRecommendView$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                UserRecommendView.updateViewChange$lambda$10(newWidth, this);
            }
        });
    }

    public static final void updateViewChange$lambda$10(int i, UserRecommendView this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int i2 = this$0.shrinkWidth;
        if (i == i2) {
            this$0.resetView();
            return;
        }
        int i3 = i - i2;
        int i4 = this$0.expandWidth - i2;
        this$0.updateAvatarLayoutParams(i4, i3);
        this$0.updateCampsAndNickname(i4, i3);
        this$0.updateFollowLayoutParams(i4, i3);
        this$0.updateIntroduction(i4, i3);
    }

    public final void updateAvatarLayoutParams(int maxDeltaWidth, int deltaWidth) {
        ImageView imageView = this.ivAvatar;
        ImageView imageView2 = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
            imageView = null;
        }
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        layoutParams2.setMarginStart((int) (this.ivAvatarLeftMargin - ((UnitExtensionsKt.getCorrectDp(MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_TIME) / maxDeltaWidth) * deltaWidth)));
        ImageView imageView3 = this.ivAvatar;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
        } else {
            imageView2 = imageView3;
        }
        imageView2.setLayoutParams(layoutParams2);
    }

    public final void updateCampsAndNickname(int maxDeltaWidth, int deltaWidth) {
        TextView textView = this.tvShrinkNickName;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvShrinkNickName");
            textView = null;
        }
        float f = 1;
        float f2 = deltaWidth;
        textView.setAlpha(f - (f2 / DimensionExtensionsKt.getMargin80()));
        TextView textView3 = this.tvShrinkCampusName;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvShrinkCampusName");
            textView3 = null;
        }
        textView3.setAlpha(f - (f2 / DimensionExtensionsKt.getMargin80()));
        if (deltaWidth > DimensionExtensionsKt.getMargin100()) {
            TextView textView4 = this.tvExpandCampusName;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvExpandCampusName");
                textView4 = null;
            }
            ViewExtensionsKt.visible(textView4);
            TextView textView5 = this.tvExpandNickName;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvExpandNickName");
                textView5 = null;
            }
            ViewExtensionsKt.visible(textView5);
            TextView textView6 = this.tvExpandNickName;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvExpandNickName");
                textView6 = null;
            }
            textView6.setAlpha((1.0f / (maxDeltaWidth - DimensionExtensionsKt.getMargin100())) * (deltaWidth - DimensionExtensionsKt.getMargin100()));
            TextView textView7 = this.tvExpandCampusName;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvExpandCampusName");
            } else {
                textView2 = textView7;
            }
            textView2.setAlpha((1.0f / (maxDeltaWidth - DimensionExtensionsKt.getMargin100())) * (deltaWidth - DimensionExtensionsKt.getMargin100()));
            return;
        }
        TextView textView8 = this.tvExpandCampusName;
        if (textView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvExpandCampusName");
            textView8 = null;
        }
        ViewExtensionsKt.gone(textView8);
        TextView textView9 = this.tvExpandNickName;
        if (textView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvExpandNickName");
            textView9 = null;
        }
        ViewExtensionsKt.gone(textView9);
        TextView textView10 = this.tvExpandNickName;
        if (textView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvExpandNickName");
            textView10 = null;
        }
        textView10.setAlpha(0.0f);
        TextView textView11 = this.tvExpandCampusName;
        if (textView11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvExpandCampusName");
        } else {
            textView2 = textView11;
        }
        textView2.setAlpha(0.0f);
    }

    public final void updateFollowLayoutParams(int maxDeltaWidth, int deltaWidth) {
        View view = null;
        if (deltaWidth > DimensionExtensionsKt.getMargin80()) {
            TextView textView = this.tvFollowExpand;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvFollowExpand");
                textView = null;
            }
            ViewExtensionsKt.visible(textView);
            TextView textView2 = this.tvFollowShrink;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvFollowShrink");
                textView2 = null;
            }
            ViewExtensionsKt.gone(textView2);
            ImageView imageView = this.ivStar;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivStar");
                imageView = null;
            }
            ViewExtensionsKt.visible(imageView);
            TextView textView3 = this.tvFollowExpand;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvFollowExpand");
                textView3 = null;
            }
            textView3.setAlpha((1.0f / (maxDeltaWidth - DimensionExtensionsKt.getMargin80())) * (deltaWidth - DimensionExtensionsKt.getMargin80()));
            ImageView imageView2 = this.ivStar;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivStar");
            } else {
                view = imageView2;
            }
            view.setAlpha((1.0f / (maxDeltaWidth - DimensionExtensionsKt.getMargin80())) * (deltaWidth - DimensionExtensionsKt.getMargin80()));
            return;
        }
        TextView textView4 = this.tvFollowShrink;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvFollowShrink");
            textView4 = null;
        }
        ViewExtensionsKt.visible(textView4);
        TextView textView5 = this.tvFollowExpand;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvFollowExpand");
            textView5 = null;
        }
        ViewExtensionsKt.gone(textView5);
        ImageView imageView3 = this.ivStar;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivStar");
            imageView3 = null;
        }
        ViewExtensionsKt.gone(imageView3);
        TextView textView6 = this.tvFollowShrink;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvFollowShrink");
        } else {
            view = textView6;
        }
        view.setAlpha(1 - ((1.0f / DimensionExtensionsKt.getMargin80()) * deltaWidth));
    }

    public final void updateIntroduction(int maxDeltaWidth, int deltaWidth) {
        PostUserInfo postUserInfo = this.data;
        if (postUserInfo != null) {
            View view = null;
            if (deltaWidth > DimensionExtensionsKt.getMargin100()) {
                if (postUserInfo.getIntroduction() != null && (!StringsKt__StringsJVMKt.isBlank(r1))) {
                    TextView textView = this.tvIntroduce;
                    if (textView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvIntroduce");
                        textView = null;
                    }
                    ViewExtensionsKt.visible(textView);
                    Group group = this.groupIntroduce;
                    if (group == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("groupIntroduce");
                        group = null;
                    }
                    ViewExtensionsKt.visible(group);
                    RecyclerView recyclerView = this.rvTags;
                    if (recyclerView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rvTags");
                        recyclerView = null;
                    }
                    ViewExtensionsKt.gone(recyclerView);
                    TextView textView2 = this.tvIntroduce;
                    if (textView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvIntroduce");
                        textView2 = null;
                    }
                    textView2.setAlpha((1.0f / (maxDeltaWidth - DimensionExtensionsKt.getMargin100())) * (deltaWidth - DimensionExtensionsKt.getMargin100()));
                    Group group2 = this.groupIntroduce;
                    if (group2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("groupIntroduce");
                    } else {
                        view = group2;
                    }
                    view.setAlpha((1.0f / (maxDeltaWidth - DimensionExtensionsKt.getMargin100())) * (deltaWidth - DimensionExtensionsKt.getMargin100()));
                    return;
                }
                if (postUserInfo.getPersonalityLabels() != null && (!r0.isEmpty())) {
                    TextView textView3 = this.tvIntroduce;
                    if (textView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvIntroduce");
                        textView3 = null;
                    }
                    ViewExtensionsKt.gone(textView3);
                    Group group3 = this.groupIntroduce;
                    if (group3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("groupIntroduce");
                        group3 = null;
                    }
                    ViewExtensionsKt.gone(group3);
                    RecyclerView recyclerView2 = this.rvTags;
                    if (recyclerView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rvTags");
                        recyclerView2 = null;
                    }
                    ViewExtensionsKt.visible(recyclerView2);
                    RecyclerView recyclerView3 = this.rvTags;
                    if (recyclerView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rvTags");
                    } else {
                        view = recyclerView3;
                    }
                    view.setAlpha((1.0f / (maxDeltaWidth - DimensionExtensionsKt.getMargin100())) * (deltaWidth - DimensionExtensionsKt.getMargin100()));
                    return;
                }
                Group group4 = this.groupIntroduce;
                if (group4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("groupIntroduce");
                    group4 = null;
                }
                ViewExtensionsKt.gone(group4);
                RecyclerView recyclerView4 = this.rvTags;
                if (recyclerView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rvTags");
                    recyclerView4 = null;
                }
                ViewExtensionsKt.gone(recyclerView4);
                TextView textView4 = this.tvIntroduce;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvIntroduce");
                    textView4 = null;
                }
                ViewExtensionsKt.visible(textView4);
                TextView textView5 = this.tvIntroduce;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvIntroduce");
                } else {
                    view = textView5;
                }
                view.setAlpha((1.0f / (maxDeltaWidth - DimensionExtensionsKt.getMargin100())) * (deltaWidth - DimensionExtensionsKt.getMargin100()));
                return;
            }
            TextView textView6 = this.tvIntroduce;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvIntroduce");
                textView6 = null;
            }
            ViewExtensionsKt.gone(textView6);
            RecyclerView recyclerView5 = this.rvTags;
            if (recyclerView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvTags");
                recyclerView5 = null;
            }
            ViewExtensionsKt.gone(recyclerView5);
            Group group5 = this.groupIntroduce;
            if (group5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("groupIntroduce");
            } else {
                view = group5;
            }
            ViewExtensionsKt.gone(view);
        }
    }

    public final void resetView() {
        TextView textView = this.tvShrinkCampusName;
        ImageView imageView = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvShrinkCampusName");
            textView = null;
        }
        textView.setAlpha(1.0f);
        TextView textView2 = this.tvShrinkNickName;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvShrinkNickName");
            textView2 = null;
        }
        textView2.setAlpha(1.0f);
        TextView textView3 = this.tvFollowShrink;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvFollowShrink");
            textView3 = null;
        }
        textView3.setAlpha(1.0f);
        TextView textView4 = this.tvFollowShrink;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvFollowShrink");
            textView4 = null;
        }
        ViewExtensionsKt.visible(textView4);
        ImageView imageView2 = this.ivStar;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivStar");
            imageView2 = null;
        }
        ViewExtensionsKt.gone(imageView2);
        TextView textView5 = this.tvIntroduce;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvIntroduce");
            textView5 = null;
        }
        ViewExtensionsKt.gone(textView5);
        RecyclerView recyclerView = this.rvTags;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvTags");
            recyclerView = null;
        }
        ViewExtensionsKt.gone(recyclerView);
        Group group = this.groupIntroduce;
        if (group == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupIntroduce");
            group = null;
        }
        ViewExtensionsKt.gone(group);
        TextView textView6 = this.tvFollowExpand;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvFollowExpand");
            textView6 = null;
        }
        ViewExtensionsKt.gone(textView6);
        TextView textView7 = this.tvExpandNickName;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvExpandNickName");
            textView7 = null;
        }
        ViewExtensionsKt.gone(textView7);
        TextView textView8 = this.tvExpandCampusName;
        if (textView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvExpandCampusName");
            textView8 = null;
        }
        ViewExtensionsKt.gone(textView8);
        ImageView imageView3 = this.ivAvatar;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
            imageView3 = null;
        }
        ViewGroup.LayoutParams layoutParams = imageView3.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = this.ivAvatarLeftMargin;
        ImageView imageView4 = this.ivAvatar;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
        } else {
            imageView = imageView4;
        }
        imageView.setLayoutParams(layoutParams2);
    }

    public final boolean isTotalOnScreen(View view) {
        Rect rect = new Rect();
        return view.getGlobalVisibleRect(rect) && rect.width() == view.getWidth() && rect.height() == view.getHeight();
    }
}
