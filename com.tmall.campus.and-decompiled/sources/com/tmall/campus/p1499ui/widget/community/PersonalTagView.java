package com.tmall.campus.p1499ui.widget.community;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.R$drawable;
import com.tmall.campus.p1499ui.R$id;
import com.tmall.campus.p1499ui.R$layout;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.BubbleView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PersonalTagView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b&\u0010\u0006B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010(\u001a\u0004\u0018\u00010'¢\u0006\u0004\b&\u0010)B#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010(\u001a\u0004\u0018\u00010'\u0012\u0006\u0010*\u001a\u00020\u000e¢\u0006\u0004\b&\u0010+J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\f\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0013\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\u0013\u0010\rR\u0016\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001a\u001a\u00020\u00018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u001fR\u0016\u0010!\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010$\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006,"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/community/PersonalTagView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "", "initView", "(Landroid/content/Context;)V", "initRecyclerView", "()V", "", "", "data", "setData", "(Ljava/util/List;)V", "", "parentWidth", "rvWidth", "isShowExpand", "(II)V", "showBubbleView", "Landroidx/recyclerview/widget/RecyclerView;", "rvTag", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/widget/ImageView;", "ivExpand", "Landroid/widget/ImageView;", "clExpand", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/tmall/campus/ui/widget/community/PersonalTagAdapter;", "adapter", "Lcom/tmall/campus/ui/widget/community/PersonalTagAdapter;", "Ljava/util/List;", "", "isExpand", "Z", "Lcom/tmall/campus/ui/widget/BubbleView;", "bubbleView", "Lcom/tmall/campus/ui/widget/BubbleView;", "<init>", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class PersonalTagView extends ConstraintLayout {

    @Nullable
    public PersonalTagAdapter adapter;

    @Nullable
    public BubbleView bubbleView;
    public ConstraintLayout clExpand;

    @NotNull
    public List<String> data;
    public boolean isExpand;
    public ImageView ivExpand;
    public RecyclerView rvTag;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PersonalTagView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PersonalTagView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PersonalTagView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.data = new ArrayList();
        initView(context);
    }

    private final void initView(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.view_personal_tag, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R$id.rv_tag);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.rvTag = (RecyclerView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.iv_expand);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.ivExpand = (ImageView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R$id.cl_expand);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.clExpand = (ConstraintLayout) viewFindViewById3;
        initRecyclerView();
    }

    public final void showBubbleView(final List<String> data) {
        ConstraintLayout constraintLayout = this.clExpand;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clExpand");
            constraintLayout = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(constraintLayout, new Function0<Unit>() { // from class: com.tmall.campus.ui.widget.community.PersonalTagView.showBubbleView.1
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
                if (PersonalTagView.this.isExpand) {
                    return;
                }
                Logger.viewClick$default(Logger.INSTANCE, "Page_zdz_homepage", BlockEnum.COMMUNITY_ITEM_MORE_TAGS.getBlock(), null, 4, null);
                ImageView imageView = PersonalTagView.this.ivExpand;
                ImageView imageView2 = null;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivExpand");
                    imageView = null;
                }
                imageView.setImageResource(R$drawable.ic_expand_up);
                PersonalTagView personalTagView = PersonalTagView.this;
                Context context = personalTagView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                personalTagView.bubbleView = new BubbleView(context).setData(data);
                BubbleView bubbleView = PersonalTagView.this.bubbleView;
                if (bubbleView != null) {
                    ImageView imageView3 = PersonalTagView.this.ivExpand;
                    if (imageView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("ivExpand");
                    } else {
                        imageView2 = imageView3;
                    }
                    bubbleView.show(imageView2, (int) Resource.getDimens(R$dimen.dp_12), (int) Resource.getDimens(R$dimen.dp_5));
                }
                PersonalTagView.this.isExpand = true;
                BubbleView bubbleView2 = PersonalTagView.this.bubbleView;
                if (bubbleView2 != null) {
                    final PersonalTagView personalTagView2 = PersonalTagView.this;
                    bubbleView2.setOnBubbleDismissListener(new Function0<Unit>() { // from class: com.tmall.campus.ui.widget.community.PersonalTagView.showBubbleView.1.1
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
                            ImageView imageView4 = personalTagView2.ivExpand;
                            if (imageView4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("ivExpand");
                                imageView4 = null;
                            }
                            imageView4.setImageResource(R$drawable.ic_expand_down);
                            personalTagView2.isExpand = false;
                        }
                    });
                }
            }
        });
    }

    public final void initRecyclerView() {
        this.adapter = new PersonalTagAdapter();
        RecyclerView recyclerView = this.rvTag;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvTag");
            recyclerView = null;
        }
        recyclerView.setNestedScrollingEnabled(false);
        final Context context = recyclerView.getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager(context) { // from class: com.tmall.campus.ui.widget.community.PersonalTagView$initRecyclerView$1$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollHorizontally() {
                return false;
            }
        });
        recyclerView.setAdapter(this.adapter);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.tmall.campus.ui.widget.community.PersonalTagView$initRecyclerView$1$2
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.getItemOffsets(outRect, view, parent, state);
                if (parent.getChildAdapterPosition(view) != 0) {
                    outRect.left = (int) Resource.getDimens(R$dimen.dp_4);
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void onDrawOver(@NotNull Canvas c, @NotNull RecyclerView parent, @NotNull RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(c, "c");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.onDrawOver(c, parent, state);
                RecyclerView recyclerView2 = this.this$0.rvTag;
                RecyclerView recyclerView3 = null;
                if (recyclerView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rvTag");
                    recyclerView2 = null;
                }
                ViewParent parent2 = recyclerView2.getParent();
                Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.ViewGroup");
                int width = ((ViewGroup) parent2).getWidth();
                RecyclerView recyclerView4 = this.this$0.rvTag;
                if (recyclerView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rvTag");
                } else {
                    recyclerView3 = recyclerView4;
                }
                this.this$0.isShowExpand(width, recyclerView3.getWidth());
            }
        });
    }

    public final void setData(@NotNull List<String> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
        PersonalTagAdapter personalTagAdapter = this.adapter;
        if (personalTagAdapter != null) {
            personalTagAdapter.setData(data);
        }
        showBubbleView(data);
    }

    public final void isShowExpand(int parentWidth, int rvWidth) {
        ConstraintLayout constraintLayout = null;
        if (rvWidth >= parentWidth) {
            ConstraintLayout constraintLayout2 = this.clExpand;
            if (constraintLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clExpand");
            } else {
                constraintLayout = constraintLayout2;
            }
            ViewExtensionsKt.visible(constraintLayout);
            return;
        }
        ConstraintLayout constraintLayout3 = this.clExpand;
        if (constraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clExpand");
        } else {
            constraintLayout = constraintLayout3;
        }
        ViewExtensionsKt.invisible(constraintLayout);
    }
}
