package com.tmall.campus.scancode.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tmall.campus.scancode.CompatibleConfig;
import com.tmall.campus.scancode.R$id;
import com.tmall.campus.scancode.R$layout;

/* JADX INFO: loaded from: classes7.dex */
public class TorchView extends LinearLayout implements View.OnClickListener {
    public CompatibleConfig compatibleConfig;
    public ImageView torchIv;
    public TextView torchTv;

    public interface OnTorchClickListener {
    }

    public void setOnTorchClickListener(OnTorchClickListener onTorchClickListener) {
    }

    public final void switchTorch() {
    }

    public TorchView(Context context) {
        this(context, null);
    }

    public TorchView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOrientation(1);
        setOnClickListener(this);
        setGravity(1);
        init();
    }

    public final void init() {
        this.compatibleConfig = new CompatibleConfig();
        LayoutInflater.from(getContext()).inflate(R$layout.layout_torch, (ViewGroup) this, true);
        this.torchIv = (ImageView) findViewById(R$id.torch_image_view);
        this.torchTv = (TextView) findViewById(R$id.torch_tips_view);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switchTorch();
    }
}
