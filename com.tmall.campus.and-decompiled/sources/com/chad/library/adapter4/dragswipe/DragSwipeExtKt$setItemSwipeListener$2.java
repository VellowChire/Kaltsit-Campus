package com.chad.library.adapter4.dragswipe;

import android.graphics.Canvas;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: DragSwipeExt.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m86442d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\n¢\u0006\u0002\b\u000b"}, m86443d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Landroid/graphics/Canvas;", "<anonymous parameter 1>", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "<anonymous parameter 2>", "", "<anonymous parameter 3>", "<anonymous parameter 4>", "", "invoke"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 176)
@SourceDebugExtension({"SMAP\nDragSwipeExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragSwipeExt.kt\ncom/chad/library/adapter4/dragswipe/DragSwipeExtKt$setItemSwipeListener$2\n*L\n1#1,85:1\n*E\n"})
public final class DragSwipeExtKt$setItemSwipeListener$2 extends Lambda implements Function5<Canvas, RecyclerView.ViewHolder, Float, Float, Boolean, Unit> {
    public static final DragSwipeExtKt$setItemSwipeListener$2 INSTANCE = new DragSwipeExtKt$setItemSwipeListener$2();

    public DragSwipeExtKt$setItemSwipeListener$2() {
        super(5);
    }

    public final void invoke(@NotNull Canvas canvas, @NotNull RecyclerView.ViewHolder viewHolder, float f, float f2, boolean z) {
        Intrinsics.checkNotNullParameter(canvas, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(viewHolder, "<anonymous parameter 1>");
    }

    @Override // kotlin.jvm.functions.Function5
    public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas, RecyclerView.ViewHolder viewHolder, Float f, Float f2, Boolean bool) {
        invoke(canvas, viewHolder, f.floatValue(), f2.floatValue(), bool.booleanValue());
        return Unit.INSTANCE;
    }
}
