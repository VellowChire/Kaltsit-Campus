package com.tmall.campus.community.post.manager;

import android.util.Log;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProvider;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.community.post.PostViewModel;
import com.tmall.campus.p1499ui.R$string;
import com.tmall.campus.p1499ui.bean.FollowStatus;
import com.tmall.campus.p1499ui.bean.FollowType;
import com.tmall.campus.p1499ui.bean.PostAttentionResult;
import com.tmall.campus.p1499ui.enums.FollowChannal;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.community.AttentionCallback;
import com.tmall.campus.p1499ui.widget.community.AttentionEvent;
import com.tmall.campus.p1499ui.widget.dialog.NormalConfirmDialog;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AttentionManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0006\u0010\u0018\u001a\u00020\u0015J(\u0010\u0019\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001b\u001a\u00020\u001cH\u0086@¢\u0006\u0002\u0010\u001dJ \u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001b\u001a\u00020\u001cJ\b\u0010 \u001a\u00020\u0015H\u0002J\u0018\u0010!\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002R\u0016\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, m86443d2 = {"Lcom/tmall/campus/community/post/manager/AttentionManager;", "", "activity", "Landroidx/fragment/app/FragmentActivity;", "callback", "Lcom/tmall/campus/ui/widget/community/AttentionCallback;", "(Landroidx/fragment/app/FragmentActivity;Lcom/tmall/campus/ui/widget/community/AttentionCallback;)V", "attentionObserver", "Landroidx/lifecycle/Observer;", "Lcom/tmall/campus/ui/bean/PostAttentionResult;", "havanaId", "", "viewModel", "Lcom/tmall/campus/community/post/PostViewModel;", "getViewModel", "()Lcom/tmall/campus/community/post/PostViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "weakActivity", "Ljava/lang/ref/WeakReference;", "addLifecycleObserver", "", "owner", "Landroidx/lifecycle/LifecycleOwner;", AtomString.ATOM_EXT_clear, "handleAttention", "lastFollowStatus", "channal", "Lcom/tmall/campus/ui/enums/FollowChannal;", "(Ljava/lang/String;Ljava/lang/String;Lcom/tmall/campus/ui/enums/FollowChannal;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postAttention", "homepageHavanaId", "registerAttentionData", "showAttentionDialog", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nAttentionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AttentionManager.kt\ncom/tmall/campus/community/post/manager/AttentionManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,141:1\n1#2:142\n*E\n"})
public final class AttentionManager {

    @Nullable
    public Observer<PostAttentionResult> attentionObserver;

    @NotNull
    public final AttentionCallback callback;

    @Nullable
    public String havanaId;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel;

    @NotNull
    public final WeakReference<FragmentActivity> weakActivity;

    public AttentionManager(@NotNull final FragmentActivity activity, @NotNull AttentionCallback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.callback = callback;
        WeakReference<FragmentActivity> weakReference = new WeakReference<>(activity);
        this.weakActivity = weakReference;
        this.viewModel = LazyKt__LazyJVMKt.lazy(new Function0<PostViewModel>() { // from class: com.tmall.campus.community.post.manager.AttentionManager$viewModel$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final PostViewModel invoke() {
                return (PostViewModel) new ViewModelProvider(activity).get(PostViewModel.class);
            }
        });
        registerAttentionData();
        FragmentActivity fragmentActivity = weakReference.get();
        if (fragmentActivity != null) {
            addLifecycleObserver(fragmentActivity);
        }
    }

    public final PostViewModel getViewModel() {
        return (PostViewModel) this.viewModel.getValue();
    }

    public final void addLifecycleObserver(LifecycleOwner owner) {
        owner.getLifecycle().addObserver(new LifecycleObserver() { // from class: com.tmall.campus.community.post.manager.AttentionManager.addLifecycleObserver.1
            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                Log.e("AttentionManager", MessageID.onDestroy);
                AttentionManager.this.clear();
            }
        });
    }

    public final void registerAttentionData() {
        Observer<PostAttentionResult> observer = new Observer() { // from class: com.tmall.campus.community.post.manager.AttentionManager$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AttentionManager.registerAttentionData$lambda$1(this.f$0, (PostAttentionResult) obj);
            }
        };
        this.attentionObserver = observer;
        MutableLiveData<PostAttentionResult> postAttentionLiveData = getViewModel().getPostAttentionLiveData();
        FragmentActivity fragmentActivity = this.weakActivity.get();
        if (fragmentActivity == null) {
            return;
        }
        postAttentionLiveData.observe(fragmentActivity, observer);
    }

    public static final void registerAttentionData$lambda$1(AttentionManager this$0, PostAttentionResult postAttentionResult) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.callback.updateFollowView(postAttentionResult.getHavanaId(), postAttentionResult.getStatus());
        LiveEventBus.send$default(LiveEventBus.INSTANCE, new AttentionEvent(postAttentionResult.getHavanaId(), postAttentionResult.getStatus()), false, false, 4, null);
    }

    public final void postAttention(@NotNull String homepageHavanaId, @Nullable String lastFollowStatus, @NotNull FollowChannal channal) {
        Intrinsics.checkNotNullParameter(homepageHavanaId, "homepageHavanaId");
        Intrinsics.checkNotNullParameter(channal, "channal");
        this.havanaId = homepageHavanaId;
        FragmentActivity fragmentActivity = this.weakActivity.get();
        if (fragmentActivity != null) {
            CoroutineExtensionsKt.launch$default(fragmentActivity, Dispatchers.getMain(), (CoroutineStart) null, new AttentionManager$postAttention$1$1(this, homepageHavanaId, lastFollowStatus, channal, fragmentActivity, null), 2, (Object) null);
        }
    }

    @Nullable
    public final Object handleAttention(@NotNull String str, @Nullable String str2, @NotNull FollowChannal followChannal, @NotNull Continuation<? super Unit> continuation) {
        if (str2 != null) {
            if (Intrinsics.areEqual(str2, FollowStatus.UNFOLLOW.getStatus()) || Intrinsics.areEqual(str2, FollowStatus.FANS_FOLLOWED.getStatus())) {
                Object objPostAttention = getViewModel().postAttention(str, FollowType.FOLLOW.getType(), followChannal, continuation);
                if (objPostAttention == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objPostAttention;
                }
            } else if (Intrinsics.areEqual(str2, FollowStatus.FOLLOWED.getStatus()) || Intrinsics.areEqual(str2, FollowStatus.ALL_FOLLOWED.getStatus())) {
                showAttentionDialog(str, followChannal);
            }
        }
        return Unit.INSTANCE;
    }

    public final void showAttentionDialog(final String havanaId, final FollowChannal channal) {
        final FragmentActivity fragmentActivity = this.weakActivity.get();
        if (fragmentActivity != null) {
            NormalConfirmDialog normalConfirmDialogNewInstance = NormalConfirmDialog.INSTANCE.newInstance(Resource.getString(R$string.cancel_attention_dialog_title), Resource.getString(R$string.cancel_attention_dialog_content), Resource.getString(R$string.btn_positive_text), Resource.getString(R$string.btn_negative_text));
            normalConfirmDialogNewInstance.setContentGravity(17);
            normalConfirmDialogNewInstance.setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.community.post.manager.AttentionManager$showAttentionDialog$1$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    invoke(bool.booleanValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: com.tmall.campus.community.post.manager.AttentionManager$showAttentionDialog$1$1$1$1 */
                /* JADX INFO: compiled from: AttentionManager.kt */
                @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
                @DebugMetadata(m86452c = "com.tmall.campus.community.post.manager.AttentionManager$showAttentionDialog$1$1$1$1", m86453f = "AttentionManager.kt", m86454i = {}, m86455l = {128}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
                public static final class C217581 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    final /* synthetic */ FollowChannal $channal;
                    final /* synthetic */ String $havanaId;
                    int label;
                    final /* synthetic */ AttentionManager this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C217581(AttentionManager attentionManager, String str, FollowChannal followChannal, Continuation<? super C217581> continuation) {
                        super(2, continuation);
                        this.this$0 = attentionManager;
                        this.$havanaId = str;
                        this.$channal = followChannal;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @NotNull
                    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                        return new C217581(this.this$0, this.$havanaId, this.$channal, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    @Nullable
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                        return ((C217581) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            PostViewModel viewModel = this.this$0.getViewModel();
                            String str = this.$havanaId;
                            String type = FollowType.UNFOLLOW.getType();
                            FollowChannal followChannal = this.$channal;
                            this.label = 1;
                            if (viewModel.postAttention(str, type, followChannal, this) == coroutine_suspended) {
                                return coroutine_suspended;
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

                public final void invoke(boolean z) {
                    if (z) {
                        FragmentActivity activity = fragmentActivity;
                        Intrinsics.checkNotNullExpressionValue(activity, "$activity");
                        CoroutineExtensionsKt.launch$default(activity, (CoroutineContext) null, (CoroutineStart) null, new C217581(this, havanaId, channal, null), 3, (Object) null);
                    }
                }
            });
            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            normalConfirmDialogNewInstance.show(supportFragmentManager, (String) null);
        }
    }

    public final void clear() {
        Observer<PostAttentionResult> observer = this.attentionObserver;
        if (observer != null) {
            getViewModel().getPostAttentionLiveData().removeObserver(observer);
        }
    }
}
