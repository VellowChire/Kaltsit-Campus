package com.byazt.p670ta;

import com.anythink.core.api.ATAdConst;
import com.byazt.p505ln.C8811fo;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9420y;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9820pw;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.ta.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DECODE_SEI_ONCE, 63})
public class C10095a {

    /* JADX INFO: renamed from: a */
    public int f45515a;

    /* JADX INFO: renamed from: dt */
    public Runnable f45516dt;

    /* JADX INFO: renamed from: t */
    public long f45517t;

    /* JADX INFO: renamed from: vf */
    public int f45518vf = 10000;

    public C10095a(int i) {
        this.f45515a = i;
    }

    /* JADX INFO: renamed from: vf */
    public C10095a m49108vf(int i) {
        this.f45518vf = i <= 0 ? 10000 : i * 1000;
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public void m49109vf(final Runnable runnable) {
        this.f45517t = System.currentTimeMillis();
        if (!C10096vf.m49117w()) {
            m49103a(runnable);
            return;
        }
        if (C9420y.m44864qa().m44899gn()) {
            m49102a(2);
            m49104vf();
        } else if (!C10096vf.m49116vf()) {
            m49103a(runnable);
        } else {
            C8811fo.m41000vf().postDelayed(new Runnable() { // from class: com.byazt.ta.a.1
                @Override // java.lang.Runnable
                public void run() {
                    if (C9420y.m44864qa().m44899gn()) {
                        C10095a.this.m49102a(2);
                        C10095a.this.m49104vf();
                    } else {
                        C10095a.this.m49103a(runnable);
                    }
                }
            }, this.f45518vf);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m49103a(Runnable runnable) {
        InterfaceC9820pw interfaceC9820pw = (InterfaceC9820pw) C9619dt.getService(ATAdConst.KEY.M_S);
        if (interfaceC9820pw != null && interfaceC9820pw.assertAndSetState(0, this.f45515a, true)) {
            m49102a(3);
            m49104vf();
        } else if (runnable != null) {
            m49102a(1);
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m49104vf() {
        Runnable runnable = this.f45516dt;
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m49102a(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(">> tk: ");
        sb.append(this.f45515a);
        sb.append(i == 1 ? " run" : i == 2 ? " cancel" : " runed");
        sb.append(", isBst: true, tmgap: ");
        sb.append((System.currentTimeMillis() - this.f45517t) / 1000);
        if (i == 1) {
            C8826qa.m41136vf("bstsdk", sb.toString());
        } else {
            C8826qa.m41121a("bstsdk", sb.toString());
        }
    }
}
