package com.tmall.campus.course;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CourseSectionNoAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001 B!\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010\u0007\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u000f\u001a\u00020\u00052\n\u0010\u000e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R$\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006!"}, m86443d2 = {"Lcom/tmall/campus/course/CourseSectionNoAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tmall/campus/course/CourseSectionNoAdapter$MyCommentViewHolder;", "Lkotlin/Function1;", "", "", "listener", "setOnItemClickListener", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/view/ViewGroup;", "viewGroup", "i", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/tmall/campus/course/CourseSectionNoAdapter$MyCommentViewHolder;", "holder", "onBindViewHolder", "(Lcom/tmall/campus/course/CourseSectionNoAdapter$MyCommentViewHolder;I)V", "getItemCount", "()I", "", "Lcom/tmall/campus/course/CourseSectionNoInfo;", "dataList", "Ljava/util/List;", "Landroid/view/LayoutInflater;", "mInflater", "Landroid/view/LayoutInflater;", "mListener", "Lkotlin/jvm/functions/Function1;", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "<init>", "(Landroid/content/Context;Ljava/util/List;)V", "MyCommentViewHolder", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class CourseSectionNoAdapter extends RecyclerView.Adapter<MyCommentViewHolder> {

    @Nullable
    public final List<CourseSectionNoInfo> dataList;

    @NotNull
    public final LayoutInflater mInflater;

    @Nullable
    public Function1<? super Integer, Unit> mListener;

    public CourseSectionNoAdapter(@Nullable Context context, @Nullable List<CourseSectionNoInfo> list) {
        this.dataList = list;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        this.mInflater = layoutInflaterFrom;
    }

    public final void setOnItemClickListener(@NotNull Function1<? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mListener = listener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public MyCommentViewHolder onCreateViewHolder(@NotNull ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        View viewInflate = this.mInflater.inflate(R$layout.item_section_number, viewGroup, false);
        Intrinsics.checkNotNull(viewInflate);
        return new MyCommentViewHolder(this, viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull MyCommentViewHolder holder, final int i) {
        String string;
        String time;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<CourseSectionNoInfo> list = this.dataList;
        CourseSectionNoInfo courseSectionNoInfo = list != null ? list.get(i) : null;
        String str = "";
        if (courseSectionNoInfo == null || (string = Integer.valueOf(courseSectionNoInfo.getNo()).toString()) == null) {
            string = "";
        }
        if (courseSectionNoInfo != null && (time = courseSectionNoInfo.getTime()) != null) {
            str = time;
        }
        holder.getNumberTv().setText(string);
        holder.getTimeTv().setText(str);
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.course.CourseSectionNoAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CourseSectionNoAdapter.onBindViewHolder$lambda$0(this.f$0, i, view);
            }
        });
    }

    public static final void onBindViewHolder$lambda$0(CourseSectionNoAdapter this$0, int i, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function1<? super Integer, Unit> function1 = this$0.mListener;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(i));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<CourseSectionNoInfo> list = this.dataList;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* JADX INFO: compiled from: CourseSectionNoAdapter.kt */
    @Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\b¨\u0006\u0010"}, m86443d2 = {"Lcom/tmall/campus/course/CourseSectionNoAdapter$MyCommentViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/widget/TextView;", "numberTv", "Landroid/widget/TextView;", "getNumberTv", "()Landroid/widget/TextView;", "setNumberTv", "(Landroid/widget/TextView;)V", "timeTv", "getTimeTv", "setTimeTv", "Landroid/view/View;", "itemView", "<init>", "(Lcom/tmall/campus/course/CourseSectionNoAdapter;Landroid/view/View;)V", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    public final class MyCommentViewHolder extends RecyclerView.ViewHolder {

        @NotNull
        public TextView numberTv;
        public final /* synthetic */ CourseSectionNoAdapter this$0;

        @NotNull
        public TextView timeTv;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MyCommentViewHolder(@NotNull CourseSectionNoAdapter courseSectionNoAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = courseSectionNoAdapter;
            View viewFindViewById = itemView.findViewById(R$id.tv_number);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.numberTv = (TextView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.tv_time);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.timeTv = (TextView) viewFindViewById2;
        }

        @NotNull
        public final TextView getNumberTv() {
            return this.numberTv;
        }

        @NotNull
        public final TextView getTimeTv() {
            return this.timeTv;
        }
    }
}
