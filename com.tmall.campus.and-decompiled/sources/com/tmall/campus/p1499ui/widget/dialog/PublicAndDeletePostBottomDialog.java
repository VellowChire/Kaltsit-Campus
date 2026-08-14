package com.tmall.campus.p1499ui.widget.dialog;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.R$drawable;
import com.tmall.campus.p1499ui.R$id;
import com.tmall.campus.p1499ui.R$layout;
import com.tmall.campus.p1499ui.R$string;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseBottomDialog;
import com.tmall.campus.p1499ui.util.Resource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PublicAndDeletePostBottomDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u001e\u0010\u0007J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\u00020\u00052\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0010\u001a\u00020\u00052\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\f¢\u0006\u0004\b\u0010\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R*\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u000fR\u0016\u0010\u001b\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001d\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001c¨\u0006 "}, m86443d2 = {"Lcom/tmall/campus/ui/widget/dialog/PublicAndDeletePostBottomDialog;", "Lcom/tmall/campus/ui/base/BaseBottomDialog;", "", "getDialogLayoutId", "()I", "", WeexContainerFragment.KEY_INIT_DATA, "()V", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;)V", "Lkotlin/Function0;", "listener", "setOnPublicListener", "(Lkotlin/jvm/functions/Function0;)V", "setOnDeleteListener", "visibility", "setFirstItemVisibility", "(I)V", "onPublicPostListener", "Lkotlin/jvm/functions/Function0;", "onDeletePostListener", "onSharePostListener", "getOnSharePostListener", "()Lkotlin/jvm/functions/Function0;", "setOnSharePostListener", "firstVisibility", "I", "secondVisibility", "<init>", "Companion", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class PublicAndDeletePostBottomDialog extends BaseBottomDialog {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public int firstVisibility;

    @Nullable
    public Function0<Unit> onDeletePostListener;

    @Nullable
    public Function0<Unit> onPublicPostListener;

    @Nullable
    public Function0<Unit> onSharePostListener;
    public int secondVisibility;

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public void initData() {
    }

    @Nullable
    public final Function0<Unit> getOnSharePostListener() {
        return this.onSharePostListener;
    }

    public final void setOnSharePostListener(@Nullable Function0<Unit> function0) {
        this.onSharePostListener = function0;
    }

    /* JADX INFO: compiled from: PublicAndDeletePostBottomDialog.kt */
    @Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/dialog/PublicAndDeletePostBottomDialog$Companion;", "", "()V", "KEY_SHOW_SHARE", "", "newInstance", "Lcom/tmall/campus/ui/widget/dialog/PublicAndDeletePostBottomDialog;", "isShowShare", "", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final PublicAndDeletePostBottomDialog newInstance(boolean isShowShare) {
            PublicAndDeletePostBottomDialog publicAndDeletePostBottomDialog = new PublicAndDeletePostBottomDialog();
            Bundle bundle = new Bundle();
            bundle.putBoolean("showShare", isShowShare);
            publicAndDeletePostBottomDialog.setArguments(bundle);
            return publicAndDeletePostBottomDialog;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public int getDialogLayoutId() {
        return R$layout.dialog_common_bottom;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public void initView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(R$id.cl_first_item);
        ImageView imageView = (ImageView) view.findViewById(R$id.iv_first_item);
        TextView textView = (TextView) view.findViewById(R$id.tv_first_item);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) view.findViewById(R$id.cl_second_item);
        ImageView imageView2 = (ImageView) view.findViewById(R$id.iv_second_item);
        TextView textView2 = (TextView) view.findViewById(R$id.tv_second_item);
        ConstraintLayout constraintLayout3 = (ConstraintLayout) view.findViewById(R$id.cl_third_item);
        ImageView imageView3 = (ImageView) view.findViewById(R$id.iv_third_item);
        TextView textView3 = (TextView) view.findViewById(R$id.tv_third_item);
        ConstraintLayout constraintLayout4 = (ConstraintLayout) view.findViewById(R$id.cl_cancel);
        Bundle arguments = getArguments();
        if (arguments != null && arguments.getBoolean("showShare")) {
            imageView.setImageResource(R$drawable.ic_share_black);
            textView.setText(Resource.getString(R$string.dialog_share_title));
            textView.setTextColor(Resource.INSTANCE.getColor(R$color.color_191919));
            constraintLayout.setVisibility(this.secondVisibility);
        }
        imageView2.setImageResource(R$drawable.ic_public_post);
        textView2.setText(Resource.getString(R$string.dialog_public_title));
        Resource resource = Resource.INSTANCE;
        textView2.setTextColor(resource.getColor(R$color.color_191919));
        constraintLayout2.setVisibility(this.firstVisibility);
        Intrinsics.checkNotNull(constraintLayout2);
        ViewExtensionsKt.gone(constraintLayout2);
        imageView3.setImageResource(R$drawable.ic_delete_post);
        textView3.setText(Resource.getString(R$string.dialog_delete_title));
        textView3.setTextColor(resource.getColor(R$color.color_FF2842));
        constraintLayout3.setVisibility(this.secondVisibility);
        Intrinsics.checkNotNull(constraintLayout4);
        ViewExtensionsKt.setOnThrottleClickListener(constraintLayout4, new Function0<Unit>() { // from class: com.tmall.campus.ui.widget.dialog.PublicAndDeletePostBottomDialog.initView.1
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
                PublicAndDeletePostBottomDialog.this.dismiss();
            }
        });
        if (constraintLayout != null) {
            ViewExtensionsKt.setOnThrottleClickListener(constraintLayout, new Function0<Unit>() { // from class: com.tmall.campus.ui.widget.dialog.PublicAndDeletePostBottomDialog.initView.2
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
                    Function0<Unit> onSharePostListener = PublicAndDeletePostBottomDialog.this.getOnSharePostListener();
                    if (onSharePostListener != null) {
                        onSharePostListener.invoke();
                    }
                    PublicAndDeletePostBottomDialog.this.dismiss();
                }
            });
        }
        ViewExtensionsKt.setOnThrottleClickListener(constraintLayout2, new Function0<Unit>() { // from class: com.tmall.campus.ui.widget.dialog.PublicAndDeletePostBottomDialog.initView.3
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
                Function0 function0 = PublicAndDeletePostBottomDialog.this.onPublicPostListener;
                if (function0 != null) {
                    function0.invoke();
                }
                PublicAndDeletePostBottomDialog.this.dismiss();
            }
        });
        ViewExtensionsKt.setOnThrottleClickListener(constraintLayout3, new Function0<Unit>() { // from class: com.tmall.campus.ui.widget.dialog.PublicAndDeletePostBottomDialog.initView.4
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
                Function0 function0 = PublicAndDeletePostBottomDialog.this.onDeletePostListener;
                if (function0 != null) {
                    function0.invoke();
                }
                PublicAndDeletePostBottomDialog.this.dismiss();
            }
        });
    }

    public final void setOnPublicListener(@Nullable Function0<Unit> listener) {
        this.onPublicPostListener = listener;
    }

    public final void setOnDeleteListener(@Nullable Function0<Unit> listener) {
        this.onDeletePostListener = listener;
    }

    public final void setFirstItemVisibility(int visibility) {
        this.firstVisibility = visibility;
    }
}
