package com.byazt.tpb;

import android.app.Activity;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7117vc;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.tpb.AbstractC10133a;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.tpb.mj */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CURRENT_DOWNLOAD_INDEX, 120})
public class C10140mj extends AbstractC10142vf {
    @Override // com.byazt.tpb.AbstractC10133a
    /* JADX INFO: renamed from: mj */
    public int mo34077mj() {
        return 4;
    }

    public C10140mj(Activity activity, C7088k c7088k, C7117vc c7117vc) {
        super(activity, c7088k, c7117vc);
    }

    @Override // com.byazt.tpb.AbstractC10133a
    /* JADX INFO: renamed from: w */
    public boolean mo34078w() {
        return this.f45869w;
    }

    @Override // com.byazt.tpb.AbstractC10142vf, com.byazt.tpb.AbstractC10133a
    /* JADX INFO: renamed from: a */
    public AbstractC10133a.vf mo49466a(AbstractC10135fo abstractC10135fo) {
        return m49469t(abstractC10135fo);
    }

    @Override // com.byazt.tpb.AbstractC10133a
    /* JADX INFO: renamed from: vf */
    public String mo34073vf() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("alert_title", "参与互动可以领取福利");
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        return jSONObject.toString();
    }
}
