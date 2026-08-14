package com.tmall.campus.p1499ui.widget.community;

import androidx.fragment.app.FragmentActivity;
import com.alibaba.fastjson.JSON;
import com.didi.drouter.api.DRouter;
import com.tmall.campus.p1499ui.bean.PostInfo;
import com.tmall.campus.p1499ui.bean.PostUserInfo;
import com.tmall.campus.p1499ui.enums.CommunitySourceType;
import com.tmall.campus.route.share.ICipherShare;
import com.tmall.campus.route.share.PostVote;
import com.tmall.campus.route.share.ShareCoverType;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PostShareHelper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/community/PostShareHelper;", "", "activity", "Landroidx/fragment/app/FragmentActivity;", "postInfo", "Lcom/tmall/campus/ui/bean/PostInfo;", "(Landroidx/fragment/app/FragmentActivity;Lcom/tmall/campus/ui/bean/PostInfo;)V", "onSharePost", "Lkotlinx/coroutines/Job;", "Companion", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class PostShareHelper {

    @NotNull
    public final FragmentActivity activity;

    @NotNull
    public final PostInfo postInfo;

    public PostShareHelper(@NotNull FragmentActivity activity, @NotNull PostInfo postInfo) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(postInfo, "postInfo");
        this.activity = activity;
        this.postInfo = postInfo;
    }

    /* JADX INFO: renamed from: com.tmall.campus.ui.widget.community.PostShareHelper$onSharePost$1 */
    /* JADX INFO: compiled from: PostShareHelper.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ui.widget.community.PostShareHelper$onSharePost$1", m86453f = "PostShareHelper.kt", m86454i = {}, m86455l = {53}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C229101 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C229101(Continuation<? super C229101> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return PostShareHelper.this.new C229101(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C229101) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            String type;
            PostInfo.MediaInfo mediaInfo;
            PostVote postVote;
            PostInfo.MediaInfo mediaInfo2;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ICipherShare iCipherShare = (ICipherShare) DRouter.build(ICipherShare.class).getService(new Object[0]);
                if (iCipherShare == null) {
                    return Unit.INSTANCE;
                }
                HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.m86450to("postId", PostShareHelper.this.postInfo.getId()));
                String str = "tmallcampus://post/detail?postId=" + PostShareHelper.this.postInfo.getId();
                StringBuilder sb = new StringBuilder();
                sb.append("tmallcampus://votetopic/detail?postId=");
                sb.append(PostShareHelper.this.postInfo.getId());
                sb.append("&topicId=");
                PostInfo.PostVote postVote2 = PostShareHelper.this.postInfo.getPostVote();
                sb.append(postVote2 != null ? postVote2.getActTopicId() : null);
                String string = sb.toString();
                List<PostInfo.MediaInfo> mediaList = PostShareHelper.this.postInfo.getMediaList();
                if (!Intrinsics.areEqual((mediaList == null || (mediaInfo2 = (PostInfo.MediaInfo) CollectionsKt___CollectionsKt.getOrNull(mediaList, 0)) == null) ? null : mediaInfo2.getType(), CommunitySourceType.VID.getType())) {
                    List<PostInfo.MediaInfo> mediaList2 = PostShareHelper.this.postInfo.getMediaList();
                    if (Intrinsics.areEqual((mediaList2 == null || (mediaInfo = (PostInfo.MediaInfo) CollectionsKt___CollectionsKt.getOrNull(mediaList2, 0)) == null) ? null : mediaInfo.getType(), CommunitySourceType.IMG.getType())) {
                        type = ShareCoverType.IMAGE.getType();
                    } else {
                        type = ShareCoverType.DEFAULT.getType();
                    }
                } else {
                    type = ShareCoverType.VIDEO.getType();
                }
                String str2 = type;
                PostInfo.PostVote postVote3 = PostShareHelper.this.postInfo.getPostVote();
                String actTopicId = postVote3 != null ? postVote3.getActTopicId() : null;
                if (actTopicId == null || StringsKt__StringsJVMKt.isBlank(actTopicId)) {
                    postVote = null;
                } else {
                    PostInfo.PostVote postVote4 = PostShareHelper.this.postInfo.getPostVote();
                    String voteId = postVote4 != null ? postVote4.getVoteId() : null;
                    PostInfo.PostVote postVote5 = PostShareHelper.this.postInfo.getPostVote();
                    String voteOptionId = postVote5 != null ? postVote5.getVoteOptionId() : null;
                    PostInfo.PostVote postVote6 = PostShareHelper.this.postInfo.getPostVote();
                    String totalVotedTimes = postVote6 != null ? postVote6.getTotalVotedTimes() : null;
                    PostInfo.PostVote postVote7 = PostShareHelper.this.postInfo.getPostVote();
                    String voteBeginTime = postVote7 != null ? postVote7.getVoteBeginTime() : null;
                    PostInfo.PostVote postVote8 = PostShareHelper.this.postInfo.getPostVote();
                    String voteEndTime = postVote8 != null ? postVote8.getVoteEndTime() : null;
                    PostInfo.PostVote postVote9 = PostShareHelper.this.postInfo.getPostVote();
                    String actStageIdx = postVote9 != null ? postVote9.getActStageIdx() : null;
                    PostInfo.PostVote postVote10 = PostShareHelper.this.postInfo.getPostVote();
                    String actTopicId2 = postVote10 != null ? postVote10.getActTopicId() : null;
                    PostInfo.PostVote postVote11 = PostShareHelper.this.postInfo.getPostVote();
                    postVote = new PostVote(voteId, voteOptionId, totalVotedTimes, voteBeginTime, voteEndTime, actStageIdx, actTopicId2, postVote11 != null ? postVote11.getActType() : null, string);
                }
                FragmentActivity fragmentActivity = PostShareHelper.this.activity;
                String jSONString = JSON.toJSONString(mapHashMapOf);
                PostUserInfo user = PostShareHelper.this.postInfo.getUser();
                String id = user != null ? user.getId() : null;
                PostUserInfo user2 = PostShareHelper.this.postInfo.getUser();
                String campusNickName = user2 != null ? user2.getCampusNickName() : null;
                PostUserInfo user3 = PostShareHelper.this.postInfo.getUser();
                String avatarUrl = user3 != null ? user3.getAvatarUrl() : null;
                String id2 = PostShareHelper.this.postInfo.getId();
                this.label = 1;
                if (iCipherShare.sharePanel(fragmentActivity, "DZ_POST_SHARE", str, jSONString, "{\"source\":\"dz_post_share\"}", str2, id, campusNickName, avatarUrl, id2, postVote, this) == coroutine_suspended) {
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

    @NotNull
    public final Job onSharePost() {
        return CoroutineExtensionsKt.launch$default(this.activity, Dispatchers.getIO(), (CoroutineStart) null, new C229101(null), 2, (Object) null);
    }
}
