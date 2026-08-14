package com.byazt.ykw;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.p369fl.C7795t;
import com.byazt.p635rq.C9834a;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.ykw.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 81, 71})
public class C10932dt extends C10934vf {

    /* JADX INFO: renamed from: st */
    public String f49785st;

    /* JADX INFO: renamed from: ud */
    public String f49786ud;

    /* JADX INFO: renamed from: wm */
    public int f49787wm;

    public C10932dt(Context context) {
        super(context);
    }

    @Override // com.byazt.ykw.C10934vf
    /* JADX INFO: renamed from: vf */
    public void mo53370vf(int i, int i2, int i3) {
        if (i3 <= 0 && !TextUtils.isEmpty(((C10934vf) this).f49793fk)) {
            String str = ((C10934vf) this).f49793fk;
            ((C9834a) this).f44135vf = str;
            m53373z(str);
            return;
        }
        int i4 = this.f49787wm;
        int i5 = i4 - i2;
        if (i4 > 0 && i5 > 0) {
            ((C9834a) this).f44135vf = this.f49785st;
        } else {
            ((C9834a) this).f44135vf = this.f49786ud;
        }
        String strReplace = ((C9834a) this).f44135vf.replace("${_countdownTime_}", String.valueOf(i5)).replace("${_remainTime_}", String.valueOf(i3));
        ((C9834a) this).f44135vf = strReplace;
        m53373z(strReplace);
    }

    @Override // com.byazt.ykw.C10934vf, com.byazt.p635rq.C9834a, com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: vf */
    public void mo27549vf(String str, String str2) {
        super.mo27549vf(str, str2);
        str.hashCode();
        switch (str) {
            case "text1":
                this.f49785st = str2;
                break;
            case "text2":
                this.f49786ud = str2;
                break;
            case "startCountDown":
                this.f49787wm = C7795t.m34322vf(str2, -1);
                break;
        }
    }
}
