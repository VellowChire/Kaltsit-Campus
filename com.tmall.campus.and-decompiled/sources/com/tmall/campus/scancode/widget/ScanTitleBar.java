package com.tmall.campus.scancode.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.tmall.campus.scancode.R$id;
import com.tmall.campus.scancode.R$layout;

/* JADX INFO: loaded from: classes7.dex */
public class ScanTitleBar extends RelativeLayout implements View.OnClickListener {
    public ImageView mAlbumBtn;
    public ImageView mBack;
    public OnScanTitleBarClickListener mOnScanTitleBarClickListener;

    public interface OnScanTitleBarClickListener {
        void onAlbumClicked();

        void onBackClick();
    }

    public ScanTitleBar(Context context) {
        this(context, null);
    }

    public ScanTitleBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    public final void init() {
        LayoutInflater.from(getContext()).inflate(R$layout.title_bar_scan, (ViewGroup) this, true);
        ImageView imageView = (ImageView) findViewById(R$id.btn_album);
        this.mAlbumBtn = imageView;
        imageView.setOnClickListener(this);
        ImageView imageView2 = (ImageView) findViewById(R$id.scan_back);
        this.mBack = imageView2;
        imageView2.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        OnScanTitleBarClickListener onScanTitleBarClickListener;
        if (view.getId() == R$id.btn_album) {
            OnScanTitleBarClickListener onScanTitleBarClickListener2 = this.mOnScanTitleBarClickListener;
            if (onScanTitleBarClickListener2 != null) {
                onScanTitleBarClickListener2.onAlbumClicked();
                return;
            }
            return;
        }
        if (view.getId() != R$id.scan_back || (onScanTitleBarClickListener = this.mOnScanTitleBarClickListener) == null) {
            return;
        }
        onScanTitleBarClickListener.onBackClick();
    }

    public void setOnScanTitleBarClickListener(OnScanTitleBarClickListener onScanTitleBarClickListener) {
        this.mOnScanTitleBarClickListener = onScanTitleBarClickListener;
    }
}
