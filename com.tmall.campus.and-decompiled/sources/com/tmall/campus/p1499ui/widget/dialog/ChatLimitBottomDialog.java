package com.tmall.campus.p1499ui.widget.dialog;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.p1499ui.R$id;
import com.tmall.campus.p1499ui.R$layout;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseBottomDialog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ChatLimitBottomDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\bH\u0016J\b\u0010\u0011\u001a\u00020\fH\u0016J\u0010\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0016\u0010\u0015\u001a\u00020\f2\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\tR\u0016\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/dialog/ChatLimitBottomDialog;", "Lcom/tmall/campus/ui/base/BaseBottomDialog;", "()V", "btn", "", "content", "", RemoteMessageConst.Notification.ICON, "", "Ljava/lang/Integer;", "onItemClickListener", "Lkotlin/Function0;", "", "title", "canCancelableOutside", "", "getDialogLayoutId", WeexContainerFragment.KEY_INIT_DATA, "initView", "view", "Landroid/view/View;", "setOnJumpClickListener", "listener", "Companion", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nChatLimitBottomDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChatLimitBottomDialog.kt\ncom/tmall/campus/ui/widget/dialog/ChatLimitBottomDialog\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,65:1\n1#2:66\n*E\n"})
public final class ChatLimitBottomDialog extends BaseBottomDialog {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public String btn;

    @Nullable
    public CharSequence content;

    @Nullable
    public Integer icon;

    @Nullable
    public Function0<Unit> onItemClickListener;

    @Nullable
    public String title;

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public boolean canCancelableOutside() {
        return false;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public void initData() {
    }

    /* JADX INFO: compiled from: ChatLimitBottomDialog.kt */
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/dialog/ChatLimitBottomDialog$Companion;", "", "()V", "newInstance", "Lcom/tmall/campus/ui/widget/dialog/ChatLimitBottomDialog;", "title", "", "content", "", RemoteMessageConst.Notification.ICON, "", "btn", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final ChatLimitBottomDialog newInstance(@NotNull String title, @NotNull CharSequence content, int icon, @NotNull String btn) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(btn, "btn");
            ChatLimitBottomDialog chatLimitBottomDialog = new ChatLimitBottomDialog();
            chatLimitBottomDialog.title = title;
            chatLimitBottomDialog.content = content;
            chatLimitBottomDialog.icon = Integer.valueOf(icon);
            chatLimitBottomDialog.btn = btn;
            return chatLimitBottomDialog;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public int getDialogLayoutId() {
        return R$layout.dialog_chat_limit;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public void initView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ImageView imageView = (ImageView) view.findViewById(R$id.iv_header);
        ImageView imageView2 = (ImageView) view.findViewById(R$id.iv_close);
        TextView textView = (TextView) view.findViewById(R$id.tv_title);
        TextView textView2 = (TextView) view.findViewById(R$id.tv_content);
        TextView textView3 = (TextView) view.findViewById(R$id.tv_authentication);
        ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(R$id.cl_authentication);
        Integer num = this.icon;
        if (num != null) {
            imageView.setImageResource(num.intValue());
        }
        textView.setText(this.title);
        textView2.setText(this.content);
        textView3.setText(this.btn);
        Intrinsics.checkNotNull(imageView2);
        ViewExtensionsKt.setOnThrottleClickListener(imageView2, new Function0<Unit>() { // from class: com.tmall.campus.ui.widget.dialog.ChatLimitBottomDialog.initView.2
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
                ChatLimitBottomDialog.this.dismiss();
            }
        });
        Intrinsics.checkNotNull(constraintLayout);
        ViewExtensionsKt.setOnThrottleClickListener(constraintLayout, new Function0<Unit>() { // from class: com.tmall.campus.ui.widget.dialog.ChatLimitBottomDialog.initView.3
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
                Function0 function0 = ChatLimitBottomDialog.this.onItemClickListener;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        });
    }

    public final void setOnJumpClickListener(@Nullable Function0<Unit> listener) {
        this.onItemClickListener = listener;
    }
}
