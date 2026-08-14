package com.tmall.campus.course.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.course.R$id;
import com.tmall.campus.course.R$layout;
import com.tmall.campus.course.R$string;
import com.tmall.campus.p1499ui.util.Resource;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CourseMenuAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u001aB\u001f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0002\u0010\bJ\b\u0010\u000f\u001a\u00020\rH\u0016J\u001c\u0010\u0010\u001a\u00020\u000e2\n\u0010\u0011\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\rH\u0016J\u001c\u0010\u0013\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\rH\u0016J \u0010\u0017\u001a\u00020\u000e2\u0018\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fJ\u0006\u0010\u0019\u001a\u00020\u000eR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, m86443d2 = {"Lcom/tmall/campus/course/menu/CourseMenuAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tmall/campus/course/menu/CourseMenuAdapter$MyCommentViewHolder;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "menuBeans", "", "Lcom/tmall/campus/course/menu/CourseMenuBean;", "(Landroid/content/Context;Ljava/util/List;)V", "mInflater", "Landroid/view/LayoutInflater;", "onMenuClickListener", "Lkotlin/Function2;", "", "", "getItemCount", "onBindViewHolder", "holder", "position", "onCreateViewHolder", "viewGroup", "Landroid/view/ViewGroup;", "i", "setOnMenuClickListener", "listener", "updateSetStartTimeItem", "MyCommentViewHolder", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nCourseMenuAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CourseMenuAdapter.kt\ncom/tmall/campus/course/menu/CourseMenuAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,62:1\n350#2,7:63\n*S KotlinDebug\n*F\n+ 1 CourseMenuAdapter.kt\ncom/tmall/campus/course/menu/CourseMenuAdapter\n*L\n31#1:63,7\n*E\n"})
public final class CourseMenuAdapter extends RecyclerView.Adapter<MyCommentViewHolder> {

    @NotNull
    public final LayoutInflater mInflater;

    @Nullable
    public final List<CourseMenuBean> menuBeans;

    @Nullable
    public Function2<? super CourseMenuBean, ? super Integer, Unit> onMenuClickListener;

    public CourseMenuAdapter(@Nullable Context context, @Nullable List<CourseMenuBean> list) {
        this.menuBeans = list;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        this.mInflater = layoutInflaterFrom;
    }

    public final void setOnMenuClickListener(@NotNull Function2<? super CourseMenuBean, ? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onMenuClickListener = listener;
    }

    public final void updateSetStartTimeItem() {
        List<CourseMenuBean> list = this.menuBeans;
        if (list != null) {
            Iterator<CourseMenuBean> it = list.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                } else if (Intrinsics.areEqual(it.next().title, Resource.getString(R$string.semester_settings_menu_title))) {
                    break;
                } else {
                    i++;
                }
            }
            if (i != -1) {
                notifyItemChanged(i);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public MyCommentViewHolder onCreateViewHolder(@NotNull ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        View viewInflate = this.mInflater.inflate(R$layout.item_home_menu, viewGroup, false);
        Intrinsics.checkNotNull(viewInflate);
        return new MyCommentViewHolder(this, viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull MyCommentViewHolder holder, final int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<CourseMenuBean> list = this.menuBeans;
        Intrinsics.checkNotNull(list);
        final CourseMenuBean courseMenuBean = list.get(position);
        holder.getMenuIcon().setImageResource(courseMenuBean.src);
        holder.getMenuTitle().setText(courseMenuBean.title);
        holder.getUnRead().setVisibility(courseMenuBean.isHasNew() ? 0 : 8);
        holder.getLeftMenuRoot().setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.course.menu.CourseMenuAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CourseMenuAdapter.onBindViewHolder$lambda$1(this.f$0, courseMenuBean, position, view);
            }
        });
    }

    public static final void onBindViewHolder$lambda$1(CourseMenuAdapter this$0, CourseMenuBean menuBean, int i, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(menuBean, "$menuBean");
        Function2<? super CourseMenuBean, ? super Integer, Unit> function2 = this$0.onMenuClickListener;
        if (function2 != null) {
            function2.mo86887invoke(menuBean, Integer.valueOf(i));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<CourseMenuBean> list = this.menuBeans;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* JADX INFO: compiled from: CourseMenuAdapter.kt */
    @Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u001e\u001a\u00020\u0017¢\u0006\u0004\b\u001f\u0010 R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0018\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006!"}, m86443d2 = {"Lcom/tmall/campus/course/menu/CourseMenuAdapter$MyCommentViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/widget/ImageView;", "menuIcon", "Landroid/widget/ImageView;", "getMenuIcon", "()Landroid/widget/ImageView;", "setMenuIcon", "(Landroid/widget/ImageView;)V", "Landroid/widget/TextView;", "menuTitle", "Landroid/widget/TextView;", "getMenuTitle", "()Landroid/widget/TextView;", "setMenuTitle", "(Landroid/widget/TextView;)V", "Landroid/widget/LinearLayout;", "leftMenuRoot", "Landroid/widget/LinearLayout;", "getLeftMenuRoot", "()Landroid/widget/LinearLayout;", "setLeftMenuRoot", "(Landroid/widget/LinearLayout;)V", "Landroid/view/View;", "unRead", "Landroid/view/View;", "getUnRead", "()Landroid/view/View;", "setUnRead", "(Landroid/view/View;)V", "itemView", "<init>", "(Lcom/tmall/campus/course/menu/CourseMenuAdapter;Landroid/view/View;)V", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    public final class MyCommentViewHolder extends RecyclerView.ViewHolder {

        @NotNull
        public LinearLayout leftMenuRoot;

        @NotNull
        public ImageView menuIcon;

        @NotNull
        public TextView menuTitle;
        public final /* synthetic */ CourseMenuAdapter this$0;

        @NotNull
        public View unRead;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MyCommentViewHolder(@NotNull CourseMenuAdapter courseMenuAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = courseMenuAdapter;
            View viewFindViewById = itemView.findViewById(R$id.menuIcon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.menuIcon = (ImageView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.menuTitle);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.menuTitle = (TextView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R$id.leftMenuRoot);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.leftMenuRoot = (LinearLayout) viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(R$id.unRead);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.unRead = viewFindViewById4;
        }

        @NotNull
        public final ImageView getMenuIcon() {
            return this.menuIcon;
        }

        @NotNull
        public final TextView getMenuTitle() {
            return this.menuTitle;
        }

        @NotNull
        public final LinearLayout getLeftMenuRoot() {
            return this.leftMenuRoot;
        }

        @NotNull
        public final View getUnRead() {
            return this.unRead;
        }
    }
}
