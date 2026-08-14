package com.byazt.p587pl;

import com.byazt.p269ax.AbstractC7055a;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p516mc.InterfaceC8897a;
import com.byazt.p516mc.InterfaceC8900t;
import com.byazt.p537nb.C9101qa;
import com.byazt.p537nb.InterfaceC9095jq;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p678tk.C10124t;
import com.byazt.p678tk.C10125vf;
import com.byazt.p678tk.EnumC10123a;
import com.byazt.p753wt.C10551a;
import com.byazt.p753wt.C10552vf;
import com.byazt.wuu.C10556t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.pl.g */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_REAL_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C9489g extends AbstractC7055a {

    /* JADX INFO: renamed from: w */
    public volatile vf f42397w;

    public C9489g(InterfaceC9095jq interfaceC9095jq) {
        super(interfaceC9095jq);
    }

    @Override // com.byazt.p269ax.AbstractC7055a
    /* JADX INFO: renamed from: t */
    public void mo27535t(C9101qa c9101qa, InterfaceC9095jq.a aVar, InterfaceC9095jq.vf vfVar) {
        if (this.f42397w == null) {
            this.f42397w = m45379a();
        }
        this.f42397w.m45388vf(c9101qa);
        this.f42397w.m45386vf(aVar);
        this.f42397w.m45387vf(vfVar);
        JSONObject jSONObjectM42687t = c9101qa.m42687t();
        if (jSONObjectM42687t == null) {
            return;
        }
        C10556t.m51586vf(jSONObjectM42687t.optString("type"), (JSONObject) null, (Map<String, Object>) null, new InterfaceC8900t() { // from class: com.byazt.pl.g.1
            @Override // com.byazt.p516mc.InterfaceC8900t
            /* JADX INFO: renamed from: vf */
            public void mo41551vf(C10551a c10551a) {
            }

            @Override // com.byazt.p516mc.InterfaceC8900t
            /* JADX INFO: renamed from: vf */
            public void mo41552vf(C10552vf c10552vf) {
                C9489g.this.m45383vf(c10552vf);
            }
        }, this.f28767dt);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m45383vf(C10552vf c10552vf) {
        if (this.f28768i) {
            return;
        }
        vf vfVarM45379a = m45379a();
        vfVarM45379a.m45388vf(m45384vf(vfVarM45379a.f42401t, c10552vf));
        c10552vf.m51533vf(vfVarM45379a);
    }

    /* JADX INFO: renamed from: vf */
    public C9101qa m45384vf(C9101qa c9101qa, C10552vf c10552vf) {
        C10125vf c10125vf;
        if (c9101qa == null || c10552vf == null) {
            return c9101qa;
        }
        C9101qa c9101qa2 = new C9101qa();
        AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137tM42688vf = c9101qa.m42688vf();
        if (abstractViewOnTouchListenerC8137tM42688vf == null) {
            return c9101qa;
        }
        c9101qa2.m42689vf(c9101qa.m42684a());
        C10125vf c10125vfM51540y = c10552vf.m51540y();
        JSONObject jSONObjectM45380vf = m45380vf(abstractViewOnTouchListenerC8137tM42688vf, c9101qa2, c10125vfM51540y);
        C10124t c10124tM49303vf = EnumC10123a.INSTANCE.m49303vf(c10552vf.m51528dt());
        List<C10125vf> listM49313vf = c10124tM49303vf.m49313vf(c10125vfM51540y, abstractViewOnTouchListenerC8137tM42688vf.m36676fo(), new HashMap());
        c9101qa2.m42692vf(jSONObjectM45380vf);
        if (!listM49313vf.isEmpty()) {
            C10125vf c10125vf2 = listM49313vf.get(0);
            if (c10125vf2 == null) {
                return c9101qa2;
            }
            C9101qa c9101qa3 = new C9101qa();
            c9101qa3.m42692vf(m45380vf(abstractViewOnTouchListenerC8137tM42688vf, c9101qa3, c10125vf2));
            c9101qa3.m42690vf(abstractViewOnTouchListenerC8137tM42688vf);
            c9101qa2.m42691vf(c9101qa3);
        }
        List<C10125vf> listM49309a = c10124tM49303vf.m49309a(c10125vfM51540y, abstractViewOnTouchListenerC8137tM42688vf.m36676fo(), new HashMap());
        if (listM49309a.isEmpty() || (c10125vf = listM49309a.get(0)) == null) {
            return c9101qa2;
        }
        C9101qa c9101qa4 = new C9101qa();
        c9101qa4.m42692vf(m45380vf(abstractViewOnTouchListenerC8137tM42688vf, c9101qa4, c10125vf));
        c9101qa4.m42690vf(abstractViewOnTouchListenerC8137tM42688vf);
        c9101qa2.m42685a(c9101qa4);
        return c9101qa2;
    }

    /* JADX INFO: renamed from: vf */
    private JSONObject m45380vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, C9101qa c9101qa, C10125vf c10125vf) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (c10125vf == null) {
                return jSONObject;
            }
            Map<String, String> mapM49323w = c10125vf.m49323w();
            String strM49321vf = c10125vf.m49321vf();
            c9101qa.m42690vf(abstractViewOnTouchListenerC8137t);
            jSONObject.put("type", strM49321vf);
            if (mapM49323w != null && !mapM49323w.isEmpty()) {
                for (Map.Entry<String, String> entry : mapM49323w.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            }
            return jSONObject;
        } catch (JSONException unused) {
            return new JSONObject();
        }
    }

    /* JADX INFO: renamed from: a */
    private vf m45379a() {
        if (this.f42397w != null) {
            return this.f42397w;
        }
        synchronized (vf.class) {
            try {
                if (this.f42397w != null) {
                    return this.f42397w;
                }
                this.f42397w = new vf();
                return this.f42397w;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: com.byazt.pl.g$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_REAL_TIME, 147})
    public class vf implements InterfaceC8897a {

        /* JADX INFO: renamed from: dt */
        public InterfaceC9095jq.a f42400dt;

        /* JADX INFO: renamed from: t */
        public C9101qa f42401t;

        /* JADX INFO: renamed from: vf */
        public InterfaceC9095jq.vf f42402vf;

        public vf() {
        }

        /* JADX INFO: renamed from: vf */
        public void m45388vf(C9101qa c9101qa) {
            this.f42401t = c9101qa;
        }

        /* JADX INFO: renamed from: vf */
        public void m45386vf(InterfaceC9095jq.a aVar) {
            this.f42400dt = aVar;
        }

        /* JADX INFO: renamed from: vf */
        public void m45387vf(InterfaceC9095jq.vf vfVar) {
            this.f42402vf = vfVar;
        }

        @Override // com.byazt.p516mc.InterfaceC8897a
        /* JADX INFO: renamed from: vf */
        public void mo41546vf() {
            C9489g.this.m27533a(this.f42401t, this.f42400dt, this.f42402vf);
        }
    }
}
