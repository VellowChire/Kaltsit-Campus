package com.byazt.p640rv;

import android.content.Context;
import com.byazt.p369fl.C7795t;
import com.byazt.p369fl.C7796vf;
import com.byazt.p369fl.C7798y;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.rv.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1309, 16})
public class C9848vf extends AbstractViewOnTouchListenerC8137t<UGProgressBar> {

    /* JADX INFO: renamed from: fk */
    public String f44217fk;

    /* JADX INFO: renamed from: lz */
    public int f44218lz;

    /* JADX INFO: renamed from: st */
    public int f44219st;

    /* JADX INFO: renamed from: ud */
    public float f44220ud;

    /* JADX INFO: renamed from: vf */
    public int f44221vf;

    /* JADX INFO: renamed from: wm */
    public float f44222wm;

    public C9848vf(Context context) {
        super(context);
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: mj, reason: merged with bridge method [inline-methods] */
    public UGProgressBar mo29260vf() {
        UGProgressBar uGProgressBar = new UGProgressBar(this.f35222a);
        uGProgressBar.m47327vf(this);
        return uGProgressBar;
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: a */
    public void mo27545a() {
        super.mo27545a();
        ((UGProgressBar) this.f35261i).setBackgroundColor(this.f44218lz);
        ((UGProgressBar) this.f35261i).setText(this.f44217fk);
        ((UGProgressBar) this.f35261i).setProgressBgColor(this.f44218lz);
        ((UGProgressBar) this.f35261i).setProgressColor(this.f44221vf);
        ((UGProgressBar) this.f35261i).setTextColor(this.f44219st);
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: vf */
    public void mo27549vf(String str, String str2) {
        super.mo27549vf(str, str2);
        str.hashCode();
        switch (str) {
            case "progressBgColor":
                this.f44218lz = C7796vf.m34329vf(str2);
                break;
            case "textColor":
                this.f44219st = C7796vf.m34329vf(str2);
                break;
            case "textSize":
                this.f44220ud = C7798y.m34336vf(this.f35222a, str2);
                break;
            case "progress":
                this.f44222wm = C7795t.m34321vf(str2, 0.0f);
                break;
            case "text":
                this.f44217fk = str2;
                break;
            case "progressColor":
                this.f44221vf = C7796vf.m34329vf(str2);
                break;
        }
    }
}
