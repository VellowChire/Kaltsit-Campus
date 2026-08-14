package com.tmall.campus.members.paymethod;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.wireless.security.sdk.securesignature.SecureSignatureDefine;
import com.tmall.campus.members.R$id;
import com.tmall.campus.members.R$layout;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PayMethodDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 -2\u00020\u00012\u00020\u0002:\u0001-B\u0007¢\u0006\u0004\b,\u0010\u0018J+\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u00020\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001a\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010 \u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010\"\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R0\u0010&\u001a\u0010\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\r\u0018\u00010$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+¨\u0006."}, m86443d2 = {"Lcom/tmall/campus/members/paymethod/PayMethodDialog;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "Landroid/view/View$OnClickListener;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/tmall/campus/members/paymethod/OnPayMethodChangeListener;", "listener", "setOnPayMethodChangeListener", "(Lcom/tmall/campus/members/paymethod/OnPayMethodChangeListener;)V", "v", AtomString.ATOM_EXT_onClick, "(Landroid/view/View;)V", "createPayItems", "()V", "Landroidx/recyclerview/widget/RecyclerView;", "payMethodRv", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/widget/TextView;", "cancelBtn", "Landroid/widget/TextView;", "Lcom/tmall/campus/members/paymethod/PayMethodAdapter;", "payMethodAdapter", "Lcom/tmall/campus/members/paymethod/PayMethodAdapter;", "onPayMethodChangeListener", "Lcom/tmall/campus/members/paymethod/OnPayMethodChangeListener;", "Lkotlin/Function1;", "Lcom/tmall/campus/members/paymethod/PayMethodInfo;", "emptyGuideClickListener", "Lkotlin/jvm/functions/Function1;", "getEmptyGuideClickListener", "()Lkotlin/jvm/functions/Function1;", "setEmptyGuideClickListener", "(Lkotlin/jvm/functions/Function1;)V", "<init>", "Companion", "biz_members_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class PayMethodDialog extends BottomSheetDialogFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public TextView cancelBtn;

    @Nullable
    public Function1<? super PayMethodInfo, Unit> emptyGuideClickListener;

    @Nullable
    public OnPayMethodChangeListener onPayMethodChangeListener;
    public PayMethodAdapter payMethodAdapter;
    public RecyclerView payMethodRv;

    public final void setEmptyGuideClickListener(@Nullable Function1<? super PayMethodInfo, Unit> function1) {
        this.emptyGuideClickListener = function1;
    }

    /* JADX INFO: compiled from: PayMethodDialog.kt */
    @Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/members/paymethod/PayMethodDialog$Companion;", "", "()V", SecureSignatureDefine.SG_KEY_SIGN_DATA, "", AtomString.ATOM_EXT_create, "Lcom/tmall/campus/members/paymethod/PayMethodDialog;", "data", "Lcom/tmall/campus/members/paymethod/PayMethodListInfo;", "biz_members_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final PayMethodDialog create(@NotNull PayMethodListInfo data) {
            Intrinsics.checkNotNullParameter(data, "data");
            PayMethodDialog payMethodDialog = new PayMethodDialog();
            Bundle bundle = new Bundle();
            bundle.putParcelable("data", data);
            payMethodDialog.setArguments(bundle);
            return payMethodDialog;
        }
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R$layout.dialog_pay_method, container, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        View viewFindViewById = view.findViewById(R$id.pay_method_rv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.payMethodRv = (RecyclerView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R$id.cancel_btn);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        this.cancelBtn = textView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cancelBtn");
            textView = null;
        }
        textView.setOnClickListener(this);
        setCancelable(false);
        createPayItems();
    }

    public final void createPayItems() {
        RecyclerView recyclerView = this.payMethodRv;
        PayMethodAdapter payMethodAdapter = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("payMethodRv");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()) { // from class: com.tmall.campus.members.paymethod.PayMethodDialog.createPayItems.1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return false;
            }
        });
        DividerItemDecoration dividerItemDecoration = new DividerItemDecoration(getContext(), 1);
        dividerItemDecoration.setDrawable(new ColorDrawable(Color.parseColor("#0D000000")));
        RecyclerView recyclerView2 = this.payMethodRv;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("payMethodRv");
            recyclerView2 = null;
        }
        recyclerView2.addItemDecoration(dividerItemDecoration);
        this.payMethodAdapter = new PayMethodAdapter();
        RecyclerView recyclerView3 = this.payMethodRv;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("payMethodRv");
            recyclerView3 = null;
        }
        PayMethodAdapter payMethodAdapter2 = this.payMethodAdapter;
        if (payMethodAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("payMethodAdapter");
            payMethodAdapter2 = null;
        }
        recyclerView3.setAdapter(payMethodAdapter2);
        Bundle arguments = getArguments();
        PayMethodListInfo payMethodListInfo = arguments != null ? (PayMethodListInfo) arguments.getParcelable("data") : null;
        List<PayMethodInfo> list = payMethodListInfo != null ? payMethodListInfo.getList() : null;
        if (list != null && (!list.isEmpty())) {
            PayMethodAdapter payMethodAdapter3 = this.payMethodAdapter;
            if (payMethodAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("payMethodAdapter");
                payMethodAdapter3 = null;
            }
            payMethodAdapter3.setData(list);
            PayMethodAdapter payMethodAdapter4 = this.payMethodAdapter;
            if (payMethodAdapter4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("payMethodAdapter");
                payMethodAdapter4 = null;
            }
            payMethodAdapter4.setOnCheckChangeListener(this.onPayMethodChangeListener);
            PayMethodAdapter payMethodAdapter5 = this.payMethodAdapter;
            if (payMethodAdapter5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("payMethodAdapter");
            } else {
                payMethodAdapter = payMethodAdapter5;
            }
            payMethodAdapter.setEmptyGuideClickListener(this.emptyGuideClickListener);
            return;
        }
        dismiss();
    }

    public final void setOnPayMethodChangeListener(@NotNull OnPayMethodChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onPayMethodChangeListener = listener;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View v) {
        TextView textView = this.cancelBtn;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cancelBtn");
            textView = null;
        }
        if (Intrinsics.areEqual(v, textView)) {
            dismiss();
        }
    }
}
