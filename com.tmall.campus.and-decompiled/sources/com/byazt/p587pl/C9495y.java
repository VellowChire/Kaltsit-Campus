package com.byazt.p587pl;

import android.content.Context;
import android.os.Looper;
import android.view.View;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p537nb.C9093h;
import com.byazt.p537nb.C9098lg;
import com.byazt.p537nb.C9101qa;
import com.byazt.p537nb.InterfaceC9095jq;
import com.byazt.p575oy.C9400jq;
import com.byazt.p662ss.InterfaceC10003mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p703uo.AlertDialogC10249t;
import com.byazt.p815zl.C11095w;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.pl.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_REAL_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C9495y implements InterfaceC9095jq {

    /* JADX INFO: renamed from: a */
    public AbstractViewOnTouchListenerC8137t<View> f42476a;

    /* JADX INFO: renamed from: t */
    public AlertDialogC10249t.vf f42477t;

    /* JADX INFO: renamed from: vf */
    public Context f42478vf;

    @Override // com.byazt.p537nb.InterfaceC9095jq
    /* JADX INFO: renamed from: vf */
    public void mo27536vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, String str, C11095w.vf vfVar) {
    }

    public C9495y(Context context) {
        this.f42478vf = context;
    }

    /* JADX INFO: renamed from: vf */
    public void m45407vf(AlertDialogC10249t.vf vfVar) {
        this.f42477t = vfVar;
    }

    /* JADX INFO: renamed from: vf */
    public void m45408vf(final JSONObject jSONObject, final JSONObject jSONObject2, final InterfaceC10003mj interfaceC10003mj) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            m45405a(jSONObject, jSONObject2, interfaceC10003mj);
        } else {
            C9400jq.m44657w().post(new Runnable() { // from class: com.byazt.pl.y.1
                @Override // java.lang.Runnable
                public void run() {
                    C9495y.this.m45405a(jSONObject, jSONObject2, interfaceC10003mj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m45405a(JSONObject jSONObject, JSONObject jSONObject2, InterfaceC10003mj interfaceC10003mj) {
        C9098lg c9098lg = new C9098lg(this.f42478vf);
        C9093h c9093h = new C9093h();
        c9093h.m42645vf(this.f42478vf);
        c9098lg.m42674vf("ugen_download_dialog", c9093h);
        AbstractViewOnTouchListenerC8137t<View> abstractViewOnTouchListenerC8137tM42662vf = c9098lg.m42662vf(jSONObject);
        this.f42476a = abstractViewOnTouchListenerC8137tM42662vf;
        if (abstractViewOnTouchListenerC8137tM42662vf != null) {
            c9098lg.m42669vf(this);
            c9098lg.m42657a(jSONObject2);
        }
        if (interfaceC10003mj == null) {
            return;
        }
        AbstractViewOnTouchListenerC8137t<View> abstractViewOnTouchListenerC8137t = this.f42476a;
        if (abstractViewOnTouchListenerC8137t == null) {
            interfaceC10003mj.mo39931vf(-1, "UGenWidget is null");
        } else {
            interfaceC10003mj.mo39932vf(abstractViewOnTouchListenerC8137t);
        }
    }

    @Override // com.byazt.p537nb.InterfaceC9095jq
    /* JADX INFO: renamed from: vf */
    public void mo27537vf(C9101qa c9101qa, InterfaceC9095jq.a aVar, InterfaceC9095jq.vf vfVar) {
        JSONObject jSONObjectM42687t;
        if (c9101qa == null || this.f42477t == null) {
            return;
        }
        if (c9101qa.m42684a() != 1 || (jSONObjectM42687t = c9101qa.m42687t()) == null) {
        }
        String strOptString = jSONObjectM42687t.optString("type");
        strOptString.hashCode();
        switch (strOptString) {
            case "openAppPermission":
                this.f42477t.mo50103a(null);
                break;
            case "openAppFunctionDesc":
                this.f42477t.mo50105i(null);
                break;
            case "closeDialog":
                this.f42477t.mo50106t(null);
                break;
            case "downloadEvent":
                this.f42477t.mo50107vf(null);
                break;
            case "openAppPolicy":
                this.f42477t.mo50104dt(null);
                break;
        }
    }
}
