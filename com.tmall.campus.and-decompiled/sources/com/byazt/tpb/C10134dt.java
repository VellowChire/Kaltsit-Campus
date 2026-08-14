package com.byazt.tpb;

import android.app.Activity;
import android.text.TextUtils;
import com.anythink.core.common.p117d.C4556f;
import com.anythink.core.common.p119f.C4590o;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7117vc;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.tpb.AbstractC10133a;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.tpb.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CURRENT_DOWNLOAD_INDEX, 71})
public class C10134dt extends AbstractC10142vf {

    /* JADX INFO: renamed from: c */
    public String f45847c;

    /* JADX INFO: renamed from: cz */
    public int f45848cz;

    /* JADX INFO: renamed from: jq */
    public int f45849jq;

    /* JADX INFO: renamed from: tn */
    public String f45850tn;

    @Override // com.byazt.tpb.AbstractC10133a
    /* JADX INFO: renamed from: mj */
    public int mo34077mj() {
        return 6;
    }

    public C10134dt(Activity activity, C7088k c7088k, C7117vc c7117vc) {
        JSONObject jSONObjectOptJSONObject;
        super(activity, c7088k, c7117vc);
        JSONObject jSONObjectM28907a = c7117vc.m28907a();
        if (jSONObjectM28907a == null || (jSONObjectOptJSONObject = jSONObjectM28907a.optJSONObject("coupon")) == null) {
            return;
        }
        this.f45848cz = jSONObjectOptJSONObject.optInt("amount");
        this.f45849jq = jSONObjectOptJSONObject.optInt("threshold");
        this.f45850tn = jSONObjectOptJSONObject.optString(C4556f.f11233a);
        this.f45847c = jSONObjectOptJSONObject.optString(C4590o.a.f12154g);
    }

    @Override // com.byazt.tpb.AbstractC10133a
    /* JADX INFO: renamed from: w */
    public boolean mo34078w() {
        return (this.f45848cz == 0 || this.f45849jq == 0) ? false : true;
    }

    @Override // com.byazt.tpb.AbstractC10142vf, com.byazt.tpb.AbstractC10133a
    /* JADX INFO: renamed from: a */
    public AbstractC10133a.vf mo49466a(AbstractC10135fo abstractC10135fo) {
        return m49469t(abstractC10135fo);
    }

    @Override // com.byazt.tpb.AbstractC10133a
    /* JADX INFO: renamed from: vf */
    public String mo34073vf() {
        String str;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("amount", this.f45848cz);
            jSONObject.put("threshold", "满" + this.f45849jq + "元可用");
            if (TextUtils.isEmpty(this.f45850tn)) {
                if (TextUtils.isEmpty(this.f45847c)) {
                    str = "领取当日起30分钟内有效";
                } else {
                    str = "有效期至" + this.f45847c;
                }
            } else if (TextUtils.isEmpty(this.f45847c)) {
                str = "有效期至" + this.f45850tn;
            } else {
                str = "有效期" + this.f45850tn + "至" + this.f45847c;
            }
            jSONObject.put(C4556f.f11233a, this.f45850tn);
            jSONObject.put("expire_text", str);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        return jSONObject.toString();
    }
}
