package com.byazt.p716vd;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.eyk.C7723a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p716vd.InterfaceC10317a;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_LBSRISK_INVALID_BINARY_FORMAT, 2223})
public class SSRenderTextureView extends TextureView implements TextureView.SurfaceTextureListener, InterfaceC10317a {

    /* JADX INFO: renamed from: a */
    public InterfaceC10317a.vf f46891a;

    /* JADX INFO: renamed from: vf */
    public InterfaceC10318vf f46892vf;

    public SurfaceHolder getHolder() {
        return null;
    }

    @Override // com.byazt.p716vd.InterfaceC10317a
    public View getView() {
        return this;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public SSRenderTextureView(Context context) {
        this(context, null);
    }

    public SSRenderTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.byazt.p716vd.InterfaceC10317a
    /* JADX INFO: renamed from: vf */
    public void mo44079vf(InterfaceC10318vf interfaceC10318vf) {
        this.f46892vf = interfaceC10318vf;
        setSurfaceTextureListener(this);
    }

    @Override // com.byazt.p716vd.InterfaceC10317a
    /* JADX INFO: renamed from: vf */
    public void mo44078vf(int i, int i2) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = i2;
        layoutParams.width = i;
        setLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        try {
            super.onDetachedFromWindow();
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            if (C7723a.m33723a()) {
                C7723a.m33732vf("CSJ_VIDEO_TextureView", "rethrow exception for debug & local_test, (TextureView)", th);
            }
        }
    }

    @Override // android.view.TextureView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.TextureView, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        C7723a.m33731vf("CSJ_VIDEO_TextureView", "onSurfaceTextureAvailable: ");
        InterfaceC10318vf interfaceC10318vf = this.f46892vf;
        if (interfaceC10318vf != null) {
            interfaceC10318vf.mo50396vf(surfaceTexture, i, i2);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        C7723a.m33731vf("CSJ_VIDEO_TextureView", "onSurfaceTextureSizeChanged: ");
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        C7723a.m33731vf("CSJ_VIDEO_TextureView", "onSurfaceTextureDestroyed: ");
        InterfaceC10318vf interfaceC10318vf = this.f46892vf;
        if (interfaceC10318vf != null) {
            return interfaceC10318vf.mo50397vf(surfaceTexture);
        }
        return false;
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
    }

    public void setWindowVisibilityChangedListener(InterfaceC10317a.vf vfVar) {
        this.f46891a = vfVar;
    }
}
