package com.tmall.campus.community.topic.detail;

import android.view.View;
import android.widget.TextView;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseDialogFragment;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: VoteSuccessDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0005H\u0016R\"\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/community/topic/detail/VoteSuccessDialog;", "Lcom/tmall/campus/ui/base/BaseDialogFragment;", "()V", "onInviteUserClick", "Lkotlin/Function0;", "", "getOnInviteUserClick", "()Lkotlin/jvm/functions/Function0;", "setOnInviteUserClick", "(Lkotlin/jvm/functions/Function0;)V", "tvCancel", "Landroid/widget/TextView;", "tvConfirm", "getDialogLayoutId", "", "initView", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class VoteSuccessDialog extends BaseDialogFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public Function0<Unit> onInviteUserClick;
    public TextView tvCancel;
    public TextView tvConfirm;

    @Nullable
    public final Function0<Unit> getOnInviteUserClick() {
        return this.onInviteUserClick;
    }

    public final void setOnInviteUserClick(@Nullable Function0<Unit> function0) {
        this.onInviteUserClick = function0;
    }

    /* JADX INFO: compiled from: VoteSuccessDialog.kt */
    @Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m86443d2 = {"Lcom/tmall/campus/community/topic/detail/VoteSuccessDialog$Companion;", "", "()V", "newInstance", "Lcom/tmall/campus/community/topic/detail/VoteSuccessDialog;", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final VoteSuccessDialog newInstance() {
            return new VoteSuccessDialog();
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void initView() {
        View rootView = getRootView();
        View viewFindViewById = rootView.findViewById(R$id.tv_negative);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tvCancel = (TextView) viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R$id.tv_positive);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tvConfirm = (TextView) viewFindViewById2;
        TextView textView = this.tvCancel;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCancel");
            textView = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(textView, new Function0<Unit>() { // from class: com.tmall.campus.community.topic.detail.VoteSuccessDialog$initView$1$1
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
        TextView textView3 = this.tvConfirm;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvConfirm");
        } else {
            textView2 = textView3;
        }
        ViewExtensionsKt.setOnThrottleClickListener(textView2, new Function0<Unit>() { // from class: com.tmall.campus.community.topic.detail.VoteSuccessDialog$initView$1$2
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
                Function0<Unit> onInviteUserClick = this.this$0.getOnInviteUserClick();
                if (onInviteUserClick != null) {
                    onInviteUserClick.invoke();
                }
                this.this$0.dismiss();
            }
        });
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public int getDialogLayoutId() {
        return R$layout.dialog_vote_success;
    }
}
