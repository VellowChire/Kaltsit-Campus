package com.tmall.campus.p1499ui.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.R$id;
import com.tmall.campus.p1499ui.R$layout;
import com.tmall.campus.p1499ui.bean.SchoolToolsRightInfo;
import com.tmall.campus.p1499ui.util.Resource;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ItemHeaderDecoration.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 )2\u00020\u0001:\u0001)B\u001d\u0012\u0006\u0010%\u001a\u00020$\u0012\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b¢\u0006\u0004\b'\u0010(J!\u0010\u0006\u001a\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000e\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R$\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006*"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/ItemHeaderDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "Lkotlin/Function1;", "", "", "listener", "setCheckListener", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/graphics/Canvas;", "canvas", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroidx/recyclerview/widget/RecyclerView$State;", "state", "onDrawOver", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", "view", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V", "position", "drawHeader", "(Landroidx/recyclerview/widget/RecyclerView;ILandroid/graphics/Canvas;)V", "mTitleHeight", "I", "", "Lcom/tmall/campus/ui/bean/SchoolToolsRightInfo;", "rightList", "Ljava/util/List;", "Landroid/view/LayoutInflater;", "mInflater", "Landroid/view/LayoutInflater;", "rightItemCheckListener", "Lkotlin/jvm/functions/Function1;", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "datas", "<init>", "(Landroid/content/Context;Ljava/util/List;)V", "Companion", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nItemHeaderDecoration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ItemHeaderDecoration.kt\ncom/tmall/campus/ui/widget/ItemHeaderDecoration\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,164:1\n766#2:165\n857#2,2:166\n*S KotlinDebug\n*F\n+ 1 ItemHeaderDecoration.kt\ncom/tmall/campus/ui/widget/ItemHeaderDecoration\n*L\n152#1:165\n152#1:166,2\n*E\n"})
public final class ItemHeaderDecoration extends RecyclerView.ItemDecoration {

    @NotNull
    public static String currentTag = "0";

    @NotNull
    public final LayoutInflater mInflater;
    public final int mTitleHeight;

    @Nullable
    public Function1<? super Integer, Unit> rightItemCheckListener;

    @NotNull
    public List<SchoolToolsRightInfo> rightList;

    public ItemHeaderDecoration(@NotNull Context context, @NotNull List<SchoolToolsRightInfo> datas) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(datas, "datas");
        this.rightList = datas;
        this.mTitleHeight = (int) TypedValue.applyDimension(1, 30.0f, context.getResources().getDisplayMetrics());
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        this.mInflater = layoutInflaterFrom;
    }

    public final void setCheckListener(@NotNull Function1<? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.rightItemCheckListener = listener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDrawOver(@NotNull Canvas canvas, @NotNull RecyclerView parent, @NotNull RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        if (this.rightList.isEmpty()) {
            return;
        }
        RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
        GridLayoutManager.SpanSizeLookup spanSizeLookup = ((GridLayoutManager) layoutManager).getSpanSizeLookup();
        RecyclerView.LayoutManager layoutManager2 = parent.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager2, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        int iFindFirstVisibleItemPosition = ((LinearLayoutManager) layoutManager2).findFirstVisibleItemPosition();
        Integer numValueOf = spanSizeLookup != null ? Integer.valueOf(spanSizeLookup.getSpanSize(iFindFirstVisibleItemPosition)) : null;
        RecyclerView.ViewHolder viewHolderFindViewHolderForLayoutPosition = parent.findViewHolderForLayoutPosition(iFindFirstVisibleItemPosition);
        View view = viewHolderFindViewHolderForLayoutPosition != null ? viewHolderFindViewHolderForLayoutPosition.itemView : null;
        if (view != null) {
            String tag = this.rightList.get(iFindFirstVisibleItemPosition).getTag();
            boolean z = false;
            if (!TextUtils.equals(this.rightList.get(iFindFirstVisibleItemPosition).getTag(), this.rightList.get(iFindFirstVisibleItemPosition + 1).getTag()) || !TextUtils.equals(this.rightList.get(iFindFirstVisibleItemPosition).getTag(), this.rightList.get(iFindFirstVisibleItemPosition + 2).getTag()) || !TextUtils.equals(this.rightList.get(iFindFirstVisibleItemPosition).getTag(), this.rightList.get(iFindFirstVisibleItemPosition + 3).getTag()) || !TextUtils.equals(this.rightList.get(iFindFirstVisibleItemPosition).getTag(), this.rightList.get(iFindFirstVisibleItemPosition + 4).getTag())) {
                tag = this.rightList.get(iFindFirstVisibleItemPosition).getTag();
                if (numValueOf != null && numValueOf.intValue() == 1 && view.getHeight() + view.getTop() < this.mTitleHeight) {
                    canvas.save();
                    canvas.translate(0.0f, (view.getHeight() + view.getTop()) - this.mTitleHeight);
                    z = true;
                }
            }
            drawHeader(parent, iFindFirstVisibleItemPosition, canvas);
            if (z) {
                canvas.restore();
            }
            if (TextUtils.equals(tag, currentTag)) {
                return;
            }
            currentTag = tag;
            Integer numValueOf2 = Integer.valueOf(tag);
            Function1<? super Integer, Unit> function1 = this.rightItemCheckListener;
            if (function1 != null) {
                Intrinsics.checkNotNull(numValueOf2);
                function1.invoke(numValueOf2);
            }
        }
    }

    public final void drawHeader(RecyclerView parent, int position, Canvas canvas) {
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        View viewInflate = this.mInflater.inflate(R$layout.item_school_right_title, (ViewGroup) parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        View viewFindViewById = viewInflate.findViewById(R$id.tv_title);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) viewFindViewById).setText(this.rightList.get(position).getTitle());
        ViewGroup.LayoutParams layoutParams = viewInflate.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) layoutParams;
        viewInflate.setLayoutParams(layoutParams2);
        int i = ((ViewGroup.MarginLayoutParams) layoutParams2).width;
        if (i == -2) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec((parent.getWidth() - parent.getPaddingLeft()) - parent.getPaddingRight(), Integer.MIN_VALUE);
        } else if (i == -1) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec((parent.getWidth() - parent.getPaddingLeft()) - parent.getPaddingRight(), 1073741824);
        } else {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i, 1073741824);
        }
        int i2 = ((ViewGroup.MarginLayoutParams) layoutParams2).height;
        if (i2 == -2) {
            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec((parent.getHeight() - parent.getPaddingTop()) - parent.getPaddingBottom(), Integer.MIN_VALUE);
        } else if (i2 == -1) {
            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec((parent.getHeight() - parent.getPaddingTop()) - parent.getPaddingBottom(), 1073741824);
        } else {
            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(this.mTitleHeight, 1073741824);
        }
        viewInflate.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        viewInflate.layout(parent.getPaddingLeft(), parent.getPaddingTop(), parent.getPaddingLeft() + viewInflate.getMeasuredWidth(), parent.getPaddingTop() + viewInflate.getMeasuredHeight());
        viewInflate.draw(canvas);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        super.getItemOffsets(outRect, view, parent, state);
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        try {
            String tag = ((SchoolToolsRightInfo) CollectionsKt___CollectionsKt.reversed(this.rightList).get(0)).getTag();
            List<SchoolToolsRightInfo> list = this.rightList;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (Intrinsics.areEqual(((SchoolToolsRightInfo) obj).getTag(), tag)) {
                    arrayList.add(obj);
                }
            }
            int size = this.rightList.size() - ((arrayList.size() - 1) % 4);
            if (childAdapterPosition >= this.rightList.size() || size > childAdapterPosition) {
                return;
            }
            outRect.bottom = (int) Resource.getDimens(R$dimen.dp_24);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
