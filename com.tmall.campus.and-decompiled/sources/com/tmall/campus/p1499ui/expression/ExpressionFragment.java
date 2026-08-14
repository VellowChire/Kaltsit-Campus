package com.tmall.campus.p1499ui.expression;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.R$id;
import com.tmall.campus.p1499ui.R$layout;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import com.tmall.campus.p1499ui.base.BaseFragment;
import com.tmall.campus.p1499ui.expression.bean.Expression;
import com.tmall.campus.p1499ui.expression.bean.ExpressionPackage;
import com.tmall.campus.p1499ui.expression.bean.RecentlyList;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.utils.DeviceUtils;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ExpressionFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 H2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00020\u00030\u00042\u00020\u0005:\u0001HB\u0007¢\u0006\u0004\bG\u0010\u000bJ\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u000bJ\u000f\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u000bJ\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J1\u0010\u0019\u001a\u00020\t2\u0010\u0010\u0016\u001a\f\u0012\u0004\u0012\u00020\u0003\u0012\u0002\b\u00030\u00152\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ1\u0010\u001c\u001a\u00020\u001b2\u0010\u0010\u0016\u001a\f\u0012\u0004\u0012\u00020\u0003\u0012\u0002\b\u00030\u00152\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010!\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\f2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\tH\u0002¢\u0006\u0004\b#\u0010\u000bR\u0016\u0010%\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010&R\u0016\u0010)\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010*R\u001b\u00100\u001a\u00020+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u001b\u00103\u001a\u00020+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u0010-\u001a\u0004\b2\u0010/R\u0018\u00105\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u00108\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R6\u0010;\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020\t\u0018\u00010:8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010A\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010F¨\u0006I"}, m86443d2 = {"Lcom/tmall/campus/ui/expression/ExpressionFragment;", "Lcom/tmall/campus/ui/base/BaseFragment;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter$OnItemClickListener;", "Lcom/tmall/campus/ui/expression/bean/Expression;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter$OnItemLongClickListener;", "Landroid/view/View$OnTouchListener;", "", "getFragmentLayoutId", "()I", "", WeexContainerFragment.KEY_INIT_DATA, "()V", "Landroid/view/View;", "contentView", "initView", "(Landroid/view/View;)V", "updateRecentExpression", "onResume", "", "getPageName", "()Ljava/lang/Void;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "adapter", "view", "position", AtomString.ATOM_EXT_onClick, "(Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;Landroid/view/View;I)V", "", "onLongClick", "(Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;Landroid/view/View;I)Z", "v", "Landroid/view/MotionEvent;", "event", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "showExpression", "Landroidx/recyclerview/widget/RecyclerView;", "rvRecent", "Landroidx/recyclerview/widget/RecyclerView;", "rvAll", "Landroid/widget/TextView;", "tvRecent", "Landroid/widget/TextView;", "Lcom/tmall/campus/ui/expression/ExpressionAdapter;", "recentAdapter$delegate", "Lkotlin/Lazy;", "getRecentAdapter", "()Lcom/tmall/campus/ui/expression/ExpressionAdapter;", "recentAdapter", "allAdapter$delegate", "getAllAdapter", "allAdapter", "Landroid/widget/PopupWindow;", "popupWindow", "Landroid/widget/PopupWindow;", "Lcom/tmall/campus/ui/expression/bean/ExpressionPackage;", "expressPackage", "Lcom/tmall/campus/ui/expression/bean/ExpressionPackage;", "Lkotlin/Function2;", "onSelect", "Lkotlin/jvm/functions/Function2;", "getOnSelect", "()Lkotlin/jvm/functions/Function2;", "setOnSelect", "(Lkotlin/jvm/functions/Function2;)V", "previewWebp", "Z", "getPreviewWebp", "()Z", "setPreviewWebp", "(Z)V", "<init>", "Companion", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nExpressionFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExpressionFragment.kt\ncom/tmall/campus/ui/expression/ExpressionFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,176:1\n1855#2,2:177\n*S KotlinDebug\n*F\n+ 1 ExpressionFragment.kt\ncom/tmall/campus/ui/expression/ExpressionFragment\n*L\n99#1:177,2\n*E\n"})
public final class ExpressionFragment extends BaseFragment implements BaseQuickAdapter.OnItemClickListener<Expression>, BaseQuickAdapter.OnItemLongClickListener<Expression>, View.OnTouchListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public ExpressionPackage expressPackage;

    @Nullable
    public Function2<? super Expression, ? super ExpressionPackage, Unit> onSelect;

    @Nullable
    public PopupWindow popupWindow;
    public boolean previewWebp;
    public RecyclerView rvAll;
    public RecyclerView rvRecent;
    public TextView tvRecent;

    /* JADX INFO: renamed from: recentAdapter$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy recentAdapter = LazyKt__LazyJVMKt.lazy(new Function0<ExpressionAdapter>() { // from class: com.tmall.campus.ui.expression.ExpressionFragment$recentAdapter$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ExpressionAdapter invoke() {
            return new ExpressionAdapter(this.this$0.expressPackage, false, 2, null);
        }
    });

    /* JADX INFO: renamed from: allAdapter$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy allAdapter = LazyKt__LazyJVMKt.lazy(new Function0<ExpressionAdapter>() { // from class: com.tmall.campus.ui.expression.ExpressionFragment$allAdapter$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ExpressionAdapter invoke() {
            return new ExpressionAdapter(this.this$0.expressPackage, false, 2, null);
        }
    });

    @Nullable
    /* JADX INFO: renamed from: getPageName, reason: collision with other method in class */
    public Void m87461getPageName() {
        return null;
    }

    /* JADX INFO: compiled from: ExpressionFragment.kt */
    @Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/ui/expression/ExpressionFragment$Companion;", "", "()V", "KEY_DATA", "", "newInstance", "Lcom/tmall/campus/ui/expression/ExpressionFragment;", "expressPackage", "Lcom/tmall/campus/ui/expression/bean/ExpressionPackage;", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final ExpressionFragment newInstance(@Nullable ExpressionPackage expressPackage) {
            ExpressionFragment expressionFragment = new ExpressionFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("data", expressPackage);
            expressionFragment.setArguments(bundle);
            return expressionFragment;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    /* JADX INFO: renamed from: getPageName */
    public /* bridge */ /* synthetic */ String getWebTitle() {
        return (String) m87461getPageName();
    }

    public final ExpressionAdapter getRecentAdapter() {
        return (ExpressionAdapter) this.recentAdapter.getValue();
    }

    public final ExpressionAdapter getAllAdapter() {
        return (ExpressionAdapter) this.allAdapter.getValue();
    }

    public final void setOnSelect(@Nullable Function2<? super Expression, ? super ExpressionPackage, Unit> function2) {
        this.onSelect = function2;
    }

    public final void setPreviewWebp(boolean z) {
        this.previewWebp = z;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public int getFragmentLayoutId() {
        return R$layout.fragment_expression;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void initData() {
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("data") : null;
        this.expressPackage = serializable instanceof ExpressionPackage ? (ExpressionPackage) serializable : null;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void initView(@NotNull View contentView) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        View viewFindViewById = contentView.findViewById(R$id.rv_recent);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.rvRecent = (RecyclerView) viewFindViewById;
        View viewFindViewById2 = contentView.findViewById(R$id.rv_all);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.rvAll = (RecyclerView) viewFindViewById2;
        View viewFindViewById3 = contentView.findViewById(R$id.tv_recent);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.tvRecent = (TextView) viewFindViewById3;
        RecyclerView recyclerView = this.rvRecent;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvRecent");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new GridLayoutManager(contentView.getContext(), 8));
        getRecentAdapter().setOnItemClickListener(this);
        getRecentAdapter().setOnItemLongClickListener(this);
        getRecentAdapter().setOnItemTouchListener(this);
        RecyclerView recyclerView3 = this.rvRecent;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvRecent");
            recyclerView3 = null;
        }
        recyclerView3.setAdapter(getRecentAdapter());
        RecyclerView recyclerView4 = this.rvAll;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvAll");
            recyclerView4 = null;
        }
        recyclerView4.setLayoutManager(new GridLayoutManager(contentView.getContext(), 8));
        getAllAdapter().setOnItemClickListener(this);
        getAllAdapter().setOnItemLongClickListener(this);
        getAllAdapter().setOnItemTouchListener(this);
        RecyclerView recyclerView5 = this.rvAll;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvAll");
        } else {
            recyclerView2 = recyclerView5;
        }
        recyclerView2.setAdapter(getAllAdapter());
        showExpression();
    }

    public final void updateRecentExpression() {
        ExpressionPackage expressionPackage = this.expressPackage;
        TextView textView = null;
        RecentlyList<Expression> recentList = expressionPackage != null ? expressionPackage.getRecentList() : null;
        if (recentList == null || recentList.size() <= 0) {
            getRecentAdapter().submitList(null);
            TextView textView2 = this.tvRecent;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvRecent");
            } else {
                textView = textView2;
            }
            ViewExtensionsKt.gone(textView);
            return;
        }
        List<Expression> list = recentList.toList();
        getRecentAdapter().submitList(list.subList(0, Math.min(list.size(), 8)));
        TextView textView3 = this.tvRecent;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvRecent");
        } else {
            textView = textView3;
        }
        ViewExtensionsKt.visible(textView);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() throws IllegalAccessException, InstantiationException {
        super.onResume();
        updateRecentExpression();
    }

    public final void showExpression() {
        List<Expression> expressionList;
        ArrayList arrayList = new ArrayList();
        ExpressionPackage expressionPackage = this.expressPackage;
        if (expressionPackage != null && (expressionList = expressionPackage.getExpressionList()) != null) {
            for (Expression expression : expressionList) {
                if ((expression != null ? expression.getName() : null) != null) {
                    arrayList.add(expression);
                }
            }
        }
        getAllAdapter().submitList(arrayList);
    }

    @Override // com.tmall.campus.ui.adapter.BaseQuickAdapter.OnItemClickListener
    public void onClick(@NotNull BaseQuickAdapter<Expression, ?> adapter, @NotNull View view, int position) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(view, "view");
        Expression item = adapter.getItem(position);
        if (item == null) {
            return;
        }
        Function2<? super Expression, ? super ExpressionPackage, Unit> function2 = this.onSelect;
        if (function2 != null) {
            ExpressionPackage expressionPackage = this.expressPackage;
            if (expressionPackage == null) {
                return;
            } else {
                function2.mo86887invoke(item, expressionPackage);
            }
        }
        ExpressionPackage expressionPackage2 = this.expressPackage;
        if (expressionPackage2 != null) {
            expressionPackage2.addRecent(item);
        }
    }

    @Override // com.tmall.campus.ui.adapter.BaseQuickAdapter.OnItemLongClickListener
    public boolean onLongClick(@NotNull BaseQuickAdapter<Expression, ?> adapter, @NotNull View view, int position) {
        int dimens;
        View viewInflate;
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(view, "view");
        Expression item = adapter.getItem(position);
        if (item == null) {
            return false;
        }
        int dimens2 = (int) Resource.getDimens(R$dimen.dp_95);
        int dimens3 = (int) Resource.getDimens(R$dimen.dp_124);
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i = (iArr[1] - dimens3) - 75;
        int i2 = position % 8;
        if (i2 == 0) {
            dimens = ((int) Resource.getDimens(R$dimen.dp_6)) - 70;
            viewInflate = getLayoutInflater().inflate(R$layout.layout_expression_pre_left, (ViewGroup) null);
        } else if (i2 == 7) {
            dimens = (DeviceUtils.INSTANCE.getScreenWidth() - dimens2) - 70;
            viewInflate = getLayoutInflater().inflate(R$layout.layout_expression_pre_right, (ViewGroup) null);
        } else {
            dimens = ((iArr[0] + (view.getWidth() / 2)) - (dimens2 / 2)) - 66;
            viewInflate = getLayoutInflater().inflate(R$layout.layout_expression_pre_mid, (ViewGroup) null);
        }
        ImageView imageView = (ImageView) viewInflate.findViewById(R$id.f71521iv);
        TextView textView = (TextView) viewInflate.findViewById(R$id.f71522tv);
        if (this.previewWebp) {
            Glide.with(imageView.getContext()).asDrawable().load(new File(item.getOriginPath())).transition(DrawableTransitionOptions.withCrossFade()).into(imageView);
        } else {
            Intrinsics.checkNotNull(imageView);
            ImageViewExtensionsKt.load(imageView, new File(item.getCoverPath()), (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
        }
        textView.setText(item.getName());
        PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -2);
        this.popupWindow = popupWindow;
        popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        PopupWindow popupWindow2 = this.popupWindow;
        if (popupWindow2 != null) {
            popupWindow2.setOutsideTouchable(true);
        }
        PopupWindow popupWindow3 = this.popupWindow;
        if (popupWindow3 != null) {
            popupWindow3.setClippingEnabled(false);
        }
        PopupWindow popupWindow4 = this.popupWindow;
        if (popupWindow4 != null) {
            popupWindow4.showAtLocation(view, 0, dimens, i);
        }
        return true;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(@Nullable View v, @Nullable MotionEvent event) {
        PopupWindow popupWindow;
        if (((event == null || event.getAction() != 1) && (event == null || event.getAction() != 3)) || (popupWindow = this.popupWindow) == null || !popupWindow.isShowing()) {
            return false;
        }
        PopupWindow popupWindow2 = this.popupWindow;
        if (popupWindow2 != null) {
            popupWindow2.dismiss();
        }
        return true;
    }
}
