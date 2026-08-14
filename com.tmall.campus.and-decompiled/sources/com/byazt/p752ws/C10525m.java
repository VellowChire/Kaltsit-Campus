package com.byazt.p752ws;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.lra.C8857vf;
import com.byazt.p271az.C7088k;
import com.byazt.p278bf.C7178y;
import com.byazt.p429ia.AbstractC8219i;
import com.byazt.p429ia.C8213cz;
import com.byazt.p429ia.C8232w;
import com.byazt.p521mh.InterfaceC8942vf;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9397gn;
import com.byazt.p575oy.C9416vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p759wz.AbstractC10633vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ws.m */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.VALUE_CLICK_AREA_OTHER, MediaPlayer.MEDIA_PLAYER_OPTION_FEED_PACKET_UNTIL_EMPTY})
public class C10525m extends AbstractC8219i<JSONObject, JSONObject> {

    /* JADX INFO: renamed from: vf */
    public C9397gn f48010vf;

    /* JADX INFO: renamed from: vf */
    public static void m51457vf(C8213cz c8213cz, C9397gn c9397gn) {
        c8213cz.m37276vf("sendMaterialMeta", (AbstractC8219i<?, ?>) new C10525m(c9397gn));
    }

    public C10525m(C9397gn c9397gn) {
        this.f48010vf = c9397gn;
    }

    @Override // com.byazt.p429ia.AbstractC8219i
    @Nullable
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public JSONObject mo34650vf(@NonNull JSONObject jSONObject, @NonNull C8232w c8232w) throws Exception {
        boolean zM44524a;
        C7088k c7088kM44827vf = C9416vf.m44827vf(jSONObject.optJSONObject("creative"));
        C9397gn c9397gn = this.f48010vf;
        if (c9397gn != null && c7088kM44827vf != null) {
            c9397gn.m44573t(c7088kM44827vf);
        }
        C9397gn c9397gn2 = this.f48010vf;
        if (c9397gn2 != null) {
            zM44524a = c9397gn2.m44524a(c7088kM44827vf);
            if (c7088kM44827vf != null && c7088kM44827vf.mo28209g() == 4) {
                final String strMo28171dt = c7088kM44827vf.mo28171dt();
                if (this.f48010vf.m44558mj(strMo28171dt) == null) {
                    AbstractC10633vf abstractC10633vfM29416vf = C7178y.m29416vf(C9390c.getContext(), c7088kM44827vf, this.f48010vf.m44629yz());
                    abstractC10633vfM29416vf.mo41819vf(new InterfaceC8942vf() { // from class: com.byazt.ws.m.1
                        @Override // com.byazt.p521mh.InterfaceC8942vf
                        /* JADX INFO: renamed from: vf */
                        public void mo29633vf() {
                            C8857vf.m41245vf(strMo28171dt);
                        }

                        @Override // com.byazt.p521mh.InterfaceC8942vf
                        /* JADX INFO: renamed from: vf */
                        public void mo29634vf(long j, long j2, String str, String str2) {
                            C8857vf.m41246vf(strMo28171dt, j, j2);
                        }

                        @Override // com.byazt.p521mh.InterfaceC8942vf
                        /* JADX INFO: renamed from: a */
                        public void mo29631a(long j, long j2, String str, String str2) {
                            C8857vf.m41242a(strMo28171dt, j, j2);
                        }

                        @Override // com.byazt.p521mh.InterfaceC8942vf
                        /* JADX INFO: renamed from: t */
                        public void mo29632t(long j, long j2, String str, String str2) {
                            C8857vf.m41244t(strMo28171dt, j, j2);
                        }

                        @Override // com.byazt.p521mh.InterfaceC8942vf
                        /* JADX INFO: renamed from: vf */
                        public void mo29635vf(long j, String str, String str2) {
                            C8857vf.m41241a(strMo28171dt);
                        }

                        @Override // com.byazt.p521mh.InterfaceC8942vf
                        /* JADX INFO: renamed from: vf */
                        public void mo29636vf(String str, String str2) {
                            C8857vf.m41243t(strMo28171dt);
                        }
                    });
                    this.f48010vf.m44613vf(strMo28171dt, abstractC10633vfM29416vf);
                }
            }
        } else {
            zM44524a = false;
        }
        JSONObject jSONObject2 = new JSONObject();
        if (zM44524a) {
            jSONObject2.put("code", 0);
            jSONObject2.put("msg", "success");
        } else {
            jSONObject2.put("code", 11);
            jSONObject2.put("msg", "show 7 factors failed");
        }
        return jSONObject2;
    }
}
