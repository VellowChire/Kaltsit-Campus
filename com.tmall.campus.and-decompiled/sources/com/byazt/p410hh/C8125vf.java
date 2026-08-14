package com.byazt.p410hh;

import android.content.Context;
import android.graphics.Color;
import com.byazt.p369fl.C7795t;
import com.byazt.p369fl.C7796vf;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.hh.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 495, 16})
public class C8125vf extends AbstractViewOnTouchListenerC8137t<UGRatingBar> {

    /* JADX INFO: renamed from: fk */
    public float f35117fk;

    /* JADX INFO: renamed from: lz */
    public int f35118lz;

    /* JADX INFO: renamed from: st */
    public float f35119st;

    /* JADX INFO: renamed from: ud */
    public float f35120ud;

    /* JADX INFO: renamed from: vf */
    public int f35121vf;

    /* JADX INFO: renamed from: wm */
    public static final int f35116wm = Color.parseColor("#FFC642");

    /* JADX INFO: renamed from: gm */
    public static final int f35115gm = Color.parseColor("#e3e3e4");

    public C8125vf(Context context) {
        super(context);
        this.f35121vf = f35116wm;
        this.f35118lz = f35115gm;
        this.f35117fk = 4.0f;
        this.f35119st = 20.0f;
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: mj, reason: merged with bridge method [inline-methods] */
    public UGRatingBar mo29260vf() {
        UGRatingBar uGRatingBar = new UGRatingBar(this.f35222a);
        uGRatingBar.m36536vf(this);
        return uGRatingBar;
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: a */
    public void mo27545a() {
        super.mo27545a();
        if (m36690mg()) {
            ((UGRatingBar) this.f35261i).m36534vf(this.f35117fk, this.f35121vf, this.f35118lz, this.f35119st, (int) this.f35120ud);
        } else {
            ((UGRatingBar) this.f35261i).m36534vf(this.f35117fk, this.f35121vf, this.f35118lz, this.f35119st, 5);
        }
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: vf */
    public void mo27549vf(String str, String str2) {
        super.mo27549vf(str, str2);
        str.hashCode();
        switch (str) {
            case "highLightColor":
            case "highlightColor":
                this.f35121vf = C7796vf.m34329vf(str2);
                break;
            case "lowLightColor":
            case "lowlightColor":
                this.f35118lz = C7796vf.m34331vf(str2, f35115gm);
                break;
            case "gap":
                this.f35120ud = C7795t.m34321vf(str2, 0.0f);
                break;
            case "size":
                this.f35119st = C7795t.m34321vf(str2, 20.0f);
                break;
            case "score":
                this.f35117fk = C7795t.m34321vf(str2, 4.0f);
                break;
        }
    }
}
