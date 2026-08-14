package com.byazt.p749wp;

import android.view.View;
import android.widget.TextView;
import com.byazt.p440im.RoundImageView;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p703uo.C10246lg;
import com.byazt.wuj.C10554vf;

/* JADX INFO: renamed from: com.byazt.wp.mj */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 82, 120})
public class C10495mj {

    /* JADX INFO: renamed from: vf */
    public C10498w f47884vf;

    public C10495mj(C10498w c10498w) {
        this.f47884vf = c10498w;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m51347vf() {
        C10246lg c10246lg = this.f47884vf.f47930td;
        boolean zM50053vf = c10246lg != null ? c10246lg.m50053vf() : false;
        StringBuilder sb = new StringBuilder("isVisible=");
        sb.append(zM50053vf);
        sb.append(",mPlayBtn.getVisibility() == VISIBLE->");
        sb.append(this.f47884vf.f47928t.getVisibility() == 0);
        C8826qa.m41136vf("ClickCreativeListener", sb.toString());
        return zM50053vf || this.f47884vf.f47928t.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: a */
    public boolean m51346a() {
        View view;
        RoundImageView roundImageView;
        TextView textView;
        if (C10554vf.m51549vf(this.f47884vf.f47923pw)) {
            return true;
        }
        View view2 = this.f47884vf.f47939y;
        return (view2 != null && view2.getVisibility() == 0) || ((view = this.f47884vf.f47900fo) != null && view.getVisibility() == 0) || (((roundImageView = this.f47884vf.f47943z) != null && roundImageView.getVisibility() == 0) || ((textView = this.f47884vf.f47910l) != null && textView.getVisibility() == 0));
    }
}
