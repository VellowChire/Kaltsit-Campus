package com.tmall.campus.school.p1498ui;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tmall.campus.baseschool.SchoolUtils;
import com.tmall.campus.baseschool.bean.CampusInfo;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.school.R$id;
import com.tmall.campus.school.R$layout;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NearbyCampusRecyclerAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u001cB\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u001c\u0010\u0012\u001a\u00020\u000b2\n\u0010\u0013\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0011H\u0016J\u001c\u0010\u0015\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0011H\u0016J\u0010\u0010\u0019\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\bJ\u0014\u0010\u001a\u001a\u00020\u000b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u001bR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001d"}, m86443d2 = {"Lcom/tmall/campus/school/ui/NearbyCampusRecyclerAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tmall/campus/school/ui/NearbyCampusRecyclerAdapter$ViewHolder;", "()V", "data", "", "Lcom/tmall/campus/baseschool/bean/CampusInfo;", "keyword", "", "onItemClickListener", "Lkotlin/Function1;", "", "getOnItemClickListener", "()Lkotlin/jvm/functions/Function1;", "setOnItemClickListener", "(Lkotlin/jvm/functions/Function1;)V", "getItemCount", "", "onBindViewHolder", "viewHolder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "setColoredWord", "setData", "", "ViewHolder", "biz_school_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class NearbyCampusRecyclerAdapter extends RecyclerView.Adapter<ViewHolder> {

    @NotNull
    public final List<CampusInfo> data = new ArrayList();

    @Nullable
    public String keyword;

    @Nullable
    public Function1<? super CampusInfo, Unit> onItemClickListener;

    @Nullable
    public final Function1<CampusInfo, Unit> getOnItemClickListener() {
        return this.onItemClickListener;
    }

    public final void setOnItemClickListener(@Nullable Function1<? super CampusInfo, Unit> function1) {
        this.onItemClickListener = function1;
    }

    public final void setColoredWord(@Nullable String keyword) {
        this.keyword = keyword;
    }

    public final void setData(@NotNull List<CampusInfo> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data.clear();
        this.data.addAll(data);
        notifyDataSetChanged();
    }

    /* JADX INFO: compiled from: NearbyCampusRecyclerAdapter.kt */
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u000e\u001a\n \r*\u0004\u0018\u00010\f0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\n \r*\u0004\u0018\u00010\f0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000f¨\u0006\u0013"}, m86443d2 = {"Lcom/tmall/campus/school/ui/NearbyCampusRecyclerAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/tmall/campus/baseschool/bean/CampusInfo;", "campusInfo", "", "bind", "(Lcom/tmall/campus/baseschool/bean/CampusInfo;)V", "Landroid/view/View;", "itemView", "Landroid/view/View;", "getItemView", "()Landroid/view/View;", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "tvCampus", "Landroid/widget/TextView;", "tvLabel", "<init>", "(Lcom/tmall/campus/school/ui/NearbyCampusRecyclerAdapter;Landroid/view/View;)V", "biz_school_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    public final class ViewHolder extends RecyclerView.ViewHolder {

        @NotNull
        public final View itemView;
        public final /* synthetic */ NearbyCampusRecyclerAdapter this$0;
        public final TextView tvCampus;
        public final TextView tvLabel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull NearbyCampusRecyclerAdapter nearbyCampusRecyclerAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = nearbyCampusRecyclerAdapter;
            this.itemView = itemView;
            this.tvCampus = (TextView) itemView.findViewById(R$id.tv_campus);
            this.tvLabel = (TextView) itemView.findViewById(R$id.tv_label);
        }

        /* JADX WARN: Removed duplicated region for block: B:25:0x00ca  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void bind(@NotNull final CampusInfo campusInfo) {
            String campusName;
            Intrinsics.checkNotNullParameter(campusInfo, "campusInfo");
            final NearbyCampusRecyclerAdapter nearbyCampusRecyclerAdapter = this.this$0;
            String campusName2 = campusInfo.getCampusName();
            if (campusName2 == null || StringsKt__StringsJVMKt.isBlank(campusName2)) {
                return;
            }
            String campusName3 = campusInfo.getCampusName();
            CampusInfo currentCampus = SchoolUtils.INSTANCE.getCurrentCampus();
            if (Intrinsics.areEqual(campusName3, currentCampus != null ? currentCampus.getCampusName() : null)) {
                TextView tvLabel = this.tvLabel;
                Intrinsics.checkNotNullExpressionValue(tvLabel, "tvLabel");
                ViewExtensionsKt.visible(tvLabel);
            } else {
                TextView tvLabel2 = this.tvLabel;
                Intrinsics.checkNotNullExpressionValue(tvLabel2, "tvLabel");
                ViewExtensionsKt.gone(tvLabel2);
            }
            if (nearbyCampusRecyclerAdapter.keyword != null && (!StringsKt__StringsJVMKt.isBlank(r1)) && (campusName = campusInfo.getCampusName()) != null) {
                String str = nearbyCampusRecyclerAdapter.keyword;
                Intrinsics.checkNotNull(str);
                if (StringsKt__StringsKt.contains$default((CharSequence) campusName, (CharSequence) str, false, 2, (Object) null)) {
                    try {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(campusInfo.getCampusName());
                        String campusName4 = campusInfo.getCampusName();
                        Intrinsics.checkNotNull(campusName4);
                        String str2 = nearbyCampusRecyclerAdapter.keyword;
                        Intrinsics.checkNotNull(str2);
                        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) campusName4, str2, 0, false, 6, (Object) null);
                        String str3 = nearbyCampusRecyclerAdapter.keyword;
                        Intrinsics.checkNotNull(str3);
                        int length = str3.length() + iIndexOf$default;
                        Resource resource = Resource.INSTANCE;
                        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(resource.getColor(R$color.color_FF2842));
                        ForegroundColorSpan foregroundColorSpan2 = new ForegroundColorSpan(resource.getColor(R$color.color_191919));
                        spannableStringBuilder.setSpan(foregroundColorSpan2, 0, iIndexOf$default + 1, 33);
                        spannableStringBuilder.setSpan(foregroundColorSpan, iIndexOf$default, length, 18);
                        String campusName5 = campusInfo.getCampusName();
                        Intrinsics.checkNotNull(campusName5);
                        spannableStringBuilder.setSpan(foregroundColorSpan2, length - 1, campusName5.length(), 33);
                        this.tvCampus.setText(spannableStringBuilder);
                    } catch (Exception unused) {
                    }
                }
            } else {
                this.tvCampus.setText(campusInfo.getCampusName());
            }
            View rootView = this.itemView.getRootView();
            Intrinsics.checkNotNullExpressionValue(rootView, "getRootView(...)");
            ViewExtensionsKt.setOnThrottleClickListener(rootView, new Function0<Unit>() { // from class: com.tmall.campus.school.ui.NearbyCampusRecyclerAdapter$ViewHolder$bind$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                    Function1<CampusInfo, Unit> onItemClickListener = nearbyCampusRecyclerAdapter.getOnItemClickListener();
                    if (onItemClickListener != null) {
                        onItemClickListener.invoke(campusInfo);
                    }
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_nearby_campus, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new ViewHolder(this, viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull ViewHolder viewHolder, int position) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        viewHolder.bind(this.data.get(position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.data.size();
    }
}
