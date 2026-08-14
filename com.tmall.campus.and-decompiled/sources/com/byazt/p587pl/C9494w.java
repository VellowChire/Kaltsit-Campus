package com.byazt.p587pl;

import android.content.Context;
import com.byazt.p373fp.InterfaceC7865dt;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p505ln.C8825pw;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.pl.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_REAL_TIME, 80})
public class C9494w implements InterfaceC7865dt.vf {

    /* JADX INFO: renamed from: a */
    public AbstractViewOnTouchListenerC8137t f42472a;

    /* JADX INFO: renamed from: vf */
    public C8825pw f42473vf;

    public C9494w(Context context, AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t) {
        this.f42473vf = new C8825pw(context, 1, C9420y.m44864qa().m44888dt());
        this.f42472a = abstractViewOnTouchListenerC8137t;
    }

    /* JADX INFO: renamed from: t */
    private int m45404t() {
        JSONObject jSONObjectM36676fo;
        AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t = this.f42472a;
        if (abstractViewOnTouchListenerC8137t == null || (jSONObjectM36676fo = abstractViewOnTouchListenerC8137t.m36676fo()) == null) {
            return 0;
        }
        return jSONObjectM36676fo.optInt("meta_hashcode", 0);
    }

    @Override // com.byazt.p373fp.InterfaceC7865dt.vf
    /* JADX INFO: renamed from: vf */
    public void mo34676vf() {
        C8825pw c8825pw = this.f42473vf;
        if (c8825pw != null) {
            c8825pw.m41115vf(m45404t());
        }
    }

    @Override // com.byazt.p373fp.InterfaceC7865dt.vf
    /* JADX INFO: renamed from: a */
    public void mo34675a() {
        C8825pw c8825pw = this.f42473vf;
        if (c8825pw != null) {
            c8825pw.m41101a(m45404t());
        }
    }

    @Override // com.byazt.p373fp.InterfaceC7865dt.vf
    /* JADX INFO: renamed from: vf */
    public void mo34677vf(float f) {
        C8825pw c8825pw = this.f42473vf;
        if (c8825pw != null) {
            c8825pw.m41108vf(f);
        }
    }

    @Override // com.byazt.p373fp.InterfaceC7865dt.vf
    /* JADX INFO: renamed from: vf */
    public void mo34678vf(final InterfaceC7865dt.a aVar) {
        C8825pw c8825pw = this.f42473vf;
        if (c8825pw != null) {
            c8825pw.m41111vf(new C8825pw.vf() { // from class: com.byazt.pl.w.1
                @Override // com.byazt.p505ln.C8825pw.vf
                /* JADX INFO: renamed from: vf */
                public void mo29568vf(int i) {
                    InterfaceC7865dt.a aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.mo34674vf(i);
                    }
                }
            });
        }
    }
}
