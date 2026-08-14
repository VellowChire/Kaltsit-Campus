package com.byazt.p575oy;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.byazt.p271az.C7072e;
import com.byazt.p271az.C7076fo;
import com.byazt.p271az.C7088k;
import com.byazt.p278bf.C7178y;
import com.byazt.p370fm.C7828i;
import com.byazt.p370fm.C7842w;
import com.byazt.p521mh.InterfaceC8941t;
import com.byazt.p658so.C9957vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11136po;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.oy.g */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 37, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C9396g {

    /* JADX INFO: renamed from: a */
    public final C7088k f41745a;

    /* JADX INFO: renamed from: dt */
    public C7842w f41746dt;

    /* JADX INFO: renamed from: i */
    public C7828i f41747i;

    /* JADX INFO: renamed from: mj */
    public String f41748mj;

    /* JADX INFO: renamed from: t */
    public InterfaceC8941t f41749t;

    /* JADX INFO: renamed from: vf */
    public final Context f41750vf;

    /* JADX INFO: renamed from: w */
    public View f41751w;

    public C9396g(Context context, C7088k c7088k, View view, String str) {
        this.f41748mj = "rewarded_video";
        this.f41745a = c7088k;
        this.f41750vf = context;
        this.f41751w = view;
        if (TextUtils.isEmpty(str)) {
            this.f41748mj = C11136po.m54471a(C11136po.m54586z(c7088k));
        } else {
            this.f41748mj = str;
        }
        if (c7088k.mo28209g() == 4) {
            this.f41749t = C7178y.m29416vf(context, c7088k, this.f41748mj);
        }
        String str2 = this.f41748mj;
        C7842w c7842w = new C7842w(context, c7088k, str2, C11136po.m54487dt(str2));
        this.f41746dt = c7842w;
        c7842w.m48341vf(this.f41751w);
        ((C9957vf) this.f41746dt.m48344vf(C9957vf.class)).m48087vf(this.f41749t);
        String str3 = this.f41748mj;
        C7828i c7828i = new C7828i(context, c7088k, str3, C11136po.m54487dt(str3));
        this.f41747i = c7828i;
        c7828i.m48341vf(this.f41751w);
        ((C9957vf) this.f41747i.m48344vf(C9957vf.class)).m48087vf(this.f41749t);
    }

    /* JADX INFO: renamed from: vf */
    public void m44475vf(int i, C7072e c7072e) {
        C7828i c7828i;
        if (i == -1 || c7072e == null) {
            return;
        }
        C7076fo c7076fo = new C7076fo();
        c7076fo.m27889vf(c7072e.f28942vf);
        c7076fo.m27854a(c7072e.f28926a);
        c7076fo.m27883t(c7072e.f28940t);
        c7076fo.m27863dt(c7072e.f28929dt);
        c7076fo.m27859a(c7072e.f28937lg);
        c7076fo.m27892vf(c7072e.f28928cz);
        if (i != 1) {
            if (i == 2 && (c7828i = this.f41747i) != null) {
                c7828i.mo34531vf(c7072e);
                this.f41747i.m48342vf(c7076fo);
                this.f41747i.mo30494vf(this.f41751w, c7076fo);
                return;
            }
            return;
        }
        C7842w c7842w = this.f41746dt;
        if (c7842w != null) {
            c7842w.mo34531vf(c7072e);
            this.f41746dt.m48342vf(c7076fo);
            this.f41746dt.mo30494vf(this.f41751w, c7076fo);
        }
    }
}
