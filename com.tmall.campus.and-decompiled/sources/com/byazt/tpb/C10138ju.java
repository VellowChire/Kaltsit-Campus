package com.byazt.tpb;

import android.app.Activity;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7116u;
import com.byazt.p271az.C7117vc;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.tpb.AbstractC10133a;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.tpb.ju */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CURRENT_DOWNLOAD_INDEX, 3})
public class C10138ju extends AbstractC10142vf {

    /* JADX INFO: renamed from: cz */
    public AbstractC10142vf f45859cz;

    public C10138ju(Activity activity, C7088k c7088k) {
        super(activity, c7088k);
    }

    @Override // com.byazt.tpb.AbstractC10142vf, com.byazt.tpb.AbstractC10133a
    /* JADX INFO: renamed from: a */
    public AbstractC10133a.vf mo49466a(AbstractC10135fo abstractC10135fo) {
        ArrayList<C7117vc> arrayListM28871c = C7116u.m28871c(this.f45822mj);
        if (arrayListM28871c == null) {
            return new AbstractC10133a.vf(false, 0, "");
        }
        for (C7117vc c7117vc : arrayListM28871c) {
            switch (c7117vc.m28910t()) {
                case 1:
                    this.f45859cz = new C10139l(this.f45824y, this.f45822mj, c7117vc);
                    break;
                case 2:
                    this.f45859cz = new C10145z(this.f45824y, this.f45822mj, c7117vc);
                    break;
                case 3:
                    this.f45859cz = new C10143w(this.f45824y, this.f45822mj, c7117vc);
                    break;
                case 4:
                    this.f45859cz = new C10140mj(this.f45824y, this.f45822mj, c7117vc);
                    break;
                case 5:
                    this.f45859cz = new C10136g(this.f45824y, this.f45822mj, c7117vc);
                    break;
                case 6:
                    this.f45859cz = new C10134dt(this.f45824y, this.f45822mj, c7117vc);
                    break;
            }
            AbstractC10142vf abstractC10142vf = this.f45859cz;
            if (abstractC10142vf != null) {
                abstractC10142vf.m49487vf(this.f45867t);
                this.f45859cz.m49486vf(this.f45868vf);
                this.f45859cz.m49482a(this.f45864a);
                this.f45859cz.m49483a(this.f45865dt);
                this.f45859cz.m49470t(this.f45820l);
                this.f45859cz.m49468dt(this.f45825z);
                this.f45859cz.m49485t(this.f45869w);
                this.f45859cz.m49484dt(this.f45866i);
                this.f45859cz.m49475vf(this.f45823qa);
                this.f45859cz.mo34076a(m49476y());
                AbstractC10133a.vf vfVarMo49466a = this.f45859cz.mo49466a(abstractC10135fo);
                if (vfVarMo49466a.m49480t()) {
                    return vfVarMo49466a;
                }
            }
        }
        return new AbstractC10133a.vf(false, 0, "");
    }

    @Override // com.byazt.tpb.AbstractC10133a
    /* JADX INFO: renamed from: a */
    public void mo34076a(String str) {
        super.mo34076a(str);
        AbstractC10142vf abstractC10142vf = this.f45859cz;
        if (abstractC10142vf == null) {
            return;
        }
        abstractC10142vf.mo34076a(str);
    }

    @Override // com.byazt.tpb.AbstractC10133a
    /* JADX INFO: renamed from: vf */
    public String mo34073vf() {
        AbstractC10142vf abstractC10142vf = this.f45859cz;
        if (abstractC10142vf == null) {
            return null;
        }
        String strMo34073vf = abstractC10142vf.mo34073vf();
        try {
            JSONObject jSONObject = new JSONObject(strMo34073vf);
            jSONObject.put("is_need_click", this.f45866i);
            return jSONObject.toString();
        } catch (JSONException unused) {
            return strMo34073vf;
        }
    }
}
