package com.smartdigimkt.sdk.basead.p1406ui.animplayerview.scale;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.smartdigimkt.p1415u1.InterfaceC19013m;
import com.smartdigimkt.p1427w1.RunnableC19167a;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.basead.p1406ui.WrapRoundImageView;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class AlbumScaleAnimatorView extends FrameLayout implements InterfaceC19013m {

    /* JADX INFO: renamed from: a */
    public List f69573a;

    /* JADX INFO: renamed from: b */
    public AlbumScaleMainView f69574b;

    /* JADX INFO: renamed from: c */
    public AlbumScaleItemView01 f69575c;

    /* JADX INFO: renamed from: d */
    public AlbumScaleItemView02 f69576d;

    /* JADX INFO: renamed from: e */
    public AlbumScaleItemView03 f69577e;

    /* JADX INFO: renamed from: f */
    public boolean f69578f;

    public AlbumScaleAnimatorView(Context context) {
        this(context, null);
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19013m
    public void addMainView(Bitmap bitmap, WrapRoundImageView... wrapRoundImageViewArr) {
        if (bitmap == null) {
            return;
        }
        AlbumScaleMainView albumScaleMainView = new AlbumScaleMainView(getContext());
        this.f69574b = albumScaleMainView;
        boolean zM78340f = AbstractC19247k.m78340f(getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(AbstractC19247k.m78321a(getContext(), zM78340f ? 90 : 42), AbstractC19247k.m78321a(getContext(), zM78340f ? 42 : 90));
        layoutParams.gravity = 17;
        albumScaleMainView.setLayoutParams(layoutParams);
        addView(this.f69574b);
        this.f69574b.initView(bitmap, true);
        ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        AlbumScaleItemView03 albumScaleItemView03 = new AlbumScaleItemView03(getContext());
        albumScaleItemView03.setBitmapResources(this.f69573a);
        albumScaleItemView03.setOrientation(AbstractC19247k.m78340f(getContext()));
        addView(albumScaleItemView03, layoutParams2);
        this.f69577e = albumScaleItemView03;
        ViewGroup.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
        AlbumScaleItemView02 albumScaleItemView02 = new AlbumScaleItemView02(getContext());
        albumScaleItemView02.setOrientation(AbstractC19247k.m78340f(getContext()));
        albumScaleItemView02.setBitmapResources(this.f69573a);
        addView(albumScaleItemView02, layoutParams3);
        this.f69576d = albumScaleItemView02;
        ViewGroup.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, -1);
        AlbumScaleItemView01 albumScaleItemView01 = new AlbumScaleItemView01(getContext());
        albumScaleItemView01.setBitmapResources(this.f69573a);
        albumScaleItemView01.setOrientation(AbstractC19247k.m78340f(getContext()));
        addView(albumScaleItemView01, layoutParams4);
        this.f69575c = albumScaleItemView01;
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19012l
    public void pause() {
        AlbumScaleMainView albumScaleMainView = this.f69574b;
        if (albumScaleMainView != null) {
            albumScaleMainView.pause();
        }
        AlbumScaleItemView01 albumScaleItemView01 = this.f69575c;
        if (albumScaleItemView01 != null) {
            albumScaleItemView01.pause();
        }
        AlbumScaleItemView02 albumScaleItemView02 = this.f69576d;
        if (albumScaleItemView02 != null) {
            albumScaleItemView02.pause();
        }
        AlbumScaleItemView03 albumScaleItemView03 = this.f69577e;
        if (albumScaleItemView03 != null) {
            albumScaleItemView03.pause();
        }
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19013m
    public void release() {
        List<Bitmap> list = this.f69573a;
        if (list != null) {
            for (Bitmap bitmap : list) {
                if (!bitmap.isRecycled()) {
                    bitmap.recycle();
                }
            }
            this.f69573a.clear();
        }
        AlbumScaleMainView albumScaleMainView = this.f69574b;
        if (albumScaleMainView != null) {
            albumScaleMainView.release();
        }
        AlbumScaleItemView01 albumScaleItemView01 = this.f69575c;
        if (albumScaleItemView01 != null) {
            albumScaleItemView01.release();
        }
        AlbumScaleItemView02 albumScaleItemView02 = this.f69576d;
        if (albumScaleItemView02 != null) {
            albumScaleItemView02.release();
        }
        AlbumScaleItemView03 albumScaleItemView03 = this.f69577e;
        if (albumScaleItemView03 != null) {
            albumScaleItemView03.release();
        }
        removeAllViews();
    }

    public void resume() {
        AlbumScaleMainView albumScaleMainView = this.f69574b;
        if (albumScaleMainView != null) {
            albumScaleMainView.resume();
        }
        AlbumScaleItemView01 albumScaleItemView01 = this.f69575c;
        if (albumScaleItemView01 != null) {
            albumScaleItemView01.resume();
        }
        AlbumScaleItemView02 albumScaleItemView02 = this.f69576d;
        if (albumScaleItemView02 != null) {
            albumScaleItemView02.resume();
        }
        AlbumScaleItemView03 albumScaleItemView03 = this.f69577e;
        if (albumScaleItemView03 != null) {
            albumScaleItemView03.resume();
        }
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19012l
    public void setBitmapResources(List<Bitmap> list) {
        this.f69573a = list;
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19012l
    public void start() {
        if (this.f69574b == null || this.f69575c == null || this.f69576d == null || this.f69577e == null) {
            return;
        }
        if (this.f69578f) {
            resume();
        } else {
            post(new RunnableC19167a(this));
        }
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19012l
    public void stop() {
        AlbumScaleMainView albumScaleMainView = this.f69574b;
        if (albumScaleMainView != null) {
            albumScaleMainView.stop();
        }
        AlbumScaleItemView01 albumScaleItemView01 = this.f69575c;
        if (albumScaleItemView01 != null) {
            albumScaleItemView01.stop();
        }
        AlbumScaleItemView02 albumScaleItemView02 = this.f69576d;
        if (albumScaleItemView02 != null) {
            albumScaleItemView02.stop();
        }
        AlbumScaleItemView03 albumScaleItemView03 = this.f69577e;
        if (albumScaleItemView03 != null) {
            albumScaleItemView03.stop();
        }
        this.f69578f = false;
    }

    public AlbumScaleAnimatorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AlbumScaleAnimatorView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f69578f = false;
    }
}
