package com.tmall.campus.community.post.p1489ui;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.R$string;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseBottomDialog;
import com.tmall.campus.p1499ui.bean.PostInfo;
import com.tmall.campus.p1499ui.bean.PostUserInfo;
import com.tmall.campus.p1499ui.expression.ExpressionManagerKt;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.ClipboardUtil;
import com.tmall.campus.utils.DecryptUtil;
import com.tmall.campus.utils.ToastUtils;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import mtopsdk.network.impl.ResponseProtocolType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CommentLongClickDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 &2\u00020\u0001:\u0001&B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001f\u001a\u00020\bH\u0016J\b\u0010 \u001a\u00020!H\u0016J\b\u0010\"\u001a\u00020\u000bH\u0016J\u0010\u0010#\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020%H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\"\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000¨\u0006'"}, m86443d2 = {"Lcom/tmall/campus/community/post/ui/CommentLongClickDialog;", "Lcom/tmall/campus/ui/base/BaseBottomDialog;", "()V", "clSendFlower", "Landroidx/constraintlayout/widget/ConstraintLayout;", "comment", "Lcom/tmall/campus/ui/bean/PostInfo$Comment;", "isAuthor", "", "onDeleteClickListener", "Lkotlin/Function0;", "", "getOnDeleteClickListener", "()Lkotlin/jvm/functions/Function0;", "setOnDeleteClickListener", "(Lkotlin/jvm/functions/Function0;)V", "onReportClickListener", "getOnReportClickListener", "setOnReportClickListener", "onSendFlowerListener", "getOnSendFlowerListener", "setOnSendFlowerListener", "postId", "", "tvCancel", "Landroid/widget/TextView;", "tvContent", "tvCopy", "tvDelete", "tvReply", "tvReport", "canCancelableOutside", "getDialogLayoutId", "", WeexContainerFragment.KEY_INIT_DATA, "initView", "view", "Landroid/view/View;", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class CommentLongClickDialog extends BaseBottomDialog {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public ConstraintLayout clSendFlower;

    @Nullable
    public PostInfo.Comment comment;
    public boolean isAuthor;

    @Nullable
    public Function0<Unit> onDeleteClickListener;

    @Nullable
    public Function0<Unit> onReportClickListener;

    @Nullable
    public Function0<Unit> onSendFlowerListener;

    @Nullable
    public String postId;
    public TextView tvCancel;
    public TextView tvContent;
    public TextView tvCopy;
    public TextView tvDelete;
    public TextView tvReply;
    public TextView tvReport;

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public boolean canCancelableOutside() {
        return true;
    }

    @Nullable
    public final Function0<Unit> getOnReportClickListener() {
        return this.onReportClickListener;
    }

    public final void setOnReportClickListener(@Nullable Function0<Unit> function0) {
        this.onReportClickListener = function0;
    }

    @Nullable
    public final Function0<Unit> getOnDeleteClickListener() {
        return this.onDeleteClickListener;
    }

    public final void setOnDeleteClickListener(@Nullable Function0<Unit> function0) {
        this.onDeleteClickListener = function0;
    }

    @Nullable
    public final Function0<Unit> getOnSendFlowerListener() {
        return this.onSendFlowerListener;
    }

    public final void setOnSendFlowerListener(@Nullable Function0<Unit> function0) {
        this.onSendFlowerListener = function0;
    }

    /* JADX INFO: compiled from: CommentLongClickDialog.kt */
    @Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m86443d2 = {"Lcom/tmall/campus/community/post/ui/CommentLongClickDialog$Companion;", "", "()V", "KEY_COMMENT", "", "KEY_IS_AUTHOR", "KEY_POST_ID", "newInstance", "Lcom/tmall/campus/community/post/ui/CommentLongClickDialog;", "postId", "comment", "Lcom/tmall/campus/ui/bean/PostInfo$Comment;", "isAuthor", "", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final CommentLongClickDialog newInstance(@Nullable String postId, @NotNull PostInfo.Comment comment, boolean isAuthor) {
            Intrinsics.checkNotNullParameter(comment, "comment");
            CommentLongClickDialog commentLongClickDialog = new CommentLongClickDialog();
            Bundle bundle = new Bundle();
            bundle.putSerializable("post_comment", comment);
            bundle.putBoolean("is_author", isAuthor);
            bundle.putString("postId", postId);
            commentLongClickDialog.setArguments(bundle);
            return commentLongClickDialog;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public int getDialogLayoutId() {
        return R$layout.dialog_comment_long_click;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public void initData() {
        Bundle arguments = getArguments();
        this.postId = arguments != null ? arguments.getString("postId") : null;
        Bundle arguments2 = getArguments();
        Serializable serializable = arguments2 != null ? arguments2.getSerializable("post_comment") : null;
        this.comment = serializable instanceof PostInfo.Comment ? (PostInfo.Comment) serializable : null;
        Bundle arguments3 = getArguments();
        boolean z = false;
        if (arguments3 != null && arguments3.getBoolean("is_author")) {
            z = true;
        }
        this.isAuthor = z;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public void initView(@NotNull final View view) {
        PostUserInfo user;
        PostUserInfo user2;
        String content;
        PostUserInfo user3;
        Intrinsics.checkNotNullParameter(view, "view");
        View viewFindViewById = view.findViewById(R$id.tv_content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tvContent = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R$id.tv_report);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tvReport = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R$id.tv_delete);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.tvDelete = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R$id.tv_cancel);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.tvCancel = (TextView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(R$id.tv_reply);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.tvReply = (TextView) viewFindViewById5;
        View viewFindViewById6 = view.findViewById(R$id.tv_copy);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.tvCopy = (TextView) viewFindViewById6;
        View viewFindViewById7 = view.findViewById(R$id.cl_send_flower);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.clSendFlower = (ConstraintLayout) viewFindViewById7;
        PostInfo.Comment comment = this.comment;
        TextView textView = null;
        if (comment != null) {
            String campusNickName = (comment == null || (user3 = comment.getUser()) == null) ? null : user3.getCampusNickName();
            if (campusNickName != null && !StringsKt__StringsJVMKt.isBlank(campusNickName)) {
                PostInfo.Comment comment2 = this.comment;
                String str = "";
                String string = (comment2 != null ? comment2.getAudioMediaInfo() : null) != null ? Resource.getString(R$string.voice_message) : "";
                PostInfo.Comment comment3 = this.comment;
                if (comment3 != null && (content = comment3.getContent()) != null) {
                    str = content;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(DinamicTokenizer.TokenDLR);
                PostInfo.Comment comment4 = this.comment;
                sb.append((comment4 == null || (user2 = comment4.getUser()) == null) ? null : user2.getCampusNickName());
                sb.append(ResponseProtocolType.COMMENT);
                sb.append(str);
                sb.append(string);
                String string2 = sb.toString();
                TextView textView2 = this.tvContent;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvContent");
                    textView2 = null;
                }
                ExpressionManagerKt.setExpressionText(textView2, string2);
            }
            PostInfo.Comment comment5 = this.comment;
            if (Intrinsics.areEqual((comment5 == null || (user = comment5.getUser()) == null) ? null : user.getId(), DecryptUtil.INSTANCE.encryptUserId(UserCenter.INSTANCE.getUIDSync()))) {
                ConstraintLayout constraintLayout = this.clSendFlower;
                if (constraintLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clSendFlower");
                    constraintLayout = null;
                }
                ViewExtensionsKt.gone(constraintLayout);
            } else {
                ConstraintLayout constraintLayout2 = this.clSendFlower;
                if (constraintLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clSendFlower");
                    constraintLayout2 = null;
                }
                ViewExtensionsKt.visible(constraintLayout2);
            }
            PostInfo.Comment comment6 = this.comment;
            if ((comment6 != null ? comment6.getAudioMediaInfo() : null) != null) {
                TextView textView3 = this.tvCopy;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvCopy");
                    textView3 = null;
                }
                ViewExtensionsKt.gone(textView3);
            } else {
                TextView textView4 = this.tvCopy;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvCopy");
                    textView4 = null;
                }
                ViewExtensionsKt.visible(textView4);
            }
            if (this.isAuthor) {
                TextView textView5 = this.tvDelete;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvDelete");
                    textView5 = null;
                }
                ViewExtensionsKt.visible(textView5);
                String strIsOneself = comment.isOneself();
                if (strIsOneself != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(strIsOneself), Boolean.TRUE)) {
                    TextView textView6 = this.tvReport;
                    if (textView6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvReport");
                        textView6 = null;
                    }
                    ViewExtensionsKt.gone(textView6);
                } else {
                    TextView textView7 = this.tvReport;
                    if (textView7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvReport");
                        textView7 = null;
                    }
                    ViewExtensionsKt.visible(textView7);
                }
            } else {
                String strIsOneself2 = comment.isOneself();
                if (strIsOneself2 != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(strIsOneself2), Boolean.TRUE)) {
                    TextView textView8 = this.tvReport;
                    if (textView8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvReport");
                        textView8 = null;
                    }
                    ViewExtensionsKt.gone(textView8);
                    TextView textView9 = this.tvDelete;
                    if (textView9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvDelete");
                        textView9 = null;
                    }
                    ViewExtensionsKt.visible(textView9);
                } else {
                    TextView textView10 = this.tvReport;
                    if (textView10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvReport");
                        textView10 = null;
                    }
                    ViewExtensionsKt.visible(textView10);
                    TextView textView11 = this.tvDelete;
                    if (textView11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvDelete");
                        textView11 = null;
                    }
                    ViewExtensionsKt.gone(textView11);
                }
            }
        }
        ConstraintLayout constraintLayout3 = this.clSendFlower;
        if (constraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clSendFlower");
            constraintLayout3 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(constraintLayout3, new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.CommentLongClickDialog$initView$1$2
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
                Function0<Unit> onSendFlowerListener = this.this$0.getOnSendFlowerListener();
                if (onSendFlowerListener != null) {
                    onSendFlowerListener.invoke();
                }
                this.this$0.dismiss();
            }
        });
        TextView textView12 = this.tvReport;
        if (textView12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvReport");
            textView12 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(textView12, new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.CommentLongClickDialog$initView$1$3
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
                Function0<Unit> onReportClickListener = this.this$0.getOnReportClickListener();
                if (onReportClickListener != null) {
                    onReportClickListener.invoke();
                }
                this.this$0.dismiss();
            }
        });
        TextView textView13 = this.tvDelete;
        if (textView13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvDelete");
            textView13 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(textView13, new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.CommentLongClickDialog$initView$1$4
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
                Function0<Unit> onDeleteClickListener = this.this$0.getOnDeleteClickListener();
                if (onDeleteClickListener != null) {
                    onDeleteClickListener.invoke();
                }
                this.this$0.dismiss();
            }
        });
        TextView textView14 = this.tvCancel;
        if (textView14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCancel");
            textView14 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(textView14, new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.CommentLongClickDialog$initView$1$5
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
                this.this$0.dismiss();
            }
        });
        TextView textView15 = this.tvCopy;
        if (textView15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCopy");
            textView15 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(textView15, new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.CommentLongClickDialog$initView$1$6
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
                String content2;
                PostInfo.Comment comment7 = this.this$0.comment;
                if (comment7 != null && (content2 = comment7.getContent()) != null) {
                    View view2 = view;
                    ClipboardUtil clipboardUtil = ClipboardUtil.INSTANCE;
                    Context context = view2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    clipboardUtil.copyToClipboard(context, content2);
                    ToastUtils.showToast$default(Resource.getString(R$string.copy_to_clipboard_tooltip), 0, 2, null);
                }
                this.this$0.dismiss();
            }
        });
        TextView textView16 = this.tvReply;
        if (textView16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvReply");
        } else {
            textView = textView16;
        }
        ViewExtensionsKt.setOnThrottleClickListener(textView, new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.CommentLongClickDialog$initView$1$7
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                FragmentActivity activity = this.this$0.getActivity();
                if (activity != null) {
                    CommentLongClickDialog commentLongClickDialog = this.this$0;
                    if (commentLongClickDialog.postId != null) {
                        new CommentHelper(activity, null, 2, 0 == true ? 1 : 0).commentReply(commentLongClickDialog.postId, commentLongClickDialog.comment);
                    }
                }
                this.this$0.dismiss();
            }
        });
    }
}
