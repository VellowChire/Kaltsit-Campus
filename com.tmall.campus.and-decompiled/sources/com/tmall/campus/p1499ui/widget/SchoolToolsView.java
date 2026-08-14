package com.tmall.campus.p1499ui.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.R$id;
import com.tmall.campus.p1499ui.R$layout;
import com.tmall.campus.p1499ui.bean.SchoolToolsLeftInfo;
import com.tmall.campus.p1499ui.bean.SchoolToolsRightInfo;
import com.tmall.campus.p1499ui.util.Resource;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SchoolToolsView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001BB\u0011\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b<\u0010\u0014B\u001b\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\u0010>\u001a\u0004\u0018\u00010=¢\u0006\u0004\b<\u0010?B#\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\u0010>\u001a\u0004\u0018\u00010=\u0012\u0006\u0010@\u001a\u00020\u0018¢\u0006\u0004\b<\u0010AJ\u001f\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\n\u001a\u00020\u00052\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u0007J\u001d\u0010\u000b\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\u0007J#\u0010\u000f\u001a\u00020\u00052\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0005\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\u0007J\u000f\u0010\u0016\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR\u0018\u0010!\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010$\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R0\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0005\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010\u0010R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00180+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010.\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00101\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00104\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00107\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010:\u001a\u0002098\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006C"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/SchoolToolsView;", "Landroid/widget/LinearLayout;", "", "Lcom/tmall/campus/ui/bean/SchoolToolsRightInfo;", "rightList", "", "setRightRecyclerView", "(Ljava/util/List;)V", "Lcom/tmall/campus/ui/bean/SchoolToolsLeftInfo;", "leftList", "setLeftData", "setRightData", "Lkotlin/Function1;", "", "listener", "setOnSchoolToolsItemClickListener", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "initView", "(Landroid/content/Context;)V", "getRightTitlePositionList", "initRecyclerView", "()V", "", "position", "moveToCenter", "(I)V", "Landroidx/recyclerview/widget/RecyclerView;", "rvLeft", "Landroidx/recyclerview/widget/RecyclerView;", "rvRight", "Lcom/tmall/campus/ui/widget/SchoolLeftAdapter;", "leftAdapter", "Lcom/tmall/campus/ui/widget/SchoolLeftAdapter;", "Lcom/tmall/campus/ui/widget/SchoolRightAdapter;", "rightAdapter", "Lcom/tmall/campus/ui/widget/SchoolRightAdapter;", "onItemClickListener", "Lkotlin/jvm/functions/Function1;", "getOnItemClickListener", "()Lkotlin/jvm/functions/Function1;", "setOnItemClickListener", "", "rightTitlePositions", "Ljava/util/List;", "toPosition", "I", "", "isLeftClick", "Z", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "decoration", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "Landroidx/recyclerview/widget/GridLayoutManager;", "gridLayoutManager", "Landroidx/recyclerview/widget/GridLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "linearLayoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "<init>", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "TopSmoothScroller", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSchoolToolsView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SchoolToolsView.kt\ncom/tmall/campus/ui/widget/SchoolToolsView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,197:1\n1864#2,3:198\n1#3:201\n*S KotlinDebug\n*F\n+ 1 SchoolToolsView.kt\ncom/tmall/campus/ui/widget/SchoolToolsView\n*L\n61#1:198,3\n*E\n"})
public final class SchoolToolsView extends LinearLayout {

    @Nullable
    public RecyclerView.ItemDecoration decoration;
    public GridLayoutManager gridLayoutManager;
    public boolean isLeftClick;

    @Nullable
    public SchoolLeftAdapter leftAdapter;
    public LinearLayoutManager linearLayoutManager;

    @Nullable
    public Function1<? super String, Unit> onItemClickListener;

    @Nullable
    public SchoolRightAdapter rightAdapter;

    @NotNull
    public final List<Integer> rightTitlePositions;
    public RecyclerView rvLeft;
    public RecyclerView rvRight;
    public int toPosition;

    @Nullable
    public final Function1<String, Unit> getOnItemClickListener() {
        return this.onItemClickListener;
    }

    public final void setOnItemClickListener(@Nullable Function1<? super String, Unit> function1) {
        this.onItemClickListener = function1;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SchoolToolsView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SchoolToolsView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SchoolToolsView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.rightTitlePositions = new ArrayList();
        this.toPosition = -1;
        initView(context);
    }

    public final void initView(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.view_school_tools, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R$id.rv_left);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.rvLeft = (RecyclerView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.rv_right);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.rvRight = (RecyclerView) viewFindViewById2;
        initRecyclerView();
    }

    public final void getRightTitlePositionList(List<SchoolToolsRightInfo> rightList) {
        if (rightList != null) {
            int i = 0;
            for (Object obj : rightList) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (((SchoolToolsRightInfo) obj).getType() == 1) {
                    this.rightTitlePositions.add(Integer.valueOf(i));
                }
                i = i2;
            }
        }
    }

    public final void initRecyclerView() {
        this.leftAdapter = new SchoolLeftAdapter();
        this.linearLayoutManager = new LinearLayoutManager(getContext(), 1, false);
        RecyclerView recyclerView = this.rvLeft;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvLeft");
            recyclerView = null;
        }
        LinearLayoutManager linearLayoutManager = this.linearLayoutManager;
        if (linearLayoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linearLayoutManager");
            linearLayoutManager = null;
        }
        recyclerView.setLayoutManager(linearLayoutManager);
        RecyclerView recyclerView3 = this.rvLeft;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvLeft");
            recyclerView3 = null;
        }
        recyclerView3.setAdapter(this.leftAdapter);
        SchoolLeftAdapter schoolLeftAdapter = this.leftAdapter;
        if (schoolLeftAdapter != null) {
            schoolLeftAdapter.setOnLeftItemClickListener(new Function1<Integer, Unit>() { // from class: com.tmall.campus.ui.widget.SchoolToolsView.initRecyclerView.1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                    invoke(num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(int i) {
                    if (i < 0 || i >= SchoolToolsView.this.rightTitlePositions.size()) {
                        return;
                    }
                    try {
                        RecyclerView recyclerView4 = SchoolToolsView.this.rvRight;
                        GridLayoutManager gridLayoutManager = null;
                        if (recyclerView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("rvRight");
                            recyclerView4 = null;
                        }
                        recyclerView4.stopScroll();
                        SchoolToolsView schoolToolsView = SchoolToolsView.this;
                        TopSmoothScroller topSmoothScroller = schoolToolsView.new TopSmoothScroller(schoolToolsView.getContext());
                        topSmoothScroller.setTargetPosition(((Number) SchoolToolsView.this.rightTitlePositions.get(i)).intValue());
                        GridLayoutManager gridLayoutManager2 = SchoolToolsView.this.gridLayoutManager;
                        if (gridLayoutManager2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("gridLayoutManager");
                        } else {
                            gridLayoutManager = gridLayoutManager2;
                        }
                        gridLayoutManager.startSmoothScroll(topSmoothScroller);
                        SchoolToolsView.this.isLeftClick = true;
                        SchoolToolsView.this.moveToCenter(i);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        }
        this.rightAdapter = new SchoolRightAdapter();
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 4);
        this.gridLayoutManager = gridLayoutManager;
        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.tmall.campus.ui.widget.SchoolToolsView.initRecyclerView.2
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public int getSpanSize(int position) {
                if (position == -1) {
                    GridLayoutManager gridLayoutManager2 = SchoolToolsView.this.gridLayoutManager;
                    if (gridLayoutManager2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("gridLayoutManager");
                        gridLayoutManager2 = null;
                    }
                    return gridLayoutManager2.getSpanCount();
                }
                SchoolRightAdapter schoolRightAdapter = SchoolToolsView.this.rightAdapter;
                return (schoolRightAdapter == null || schoolRightAdapter.getItemViewType(position) != 1) ? 1 : 4;
            }
        });
        RecyclerView recyclerView4 = this.rvRight;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvRight");
            recyclerView4 = null;
        }
        GridLayoutManager gridLayoutManager2 = this.gridLayoutManager;
        if (gridLayoutManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gridLayoutManager");
            gridLayoutManager2 = null;
        }
        recyclerView4.setLayoutManager(gridLayoutManager2);
        RecyclerView recyclerView5 = this.rvRight;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvRight");
            recyclerView5 = null;
        }
        recyclerView5.setAdapter(this.rightAdapter);
        recyclerView5.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.tmall.campus.ui.widget.SchoolToolsView$initRecyclerView$3$1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(@NotNull RecyclerView recyclerView6, int newState) {
                Intrinsics.checkNotNullParameter(recyclerView6, "recyclerView");
                super.onScrollStateChanged(recyclerView6, newState);
                if (this.this$0.isLeftClick && 1 == newState) {
                    this.this$0.isLeftClick = false;
                }
            }
        });
        RecyclerView recyclerView6 = this.rvRight;
        if (recyclerView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvRight");
        } else {
            recyclerView2 = recyclerView6;
        }
        recyclerView2.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.tmall.campus.ui.widget.SchoolToolsView$initRecyclerView$3$2
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.getItemOffsets(outRect, view, parent, state);
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                RecyclerView.Adapter adapter = parent.getAdapter();
                if (adapter == null || adapter.getItemViewType(childAdapterPosition) != 2) {
                    return;
                }
                outRect.left = (int) Resource.getDimens(R$dimen.dp_5);
            }
        });
    }

    private final void setRightRecyclerView(List<SchoolToolsRightInfo> rightList) {
        List<SchoolToolsRightInfo> list = rightList;
        RecyclerView recyclerView = null;
        if (list == null || list.isEmpty()) {
            RecyclerView.ItemDecoration itemDecoration = this.decoration;
            if (itemDecoration != null) {
                RecyclerView recyclerView2 = this.rvRight;
                if (recyclerView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rvRight");
                } else {
                    recyclerView = recyclerView2;
                }
                recyclerView.removeItemDecoration(itemDecoration);
                return;
            }
            return;
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.decoration = new ItemHeaderDecoration(context, rightList);
        RecyclerView recyclerView3 = this.rvRight;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvRight");
        } else {
            recyclerView = recyclerView3;
        }
        RecyclerView.ItemDecoration itemDecoration2 = this.decoration;
        Intrinsics.checkNotNull(itemDecoration2, "null cannot be cast to non-null type com.tmall.campus.ui.widget.ItemHeaderDecoration");
        recyclerView.addItemDecoration((ItemHeaderDecoration) itemDecoration2);
        RecyclerView.ItemDecoration itemDecoration3 = this.decoration;
        Intrinsics.checkNotNull(itemDecoration3, "null cannot be cast to non-null type com.tmall.campus.ui.widget.ItemHeaderDecoration");
        ((ItemHeaderDecoration) itemDecoration3).setCheckListener(new Function1<Integer, Unit>() { // from class: com.tmall.campus.ui.widget.SchoolToolsView.setRightRecyclerView.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i) {
                if (SchoolToolsView.this.isLeftClick) {
                    return;
                }
                SchoolLeftAdapter schoolLeftAdapter = SchoolToolsView.this.leftAdapter;
                if (schoolLeftAdapter != null) {
                    schoolLeftAdapter.setLeftPosition(i);
                }
                SchoolToolsView.this.moveToCenter(i);
            }
        });
    }

    public final void setLeftData(@Nullable List<SchoolToolsLeftInfo> leftList) {
        SchoolLeftAdapter schoolLeftAdapter;
        if (leftList == null || (schoolLeftAdapter = this.leftAdapter) == null) {
            return;
        }
        schoolLeftAdapter.setData(leftList);
    }

    public final void setRightData(@Nullable List<SchoolToolsRightInfo> rightList) {
        SchoolRightAdapter schoolRightAdapter;
        setRightRecyclerView(rightList);
        if (rightList != null && (schoolRightAdapter = this.rightAdapter) != null) {
            schoolRightAdapter.setData(rightList);
        }
        getRightTitlePositionList(rightList);
        SchoolRightAdapter schoolRightAdapter2 = this.rightAdapter;
        if (schoolRightAdapter2 == null) {
            return;
        }
        schoolRightAdapter2.setOnItemClickListener(this.onItemClickListener);
    }

    public final void setOnSchoolToolsItemClickListener(@Nullable Function1<? super String, Unit> listener) {
        this.onItemClickListener = listener;
    }

    public final void moveToCenter(int position) {
        RecyclerView recyclerView = this.rvLeft;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvLeft");
            recyclerView = null;
        }
        LinearLayoutManager linearLayoutManager = this.linearLayoutManager;
        if (linearLayoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linearLayoutManager");
            linearLayoutManager = null;
        }
        View childAt = recyclerView.getChildAt(position - linearLayoutManager.findFirstVisibleItemPosition());
        Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
        int top2 = childAt.getTop();
        RecyclerView recyclerView3 = this.rvLeft;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvLeft");
            recyclerView3 = null;
        }
        int height = top2 - (recyclerView3.getHeight() / 2);
        RecyclerView recyclerView4 = this.rvLeft;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvLeft");
        } else {
            recyclerView2 = recyclerView4;
        }
        recyclerView2.smoothScrollBy(0, height);
    }

    /* JADX INFO: compiled from: SchoolToolsView.kt */
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0014J\b\u0010\t\u001a\u00020\nH\u0014J\b\u0010\u000b\u001a\u00020\nH\u0014¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/SchoolToolsView$TopSmoothScroller;", "Landroidx/recyclerview/widget/LinearSmoothScroller;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Lcom/tmall/campus/ui/widget/SchoolToolsView;Landroid/content/Context;)V", "calculateSpeedPerPixel", "", "displayMetrics", "Landroid/util/DisplayMetrics;", "getHorizontalSnapPreference", "", "getVerticalSnapPreference", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class TopSmoothScroller extends LinearSmoothScroller {
        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        public int getHorizontalSnapPreference() {
            return -1;
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        public int getVerticalSnapPreference() {
            return -1;
        }

        public TopSmoothScroller(@Nullable Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        public float calculateSpeedPerPixel(@NotNull DisplayMetrics displayMetrics) {
            Intrinsics.checkNotNullParameter(displayMetrics, "displayMetrics");
            return 50.0f / displayMetrics.densityDpi;
        }
    }
}
