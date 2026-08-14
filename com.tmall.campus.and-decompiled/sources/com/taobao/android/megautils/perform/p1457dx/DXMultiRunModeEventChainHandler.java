package com.taobao.android.megautils.perform.p1457dx;

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.eventchain.DXEventChainEventHandler;
import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dinamicx.thread.DXRunnableManager;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: DXMultiRunModeEventChainHandler.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J5\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0012\u0010\r\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0002\u0010\u0012R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0013"}, m86443d2 = {"Lcom/taobao/android/megautils/perform/dx/DXMultiRunModeEventChainHandler;", "Lcom/taobao/android/dinamicx/eventchain/DXEventChainEventHandler;", "()V", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroid/support/v7/widget/RecyclerView;", "setRecyclerView", "(Landroid/support/v7/widget/RecyclerView;)V", "handleEvent", "", "event", "Lcom/taobao/android/dinamicx/expression/event/DXEvent;", "args", "", "", "runtimeContext", "Lcom/taobao/android/dinamicx/DXRuntimeContext;", "(Lcom/taobao/android/dinamicx/expression/event/DXEvent;[Ljava/lang/Object;Lcom/taobao/android/dinamicx/DXRuntimeContext;)V", "megaUtils_release"}, m86444k = 1, m86445mv = {1, 4, 1})
public class DXMultiRunModeEventChainHandler extends DXEventChainEventHandler {

    @Nullable
    private RecyclerView recyclerView;

    @Nullable
    public final RecyclerView getRecyclerView() {
        return this.recyclerView;
    }

    public final void setRecyclerView(@Nullable RecyclerView recyclerView) {
        this.recyclerView = recyclerView;
    }

    @Override // com.taobao.android.dinamicx.eventchain.DXEventChainEventHandler, com.taobao.android.dinamicx.DXAbsEventHandler, com.taobao.android.dinamicx.IDXEventHandler
    public void handleEvent(@Nullable final DXEvent event, @Nullable Object[] args, @Nullable final DXRuntimeContext runtimeContext) {
        Object obj;
        if (args == null || args.length == 0 || (obj = args[0]) == null || TextUtils.isEmpty(String.valueOf(obj))) {
            return;
        }
        if (args.length == 1 || args[args.length - 1] == null) {
            super.handleEvent(event, args, runtimeContext);
            return;
        }
        String strValueOf = String.valueOf(args[args.length - 1]);
        int iHashCode = strValueOf.hashCode();
        if (iHashCode != -2017976178) {
            if (iHashCode == 2112570534 && strValueOf.equals("runModeRvIdle")) {
                final Object[] array = ArraysKt___ArraysKt.dropLast(args, 1).toArray(new Object[0]);
                if (array == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                DXRunnableManager.runOnUIThread(new Runnable() { // from class: com.taobao.android.megautils.perform.dx.DXMultiRunModeEventChainHandler.handleEvent.2
                    @Override // java.lang.Runnable
                    public void run() {
                        RecyclerView recyclerView;
                        if (DXMultiRunModeEventChainHandler.this.getRecyclerView() == null || ((recyclerView = DXMultiRunModeEventChainHandler.this.getRecyclerView()) != null && recyclerView.getScrollState() == 0)) {
                            DXMultiRunModeEventChainHandler.super.handleEvent(event, array, runtimeContext);
                        } else {
                            DXRunnableManager.runOnUIThread(this);
                        }
                    }
                });
                return;
            }
        } else if (strValueOf.equals("runModePost")) {
            final Object[] array2 = ArraysKt___ArraysKt.dropLast(args, 1).toArray(new Object[0]);
            if (array2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            DXRunnableManager.runOnUIThread(new Runnable() { // from class: com.taobao.android.megautils.perform.dx.DXMultiRunModeEventChainHandler.handleEvent.1
                @Override // java.lang.Runnable
                public final void run() {
                    DXMultiRunModeEventChainHandler.super.handleEvent(event, array2, runtimeContext);
                }
            });
            return;
        }
        super.handleEvent(event, args, runtimeContext);
    }
}
