package com.alibaba.android.widget;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.android.R$layout;
import com.alibaba.android.ultron.vfw.core.ViewEngine;
import com.alibaba.android.ultron.vfw.viewholder.AbsViewHolder;
import com.alibaba.android.ultron.vfw.viewholder.IViewHolderCreator;
import com.taobao.android.ultron.common.model.IDMComponent;

/* JADX INFO: loaded from: classes2.dex */
public class CashierBundleLineViewHolder extends AbsViewHolder {
    public static final IViewHolderCreator CREATOR = new IViewHolderCreator() { // from class: com.alibaba.android.widget.CashierBundleLineViewHolder.1
        @Override // com.alibaba.android.ultron.vfw.viewholder.IViewHolderCreator
        public AbsViewHolder create(ViewEngine viewEngine) {
            return new CashierBundleLineViewHolder(viewEngine);
        }
    };

    @Override // com.alibaba.android.ultron.vfw.viewholder.AbsViewHolder
    public void onBindData(@NonNull IDMComponent iDMComponent) {
    }

    public CashierBundleLineViewHolder(ViewEngine viewEngine) {
        super(viewEngine);
    }

    @Override // com.alibaba.android.ultron.vfw.viewholder.AbsViewHolder
    public View onCreateView(@Nullable ViewGroup viewGroup) {
        return LayoutInflater.from(this.mEngine.getContext()).inflate(R$layout.cashier_bundle_line_layout, viewGroup, false);
    }
}
