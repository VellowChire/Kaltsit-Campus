package com.tmall.campus.ainote.detail;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.ainote.R$drawable;
import com.tmall.campus.ainote.R$id;
import com.tmall.campus.ainote.R$layout;
import com.tmall.campus.ainote.R$string;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseBottomDialog;
import com.tmall.campus.p1499ui.util.Resource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NoteDetailMoreDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\tH\u0016J\u0010\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0015\u0010\u0013\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0014J\u0014\u0010\u0016\u001a\u00020\u00002\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\bJ\u0014\u0010\u0018\u001a\u00020\u00002\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\bJ\u0014\u0010\u0019\u001a\u00020\u00002\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\bJ\u000e\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u0004R\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0005R\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0005R\u0016\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, m86443d2 = {"Lcom/tmall/campus/ainote/detail/NoteDetailMoreDialog;", "Lcom/tmall/campus/ui/base/BaseBottomDialog;", "()V", "collected", "", "Ljava/lang/Boolean;", "isAuthor", "onBackgroundClick", "Lkotlin/Function0;", "", "onDeleteClick", "onFavoriteClick", "showBackground", "getDialogLayoutId", "", WeexContainerFragment.KEY_INIT_DATA, "initView", "view", "Landroid/view/View;", "setCollected", "(Ljava/lang/Boolean;)Lcom/tmall/campus/ainote/detail/NoteDetailMoreDialog;", "setIsAuthor", "setOnBackgroundClickListener", "listener", "setOnDeleteClickListener", "setOnFavoriteClickListener", "setShowBackground", "show", "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class NoteDetailMoreDialog extends BaseBottomDialog {

    @Nullable
    public Boolean collected;

    @Nullable
    public Boolean isAuthor;

    @Nullable
    public Function0<Unit> onBackgroundClick;

    @Nullable
    public Function0<Unit> onDeleteClick;

    @Nullable
    public Function0<Unit> onFavoriteClick;
    public boolean showBackground = true;

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public void initData() {
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public int getDialogLayoutId() {
        return R$layout.dialog_note_detail_more;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public void initView(@NotNull View view) {
        String string;
        Resource resource;
        int i;
        Intrinsics.checkNotNullParameter(view, "view");
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R$id.ll_favorite);
        TextView textView = (TextView) view.findViewById(R$id.tv_favorite);
        LinearLayout linearLayout2 = (LinearLayout) view.findViewById(R$id.ll_note_background);
        LinearLayout linearLayout3 = (LinearLayout) view.findViewById(R$id.ll_delete_note);
        TextView textView2 = (TextView) view.findViewById(R$id.tv_cancel);
        ImageView imageView = (ImageView) view.findViewById(R$id.iv_favorite);
        Boolean bool = this.isAuthor;
        Boolean bool2 = Boolean.TRUE;
        boolean zAreEqual = Intrinsics.areEqual(bool, bool2);
        Intrinsics.checkNotNull(linearLayout3);
        if (zAreEqual) {
            ViewExtensionsKt.visible(linearLayout3);
        } else {
            ViewExtensionsKt.gone(linearLayout3);
        }
        boolean z = this.showBackground;
        Intrinsics.checkNotNull(linearLayout2);
        if (z) {
            ViewExtensionsKt.visible(linearLayout2);
        } else {
            ViewExtensionsKt.gone(linearLayout2);
        }
        if (this.collected != null) {
            Intrinsics.checkNotNull(linearLayout);
            ViewExtensionsKt.visible(linearLayout);
            if (Intrinsics.areEqual(this.collected, bool2)) {
                string = Resource.getString(R$string.note_detail_more_unfavorite);
            } else {
                string = Resource.getString(R$string.note_detail_more_favorite);
            }
            textView.setText(string);
            if (Intrinsics.areEqual(this.collected, bool2)) {
                resource = Resource.INSTANCE;
                i = R$color.color_8474FF;
            } else {
                resource = Resource.INSTANCE;
                i = R$color.color_191919;
            }
            textView.setTextColor(resource.getColor(i));
            imageView.setImageResource(Intrinsics.areEqual(this.collected, bool2) ? R$drawable.ic_note_detail_collected : R$drawable.ic_note_detail_collect);
        } else {
            Intrinsics.checkNotNull(linearLayout);
            ViewExtensionsKt.gone(linearLayout);
        }
        ViewExtensionsKt.setOnThrottleClickListener(linearLayout, new Function0<Unit>() { // from class: com.tmall.campus.ainote.detail.NoteDetailMoreDialog.initView.1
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
                Function0 function0 = NoteDetailMoreDialog.this.onFavoriteClick;
                if (function0 != null) {
                    function0.invoke();
                }
                NoteDetailMoreDialog.this.dismiss();
            }
        });
        ViewExtensionsKt.setOnThrottleClickListener(linearLayout2, new Function0<Unit>() { // from class: com.tmall.campus.ainote.detail.NoteDetailMoreDialog.initView.2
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
                Function0 function0 = NoteDetailMoreDialog.this.onBackgroundClick;
                if (function0 != null) {
                    function0.invoke();
                }
                NoteDetailMoreDialog.this.dismiss();
            }
        });
        ViewExtensionsKt.setOnThrottleClickListener(linearLayout3, new Function0<Unit>() { // from class: com.tmall.campus.ainote.detail.NoteDetailMoreDialog.initView.3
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
                Function0 function0 = NoteDetailMoreDialog.this.onDeleteClick;
                if (function0 != null) {
                    function0.invoke();
                }
                NoteDetailMoreDialog.this.dismiss();
            }
        });
        Intrinsics.checkNotNull(textView2);
        ViewExtensionsKt.setOnThrottleClickListener(textView2, new Function0<Unit>() { // from class: com.tmall.campus.ainote.detail.NoteDetailMoreDialog.initView.4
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
                NoteDetailMoreDialog.this.dismiss();
            }
        });
    }

    @NotNull
    public final NoteDetailMoreDialog setIsAuthor(@Nullable Boolean isAuthor) {
        this.isAuthor = isAuthor;
        return this;
    }

    @NotNull
    public final NoteDetailMoreDialog setCollected(@Nullable Boolean collected) {
        this.collected = collected;
        return this;
    }

    @NotNull
    public final NoteDetailMoreDialog setShowBackground(boolean show) {
        this.showBackground = show;
        return this;
    }

    @NotNull
    public final NoteDetailMoreDialog setOnDeleteClickListener(@NotNull Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onDeleteClick = listener;
        return this;
    }

    @NotNull
    public final NoteDetailMoreDialog setOnBackgroundClickListener(@NotNull Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onBackgroundClick = listener;
        return this;
    }

    @NotNull
    public final NoteDetailMoreDialog setOnFavoriteClickListener(@NotNull Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onFavoriteClick = listener;
        return this;
    }
}
