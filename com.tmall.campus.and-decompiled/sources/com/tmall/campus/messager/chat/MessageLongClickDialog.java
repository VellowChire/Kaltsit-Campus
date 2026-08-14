package com.tmall.campus.messager.chat;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.alibaba.dingpaas.aim.AIMMessage;
import com.p1265qm.advlib.trdparty.identifier.p1268pb.InnoMain;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.messager.R$id;
import com.tmall.campus.messager.R$layout;
import com.tmall.campus.messager.R$string;
import com.tmall.campus.messager.chat.bean.ChatMessageInfo;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseBottomDialog;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.utils.ClipboardUtil;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MessageLongClickDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0016\u001a\u00020\bH\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u00020\u000bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u000bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\u000bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000f¨\u0006\u001f"}, m86443d2 = {"Lcom/tmall/campus/messager/chat/MessageLongClickDialog;", "Lcom/tmall/campus/ui/base/BaseBottomDialog;", "()V", InnoMain.INNO_KEY_CID, "", "content", "Lcom/tmall/campus/messager/chat/bean/ChatMessageInfo;", "isCustomerService", "", "mid", "tvCancel", "Landroid/widget/TextView;", "getTvCancel", "()Landroid/widget/TextView;", "setTvCancel", "(Landroid/widget/TextView;)V", "tvCopy", "getTvCopy", "setTvCopy", "tvRecall", "getTvRecall", "setTvRecall", "canCancelableOutside", "getDialogLayoutId", "", WeexContainerFragment.KEY_INIT_DATA, "", "initView", "view", "Landroid/view/View;", "Companion", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class MessageLongClickDialog extends BaseBottomDialog {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public String cid;

    @Nullable
    public ChatMessageInfo content;
    public boolean isCustomerService;

    @Nullable
    public String mid;
    public TextView tvCancel;
    public TextView tvCopy;
    public TextView tvRecall;

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public boolean canCancelableOutside() {
        return true;
    }

    @NotNull
    public final TextView getTvCancel() {
        TextView textView = this.tvCancel;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tvCancel");
        return null;
    }

    public final void setTvCancel(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.tvCancel = textView;
    }

    @NotNull
    public final TextView getTvCopy() {
        TextView textView = this.tvCopy;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tvCopy");
        return null;
    }

    public final void setTvCopy(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.tvCopy = textView;
    }

    @NotNull
    public final TextView getTvRecall() {
        TextView textView = this.tvRecall;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tvRecall");
        return null;
    }

    public final void setTvRecall(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.tvRecall = textView;
    }

    /* JADX INFO: compiled from: MessageLongClickDialog.kt */
    @Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m86443d2 = {"Lcom/tmall/campus/messager/chat/MessageLongClickDialog$Companion;", "", "()V", "KEY_CID", "", "KEY_CONTENT", "KEY_IS_CUSTOMER_SERVICE", "newInstance", "Lcom/tmall/campus/messager/chat/MessageLongClickDialog;", "content", "Lcom/tmall/campus/messager/chat/bean/ChatMessageInfo;", InnoMain.INNO_KEY_CID, "isCustomerService", "", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final MessageLongClickDialog newInstance(@Nullable ChatMessageInfo content, @Nullable String cid, boolean isCustomerService) {
            MessageLongClickDialog messageLongClickDialog = new MessageLongClickDialog();
            Bundle bundle = new Bundle();
            bundle.putSerializable("content", content);
            bundle.putString(InnoMain.INNO_KEY_CID, cid);
            bundle.putString(InnoMain.INNO_KEY_CID, cid);
            bundle.putBoolean("isCustomerService", isCustomerService);
            messageLongClickDialog.setArguments(bundle);
            return messageLongClickDialog;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public int getDialogLayoutId() {
        return R$layout.dialog_message_long_click;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public void initData() {
        AIMMessage origin;
        Bundle arguments = getArguments();
        String str = null;
        Serializable serializable = arguments != null ? arguments.getSerializable("content") : null;
        this.content = serializable instanceof ChatMessageInfo ? (ChatMessageInfo) serializable : null;
        Bundle arguments2 = getArguments();
        this.cid = arguments2 != null ? arguments2.getString(InnoMain.INNO_KEY_CID) : null;
        ChatMessageInfo chatMessageInfo = this.content;
        if (chatMessageInfo != null && (origin = chatMessageInfo.getOrigin()) != null) {
            str = origin.mid;
        }
        this.mid = str;
        Bundle arguments3 = getArguments();
        this.isCustomerService = arguments3 != null ? arguments3.getBoolean("isCustomerService") : false;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public void initView(@NotNull final View view) {
        ArrayList<MessageOp> arrayList;
        Intrinsics.checkNotNullParameter(view, "view");
        View viewFindViewById = view.findViewById(R$id.tv_cancel);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        setTvCancel((TextView) viewFindViewById);
        View viewFindViewById2 = view.findViewById(R$id.tv_recall);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        setTvRecall((TextView) viewFindViewById2);
        View viewFindViewById3 = view.findViewById(R$id.tv_copy);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        setTvCopy((TextView) viewFindViewById3);
        ChatMessageInfo chatMessageInfo = this.content;
        if (chatMessageInfo == null || (arrayList = chatMessageInfo.getMessageOp(this.isCustomerService)) == null) {
            arrayList = new ArrayList<>();
        }
        if (arrayList.contains(MessageOp.Copy)) {
            ViewExtensionsKt.visible(getTvCopy());
        } else {
            ViewExtensionsKt.gone(getTvCopy());
        }
        if (arrayList.contains(MessageOp.Recall)) {
            ViewExtensionsKt.visible(getTvRecall());
        } else {
            ViewExtensionsKt.gone(getTvRecall());
        }
        ViewExtensionsKt.setOnThrottleClickListener(getTvRecall(), new Function0<Unit>() { // from class: com.tmall.campus.messager.chat.MessageLongClickDialog$initView$1$1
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
                String str = this.this$0.cid;
                if (str != null) {
                    MessageLongClickDialog messageLongClickDialog = this.this$0;
                    String str2 = messageLongClickDialog.mid;
                    if (str2 != null) {
                        CoroutineExtensionsKt.launch$default(messageLongClickDialog, Dispatchers.getMain(), (CoroutineStart) null, new MessageLongClickDialog$initView$1$1$1$1$1(str, str2, messageLongClickDialog, null), 2, (Object) null);
                    }
                }
            }
        });
        ViewExtensionsKt.setOnThrottleClickListener(getTvCancel(), new Function0<Unit>() { // from class: com.tmall.campus.messager.chat.MessageLongClickDialog$initView$1$2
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
        ViewExtensionsKt.setOnThrottleClickListener(getTvCopy(), new Function0<Unit>() { // from class: com.tmall.campus.messager.chat.MessageLongClickDialog$initView$1$3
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
                String text;
                ChatMessageInfo chatMessageInfo2 = this.this$0.content;
                if (chatMessageInfo2 != null && (text = chatMessageInfo2.getText()) != null) {
                    View view2 = view;
                    ClipboardUtil clipboardUtil = ClipboardUtil.INSTANCE;
                    Context context = view2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    clipboardUtil.copyToClipboard(context, text);
                    ToastUtils.showToast$default(Resource.getString(R$string.copy_to_clipboard_tooltip), 0, 2, null);
                }
                this.this$0.dismiss();
            }
        });
    }
}
