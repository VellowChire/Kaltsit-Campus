package com.beizi.fusion.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.beizi.fusion.AbstractC6605tf;
import com.beizi.fusion.C6549rf;
import com.beizi.fusion.C6750x3;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class BZCarouselView extends FrameLayout {

    /* JADX INFO: renamed from: a */
    private List f27101a;

    /* JADX INFO: renamed from: b */
    private final List f27102b;

    /* JADX INFO: renamed from: c */
    private int f27103c;

    /* JADX INFO: renamed from: d */
    private long f27104d;

    /* JADX INFO: renamed from: e */
    private InterfaceC6697e f27105e;

    /* JADX INFO: renamed from: f */
    private final AccelerateDecelerateInterpolator f27106f;

    /* JADX INFO: renamed from: g */
    private final Handler f27107g;

    /* JADX INFO: renamed from: h */
    private final Runnable f27108h;

    /* JADX INFO: renamed from: com.beizi.fusion.widget.BZCarouselView$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class RunnableC6693a implements Runnable {
        public RunnableC6693a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                BZCarouselView.this.performCarousel();
                BZCarouselView.this.f27107g.postDelayed(this, BZCarouselView.this.f27104d);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.widget.BZCarouselView$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C6694b implements C6549rf.f {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f27110a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f27111b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ ImageView f27112c;

        /* JADX INFO: renamed from: com.beizi.fusion.widget.BZCarouselView$b$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ Bitmap f27114a;

            /* JADX INFO: renamed from: com.beizi.fusion.widget.BZCarouselView$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
            public class RunnableC25945a implements Runnable {

                /* JADX INFO: renamed from: a */
                final /* synthetic */ BitmapDrawable f27116a;

                public RunnableC25945a(BitmapDrawable bitmapDrawable) {
                    this.f27116a = bitmapDrawable;
                }

                @Override // java.lang.Runnable
                public void run() {
                    ImageView imageView;
                    try {
                        BitmapDrawable bitmapDrawable = this.f27116a;
                        if (bitmapDrawable == null || (imageView = C6694b.this.f27112c) == null) {
                            return;
                        }
                        imageView.setBackground(bitmapDrawable);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            }

            public a(Bitmap bitmap) {
                this.f27114a = bitmap;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (this.f27114a != null) {
                        BitmapDrawable bitmapDrawable = new BitmapDrawable(AbstractC6605tf.m24638a(BZCarouselView.this.getContext(), this.f27114a, 20.0f));
                        if (BZCarouselView.this.f27107g != null) {
                            BZCarouselView.this.f27107g.post(new RunnableC25945a(bitmapDrawable));
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        public C6694b(int i, int i2, ImageView imageView) {
            this.f27110a = i;
            this.f27111b = i2;
            this.f27112c = imageView;
        }

        @Override // com.beizi.fusion.C6549rf.f
        /* JADX INFO: renamed from: a */
        public void mo18936a() {
        }

        @Override // com.beizi.fusion.C6549rf.f
        /* JADX INFO: renamed from: a */
        public void mo18937a(Bitmap bitmap) {
            try {
                float fAbs = Math.abs(((float) ((((double) this.f27110a) * 1.0d) / ((double) this.f27111b))) - ((float) ((((double) bitmap.getWidth()) * 1.0d) / ((double) bitmap.getHeight()))));
                if (fAbs > 0.1f) {
                    this.f27112c.setScaleType(ImageView.ScaleType.CENTER);
                    C6750x3.m25674c().m25679e().execute(new a(bitmap));
                } else if (fAbs > 0.07d) {
                    this.f27112c.setScaleType(ImageView.ScaleType.CENTER_CROP);
                } else {
                    this.f27112c.setScaleType(ImageView.ScaleType.FIT_XY);
                }
                this.f27112c.setImageBitmap(bitmap);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.widget.BZCarouselView$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class RunnableC6695c implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ImageView f27118a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f27119b;

        public RunnableC6695c(ImageView imageView, int i) {
            this.f27118a = imageView;
            this.f27119b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            ImageView imageView = this.f27118a;
            if (imageView != null) {
                imageView.setTranslationX(this.f27119b);
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.widget.BZCarouselView$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class RunnableC6696d implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ImageView f27121a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f27122b;

        public RunnableC6696d(ImageView imageView, int i) {
            this.f27121a = imageView;
            this.f27122b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            ImageView imageView = this.f27121a;
            if (imageView != null) {
                imageView.setTranslationX(-this.f27122b);
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.widget.BZCarouselView$e */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface InterfaceC6697e {
        /* JADX INFO: renamed from: a */
        void mo19178a(int i);
    }

    public BZCarouselView(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            stopCarousel();
            this.f27107g.removeCallbacksAndMessages(null);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void performCarousel() {
        try {
            if (this.f27102b.size() <= 1) {
                return;
            }
            int i = getResources().getDisplayMetrics().widthPixels;
            ImageView imageView = (ImageView) this.f27102b.get(this.f27103c);
            int size = (this.f27103c + 1) % this.f27102b.size();
            ImageView imageView2 = (ImageView) this.f27102b.get(size);
            float f = i;
            imageView.animate().translationX(-f).setDuration(500L).setInterpolator(this.f27106f).start();
            imageView2.setTranslationX(f);
            imageView2.animate().translationX(0.0f).setDuration(500L).setInterpolator(this.f27106f).start();
            this.f27103c = size;
            this.f27107g.postDelayed(new RunnableC6695c(imageView, i), 500L);
            InterfaceC6697e interfaceC6697e = this.f27105e;
            if (interfaceC6697e != null) {
                interfaceC6697e.mo19178a(this.f27103c);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void performLastCarousel() {
        try {
            if (this.f27102b.size() <= 1) {
                return;
            }
            stopCarousel();
            int i = getResources().getDisplayMetrics().widthPixels;
            ImageView imageView = (ImageView) this.f27102b.get(this.f27103c);
            int size = ((this.f27103c - 1) + this.f27102b.size()) % this.f27102b.size();
            ImageView imageView2 = (ImageView) this.f27102b.get(size);
            float f = i;
            imageView.animate().translationX(f).setDuration(500L).setInterpolator(this.f27106f).start();
            imageView2.setTranslationX(-f);
            imageView2.animate().translationX(0.0f).setDuration(500L).setInterpolator(this.f27106f).start();
            this.f27103c = size;
            this.f27107g.postDelayed(new RunnableC6696d(imageView, i), 500L);
            InterfaceC6697e interfaceC6697e = this.f27105e;
            if (interfaceC6697e != null) {
                interfaceC6697e.mo19178a(this.f27103c);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void performNextCarousel() {
        try {
            if (this.f27102b.size() > 1) {
                stopCarousel();
                performCarousel();
            } else {
                InterfaceC6697e interfaceC6697e = this.f27105e;
                if (interfaceC6697e != null) {
                    interfaceC6697e.mo19178a(this.f27103c);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setImageUrls(List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        this.f27101a = list;
        m25332a(0, 0);
    }

    public void setOnContentChangeListener(InterfaceC6697e interfaceC6697e) {
        this.f27105e = interfaceC6697e;
    }

    public void setScrollInterval(int i) {
        if (i > 0) {
            this.f27104d = i * 1000;
        }
    }

    public void startCarousel() {
        try {
            List list = this.f27101a;
            if (list != null && !list.isEmpty()) {
                stopCarousel();
                Handler handler = this.f27107g;
                if (handler != null) {
                    handler.postDelayed(this.f27108h, this.f27104d);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void stopCarousel() {
        try {
            Handler handler = this.f27107g;
            if (handler != null) {
                handler.removeCallbacks(this.f27108h);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public BZCarouselView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: renamed from: a */
    private void m25332a(int i, int i2) {
        try {
            this.f27102b.clear();
            removeAllViews();
            if (i <= 0) {
                i = getResources().getDisplayMetrics().widthPixels;
            }
            if (i2 <= 0) {
                i2 = getResources().getDisplayMetrics().heightPixels;
            }
            for (String str : this.f27101a) {
                ImageView imageView = new ImageView(getContext());
                imageView.setScaleType(ImageView.ScaleType.FIT_XY);
                imageView.setLayoutParams(new FrameLayout.LayoutParams(i, i2));
                imageView.setTranslationX(this.f27102b.isEmpty() ? 0.0f : i);
                this.f27102b.add(imageView);
                addView(imageView, new ViewGroup.LayoutParams(i, i2));
                m25333a(str, imageView, i, i2);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public BZCarouselView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f27102b = new ArrayList();
        this.f27103c = 0;
        this.f27104d = 5000L;
        this.f27106f = new AccelerateDecelerateInterpolator();
        this.f27107g = new Handler(Looper.getMainLooper());
        this.f27108h = new RunnableC6693a();
    }

    public void setImageUrls(List<String> list, int i, int i2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        this.f27101a = list;
        m25332a(i, i2);
    }

    /* JADX INFO: renamed from: a */
    private void m25333a(String str, ImageView imageView, int i, int i2) {
        C6549rf.m24132a(getContext()).m24138a(str, new C6694b(i, i2, imageView));
    }
}
