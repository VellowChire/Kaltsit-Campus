package com.tmall.campus.course.semester;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.course.R$dimen;
import com.tmall.campus.course.R$drawable;
import com.tmall.campus.course.R$id;
import com.tmall.campus.course.R$layout;
import com.tmall.campus.course.R$string;
import com.tmall.campus.course.semester.SemesterGroupAdapter;
import com.tmall.campus.course.semester.bean.SemesterInfo;
import com.tmall.campus.course.semester.bean.SemesterYearGroup;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.util.Resource;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt__MathJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SemesterGroupAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002ABB\u000f\u0012\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b?\u0010@J\u001b\u0010\u0007\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0003¢\u0006\u0004\b\u000b\u0010\bJ\u0015\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0014\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0018\u001a\u00020\u00062\n\u0010\u0016\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b \u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\tH\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\tH\u0002¢\u0006\u0004\b%\u0010#R\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R0\u0010*\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0006\u0018\u00010)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R0\u00100\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0006\u0018\u00010)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010+\u001a\u0004\b1\u0010-\"\u0004\b2\u0010/R0\u00103\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0006\u0018\u00010)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010+\u001a\u0004\b4\u0010-\"\u0004\b5\u0010/R\u001c\u00106\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u00108\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010:R\u0014\u0010;\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010=\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010<R\u0014\u0010>\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010<¨\u0006C"}, m86443d2 = {"Lcom/tmall/campus/course/semester/SemesterGroupAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tmall/campus/course/semester/SemesterGroupAdapter$YearViewHolder;", "", "Lcom/tmall/campus/course/semester/bean/SemesterYearGroup;", "newData", "", "updateData", "(Ljava/util/List;)V", "Lcom/tmall/campus/course/semester/bean/SemesterInfo;", "semesters", "updateDataRange", "", "editMode", "setEditMode", "(Z)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/tmall/campus/course/semester/SemesterGroupAdapter$YearViewHolder;", "holder", "position", "onBindViewHolder", "(Lcom/tmall/campus/course/semester/SemesterGroupAdapter$YearViewHolder;I)V", "getItemCount", "()I", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "onDetachedFromRecyclerView", AtomString.ATOM_new, "onSemesterChanged", "(Lcom/tmall/campus/course/semester/bean/SemesterInfo;)V", "semester", "onSemesterClearCourse", "Lcom/tmall/campus/course/semester/SemesterViewModel;", "viewModel", "Lcom/tmall/campus/course/semester/SemesterViewModel;", "Lkotlin/Function1;", "onSemesterChangeListener", "Lkotlin/jvm/functions/Function1;", "getOnSemesterChangeListener", "()Lkotlin/jvm/functions/Function1;", "setOnSemesterChangeListener", "(Lkotlin/jvm/functions/Function1;)V", "onSemesterCourseClearListener", "getOnSemesterCourseClearListener", "setOnSemesterCourseClearListener", "onSemesterDeleteListener", "getOnSemesterDeleteListener", "setOnSemesterDeleteListener", "yearGroups", "Ljava/util/List;", "isEditMode", "Z", "Landroidx/recyclerview/widget/RecyclerView;", "dp6", "I", "dp12", "dp1_5", "<init>", "(Lcom/tmall/campus/course/semester/SemesterViewModel;)V", "SemesterAdapter", "YearViewHolder", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSemesterGroupAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemesterGroupAdapter.kt\ncom/tmall/campus/course/semester/SemesterGroupAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,206:1\n1855#2:207\n350#2,7:208\n1856#2:215\n*S KotlinDebug\n*F\n+ 1 SemesterGroupAdapter.kt\ncom/tmall/campus/course/semester/SemesterGroupAdapter\n*L\n38#1:207\n39#1:208,7\n38#1:215\n*E\n"})
public final class SemesterGroupAdapter extends RecyclerView.Adapter<YearViewHolder> {
    public final int dp12;
    public final int dp1_5;
    public final int dp6;
    public boolean isEditMode;

    @Nullable
    public Function1<? super SemesterInfo, Unit> onSemesterChangeListener;

    @Nullable
    public Function1<? super SemesterInfo, Unit> onSemesterCourseClearListener;

    @Nullable
    public Function1<? super SemesterInfo, Unit> onSemesterDeleteListener;

    @Nullable
    public RecyclerView recyclerView;

    @NotNull
    public final SemesterViewModel viewModel;

    @NotNull
    public List<SemesterYearGroup> yearGroups;

    public SemesterGroupAdapter(@NotNull SemesterViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.viewModel = viewModel;
        this.yearGroups = CollectionsKt__CollectionsKt.emptyList();
        this.dp6 = MathKt__MathJVMKt.roundToInt(Resource.getDimens(R$dimen.dp_6));
        this.dp12 = MathKt__MathJVMKt.roundToInt(Resource.getDimens(R$dimen.dp_12));
        this.dp1_5 = MathKt__MathJVMKt.roundToInt(Resource.getDimens(com.tmall.campus.p1499ui.R$dimen.dp_1_5));
    }

    public final void setOnSemesterChangeListener(@Nullable Function1<? super SemesterInfo, Unit> function1) {
        this.onSemesterChangeListener = function1;
    }

    public final void setOnSemesterCourseClearListener(@Nullable Function1<? super SemesterInfo, Unit> function1) {
        this.onSemesterCourseClearListener = function1;
    }

    @Nullable
    public final Function1<SemesterInfo, Unit> getOnSemesterDeleteListener() {
        return this.onSemesterDeleteListener;
    }

    public final void setOnSemesterDeleteListener(@Nullable Function1<? super SemesterInfo, Unit> function1) {
        this.onSemesterDeleteListener = function1;
    }

    public final void updateData(@NotNull List<SemesterYearGroup> newData) {
        Intrinsics.checkNotNullParameter(newData, "newData");
        this.yearGroups = newData;
        notifyDataSetChanged();
    }

    public final void updateDataRange(@NotNull List<SemesterInfo> semesters) {
        int iIndexOf;
        Intrinsics.checkNotNullParameter(semesters, "semesters");
        for (SemesterInfo semesterInfo : semesters) {
            Iterator<SemesterYearGroup> it = this.yearGroups.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                } else if (it.next().getSemesters().contains(semesterInfo)) {
                    break;
                } else {
                    i++;
                }
            }
            if (i == -1 || (iIndexOf = this.yearGroups.get(i).getSemesters().indexOf(semesterInfo)) == -1) {
                return;
            }
            this.yearGroups.get(i).getSemesters().set(iIndexOf, semesterInfo);
            RecyclerView recyclerView = this.recyclerView;
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView != null ? recyclerView.findViewHolderForAdapterPosition(i) : null;
            YearViewHolder yearViewHolder = viewHolderFindViewHolderForAdapterPosition instanceof YearViewHolder ? (YearViewHolder) viewHolderFindViewHolderForAdapterPosition : null;
            if (yearViewHolder != null) {
                yearViewHolder.updateTargetItem(iIndexOf);
            }
        }
    }

    public final void setEditMode(boolean editMode) {
        this.isEditMode = editMode;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public YearViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_semester_group, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new YearViewHolder(this, viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull YearViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(this.yearGroups.get(position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.yearGroups.size();
    }

    /* JADX INFO: compiled from: SemesterGroupAdapter.kt */
    @Metadata(m86442d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0015R\u0012\u0010\u0005\u001a\u00060\u0006R\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/course/semester/SemesterGroupAdapter$YearViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/course/semester/SemesterGroupAdapter;Landroid/view/View;)V", "adapter", "Lcom/tmall/campus/course/semester/SemesterGroupAdapter$SemesterAdapter;", "Lcom/tmall/campus/course/semester/SemesterGroupAdapter;", "semesterRv", "Landroidx/recyclerview/widget/RecyclerView;", "semesters", "", "Lcom/tmall/campus/course/semester/bean/SemesterInfo;", "tvTitle", "Landroid/widget/TextView;", "bind", "", "yearGroup", "Lcom/tmall/campus/course/semester/bean/SemesterYearGroup;", "updateTargetItem", "index", "", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class YearViewHolder extends RecyclerView.ViewHolder {
        public SemesterAdapter adapter;

        @NotNull
        public final RecyclerView semesterRv;
        public List<SemesterInfo> semesters;
        public final /* synthetic */ SemesterGroupAdapter this$0;

        @NotNull
        public final TextView tvTitle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public YearViewHolder(@NotNull SemesterGroupAdapter semesterGroupAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = semesterGroupAdapter;
            View viewFindViewById = itemView.findViewById(R$id.tv_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.tvTitle = (TextView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.semester_rv);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.semesterRv = (RecyclerView) viewFindViewById2;
        }

        public final void bind(@NotNull SemesterYearGroup yearGroup) {
            Intrinsics.checkNotNullParameter(yearGroup, "yearGroup");
            this.semesters = yearGroup.getSemesters();
            this.tvTitle.setText(Resource.getString(R$string.course_semester_format, yearGroup.getStartYear(), yearGroup.getEndYear()));
            RecyclerView recyclerView = this.semesterRv;
            final SemesterGroupAdapter semesterGroupAdapter = this.this$0;
            recyclerView.setLayoutManager(new GridLayoutManager(this.itemView.getContext(), 2));
            List<SemesterInfo> list = this.semesters;
            if (list == null) {
                Intrinsics.throwUninitializedPropertyAccessException("semesters");
                list = null;
            }
            recyclerView.setAdapter(new SemesterAdapter(semesterGroupAdapter, list));
            if (recyclerView.getItemDecorationCount() <= 0) {
                recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.tmall.campus.course.semester.SemesterGroupAdapter$YearViewHolder$bind$1$1
                    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                    public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.State state) {
                        Intrinsics.checkNotNullParameter(outRect, "outRect");
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        Intrinsics.checkNotNullParameter(state, "state");
                        super.getItemOffsets(outRect, view, parent, state);
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        GridLayoutManager.LayoutParams layoutParams2 = layoutParams instanceof GridLayoutManager.LayoutParams ? (GridLayoutManager.LayoutParams) layoutParams : null;
                        if (layoutParams2 != null) {
                            if (layoutParams2.getSpanIndex() % 2 == 0) {
                                outRect.right = semesterGroupAdapter.dp6;
                                outRect.left = semesterGroupAdapter.dp12;
                            } else {
                                outRect.left = semesterGroupAdapter.dp6;
                                outRect.right = semesterGroupAdapter.dp12;
                            }
                        }
                    }
                });
            }
        }

        public final void updateTargetItem(int index) {
            if (index != -1) {
                List<SemesterInfo> list = this.semesters;
                SemesterAdapter semesterAdapter = null;
                if (list == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("semesters");
                    list = null;
                }
                if (index >= list.size()) {
                    return;
                }
                SemesterAdapter semesterAdapter2 = this.adapter;
                if (semesterAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                } else {
                    semesterAdapter = semesterAdapter2;
                }
                semesterAdapter.notifyItemChanged(index);
            }
        }
    }

    /* JADX INFO: compiled from: SemesterGroupAdapter.kt */
    @Metadata(m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u0010\u0012\f\u0012\n0\u0002R\u00060\u0000R\u00020\u00030\u0001:\u0001\u0012B\u0013\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016J \u0010\n\u001a\u00020\u000b2\u000e\u0010\f\u001a\n0\u0002R\u00060\u0000R\u00020\u00032\u0006\u0010\r\u001a\u00020\tH\u0016J \u0010\u000e\u001a\n0\u0002R\u00060\u0000R\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\tH\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m86443d2 = {"Lcom/tmall/campus/course/semester/SemesterGroupAdapter$SemesterAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tmall/campus/course/semester/SemesterGroupAdapter$SemesterAdapter$SemesterViewHolder;", "Lcom/tmall/campus/course/semester/SemesterGroupAdapter;", "semesters", "", "Lcom/tmall/campus/course/semester/bean/SemesterInfo;", "(Lcom/tmall/campus/course/semester/SemesterGroupAdapter;Ljava/util/List;)V", "getItemCount", "", "onBindViewHolder", "", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "SemesterViewHolder", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class SemesterAdapter extends RecyclerView.Adapter<SemesterViewHolder> {

        @NotNull
        public final List<SemesterInfo> semesters;
        public final /* synthetic */ SemesterGroupAdapter this$0;

        public SemesterAdapter(@NotNull SemesterGroupAdapter semesterGroupAdapter, List<SemesterInfo> semesters) {
            Intrinsics.checkNotNullParameter(semesters, "semesters");
            this.this$0 = semesterGroupAdapter;
            this.semesters = semesters;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NotNull
        public SemesterViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_semester, parent, false);
            Intrinsics.checkNotNull(viewInflate);
            return new SemesterViewHolder(this, viewInflate);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NotNull SemesterViewHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            holder.bind(this.semesters.get(position));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.semesters.size();
        }

        /* JADX INFO: compiled from: SemesterGroupAdapter.kt */
        @Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/course/semester/SemesterGroupAdapter$SemesterAdapter$SemesterViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/course/semester/SemesterGroupAdapter$SemesterAdapter;Landroid/view/View;)V", "backView", "container", "dp4", "", "ivDelete", "Landroidx/appcompat/widget/AppCompatImageView;", "tvClear", "Landroid/widget/TextView;", "tvCurrNoCourse", "tvNoCourse", "tvTitle", "bind", "", "semester", "Lcom/tmall/campus/course/semester/bean/SemesterInfo;", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
        public final class SemesterViewHolder extends RecyclerView.ViewHolder {

            @NotNull
            public final View backView;

            @NotNull
            public final View container;
            public final int dp4;

            @NotNull
            public final AppCompatImageView ivDelete;
            public final /* synthetic */ SemesterAdapter this$0;

            @NotNull
            public final TextView tvClear;

            @NotNull
            public final TextView tvCurrNoCourse;

            @NotNull
            public final TextView tvNoCourse;

            @NotNull
            public final TextView tvTitle;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SemesterViewHolder(@NotNull SemesterAdapter semesterAdapter, View itemView) {
                super(itemView);
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                this.this$0 = semesterAdapter;
                View viewFindViewById = itemView.findViewById(R$id.tv_title);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                this.tvTitle = (TextView) viewFindViewById;
                View viewFindViewById2 = itemView.findViewById(R$id.tv_clear);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
                this.tvClear = (TextView) viewFindViewById2;
                View viewFindViewById3 = itemView.findViewById(R$id.iv_delete);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
                this.ivDelete = (AppCompatImageView) viewFindViewById3;
                View viewFindViewById4 = itemView.findViewById(R$id.tv_no_course);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
                this.tvNoCourse = (TextView) viewFindViewById4;
                View viewFindViewById5 = itemView.findViewById(R$id.back_view);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
                this.backView = viewFindViewById5;
                View viewFindViewById6 = itemView.findViewById(R$id.tv_curr_no_course);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
                this.tvCurrNoCourse = (TextView) viewFindViewById6;
                View viewFindViewById7 = itemView.findViewById(R$id.container);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
                this.container = viewFindViewById7;
                this.dp4 = (int) Resource.getDimens(R$dimen.dp_4);
            }

            public final void bind(@NotNull final SemesterInfo semester) {
                Intrinsics.checkNotNullParameter(semester, "semester");
                this.tvTitle.setText(Resource.getString(R$string.semester_no_tooltips, semester.getTerm()));
                SemesterInfo value = this.this$0.this$0.viewModel.getCurrentSemester().getValue();
                final boolean zAreEqual = Intrinsics.areEqual(value != null ? value.getId() : null, semester.getId());
                Boolean hasCourse = semester.getHasCourse();
                Boolean bool = Boolean.TRUE;
                boolean zAreEqual2 = Intrinsics.areEqual(hasCourse, bool);
                boolean zAreEqual3 = Intrinsics.areEqual(this.this$0.this$0.viewModel.isEditMode().getValue(), bool);
                TextView textView = this.tvNoCourse;
                if (zAreEqual2) {
                    ViewExtensionsKt.gone(textView);
                } else {
                    ViewExtensionsKt.visible(textView);
                }
                if (zAreEqual3) {
                    if (zAreEqual || zAreEqual2) {
                        ViewExtensionsKt.gone(this.ivDelete);
                    } else {
                        ViewExtensionsKt.visible(this.ivDelete);
                    }
                    AppCompatImageView appCompatImageView = this.ivDelete;
                    final SemesterGroupAdapter semesterGroupAdapter = this.this$0.this$0;
                    appCompatImageView.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.course.semester.SemesterGroupAdapter$SemesterAdapter$SemesterViewHolder$$ExternalSyntheticLambda0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            SemesterGroupAdapter.SemesterAdapter.SemesterViewHolder.bind$lambda$0(semesterGroupAdapter, semester, view);
                        }
                    });
                    if (zAreEqual2) {
                        ViewExtensionsKt.visible(this.tvClear);
                        this.tvClear.setCompoundDrawablesWithIntrinsicBounds(Resource.INSTANCE.getDrawable(R$drawable.icon_clear_course), (Drawable) null, (Drawable) null, (Drawable) null);
                        this.tvClear.setCompoundDrawablePadding(this.dp4);
                        this.backView.setBackgroundResource(R$drawable.icon_semester_has_course);
                    } else {
                        ViewExtensionsKt.gone(this.tvClear);
                        this.backView.setBackgroundResource(R$drawable.icon_semester_no_course);
                    }
                    this.container.setBackgroundResource(0);
                    this.container.setPadding(0, 0, 0, 0);
                    this.itemView.setOnClickListener(null);
                    TextView textView2 = this.tvClear;
                    final SemesterGroupAdapter semesterGroupAdapter2 = this.this$0.this$0;
                    textView2.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.course.semester.SemesterGroupAdapter$SemesterAdapter$SemesterViewHolder$$ExternalSyntheticLambda1
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            SemesterGroupAdapter.SemesterAdapter.SemesterViewHolder.bind$lambda$1(semesterGroupAdapter2, semester, view);
                        }
                    });
                } else {
                    if (zAreEqual) {
                        this.backView.setBackgroundResource(R$drawable.icon_semester_bg_selected);
                        this.container.setPadding(this.this$0.this$0.dp1_5, this.this$0.this$0.dp1_5, this.this$0.this$0.dp1_5, this.this$0.this$0.dp1_5);
                        this.container.setBackgroundResource(R$drawable.bg_semester_selected);
                    } else {
                        this.backView.setBackgroundResource(R$drawable.icon_semester_bg);
                        this.container.setPadding(0, 0, 0, 0);
                        this.container.setBackgroundResource(0);
                    }
                    if (zAreEqual2) {
                        this.backView.setBackgroundResource(R$drawable.icon_semester_has_course);
                    } else {
                        this.backView.setBackgroundResource(R$drawable.icon_semester_no_course);
                    }
                    View view = this.itemView;
                    final SemesterGroupAdapter semesterGroupAdapter3 = this.this$0.this$0;
                    view.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.course.semester.SemesterGroupAdapter$SemesterAdapter$SemesterViewHolder$$ExternalSyntheticLambda2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            SemesterGroupAdapter.SemesterAdapter.SemesterViewHolder.bind$lambda$2(zAreEqual, semesterGroupAdapter3, semester, view2);
                        }
                    });
                    ViewExtensionsKt.gone(this.tvClear);
                    this.tvClear.setOnClickListener(null);
                    ViewExtensionsKt.gone(this.ivDelete);
                }
                if (zAreEqual && !Intrinsics.areEqual(semester.getHasCourse(), bool)) {
                    ViewExtensionsKt.visible(this.tvCurrNoCourse);
                } else {
                    ViewExtensionsKt.gone(this.tvCurrNoCourse);
                }
            }

            public static final void bind$lambda$0(SemesterGroupAdapter this$0, SemesterInfo semester, View view) {
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(semester, "$semester");
                Function1<SemesterInfo, Unit> onSemesterDeleteListener = this$0.getOnSemesterDeleteListener();
                if (onSemesterDeleteListener != null) {
                    onSemesterDeleteListener.invoke(semester);
                }
            }

            public static final void bind$lambda$1(SemesterGroupAdapter this$0, SemesterInfo semester, View view) {
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(semester, "$semester");
                this$0.onSemesterClearCourse(semester);
            }

            public static final void bind$lambda$2(boolean z, SemesterGroupAdapter this$0, SemesterInfo semester, View view) {
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(semester, "$semester");
                if (z) {
                    return;
                }
                this$0.onSemesterChanged(semester);
            }
        }
    }

    public final void onSemesterChanged(SemesterInfo semesterInfo) {
        Function1<? super SemesterInfo, Unit> function1 = this.onSemesterChangeListener;
        if (function1 != null) {
            function1.invoke(semesterInfo);
        }
    }

    public final void onSemesterClearCourse(SemesterInfo semester) {
        Function1<? super SemesterInfo, Unit> function1 = this.onSemesterCourseClearListener;
        if (function1 != null) {
            function1.invoke(semester);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.recyclerView = recyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onDetachedFromRecyclerView(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        this.recyclerView = null;
    }
}
