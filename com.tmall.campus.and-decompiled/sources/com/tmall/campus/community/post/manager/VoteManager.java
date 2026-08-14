package com.tmall.campus.community.post.manager;

import android.util.Log;
import androidx.fragment.app.FragmentActivity;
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
import com.tmall.campus.p1499ui.bean.PostInfo;
import com.tmall.campus.p1499ui.bean.PostVoteResult;
import com.tmall.campus.p1499ui.widget.community.VoteEvent;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: VoteManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000  2\u00020\u0001:\u0001 B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0006\u0010\u0014\u001a\u00020\u0011J\u0018\u0010\u0015\u001a\u00020\u00162\u0010\u0010\u0017\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\u0018J\u001e\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001cJ\b\u0010\u001f\u001a\u00020\u0011H\u0002R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, m86443d2 = {"Lcom/tmall/campus/community/post/manager/VoteManager;", "", "activity", "Landroidx/fragment/app/FragmentActivity;", "(Landroidx/fragment/app/FragmentActivity;)V", "viewModel", "Lcom/tmall/campus/community/post/PostViewModel;", "getViewModel", "()Lcom/tmall/campus/community/post/PostViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "voteObserver", "Landroidx/lifecycle/Observer;", "Lcom/tmall/campus/ui/bean/PostVoteResult;", "weakActivity", "Ljava/lang/ref/WeakReference;", "addLifecycleObserver", "", "owner", "Landroidx/lifecycle/LifecycleOwner;", AtomString.ATOM_EXT_clear, "isAllowVote", "", "list", "", "Lcom/tmall/campus/ui/bean/PostInfo$VoteOptions;", "postVote", "postId", "", "voteId", "voteOptionId", "registerVoteData", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nVoteManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VoteManager.kt\ncom/tmall/campus/community/post/manager/VoteManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,103:1\n1#2:104\n1855#3,2:105\n*S KotlinDebug\n*F\n+ 1 VoteManager.kt\ncom/tmall/campus/community/post/manager/VoteManager\n*L\n91#1:105,2\n*E\n"})
public final class VoteManager {

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel;

    @Nullable
    public Observer<PostVoteResult> voteObserver;

    @NotNull
    public final WeakReference<FragmentActivity> weakActivity;

    public VoteManager(@NotNull final FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        WeakReference<FragmentActivity> weakReference = new WeakReference<>(activity);
        this.weakActivity = weakReference;
        this.viewModel = LazyKt__LazyJVMKt.lazy(new Function0<PostViewModel>() { // from class: com.tmall.campus.community.post.manager.VoteManager$viewModel$2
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
        registerVoteData();
        FragmentActivity fragmentActivity = weakReference.get();
        if (fragmentActivity != null) {
            addLifecycleObserver(fragmentActivity);
        }
    }

    public final PostViewModel getViewModel() {
        return (PostViewModel) this.viewModel.getValue();
    }

    public final void addLifecycleObserver(LifecycleOwner owner) {
        owner.getLifecycle().addObserver(new LifecycleObserver() { // from class: com.tmall.campus.community.post.manager.VoteManager.addLifecycleObserver.1
            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                Log.e("VoteManager", MessageID.onDestroy);
                VoteManager.this.clear();
            }
        });
    }

    public final void registerVoteData() {
        Observer<PostVoteResult> observer = new Observer() { // from class: com.tmall.campus.community.post.manager.VoteManager$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                VoteManager.registerVoteData$lambda$1((PostVoteResult) obj);
            }
        };
        this.voteObserver = observer;
        MutableLiveData<PostVoteResult> postVoteLiveData = getViewModel().getPostVoteLiveData();
        FragmentActivity fragmentActivity = this.weakActivity.get();
        if (fragmentActivity == null) {
            return;
        }
        postVoteLiveData.observe(fragmentActivity, observer);
    }

    public static final void registerVoteData$lambda$1(PostVoteResult postVoteResult) {
        LiveEventBus.send$default(LiveEventBus.INSTANCE, new VoteEvent(postVoteResult.getPostId(), postVoteResult.getVoteId(), postVoteResult.getVoteOptionId()), false, false, 4, null);
    }

    public final void postVote(@NotNull String postId, @NotNull String voteId, @NotNull String voteOptionId) {
        Intrinsics.checkNotNullParameter(postId, "postId");
        Intrinsics.checkNotNullParameter(voteId, "voteId");
        Intrinsics.checkNotNullParameter(voteOptionId, "voteOptionId");
        FragmentActivity fragmentActivity = this.weakActivity.get();
        if (fragmentActivity != null) {
            CoroutineExtensionsKt.launch$default(fragmentActivity, Dispatchers.getMain(), (CoroutineStart) null, new VoteManager$postVote$1$1(this, postId, voteId, voteOptionId, fragmentActivity, null), 2, (Object) null);
        }
    }

    public final boolean isAllowVote(@Nullable List<PostInfo.VoteOptions> list) {
        Unit unit;
        String userVoted;
        if (list != null) {
            for (PostInfo.VoteOptions voteOptions : list) {
                if (voteOptions != null && (userVoted = voteOptions.getUserVoted()) != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(userVoted), Boolean.TRUE)) {
                    return false;
                }
            }
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        return unit != null;
    }

    public final void clear() {
        Observer<PostVoteResult> observer = this.voteObserver;
        if (observer != null) {
            getViewModel().getPostVoteLiveData().removeObserver(observer);
        }
    }
}
