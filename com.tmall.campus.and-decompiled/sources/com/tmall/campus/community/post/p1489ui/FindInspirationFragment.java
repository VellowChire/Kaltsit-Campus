package com.tmall.campus.community.post.p1489ui;

import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewStub;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.fastjson.JSON;
import com.mxchip.nordicscanner.ScanResult;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.apicenter.ErrorCodeExtensionsKt;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.apicenter.bean.ErrorCode;
import com.tmall.campus.community.CommunityUtils;
import com.tmall.campus.community.DimensionExtensionsKt;
import com.tmall.campus.community.PostUtils;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.R$string;
import com.tmall.campus.community.portrait.AIPhotoUtils;
import com.tmall.campus.community.portrait.bean.InspirationResource;
import com.tmall.campus.community.portrait.p1488ui.MakeAIPhotoActivity;
import com.tmall.campus.community.post.PostViewModel;
import com.tmall.campus.community.post.adapter.FindInspirationAdapter;
import com.tmall.campus.community.post.config.PublishConfig;
import com.tmall.campus.community.post.enums.AIType;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseFragment;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.Base64Utils;
import com.tmall.campus.utils.DecryptUtil;
import com.tmall.campus.utils.JsonUtil;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: FindInspirationFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 82\u00020\u0001:\u00018B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010 \u001a\u00020\u0016H\u0016J\b\u0010!\u001a\u00020\u0010H\u0016J\b\u0010\"\u001a\u00020#H\u0016J\u0018\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0002J\u0010\u0010)\u001a\u00020#2\u0006\u0010*\u001a\u00020+H\u0016J\u000e\u0010,\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010-J\u0012\u0010.\u001a\u00020\u000e2\b\u0010/\u001a\u0004\u0018\u000100H\u0016J\u0014\u00101\u001a\u00020#2\n\b\u0002\u00102\u001a\u0004\u0018\u000103H\u0002J\b\u00104\u001a\u00020#H\u0002J\b\u00105\u001a\u00020#H\u0003J\b\u00106\u001a\u00020#H\u0016J\u0010\u00107\u001a\u00020#2\u0006\u0010'\u001a\u00020(H\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u001a\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010\u001d¨\u00069"}, m86443d2 = {"Lcom/tmall/campus/community/post/ui/FindInspirationFragment;", "Lcom/tmall/campus/ui/base/BaseFragment;", "()V", "adapter", "Lcom/tmall/campus/community/post/adapter/FindInspirationAdapter;", "aiCategoryId", "", "getAiCategoryId", "()Ljava/lang/Long;", "aiPostView", "Lcom/tmall/campus/community/post/ui/AIPostView;", "aiPostViewStub", "Landroid/view/ViewStub;", "isFirstShow", "", "postType", "", "getPostType", "()Ljava/lang/String;", "publishConfig", "Lcom/tmall/campus/community/post/config/PublishConfig;", "remainGenerateCount", "", "Ljava/lang/Integer;", "rvAiStyle", "Landroidx/recyclerview/widget/RecyclerView;", "viewModel", "Lcom/tmall/campus/community/post/PostViewModel;", "getViewModel", "()Lcom/tmall/campus/community/post/PostViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getFragmentLayoutId", "getPageName", WeexContainerFragment.KEY_INIT_DATA, "", "initRecyclerView", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "data", "Lcom/tmall/campus/community/portrait/bean/InspirationResource;", "initView", "contentView", "Landroid/view/View;", "isBackPressedConfirmed", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isConsumeEvent", "ev", "Landroid/view/MotionEvent;", "loadLocalData", "code", "Lcom/tmall/campus/apicenter/bean/ErrorCode;", "registerDataChange", "showAIPostView", "startWork", "updateView", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nFindInspirationFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FindInspirationFragment.kt\ncom/tmall/campus/community/post/ui/FindInspirationFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,241:1\n1#2:242\n252#3:243\n*S KotlinDebug\n*F\n+ 1 FindInspirationFragment.kt\ncom/tmall/campus/community/post/ui/FindInspirationFragment\n*L\n235#1:243\n*E\n"})
public final class FindInspirationFragment extends BaseFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public FindInspirationAdapter adapter;

    @Nullable
    public AIPostView aiPostView;
    public ViewStub aiPostViewStub;
    public boolean isFirstShow;

    @Nullable
    public PublishConfig publishConfig;

    @Nullable
    public Integer remainGenerateCount;
    public RecyclerView rvAiStyle;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel = LazyKt__LazyJVMKt.lazy(new Function0<PostViewModel>() { // from class: com.tmall.campus.community.post.ui.FindInspirationFragment$viewModel$2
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

    /* JADX INFO: renamed from: com.tmall.campus.community.post.ui.FindInspirationFragment$isBackPressedConfirmed$1 */
    /* JADX INFO: compiled from: FindInspirationFragment.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.post.ui.FindInspirationFragment", m86453f = "FindInspirationFragment.kt", m86454i = {}, m86455l = {236}, m86456m = "isBackPressedConfirmed", m86457n = {}, m86458s = {})
    public static final class C217901 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C217901(Continuation<? super C217901> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FindInspirationFragment.this.isBackPressedConfirmed(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PostViewModel getViewModel() {
        return (PostViewModel) this.viewModel.getValue();
    }

    private final String getPostType() {
        FragmentActivity activity = getActivity();
        PostActivity postActivity = activity instanceof PostActivity ? (PostActivity) activity : null;
        if (postActivity != null) {
            return postActivity.getPostType();
        }
        return null;
    }

    private final Long getAiCategoryId() {
        FragmentActivity activity = getActivity();
        PostActivity postActivity = activity instanceof PostActivity ? (PostActivity) activity : null;
        if (postActivity != null) {
            return postActivity.getAiCategoryId();
        }
        return null;
    }

    /* JADX INFO: compiled from: FindInspirationFragment.kt */
    @Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/community/post/ui/FindInspirationFragment$Companion;", "", "()V", "AI_WRITE_DEFAULT_DATA", "", "newInstance", "Lcom/tmall/campus/community/post/ui/FindInspirationFragment;", "publishConfig", "Lcom/tmall/campus/community/post/config/PublishConfig;", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final FindInspirationFragment newInstance(@Nullable PublishConfig publishConfig) {
            FindInspirationFragment findInspirationFragment = new FindInspirationFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("publish_config", publishConfig);
            findInspirationFragment.setArguments(bundle);
            return findInspirationFragment;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public int getFragmentLayoutId() {
        return R$layout.fragment_find_inspiration;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void initData() {
        Bundle arguments = getArguments();
        if (arguments != null && arguments.containsKey("publish_config")) {
            Parcelable parcelable = arguments.getParcelable("publish_config");
            this.publishConfig = parcelable instanceof PublishConfig ? (PublishConfig) parcelable : null;
        }
        CommunityUtils.INSTANCE.setInspirationUpdate(false);
        KVPreferences.INSTANCE.put("community_inspiration_update", Boolean.FALSE);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void initView(@NotNull View contentView) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        View viewFindViewById = contentView.findViewById(R$id.rv_ai_style);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.rvAiStyle = (RecyclerView) viewFindViewById;
        View viewFindViewById2 = contentView.findViewById(R$id.viewstub_ai_post);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.aiPostViewStub = (ViewStub) viewFindViewById2;
        if (Intrinsics.areEqual(getPostType(), Resource.getString(R$string.ai_post_type))) {
            showAIPostView();
        }
        registerDataChange();
    }

    @SuppressLint({"ObjectAnimatorBinding"})
    public final void showAIPostView() {
        if (this.aiPostView == null) {
            ViewStub viewStub = this.aiPostViewStub;
            if (viewStub == null) {
                Intrinsics.throwUninitializedPropertyAccessException("aiPostViewStub");
                viewStub = null;
            }
            View viewInflate = viewStub.inflate();
            this.aiPostView = viewInflate instanceof AIPostView ? (AIPostView) viewInflate : null;
        }
        AIPostView aIPostView = this.aiPostView;
        if (aIPostView != null) {
            aIPostView.post(new Runnable() { // from class: com.tmall.campus.community.post.ui.FindInspirationFragment$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    FindInspirationFragment.showAIPostView$lambda$2(this.f$0);
                }
            });
        }
        AIPostView aIPostView2 = this.aiPostView;
        if (aIPostView2 != null) {
            aIPostView2.setOnCloseClick(new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.FindInspirationFragment$showAIPostView$2$1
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
                    Logger.viewClick$default(Logger.INSTANCE, "Page_post", BlockEnum.AI_POST_CLOSE.getBlock(), null, 4, null);
                    RecyclerView recyclerView = this.this$0.rvAiStyle;
                    if (recyclerView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rvAiStyle");
                        recyclerView = null;
                    }
                    ViewExtensionsKt.visible(recyclerView);
                    AIPostView aIPostView3 = this.this$0.aiPostView;
                    if (aIPostView3 != null) {
                        ViewExtensionsKt.gone(aIPostView3);
                    }
                }
            });
            PublishConfig publishConfig = this.publishConfig;
            if (publishConfig != null) {
                aIPostView2.setPublishConfig(publishConfig);
            }
            if (this.isFirstShow) {
                return;
            }
            aIPostView2.setAICategoryId(getAiCategoryId());
            this.isFirstShow = true;
        }
    }

    public static final void showAIPostView$lambda$2(FindInspirationFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        AIPostView aIPostView = this$0.aiPostView;
        if (aIPostView != null) {
            Intrinsics.checkNotNull(aIPostView);
            aIPostView.setTranslationY(aIPostView.getHeight());
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this$0.aiPostView, "translationY", 0.0f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfFloat.start();
        AIPostView aIPostView2 = this$0.aiPostView;
        if (aIPostView2 != null) {
            ViewExtensionsKt.visible(aIPostView2);
        }
        RecyclerView recyclerView = this$0.rvAiStyle;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvAiStyle");
            recyclerView = null;
        }
        ViewExtensionsKt.gone(recyclerView);
    }

    private final void registerDataChange() {
        MutableLiveData<BaseResponse<InspirationResource>> inspirationLiveData = getViewModel().getInspirationLiveData();
        final Function1<BaseResponse<InspirationResource>, Unit> function1 = new Function1<BaseResponse<InspirationResource>, Unit>() { // from class: com.tmall.campus.community.post.ui.FindInspirationFragment.registerDataChange.1
            {
                super(1);
            }

            /* JADX INFO: renamed from: com.tmall.campus.community.post.ui.FindInspirationFragment$registerDataChange$1$1, reason: invalid class name */
            /* JADX INFO: compiled from: FindInspirationFragment.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.community.post.ui.FindInspirationFragment$registerDataChange$1$1", m86453f = "FindInspirationFragment.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            @SourceDebugExtension({"SMAP\nFindInspirationFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FindInspirationFragment.kt\ncom/tmall/campus/community/post/ui/FindInspirationFragment$registerDataChange$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,241:1\n1#2:242\n*E\n"})
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ BaseResponse<InspirationResource> $response;
                int label;
                final /* synthetic */ FindInspirationFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(FindInspirationFragment findInspirationFragment, BaseResponse<InspirationResource> baseResponse, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = findInspirationFragment;
                    this.$response = baseResponse;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, this.$response, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                @Nullable
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.this$0.hideLoading();
                    BaseResponse<InspirationResource> baseResponse = this.$response;
                    if (baseResponse == null) {
                        FindInspirationFragment.loadLocalData$default(this.this$0, null, 1, null);
                        return Unit.INSTANCE;
                    }
                    if (baseResponse.getIsSuccessful()) {
                        if (this.$response.getData() == null) {
                            return Unit.INSTANCE;
                        }
                        InspirationResource data = this.$response.getData();
                        if (data != null) {
                            this.this$0.updateView(data);
                        }
                    } else {
                        String message = this.$response.getMessage();
                        if (message != null) {
                            ToastUtils.showToast$default(message, 0, 2, null);
                        }
                        this.this$0.loadLocalData(this.$response.getCode());
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BaseResponse<InspirationResource> baseResponse) {
                invoke2(baseResponse);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable BaseResponse<InspirationResource> baseResponse) {
                CoroutineExtensionsKt.launch$default(FindInspirationFragment.this, Dispatchers.getMain(), (CoroutineStart) null, new AnonymousClass1(FindInspirationFragment.this, baseResponse, null), 2, (Object) null);
            }
        };
        inspirationLiveData.observe(this, new Observer() { // from class: com.tmall.campus.community.post.ui.FindInspirationFragment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FindInspirationFragment.registerDataChange$lambda$5(function1, obj);
            }
        });
    }

    public static final void registerDataChange$lambda$5(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static /* synthetic */ void loadLocalData$default(FindInspirationFragment findInspirationFragment, ErrorCode errorCode, int i, Object obj) {
        if ((i & 1) != 0) {
            errorCode = null;
        }
        findInspirationFragment.loadLocalData(errorCode);
    }

    public final void loadLocalData(ErrorCode code) {
        try {
            String strDecodeToString = Base64Utils.INSTANCE.decodeToString(ConfigUtils.readStringConfig("ai_write_default_data", ""));
            if (JsonUtil.INSTANCE.isJson(strDecodeToString)) {
                InspirationResource inspirationResource = (InspirationResource) JSON.parseObject(strDecodeToString, InspirationResource.class);
                Intrinsics.checkNotNull(inspirationResource);
                updateView(inspirationResource);
            }
        } catch (Exception e) {
            e.printStackTrace();
            if (code != null) {
                showErrorView(ErrorCodeExtensionsKt.getErrorIcon(code), ErrorCodeExtensionsKt.getErrorMsg(code), ErrorCodeExtensionsKt.getErrorTip(code), true);
            }
        }
    }

    public final void updateView(InspirationResource data) {
        int intOrNull;
        String remainingDayCanUseTimes;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        initRecyclerView(contextRequireContext, data);
        List<InspirationResource.AIPhotoItem> items = data.getItems();
        InspirationResource.AIPhotoItem aIPhotoItem = null;
        Object obj = null;
        if (items != null) {
            Iterator<T> it = items.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                InspirationResource.AIPhotoItem aIPhotoItem2 = (InspirationResource.AIPhotoItem) next;
                if (Intrinsics.areEqual(aIPhotoItem2 != null ? aIPhotoItem2.getType() : null, AIType.AI_PHOTO.getType())) {
                    obj = next;
                    break;
                }
            }
            aIPhotoItem = (InspirationResource.AIPhotoItem) obj;
        }
        if (aIPhotoItem == null || (remainingDayCanUseTimes = aIPhotoItem.getRemainingDayCanUseTimes()) == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(remainingDayCanUseTimes)) == null) {
            intOrNull = 0;
        }
        this.remainGenerateCount = intOrNull;
        KVPreferences.INSTANCE.put("residual_generate_times", intOrNull);
        FindInspirationAdapter findInspirationAdapter = this.adapter;
        if (findInspirationAdapter != null) {
            findInspirationAdapter.submitList(data.getItems());
        }
    }

    public final void initRecyclerView(final Context context, final InspirationResource data) {
        FindInspirationAdapter findInspirationAdapter = new FindInspirationAdapter();
        findInspirationAdapter.setOnGenerateListener(new Function3<String, String, String, Unit>() { // from class: com.tmall.campus.community.post.ui.FindInspirationFragment$initRecyclerView$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(String str, String str2, String str3) {
                invoke2(str, str2, str3);
                return Unit.INSTANCE;
            }

            /* JADX WARN: Removed duplicated region for block: B:33:0x007a  */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void invoke2(@NotNull String type, @NotNull String styleId, @NotNull String useTimes) {
                InspirationResource.AIPhotoStyle aIPhotoStyle;
                FragmentActivity activity;
                Object next;
                List<InspirationResource.AIPhotoStyle> subItems;
                Object next2;
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(styleId, "styleId");
                Intrinsics.checkNotNullParameter(useTimes, "useTimes");
                if (Intrinsics.areEqual(type, AIType.AI_PHOTO.getType())) {
                    List<InspirationResource.AIPhotoItem> items = data.getItems();
                    if (items != null) {
                        Iterator<T> it = items.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                            InspirationResource.AIPhotoItem aIPhotoItem = (InspirationResource.AIPhotoItem) next;
                            if (Intrinsics.areEqual(aIPhotoItem != null ? aIPhotoItem.getType() : null, type)) {
                                break;
                            }
                        }
                        InspirationResource.AIPhotoItem aIPhotoItem2 = (InspirationResource.AIPhotoItem) next;
                        if (aIPhotoItem2 == null || (subItems = aIPhotoItem2.getSubItems()) == null) {
                            aIPhotoStyle = null;
                        } else {
                            Iterator<T> it2 = subItems.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    next2 = null;
                                    break;
                                }
                                next2 = it2.next();
                                InspirationResource.AIPhotoStyle aIPhotoStyle2 = (InspirationResource.AIPhotoStyle) next2;
                                if (Intrinsics.areEqual(aIPhotoStyle2 != null ? aIPhotoStyle2.getId() : null, styleId)) {
                                    break;
                                }
                            }
                            aIPhotoStyle = (InspirationResource.AIPhotoStyle) next2;
                        }
                    }
                    this.remainGenerateCount = Integer.valueOf(AIPhotoUtils.INSTANCE.getResidualTimes());
                    Integer num = this.remainGenerateCount;
                    if (num == null || num.intValue() <= 0) {
                        ToastUtils.showToast$default(Resource.getString(R$string.ai_generate_count_exhaust), 0, 2, null);
                        return;
                    } else {
                        if (aIPhotoStyle == null || (activity = this.getActivity()) == null) {
                            return;
                        }
                        MakeAIPhotoActivity.Companion.start(activity, useTimes, aIPhotoStyle);
                        return;
                    }
                }
                if (Intrinsics.areEqual(type, AIType.AI_WRITE.getType())) {
                    Logger.viewClick$default(Logger.INSTANCE, "Page_post", BlockEnum.AI_POST_OPEN.getBlock(), null, 4, null);
                    this.showAIPostView();
                }
            }
        });
        this.adapter = findInspirationAdapter;
        RecyclerView recyclerView = this.rvAiStyle;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvAiStyle");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(context) { // from class: com.tmall.campus.community.post.ui.FindInspirationFragment$initRecyclerView$2$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollHorizontally() {
                return false;
            }
        });
        recyclerView.setAdapter(this.adapter);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.tmall.campus.community.post.ui.FindInspirationFragment$initRecyclerView$2$2
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.getItemOffsets(outRect, view, parent, state);
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                RecyclerView.Adapter adapter = parent.getAdapter();
                int itemCount = adapter != null ? adapter.getItemCount() : 0;
                if (childAdapterPosition != 0) {
                    outRect.top = DimensionExtensionsKt.getMargin12();
                }
                if (itemCount <= 1 || childAdapterPosition != itemCount - 1) {
                    return;
                }
                outRect.bottom = DimensionExtensionsKt.getMargin24();
            }
        });
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.post.ui.FindInspirationFragment$startWork$1 */
    /* JADX INFO: compiled from: FindInspirationFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.post.ui.FindInspirationFragment$startWork$1", m86453f = "FindInspirationFragment.kt", m86454i = {}, m86455l = {224}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nFindInspirationFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FindInspirationFragment.kt\ncom/tmall/campus/community/post/ui/FindInspirationFragment$startWork$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,241:1\n1#2:242\n*E\n"})
    public static final class C217921 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C217921(Continuation<? super C217921> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return FindInspirationFragment.this.new C217921(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C217921) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BaseFragment.showLoading$default(FindInspirationFragment.this, null, null, null, null, null, null, null, ScanResult.TX_POWER_NOT_PRESENT, null);
                String strEncryptUserId = DecryptUtil.INSTANCE.encryptUserId(AppInfo.INSTANCE.getUtdid());
                if (strEncryptUserId != null) {
                    PostViewModel viewModel = FindInspirationFragment.this.getViewModel();
                    this.label = 1;
                    if (viewModel.getFindInspirationData(strEncryptUserId, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void startWork() {
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C217921(null), 2, (Object) null);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public boolean isConsumeEvent(@Nullable MotionEvent ev) {
        PostUtils postUtils = PostUtils.INSTANCE;
        AIPostView aIPostView = this.aiPostView;
        if (!postUtils.isClickInView(aIPostView != null ? aIPostView.getFlTopic() : null, ev)) {
            AIPostView aIPostView2 = this.aiPostView;
            if (!postUtils.isClickInView(aIPostView2 != null ? aIPostView2.getBtnPost() : null, ev)) {
                AIPostView aIPostView3 = this.aiPostView;
                if (!postUtils.isClickInView(aIPostView3 != null ? aIPostView3.getCbSameSchool() : null, ev)) {
                    AIPostView aIPostView4 = this.aiPostView;
                    if (!postUtils.isClickInView(aIPostView4 != null ? aIPostView4.getLlStyle() : null, ev)) {
                        AIPostView aIPostView5 = this.aiPostView;
                        if (!postUtils.isClickInView(aIPostView5 != null ? aIPostView5.getRvMediaFilesFirst() : null, ev)) {
                            AIPostView aIPostView6 = this.aiPostView;
                            if (!postUtils.isClickInView(aIPostView6 != null ? aIPostView6.getRvMediaFilesSecond() : null, ev)) {
                                return false;
                            }
                        }
                    }
                }
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object isBackPressedConfirmed(@NotNull Continuation<? super Boolean> continuation) {
        C217901 c217901;
        if (continuation instanceof C217901) {
            c217901 = (C217901) continuation;
            int i = c217901.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c217901.label = i - Integer.MIN_VALUE;
            } else {
                c217901 = new C217901(continuation);
            }
        }
        Object objIsBackPressedConfirmed = c217901.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c217901.label;
        boolean z = false;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objIsBackPressedConfirmed);
            AIPostView aIPostView = this.aiPostView;
            if (aIPostView != null) {
                aIPostView.onBackPressed();
            }
            AIPostView aIPostView2 = this.aiPostView;
            if (aIPostView2 == null || aIPostView2.getVisibility() != 0) {
                z = true;
            } else {
                AIPostView aIPostView3 = this.aiPostView;
                if (aIPostView3 != null) {
                    c217901.label = 1;
                    objIsBackPressedConfirmed = aIPostView3.isBackPressedConfirmed(c217901);
                    if (objIsBackPressedConfirmed == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return Boxing.boxBoolean(z);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objIsBackPressedConfirmed);
        if (((Boolean) objIsBackPressedConfirmed).booleanValue()) {
        }
        return Boxing.boxBoolean(z);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    @NotNull
    /* JADX INFO: renamed from: getPageName */
    public String getWebTitle() {
        return "page_post_inspiration";
    }
}
