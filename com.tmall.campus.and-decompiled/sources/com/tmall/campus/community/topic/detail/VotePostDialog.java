package com.tmall.campus.community.topic.detail;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.widget.ImageView;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.R$string;
import com.tmall.campus.community.topic.bean.VotePostArgument;
import com.tmall.campus.community.topic.bean.VotePostViewSource;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseDialogFragment;
import com.tmall.campus.p1499ui.bean.PostInfo;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.utils.ToastUtils;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: VotePostDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\bH\u0016J\b\u0010\u0015\u001a\u00020\bH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R*\u0010\u0005\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0010\u0010\r\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0017"}, m86443d2 = {"Lcom/tmall/campus/community/topic/detail/VotePostDialog;", "Lcom/tmall/campus/ui/base/BaseDialogFragment;", "()V", "ivClose", "Landroid/widget/ImageView;", "onVoteClickListener", "Lkotlin/Function1;", "Lcom/tmall/campus/ui/bean/PostInfo;", "", "getOnVoteClickListener", "()Lkotlin/jvm/functions/Function1;", "setOnVoteClickListener", "(Lkotlin/jvm/functions/Function1;)V", "postInfo", "votePostArgument", "Lcom/tmall/campus/community/topic/bean/VotePostArgument;", "votePostView", "Lcom/tmall/campus/community/topic/detail/VotePostView;", "getDialogLayoutId", "", WeexContainerFragment.KEY_INIT_DATA, "initView", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class VotePostDialog extends BaseDialogFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public ImageView ivClose;

    @Nullable
    public Function1<? super PostInfo, Unit> onVoteClickListener;

    @Nullable
    public PostInfo postInfo;

    @Nullable
    public VotePostArgument votePostArgument;
    public VotePostView votePostView;

    @Nullable
    public final Function1<PostInfo, Unit> getOnVoteClickListener() {
        return this.onVoteClickListener;
    }

    public final void setOnVoteClickListener(@Nullable Function1<? super PostInfo, Unit> function1) {
        this.onVoteClickListener = function1;
    }

    /* JADX INFO: compiled from: VotePostDialog.kt */
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/community/topic/detail/VotePostDialog$Companion;", "", "()V", "KEY_POST_INFO", "", "KEY_VOTE_ARGUMENT", "newInstance", "Lcom/tmall/campus/community/topic/detail/VotePostDialog;", "postInfo", "Lcom/tmall/campus/ui/bean/PostInfo;", "votePostArgument", "Lcom/tmall/campus/community/topic/bean/VotePostArgument;", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final VotePostDialog newInstance(@NotNull PostInfo postInfo, @NotNull VotePostArgument votePostArgument) {
            Intrinsics.checkNotNullParameter(postInfo, "postInfo");
            Intrinsics.checkNotNullParameter(votePostArgument, "votePostArgument");
            VotePostDialog votePostDialog = new VotePostDialog();
            Bundle bundle = new Bundle();
            bundle.putSerializable("post_info", postInfo);
            bundle.putParcelable("vote_argument", votePostArgument);
            votePostDialog.setArguments(bundle);
            return votePostDialog;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public int getDialogLayoutId() {
        return R$layout.dialog_vote_post;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void initData() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            Serializable serializable = arguments.getSerializable("post_info");
            this.postInfo = serializable instanceof PostInfo ? (PostInfo) serializable : null;
            Parcelable parcelable = arguments.getParcelable("vote_argument");
            this.votePostArgument = parcelable instanceof VotePostArgument ? (VotePostArgument) parcelable : null;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void initView() {
        View rootView = getRootView();
        View viewFindViewById = rootView.findViewById(R$id.vote_post_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.votePostView = (VotePostView) viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R$id.iv_close);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById2;
        this.ivClose = imageView;
        VotePostView votePostView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivClose");
            imageView = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(imageView, new Function0<Unit>() { // from class: com.tmall.campus.community.topic.detail.VotePostDialog$initView$1$1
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
                this.this$0.dismiss();
            }
        });
        PostInfo postInfo = this.postInfo;
        if (postInfo != null) {
            VotePostView votePostView2 = this.votePostView;
            if (votePostView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("votePostView");
                votePostView2 = null;
            }
            votePostView2.setData(postInfo, this.votePostArgument, VotePostViewSource.POPUP);
            VotePostView votePostView3 = this.votePostView;
            if (votePostView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("votePostView");
                votePostView3 = null;
            }
            votePostView3.setOnVoteClickListener(new Function3<String, String, String, Unit>() { // from class: com.tmall.campus.community.topic.detail.VotePostDialog$initView$1$2$1
                {
                    super(3);
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(String str, String str2, String str3) {
                    invoke2(str, str2, str3);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull String str, @Nullable String str2, @Nullable String str3) {
                    PostInfo.PostVote postVote;
                    String voteEndTime;
                    Long longOrNull;
                    PostInfo.PostVote postVote2;
                    String voteBeginTime;
                    Long longOrNull2;
                    Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
                    PostInfo postInfo2 = this.this$0.postInfo;
                    long jLongValue = 0;
                    long jLongValue2 = (postInfo2 == null || (postVote2 = postInfo2.getPostVote()) == null || (voteBeginTime = postVote2.getVoteBeginTime()) == null || (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(voteBeginTime)) == null) ? 0L : longOrNull2.longValue();
                    PostInfo postInfo3 = this.this$0.postInfo;
                    if (postInfo3 != null && (postVote = postInfo3.getPostVote()) != null && (voteEndTime = postVote.getVoteEndTime()) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(voteEndTime)) != null) {
                        jLongValue = longOrNull.longValue();
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (jLongValue2 <= jCurrentTimeMillis && jCurrentTimeMillis <= jLongValue) {
                        Function1<PostInfo, Unit> onVoteClickListener = this.this$0.getOnVoteClickListener();
                        if (onVoteClickListener != null) {
                            onVoteClickListener.invoke(this.this$0.postInfo);
                        }
                        this.this$0.dismiss();
                        return;
                    }
                    ToastUtils.showToast$default(Resource.getString(R$string.not_in_vote_time), 0, 2, null);
                    this.this$0.dismiss();
                }
            });
            VotePostView votePostView4 = this.votePostView;
            if (votePostView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("votePostView");
            } else {
                votePostView = votePostView4;
            }
            votePostView.setOnNoTicketsLeft(new VotePostDialog$initView$1$2$2(rootView, this));
        }
    }
}
