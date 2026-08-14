package com.kwad.components.core.video;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.kwad.components.core.C13568a;
import com.kwad.components.core.page.widget.C13895b;
import com.kwad.components.core.video.VideoAdapters;
import com.kwad.components.core.widget.C14212h;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.helper.C15139h;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.PhotoInfo;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.widget.KSFrameLayout;

/* JADX INFO: loaded from: classes5.dex */
public class DetailVideoView extends KSFrameLayout implements View.OnClickListener {
    public C13895b amY;
    private C14001b amZ;
    private SurfaceTexture ana;
    private TextView anb;
    public Surface anc;
    private InterfaceC13989a and;
    private PhotoInfo.VideoInfo ane;
    private boolean anf;
    private final RectF ang;
    private int anh;
    private int ani;
    private long anj;

    @NonNull
    private final C14003d ank;
    private Matrix mMatrix;

    /* JADX INFO: renamed from: com.kwad.components.core.video.DetailVideoView$a */
    public interface InterfaceC13989a {
        void onClickRootView();

        void onClickVideoView();
    }

    public DetailVideoView(Context context) {
        super(context);
        this.anf = false;
        this.ang = new RectF();
        this.anh = 0;
        this.ani = 0;
        this.anj = 0L;
        this.ank = new C14003d();
        m64775B(context);
    }

    public DetailVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.anf = false;
        this.ang = new RectF();
        this.anh = 0;
        this.ani = 0;
        this.anj = 0L;
        this.ank = new C14003d();
        m64775B(context);
    }

    /* JADX INFO: renamed from: B */
    private void m64775B(Context context) {
        this.mMatrix = new Matrix();
        this.amY = new C13895b(context);
        addView(this.amY, 0, new FrameLayout.LayoutParams(-1, -1, 17));
        m64783xu();
    }

    public void setIsAlphaVideoView(boolean z) {
        C13895b c13895b;
        this.anf = z;
        if (!z || (c13895b = this.amY) == null) {
            return;
        }
        c13895b.setOpaque(false);
    }

    /* JADX INFO: renamed from: xu */
    private void m64783xu() {
        C13895b c13895b;
        if (this.anf && (c13895b = this.amY) != null) {
            c13895b.setOpaque(false);
        }
        this.amY.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: com.kwad.components.core.video.DetailVideoView.1
            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
                if (DetailVideoView.this.ana == surfaceTexture) {
                    return;
                }
                DetailVideoView.this.ana = surfaceTexture;
                DetailVideoView.this.m64784xv();
                DetailVideoView.this.anc = new Surface(surfaceTexture);
                if (DetailVideoView.this.amZ != null) {
                    DetailVideoView.this.amZ.setSurface(DetailVideoView.this.anc);
                }
                try {
                    if (DetailVideoView.this.amZ == null || DetailVideoView.this.amZ.isPlaying()) {
                        return;
                    }
                    DetailVideoView.this.amZ.seekTo(DetailVideoView.this.anj);
                } catch (Throwable th) {
                    C14994c.printStackTrace(th);
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                try {
                    if (DetailVideoView.this.amZ == null) {
                        return false;
                    }
                    DetailVideoView detailVideoView = DetailVideoView.this;
                    detailVideoView.anj = detailVideoView.amZ.getCurrentPosition();
                    return false;
                } catch (Throwable th) {
                    C14994c.printStackTrace(th);
                    return false;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: xv */
    public void m64784xv() {
        Surface surface = this.anc;
        if (surface != null) {
            try {
                surface.release();
            } catch (Throwable th) {
                C14994c.printStackTrace(th);
            }
            this.anc = null;
        }
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m64784xv();
        SurfaceTexture surfaceTexture = this.ana;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            this.ana = null;
        }
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int i5;
        super.onSizeChanged(i, i2, i3, i4);
        int i6 = this.anh;
        if (i6 <= 0 || (i5 = this.ani) <= 0) {
            return;
        }
        adaptVideoSize(i6, i5);
    }

    public void setMediaPlayer(C14001b c14001b) {
        this.amZ = c14001b;
        Surface surface = this.anc;
        if (surface == null || c14001b == null) {
            return;
        }
        c14001b.setSurface(surface);
    }

    public final void adaptVideoSize(int i, int i2) {
        InterfaceC14002c c13993c;
        if (this.amY == null) {
            C14994c.m68256w("DetailVideoView", "adaptVideoSize mTextureView is null");
            return;
        }
        this.ani = i2;
        this.anh = i;
        if (this.ank.m64875xw()) {
            int iM64876xx = this.ank.m64876xx();
            if (iM64876xx == 1) {
                c13993c = new VideoAdapters.C13993c();
            } else {
                c13993c = iM64876xx != 2 ? null : new VideoAdapters.C13992b();
            }
            if (c13993c != null) {
                C13895b c13895b = this.amY;
                c13993c.mo64790a(c13895b, (View) c13895b.getParent(), i, i2);
                return;
            }
            return;
        }
        if (this.ank.m64874xC()) {
            C14445a.m66631K(this.amY);
            return;
        }
        if (this.ank.m64877xy()) {
            C14445a.m66652e(this.amY, i, i2);
            return;
        }
        if (this.ank.m64872xA()) {
            C14445a.m66655f(this.amY, i, i2);
            return;
        }
        if (this.ank.m64878xz()) {
            C14445a.m66651d(this.amY, i, i2);
            return;
        }
        if (this.ank.m64873xB()) {
            m64778a(this.amY, i, i2);
            return;
        }
        View view = (View) this.amY.getParent();
        if (view == null) {
            return;
        }
        int width = view.getWidth();
        int height = view.getHeight();
        if (width == 0 || height == 0) {
            return;
        }
        PhotoInfo.VideoInfo videoInfo = this.ane;
        if (videoInfo != null && C15139h.m69206a(this.mMatrix, width, height, videoInfo)) {
            ViewGroup.LayoutParams layoutParams = this.amY.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -1;
            this.amY.setTransform(this.mMatrix);
            this.amY.setLayoutParams(layoutParams);
        } else {
            ViewGroup.LayoutParams layoutParams2 = this.amY.getLayoutParams();
            layoutParams2.width = width;
            layoutParams2.height = (int) ((i2 / (i * 1.0f)) * width);
            this.mMatrix.reset();
            this.amY.setTransform(this.mMatrix);
            this.amY.setLayoutParams(layoutParams2);
        }
        this.ang.set(this.amY.getLeft(), this.amY.getTop(), this.amY.getRight(), this.amY.getBottom());
    }

    /* JADX INFO: renamed from: a */
    private void m64778a(View view, long j, long j2) {
        View view2;
        if (view == null || j == 0 || j2 == 0 || (view2 = (View) view.getParent()) == null) {
            return;
        }
        int width = view2.getWidth();
        int height = view2.getHeight();
        if (width == 0 || height == 0) {
            return;
        }
        view.getLayoutParams();
        float f = j / j2;
        float f2 = height * f;
        float f3 = width;
        if (f2 > f3) {
            height = (int) (f3 / f);
        } else {
            width = (int) f2;
        }
        if (width == 0 || height == 0) {
            height = -1;
            width = -1;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = width;
        layoutParams.height = height;
        this.amY.setLayoutParams(layoutParams);
    }

    @Deprecated
    public void setAd(boolean z) {
        this.ank.setAd(z);
    }

    public void setHorizontalVideo(boolean z) {
        this.ank.setHorizontalVideo(z);
    }

    @Deprecated
    public final void fixWidth(boolean z) {
        this.ank.m64870bh(z);
    }

    @Deprecated
    public void setFillXY(boolean z) {
        this.ank.setFillXY(z);
    }

    @Deprecated
    public void setForce(boolean z) {
        this.ank.setForce(z);
    }

    /* JADX INFO: renamed from: g */
    public final void m64787g(boolean z, int i) {
        this.ank.setAd(true);
        this.ank.m64871cb(i);
    }

    public void setVideoInfo(PhotoInfo.VideoInfo videoInfo) {
        this.ane = videoInfo;
    }

    public void setClickListener(InterfaceC13989a interfaceC13989a) {
        this.and = interfaceC13989a;
        setOnClickListener(this);
    }

    public final void updateTextureViewGravity(int i) {
        C13895b c13895b = this.amY;
        if (c13895b == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = c13895b.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams).gravity = i;
            this.amY.requestLayout();
        }
    }

    public int getTextureViewGravity() {
        C13895b c13895b = this.amY;
        if (c13895b == null) {
            return 17;
        }
        ViewGroup.LayoutParams layoutParams = c13895b.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            return ((FrameLayout.LayoutParams) layoutParams).gravity;
        }
        return 17;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.amY) {
            InterfaceC13989a interfaceC13989a = this.and;
            if (interfaceC13989a != null) {
                interfaceC13989a.onClickVideoView();
                return;
            }
            return;
        }
        InterfaceC13989a interfaceC13989a2 = this.and;
        if (interfaceC13989a2 != null) {
            interfaceC13989a2.onClickRootView();
        }
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout
    public void setRadius(float f) {
        C14212h.m65485f(this, f);
    }

    /* JADX INFO: renamed from: a */
    public final ValueAnimator m64785a(AdTemplate adTemplate, int i, final ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        float height = getHeight();
        final float width = height / getWidth();
        final boolean zM68789Z = C15132a.m68789Z(C15136e.m69168eO(adTemplate));
        final ViewGroup.LayoutParams layoutParams = getLayoutParams();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt((int) height, i);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.core.video.DetailVideoView.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (zM68789Z) {
                    int i2 = (int) (iIntValue / width);
                    ViewGroup.LayoutParams layoutParams2 = layoutParams;
                    if (layoutParams2 != null) {
                        layoutParams2.height = iIntValue;
                        layoutParams2.width = i2;
                        DetailVideoView.this.setLayoutParams(layoutParams2);
                    }
                    DetailVideoView.this.adaptVideoSize(i2, iIntValue);
                } else {
                    ViewGroup.LayoutParams layoutParams3 = layoutParams;
                    if (layoutParams3 != null) {
                        layoutParams3.height = iIntValue;
                        layoutParams3.width = -1;
                        DetailVideoView.this.setLayoutParams(layoutParams3);
                    }
                }
                ValueAnimator.AnimatorUpdateListener animatorUpdateListener2 = animatorUpdateListener;
                if (animatorUpdateListener2 != null) {
                    animatorUpdateListener2.onAnimationUpdate(valueAnimator);
                }
            }
        });
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.0f, 0.0f, 0.58f, 1.0f);
        valueAnimatorOfInt.setDuration(500L);
        valueAnimatorOfInt.setInterpolator(interpolatorCreate);
        return valueAnimatorOfInt;
    }

    /* JADX INFO: renamed from: ca */
    public final void m64786ca(int i) {
        if (C13568a.f58461pe.booleanValue()) {
            if (this.anb == null) {
                if (getContext() == null) {
                    return;
                } else {
                    this.anb = new TextView(getContext());
                }
            }
            removeView(this.anb);
            this.anb.setText(String.valueOf(i));
            this.anb.setTextColor(SupportMenu.CATEGORY_MASK);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 53;
            addView(this.anb, getChildCount(), layoutParams);
        }
    }
}
