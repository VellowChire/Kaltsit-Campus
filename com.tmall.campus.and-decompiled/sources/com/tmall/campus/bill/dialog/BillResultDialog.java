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
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt___StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BillResultDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 42\u00020\u0001:\u000254B\u0007¢\u0006\u0004\b3\u0010\u0007J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000f\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0012R6\u0010\u0015\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u0014\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR*\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R6\u0010#\u001a\u0016\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0005\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R*\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010\u001d\u001a\u0004\b*\u0010\u001f\"\u0004\b+\u0010!R&\u0010.\u001a\u0012\u0012\u0004\u0012\u00020\r0,j\b\u0012\u0004\u0012\u00020\r`-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u001a\u00101\u001a\u000600R\u00020\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u00102¨\u00066"}, m86443d2 = {"Lcom/tmall/campus/bill/dialog/BillResultDialog;", "Lcom/tmall/campus/ui/base/BaseBottomDialog;", "", "getDialogLayoutId", "()I", "", WeexContainerFragment.KEY_INIT_DATA, "()V", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;)V", "position", "Lcom/tmall/campus/bill/bean/BillItem;", "item", "updateItem", "(ILcom/tmall/campus/bill/bean/BillItem;)V", "removeItem", "(I)V", "Lkotlin/Function1;", "", "onConfirmListener", "Lkotlin/jvm/functions/Function1;", "getOnConfirmListener", "()Lkotlin/jvm/functions/Function1;", "setOnConfirmListener", "(Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function0;", "onCancelListener", "Lkotlin/jvm/functions/Function0;", "getOnCancelListener", "()Lkotlin/jvm/functions/Function0;", "setOnCancelListener", "(Lkotlin/jvm/functions/Function0;)V", "Lkotlin/Function2;", "onEditListener", "Lkotlin/jvm/functions/Function2;", "getOnEditListener", "()Lkotlin/jvm/functions/Function2;", "setOnEditListener", "(Lkotlin/jvm/functions/Function2;)V", "onDeleteListener", "getOnDeleteListener", "setOnDeleteListener", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "billItems", "Ljava/util/ArrayList;", "Lcom/tmall/campus/bill/dialog/BillResultDialog$BillResultAdapter;", "adapter", "Lcom/tmall/campus/bill/dialog/BillResultDialog$BillResultAdapter;", "<init>", "Companion", "BillResultAdapter", "biz_bill_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class BillResultDialog extends BaseBottomDialog {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public BillResultAdapter adapter;

    @NotNull
    public ArrayList<BillItem> billItems = new ArrayList<>();

    @Nullable
    public Function0<Unit> onCancelListener;

    @Nullable
    public Function1<? super List<BillItem>, Unit> onConfirmListener;

    @Nullable
    public Function0<Unit> onDeleteListener;

    @Nullable
    public Function2<? super BillItem, ? super Integer, Unit> onEditListener;

    @Nullable
    public final Function1<List<BillItem>, Unit> getOnConfirmListener() {
        return this.onConfirmListener;
    }

    public final void setOnConfirmListener(@Nullable Function1<? super List<BillItem>, Unit> function1) {
        this.onConfirmListener = function1;
    }

    @Nullable
    public final Function0<Unit> getOnCancelListener() {
        return this.onCancelListener;
    }

    @Nullable
    public final Function2<BillItem, Integer, Unit> getOnEditListener() {
        return this.onEditListener;
    }

    public final void setOnEditListener(@Nullable Function2<? super BillItem, ? super Integer, Unit> function2) {
        this.onEditListener = function2;
    }

    @Nullable
    public final Function0<Unit> getOnDeleteListener() {
        return this.onDeleteListener;
    }

    public final void setOnDeleteListener(@Nullable Function0<Unit> function0) {
        this.onDeleteListener = function0;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public int getDialogLayoutId() {
        return R$layout.dialog_bill_result;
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
        view.setOutlineProvider(new ViewOutlineProvider() { // from class: com.tmall.campus.bill.dialog.BillResultDialog.initView.1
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
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R$id.rv_bill_items);
        TextView textView = (TextView) view.findViewById(R$id.tv_cancel);
        TextView textView2 = (TextView) view.findViewById(R$id.tv_confirm);
        this.adapter = new BillResultAdapter();
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        BillResultAdapter billResultAdapter = this.adapter;
        BillResultAdapter billResultAdapter2 = null;
        if (billResultAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            billResultAdapter = null;
        }
        recyclerView.setAdapter(billResultAdapter);
        BillResultAdapter billResultAdapter3 = this.adapter;
        if (billResultAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            billResultAdapter2 = billResultAdapter3;
        }
        billResultAdapter2.submitList(CollectionsKt___CollectionsKt.toList(this.billItems));
        Intrinsics.checkNotNull(textView);
        ViewExtensionsKt.setOnThrottleClickListener(textView, new Function0<Unit>() { // from class: com.tmall.campus.bill.dialog.BillResultDialog.initView.2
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
                Function0<Unit> onCancelListener = BillResultDialog.this.getOnCancelListener();
                if (onCancelListener != null) {
                    onCancelListener.invoke();
                }
                BillResultDialog.this.dismiss();
            }
        });
        Intrinsics.checkNotNull(textView2);
        ViewExtensionsKt.setOnThrottleClickListener(textView2, new Function0<Unit>() { // from class: com.tmall.campus.bill.dialog.BillResultDialog.initView.3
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
                Function1<List<BillItem>, Unit> onConfirmListener = BillResultDialog.this.getOnConfirmListener();
                if (onConfirmListener != null) {
                    onConfirmListener.invoke(BillResultDialog.this.billItems);
                }
            }
        });
    }

    public final void removeItem(int position) {
        this.billItems.remove(position);
        if (this.billItems.isEmpty()) {
            Function0<Unit> function0 = this.onCancelListener;
            if (function0 != null) {
                function0.invoke();
            }
            dismiss();
            return;
        }
        BillResultAdapter billResultAdapter = this.adapter;
        if (billResultAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            billResultAdapter = null;
        }
        billResultAdapter.submitList(CollectionsKt___CollectionsKt.toList(this.billItems));
    }

    public final void updateItem(int position, @NotNull BillItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (position < 0 || position >= this.billItems.size()) {
            return;
        }
        this.billItems.set(position, item);
        BillResultAdapter billResultAdapter = this.adapter;
        if (billResultAdapter != null) {
            if (billResultAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                billResultAdapter = null;
            }
            billResultAdapter.submitList(CollectionsKt___CollectionsKt.toList(this.billItems));
        }
    }

    /* JADX INFO: compiled from: BillResultDialog.kt */
    @Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\"\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0014J \u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\tH\u0014¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/bill/dialog/BillResultDialog$BillResultAdapter;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "Lcom/tmall/campus/bill/bean/BillItem;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "(Lcom/tmall/campus/bill/dialog/BillResultDialog;)V", "onBindViewHolder", "", "holder", "position", "", "item", "onCreateViewHolder", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", "viewType", "biz_bill_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nBillResultDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BillResultDialog.kt\ncom/tmall/campus/bill/dialog/BillResultDialog$BillResultAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,147:1\n1#2:148\n*E\n"})
    public final class BillResultAdapter extends BaseQuickAdapter<BillItem, RecyclerView.ViewHolder> {
        public BillResultAdapter() {
            super(null, 1, null);
        }

        @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
        @NotNull
        public RecyclerView.ViewHolder onCreateViewHolder(@NotNull Context context, @NotNull ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(parent, "parent");
            final View viewInflate = LayoutInflater.from(context).inflate(R$layout.item_bill_result, parent, false);
            return new RecyclerView.ViewHolder(viewInflate) { // from class: com.tmall.campus.bill.dialog.BillResultDialog$BillResultAdapter$onCreateViewHolder$1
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
                textView4.setText(BillResultDialog.this.getString(R$string.bill_amount_format, str));
                textView4.setTextColor(-55230);
            } else {
                textView4.setText(BillResultDialog.this.getString(R$string.bill_income_amount_format, str));
                textView4.setTextColor(-11751600);
            }
            String billTime = item.getBillTime();
            String strReplace$default = (billTime == null || (strTake = StringsKt___StringsKt.take(billTime, 10)) == null) ? null : StringsKt__StringsJVMKt.replace$default(strTake, "-", ".", false, 4, (Object) null);
            textView.setText(strReplace$default != null ? strReplace$default : "");
            Intrinsics.checkNotNull(view);
            final BillResultDialog billResultDialog = BillResultDialog.this;
            ViewExtensionsKt.setOnThrottleClickListener(view, new Function0<Unit>() { // from class: com.tmall.campus.bill.dialog.BillResultDialog$BillResultAdapter$onBindViewHolder$2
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
                    int bindingAdapterPosition = holder.getBindingAdapterPosition();
                    if (bindingAdapterPosition != -1) {
                        Function0<Unit> onDeleteListener = billResultDialog.getOnDeleteListener();
                        if (onDeleteListener != null) {
                            onDeleteListener.invoke();
                        }
                        billResultDialog.removeItem(bindingAdapterPosition);
                    }
                }
            });
            Intrinsics.checkNotNull(view2);
            final BillResultDialog billResultDialog2 = BillResultDialog.this;
            ViewExtensionsKt.setOnThrottleClickListener(view2, new Function0<Unit>() { // from class: com.tmall.campus.bill.dialog.BillResultDialog$BillResultAdapter$onBindViewHolder$3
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
                    Function2<BillItem, Integer, Unit> onEditListener;
                    int bindingAdapterPosition = holder.getBindingAdapterPosition();
                    if (bindingAdapterPosition == -1 || (billItem = (BillItem) CollectionsKt___CollectionsKt.getOrNull(this.getItems(), bindingAdapterPosition)) == null || (onEditListener = billResultDialog2.getOnEditListener()) == null) {
                        return;
                    }
                    onEditListener.mo86887invoke(billItem, Integer.valueOf(bindingAdapterPosition));
                }
            });
        }
    }

    /* JADX INFO: compiled from: BillResultDialog.kt */
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0005\u001a\u00020\u00062\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/bill/dialog/BillResultDialog$Companion;", "", "()V", "ARG_BILL_ITEMS", "", "newInstance", "Lcom/tmall/campus/bill/dialog/BillResultDialog;", "items", "Ljava/util/ArrayList;", "Lcom/tmall/campus/bill/bean/BillItem;", "Lkotlin/collections/ArrayList;", "biz_bill_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final BillResultDialog newInstance(@NotNull ArrayList<BillItem> items) {
            Intrinsics.checkNotNullParameter(items, "items");
            BillResultDialog billResultDialog = new BillResultDialog();
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("arg_bill_items", items);
            billResultDialog.setArguments(bundle);
            return billResultDialog;
        }
    }
}
