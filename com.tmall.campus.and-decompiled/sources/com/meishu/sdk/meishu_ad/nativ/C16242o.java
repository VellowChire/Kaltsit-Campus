package com.meishu.sdk.meishu_ad.nativ;

import android.media.MediaPlayer;
import com.meishu.sdk.C15841R;
import com.meishu.sdk.activity.C15897a;
import com.meishu.sdk.core.p1175ad.recycler.RecylcerAdInteractionListener;
import com.meishu.sdk.core.safe.C16032h;
import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.core.utils.C16088i0;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.meishu_ad.C16276v;
import com.meishu.sdk.meishu_ad.nativ.NormalMediaView;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.nativ.o */
/* JADX INFO: compiled from: NormalMediaView.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16242o extends C16032h {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ NormalMediaView f60722a;

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.nativ.o$a */
    /* JADX INFO: compiled from: NormalMediaView.java */
    public class a extends RunnableC16036l {
        public a() {
        }

        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            InterfaceC16228a interfaceC16228a;
            NormalMediaView normalMediaView = C16242o.this.f60722a;
            if (!normalMediaView.f60618F && (interfaceC16228a = normalMediaView.f60617E) != null) {
                interfaceC16228a.onADExposure();
            }
            RecylcerAdInteractionListener recylcerAdInteractionListener = C16242o.this.f60722a.f60628P;
            if (recylcerAdInteractionListener != null) {
                recylcerAdInteractionListener.onAdExposure();
            }
        }
    }

    public C16242o(NormalMediaView normalMediaView) {
        this.f60722a = normalMediaView;
    }

    @Override // com.meishu.sdk.core.safe.C16032h
    /* JADX INFO: renamed from: a */
    public void mo71783a(MediaPlayer mediaPlayer) {
        String str = this.f60722a.f60636a;
        StringBuilder sbM71655a = C15897a.m71655a("MediaPlayer.onPrepared ");
        sbM71655a.append(this.f60722a.f60655s);
        sbM71655a.append(TextNode.PADDING_TEXT);
        sbM71655a.append(this.f60722a.hashCode());
        LogUtil.m71801d(str, sbM71655a.toString());
        this.f60722a.f60655s = true;
        NormalMediaView normalMediaView = this.f60722a;
        if (!normalMediaView.f60654r && normalMediaView.f60650n) {
            normalMediaView.f60654r = true;
            this.f60722a.f60638b.post(new a());
        }
        mediaPlayer.setVideoScalingMode(2);
        NormalMediaView normalMediaView2 = this.f60722a;
        if (normalMediaView2.f60652p == 1) {
            mediaPlayer.start();
            this.f60722a.m72097i();
            NormalMediaView normalMediaView3 = this.f60722a;
            if (normalMediaView3.f60615C != null && !normalMediaView3.f60633U) {
                normalMediaView3.f60633U = true;
                this.f60722a.f60615C.onVideoStart();
            }
        } else {
            try {
                normalMediaView2.m72087a(normalMediaView2.f60640d, 0);
                normalMediaView2.m72087a(normalMediaView2.f60641e, normalMediaView2.f60638b.getDuration());
                normalMediaView2.f60642f.setProgress(0);
                if (normalMediaView2.f60624L.hasMessages(1)) {
                    normalMediaView2.f60624L.removeMessages(1);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        this.f60722a.f60639c.m71670b(C15841R.id.ms_progress_loading).m71672d(8);
        NormalMediaView.InterfaceC16227d interfaceC16227d = this.f60722a.f60637a0;
        if (interfaceC16227d != null) {
            C16276v.f.a aVar = (C16276v.f.a) interfaceC16227d;
            C16276v.this.f60882p = System.currentTimeMillis();
            C16233f c16233f = C16276v.f.this.f60918b;
            c16233f.setMonitorUrl(C16088i0.m71916b(c16233f.getMonitorUrl(), C16276v.this.m72162a()));
            C16276v.f.this.f60920d.m72124b(true);
        }
        InterfaceC16232e interfaceC16232e = this.f60722a.f60615C;
        if (interfaceC16232e != null) {
            interfaceC16232e.onVideoLoaded();
        }
        this.f60722a.m72091c();
    }
}
