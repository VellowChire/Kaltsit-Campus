package com.tmall.campus.p1499ui.widget.community;

import android.content.Context;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.anythink.core.p212d.p214b.C5255e;
import com.luck.picture.lib.entity.LocalMedia;
import com.tmall.campus.p1499ui.bean.PostInfo;
import com.tmall.campus.p1499ui.bean.PurchasePostInfo;
import com.tmall.campus.p1499ui.enums.FollowChannal;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ICommunityProvider.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J9\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0004H&¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0010\u0010\u0019\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0018\u00010\u0017H&¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010!\u001a\u00020\u000f2\u0010\u0010 \u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001f\u0018\u00010\u0017H&¢\u0006\u0004\b!\u0010\"J2\u0010&\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00042\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000f0$H¦@¢\u0006\u0004\b&\u0010'J3\u0010*\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010(2\u000e\u0010)\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010$H&¢\u0006\u0004\b*\u0010+J?\u00104\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020,2\u0006\u0010.\u001a\u00020-2\u0016\u00102\u001a\u0012\u0012\u0004\u0012\u0002000/j\b\u0012\u0004\u0012\u000200`12\u0006\u00103\u001a\u00020\u001fH&¢\u0006\u0004\b4\u00105JW\u0010?\u001a\u00020\u000f2\u0006\u00107\u001a\u0002062\u0006\u00108\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u00109\u001a\u00020\u00042\u0006\u0010:\u001a\u00020\u00042\u0006\u0010;\u001a\u00020\u00042\u0016\b\u0002\u0010>\u001a\u0010\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020\u000f\u0018\u00010<H&¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\u001aH&¢\u0006\u0004\bA\u0010BJ%\u0010F\u001a\u00020\u000f\"\u0004\b\u0000\u0010C2\u0006\u0010D\u001a\u00020\u00042\u0006\u0010E\u001a\u00028\u0000H&¢\u0006\u0004\bF\u0010GJ\u001f\u0010H\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010C2\u0006\u0010D\u001a\u00020\u0004H&¢\u0006\u0004\bH\u0010IJ\u0019\u0010J\u001a\u00020\u001a2\b\u0010D\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\bJ\u0010K¨\u0006L"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/community/ICommunityProvider;", "", "", "categoryId", "", "getAIPostCategory", "(J)Ljava/lang/String;", "Landroidx/fragment/app/FragmentActivity;", "activity", "Lcom/tmall/campus/ui/widget/community/AttentionCallback;", "callback", "homepageHavanaId", "lastFollowStatus", "Lcom/tmall/campus/ui/enums/FollowChannal;", "scene", "", "postAttentionManager", "(Landroidx/fragment/app/FragmentActivity;Lcom/tmall/campus/ui/widget/community/AttentionCallback;Ljava/lang/String;Ljava/lang/String;Lcom/tmall/campus/ui/enums/FollowChannal;)V", "postId", "voteId", "voteOptionId", "postVoteManager", "(Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "Lcom/tmall/campus/ui/bean/PostInfo$VoteOptions;", "voteOptions", "", "isAllowVote", "(Ljava/util/List;)Ljava/lang/Boolean;", "postShowUpgrade", "(Landroidx/fragment/app/FragmentActivity;)V", "Lcom/tmall/campus/ui/bean/PostInfo;", "list", "sendPostDetailMessage", "(Ljava/util/List;)V", "bizType", "Lkotlin/Function0;", "listener", "checkSendFlower", "(Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "action", "checkAuthentication", "(Landroidx/fragment/app/FragmentActivity;Landroid/taobao/windvane/jsbridge/WVCallBackContext;Lkotlin/jvm/functions/Function0;)V", "Landroid/content/Context;", "", "position", "Ljava/util/ArrayList;", "Lcom/luck/picture/lib/entity/LocalMedia;", "Lkotlin/collections/ArrayList;", "mediaList", "postInfo", "previewPic", "(Landroid/content/Context;ILjava/util/ArrayList;Lcom/tmall/campus/ui/bean/PostInfo;)V", "Landroidx/fragment/app/FragmentManager;", "supportFragmentManager", "havanId", "title", "purchasedCount", C5255e.a.f18114h, "Lkotlin/Function1;", "Lcom/tmall/campus/ui/bean/PurchasePostInfo;", "onPurchaseSuccessListener", "confirmPurchaseDialog", "(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "isCacheOpen", "()Z", "T", "key", "obj", "putCache", "(Ljava/lang/String;Ljava/lang/Object;)V", "getCache", "(Ljava/lang/String;)Ljava/lang/Object;", "hasCache", "(Ljava/lang/String;)Z", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public interface ICommunityProvider {
    void checkAuthentication(@NotNull FragmentActivity activity, @Nullable WVCallBackContext callback, @Nullable Function0<Unit> action);

    @Nullable
    Object checkSendFlower(@NotNull FragmentActivity fragmentActivity, @Nullable String str, @NotNull Function0<Unit> function0, @NotNull Continuation<? super Unit> continuation);

    void confirmPurchaseDialog(@NotNull FragmentManager supportFragmentManager, @NotNull String havanId, @NotNull String postId, @NotNull String title, @NotNull String purchasedCount, @NotNull String price, @Nullable Function1<? super PurchasePostInfo, Unit> onPurchaseSuccessListener);

    @Nullable
    String getAIPostCategory(long categoryId);

    @Nullable
    <T> T getCache(@NotNull String key);

    boolean hasCache(@Nullable String key);

    @Nullable
    Boolean isAllowVote(@Nullable List<PostInfo.VoteOptions> voteOptions);

    boolean isCacheOpen();

    void postAttentionManager(@NotNull FragmentActivity activity, @NotNull AttentionCallback callback, @NotNull String homepageHavanaId, @Nullable String lastFollowStatus, @NotNull FollowChannal scene);

    void postShowUpgrade(@NotNull FragmentActivity activity);

    void postVoteManager(@NotNull FragmentActivity activity, @NotNull String postId, @NotNull String voteId, @NotNull String voteOptionId);

    void previewPic(@NotNull Context activity, int position, @NotNull ArrayList<LocalMedia> mediaList, @NotNull PostInfo postInfo);

    <T> void putCache(@NotNull String key, T obj);

    void sendPostDetailMessage(@Nullable List<PostInfo> list);

    /* JADX INFO: compiled from: ICommunityProvider.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ Object checkSendFlower$default(ICommunityProvider iCommunityProvider, FragmentActivity fragmentActivity, String str, Function0 function0, Continuation continuation, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkSendFlower");
            }
            if ((i & 2) != 0) {
                str = null;
            }
            return iCommunityProvider.checkSendFlower(fragmentActivity, str, function0, continuation);
        }
    }
}
