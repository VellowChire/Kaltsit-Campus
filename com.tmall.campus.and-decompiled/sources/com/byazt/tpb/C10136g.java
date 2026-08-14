package com.byazt.tpb;

import android.app.Activity;
import android.text.TextUtils;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7117vc;
import com.byazt.p271az.C7121ww;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.tpb.AbstractC10133a;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.tpb.g */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CURRENT_DOWNLOAD_INDEX, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C10136g extends AbstractC10142vf {

    /* JADX INFO: renamed from: cz */
    public String f45851cz;

    @Override // com.byazt.tpb.AbstractC10133a
    /* JADX INFO: renamed from: mj */
    public int mo34077mj() {
        return 5;
    }

    public C10136g(Activity activity, C7088k c7088k, C7117vc c7117vc) {
        super(activity, c7088k, c7117vc);
        C7121ww c7121wwM28368rd = this.f45822mj.m28368rd();
        if (c7121wwM28368rd != null) {
            this.f45851cz = c7121wwM28368rd.m28974vf();
        }
    }

    @Override // com.byazt.tpb.AbstractC10133a
    /* JADX INFO: renamed from: w */
    public boolean mo34078w() {
        String str = this.f45851cz;
        return (str == null || str.equals("0") || TextUtils.isEmpty(this.f45851cz)) ? false : true;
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
            jSONObject.put("red_pack_amount", this.f45851cz);
            boolean z = false;
            try {
                if (Double.parseDouble(this.f45851cz) != 0.0d) {
                    z = true;
                }
            } catch (NumberFormatException unused) {
            }
            jSONObject.put("is_display_unit", z);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        return jSONObject.toString();
    }
}
