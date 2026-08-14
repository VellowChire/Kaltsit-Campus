package com.tmall.campus.assistant.session.history.adapter;

import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.ali.user.mobile.app.constant.UTConstant;
import com.tmall.campus.assistant.session.history.adapter.HistoryAdapter;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: HistoryItemTouchHelperCallback.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010'\u001a\u00020&¢\u0006\u0004\bC\u0010DJ\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0018JG\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001f\u0010 J!\u0010!\u001a\u00020\u00162\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001d\u001a\u00020\u0006H\u0016¢\u0006\u0004\b!\u0010\u0018J\u001f\u0010\"\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b$\u0010%R\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010)\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010+\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010-\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010,R\u0016\u0010.\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010,R\u0016\u0010/\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R?\u00104\u001a\u001f\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b2\u0012\b\b3\u0012\u0004\b\b(\u0005\u0012\u0004\u0012\u00020\u0016\u0018\u0001018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R?\u0010:\u001a\u001f\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b2\u0012\b\b3\u0012\u0004\b\b(\u0005\u0012\u0004\u0012\u00020\u0016\u0018\u0001018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u00105\u001a\u0004\b;\u00107\"\u0004\b<\u00109R$\u0010=\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010B¨\u0006E"}, m86443d2 = {"Lcom/tmall/campus/assistant/session/history/adapter/HistoryItemTouchHelperCallback;", "Landroidx/recyclerview/widget/ItemTouchHelper$Callback;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "viewHolder", "", "getMovementFlags", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)I", "target", "", "onMove", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Z", "isItemViewSwipeEnabled", "()Z", "", "getSwipeThreshold", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)F", "defaultValue", "getSwipeEscapeVelocity", "(F)F", "direction", "", "onSwiped", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "Landroid/graphics/Canvas;", "c", "dX", "dY", "actionState", "isCurrentlyActive", "onChildDraw", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;FFIZ)V", "onSelectedChanged", "clearView", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "getSlideLimitation", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)I", "Lcom/tmall/campus/assistant/session/history/adapter/HistoryAdapter;", "adapter", "Lcom/tmall/campus/assistant/session/history/adapter/HistoryAdapter;", "scrollDistance", UTConstant.Args.UT_SUCCESS_F, "isNeedRecover", "Z", "isCanScrollLeft", "isCanScrollRight", "deleteBtnWidth", "I", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "onOpen", "Lkotlin/jvm/functions/Function1;", "getOnOpen", "()Lkotlin/jvm/functions/Function1;", "setOnOpen", "(Lkotlin/jvm/functions/Function1;)V", "onClose", "getOnClose", "setOnClose", "lastOpenViewHolder", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "getLastOpenViewHolder", "()Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "setLastOpenViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "<init>", "(Lcom/tmall/campus/assistant/session/history/adapter/HistoryAdapter;)V", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class HistoryItemTouchHelperCallback extends ItemTouchHelper.Callback {

    @NotNull
    public final HistoryAdapter adapter;
    public int deleteBtnWidth;
    public boolean isCanScrollLeft;
    public boolean isCanScrollRight;
    public boolean isNeedRecover;

    @Nullable
    public RecyclerView.ViewHolder lastOpenViewHolder;

    @Nullable
    public Function1<? super RecyclerView.ViewHolder, Unit> onClose;

    @Nullable
    public Function1<? super RecyclerView.ViewHolder, Unit> onOpen;
    public float scrollDistance;

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public float getSwipeEscapeVelocity(float defaultValue) {
        return defaultValue * 100;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public float getSwipeThreshold(@NotNull RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        return 1.5f;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    /* JADX INFO: renamed from: isItemViewSwipeEnabled */
    public boolean get_isItemViewSwipeEnabled() {
        return true;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public boolean onMove(@NotNull RecyclerView recyclerView, @NotNull RecyclerView.ViewHolder viewHolder, @NotNull RecyclerView.ViewHolder target) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(target, "target");
        return false;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public void onSwiped(@NotNull RecyclerView.ViewHolder viewHolder, int direction) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
    }

    public HistoryItemTouchHelperCallback(@NotNull HistoryAdapter adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.adapter = adapter;
        this.isNeedRecover = true;
    }

    @Nullable
    public final RecyclerView.ViewHolder getLastOpenViewHolder() {
        return this.lastOpenViewHolder;
    }

    public final void setLastOpenViewHolder(@Nullable RecyclerView.ViewHolder viewHolder) {
        this.lastOpenViewHolder = viewHolder;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public int getMovementFlags(@NotNull RecyclerView recyclerView, @NotNull RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        return ItemTouchHelper.Callback.makeMovementFlags(0, viewHolder instanceof HistoryAdapter.ItemViewHolder ? 4 : 0);
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public void onChildDraw(@NotNull Canvas c, @NotNull RecyclerView recyclerView, @NotNull RecyclerView.ViewHolder viewHolder, float dX, float dY, int actionState, boolean isCurrentlyActive) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (actionState == 1) {
            if (this.deleteBtnWidth <= 0) {
                this.deleteBtnWidth = getSlideLimitation(viewHolder);
            }
            int scrollX = viewHolder.itemView.getScrollX();
            if (dX < 0.0f && this.isCanScrollLeft && scrollX <= this.deleteBtnWidth) {
                double dAbs = Math.abs(dX);
                int i = this.deleteBtnWidth;
                if (dAbs > i) {
                    dX = -i;
                }
                if (!this.isNeedRecover) {
                    int i2 = i + ((int) dX);
                    if (i2 > scrollX) {
                        scrollX = i2;
                    }
                    viewHolder.itemView.scrollTo(scrollX, 0);
                    return;
                }
                viewHolder.itemView.scrollTo(-((int) dX), 0);
                this.scrollDistance = dX;
                return;
            }
            if (dX > 0.0f && this.isCanScrollLeft) {
                viewHolder.itemView.scrollTo(0, 0);
                this.scrollDistance = 0.0f;
                return;
            }
            if (dX > 0.0f && this.isCanScrollRight && scrollX >= 0) {
                if (!this.isNeedRecover) {
                    if (Math.abs(dX) > Math.abs(scrollX)) {
                        dX = scrollX;
                    }
                    viewHolder.itemView.scrollTo((int) dX, 0);
                    return;
                } else {
                    double dAbs2 = Math.abs(dX);
                    int i3 = this.deleteBtnWidth;
                    if (dAbs2 > i3) {
                        dX = i3;
                    }
                    viewHolder.itemView.scrollTo(i3 - ((int) dX), 0);
                    this.scrollDistance = dX;
                    return;
                }
            }
            if (dX >= 0.0f || !this.isCanScrollRight) {
                return;
            }
            viewHolder.itemView.scrollTo(this.deleteBtnWidth, 0);
            this.scrollDistance = this.deleteBtnWidth;
            return;
        }
        super.onChildDraw(c, recyclerView, viewHolder, dX, dY, actionState, isCurrentlyActive);
    }

    public final int getSlideLimitation(RecyclerView.ViewHolder viewHolder) {
        View itemView = viewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        if (itemView instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) itemView;
            if (viewGroup.getChildCount() > 1) {
                View childAt = viewGroup.getChildAt(1);
                if (childAt.getWidth() > 0) {
                    return childAt.getWidth();
                }
                return (int) (80 * viewHolder.itemView.getContext().getResources().getDisplayMetrics().density);
            }
        }
        return (int) (80 * viewHolder.itemView.getContext().getResources().getDisplayMetrics().density);
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public void onSelectedChanged(@Nullable RecyclerView.ViewHolder viewHolder, int actionState) {
        if (actionState != 0) {
            if (viewHolder != null) {
                this.isNeedRecover = true;
                this.scrollDistance = 0.0f;
                this.isCanScrollLeft = false;
                this.isCanScrollRight = false;
                if (viewHolder.itemView.getScrollX() > 0) {
                    this.isCanScrollRight = true;
                } else {
                    this.isCanScrollLeft = true;
                }
            }
        } else if (Math.abs(this.scrollDistance) >= this.deleteBtnWidth / 2) {
            this.isNeedRecover = false;
        }
        super.onSelectedChanged(viewHolder, actionState);
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public void clearView(@NotNull RecyclerView recyclerView, @NotNull RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        super.clearView(recyclerView, viewHolder);
        if (viewHolder.itemView.getScrollX() >= this.deleteBtnWidth / 2) {
            View itemView = viewHolder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            ViewExtensionsKt.smoothToHorizontal$default(itemView, this.deleteBtnWidth, 0, 2, null);
            Function1<? super RecyclerView.ViewHolder, Unit> function1 = this.onOpen;
            if (function1 != null) {
                function1.invoke(viewHolder);
            }
            this.lastOpenViewHolder = viewHolder;
            return;
        }
        View itemView2 = viewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
        ViewExtensionsKt.smoothToHorizontal$default(itemView2, 0, 0, 2, null);
        Function1<? super RecyclerView.ViewHolder, Unit> function12 = this.onClose;
        if (function12 != null) {
            function12.invoke(viewHolder);
        }
    }
}
