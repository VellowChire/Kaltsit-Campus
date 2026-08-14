package com.tmall.campus.community.post.p1489ui;

import android.util.Log;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.tmall.campus.community.PostDetailUtils;
import com.tmall.campus.p1499ui.bean.PostInfo;
import com.tmall.campus.p1499ui.bean.PostUserInfo;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.DecryptUtil;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CommentItemView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.community.post.ui.CommentItemView$bindData$1$1$8$1", m86453f = "CommentItemView.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_PERFER_VIDEO}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
public final class CommentItemView$bindData$1$1$8$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ PostInfo.Comment $item;
    final /* synthetic */ String $postId;
    final /* synthetic */ String $postUserId;
    final /* synthetic */ PostInfo.Comment $this_run;
    int label;
    final /* synthetic */ CommentItemView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentItemView$bindData$1$1$8$1(CommentItemView commentItemView, PostInfo.Comment comment, String str, PostInfo.Comment comment2, String str2, Continuation<? super CommentItemView$bindData$1$1$8$1> continuation) {
        super(2, continuation);
        this.this$0 = commentItemView;
        this.$this_run = comment;
        this.$postId = str;
        this.$item = comment2;
        this.$postUserId = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new CommentItemView$bindData$1$1$8$1(this.this$0, this.$this_run, this.$postId, this.$item, this.$postUserId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((CommentItemView$bindData$1$1$8$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            PostDetailUtils postDetailUtils = PostDetailUtils.INSTANCE;
            FragmentActivity activity = this.this$0.getActivity();
            final PostInfo.Comment comment = this.$this_run;
            final String str = this.$postId;
            final PostInfo.Comment comment2 = this.$item;
            final String str2 = this.$postUserId;
            final CommentItemView commentItemView = this.this$0;
            Function0<Unit> function0 = new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$bindData$1$1$8$1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                    if (comment.getContent() != null) {
                        try {
                            CommentLongClickDialog commentLongClickDialogNewInstance = CommentLongClickDialog.INSTANCE.newInstance(str, comment2, Intrinsics.areEqual(DecryptUtil.INSTANCE.encryptUserId(UserCenter.INSTANCE.getUIDSync()), str2));
                            final CommentItemView commentItemView2 = commentItemView;
                            final PostInfo.Comment comment3 = comment2;
                            final PostInfo.Comment comment4 = comment;
                            commentLongClickDialogNewInstance.setOnDeleteClickListener(new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$bindData$1$1$8$1$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                                    commentItemView2.deleteComment(comment3.getId());
                                }
                            });
                            commentLongClickDialogNewInstance.setOnReportClickListener(new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$bindData$1$1$8$1$1$1$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                                    CommentItemView commentItemView3 = commentItemView2;
                                    PostUserInfo user = comment4.getUser();
                                    commentItemView3.reportComment(user != null ? user.getId() : null, comment3.getId());
                                }
                            });
                            commentLongClickDialogNewInstance.setOnSendFlowerListener(new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$bindData$1$1$8$1$1$1$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                                    String id;
                                    PostUserInfo user = comment4.getUser();
                                    if (user == null || (id = user.getId()) == null) {
                                        return;
                                    }
                                    PostInfo.Comment comment5 = comment3;
                                    CommentItemView commentItemView3 = commentItemView2;
                                    String id2 = comment5.getId();
                                    if (id2 != null) {
                                        commentItemView3.sendFlower(id, id2, comment5);
                                    }
                                }
                            });
                            FragmentManager supportFragmentManager = commentItemView.getActivity().getSupportFragmentManager();
                            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                            commentLongClickDialogNewInstance.show(supportFragmentManager, (String) null);
                        } catch (Exception e) {
                            Log.d("PostDetailActivity", "initAdapter: " + e.getMessage());
                        }
                    }
                }
            };
            this.label = 1;
            if (PostDetailUtils.verifyAllProcess$default(postDetailUtils, activity, false, function0, this, 2, null) == coroutine_suspended) {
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
