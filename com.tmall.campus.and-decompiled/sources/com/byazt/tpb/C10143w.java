package com.byazt.tpb;

import android.app.Activity;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7117vc;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p703uo.DialogC10251w;
import com.byazt.tpb.AbstractC10133a;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.tpb.w */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CURRENT_DOWNLOAD_INDEX, 80})
public class C10143w extends AbstractC10142vf {

    /* JADX INFO: renamed from: cz */
    public int f45870cz;

    /* JADX INFO: renamed from: jq */
    public int f45871jq;

    @Override // com.byazt.tpb.AbstractC10133a
    /* JADX INFO: renamed from: mj */
    public int mo34077mj() {
        return 3;
    }

    @Override // com.byazt.tpb.AbstractC10133a
    /* JADX INFO: renamed from: vf */
    public void mo49473vf(DialogC10251w dialogC10251w) {
    }

    public C10143w(Activity activity, C7088k c7088k, C7117vc c7117vc) {
        JSONObject jSONObjectM28907a;
        super(activity, c7088k, c7117vc);
        C7117vc c7117vc2 = this.f45817g;
        if (c7117vc2 == null || (jSONObjectM28907a = c7117vc2.m28907a()) == null) {
            return;
        }
        this.f45870cz = jSONObjectM28907a.optInt("reduce_time");
        this.f45871jq = jSONObjectM28907a.optInt("reduce_duration");
    }

    @Override // com.byazt.tpb.AbstractC10133a
    /* JADX INFO: renamed from: w */
    public boolean mo34078w() {
        int i;
        C7117vc c7117vc = this.f45817g;
        return (c7117vc == null || !c7117vc.m28913w()) && this.f45870cz > 0 && (i = this.f45871jq) > 0 && this.f45864a < i;
    }

    @Override // com.byazt.tpb.AbstractC10142vf, com.byazt.tpb.AbstractC10133a
    /* JADX INFO: renamed from: a */
    public AbstractC10133a.vf mo49466a(AbstractC10135fo abstractC10135fo) {
        return m49469t(abstractC10135fo);
    }

    @Override // com.byazt.tpb.AbstractC10133a
    /* JADX INFO: renamed from: dt */
    public void mo49467dt(AbstractC10135fo abstractC10135fo) {
        if (abstractC10135fo != null) {
            abstractC10135fo.mo30499vf(this.f45870cz);
        }
        this.f45817g.m28912vf(true);
        if (abstractC10135fo != null) {
            abstractC10135fo.mo30361vf();
        }
    }

    @Override // com.byazt.tpb.AbstractC10133a
    /* JADX INFO: renamed from: vf */
    public String mo34073vf() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("alert_title", "恭喜获得加速特权");
            jSONObject.put("reduce_time", this.f45870cz + "s");
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        return jSONObject.toString();
    }
}
