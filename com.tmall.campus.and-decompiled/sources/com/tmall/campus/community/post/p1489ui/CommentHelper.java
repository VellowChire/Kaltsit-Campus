package com.tmall.campus.community.post.p1489ui;

import android.annotation.SuppressLint;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import androidx.annotation.Keep;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.alibaba.fastjson.JSON;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.common.MUSConstants;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.community.PostDetailUtils;
import com.tmall.campus.community.post.AudioUtil;
import com.tmall.campus.community.post.bean.CustomPostLocalRequest;
import com.tmall.campus.fileuploader.FileUploader;
import com.tmall.campus.fileuploader.OssResult;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.bean.CommentOnResult;
import com.tmall.campus.p1499ui.bean.MentionUser;
import com.tmall.campus.p1499ui.bean.PostInfo;
import com.tmall.campus.p1499ui.bean.PostUserInfo;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.enums.CommunitySourceType;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.common.community.InputCommentDialog;
import com.tmall.common.community.R$string;
import com.tmall.common.community.mention.MentionManager;
import com.tmall.common.community.mention.MentionUserInfo;
import com.tmall.common.community.mention.p1503ui.MentionUserDialog;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CommentHelper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001&B4\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012%\b\u0002\u0010\u0004\u001a\u001f\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005¢\u0006\u0002\u0010\u000bJI\u0010\f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0002\u0010\u0013J\u000e\u0010\u0014\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006J\u0010\u0010\u0015\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\u001a\u0010\u0015\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0018J(\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u001b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0018H\u0007J\u0010\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u001a\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010 \u001a\u00020!H\u0002J\u0018\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010$\u001a\u00020\u0006H\u0082@¢\u0006\u0002\u0010%R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010\u0004\u001a\u001f\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, m86443d2 = {"Lcom/tmall/campus/community/post/ui/CommentHelper;", "", "activity", "Landroidx/fragment/app/FragmentActivity;", "onSuccess", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "postId", "", "(Landroidx/fragment/app/FragmentActivity;Lkotlin/jvm/functions/Function1;)V", "commentOn", "content", "parentCommentId", "", "refCommentId", "voiceFilePath", "mentionList", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)V", "commentPost", "commentReply", "comment", "Lcom/tmall/campus/community/post/ui/CommentHelper$CommentReplyInfo;", "Lcom/tmall/campus/ui/bean/PostInfo$Comment;", "handleInputClick", "etComment", "Landroid/widget/EditText;", "setupMention", MUSConstants.ARIA_ROLE_DIALOG, "Lcom/tmall/common/community/InputCommentDialog;", "showMentionDialog", "fromAtInput", "", "uploadAudioFile", "Lcom/tmall/campus/community/post/bean/CustomPostLocalRequest$AudioMediaItem;", "audioFilePath", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "CommentReplyInfo", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class CommentHelper {

    @NotNull
    public final FragmentActivity activity;

    @Nullable
    public final Function1<String, Unit> onSuccess;

    /* JADX WARN: Multi-variable type inference failed */
    public CommentHelper(@NotNull FragmentActivity activity, @Nullable Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        this.onSuccess = function1;
    }

    public /* synthetic */ CommentHelper(FragmentActivity fragmentActivity, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(fragmentActivity, (i & 2) != 0 ? null : function1);
    }

    public static /* synthetic */ void handleInputClick$default(CommentHelper commentHelper, EditText editText, String str, PostInfo.Comment comment, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            comment = null;
        }
        commentHelper.handleInputClick(editText, str, comment);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void handleInputClick(@NotNull EditText etComment, @Nullable final String postId, @Nullable final PostInfo.Comment comment) {
        Intrinsics.checkNotNullParameter(etComment, "etComment");
        etComment.setOnTouchListener(new View.OnTouchListener() { // from class: com.tmall.campus.community.post.ui.CommentHelper.handleInputClick.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(@Nullable View v, @Nullable MotionEvent event) {
                String str;
                if (event == null || event.getAction() != 0 || (str = postId) == null || str.length() == 0) {
                    return false;
                }
                PostInfo.Comment comment2 = comment;
                if (comment2 != null) {
                    this.commentReply(postId, comment2);
                } else {
                    this.commentPost(postId);
                }
                return true;
            }
        });
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.post.ui.CommentHelper$commentPost$1 */
    /* JADX INFO: compiled from: CommentHelper.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.post.ui.CommentHelper$commentPost$1", m86453f = "CommentHelper.kt", m86454i = {}, m86455l = {58}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C217791 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $postId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C217791(String str, Continuation<? super C217791> continuation) {
            super(2, continuation);
            this.$postId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return CommentHelper.this.new C217791(this.$postId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C217791) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PostDetailUtils postDetailUtils = PostDetailUtils.INSTANCE;
                FragmentActivity fragmentActivity = CommentHelper.this.activity;
                final String str = this.$postId;
                final CommentHelper commentHelper = CommentHelper.this;
                Function0<Unit> function0 = new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.CommentHelper.commentPost.1.1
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
                        InputCommentDialog inputCommentDialogNewInstance$default = InputCommentDialog.Companion.newInstance$default(InputCommentDialog.INSTANCE, str, null, 2, null);
                        final CommentHelper commentHelper2 = commentHelper;
                        final String str2 = str;
                        commentHelper2.setupMention(inputCommentDialogNewInstance$default);
                        inputCommentDialogNewInstance$default.setOnDismissListener(new Function3<String, String, String, Unit>() { // from class: com.tmall.campus.community.post.ui.CommentHelper$commentPost$1$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(String str3, String str4, String str5) {
                                invoke2(str3, str4, str5);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(@NotNull String content, @Nullable String str3, @Nullable String str4) {
                                Intrinsics.checkNotNullParameter(content, "content");
                                commentHelper2.commentOn(str2, content, null, null, str3, str4);
                            }
                        });
                        FragmentManager supportFragmentManager = commentHelper.activity.getSupportFragmentManager();
                        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                        inputCommentDialogNewInstance$default.show(supportFragmentManager, (String) null);
                    }
                };
                this.label = 1;
                if (PostDetailUtils.verifyAllProcess$default(postDetailUtils, fragmentActivity, false, function0, this, 2, null) == coroutine_suspended) {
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

    public final void commentPost(@NotNull String postId) {
        Intrinsics.checkNotNullParameter(postId, "postId");
        CoroutineExtensionsKt.launch$default(this.activity, Dispatchers.getMain(), (CoroutineStart) null, new C217791(postId, null), 2, (Object) null);
    }

    public final void commentReply(@Nullable String postId, @Nullable PostInfo.Comment comment) {
        PostUserInfo user;
        String campusNickName = null;
        String id = comment != null ? comment.getId() : null;
        String parentId = comment != null ? comment.getParentId() : null;
        if (comment != null && (user = comment.getUser()) != null) {
            campusNickName = user.getCampusNickName();
        }
        commentReply(new CommentReplyInfo(postId, id, parentId, campusNickName));
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.post.ui.CommentHelper$commentReply$1 */
    /* JADX INFO: compiled from: CommentHelper.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.post.ui.CommentHelper$commentReply$1", m86453f = "CommentHelper.kt", m86454i = {}, m86455l = {76}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C217801 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CommentReplyInfo $comment;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C217801(CommentReplyInfo commentReplyInfo, Continuation<? super C217801> continuation) {
            super(2, continuation);
            this.$comment = commentReplyInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return CommentHelper.this.new C217801(this.$comment, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C217801) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PostDetailUtils postDetailUtils = PostDetailUtils.INSTANCE;
                FragmentActivity fragmentActivity = CommentHelper.this.activity;
                final CommentReplyInfo commentReplyInfo = this.$comment;
                final CommentHelper commentHelper = CommentHelper.this;
                Function0<Unit> function0 = new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.CommentHelper.commentReply.1.1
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
                        final String postId;
                        String commentId;
                        final Long longOrNull;
                        Long longOrNull2;
                        CommentReplyInfo commentReplyInfo2 = commentReplyInfo;
                        if (commentReplyInfo2 == null || (postId = commentReplyInfo2.getPostId()) == null || (commentId = commentReplyInfo.getCommentId()) == null) {
                            return;
                        }
                        String parentId = commentReplyInfo.getParentId();
                        if (((parentId == null || (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(parentId)) == null) ? 0L : longOrNull2.longValue()) != 0) {
                            String parentId2 = commentReplyInfo.getParentId();
                            longOrNull = parentId2 != null ? StringsKt__StringNumberConversionsKt.toLongOrNull(parentId2) : null;
                        } else {
                            longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(commentId);
                        }
                        final Long longOrNull3 = StringsKt__StringNumberConversionsKt.toLongOrNull(commentId);
                        InputCommentDialog inputCommentDialogNewInstance = InputCommentDialog.INSTANCE.newInstance(commentId, commentReplyInfo.getCampusNickName());
                        final CommentHelper commentHelper2 = commentHelper;
                        commentHelper2.setupMention(inputCommentDialogNewInstance);
                        inputCommentDialogNewInstance.setOnDismissListener(new Function3<String, String, String, Unit>() { // from class: com.tmall.campus.community.post.ui.CommentHelper$commentReply$1$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(String str, String str2, String str3) {
                                invoke2(str, str2, str3);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(@NotNull String content, @Nullable String str, @Nullable String str2) {
                                Intrinsics.checkNotNullParameter(content, "content");
                                commentHelper2.commentOn(postId, content, longOrNull, longOrNull3, str, str2);
                            }
                        });
                        FragmentManager supportFragmentManager = commentHelper.activity.getSupportFragmentManager();
                        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                        inputCommentDialogNewInstance.show(supportFragmentManager, (String) null);
                    }
                };
                this.label = 1;
                if (PostDetailUtils.verifyAllProcess$default(postDetailUtils, fragmentActivity, false, function0, this, 2, null) == coroutine_suspended) {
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

    public final void commentReply(@Nullable CommentReplyInfo comment) {
        CoroutineExtensionsKt.launch$default(this.activity, Dispatchers.getMain(), (CoroutineStart) null, new C217801(comment, null), 2, (Object) null);
    }

    public final void setupMention(final InputCommentDialog dialog) {
        dialog.setOnMentionClick(new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.CommentHelper.setupMention.1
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
                Logger.viewClick$default(Logger.INSTANCE, "page_zdz_comment", BlockEnum.POST_MENTION_BUTTON.getBlock(), null, 4, null);
                CommentHelper.showMentionDialog$default(CommentHelper.this, dialog, false, 2, null);
            }
        });
        dialog.getLifecycle().addObserver(new DefaultLifecycleObserver() { // from class: com.tmall.campus.community.post.ui.CommentHelper.setupMention.2
            @Override // androidx.lifecycle.DefaultLifecycleObserver, androidx.lifecycle.FullLifecycleObserver
            public void onStart(@NotNull LifecycleOwner owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                MentionManager mentionManager = dialog.getMentionManager();
                if (mentionManager == null) {
                    return;
                }
                final CommentHelper commentHelper = this;
                final InputCommentDialog inputCommentDialog = dialog;
                mentionManager.setOnAtInputListener(new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.CommentHelper$setupMention$2$onStart$1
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
                        commentHelper.showMentionDialog(inputCommentDialog, true);
                    }
                });
            }
        });
    }

    public static /* synthetic */ void showMentionDialog$default(CommentHelper commentHelper, InputCommentDialog inputCommentDialog, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        commentHelper.showMentionDialog(inputCommentDialog, z);
    }

    public final void showMentionDialog(final InputCommentDialog dialog, boolean fromAtInput) {
        final MentionManager mentionManager = dialog.getMentionManager();
        if (mentionManager == null) {
            return;
        }
        MentionUserDialog mentionUserDialogNewInstance = MentionUserDialog.INSTANCE.newInstance(mentionManager.getMentionUsers());
        mentionUserDialogNewInstance.setOnConfirmListener(new Function1<List<? extends MentionUserInfo>, Unit>() { // from class: com.tmall.campus.community.post.ui.CommentHelper$showMentionDialog$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends MentionUserInfo> list) {
                invoke2((List<MentionUserInfo>) list);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull List<MentionUserInfo> selectedUsers) {
                Intrinsics.checkNotNullParameter(selectedUsers, "selectedUsers");
                mentionManager.syncMentionUsers(selectedUsers);
                dialog.setMentionEnabled(!mentionManager.isFull());
            }
        });
        if (fromAtInput) {
            mentionUserDialogNewInstance.setOnCancelListener(new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.CommentHelper$showMentionDialog$1$2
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
                    mentionManager.onMentionCancelled();
                }
            });
        }
        FragmentManager supportFragmentManager = this.activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        mentionUserDialogNewInstance.show(supportFragmentManager, "mention_user_dialog");
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.post.ui.CommentHelper$commentOn$1 */
    /* JADX INFO: compiled from: CommentHelper.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.post.ui.CommentHelper$commentOn$1", m86453f = "CommentHelper.kt", m86454i = {0, 0}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CODEC_ID, 165}, m86456m = "invokeSuspend", m86457n = {"parentId", "refId"}, m86458s = {"J$0", "J$1"})
    public static final class C217781 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $content;
        final /* synthetic */ String $mentionList;
        final /* synthetic */ Long $parentCommentId;
        final /* synthetic */ String $postId;
        final /* synthetic */ Long $refCommentId;
        final /* synthetic */ String $voiceFilePath;
        long J$0;
        long J$1;
        int label;
        final /* synthetic */ CommentHelper this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C217781(Long l, Long l2, String str, CommentHelper commentHelper, String str2, String str3, String str4, Continuation<? super C217781> continuation) {
            super(2, continuation);
            this.$parentCommentId = l;
            this.$refCommentId = l2;
            this.$voiceFilePath = str;
            this.this$0 = commentHelper;
            this.$postId = str2;
            this.$content = str3;
            this.$mentionList = str4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C217781(this.$parentCommentId, this.$refCommentId, this.$voiceFilePath, this.this$0, this.$postId, this.$content, this.$mentionList, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C217781) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:30:0x0067  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x00a4  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            final long jLongValue;
            Object objUploadAudioFile;
            long j;
            final CustomPostLocalRequest.AudioMediaItem audioMediaItem;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Long l = this.$parentCommentId;
                long jLongValue2 = l != null ? l.longValue() : 0L;
                Long l2 = this.$refCommentId;
                jLongValue = l2 != null ? l2.longValue() : 0L;
                String str = this.$voiceFilePath;
                if (str != null && !StringsKt__StringsJVMKt.isBlank(str)) {
                    CommentHelper commentHelper = this.this$0;
                    String str2 = this.$voiceFilePath;
                    this.J$0 = jLongValue2;
                    this.J$1 = jLongValue;
                    this.label = 1;
                    objUploadAudioFile = commentHelper.uploadAudioFile(str2, this);
                    if (objUploadAudioFile == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    j = jLongValue2;
                    audioMediaItem = (CustomPostLocalRequest.AudioMediaItem) objUploadAudioFile;
                    if (audioMediaItem == null) {
                    }
                } else {
                    PostDetailUtils postDetailUtils = PostDetailUtils.INSTANCE;
                    final String str3 = this.$postId;
                    final String str4 = this.$content;
                    final String str5 = this.$mentionList;
                    final CommentHelper commentHelper2 = this.this$0;
                    Function1<CommentOnResult, Unit> function1 = new Function1<CommentOnResult, Unit>() { // from class: com.tmall.campus.community.post.ui.CommentHelper.commentOn.1.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(CommentOnResult commentOnResult) {
                            invoke2(commentOnResult);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull CommentOnResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            String commentId = result.getCommentId();
                            if (commentId != null) {
                                String str6 = str5;
                                LiveEventBus.send$default(LiveEventBus.INSTANCE, new CommentAddEvent(result.getParentCommentId(), String.valueOf(jLongValue), result.getRefUser(), commentId, str4, null, str6 != null ? JSON.parseArray(str6, MentionUser.class) : null, 32, null), false, false, 4, null);
                            }
                            Function1 function12 = commentHelper2.onSuccess;
                            if (function12 != null) {
                                function12.invoke(str3);
                            }
                        }
                    };
                    this.label = 3;
                    if (postDetailUtils.commentOnPostToServer(str3, str4, (48 & 4) != 0 ? 0L : jLongValue2, (48 & 8) != 0 ? 0L : jLongValue, (48 & 16) != 0 ? null : null, (48 & 32) != 0 ? null : null, (48 & 64) != 0 ? null : str5, function1, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else if (i == 1) {
                long j2 = this.J$1;
                j = this.J$0;
                ResultKt.throwOnFailure(obj);
                jLongValue = j2;
                objUploadAudioFile = obj;
                audioMediaItem = (CustomPostLocalRequest.AudioMediaItem) objUploadAudioFile;
                if (audioMediaItem == null) {
                    String type = CommunitySourceType.AUD.getType();
                    String jSONString = JSON.toJSONString(CollectionsKt__CollectionsJVMKt.listOf(audioMediaItem));
                    PostDetailUtils postDetailUtils2 = PostDetailUtils.INSTANCE;
                    final String str6 = this.$postId;
                    final String str7 = this.$content;
                    final String str8 = this.$mentionList;
                    final CommentHelper commentHelper3 = this.this$0;
                    final String str9 = this.$voiceFilePath;
                    final long j3 = jLongValue;
                    Function1<CommentOnResult, Unit> function12 = new Function1<CommentOnResult, Unit>() { // from class: com.tmall.campus.community.post.ui.CommentHelper.commentOn.1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(CommentOnResult commentOnResult) {
                            invoke2(commentOnResult);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull CommentOnResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            String commentId = result.getCommentId();
                            if (commentId != null) {
                                CustomPostLocalRequest.AudioMediaItem audioMediaItem2 = audioMediaItem;
                                String str10 = str9;
                                String str11 = str8;
                                long j4 = j3;
                                String str12 = str7;
                                String audioKey = audioMediaItem2.getAudioKey();
                                String type2 = audioMediaItem2.getType();
                                CustomPostLocalRequest.AudioInfo audioInfo = audioMediaItem2.getAudioInfo();
                                LiveEventBus.send$default(LiveEventBus.INSTANCE, new CommentAddEvent(result.getParentCommentId(), String.valueOf(j4), result.getRefUser(), commentId, str12, new PostInfo.AudioMediaInfo(audioKey, str10, type2, audioInfo != null ? new PostInfo.AudioInfo(audioInfo.getDuration(), audioInfo.getFormat(), audioInfo.getBitrate()) : null), str11 != null ? JSON.parseArray(str11, MentionUser.class) : null), false, false, 4, null);
                            }
                            Function1 function13 = commentHelper3.onSuccess;
                            if (function13 != null) {
                                function13.invoke(str6);
                            }
                        }
                    };
                    this.label = 2;
                    if (postDetailUtils2.commentOnPostToServer(str6, str7, j, jLongValue, type, jSONString, str8, function12, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    ToastUtils.showToast$default(Resource.getString(R$string.audio_upload_failed), 0, 2, null);
                }
            } else {
                if (i != 2 && i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public final void commentOn(String postId, String content, Long parentCommentId, Long refCommentId, String voiceFilePath, String mentionList) {
        CoroutineExtensionsKt.launch$default(this.activity, Dispatchers.getMain(), (CoroutineStart) null, new C217781(parentCommentId, refCommentId, voiceFilePath, this, postId, content, mentionList, null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.post.ui.CommentHelper$uploadAudioFile$2 */
    /* JADX INFO: compiled from: CommentHelper.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "Lcom/tmall/campus/community/post/bean/CustomPostLocalRequest$AudioMediaItem;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.post.ui.CommentHelper$uploadAudioFile$2", m86453f = "CommentHelper.kt", m86454i = {}, m86455l = {181}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C217842 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super CustomPostLocalRequest.AudioMediaItem>, Object> {
        final /* synthetic */ String $audioFilePath;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C217842(String str, Continuation<? super C217842> continuation) {
            super(2, continuation);
            this.$audioFilePath = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C217842(this.$audioFilePath, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super CustomPostLocalRequest.AudioMediaItem> continuation) {
            return ((C217842) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FileUploader fileUploader = FileUploader.INSTANCE;
                String str = this.$audioFilePath;
                this.label = 1;
                obj = FileUploader.upload$default(fileUploader, str, false, false, null, this, 8, null);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            OssResult ossResult = (OssResult) obj;
            CustomPostLocalRequest.AudioInfo audioInfo = AudioUtil.INSTANCE.getAudioInfo(this.$audioFilePath);
            String objectKey = ossResult != null ? ossResult.getObjectKey() : null;
            if (objectKey == null || StringsKt__StringsJVMKt.isBlank(objectKey) || audioInfo == null) {
                return null;
            }
            return new CustomPostLocalRequest.AudioMediaItem(ossResult != null ? ossResult.getObjectKey() : null, CommunitySourceType.AUD.getType(), audioInfo);
        }
    }

    public final Object uploadAudioFile(String str, Continuation<? super CustomPostLocalRequest.AudioMediaItem> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C217842(str, null), continuation);
    }

    /* JADX INFO: compiled from: CommentHelper.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/community/post/ui/CommentHelper$CommentReplyInfo;", "", "postId", "", "commentId", "parentId", "campusNickName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCampusNickName", "()Ljava/lang/String;", "getCommentId", "getParentId", "getPostId", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class CommentReplyInfo {

        @Nullable
        private final String campusNickName;

        @Nullable
        private final String commentId;

        @Nullable
        private final String parentId;

        @Nullable
        private final String postId;

        public static /* synthetic */ CommentReplyInfo copy$default(CommentReplyInfo commentReplyInfo, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = commentReplyInfo.postId;
            }
            if ((i & 2) != 0) {
                str2 = commentReplyInfo.commentId;
            }
            if ((i & 4) != 0) {
                str3 = commentReplyInfo.parentId;
            }
            if ((i & 8) != 0) {
                str4 = commentReplyInfo.campusNickName;
            }
            return commentReplyInfo.copy(str, str2, str3, str4);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPostId() {
            return this.postId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCommentId() {
            return this.commentId;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getParentId() {
            return this.parentId;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getCampusNickName() {
            return this.campusNickName;
        }

        @NotNull
        public final CommentReplyInfo copy(@Nullable String postId, @Nullable String commentId, @Nullable String parentId, @Nullable String campusNickName) {
            return new CommentReplyInfo(postId, commentId, parentId, campusNickName);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CommentReplyInfo)) {
                return false;
            }
            CommentReplyInfo commentReplyInfo = (CommentReplyInfo) other;
            return Intrinsics.areEqual(this.postId, commentReplyInfo.postId) && Intrinsics.areEqual(this.commentId, commentReplyInfo.commentId) && Intrinsics.areEqual(this.parentId, commentReplyInfo.parentId) && Intrinsics.areEqual(this.campusNickName, commentReplyInfo.campusNickName);
        }

        public int hashCode() {
            String str = this.postId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.commentId;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.parentId;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.campusNickName;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "CommentReplyInfo(postId=" + this.postId + ", commentId=" + this.commentId + ", parentId=" + this.parentId + ", campusNickName=" + this.campusNickName + DinamicTokenizer.TokenRPR;
        }

        public CommentReplyInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
            this.postId = str;
            this.commentId = str2;
            this.parentId = str3;
            this.campusNickName = str4;
        }

        @Nullable
        public final String getCampusNickName() {
            return this.campusNickName;
        }

        @Nullable
        public final String getCommentId() {
            return this.commentId;
        }

        @Nullable
        public final String getParentId() {
            return this.parentId;
        }

        @Nullable
        public final String getPostId() {
            return this.postId;
        }
    }
}
