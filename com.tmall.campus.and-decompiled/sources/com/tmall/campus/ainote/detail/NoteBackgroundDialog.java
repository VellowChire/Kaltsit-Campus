package com.tmall.campus.ainote.detail;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.ainote.R$drawable;
import com.tmall.campus.ainote.R$id;
import com.tmall.campus.ainote.R$layout;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseBottomDialog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NoteBackgroundDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u0006H\u0016J\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\rH\u0016J\u001a\u0010\u000e\u001a\u00020\u00002\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004J\u000e\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0005R\u001c\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m86443d2 = {"Lcom/tmall/campus/ainote/detail/NoteBackgroundDialog;", "Lcom/tmall/campus/ui/base/BaseBottomDialog;", "()V", "onConfirm", "Lkotlin/Function1;", "", "", "selectedType", "getDialogLayoutId", "", WeexContainerFragment.KEY_INIT_DATA, "initView", "view", "Landroid/view/View;", "setOnConfirmListener", "listener", "setSelectedType", "type", "Companion", "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class NoteBackgroundDialog extends BaseBottomDialog {

    @Nullable
    public Function1<? super String, Unit> onConfirm;

    @NotNull
    public String selectedType = "LINED";

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public void initData() {
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public int getDialogLayoutId() {
        return R$layout.dialog_note_background;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public void initView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ImageView imageView = (ImageView) view.findViewById(R$id.iv_close);
        View viewFindViewById = view.findViewById(R$id.tv_done);
        final FrameLayout frameLayout = (FrameLayout) view.findViewById(R$id.fl_bg_lined);
        final FrameLayout frameLayout2 = (FrameLayout) view.findViewById(R$id.fl_bg_plain);
        final ImageView imageView2 = (ImageView) view.findViewById(R$id.iv_check_lined);
        final ImageView imageView3 = (ImageView) view.findViewById(R$id.iv_check_plain);
        initView$updateSelection(this, frameLayout, imageView2, frameLayout2, imageView3);
        Intrinsics.checkNotNull(frameLayout);
        ViewExtensionsKt.setOnThrottleClickListener(frameLayout, new Function0<Unit>() { // from class: com.tmall.campus.ainote.detail.NoteBackgroundDialog.initView.1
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
                NoteBackgroundDialog.this.selectedType = "LINED";
                NoteBackgroundDialog.initView$updateSelection(NoteBackgroundDialog.this, frameLayout, imageView2, frameLayout2, imageView3);
            }
        });
        Intrinsics.checkNotNull(frameLayout2);
        ViewExtensionsKt.setOnThrottleClickListener(frameLayout2, new Function0<Unit>() { // from class: com.tmall.campus.ainote.detail.NoteBackgroundDialog.initView.2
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
                NoteBackgroundDialog.this.selectedType = "PLAIN";
                NoteBackgroundDialog.initView$updateSelection(NoteBackgroundDialog.this, frameLayout, imageView2, frameLayout2, imageView3);
            }
        });
        Intrinsics.checkNotNull(imageView);
        ViewExtensionsKt.setOnThrottleClickListener(imageView, new Function0<Unit>() { // from class: com.tmall.campus.ainote.detail.NoteBackgroundDialog.initView.3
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
                NoteBackgroundDialog.this.dismiss();
            }
        });
        Intrinsics.checkNotNull(viewFindViewById);
        ViewExtensionsKt.setOnThrottleClickListener(viewFindViewById, new Function0<Unit>() { // from class: com.tmall.campus.ainote.detail.NoteBackgroundDialog.initView.4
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
                Function1 function1 = NoteBackgroundDialog.this.onConfirm;
                if (function1 != null) {
                    function1.invoke(NoteBackgroundDialog.this.selectedType);
                }
                NoteBackgroundDialog.this.dismiss();
            }
        });
    }

    public static final void initView$updateSelection(NoteBackgroundDialog noteBackgroundDialog, FrameLayout frameLayout, ImageView imageView, FrameLayout frameLayout2, ImageView imageView2) {
        if (Intrinsics.areEqual(noteBackgroundDialog.selectedType, "LINED")) {
            frameLayout.setBackgroundResource(R$drawable.bg_note_bg_card_selected);
            imageView.setVisibility(0);
            frameLayout2.setBackgroundResource(R$drawable.bg_note_bg_card_unselected);
            imageView2.setVisibility(8);
            return;
        }
        frameLayout.setBackgroundResource(R$drawable.bg_note_bg_card_unselected);
        imageView.setVisibility(8);
        frameLayout2.setBackgroundResource(R$drawable.bg_note_bg_card_selected);
        imageView2.setVisibility(0);
    }

    @NotNull
    public final NoteBackgroundDialog setSelectedType(@NotNull String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.selectedType = type;
        return this;
    }

    @NotNull
    public final NoteBackgroundDialog setOnConfirmListener(@NotNull Function1<? super String, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onConfirm = listener;
        return this;
    }
}
