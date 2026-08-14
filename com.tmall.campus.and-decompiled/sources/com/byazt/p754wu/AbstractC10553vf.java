package com.byazt.p754wu;

import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import com.byazt.p365ff.C7767a;
import com.byazt.p365ff.RoundImageView;
import com.byazt.p369fl.C7796vf;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.wu.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2003, 16})
public abstract class AbstractC10553vf extends C7767a {

    /* JADX INFO: renamed from: ud */
    public int f48103ud;

    /* JADX INFO: renamed from: z */
    public abstract String mo43687z(String str);

    public AbstractC10553vf(Context context) {
        super(context);
        this.f48103ud = -16777216;
    }

    @Override // com.byazt.p365ff.C7767a, com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: a */
    public void mo27545a() {
        ((C7767a) this).f33195vf = m51541ju(((C7767a) this).f33195vf);
        super.mo27545a();
        ((RoundImageView) this.f35261i).setColorFilter(this.f48103ud);
        ((RoundImageView) this.f35261i).setScaleType(ImageView.ScaleType.FIT_CENTER);
    }

    /* JADX INFO: renamed from: ju */
    private String m51541ju(String str) {
        String strMo43687z = mo43687z(str);
        if (TextUtils.isEmpty(strMo43687z)) {
            return "";
        }
        return "local://".concat(String.valueOf(strMo43687z));
    }

    @Override // com.byazt.p365ff.C7767a, com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: vf */
    public void mo27549vf(String str, String str2) {
        super.mo27549vf(str, str2);
        str.hashCode();
        if (str.equals("textColor")) {
            this.f48103ud = C7796vf.m34329vf(str2);
        }
    }

    @Override // com.byazt.p365ff.C7767a
    /* JADX INFO: renamed from: mj */
    public String mo34215mj() {
        return "drawable";
    }
}
