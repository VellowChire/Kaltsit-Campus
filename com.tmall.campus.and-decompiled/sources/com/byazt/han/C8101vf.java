package com.byazt.han;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.byazt.p283bm.C7247i;
import com.byazt.p283bm.InterfaceC7249vf;
import com.byazt.p369fl.C7795t;
import com.byazt.p369fl.C7798y;
import com.byazt.p399gv.C8075y;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p537nb.InterfaceC9099mj;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.han.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 184, 16})
public class C8101vf extends AbstractViewOnTouchListenerC8137t<BrokenImage> {

    /* JADX INFO: renamed from: fk */
    public volatile boolean f35025fk;

    /* JADX INFO: renamed from: lz */
    public float f35026lz;

    /* JADX INFO: renamed from: vf */
    public String f35027vf;

    public C8101vf(Context context) {
        super(context);
        this.f35025fk = false;
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: a */
    public void mo27545a() {
        super.mo27545a();
        m36377y();
    }

    /* JADX INFO: renamed from: y */
    private void m36377y() {
        InterfaceC9099mj interfaceC9099mj = this.f35330xz;
        if (interfaceC9099mj != null) {
            interfaceC9099mj.mo42678vf();
        }
        C7247i.m29957vf().m29959a().mo29972vf(this.f35252g, this.f35027vf, new InterfaceC7249vf.vf() { // from class: com.byazt.han.vf.1
            @Override // com.byazt.p283bm.InterfaceC7249vf.vf
            /* JADX INFO: renamed from: vf */
            public void mo27550vf(final Bitmap bitmap) {
                if (bitmap == null) {
                    if (C8101vf.this.f35330xz != null) {
                        InterfaceC9099mj interfaceC9099mj2 = C8101vf.this.f35330xz;
                        C8101vf c8101vf = C8101vf.this;
                        interfaceC9099mj2.mo42677a(c8101vf, c8101vf.f35027vf);
                        return;
                    }
                    return;
                }
                final Bitmap[] bitmapArr = new Bitmap[1];
                if (C8101vf.this.f35026lz > 0.0f) {
                    bitmapArr[0] = C7798y.m34338vf(C8101vf.this.f35222a, bitmap, (int) C8101vf.this.f35026lz);
                }
                C7798y.m34340vf(new Runnable() { // from class: com.byazt.han.vf.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        BrokenImage brokenImage = (BrokenImage) C8101vf.this.f35261i;
                        Bitmap bitmap2 = bitmapArr[0];
                        if (bitmap2 == null) {
                            bitmap2 = bitmap;
                        }
                        brokenImage.setBitmap(bitmap2);
                    }
                });
                if (C8101vf.this.f35330xz != null) {
                    InterfaceC9099mj interfaceC9099mj3 = C8101vf.this.f35330xz;
                    C8101vf c8101vf2 = C8101vf.this;
                    interfaceC9099mj3.mo42679vf(c8101vf2, c8101vf2.f35027vf);
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public void m36379vf(final int i, final int i2, final int i3) {
        if (this.f35025fk) {
            return;
        }
        this.f35025fk = true;
        C8075y.m36205vf(new Runnable() { // from class: com.byazt.han.vf.2
            @Override // java.lang.Runnable
            public void run() {
                ((BrokenImage) C8101vf.this.f35261i).m36366vf(i, i2);
                ((BrokenImage) C8101vf.this.f35261i).m36365vf(i3);
            }
        });
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: mj, reason: merged with bridge method [inline-methods] */
    public BrokenImage mo29260vf() {
        BrokenImage brokenImage = new BrokenImage(this.f35222a);
        brokenImage.m36367vf(this);
        return brokenImage;
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: vf */
    public void mo27549vf(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        super.mo27549vf(str, str2);
        str.hashCode();
        if (str.equals("imageBlur")) {
            this.f35026lz = C7795t.m34321vf(str2, -1.0f);
        } else if (str.equals("src")) {
            this.f35027vf = str2;
        }
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t, com.byazt.p283bm.InterfaceC7246dt
    /* JADX INFO: renamed from: i */
    public void mo29948i() {
        super.mo29948i();
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t, com.byazt.p283bm.InterfaceC7246dt
    /* JADX INFO: renamed from: w */
    public void mo29956w() {
        super.mo29956w();
    }
}
