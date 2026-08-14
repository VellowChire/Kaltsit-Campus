package com.tmall.campus.community.post.p1489ui;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewStub;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.community.PostUtils;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.post.PostViewModel;
import com.tmall.campus.community.post.config.PublishConfig;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseFragment;
import com.tmall.campus.p1499ui.expression.ExpressionBoard;
import com.tmall.campus.photoselector.MediaFile;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PostUpdatesFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 %2\u00020\u0001:\u0001%B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0004H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0006\u0010\u001d\u001a\u00020\u001eJ\u0012\u0010\u001f\u001a\u00020\u001e2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\b\u0010\"\u001a\u00020\u0019H\u0002J\b\u0010#\u001a\u00020\u0019H\u0016J\u0006\u0010$\u001a\u00020\u0019R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012¨\u0006&"}, m86443d2 = {"Lcom/tmall/campus/community/post/ui/PostUpdatesFragment;", "Lcom/tmall/campus/ui/base/BaseFragment;", "()V", "aiPhotoPath", "", "getAiPhotoPath", "()Ljava/lang/String;", "aiPhotoStyleId", "getAiPhotoStyleId", "normalPostView", "Lcom/tmall/campus/community/post/ui/NormalPostView;", "normalPostViewStub", "Landroid/view/ViewStub;", "publishConfig", "Lcom/tmall/campus/community/post/config/PublishConfig;", "viewModel", "Lcom/tmall/campus/community/post/PostViewModel;", "getViewModel", "()Lcom/tmall/campus/community/post/PostViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getFragmentLayoutId", "", "getPageName", WeexContainerFragment.KEY_INIT_DATA, "", "initView", "contentView", "Landroid/view/View;", "isBackPressedConfirmed", "", "isConsumeEvent", "ev", "Landroid/view/MotionEvent;", "showNormalPostView", "startWork", "updateAIPhotoData", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nPostUpdatesFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PostUpdatesFragment.kt\ncom/tmall/campus/community/post/ui/PostUpdatesFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,103:1\n1#2:104\n*E\n"})
public final class PostUpdatesFragment extends BaseFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public NormalPostView normalPostView;
    public ViewStub normalPostViewStub;

    @Nullable
    public PublishConfig publishConfig;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel = LazyKt__LazyJVMKt.lazy(new Function0<PostViewModel>() { // from class: com.tmall.campus.community.post.ui.PostUpdatesFragment$viewModel$2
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

    public final String getAiPhotoPath() {
        FragmentActivity activity = getActivity();
        PostActivity postActivity = activity instanceof PostActivity ? (PostActivity) activity : null;
        if (postActivity != null) {
            return postActivity.getPhotoPath();
        }
        return null;
    }

    public final String getAiPhotoStyleId() {
        FragmentActivity activity = getActivity();
        PostActivity postActivity = activity instanceof PostActivity ? (PostActivity) activity : null;
        if (postActivity != null) {
            return postActivity.getStyleId();
        }
        return null;
    }

    private final PostViewModel getViewModel() {
        return (PostViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: compiled from: PostUpdatesFragment.kt */
    @Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¨\u0006\u0007"}, m86443d2 = {"Lcom/tmall/campus/community/post/ui/PostUpdatesFragment$Companion;", "", "()V", "newInstance", "Lcom/tmall/campus/community/post/ui/PostUpdatesFragment;", "publishConfig", "Lcom/tmall/campus/community/post/config/PublishConfig;", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nPostUpdatesFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PostUpdatesFragment.kt\ncom/tmall/campus/community/post/ui/PostUpdatesFragment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,103:1\n1#2:104\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final PostUpdatesFragment newInstance(@Nullable PublishConfig publishConfig) {
            PostUpdatesFragment postUpdatesFragment = new PostUpdatesFragment();
            Bundle bundle = new Bundle();
            if (publishConfig != null) {
                bundle.putParcelable("publish_config", publishConfig);
            }
            postUpdatesFragment.setArguments(bundle);
            return postUpdatesFragment;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public int getFragmentLayoutId() {
        return R$layout.fragment_post_updates;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void initData() {
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.containsKey("publish_config")) {
            return;
        }
        Parcelable parcelable = arguments.getParcelable("publish_config");
        this.publishConfig = parcelable instanceof PublishConfig ? (PublishConfig) parcelable : null;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void initView(@NotNull View contentView) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        View viewFindViewById = contentView.findViewById(R$id.viewstub_normal_post);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.normalPostViewStub = (ViewStub) viewFindViewById;
        showNormalPostView();
    }

    public final void updateAIPhotoData() {
        NormalPostView normalPostView = this.normalPostView;
        if (normalPostView != null) {
            String aiPhotoPath = getAiPhotoPath();
            if (aiPhotoPath != null) {
                normalPostView.setAIPhotoPath(new MediaFile(aiPhotoPath, "image", 0, 4, null));
            }
            String aiPhotoStyleId = getAiPhotoStyleId();
            if (aiPhotoStyleId != null) {
                normalPostView.setAIPhotoStyleId(aiPhotoStyleId);
            }
        }
    }

    public final void showNormalPostView() {
        if (this.normalPostView == null) {
            ViewStub viewStub = this.normalPostViewStub;
            if (viewStub == null) {
                Intrinsics.throwUninitializedPropertyAccessException("normalPostViewStub");
                viewStub = null;
            }
            View viewInflate = viewStub.inflate();
            this.normalPostView = viewInflate instanceof NormalPostView ? (NormalPostView) viewInflate : null;
        }
        NormalPostView normalPostView = this.normalPostView;
        if (normalPostView != null) {
            PublishConfig publishConfig = this.publishConfig;
            if (publishConfig != null) {
                normalPostView.setPublishConfig(publishConfig);
            }
            String aiPhotoPath = getAiPhotoPath();
            if (aiPhotoPath != null) {
                normalPostView.setAIPhotoPath(new MediaFile(aiPhotoPath, "image", 0, 4, null));
            }
            String aiPhotoStyleId = getAiPhotoStyleId();
            if (aiPhotoStyleId != null) {
                normalPostView.setAIPhotoStyleId(aiPhotoStyleId);
            }
        }
        NormalPostView normalPostView2 = this.normalPostView;
        if (normalPostView2 != null) {
            ViewExtensionsKt.visible(normalPostView2);
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void startWork() {
        getViewModel().getPostTemplate();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    @NotNull
    /* JADX INFO: renamed from: getPageName */
    public String getWebTitle() {
        return "Page_post_exact";
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public boolean isConsumeEvent(@Nullable MotionEvent ev) {
        PostUtils postUtils = PostUtils.INSTANCE;
        NormalPostView normalPostView = this.normalPostView;
        if (!postUtils.isClickInView(normalPostView != null ? normalPostView.getEtPost() : null, ev)) {
            NormalPostView normalPostView2 = this.normalPostView;
            if (!postUtils.isClickInView(normalPostView2 != null ? normalPostView2.getFlTopic() : null, ev)) {
                NormalPostView normalPostView3 = this.normalPostView;
                if (!postUtils.isClickInView(normalPostView3 != null ? normalPostView3.getBtnPost() : null, ev)) {
                    NormalPostView normalPostView4 = this.normalPostView;
                    if (!postUtils.isClickInView(normalPostView4 != null ? normalPostView4.getCbSameSchool() : null, ev)) {
                        NormalPostView normalPostView5 = this.normalPostView;
                        if (!postUtils.isClickInView(normalPostView5 != null ? normalPostView5.getFlCreateVote() : null, ev)) {
                            NormalPostView normalPostView6 = this.normalPostView;
                            if (!postUtils.isClickInView(normalPostView6 != null ? normalPostView6.getFlEmoji() : null, ev)) {
                                NormalPostView normalPostView7 = this.normalPostView;
                                if (!postUtils.isClickInView(normalPostView7 != null ? normalPostView7.getRvMediaFiles() : null, ev)) {
                                    NormalPostView normalPostView8 = this.normalPostView;
                                    if (!postUtils.isClickInView(normalPostView8 != null ? normalPostView8.getFlAudio() : null, ev)) {
                                        NormalPostView normalPostView9 = this.normalPostView;
                                        if (!postUtils.isClickInView(normalPostView9 != null ? normalPostView9.getFlMention() : null, ev)) {
                                            return false;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return true;
    }

    public final boolean isBackPressedConfirmed() {
        ExpressionBoard expressionBoard;
        ExpressionBoard expressionBoard2;
        NormalPostView normalPostView = this.normalPostView;
        if (normalPostView != null) {
            normalPostView.onBackPressed();
        }
        NormalPostView normalPostView2 = this.normalPostView;
        if (normalPostView2 == null || (expressionBoard = normalPostView2.getExpressionBoard()) == null || !expressionBoard.isShowingBoard()) {
            return true;
        }
        NormalPostView normalPostView3 = this.normalPostView;
        if (normalPostView3 != null && (expressionBoard2 = normalPostView3.getExpressionBoard()) != null) {
            expressionBoard2.animateHide();
        }
        return false;
    }
}
