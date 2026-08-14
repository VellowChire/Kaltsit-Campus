package com.tmall.campus.map.p1495ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tmall.campus.map.R$id;
import com.tmall.campus.map.R$layout;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseRecyclerAdapter;
import com.tmall.campus.route.bean.LocationInfo;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SearchLocationAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b%\u0010&J\u000f\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R0\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0016\u0010\u001f\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010!\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010 R\u0016\u0010\"\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010$\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010#¨\u0006'"}, m86443d2 = {"Lcom/tmall/campus/map/ui/SearchLocationAdapter;", "Lcom/tmall/campus/ui/base/BaseRecyclerAdapter;", "Lcom/tmall/campus/route/bean/LocationInfo;", "", "getItemCount", "()I", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "parent", "viewType", "Landroid/view/View;", "getItemView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;I)Landroid/view/View;", "", "isInput", "", "setSearchType", "(Z)V", "itemView", "item", "position", "bindData", "(Landroid/view/View;Lcom/tmall/campus/route/bean/LocationInfo;II)V", "Lkotlin/Function1;", "onLocationSelected", "Lkotlin/jvm/functions/Function1;", "getOnLocationSelected", "()Lkotlin/jvm/functions/Function1;", "setOnLocationSelected", "(Lkotlin/jvm/functions/Function1;)V", "selectedPosition", "I", "lastPosition", "clicked", "Z", "isInputType", "<init>", "()V", "campus_map_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class SearchLocationAdapter extends BaseRecyclerAdapter<LocationInfo> {
    public boolean clicked;
    public boolean isInputType;

    @Nullable
    public Function1<? super LocationInfo, Unit> onLocationSelected;
    public int selectedPosition = -1;
    public int lastPosition = -1;

    public final void setOnLocationSelected(@Nullable Function1<? super LocationInfo, Unit> function1) {
        this.onLocationSelected = function1;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseRecyclerAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return getData().size();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseRecyclerAdapter
    @NotNull
    public View getItemView(@NotNull LayoutInflater inflater, @NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_search_location, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    public final void setSearchType(boolean isInput) {
        this.isInputType = isInput;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseRecyclerAdapter
    public void bindData(@NotNull View itemView, @NotNull final LocationInfo item, int viewType, final int position) {
        Function1<? super LocationInfo, Unit> function1;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(item, "item");
        TextView textView = (TextView) itemView.findViewById(R$id.tv_feature_name);
        TextView textView2 = (TextView) itemView.findViewById(R$id.tv_address);
        ImageView imageView = (ImageView) itemView.findViewById(R$id.iv_choose);
        textView.setText(item.getFeatureName());
        textView2.setText(item.getDistance() + "  I  " + item.getAddress());
        if (this.isInputType) {
            int i = this.selectedPosition;
            if ((i == -1 && position == 0) || i == position) {
                Intrinsics.checkNotNull(imageView);
                ViewExtensionsKt.visible(imageView);
            } else {
                Intrinsics.checkNotNull(imageView);
                ViewExtensionsKt.gone(imageView);
            }
        } else if (position == 0) {
            Intrinsics.checkNotNull(imageView);
            ViewExtensionsKt.visible(imageView);
            if (!this.clicked && (function1 = this.onLocationSelected) != null) {
                function1.invoke(item);
            }
        } else {
            Intrinsics.checkNotNull(imageView);
            ViewExtensionsKt.gone(imageView);
        }
        itemView.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.map.ui.SearchLocationAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchLocationAdapter.bindData$lambda$1$lambda$0(this.f$0, position, item, view);
            }
        });
    }

    public static final void bindData$lambda$1$lambda$0(SearchLocationAdapter this$0, int i, LocationInfo item, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(item, "$item");
        this$0.lastPosition = this$0.selectedPosition;
        this$0.selectedPosition = i;
        Function1<? super LocationInfo, Unit> function1 = this$0.onLocationSelected;
        if (function1 != null) {
            function1.invoke(item);
        }
        this$0.clicked = true;
        this$0.notifyDataSetChanged();
    }
}
