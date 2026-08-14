package com.tmall.campus.community.post.p1489ui;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.taobao.windvane.util.ScreenUtil;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.R$string;
import com.tmall.campus.community.post.PostViewModel;
import com.tmall.campus.community.post.adapter.CommentDetailsAdapter;
import com.tmall.campus.community.post.adapter.MainCommentAdapter;
import com.tmall.campus.community.post.bean.CommentDetailResult;
import com.tmall.campus.community.post.bean.PostUserInfoMapper;
import com.tmall.campus.p1499ui.adapter.QuickAdapterHelper;
import com.tmall.campus.p1499ui.adapter.loadState.LoadState;
import com.tmall.campus.p1499ui.adapter.loadState.trailing.TrailingLoadStateAdapter;
import com.tmall.campus.p1499ui.base.BaseBottomDialog;
import com.tmall.campus.p1499ui.bean.MentionUser;
import com.tmall.campus.p1499ui.bean.PostInfo;
import com.tmall.campus.p1499ui.bean.PostUserInfo;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.user.biz.UserInfo;
import java.io.Serializable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: CommentDetailsDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 A2\u00020\u00012\u00020\u0002:\u0001AB\u0005¢\u0006\u0002\u0010\u0003J\b\u0010$\u001a\u00020%H\u0016J\b\u0010&\u001a\u00020'H\u0003J\b\u0010(\u001a\u00020'H\u0016J\b\u0010)\u001a\u00020'H\u0002J\u0010\u0010*\u001a\u00020'2\u0006\u0010+\u001a\u00020,H\u0016JH\u0010-\u001a\u00020'2\u0006\u0010.\u001a\u00020\u00192\b\u0010/\u001a\u0004\u0018\u00010\u00192\b\u00100\u001a\u0004\u0018\u00010\u00192\b\u00101\u001a\u0004\u0018\u0001022\u0006\u00103\u001a\u00020\u00192\u0010\b\u0002\u00104\u001a\n\u0012\u0004\u0012\u000206\u0018\u000105H\u0002J\b\u00107\u001a\u00020'H\u0016J\b\u00108\u001a\u00020'H\u0016J\b\u00109\u001a\u00020'H\u0016J\b\u0010:\u001a\u00020'H\u0002J\b\u0010;\u001a\u00020'H\u0002J\u0010\u0010<\u001a\u00020'2\u0006\u0010=\u001a\u00020>H\u0002J\u0010\u0010?\u001a\u00020'2\u0006\u0010@\u001a\u00020%H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u001f\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u0017\u001a\u0004\b!\u0010\"¨\u0006B"}, m86443d2 = {"Lcom/tmall/campus/community/post/ui/CommentDetailsDialog;", "Lcom/tmall/campus/ui/base/BaseBottomDialog;", "Lcom/tmall/campus/ui/adapter/loadState/trailing/TrailingLoadStateAdapter$OnTrailingListener;", "()V", "adapter", "Lcom/tmall/campus/community/post/adapter/CommentDetailsAdapter;", "adapterHelper", "Lcom/tmall/campus/ui/adapter/QuickAdapterHelper;", "closeIv", "Landroid/widget/ImageView;", "commentEd", "Landroid/widget/EditText;", "commentRv", "Landroidx/recyclerview/widget/RecyclerView;", "headerAdapter", "Lcom/tmall/campus/community/post/adapter/MainCommentAdapter;", "mainComment", "Lcom/tmall/campus/ui/bean/PostInfo$Comment;", "mapper", "Lcom/tmall/campus/community/post/bean/PostUserInfoMapper;", "getMapper", "()Lcom/tmall/campus/community/post/bean/PostUserInfoMapper;", "mapper$delegate", "Lkotlin/Lazy;", "postId", "", "postInfo", "Lcom/tmall/campus/ui/bean/PostInfo;", "postUserId", "titleTv", "Landroid/widget/TextView;", "viewModel", "Lcom/tmall/campus/community/post/PostViewModel;", "getViewModel", "()Lcom/tmall/campus/community/post/PostViewModel;", "viewModel$delegate", "getDialogLayoutId", "", "handleInputClick", "", WeexContainerFragment.KEY_INIT_DATA, "initRecyclerView", "initView", "view", "Landroid/view/View;", "insertNewComment", "commentId", "parentId", "refId", "refUser", "Lcom/tmall/campus/ui/bean/PostUserInfo;", "content", "mentionList", "", "Lcom/tmall/campus/ui/bean/MentionUser;", "onFailRetry", "onLoad", "onStart", "registerEvents", "startWork", "updateCommentNum", "plus", "", "updateTitle", "commentCount", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nCommentDetailsDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommentDetailsDialog.kt\ncom/tmall/campus/community/post/ui/CommentDetailsDialog\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,184:1\n1#2:185\n*E\n"})
public final class CommentDetailsDialog extends BaseBottomDialog implements TrailingLoadStateAdapter.OnTrailingListener {
    public CommentDetailsAdapter adapter;
    public QuickAdapterHelper adapterHelper;
    public ImageView closeIv;
    public EditText commentEd;
    public RecyclerView commentRv;
    public MainCommentAdapter headerAdapter;
    public PostInfo.Comment mainComment;
    public String postId;
    public PostInfo postInfo;
    public String postUserId;
    public TextView titleTv;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel = LazyKt__LazyJVMKt.lazy(new Function0<PostViewModel>() { // from class: com.tmall.campus.community.post.ui.CommentDetailsDialog$viewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final PostViewModel invoke() {
            return (PostViewModel) new ViewModelProvider(this.this$0).get(PostViewModel.class);
        }
    });

    /* JADX INFO: renamed from: mapper$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy mapper = LazyKt__LazyJVMKt.lazy(new Function0<PostUserInfoMapper>() { // from class: com.tmall.campus.community.post.ui.CommentDetailsDialog$mapper$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final PostUserInfoMapper invoke() {
            return new PostUserInfoMapper();
        }
    });

    @Override // com.tmall.campus.ui.adapter.loadState.trailing.TrailingLoadStateAdapter.OnTrailingListener
    public boolean isAllowLoading() {
        return TrailingLoadStateAdapter.OnTrailingListener.DefaultImpls.isAllowLoading(this);
    }

    private final PostViewModel getViewModel() {
        return (PostViewModel) this.viewModel.getValue();
    }

    private final PostUserInfoMapper getMapper() {
        return (PostUserInfoMapper) this.mapper.getValue();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public int getDialogLayoutId() {
        return R$layout.dialog_comment_details;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public void initData() {
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("mainComment") : null;
        PostInfo.Comment comment = serializable instanceof PostInfo.Comment ? (PostInfo.Comment) serializable : null;
        if (comment == null) {
            return;
        }
        this.mainComment = comment;
        Bundle arguments2 = getArguments();
        String string = arguments2 != null ? arguments2.getString("postId") : null;
        if (string == null) {
            return;
        }
        this.postId = string;
        Bundle arguments3 = getArguments();
        String string2 = arguments3 != null ? arguments3.getString("postUserId") : null;
        if (string2 == null) {
            return;
        }
        this.postUserId = string2;
        Bundle arguments4 = getArguments();
        Serializable serializable2 = arguments4 != null ? arguments4.getSerializable("postInfo") : null;
        PostInfo postInfo = serializable2 instanceof PostInfo ? (PostInfo) serializable2 : null;
        if (postInfo == null) {
            return;
        }
        this.postInfo = postInfo;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public void initView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewFindViewById = view.findViewById(R$id.iv_close);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.closeIv = (ImageView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R$id.title_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.titleTv = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R$id.comment_rv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.commentRv = (RecyclerView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R$id.et_comment);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.commentEd = (EditText) viewFindViewById4;
        initRecyclerView();
        handleInputClick();
        registerEvents();
        startWork();
    }

    private final void registerEvents() {
        LiveEventBus liveEventBus = LiveEventBus.INSTANCE;
        LiveEventBus.Bus.observe$default(liveEventBus.m78653on(CommentDeleteEvent.class), this, null, false, new Observer() { // from class: com.tmall.campus.community.post.ui.CommentDetailsDialog$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CommentDetailsDialog.registerEvents$lambda$0(this.f$0, (CommentDeleteEvent) obj);
            }
        }, 6, null);
        LiveEventBus.Bus.observe$default(liveEventBus.m78653on(CommentAddEvent.class), this, null, false, new Observer() { // from class: com.tmall.campus.community.post.ui.CommentDetailsDialog$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CommentDetailsDialog.registerEvents$lambda$1(this.f$0, (CommentAddEvent) obj);
            }
        }, 6, null);
        MutableLiveData<PostViewModel.CommentDetailWrapper> commentDetailResult = getViewModel().getCommentDetailResult();
        final Function1<PostViewModel.CommentDetailWrapper, Unit> function1 = new Function1<PostViewModel.CommentDetailWrapper, Unit>() { // from class: com.tmall.campus.community.post.ui.CommentDetailsDialog.registerEvents.3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PostViewModel.CommentDetailWrapper commentDetailWrapper) {
                invoke2(commentDetailWrapper);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(PostViewModel.CommentDetailWrapper commentDetailWrapper) {
                CommentDetailResult result;
                PostInfo.Comment parentComment;
                if (commentDetailWrapper == null || (result = commentDetailWrapper.getResult()) == null || (parentComment = result.getParentComment()) == null) {
                    return;
                }
                CommentDetailsDialog.this.mainComment = parentComment;
                Integer childCommentCount = parentComment.getChildCommentCount();
                int iIntValue = childCommentCount != null ? childCommentCount.intValue() : 0;
                boolean hasMore = commentDetailWrapper.getHasMore();
                QuickAdapterHelper quickAdapterHelper = CommentDetailsDialog.this.adapterHelper;
                CommentDetailsAdapter commentDetailsAdapter = null;
                if (quickAdapterHelper == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
                    quickAdapterHelper = null;
                }
                quickAdapterHelper.setTrailingLoadState(!hasMore ? LoadState.None.INSTANCE : new LoadState.NotLoading(!hasMore));
                if (iIntValue > 0) {
                    CommentDetailsDialog.this.updateTitle(iIntValue);
                    QuickAdapterHelper quickAdapterHelper2 = CommentDetailsDialog.this.adapterHelper;
                    if (quickAdapterHelper2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
                        quickAdapterHelper2 = null;
                    }
                    MainCommentAdapter mainCommentAdapter = CommentDetailsDialog.this.headerAdapter;
                    if (mainCommentAdapter == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("headerAdapter");
                        mainCommentAdapter = null;
                    }
                    quickAdapterHelper2.addBeforeAdapter(mainCommentAdapter);
                    MainCommentAdapter mainCommentAdapter2 = CommentDetailsDialog.this.headerAdapter;
                    if (mainCommentAdapter2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("headerAdapter");
                        mainCommentAdapter2 = null;
                    }
                    mainCommentAdapter2.setItem(parentComment, null);
                }
                CommentDetailsAdapter commentDetailsAdapter2 = CommentDetailsDialog.this.adapter;
                if (commentDetailsAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                } else {
                    commentDetailsAdapter = commentDetailsAdapter2;
                }
                commentDetailsAdapter.submitList(commentDetailWrapper.getResult().getChildCommentList());
            }
        };
        commentDetailResult.observe(this, new Observer() { // from class: com.tmall.campus.community.post.ui.CommentDetailsDialog$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CommentDetailsDialog.registerEvents$lambda$2(function1, obj);
            }
        });
    }

    public static final void registerEvents$lambda$0(CommentDetailsDialog this$0, CommentDeleteEvent commentDeleteEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.updateCommentNum(false);
        PostInfo.Comment comment = this$0.mainComment;
        CommentDetailsAdapter commentDetailsAdapter = null;
        if (comment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mainComment");
            comment = null;
        }
        String id = comment.getId();
        if (id != null) {
            long commentId = commentDeleteEvent.getCommentId();
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(id);
            if (longOrNull != null && commentId == longOrNull.longValue()) {
                this$0.dismiss();
                return;
            }
        }
        CommentDetailsAdapter commentDetailsAdapter2 = this$0.adapter;
        if (commentDetailsAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            commentDetailsAdapter = commentDetailsAdapter2;
        }
        commentDetailsAdapter.deleteCommentById(String.valueOf(commentDeleteEvent.getCommentId()));
    }

    public static final void registerEvents$lambda$1(CommentDetailsDialog this$0, CommentAddEvent commentAddEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.insertNewComment(commentAddEvent.getCommentId(), commentAddEvent.getParentCommentId(), commentAddEvent.getRefCommentId(), commentAddEvent.getRefUser(), commentAddEvent.getContent(), commentAddEvent.getMentionList());
    }

    public static final void registerEvents$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void updateTitle(int commentCount) {
        TextView textView = this.titleTv;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleTv");
            textView = null;
        }
        textView.setText(Resource.getString(R$string.comment_reply_details_title, String.valueOf(commentCount)));
    }

    private final void startWork() {
        PostViewModel viewModel = getViewModel();
        String str = this.postId;
        PostInfo.Comment comment = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("postId");
            str = null;
        }
        PostInfo.Comment comment2 = this.mainComment;
        if (comment2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mainComment");
        } else {
            comment = comment2;
        }
        viewModel.loadCommentDetails(str, comment.getId(), new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.CommentDetailsDialog.startWork.1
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
                CommentDetailsAdapter commentDetailsAdapter = CommentDetailsDialog.this.adapter;
                if (commentDetailsAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    commentDetailsAdapter = null;
                }
                commentDetailsAdapter.setStateViewEnable(true);
            }
        });
    }

    private final void initRecyclerView() {
        float screenHeight = ScreenUtil.getScreenHeight() * 0.85f;
        RecyclerView recyclerView = this.commentRv;
        QuickAdapterHelper quickAdapterHelper = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentRv");
            recyclerView = null;
        }
        ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
        layoutParams.height = (int) screenHeight;
        RecyclerView recyclerView2 = this.commentRv;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentRv");
            recyclerView2 = null;
        }
        recyclerView2.setLayoutParams(layoutParams);
        RecyclerView recyclerView3 = this.commentRv;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentRv");
            recyclerView3 = null;
        }
        recyclerView3.setLayoutManager(new LinearLayoutManager(getContext()));
        String str = this.postId;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("postId");
            str = null;
        }
        String str2 = this.postUserId;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("postUserId");
            str2 = null;
        }
        CommentDetailsAdapter commentDetailsAdapter = new CommentDetailsAdapter(str, str2);
        this.adapter = commentDetailsAdapter;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        commentDetailsAdapter.setStateViewLayout(fragmentActivityRequireActivity, R$layout.view_comment_empty);
        String str3 = this.postId;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("postId");
            str3 = null;
        }
        String str4 = this.postUserId;
        if (str4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("postUserId");
            str4 = null;
        }
        this.headerAdapter = new MainCommentAdapter(str3, str4);
        CommentDetailsAdapter commentDetailsAdapter2 = this.adapter;
        if (commentDetailsAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            commentDetailsAdapter2 = null;
        }
        this.adapterHelper = new QuickAdapterHelper.Builder(commentDetailsAdapter2).setTrailingLoadStateAdapter(this).build();
        RecyclerView recyclerView4 = this.commentRv;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentRv");
            recyclerView4 = null;
        }
        QuickAdapterHelper quickAdapterHelper2 = this.adapterHelper;
        if (quickAdapterHelper2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
        } else {
            quickAdapterHelper = quickAdapterHelper2;
        }
        recyclerView4.setAdapter(quickAdapterHelper.getMAdapter());
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        final View view = getView();
        if (view != null) {
            Object parent = view.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
            final BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from((View) parent);
            Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
            view.post(new Runnable() { // from class: com.tmall.campus.community.post.ui.CommentDetailsDialog$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    CommentDetailsDialog.onStart$lambda$4$lambda$3(bottomSheetBehaviorFrom, view);
                }
            });
        }
    }

    public static final void onStart$lambda$4$lambda$3(BottomSheetBehavior behavior, View it) {
        Intrinsics.checkNotNullParameter(behavior, "$behavior");
        Intrinsics.checkNotNullParameter(it, "$it");
        behavior.setPeekHeight(it.getMeasuredHeight());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"ClickableViewAccessibility"})
    public final void handleInputClick() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            PostInfo.Comment comment = null;
            CommentHelper commentHelper = new CommentHelper(activity, 0 == true ? 1 : 0, 2, 0 == true ? 1 : 0);
            EditText editText = this.commentEd;
            if (editText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("commentEd");
                editText = null;
            }
            String str = this.postId;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("postId");
                str = null;
            }
            PostInfo.Comment comment2 = this.mainComment;
            if (comment2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mainComment");
            } else {
                comment = comment2;
            }
            commentHelper.handleInputClick(editText, str, comment);
        }
    }

    public final void insertNewComment(String commentId, String parentId, String refId, PostUserInfo refUser, String content, List<MentionUser> mentionList) {
        Integer intOrNull;
        String strValueOf = String.valueOf(System.currentTimeMillis());
        UserInfo value = UserCenter.INSTANCE.getUserLiveData().getValue();
        PostInfo postInfo = null;
        int iIntValue = 0;
        PostInfo.Comment comment = new PostInfo.Comment(commentId, content, strValueOf, "true", value != null ? getMapper().transform(value, -1) : null, null, "false", "0", parentId, refId, refUser, 0, null, null, null, null, null, null, 131072, null);
        comment.setMentionList(mentionList);
        CommentDetailsAdapter commentDetailsAdapter = this.adapter;
        if (commentDetailsAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            commentDetailsAdapter = null;
        }
        commentDetailsAdapter.insertComment(comment);
        updateCommentNum(true);
        PostInfo postInfo2 = this.postInfo;
        if (postInfo2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("postInfo");
        } else {
            postInfo = postInfo2;
        }
        String commentCount = postInfo.getCommentCount();
        if (commentCount != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(commentCount)) != null) {
            iIntValue = intOrNull.intValue();
        }
        updateTitle(iIntValue);
    }

    public final void updateCommentNum(boolean plus) {
        PostInfo.Comment comment = this.mainComment;
        PostInfo.Comment comment2 = null;
        if (comment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mainComment");
            comment = null;
        }
        Integer childCommentCount = comment.getChildCommentCount();
        int iIntValue = childCommentCount != null ? childCommentCount.intValue() : 0;
        int i = plus ? iIntValue + 1 : iIntValue - 1;
        PostInfo.Comment comment3 = this.mainComment;
        if (comment3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mainComment");
        } else {
            comment2 = comment3;
        }
        comment2.setChildCommentCount(Integer.valueOf(i));
        updateTitle(i);
    }

    @Override // com.tmall.campus.ui.adapter.loadState.trailing.TrailingLoadStateAdapter.OnTrailingListener
    public void onLoad() {
        PostViewModel viewModel = getViewModel();
        Intrinsics.checkNotNullExpressionValue(viewModel, "<get-viewModel>(...)");
        String str = this.postId;
        PostInfo.Comment comment = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("postId");
            str = null;
        }
        PostInfo.Comment comment2 = this.mainComment;
        if (comment2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mainComment");
        } else {
            comment = comment2;
        }
        PostViewModel.loadCommentDetails$default(viewModel, str, comment.getId(), null, 4, null);
    }

    @Override // com.tmall.campus.ui.adapter.loadState.trailing.TrailingLoadStateAdapter.OnTrailingListener
    public void onFailRetry() {
        PostViewModel viewModel = getViewModel();
        Intrinsics.checkNotNullExpressionValue(viewModel, "<get-viewModel>(...)");
        String str = this.postId;
        PostInfo.Comment comment = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("postId");
            str = null;
        }
        PostInfo.Comment comment2 = this.mainComment;
        if (comment2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mainComment");
        } else {
            comment = comment2;
        }
        PostViewModel.loadCommentDetails$default(viewModel, str, comment.getId(), null, 4, null);
    }
}
