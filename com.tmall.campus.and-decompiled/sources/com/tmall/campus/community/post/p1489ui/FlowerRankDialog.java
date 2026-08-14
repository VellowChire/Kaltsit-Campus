package com.tmall.campus.community.post.p1489ui;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.taobao.windvane.util.ScreenUtil;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.didi.drouter.api.DRouter;
import com.didi.drouter.router.Request;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.common.MUSConstants;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.community.DimensionExtensionsKt;
import com.tmall.campus.community.R$color;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.R$string;
import com.tmall.campus.community.post.PostViewModel;
import com.tmall.campus.community.post.adapter.PostFlowerRankAdapter;
import com.tmall.campus.community.post.bean.SendFlowerBoardInfo;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.adapter.QuickAdapterHelper;
import com.tmall.campus.p1499ui.adapter.loadState.LoadState;
import com.tmall.campus.p1499ui.adapter.loadState.trailing.TrailingLoadStateAdapter;
import com.tmall.campus.p1499ui.base.BaseBottomDialog;
import com.tmall.campus.p1499ui.bean.RankInfo;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.Resource;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: FlowerRankDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 Q2\u00020\u00012\u00020\u0002:\u0001QB)\u0012\u0006\u0010$\u001a\u00020#\u0012\u0006\u0010(\u001a\u00020#\u0012\u0010\b\u0002\u0010+\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010*¢\u0006\u0004\bO\u0010PJ\u000f\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\n\u0010\u0005J\u0017\u0010\r\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000f\u0010\u0005J\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0005J\u0017\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\tJ\u000f\u0010\u0015\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0015\u0010\u0005J\u0017\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0003H\u0016¢\u0006\u0004\b!\u0010\u0005J\u000f\u0010\"\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\"\u0010\u0005R\u0017\u0010$\u001a\u00020#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010(\u001a\u00020#8\u0006¢\u0006\f\n\u0004\b(\u0010%\u001a\u0004\b)\u0010'R*\u0010+\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u0016\u00102\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00103R\u0016\u00106\u001a\u0002058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u00109\u001a\u0002088\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010<\u001a\u00020;8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010?\u001a\u00020>8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010B\u001a\u00020A8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010D\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u001b\u0010K\u001a\u00020F8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u001e\u0010M\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010N¨\u0006R"}, m86443d2 = {"Lcom/tmall/campus/community/post/ui/FlowerRankDialog;", "Lcom/tmall/campus/ui/base/BaseBottomDialog;", "Lcom/tmall/campus/ui/adapter/loadState/trailing/TrailingLoadStateAdapter$OnTrailingListener;", "", "initRecyclerView", "()V", "Landroid/view/View;", "view", "initListener", "(Landroid/view/View;)V", "registerEvents", "Lcom/tmall/campus/community/post/bean/SendFlowerBoardInfo;", "data", "updateView", "(Lcom/tmall/campus/community/post/bean/SendFlowerBoardInfo;)V", "startWork", "", "getDialogLayoutId", "()I", WeexContainerFragment.KEY_INIT_DATA, "initView", "onStart", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "onAttach", "(Landroid/content/Context;)V", "Landroid/content/DialogInterface;", MUSConstants.ARIA_ROLE_DIALOG, "onDismiss", "(Landroid/content/DialogInterface;)V", "", "canCancelableInSide", "()Z", "onLoad", "onFailRetry", "", "bizId", "Ljava/lang/String;", "getBizId", "()Ljava/lang/String;", "bizType", "getBizType", "Lkotlin/Function0;", "onDismissListener", "Lkotlin/jvm/functions/Function0;", "getOnDismissListener", "()Lkotlin/jvm/functions/Function0;", "setOnDismissListener", "(Lkotlin/jvm/functions/Function0;)V", "Landroid/widget/ImageView;", "ivBg", "Landroid/widget/ImageView;", "ivClose", "Landroid/widget/TextView;", "tvFlowerCount", "Landroid/widget/TextView;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "clSendFlower", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/tmall/campus/community/post/adapter/PostFlowerRankAdapter;", "adapter", "Lcom/tmall/campus/community/post/adapter/PostFlowerRankAdapter;", "Lcom/tmall/campus/ui/adapter/QuickAdapterHelper;", "adapterHelper", "Lcom/tmall/campus/ui/adapter/QuickAdapterHelper;", "isSendFlower", "Z", "Lcom/tmall/campus/community/post/PostViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/tmall/campus/community/post/PostViewModel;", "viewModel", "Ljava/lang/ref/WeakReference;", "contextRef", "Ljava/lang/ref/WeakReference;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class FlowerRankDialog extends BaseBottomDialog implements TrailingLoadStateAdapter.OnTrailingListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public PostFlowerRankAdapter adapter;
    public QuickAdapterHelper adapterHelper;

    @NotNull
    public final String bizId;

    @NotNull
    public final String bizType;
    public ConstraintLayout clSendFlower;

    @Nullable
    public WeakReference<Context> contextRef;
    public boolean isSendFlower;
    public ImageView ivBg;
    public ImageView ivClose;

    @Nullable
    public Function0<Unit> onDismissListener;
    public RecyclerView recyclerView;
    public TextView tvFlowerCount;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel;

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public boolean canCancelableInSide() {
        return false;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public void initData() {
    }

    public FlowerRankDialog(@NotNull String bizId, @NotNull String bizType, @Nullable Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        Intrinsics.checkNotNullParameter(bizType, "bizType");
        this.bizId = bizId;
        this.bizType = bizType;
        this.onDismissListener = function0;
        this.viewModel = LazyKt__LazyJVMKt.lazy(new Function0<PostViewModel>() { // from class: com.tmall.campus.community.post.ui.FlowerRankDialog$viewModel$2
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
    }

    @Override // com.tmall.campus.ui.adapter.loadState.trailing.TrailingLoadStateAdapter.OnTrailingListener
    public boolean isAllowLoading() {
        return TrailingLoadStateAdapter.OnTrailingListener.DefaultImpls.isAllowLoading(this);
    }

    /* JADX INFO: compiled from: FlowerRankDialog.kt */
    @Metadata(m86442d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/community/post/ui/FlowerRankDialog$Companion;", "", "()V", "newInstance", "Lcom/tmall/campus/community/post/ui/FlowerRankDialog;", "bizId", "", "bizType", "onDismissListener", "Lkotlin/Function0;", "", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final FlowerRankDialog newInstance(@NotNull String bizId, @NotNull String bizType, @Nullable Function0<Unit> onDismissListener) {
            Intrinsics.checkNotNullParameter(bizId, "bizId");
            Intrinsics.checkNotNullParameter(bizType, "bizType");
            return new FlowerRankDialog(bizType, bizId, onDismissListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PostViewModel getViewModel() {
        return (PostViewModel) this.viewModel.getValue();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public int getDialogLayoutId() {
        return R$layout.dialog_flower_rank;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public void initView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewFindViewById = view.findViewById(R$id.iv_bg_flower);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.ivBg = (ImageView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R$id.iv_close);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.ivClose = (ImageView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R$id.tv_flower_count);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.tvFlowerCount = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R$id.recycler_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.recyclerView = (RecyclerView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(R$id.cl_send_flower);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.clSendFlower = (ConstraintLayout) viewFindViewById5;
        initRecyclerView();
        initListener(view);
        registerEvents();
        startWork();
    }

    private final void initRecyclerView() {
        RecyclerView recyclerView = this.recyclerView;
        QuickAdapterHelper quickAdapterHelper = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        float screenHeight = ScreenUtil.getScreenHeight() * 0.72f;
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView2 = null;
        }
        ViewGroup.LayoutParams layoutParams = recyclerView2.getLayoutParams();
        layoutParams.height = (int) screenHeight;
        recyclerView.setLayoutParams(layoutParams);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.tmall.campus.community.post.ui.FlowerRankDialog$initRecyclerView$1$1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.getItemOffsets(outRect, view, parent, state);
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                if (childAdapterPosition != 0) {
                    outRect.top = DimensionExtensionsKt.getMargin17();
                }
                RecyclerView.Adapter adapter = parent.getAdapter();
                int itemCount = adapter != null ? adapter.getItemCount() : 0;
                if (itemCount <= 1 || childAdapterPosition != itemCount - 1) {
                    return;
                }
                outRect.bottom = DimensionExtensionsKt.getMargin24();
            }
        });
        final PostFlowerRankAdapter postFlowerRankAdapter = new PostFlowerRankAdapter();
        postFlowerRankAdapter.setOnJumpToProfilePageListener(new Function1<String, Unit>() { // from class: com.tmall.campus.community.post.ui.FlowerRankDialog$initRecyclerView$2$1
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
            public final void invoke2(@NotNull String id) {
                Intrinsics.checkNotNullParameter(id, "id");
                this.this$0.dismiss();
                ((Request) DRouter.build("/user/profile").putExtra("uid", id)).start(postFlowerRankAdapter.getContext());
            }
        });
        this.adapter = postFlowerRankAdapter;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        postFlowerRankAdapter.setStateViewLayout(fragmentActivityRequireActivity, R$layout.view_comment_empty);
        PostFlowerRankAdapter postFlowerRankAdapter2 = this.adapter;
        if (postFlowerRankAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            postFlowerRankAdapter2 = null;
        }
        this.adapterHelper = new QuickAdapterHelper.Builder(postFlowerRankAdapter2).setTrailingLoadStateAdapter(this).build();
        RecyclerView recyclerView3 = this.recyclerView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView3 = null;
        }
        QuickAdapterHelper quickAdapterHelper2 = this.adapterHelper;
        if (quickAdapterHelper2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
        } else {
            quickAdapterHelper = quickAdapterHelper2;
        }
        recyclerView3.setAdapter(quickAdapterHelper.getMAdapter());
    }

    public final void initListener(View view) {
        ImageView imageView = this.ivClose;
        ConstraintLayout constraintLayout = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivClose");
            imageView = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(imageView, new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.FlowerRankDialog.initListener.1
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
                FlowerRankDialog.this.dismiss();
            }
        });
        ConstraintLayout constraintLayout2 = this.clSendFlower;
        if (constraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clSendFlower");
        } else {
            constraintLayout = constraintLayout2;
        }
        ViewExtensionsKt.setOnThrottleClickListener(constraintLayout, new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.FlowerRankDialog.initListener.2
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
                FlowerRankDialog.this.isSendFlower = true;
                FlowerRankDialog.this.dismiss();
                Logger.viewClick$default(Logger.INSTANCE, "page_zdz_pagedetail", BlockEnum.SEND_FLOWER_CHALLENGE_LIST.getBlock(), null, 4, null);
            }
        });
    }

    private final void registerEvents() {
        MutableLiveData<SendFlowerBoardInfo> flowerBoardResult = getViewModel().getFlowerBoardResult();
        final Function1<SendFlowerBoardInfo, Unit> function1 = new Function1<SendFlowerBoardInfo, Unit>() { // from class: com.tmall.campus.community.post.ui.FlowerRankDialog.registerEvents.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SendFlowerBoardInfo sendFlowerBoardInfo) {
                invoke2(sendFlowerBoardInfo);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SendFlowerBoardInfo sendFlowerBoardInfo) {
                Integer intOrNull;
                List<RankInfo> rankList;
                Boolean booleanStrictOrNull;
                String hasMore = sendFlowerBoardInfo.getHasMore();
                int size = 0;
                boolean zBooleanValue = (hasMore == null || (booleanStrictOrNull = StringsKt__StringsKt.toBooleanStrictOrNull(hasMore)) == null) ? false : booleanStrictOrNull.booleanValue();
                QuickAdapterHelper quickAdapterHelper = FlowerRankDialog.this.adapterHelper;
                if (quickAdapterHelper == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
                    quickAdapterHelper = null;
                }
                quickAdapterHelper.setTrailingLoadState(!zBooleanValue ? LoadState.None.INSTANCE : new LoadState.NotLoading(!zBooleanValue));
                FlowerRankDialog flowerRankDialog = FlowerRankDialog.this;
                Intrinsics.checkNotNull(sendFlowerBoardInfo);
                flowerRankDialog.updateView(sendFlowerBoardInfo);
                if (FlowerRankDialog.this.getViewModel().getTotalLimit()) {
                    return;
                }
                SendFlowerBoardInfo value = FlowerRankDialog.this.getViewModel().getFlowerBoardResult().getValue();
                if (value != null && (rankList = value.getRankList()) != null) {
                    size = rankList.size();
                }
                String total = sendFlowerBoardInfo.getTotal();
                int iIntValue = (total == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(total)) == null) ? -1 : intOrNull.intValue();
                if (iIntValue == -1) {
                    PostFlowerRankAdapter postFlowerRankAdapter = FlowerRankDialog.this.adapter;
                    if (postFlowerRankAdapter == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        postFlowerRankAdapter = null;
                    }
                    List<RankInfo> rankList2 = sendFlowerBoardInfo.getRankList();
                    postFlowerRankAdapter.submitList(rankList2 instanceof List ? rankList2 : null);
                    return;
                }
                if (iIntValue < 20) {
                    FlowerRankDialog.this.getViewModel().setTotalLimit(true);
                    PostFlowerRankAdapter postFlowerRankAdapter2 = FlowerRankDialog.this.adapter;
                    if (postFlowerRankAdapter2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        postFlowerRankAdapter2 = null;
                    }
                    List<RankInfo> rankList3 = sendFlowerBoardInfo.getRankList();
                    List<RankInfo> listTake = rankList3 != null ? CollectionsKt___CollectionsKt.take(rankList3, Math.min(iIntValue, size)) : null;
                    postFlowerRankAdapter2.submitList(listTake instanceof List ? listTake : null);
                    return;
                }
                if (size < iIntValue) {
                    PostFlowerRankAdapter postFlowerRankAdapter3 = FlowerRankDialog.this.adapter;
                    if (postFlowerRankAdapter3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        postFlowerRankAdapter3 = null;
                    }
                    List<RankInfo> rankList4 = sendFlowerBoardInfo.getRankList();
                    postFlowerRankAdapter3.submitList(rankList4 instanceof List ? rankList4 : null);
                    return;
                }
                FlowerRankDialog.this.getViewModel().setTotalLimit(true);
                PostFlowerRankAdapter postFlowerRankAdapter4 = FlowerRankDialog.this.adapter;
                if (postFlowerRankAdapter4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    postFlowerRankAdapter4 = null;
                }
                List<RankInfo> rankList5 = sendFlowerBoardInfo.getRankList();
                List<RankInfo> listTake2 = rankList5 != null ? CollectionsKt___CollectionsKt.take(rankList5, iIntValue) : null;
                postFlowerRankAdapter4.submitList(listTake2 instanceof List ? listTake2 : null);
            }
        };
        flowerBoardResult.observe(this, new Observer() { // from class: com.tmall.campus.community.post.ui.FlowerRankDialog$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FlowerRankDialog.registerEvents$lambda$2(function1, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerEvents$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void updateView(SendFlowerBoardInfo data) {
        Integer intOrNull;
        Integer intOrNull2;
        String totalGiverCount = data.getTotalGiverCount();
        int iIntValue = 0;
        int iIntValue2 = (totalGiverCount == null || (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(totalGiverCount)) == null) ? 0 : intOrNull2.intValue();
        String totalGivePoint = data.getTotalGivePoint();
        if (totalGivePoint != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(totalGivePoint)) != null) {
            iIntValue = intOrNull.intValue();
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Resource.getString(R$string.post_detail_flower_board_count), Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, String.valueOf(iIntValue2), 0, false, 6, (Object) null);
        int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) str, String.valueOf(iIntValue), 0, false, 6, (Object) null);
        Resource resource = Resource.INSTANCE;
        spannableStringBuilder.setSpan(new ForegroundColorSpan(resource.getColor(R$color.send_ta_flower)), iIndexOf$default, String.valueOf(iIntValue2).length() + iIndexOf$default, 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(resource.getColor(R$color.send_ta_flower)), iIndexOf$default2, String.valueOf(iIntValue).length() + iIndexOf$default2, 33);
        TextView textView = this.tvFlowerCount;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvFlowerCount");
            textView = null;
        }
        textView.setText(spannableStringBuilder);
    }

    private final void startWork() {
        getViewModel().loadSendFlowerRank(this.bizId, this.bizType, new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.FlowerRankDialog.startWork.1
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
                PostFlowerRankAdapter postFlowerRankAdapter = FlowerRankDialog.this.adapter;
                if (postFlowerRankAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    postFlowerRankAdapter = null;
                }
                postFlowerRankAdapter.setStateViewEnable(true);
            }
        });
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
            view.post(new Runnable() { // from class: com.tmall.campus.community.post.ui.FlowerRankDialog$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    FlowerRankDialog.onStart$lambda$7$lambda$6(bottomSheetBehaviorFrom, view);
                }
            });
        }
    }

    public static final void onStart$lambda$7$lambda$6(BottomSheetBehavior behavior, View it) {
        Intrinsics.checkNotNullParameter(behavior, "$behavior");
        Intrinsics.checkNotNullParameter(it, "$it");
        behavior.setPeekHeight(it.getMeasuredHeight());
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        this.contextRef = new WeakReference<>(context);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(@NotNull DialogInterface dialog) {
        Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        if (!this.isSendFlower || (function0 = this.onDismissListener) == null) {
            return;
        }
        function0.invoke();
    }

    @Override // com.tmall.campus.ui.adapter.loadState.trailing.TrailingLoadStateAdapter.OnTrailingListener
    public void onLoad() {
        PostViewModel viewModel = getViewModel();
        Intrinsics.checkNotNullExpressionValue(viewModel, "<get-viewModel>(...)");
        PostViewModel.loadSendFlowerRank$default(viewModel, this.bizId, this.bizType, null, 4, null);
    }

    @Override // com.tmall.campus.ui.adapter.loadState.trailing.TrailingLoadStateAdapter.OnTrailingListener
    public void onFailRetry() {
        PostViewModel viewModel = getViewModel();
        Intrinsics.checkNotNullExpressionValue(viewModel, "<get-viewModel>(...)");
        PostViewModel.loadSendFlowerRank$default(viewModel, this.bizId, this.bizType, null, 4, null);
    }
}
