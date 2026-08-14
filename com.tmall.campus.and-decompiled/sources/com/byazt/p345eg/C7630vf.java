package com.byazt.p345eg;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.ImageView;
import com.byazt.kmn.C8661a;
import com.byazt.p365ff.RoundImageView;
import com.byazt.p399gv.C8075y;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p505ln.C8819lg;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p743wj.InterfaceC10458vf;
import com.byazt.p772xn.InterfaceC10782e;
import com.byazt.p772xn.InterfaceC10800qa;
import com.byazt.p823zt.C11192a;

/* JADX INFO: renamed from: com.byazt.eg.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1418, 16})
public class C7630vf extends AbstractViewOnTouchListenerC8137t<RoundImageView> {

    /* JADX INFO: renamed from: lz */
    public int f32488lz;

    /* JADX INFO: renamed from: vf */
    public String f32489vf;

    public C7630vf(Context context) {
        super(context);
        this.f32488lz = 25;
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: a */
    public void mo27545a() {
        super.mo27545a();
        m33048y();
        ((RoundImageView) this.f35261i).setScaleType(ImageView.ScaleType.FIT_XY);
        ((RoundImageView) this.f35261i).setBorderColor(this.f35226au);
        ((RoundImageView) this.f35261i).setCornerRadius(this.f35230bp);
        ((RoundImageView) this.f35261i).setBorderWidth(this.f35313u);
    }

    /* JADX INFO: renamed from: y */
    private void m33048y() {
        if (TextUtils.isEmpty(this.f32489vf)) {
            return;
        }
        ((RoundImageView) this.f35261i).setImageDrawable(null);
        if (this.f32489vf.startsWith("local://")) {
            C8819lg.m41043vf(this.f35222a, this.f32489vf.replace("local://", ""), new InterfaceC10458vf<Bitmap>() { // from class: com.byazt.eg.vf.1
                @Override // com.byazt.p743wj.InterfaceC10458vf
                /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo26956vf(Bitmap bitmap) {
                    C7630vf.this.m33043a(bitmap);
                }
            }, 320);
        } else {
            C8661a.m40084vf(this.f32489vf).type(2).mo35635to(new InterfaceC10782e() { // from class: com.byazt.eg.vf.2
                @Override // com.byazt.p772xn.InterfaceC10782e
                public void onSuccess(InterfaceC10800qa interfaceC10800qa) {
                    Object result = interfaceC10800qa.getResult();
                    if (result == null || !(result instanceof Bitmap)) {
                        return;
                    }
                    C7630vf.this.m33046vf((Bitmap) result);
                }

                @Override // com.byazt.p772xn.InterfaceC10782e
                public void onFailed(int i, String str, Throwable th) {
                    C8826qa.m41122a("UGBlurWidget", str, th);
                }
            }, 4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m33046vf(Bitmap bitmap) {
        final Bitmap bitmapM54927vf = C11192a.m54927vf(this.f35222a, bitmap, 25);
        if (bitmapM54927vf != null) {
            C8075y.m36205vf(new Runnable() { // from class: com.byazt.eg.vf.3
                @Override // java.lang.Runnable
                public void run() {
                    if (C7630vf.this.f35261i != null) {
                        ((RoundImageView) C7630vf.this.f35261i).setImageBitmap(bitmapM54927vf);
                    }
                }
            });
        }
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: mj, reason: merged with bridge method [inline-methods] */
    public RoundImageView mo29260vf() {
        RoundImageView roundImageView = new RoundImageView(this.f35222a);
        roundImageView.m34189vf(this);
        return roundImageView;
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: vf */
    public void mo27549vf(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        super.mo27549vf(str, str2);
        str.hashCode();
        if (!str.equals("blurRate")) {
            if (str.equals("src")) {
                this.f32489vf = str2;
            }
        } else {
            try {
                this.f32488lz = Integer.parseInt(str2);
            } catch (Exception e) {
                C8826qa.m41123a("UGBlurWidget", e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m33043a(final Bitmap bitmap) {
        C8075y.m36204vf(new AbstractRunnableC10183mj("UG_decode_img") { // from class: com.byazt.eg.vf.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Bitmap bitmap2 = bitmap;
                    if (bitmap2 != null) {
                        C7630vf.this.m33046vf(bitmap2);
                    }
                } catch (Exception unused) {
                }
            }
        });
    }
}
