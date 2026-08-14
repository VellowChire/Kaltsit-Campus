package com.tmall.campus.p1499ui.base;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.LayoutRes;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.android.dinamic.DinamicConstant;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BaseAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002,-B\u0007¢\u0006\u0004\b+\u0010\nJ\u0019\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH$¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\u00020\u00022\b\b\u0001\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H$¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00142\b\b\u0001\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0004¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\rH\u0004¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\bH\u0007¢\u0006\u0004\b#\u0010\nJ\u0017\u0010$\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\rH\u0002¢\u0006\u0004\b$\u0010%J!\u0010'\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00142\b\b\u0001\u0010&\u001a\u00020\rH\u0002¢\u0006\u0004\b'\u0010(R \u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010*¨\u0006."}, m86443d2 = {"Lcom/tmall/campus/ui/base/BaseAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tmall/campus/ui/base/BaseAdapter$BaseViewHolder;", "Landroidx/lifecycle/LifecycleObserver;", "", "", "sections", "()Ljava/util/List;", "", "clearAllSections", "()V", "Lcom/tmall/campus/ui/base/BaseAdapter$SectionRow;", "sectionRow", "", DinamicConstant.DEFAULT_TEMPLATE_TYPE, "(Lcom/tmall/campus/ui/base/BaseAdapter$SectionRow;)I", "Landroid/view/View;", "view", "viewHolder", "(ILandroid/view/View;)Lcom/tmall/campus/ui/base/BaseAdapter$BaseViewHolder;", "Landroid/view/ViewGroup;", "viewGroup", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/tmall/campus/ui/base/BaseAdapter$BaseViewHolder;", "position", "onBindViewHolder", "(Lcom/tmall/campus/ui/base/BaseAdapter$BaseViewHolder;I)V", "getItemViewType", "(I)I", "getItemCount", "()I", "objectFromSectionRow", "(Lcom/tmall/campus/ui/base/BaseAdapter$SectionRow;)Ljava/lang/Object;", "objectFromPosition", "(I)Ljava/lang/Object;", "onDestroyed", "sectionRowFromPosition", "(I)Lcom/tmall/campus/ui/base/BaseAdapter$SectionRow;", "viewType", "inflateView", "(Landroid/view/ViewGroup;I)Landroid/view/View;", "Ljava/util/ArrayList;", "Ljava/util/ArrayList;", "<init>", "BaseViewHolder", "SectionRow", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public abstract class BaseAdapter extends RecyclerView.Adapter<BaseViewHolder> implements LifecycleObserver {

    @NotNull
    public final ArrayList<List<Object>> sections = new ArrayList<>();

    /* JADX INFO: compiled from: BaseAdapter.kt */
    @Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/ui/base/BaseAdapter$BaseViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View$OnClickListener;", "Landroid/view/View$OnLongClickListener;", "", "data", "", "bindData", "(Ljava/lang/Object;)V", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    public static abstract class BaseViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener, View.OnLongClickListener {
        public abstract void bindData(@NotNull Object data) throws Exception;
    }

    public abstract int layout(@NotNull SectionRow sectionRow);

    @NotNull
    public abstract BaseViewHolder viewHolder(@LayoutRes int layout, @NotNull View view);

    @NotNull
    public final List<List<Object>> sections() {
        return this.sections;
    }

    public final void clearAllSections() {
        sections().clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public BaseViewHolder onCreateViewHolder(@NotNull ViewGroup viewGroup, @LayoutRes int layout) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        return viewHolder(layout, inflateView(viewGroup, layout));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull BaseViewHolder viewHolder, int position) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        try {
            viewHolder.bindData(objectFromPosition(position));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return layout(sectionRowFromPosition(position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        Iterator<List<Object>> it = this.sections.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += it.next().size();
        }
        return size;
    }

    @NotNull
    public final Object objectFromSectionRow(@NotNull SectionRow sectionRow) {
        Intrinsics.checkNotNullParameter(sectionRow, "sectionRow");
        return this.sections.get(sectionRow.getSection()).get(sectionRow.getRow());
    }

    @NotNull
    public final Object objectFromPosition(int position) {
        return objectFromSectionRow(sectionRowFromPosition(position));
    }

    public final SectionRow sectionRowFromPosition(int position) {
        int i = 0;
        SectionRow sectionRow = new SectionRow(i, i, 3, null);
        Iterator<List<Object>> it = this.sections.iterator();
        while (it.hasNext()) {
            Iterator<Object> it2 = it.next().iterator();
            while (it2.hasNext()) {
                it2.next();
                if (i == position) {
                    return sectionRow;
                }
                i++;
                sectionRow.nextRow();
            }
            sectionRow.nextSection();
        }
        throw new RuntimeException("Position " + position + " not found in sections");
    }

    public final View inflateView(ViewGroup viewGroup, @LayoutRes int viewType) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(viewType, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroyed() {
        clearAllSections();
    }

    /* JADX INFO: compiled from: BaseAdapter.kt */
    @Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0005¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000b\u0010\u0007J\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0010\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0007\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0015\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u0016\u0010\u0007\"\u0004\b\u0017\u0010\u0014¨\u0006\u001a"}, m86443d2 = {"Lcom/tmall/campus/ui/base/BaseAdapter$SectionRow;", "", "", "nextSection", "()V", "", "nextRow", "()I", "", AtomString.ATOM_toString, "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "section", "I", "getSection", "setSection", "(I)V", AtomString.ATOM_EXT_row, "getRow", "setRow", "<init>", "(II)V", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    public static final /* data */ class SectionRow {
        public int row;
        public int section;

        /* JADX WARN: Illegal instructions before constructor call */
        public SectionRow() {
            int i = 0;
            this(i, i, 3, null);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SectionRow)) {
                return false;
            }
            SectionRow sectionRow = (SectionRow) other;
            return this.section == sectionRow.section && this.row == sectionRow.row;
        }

        public int hashCode() {
            return (Integer.hashCode(this.section) * 31) + Integer.hashCode(this.row);
        }

        @NotNull
        public String toString() {
            return "SectionRow(section=" + this.section + ", row=" + this.row + DinamicTokenizer.TokenRPR;
        }

        public SectionRow(int i, int i2) {
            this.section = i;
            this.row = i2;
        }

        public /* synthetic */ SectionRow(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2);
        }

        public final int getSection() {
            return this.section;
        }

        public final int getRow() {
            return this.row;
        }

        public final void nextSection() {
            this.section++;
            this.row = 0;
        }

        public final int nextRow() {
            int i = this.row;
            this.row = i + 1;
            return i;
        }
    }
}
