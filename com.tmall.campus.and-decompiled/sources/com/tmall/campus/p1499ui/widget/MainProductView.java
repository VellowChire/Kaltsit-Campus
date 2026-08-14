package com.tmall.campus.p1499ui.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.R$id;
import com.tmall.campus.p1499ui.R$layout;
import com.tmall.campus.p1499ui.bean.BannerResourceCode;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.MainProductAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MainProductView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010#\u001a\u00020\u0010H\u0002J\u0010\u0010$\u001a\u00020\u00102\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0006\u0010%\u001a\u00020\u0010J\u0016\u0010&\u001a\u00020\u00102\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010(J\u001c\u0010*\u001a\u00020\u00102\u0014\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000eJ\u000e\u0010,\u001a\u00020\u00102\u0006\u0010-\u001a\u00020.R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R(\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014R6\u0010\u0018\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR(\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0012\"\u0004\b \u0010\u0014R\u000e\u0010!\u001a\u00020\"X\u0082.¢\u0006\u0002\n\u0000¨\u0006/"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/MainProductView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "adapter", "Lcom/tmall/campus/ui/widget/MainProductAdapter;", "onBgImageClickListener", "Lkotlin/Function1;", "", "", "getOnBgImageClickListener", "()Lkotlin/jvm/functions/Function1;", "setOnBgImageClickListener", "(Lkotlin/jvm/functions/Function1;)V", "onJumpClickListener", "getOnJumpClickListener", "setOnJumpClickListener", "onProductImgClickListener", "Lkotlin/Function3;", "getOnProductImgClickListener", "()Lkotlin/jvm/functions/Function3;", "setOnProductImgClickListener", "(Lkotlin/jvm/functions/Function3;)V", "onProductPositionChange", "getOnProductPositionChange", "setOnProductPositionChange", "rcProduct", "Landroidx/recyclerview/widget/RecyclerView;", "initRecyclerView", "initView", "setOnItemClickListener", "setProductList", "products", "", "Lcom/tmall/campus/ui/bean/BannerResourceCode$BannerInfo;", "setProductPositionChange", "listener", "setScrollToPositionObserver", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nMainProductView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainProductView.kt\ncom/tmall/campus/ui/widget/MainProductView\n+ 2 LiveEventBus.kt\ncom/tmall/campus/baseapi/eventbus/LiveEventBus$PrimitiveBus\n*L\n1#1,92:1\n218#2,12:93\n*S KotlinDebug\n*F\n+ 1 MainProductView.kt\ncom/tmall/campus/ui/widget/MainProductView\n*L\n80#1:93,12\n*E\n"})
public final class MainProductView extends ConstraintLayout {

    @Nullable
    public MainProductAdapter adapter;

    @Nullable
    public Function1<? super String, Unit> onBgImageClickListener;

    @Nullable
    public Function1<? super String, Unit> onJumpClickListener;

    @Nullable
    public Function3<? super String, ? super String, ? super Integer, Unit> onProductImgClickListener;

    @Nullable
    public Function1<? super Integer, Unit> onProductPositionChange;
    public RecyclerView rcProduct;

    @Nullable
    public final Function1<String, Unit> getOnJumpClickListener() {
        return this.onJumpClickListener;
    }

    public final void setOnJumpClickListener(@Nullable Function1<? super String, Unit> function1) {
        this.onJumpClickListener = function1;
    }

    @Nullable
    public final Function1<Integer, Unit> getOnProductPositionChange() {
        return this.onProductPositionChange;
    }

    public final void setOnProductPositionChange(@Nullable Function1<? super Integer, Unit> function1) {
        this.onProductPositionChange = function1;
    }

    @Nullable
    public final Function3<String, String, Integer, Unit> getOnProductImgClickListener() {
        return this.onProductImgClickListener;
    }

    public final void setOnProductImgClickListener(@Nullable Function3<? super String, ? super String, ? super Integer, Unit> function3) {
        this.onProductImgClickListener = function3;
    }

    @Nullable
    public final Function1<String, Unit> getOnBgImageClickListener() {
        return this.onBgImageClickListener;
    }

    public final void setOnBgImageClickListener(@Nullable Function1<? super String, Unit> function1) {
        this.onBgImageClickListener = function1;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MainProductView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MainProductView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainProductView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        initView(context);
    }

    private final void initView(Context context) {
        View viewFindViewById = LayoutInflater.from(context).inflate(R$layout.view_product_banner, (ViewGroup) this, true).findViewById(R$id.rv_product_banner);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.rcProduct = (RecyclerView) viewFindViewById;
        initRecyclerView();
    }

    private final void initRecyclerView() {
        this.adapter = new MainProductAdapter();
        RecyclerView recyclerView = this.rcProduct;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rcProduct");
            recyclerView = null;
        }
        final Context context = recyclerView.getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager(context) { // from class: com.tmall.campus.ui.widget.MainProductView$initRecyclerView$1$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollHorizontally() {
                return false;
            }
        });
        recyclerView.setAdapter(this.adapter);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.tmall.campus.ui.widget.MainProductView$initRecyclerView$1$2
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.getItemOffsets(outRect, view, parent, state);
                if (parent.getChildAdapterPosition(view) != 0) {
                    outRect.left = (int) Resource.getDimens(R$dimen.dp_12);
                }
            }
        });
    }

    public final void setOnItemClickListener() {
        MainProductAdapter mainProductAdapter = this.adapter;
        if (mainProductAdapter != null) {
            mainProductAdapter.setOnItemClickListener(this.onJumpClickListener);
        }
        MainProductAdapter mainProductAdapter2 = this.adapter;
        if (mainProductAdapter2 != null) {
            mainProductAdapter2.setOnProductImgClickListener(this.onProductImgClickListener);
        }
        MainProductAdapter mainProductAdapter3 = this.adapter;
        if (mainProductAdapter3 != null) {
            mainProductAdapter3.setOnProductPositionChange(this.onProductPositionChange);
        }
        MainProductAdapter mainProductAdapter4 = this.adapter;
        if (mainProductAdapter4 == null) {
            return;
        }
        mainProductAdapter4.setOnBgImageClickListener(this.onBgImageClickListener);
    }

    public final void setProductPositionChange(@Nullable Function1<? super Integer, Unit> listener) {
        this.onProductPositionChange = listener;
    }

    public final void setProductList(@Nullable List<BannerResourceCode.BannerInfo> products) {
        MainProductAdapter mainProductAdapter;
        if (products == null || (mainProductAdapter = this.adapter) == null) {
            return;
        }
        mainProductAdapter.setData(products);
    }

    public final void setScrollToPositionObserver(@NotNull LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        final LiveEventBus.PrimitiveBus primitiveBusM78654on = LiveEventBus.INSTANCE.m78654on("position");
        String eventKey = primitiveBusM78654on.getEventKey();
        final Function1<LiveEventBus.PrimitiveIntEvent, Unit> function1 = new Function1<LiveEventBus.PrimitiveIntEvent, Unit>() { // from class: com.tmall.campus.ui.widget.MainProductView$setScrollToPositionObserver$$inlined$observeInt$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(LiveEventBus.PrimitiveIntEvent primitiveIntEvent) {
                invoke2(primitiveIntEvent);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(LiveEventBus.PrimitiveIntEvent primitiveIntEvent) {
                MainProductAdapter mainProductAdapter;
                if (Intrinsics.areEqual(primitiveIntEvent.getEventKey(), primitiveBusM78654on.getEventKey())) {
                    int intValue = primitiveIntEvent.getIntValue();
                    RecyclerView recyclerView = this.rcProduct;
                    RecyclerView recyclerView2 = null;
                    if (recyclerView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rcProduct");
                        recyclerView = null;
                    }
                    recyclerView.smoothScrollToPosition(intValue);
                    RecyclerView recyclerView3 = this.rcProduct;
                    if (recyclerView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rcProduct");
                        recyclerView3 = null;
                    }
                    RecyclerView.LayoutManager layoutManager = recyclerView3.getLayoutManager();
                    Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                    int iFindFirstVisibleItemPosition = intValue - ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition();
                    if (iFindFirstVisibleItemPosition >= 0) {
                        RecyclerView recyclerView4 = this.rcProduct;
                        if (recyclerView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("rcProduct");
                        } else {
                            recyclerView2 = recyclerView4;
                        }
                        RecyclerView.ViewHolder viewHolderFindViewHolderForLayoutPosition = recyclerView2.findViewHolderForLayoutPosition(iFindFirstVisibleItemPosition);
                        if (viewHolderFindViewHolderForLayoutPosition == null || (mainProductAdapter = this.adapter) == null) {
                            return;
                        }
                        mainProductAdapter.setPositionItemView(intValue, (MainProductAdapter.ViewHolder) viewHolderFindViewHolderForLayoutPosition);
                    }
                }
            }
        };
        primitiveBusM78654on.observeInt(lifecycleOwner, null, eventKey, false, new Observer(function1) { // from class: com.tmall.campus.ui.widget.MainProductView$inlined$sam$i$androidx_lifecycle_Observer$0
            public final /* synthetic */ Function1 function;

            {
                Intrinsics.checkNotNullParameter(function1, "function");
                this.function = function1;
            }

            @Override // androidx.lifecycle.Observer
            public final /* synthetic */ void onChanged(Object obj) {
                this.function.invoke(obj);
            }
        });
    }
}
