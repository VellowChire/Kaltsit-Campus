package com.tmall.campus.bill.dialog;

import android.content.Context;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.bill.R$id;
import com.tmall.campus.bill.R$layout;
import com.tmall.campus.bill.R$string;
import com.tmall.campus.bill.bean.BillItem;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import com.tmall.campus.p1499ui.base.BaseBottomDialog;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt___StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BillDetailDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \"2\u00020\u0001:\u0002#\"B\u0007¢\u0006\u0004\b!\u0010\nJ\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR0\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\b\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R0\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\b\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016R&\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u00100\u001aj\b\u0012\u0004\u0012\u00020\u0010`\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001f\u001a\u00060\u001eR\u00020\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006$"}, m86443d2 = {"Lcom/tmall/campus/bill/dialog/BillDetailDialog;", "Lcom/tmall/campus/ui/base/BaseBottomDialog;", "", "getDialogLayoutId", "()I", "", "canCancelableInSide", "()Z", "", WeexContainerFragment.KEY_INIT_DATA, "()V", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;)V", "Lkotlin/Function1;", "Lcom/tmall/campus/bill/bean/BillItem;", "onEditListener", "Lkotlin/jvm/functions/Function1;", "getOnEditListener", "()Lkotlin/jvm/functions/Function1;", "setOnEditListener", "(Lkotlin/jvm/functions/Function1;)V", "onDeleteListener", "getOnDeleteListener", "setOnDeleteListener", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "billItems", "Ljava/util/ArrayList;", "Lcom/tmall/campus/bill/dialog/BillDetailDialog$BillDetailAdapter;", "adapter", "Lcom/tmall/campus/bill/dialog/BillDetailDialog$BillDetailAdapter;", "<init>", "Companion", "BillDetailAdapter", "biz_bill_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class BillDetailDialog extends BaseBottomDialog {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public BillDetailAdapter adapter;

    @NotNull
    public ArrayList<BillItem> billItems = new ArrayList<>();

    @Nullable
    public Function1<? super BillItem, Unit> onDeleteListener;

    @Nullable
    public Function1<? super BillItem, Unit> onEditListener;

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public boolean canCancelableInSide() {
        return false;
    }

    @Nullable
    public final Function1<BillItem, Unit> getOnEditListener() {
        return this.onEditListener;
    }

    public final void setOnEditListener(@Nullable Function1<? super BillItem, Unit> function1) {
        this.onEditListener = function1;
    }

    @Nullable
    public final Function1<BillItem, Unit> getOnDeleteListener() {
        return this.onDeleteListener;
    }

    public final void setOnDeleteListener(@Nullable Function1<? super BillItem, Unit> function1) {
        this.onDeleteListener = function1;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public int getDialogLayoutId() {
        return R$layout.dialog_bill_detail;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public void initData() {
        Bundle arguments = getArguments();
        ArrayList<BillItem> parcelableArrayList = arguments != null ? arguments.getParcelableArrayList("arg_bill_items") : null;
        if (parcelableArrayList == null) {
            parcelableArrayList = new ArrayList<>();
        }
        this.billItems = parcelableArrayList;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public void initView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        final float dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.dp_16);
        view.setOutlineProvider(new ViewOutlineProvider() { // from class: com.tmall.campus.bill.dialog.BillDetailDialog.initView.1
            @Override // android.view.ViewOutlineProvider
            public void getOutline(@NotNull View v, @NotNull Outline outline) {
                Intrinsics.checkNotNullParameter(v, "v");
                Intrinsics.checkNotNullParameter(outline, "outline");
                int width = v.getWidth();
                int height = v.getHeight();
                float f = dimensionPixelSize;
                outline.setRoundRect(0, 0, width, height + ((int) f), f);
            }
        });
        view.setClipToOutline(true);
        View viewFindViewById = view.findViewById(R$id.iv_close);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        ViewExtensionsKt.setOnThrottleClickListener(viewFindViewById, new Function0<Unit>() { // from class: com.tmall.campus.bill.dialog.BillDetailDialog.initView.2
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
                BillDetailDialog.this.dismiss();
            }
        });
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R$id.rv_bill_items);
        this.adapter = new BillDetailAdapter();
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        BillDetailAdapter billDetailAdapter = this.adapter;
        BillDetailAdapter billDetailAdapter2 = null;
        if (billDetailAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            billDetailAdapter = null;
        }
        recyclerView.setAdapter(billDetailAdapter);
        BillDetailAdapter billDetailAdapter3 = this.adapter;
        if (billDetailAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            billDetailAdapter2 = billDetailAdapter3;
        }
        billDetailAdapter2.submitList(CollectionsKt___CollectionsKt.toList(this.billItems));
    }

    /* JADX INFO: compiled from: BillDetailDialog.kt */
    @Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\"\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0014J \u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\tH\u0014¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/bill/dialog/BillDetailDialog$BillDetailAdapter;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "Lcom/tmall/campus/bill/bean/BillItem;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "(Lcom/tmall/campus/bill/dialog/BillDetailDialog;)V", "onBindViewHolder", "", "holder", "position", "", "item", "onCreateViewHolder", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", "viewType", "biz_bill_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nBillDetailDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BillDetailDialog.kt\ncom/tmall/campus/bill/dialog/BillDetailDialog$BillDetailAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,128:1\n1#2:129\n*E\n"})
    public final class BillDetailAdapter extends BaseQuickAdapter<BillItem, RecyclerView.ViewHolder> {
        public BillDetailAdapter() {
            super(null, 1, null);
        }

        @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
        @NotNull
        public RecyclerView.ViewHolder onCreateViewHolder(@NotNull Context context, @NotNull ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(parent, "parent");
            final View viewInflate = LayoutInflater.from(context).inflate(R$layout.item_bill_result, parent, false);
            return new RecyclerView.ViewHolder(viewInflate) { // from class: com.tmall.campus.bill.dialog.BillDetailDialog$BillDetailAdapter$onCreateViewHolder$1
            };
        }

        @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
        public void onBindViewHolder(@NotNull final RecyclerView.ViewHolder holder, int position, @Nullable BillItem item) {
            View view;
            View view2;
            TextView textView;
            String strTake;
            Intrinsics.checkNotNullParameter(holder, "holder");
            if (item == null) {
                return;
            }
            ImageView imageView = (ImageView) holder.itemView.findViewById(R$id.iv_category_icon);
            TextView textView2 = (TextView) holder.itemView.findViewById(R$id.tv_category_name);
            TextView textView3 = (TextView) holder.itemView.findViewById(R$id.tv_note);
            TextView textView4 = (TextView) holder.itemView.findViewById(R$id.tv_amount);
            TextView textView5 = (TextView) holder.itemView.findViewById(R$id.tv_date);
            View viewFindViewById = holder.itemView.findViewById(R$id.tv_edit);
            View viewFindViewById2 = holder.itemView.findViewById(R$id.iv_delete);
            String categoryIcon = item.getCategoryIcon();
            if (categoryIcon != null) {
                Intrinsics.checkNotNull(imageView);
                view = viewFindViewById2;
                view2 = viewFindViewById;
                textView = textView5;
                ImageViewExtensionsKt.load(imageView, categoryIcon, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            } else {
                view = viewFindViewById2;
                view2 = viewFindViewById;
                textView = textView5;
            }
            String categoryName = item.getCategoryName();
            if (categoryName == null) {
                categoryName = "";
            }
            textView2.setText(categoryName);
            String remark = item.getRemark();
            if (remark == null) {
                remark = "";
            }
            textView3.setText(remark);
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            Object[] objArr = new Object[1];
            Double amount = item.getAmount();
            objArr[0] = Double.valueOf(amount != null ? amount.doubleValue() : 0.0d);
            String str = String.format("%.2f", Arrays.copyOf(objArr, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            if (item.isExpense()) {
                textView4.setText(BillDetailDialog.this.getString(R$string.bill_amount_format, str));
                textView4.setTextColor(-55230);
            } else {
                textView4.setText(BillDetailDialog.this.getString(R$string.bill_income_amount_format, str));
                textView4.setTextColor(-11751600);
            }
            String billTime = item.getBillTime();
            String strReplace$default = (billTime == null || (strTake = StringsKt___StringsKt.take(billTime, 10)) == null) ? null : StringsKt__StringsJVMKt.replace$default(strTake, "-", ".", false, 4, (Object) null);
            textView.setText(strReplace$default != null ? strReplace$default : "");
            Intrinsics.checkNotNull(view);
            final BillDetailDialog billDetailDialog = BillDetailDialog.this;
            ViewExtensionsKt.setOnThrottleClickListener(view, new Function0<Unit>() { // from class: com.tmall.campus.bill.dialog.BillDetailDialog$BillDetailAdapter$onBindViewHolder$2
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
                    BillItem billItem;
                    Function1<BillItem, Unit> onDeleteListener;
                    int bindingAdapterPosition = holder.getBindingAdapterPosition();
                    if (bindingAdapterPosition == -1 || (billItem = (BillItem) CollectionsKt___CollectionsKt.getOrNull(this.getItems(), bindingAdapterPosition)) == null || (onDeleteListener = billDetailDialog.getOnDeleteListener()) == null) {
                        return;
                    }
                    onDeleteListener.invoke(billItem);
                }
            });
            Intrinsics.checkNotNull(view2);
            final BillDetailDialog billDetailDialog2 = BillDetailDialog.this;
            ViewExtensionsKt.setOnThrottleClickListener(view2, new Function0<Unit>() { // from class: com.tmall.campus.bill.dialog.BillDetailDialog$BillDetailAdapter$onBindViewHolder$3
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
                    BillItem billItem;
                    Function1<BillItem, Unit> onEditListener;
                    int bindingAdapterPosition = holder.getBindingAdapterPosition();
                    if (bindingAdapterPosition == -1 || (billItem = (BillItem) CollectionsKt___CollectionsKt.getOrNull(this.getItems(), bindingAdapterPosition)) == null || (onEditListener = billDetailDialog2.getOnEditListener()) == null) {
                        return;
                    }
                    onEditListener.invoke(billItem);
                }
            });
        }
    }

    /* JADX INFO: compiled from: BillDetailDialog.kt */
    @Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/bill/dialog/BillDetailDialog$Companion;", "", "()V", "ARG_BILL_ITEMS", "", "newInstance", "Lcom/tmall/campus/bill/dialog/BillDetailDialog;", "item", "Lcom/tmall/campus/bill/bean/BillItem;", "biz_bill_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final BillDetailDialog newInstance(@NotNull BillItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            BillDetailDialog billDetailDialog = new BillDetailDialog();
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("arg_bill_items", CollectionsKt__CollectionsKt.arrayListOf(item));
            billDetailDialog.setArguments(bundle);
            return billDetailDialog;
        }
    }
}
