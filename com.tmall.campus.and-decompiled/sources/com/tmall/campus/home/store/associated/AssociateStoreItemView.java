package com.tmall.campus.home.store.associated;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.home.R$id;
import com.tmall.campus.home.R$layout;
import com.tmall.campus.home.store.NavigatorHelperKt;
import com.tmall.campus.home.store.StoreUIExtensionsKt;
import com.tmall.campus.home.store.associated.AssociatedStoreList;
import com.tmall.campus.p1499ui.R$drawable;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.util.Resource;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AssociateStoreItemView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u0013\u001a\u00020\u0014H\u0002J\u000e\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\fJ\b\u0010\u0016\u001a\u00020\u0014H\u0002R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, m86443d2 = {"Lcom/tmall/campus/home/store/associated/AssociateStoreItemView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "adapter", "Lcom/tmall/campus/home/store/associated/AssociateGoodsAdapter;", "data", "Lcom/tmall/campus/home/store/associated/AssociatedStoreList$AssociatedStoreInfo;", "rootView", "Landroid/view/View;", "rvGoods", "Landroidx/recyclerview/widget/RecyclerView;", "tvStoreName", "Landroid/widget/TextView;", "initRecyclerView", "", "setData", "updateView", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class AssociateStoreItemView extends ConstraintLayout {

    @Nullable
    public AssociateGoodsAdapter adapter;

    @Nullable
    public AssociatedStoreList.AssociatedStoreInfo data;

    @NotNull
    public final View rootView;

    @NotNull
    public final RecyclerView rvGoods;

    @NotNull
    public final TextView tvStoreName;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AssociateStoreItemView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AssociateStoreItemView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AssociateStoreItemView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.item_associate_store, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R$id.tv_store_name);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tvStoreName = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.rv_goods);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.rvGoods = (RecyclerView) viewFindViewById2;
        viewInflate.setBackground(Resource.INSTANCE.getDrawable(R$drawable.bg_white_8));
        viewInflate.setPadding(viewInflate.getPaddingLeft(), viewInflate.getPaddingTop(), viewInflate.getPaddingRight(), (int) StoreUIExtensionsKt.getMargin8());
        Intrinsics.checkNotNullExpressionValue(viewInflate, "apply(...)");
        this.rootView = viewInflate;
        ViewExtensionsKt.setOnThrottleClickListener(viewInflate, new Function0<Unit>() { // from class: com.tmall.campus.home.store.associated.AssociateStoreItemView.2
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
                String storeJumpUrl;
                AssociatedStoreList.AssociatedStoreInfo associatedStoreInfo = AssociateStoreItemView.this.data;
                if (associatedStoreInfo == null || (storeJumpUrl = associatedStoreInfo.getStoreJumpUrl()) == null) {
                    return;
                }
                NavigatorHelperKt.openUrl(AssociateStoreItemView.this, storeJumpUrl);
            }
        });
    }

    public /* synthetic */ AssociateStoreItemView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final void setData(@NotNull AssociatedStoreList.AssociatedStoreInfo data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
        updateView();
    }

    public final void updateView() {
        Unit unit;
        AssociatedStoreList.AssociatedStoreInfo associatedStoreInfo = this.data;
        if (associatedStoreInfo != null) {
            String storeName = associatedStoreInfo.getStoreName();
            if (storeName != null) {
                ViewExtensionsKt.visible(this.tvStoreName);
                this.tvStoreName.setText(storeName);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                ViewExtensionsKt.gone(this.tvStoreName);
            }
            initRecyclerView();
        }
    }

    private final void initRecyclerView() {
        List<AssociatedStoreList.AssociatedStoreItem> itemList;
        List<AssociatedStoreList.AssociatedStoreItem> listFilterNotNull;
        AssociatedStoreList.AssociatedStoreInfo associatedStoreInfo = this.data;
        if (associatedStoreInfo == null || (itemList = associatedStoreInfo.getItemList()) == null || (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(itemList)) == null) {
            return;
        }
        if (listFilterNotNull.size() > 10) {
            listFilterNotNull = listFilterNotNull.subList(0, 10);
        }
        RecyclerView recyclerView = this.rvGoods;
        AssociateGoodsAdapter associateGoodsAdapter = new AssociateGoodsAdapter();
        this.adapter = associateGoodsAdapter;
        recyclerView.setAdapter(associateGoodsAdapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.tmall.campus.home.store.associated.AssociateStoreItemView$initRecyclerView$1$2
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.getItemOffsets(outRect, view, parent, state);
                if (parent.getChildAdapterPosition(view) == 0) {
                    outRect.left = (int) StoreUIExtensionsKt.getMargin8();
                }
                outRect.right = (int) StoreUIExtensionsKt.getMargin8();
            }
        });
        AssociateGoodsAdapter associateGoodsAdapter2 = this.adapter;
        if (associateGoodsAdapter2 != null) {
            AssociatedStoreList.AssociatedStoreInfo associatedStoreInfo2 = this.data;
            associateGoodsAdapter2.setData(listFilterNotNull, associatedStoreInfo2 != null ? associatedStoreInfo2.getStoreJumpUrl() : null);
        }
        ViewExtensionsKt.setOnThrottleClickListener(this.rvGoods, new Function0<Unit>() { // from class: com.tmall.campus.home.store.associated.AssociateStoreItemView.initRecyclerView.2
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
                String storeJumpUrl;
                AssociatedStoreList.AssociatedStoreInfo associatedStoreInfo3 = AssociateStoreItemView.this.data;
                if (associatedStoreInfo3 == null || (storeJumpUrl = associatedStoreInfo3.getStoreJumpUrl()) == null) {
                    return;
                }
                NavigatorHelperKt.openUrl(AssociateStoreItemView.this, storeJumpUrl);
            }
        });
    }
}
