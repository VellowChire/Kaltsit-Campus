package com.byazt.p642rx;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.p369fl.C7796vf;
import com.byazt.p369fl.C7798y;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.rx.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1313, 16})
public class C9851vf extends AbstractViewOnTouchListenerC8137t<DislikeView> {

    /* JADX INFO: renamed from: fk */
    public int f44232fk;

    /* JADX INFO: renamed from: lz */
    public int f44233lz;

    /* JADX INFO: renamed from: vf */
    public int f44234vf;

    public C9851vf(Context context) {
        super(context);
        this.f44234vf = 0;
        this.f44232fk = 0;
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: mj, reason: merged with bridge method [inline-methods] */
    public DislikeView mo29260vf() {
        DislikeView dislikeView = new DislikeView(this.f35222a);
        dislikeView.m47330vf(this);
        return dislikeView;
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: a */
    public void mo27545a() {
        super.mo27545a();
        ((DislikeView) this.f35261i).setRadius(this.f35230bp);
        ((DislikeView) this.f35261i).setStrokeWidth((int) this.f35313u);
        ((DislikeView) this.f35261i).setDislikeColor(this.f44234vf);
        ((DislikeView) this.f35261i).setStrokeColor(this.f35226au);
        ((DislikeView) this.f35261i).setDislikeWidth(this.f44233lz);
        ((DislikeView) this.f35261i).setBgColor(this.f44232fk);
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: vf */
    public void mo27549vf(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
        }
        super.mo27549vf(str, str2);
        str.hashCode();
        switch (str) {
            case "dislikeColor":
                this.f44234vf = C7796vf.m34329vf(str2);
                break;
            case "dislikeWidth":
                this.f44233lz = (int) C7798y.m34335vf(this.f35222a, Integer.parseInt(str2));
                break;
            case "dislikeFillColor":
                this.f44232fk = C7796vf.m34329vf(str2);
                break;
        }
    }
}
