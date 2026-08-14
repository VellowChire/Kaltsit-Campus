package com.byazt.p365ff;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.bumptech.glide.load.resource.drawable.AnimatedWebpDecoder$$ExternalSyntheticApiModelOutline0;
import com.bumptech.glide.load.resource.drawable.AnimatedWebpDecoder$$ExternalSyntheticApiModelOutline1;
import com.byazt.p283bm.C7247i;
import com.byazt.p283bm.InterfaceC7249vf;
import com.byazt.p369fl.C7790dt;
import com.byazt.p369fl.C7795t;
import com.byazt.p369fl.C7796vf;
import com.byazt.p369fl.C7798y;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p413hl.C8138vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p537nb.C9093h;
import com.byazt.p537nb.InterfaceC9099mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.dinamic.DinamicConstant;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.ff.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1566, 63})
public class C7767a extends AbstractViewOnTouchListenerC8137t<RoundImageView> {

    /* JADX INFO: renamed from: ef */
    public float f33188ef;

    /* JADX INFO: renamed from: fk */
    public boolean f33189fk;

    /* JADX INFO: renamed from: fy */
    public int f33190fy;

    /* JADX INFO: renamed from: gm */
    public float f33191gm;

    /* JADX INFO: renamed from: lz */
    public ImageView.ScaleType f33192lz;

    /* JADX INFO: renamed from: st */
    public String f33193st;

    /* JADX INFO: renamed from: ud */
    public int f33194ud;

    /* JADX INFO: renamed from: vf */
    public String f33195vf;

    /* JADX INFO: renamed from: wm */
    public float f33196wm;

    public C7767a(Context context) {
        super(context);
        this.f33192lz = ImageView.ScaleType.FIT_XY;
        this.f33194ud = -1;
        this.f33196wm = -1.0f;
        this.f33191gm = -1.0f;
        this.f33190fy = 0;
        this.f33188ef = 50.0f;
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: a */
    public void mo27545a() {
        super.mo27545a();
        m34191au();
        ((RoundImageView) this.f35261i).setScaleType(this.f33192lz);
        ((RoundImageView) this.f35261i).setBorderColor(this.f35226au);
        ((RoundImageView) this.f35261i).setCornerRadius(this.f35230bp);
        ((RoundImageView) this.f35261i).setBorderWidth(this.f35313u);
        int i = this.f33194ud;
        if (i != -1) {
            ((RoundImageView) this.f35261i).setColorFilter(i);
        }
        ((RoundImageView) this.f35261i).setEraseEnabled(this.f33190fy == 1);
        ((RoundImageView) this.f35261i).setEraseRadius(this.f33188ef);
    }

    /* JADX INFO: renamed from: l */
    public void m34214l(String str) {
        this.f33195vf = str;
    }

    /* JADX INFO: renamed from: au */
    private void m34191au() {
        if (TextUtils.isEmpty(this.f33195vf)) {
            return;
        }
        ((RoundImageView) this.f35261i).setImageDrawable(null);
        if (this.f33195vf.startsWith("local://")) {
            try {
                String strReplace = this.f33195vf.replace("local://", "");
                if (TextUtils.equals(mo34215mj(), AtomString.ATOM_raw)) {
                    ((RoundImageView) this.f35261i).setImageResource(C7790dt.m34314vf(this.f35222a, strReplace));
                    return;
                } else {
                    mo34216vf((ImageView) this.f35261i, strReplace);
                    return;
                }
            } catch (Throwable unused) {
                return;
            }
        }
        if (this.f33195vf.startsWith(DinamicConstant.DINAMIC_PREFIX_AT)) {
            try {
                ((RoundImageView) this.f35261i).setImageResource(Integer.parseInt(this.f33195vf.substring(1)));
                return;
            } catch (Exception e) {
                C8826qa.m41139vf(e);
                return;
            }
        }
        m34193dd();
    }

    /* JADX INFO: renamed from: vf */
    public void mo34216vf(ImageView imageView, String str) {
        imageView.setImageResource(C7790dt.m34313a(this.f35222a, str));
    }

    /* JADX INFO: renamed from: dd */
    private void m34193dd() {
        if (this.f33196wm > 0.0f) {
            InterfaceC9099mj interfaceC9099mj = this.f35330xz;
            if (interfaceC9099mj != null) {
                interfaceC9099mj.mo42678vf();
            }
            C7247i.m29957vf().m29959a().mo29972vf(this.f35252g, this.f33195vf, new InterfaceC7249vf.vf() { // from class: com.byazt.ff.a.1
                @Override // com.byazt.p283bm.InterfaceC7249vf.vf
                /* JADX INFO: renamed from: vf */
                public void mo27550vf(Bitmap bitmap) {
                    if (bitmap == null) {
                        if (C7767a.this.f35330xz != null) {
                            InterfaceC9099mj interfaceC9099mj2 = C7767a.this.f35330xz;
                            C7767a c7767a = C7767a.this;
                            interfaceC9099mj2.mo42677a(c7767a, c7767a.f33195vf);
                            return;
                        }
                        return;
                    }
                    if (C7767a.this.f35330xz != null) {
                        InterfaceC9099mj interfaceC9099mj3 = C7767a.this.f35330xz;
                        C7767a c7767a2 = C7767a.this;
                        interfaceC9099mj3.mo42679vf(c7767a2, c7767a2.f33195vf);
                    }
                    final Bitmap bitmapM34338vf = C7798y.m34338vf(C7767a.this.f35222a, bitmap, (int) C7767a.this.f33196wm);
                    if (bitmapM34338vf != null) {
                        C7798y.m34340vf(new Runnable() { // from class: com.byazt.ff.a.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                ((RoundImageView) C7767a.this.f35261i).setImageBitmap(bitmapM34338vf);
                            }
                        });
                    }
                    C7767a c7767a3 = C7767a.this;
                    if (c7767a3.f33189fk || c7767a3.f33191gm > 0.0f) {
                        Bitmap bitmapM34338vf2 = C7798y.m34338vf(C7767a.this.f35222a, bitmap, C7767a.this.f33191gm > 0.0f ? (int) C7767a.this.f33191gm : 10);
                        if (bitmapM34338vf2 != null) {
                            final BitmapDrawable bitmapDrawable = new BitmapDrawable(C7767a.this.f35222a.getResources(), bitmapM34338vf2);
                            C7798y.m34340vf(new Runnable() { // from class: com.byazt.ff.a.1.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    ((RoundImageView) C7767a.this.f35261i).setBackground(bitmapDrawable);
                                }
                            });
                        }
                    }
                }
            });
            return;
        }
        InterfaceC9099mj interfaceC9099mj2 = this.f35330xz;
        if (interfaceC9099mj2 != null) {
            interfaceC9099mj2.mo42678vf();
        }
        InterfaceC7249vf interfaceC7249vfM29959a = C7247i.m29957vf().m29959a();
        C9093h c9093h = this.f35252g;
        String str = this.f33195vf;
        T t = this.f35261i;
        interfaceC7249vfM29959a.mo29970vf(c9093h, str, (ImageView) t, ((RoundImageView) t).getWidth(), ((RoundImageView) this.f35261i).getHeight(), new InterfaceC7249vf.vf() { // from class: com.byazt.ff.a.2
            @Override // com.byazt.p283bm.InterfaceC7249vf.vf
            /* JADX INFO: renamed from: vf */
            public void mo27550vf(Bitmap bitmap) {
                if (bitmap == null) {
                    if (C7767a.this.f35330xz != null) {
                        InterfaceC9099mj interfaceC9099mj3 = C7767a.this.f35330xz;
                        C7767a c7767a = C7767a.this;
                        interfaceC9099mj3.mo42677a(c7767a, c7767a.f33195vf);
                        return;
                    }
                    return;
                }
                if (C7767a.this.f35330xz != null) {
                    InterfaceC9099mj interfaceC9099mj4 = C7767a.this.f35330xz;
                    C7767a c7767a2 = C7767a.this;
                    interfaceC9099mj4.mo42679vf(c7767a2, c7767a2.f33195vf);
                }
            }
        });
        if (this.f33189fk || this.f33191gm > 0.0f) {
            C7247i.m29957vf().m29959a().mo29972vf(this.f35252g, this.f33195vf, new InterfaceC7249vf.vf() { // from class: com.byazt.ff.a.3
                @Override // com.byazt.p283bm.InterfaceC7249vf.vf
                /* JADX INFO: renamed from: vf */
                public void mo27550vf(Bitmap bitmap) {
                    if (bitmap == null) {
                        return;
                    }
                    final Bitmap bitmapM34338vf = C7798y.m34338vf(C7767a.this.f35222a, bitmap, C7767a.this.f33191gm > 0.0f ? (int) C7767a.this.f33191gm : 10);
                    C7798y.m34340vf(new Runnable() { // from class: com.byazt.ff.a.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (bitmapM34338vf != null) {
                                ((RoundImageView) C7767a.this.f35261i).setBackground(new BitmapDrawable(C7767a.this.f35222a.getResources(), bitmapM34338vf));
                            }
                        }
                    });
                }
            });
        }
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public RoundImageView mo29260vf() {
        RoundImageView roundImageView = new RoundImageView(this.f35222a);
        roundImageView.m34189vf(this);
        return roundImageView;
    }

    /* JADX INFO: renamed from: a */
    public void m34213a(Drawable drawable) {
        ((RoundImageView) this.f35261i).setImageDrawable(drawable);
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: vf */
    public void mo27549vf(String str, String str2) {
        T t;
        if (TextUtils.isEmpty(str)) {
        }
        super.mo27549vf(str, str2);
        str.hashCode();
        switch (str) {
            case "scaleMode":
            case "scaleType":
                this.f33192lz = m34212z(str2);
                break;
            case "imageBlur":
                this.f33196wm = C7795t.m34321vf(str2, -1.0f);
                break;
            case "eraseRadius":
                float fM34321vf = C7795t.m34321vf(str2, 50.0f);
                this.f33188ef = fM34321vf;
                T t2 = this.f35261i;
                if (t2 != 0) {
                    ((RoundImageView) t2).setEraseRadius(fM34321vf);
                    break;
                }
                break;
            case "isBgGaussianBlur":
                this.f33189fk = C7795t.m34324vf(str2, false);
                break;
            case "src":
                this.f33195vf = str2;
                break;
            case "erase":
                int iM34322vf = C7795t.m34322vf(str2, 0);
                this.f33190fy = iM34322vf;
                if (iM34322vf == 1 && (t = this.f35261i) != 0) {
                    ((RoundImageView) t).setEraseEnabled(true);
                    break;
                }
                break;
            case "tintColor":
                this.f33194ud = C7796vf.m34329vf(str2);
                break;
            case "imageBgBlur":
                this.f33191gm = C7795t.m34321vf(str2, -1.0f);
                break;
        }
    }

    /* JADX INFO: renamed from: z */
    private ImageView.ScaleType m34212z(String str) {
        ImageView.ScaleType scaleType;
        scaleType = ImageView.ScaleType.FIT_XY;
        str.hashCode();
        switch (str) {
            case "center":
                return ImageView.ScaleType.CENTER;
            case "fitEnd":
                return ImageView.ScaleType.FIT_END;
            case "fitStart":
                return ImageView.ScaleType.FIT_START;
            case "centerInside":
                return ImageView.ScaleType.CENTER_INSIDE;
            case "fit":
            case "fitCenter":
                return ImageView.ScaleType.FIT_CENTER;
            case "crop":
            case "centerCrop":
                return ImageView.ScaleType.CENTER_CROP;
            case "fill":
            case "fitXY":
            default:
                return scaleType;
        }
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t, com.byazt.p283bm.InterfaceC7246dt
    /* JADX INFO: renamed from: i */
    public void mo29948i() {
        super.mo29948i();
        ((RoundImageView) this.f35261i).post(new Runnable() { // from class: com.byazt.ff.a.4
            @Override // java.lang.Runnable
            public void run() {
                Drawable drawable = ((RoundImageView) C7767a.this.f35261i).getDrawable();
                if (Build.VERSION.SDK_INT < 28 || !AnimatedWebpDecoder$$ExternalSyntheticApiModelOutline0.m26401m(drawable)) {
                    return;
                }
                AnimatedWebpDecoder$$ExternalSyntheticApiModelOutline1.m26402m(drawable).start();
            }
        });
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t, com.byazt.p283bm.InterfaceC7246dt
    /* JADX INFO: renamed from: w */
    public void mo29956w() {
        super.mo29956w();
        Drawable drawable = ((RoundImageView) this.f35261i).getDrawable();
        if (Build.VERSION.SDK_INT < 28 || !AnimatedWebpDecoder$$ExternalSyntheticApiModelOutline0.m26401m(drawable)) {
            return;
        }
        AnimatedWebpDecoder$$ExternalSyntheticApiModelOutline1.m26402m(drawable).stop();
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t, com.byazt.p283bm.InterfaceC7246dt
    /* JADX INFO: renamed from: vf */
    public void mo29953vf(String str, Map<String, Object> map) {
        this.f35280mj = (C8138vf) m36658a((AbstractViewOnTouchListenerC8137t) this);
        ArrayList arrayList = new ArrayList();
        arrayList.add(m36693n());
        Iterator<Map.Entry<String, Object>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getValue());
        }
        m34208vf(this.f35280mj, str, arrayList.toArray());
    }

    /* JADX INFO: renamed from: vf */
    private void m34208vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, String str, Object... objArr) {
        List<AbstractViewOnTouchListenerC8137t<View>> listM36740mj;
        if (abstractViewOnTouchListenerC8137t == null) {
            return;
        }
        abstractViewOnTouchListenerC8137t.m36729vf(str, objArr);
        if (!(abstractViewOnTouchListenerC8137t instanceof C8138vf) || (listM36740mj = ((C8138vf) abstractViewOnTouchListenerC8137t).m36740mj()) == null || listM36740mj.isEmpty()) {
            return;
        }
        Iterator<AbstractViewOnTouchListenerC8137t<View>> it = listM36740mj.iterator();
        while (it.hasNext()) {
            m34208vf(it.next(), str, objArr);
        }
    }

    /* JADX INFO: renamed from: mj */
    public String mo34215mj() {
        return this.f33193st;
    }
}
