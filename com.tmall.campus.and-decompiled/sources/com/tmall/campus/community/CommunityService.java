package com.tmall.campus.community;

import android.content.Context;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.anythink.core.p212d.p214b.C5255e;
import com.didi.drouter.annotation.Service;
import com.luck.picture.lib.entity.LocalMedia;
import com.tmall.campus.community.community.p1487ui.PostMediaDetailFragment;
import com.tmall.campus.community.post.PostDetailCacheHelper;
import com.tmall.campus.community.post.manager.AttentionManager;
import com.tmall.campus.community.post.manager.VoteManager;
import com.tmall.campus.community.post.widget.ConfirmPurchaseDialog;
import com.tmall.campus.p1499ui.bean.PostInfo;
import com.tmall.campus.p1499ui.bean.PurchasePostInfo;
import com.tmall.campus.p1499ui.enums.FollowChannal;
import com.tmall.campus.p1499ui.widget.community.AttentionCallback;
import com.tmall.campus.p1499ui.widget.community.ICommunityProvider;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CommunityService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Service(function = {ICommunityProvider.class})
@Metadata(m86442d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\bR\u0010SJ\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J9\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0010\u0010\u0019\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010!\u001a\u00020\u000f2\u0010\u0010 \u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001f\u0018\u00010\u0017H\u0016¢\u0006\u0004\b!\u0010\"J0\u0010&\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00072\b\u0010#\u001a\u0004\u0018\u00010\u00042\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000f0$H\u0096@¢\u0006\u0004\b&\u0010'J1\u0010*\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010(2\u000e\u0010)\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010$H\u0016¢\u0006\u0004\b*\u0010+J?\u00104\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020,2\u0006\u0010.\u001a\u00020-2\u0016\u00102\u001a\u0012\u0012\u0004\u0012\u0002000/j\b\u0012\u0004\u0012\u000200`12\u0006\u00103\u001a\u00020\u001fH\u0016¢\u0006\u0004\b4\u00105JU\u0010?\u001a\u00020\u000f2\u0006\u00107\u001a\u0002062\u0006\u00108\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u00109\u001a\u00020\u00042\u0006\u0010:\u001a\u00020\u00042\u0006\u0010;\u001a\u00020\u00042\u0014\u0010>\u001a\u0010\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020\u000f\u0018\u00010<H\u0016¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\u001aH\u0016¢\u0006\u0004\bA\u0010BJ%\u0010F\u001a\u00020\u000f\"\u0004\b\u0000\u0010C2\u0006\u0010D\u001a\u00020\u00042\u0006\u0010E\u001a\u00028\u0000H\u0016¢\u0006\u0004\bF\u0010GJ\u001f\u0010H\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010C2\u0006\u0010D\u001a\u00020\u0004H\u0016¢\u0006\u0004\bH\u0010IJ\u0019\u0010J\u001a\u00020\u001a2\b\u0010D\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\bJ\u0010KR\u0018\u0010M\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010P\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010Q¨\u0006T"}, m86443d2 = {"Lcom/tmall/campus/community/CommunityService;", "Lcom/tmall/campus/ui/widget/community/ICommunityProvider;", "", "categoryId", "", "getAIPostCategory", "(J)Ljava/lang/String;", "Landroidx/fragment/app/FragmentActivity;", "activity", "Lcom/tmall/campus/ui/widget/community/AttentionCallback;", "callback", "homepageHavanaId", "lastFollowStatus", "Lcom/tmall/campus/ui/enums/FollowChannal;", "scene", "", "postAttentionManager", "(Landroidx/fragment/app/FragmentActivity;Lcom/tmall/campus/ui/widget/community/AttentionCallback;Ljava/lang/String;Ljava/lang/String;Lcom/tmall/campus/ui/enums/FollowChannal;)V", "postId", "voteId", "voteOptionId", "postVoteManager", "(Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "Lcom/tmall/campus/ui/bean/PostInfo$VoteOptions;", "voteOptions", "", "isAllowVote", "(Ljava/util/List;)Ljava/lang/Boolean;", "postShowUpgrade", "(Landroidx/fragment/app/FragmentActivity;)V", "Lcom/tmall/campus/ui/bean/PostInfo;", "list", "sendPostDetailMessage", "(Ljava/util/List;)V", "bizType", "Lkotlin/Function0;", "listener", "checkSendFlower", "(Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "action", "checkAuthentication", "(Landroidx/fragment/app/FragmentActivity;Landroid/taobao/windvane/jsbridge/WVCallBackContext;Lkotlin/jvm/functions/Function0;)V", "Landroid/content/Context;", "", "position", "Ljava/util/ArrayList;", "Lcom/luck/picture/lib/entity/LocalMedia;", "Lkotlin/collections/ArrayList;", "mediaList", "postInfo", "previewPic", "(Landroid/content/Context;ILjava/util/ArrayList;Lcom/tmall/campus/ui/bean/PostInfo;)V", "Landroidx/fragment/app/FragmentManager;", "supportFragmentManager", "havanId", "title", "purchasedCount", C5255e.a.f18114h, "Lkotlin/Function1;", "Lcom/tmall/campus/ui/bean/PurchasePostInfo;", "onPurchaseSuccessListener", "confirmPurchaseDialog", "(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "isCacheOpen", "()Z", "T", "key", "obj", "putCache", "(Ljava/lang/String;Ljava/lang/Object;)V", "getCache", "(Ljava/lang/String;)Ljava/lang/Object;", "hasCache", "(Ljava/lang/String;)Z", "Lcom/tmall/campus/community/post/manager/AttentionManager;", "manager", "Lcom/tmall/campus/community/post/manager/AttentionManager;", "Lcom/tmall/campus/community/post/manager/VoteManager;", "voteManager", "Lcom/tmall/campus/community/post/manager/VoteManager;", "<init>", "()V", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class CommunityService implements ICommunityProvider {

    @Nullable
    public AttentionManager manager;

    @Nullable
    public VoteManager voteManager;

    @Override // com.tmall.campus.p1499ui.widget.community.ICommunityProvider
    @Nullable
    public String getAIPostCategory(long categoryId) {
        return PostUtils.INSTANCE.getAIPostCategory(categoryId);
    }

    @Override // com.tmall.campus.p1499ui.widget.community.ICommunityProvider
    public void postAttentionManager(@NotNull FragmentActivity activity, @NotNull AttentionCallback callback, @NotNull String homepageHavanaId, @Nullable String lastFollowStatus, @NotNull FollowChannal scene) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(homepageHavanaId, "homepageHavanaId");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (this.manager == null) {
            this.manager = new AttentionManager(activity, callback);
        }
        AttentionManager attentionManager = this.manager;
        if (attentionManager != null) {
            attentionManager.postAttention(homepageHavanaId, lastFollowStatus, scene);
        }
    }

    @Override // com.tmall.campus.p1499ui.widget.community.ICommunityProvider
    public void postVoteManager(@NotNull FragmentActivity activity, @NotNull String postId, @NotNull String voteId, @NotNull String voteOptionId) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(postId, "postId");
        Intrinsics.checkNotNullParameter(voteId, "voteId");
        Intrinsics.checkNotNullParameter(voteOptionId, "voteOptionId");
        if (this.voteManager == null) {
            this.voteManager = new VoteManager(activity);
        }
        VoteManager voteManager = this.voteManager;
        if (voteManager != null) {
            voteManager.postVote(postId, voteId, voteOptionId);
        }
    }

    @Override // com.tmall.campus.p1499ui.widget.community.ICommunityProvider
    @Nullable
    public Boolean isAllowVote(@Nullable List<PostInfo.VoteOptions> voteOptions) {
        VoteManager voteManager = this.voteManager;
        if (voteManager != null) {
            return Boolean.valueOf(voteManager.isAllowVote(voteOptions));
        }
        return null;
    }

    @Override // com.tmall.campus.p1499ui.widget.community.ICommunityProvider
    public void postShowUpgrade(@NotNull FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        PostDetailUtils.INSTANCE.showUpgrade(activity);
    }

    @Override // com.tmall.campus.p1499ui.widget.community.ICommunityProvider
    public void sendPostDetailMessage(@Nullable List<PostInfo> list) {
        PostDetailHandler.INSTANCE.sendPostDetailMessage(list);
    }

    @Override // com.tmall.campus.p1499ui.widget.community.ICommunityProvider
    @Nullable
    public Object checkSendFlower(@NotNull FragmentActivity fragmentActivity, @Nullable String str, @NotNull Function0<Unit> function0, @NotNull Continuation<? super Unit> continuation) {
        Object objCheckSendFlower = PostUtils.INSTANCE.checkSendFlower(fragmentActivity, str, function0, continuation);
        return objCheckSendFlower == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCheckSendFlower : Unit.INSTANCE;
    }

    @Override // com.tmall.campus.p1499ui.widget.community.ICommunityProvider
    public void checkAuthentication(@NotNull FragmentActivity activity, @Nullable WVCallBackContext callback, @Nullable Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        CommunityUserUtils.INSTANCE.checkAuthentication(activity, callback, action);
    }

    @Override // com.tmall.campus.p1499ui.widget.community.ICommunityProvider
    public void previewPic(@NotNull Context activity, int position, @NotNull ArrayList<LocalMedia> mediaList, @NotNull PostInfo postInfo) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(mediaList, "mediaList");
        Intrinsics.checkNotNullParameter(postInfo, "postInfo");
        PostMediaDetailFragment.INSTANCE.newInstance(activity, position, mediaList, postInfo);
    }

    @Override // com.tmall.campus.p1499ui.widget.community.ICommunityProvider
    public void confirmPurchaseDialog(@NotNull FragmentManager supportFragmentManager, @NotNull String havanId, @NotNull String postId, @NotNull String title, @NotNull String purchasedCount, @NotNull String price, @Nullable Function1<? super PurchasePostInfo, Unit> onPurchaseSuccessListener) {
        Intrinsics.checkNotNullParameter(supportFragmentManager, "supportFragmentManager");
        Intrinsics.checkNotNullParameter(havanId, "havanId");
        Intrinsics.checkNotNullParameter(postId, "postId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(purchasedCount, "purchasedCount");
        Intrinsics.checkNotNullParameter(price, "price");
        ConfirmPurchaseDialog.INSTANCE.newInstance(havanId, postId, title, purchasedCount, price, onPurchaseSuccessListener).show(supportFragmentManager, (String) null);
    }

    @Override // com.tmall.campus.p1499ui.widget.community.ICommunityProvider
    public boolean isCacheOpen() {
        return PostDetailCacheHelper.INSTANCE.isDiskCacheOpen();
    }

    @Override // com.tmall.campus.p1499ui.widget.community.ICommunityProvider
    public <T> void putCache(@NotNull String key, T obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        PostDetailCacheHelper.INSTANCE.put(key, obj);
    }

    @Override // com.tmall.campus.p1499ui.widget.community.ICommunityProvider
    @Nullable
    public <T> T getCache(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (T) PostDetailCacheHelper.INSTANCE.getObject(key);
    }

    @Override // com.tmall.campus.p1499ui.widget.community.ICommunityProvider
    public boolean hasCache(@Nullable String key) {
        return PostDetailCacheHelper.INSTANCE.hasCacheForKey(key);
    }
}
