package com.byazt.p606qi;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.eoy.InterfaceC7667t;
import com.byazt.p271az.C7088k;
import com.byazt.p292bz.InterfaceC7306a;
import com.byazt.p292bz.InterfaceC7307vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p753wt.C10552vf;
import com.byazt.p817zn.C11124i;
import com.byazt.wuu.C10556t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.qi.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC7306a
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_RENDER_STALL, 73})
public class C9594i implements InterfaceC7667t {

    /* JADX INFO: renamed from: a */
    @InterfaceC7307vf(m30656vf = "material_meta")
    public C7088k f43098a;

    /* JADX INFO: renamed from: dt */
    @InterfaceC7307vf(m30656vf = "registration_popup_listener")
    public C11124i.vf f43099dt;

    /* JADX INFO: renamed from: i */
    @InterfaceC7307vf(m30656vf = "app_manage_model")
    public String f43100i;

    /* JADX INFO: renamed from: mj */
    @InterfaceC7307vf(m30656vf = "deny_event")
    public String f43101mj;

    /* JADX INFO: renamed from: t */
    @InterfaceC7307vf(m30656vf = MediationConstant.EXTRA_ADID)
    public String f43102t;

    /* JADX INFO: renamed from: vf */
    @InterfaceC7307vf(m30656vf = AtomString.ATOM_EXT_context)
    public Context f43103vf;

    /* JADX INFO: renamed from: w */
    @InterfaceC7307vf(m30656vf = "confirm_event")
    public String f43104w;

    /* JADX INFO: renamed from: y */
    @InterfaceC7307vf(m30656vf = "cancel_event")
    public String f43105y;

    @Override // com.byazt.eoy.InterfaceC7667t
    /* JADX INFO: renamed from: vf */
    public boolean mo33290vf(Map<String, Object> map, Map<String, Object> map2, C10552vf c10552vf) {
        C11124i.m54386vf(this.f43102t, m46023vf());
        TTDelegateActivity.m55489vf(this.f43103vf, this.f43102t, this.f43100i, this.f43098a);
        c10552vf.m51536vf(map2);
        return true;
    }

    /* JADX INFO: renamed from: vf */
    private C11124i.vf m46023vf() {
        return new C11124i.vf() { // from class: com.byazt.qi.i.1
            @Override // com.byazt.p817zn.C11124i.vf
            /* JADX INFO: renamed from: vf */
            public void mo29387vf() {
                if (C9594i.this.f43099dt == null) {
                    return;
                }
                C9594i.this.f43099dt.mo29387vf();
                C9594i c9594i = C9594i.this;
                c9594i.m46026vf(c9594i.f43104w);
            }

            @Override // com.byazt.p817zn.C11124i.vf
            /* JADX INFO: renamed from: a */
            public void mo29385a() {
                if (C9594i.this.f43099dt == null) {
                    return;
                }
                C9594i.this.f43099dt.mo29385a();
                C9594i c9594i = C9594i.this;
                c9594i.m46026vf(c9594i.f43101mj);
            }

            @Override // com.byazt.p817zn.C11124i.vf
            /* JADX INFO: renamed from: t */
            public void mo29386t() {
                if (C9594i.this.f43099dt == null) {
                    return;
                }
                C9594i.this.f43099dt.mo29386t();
                C9594i c9594i = C9594i.this;
                c9594i.m46026vf(c9594i.f43105y);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m46026vf(String str) {
        if (this.f43098a == null || TextUtils.isEmpty(str)) {
            return;
        }
        HashMap map = new HashMap();
        map.put("material_meta", this.f43098a);
        map.put(AtomString.ATOM_EXT_context, this.f43103vf);
        C10556t.m51584vf(str, this.f43098a.m28288ll(), map);
    }
}
