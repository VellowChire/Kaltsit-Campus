package com.tmall.campus.utils.extensions;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: RecyclerViewExtensions.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0004"}, m86443d2 = {"scrollToBottom", "", "Landroidx/recyclerview/widget/RecyclerView;", "smoothScrollToBottom", "campus_utils_release"}, m86444k = 2, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class RecyclerViewExtensionsKt {
    public static final void scrollToBottom(@NotNull final RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "<this>");
        recyclerView.post(new Runnable() { // from class: com.tmall.campus.utils.extensions.RecyclerViewExtensionsKt$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                RecyclerViewExtensionsKt.scrollToBottom$lambda$0(recyclerView);
            }
        });
    }

    public static final void scrollToBottom$lambda$0(RecyclerView this_scrollToBottom) {
        Intrinsics.checkNotNullParameter(this_scrollToBottom, "$this_scrollToBottom");
        RecyclerView.Adapter adapter = this_scrollToBottom.getAdapter();
        int itemCount = (adapter != null ? adapter.getItemCount() : 0) - 1;
        if (itemCount > 0) {
            this_scrollToBottom.scrollToPosition(itemCount);
        }
    }

    public static final void smoothScrollToBottom(@NotNull final RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "<this>");
        recyclerView.post(new Runnable() { // from class: com.tmall.campus.utils.extensions.RecyclerViewExtensionsKt$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                RecyclerViewExtensionsKt.smoothScrollToBottom$lambda$1(recyclerView);
            }
        });
    }

    public static final void smoothScrollToBottom$lambda$1(RecyclerView this_smoothScrollToBottom) {
        Intrinsics.checkNotNullParameter(this_smoothScrollToBottom, "$this_smoothScrollToBottom");
        RecyclerView.Adapter adapter = this_smoothScrollToBottom.getAdapter();
        int itemCount = (adapter != null ? adapter.getItemCount() : 0) - 1;
        if (itemCount > 0) {
            this_smoothScrollToBottom.smoothScrollToPosition(itemCount);
        }
    }
}
