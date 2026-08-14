package com.byazt.ogx;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.bfq.InterfaceC7193i;
import com.byazt.lrx.SSWebView;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7115tn;
import com.byazt.p399gv.C8075y;
import com.byazt.p468js.C8567dt;
import com.byazt.p468js.C8574w;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9397gn;
import com.byazt.p575oy.C9407ot;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11136po;
import com.byazt.xyy.C10864dt;
import com.byazt.xyy.C10865t;
import com.byazt.zjs.C11074a;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DEBUG_UI_NOTIFY, 2416})
public class EcMallWebView extends SSWebView {

    /* JADX INFO: renamed from: i */
    public C9397gn f41195i;

    /* JADX INFO: renamed from: mj */
    public InterfaceC7193i f41196mj;

    /* JADX INFO: renamed from: w */
    public final C7088k f41197w;

    public EcMallWebView(final Context context, C7088k c7088k, final int i) {
        super(context);
        this.f41197w = c7088k;
        C8075y.m36205vf(new Runnable() { // from class: com.byazt.ogx.EcMallWebView.1
            @Override // java.lang.Runnable
            public void run() {
                EcMallWebView.this.m43850vf(context, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m43850vf(Context context, int i) {
        this.f41195i = new C9397gn(context);
        final String strM54552vf = C11136po.m54552vf(i);
        this.f41196mj = new InterfaceC7193i() { // from class: com.byazt.ogx.EcMallWebView.2
            @Override // com.byazt.bfq.InterfaceC7193i
            /* JADX INFO: renamed from: a */
            public void mo29482a() {
            }

            @Override // com.byazt.bfq.InterfaceC7193i
            /* JADX INFO: renamed from: vf */
            public void mo29483vf() {
            }

            @Override // com.byazt.bfq.InterfaceC7193i
            /* JADX INFO: renamed from: vf */
            public void mo29484vf(int i2) {
                if (EcMallWebView.this.f41197w != null) {
                    C11074a c11074a = (C11074a) C9407ot.m44698vf(EcMallWebView.this.f41197w.mo28330ot(), C11074a.class);
                    if (c11074a != null) {
                        c11074a.m54026vf(2, null);
                    }
                } else {
                    C8826qa.m41136vf("EcMallWebView", "onSendReward failed meta null");
                }
                C8567dt.m39505vf(strM54552vf, EcMallWebView.this.f41197w);
            }
        };
        this.f41195i.m44518a(this).m44580vf(this.f41197w).m44519a(this.f41197w.mo28171dt()).m44528dt(this.f41197w.mo28488w_()).m44570t(i).m44545i(C11136po.m54545tn(this.f41197w)).m44592vf((SSWebView) this).m44595vf(strM54552vf).m44582vf(this.f41196mj).m44598vf(true);
        setWebViewClient(new C10864dt(context, this.f41195i, this.f41197w.mo28171dt(), new C8574w(this.f41197w, this).m39636a(true)));
        setWebChromeClient(new C10865t(this.f41195i));
        String strM28863y = C7115tn.m28863y(this.f41197w);
        if (TextUtils.isEmpty(strM28863y)) {
            strM28863y = this.f41197w.mo28513y();
        }
        if (TextUtils.isEmpty(strM28863y)) {
            return;
        }
        loadUrl(strM28863y);
    }

    @Override // com.byazt.p827zz.BizWebView, android.view.View, com.byazt.p542nh.InterfaceC9139dt
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        C9397gn c9397gn = this.f41195i;
        if (c9397gn != null) {
            c9397gn.m44631z(z);
        }
    }
}
