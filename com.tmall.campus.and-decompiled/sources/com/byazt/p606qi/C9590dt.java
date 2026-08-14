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

/* JADX INFO: renamed from: com.byazt.qi.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC7306a
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_RENDER_STALL, 71})
public class C9590dt implements InterfaceC7667t {

    /* JADX INFO: renamed from: a */
    @InterfaceC7307vf(m30656vf = "material_meta")
    public C7088k f43020a;

    /* JADX INFO: renamed from: dt */
    @InterfaceC7307vf(m30656vf = "privacy_popup_listener")
    public C11124i.vf f43021dt;

    /* JADX INFO: renamed from: i */
    @InterfaceC7307vf(m30656vf = "app_manage_model")
    public String f43022i;

    /* JADX INFO: renamed from: mj */
    @InterfaceC7307vf(m30656vf = "deny_event")
    public String f43023mj;

    /* JADX INFO: renamed from: t */
    @InterfaceC7307vf(m30656vf = MediationConstant.EXTRA_ADID)
    public String f43024t;

    /* JADX INFO: renamed from: vf */
    @InterfaceC7307vf(m30656vf = AtomString.ATOM_EXT_context)
    public Context f43025vf;

    /* JADX INFO: renamed from: w */
    @InterfaceC7307vf(m30656vf = "confirm_event")
    public String f43026w;

    /* JADX INFO: renamed from: y */
    @InterfaceC7307vf(m30656vf = "cancel_event")
    public String f43027y;

    @Override // com.byazt.eoy.InterfaceC7667t
    /* JADX INFO: renamed from: vf */
    public boolean mo33290vf(Map<String, Object> map, Map<String, Object> map2, C10552vf c10552vf) {
        C11124i.m54386vf(this.f43024t, m45972vf());
        TTDelegateActivity.m55463a(this.f43025vf, this.f43024t, this.f43022i);
        c10552vf.m51536vf(map2);
        return true;
    }

    /* JADX INFO: renamed from: vf */
    private C11124i.vf m45972vf() {
        return new C11124i.vf() { // from class: com.byazt.qi.dt.1
            @Override // com.byazt.p817zn.C11124i.vf
            /* JADX INFO: renamed from: vf */
            public void mo29387vf() {
                if (C9590dt.this.f43021dt == null) {
                    return;
                }
                C9590dt.this.f43021dt.mo29387vf();
                C9590dt c9590dt = C9590dt.this;
                c9590dt.m45975vf(c9590dt.f43026w);
            }

            @Override // com.byazt.p817zn.C11124i.vf
            /* JADX INFO: renamed from: a */
            public void mo29385a() {
                if (C9590dt.this.f43021dt == null) {
                    return;
                }
                C9590dt.this.f43021dt.mo29385a();
                C9590dt c9590dt = C9590dt.this;
                c9590dt.m45975vf(c9590dt.f43023mj);
            }

            @Override // com.byazt.p817zn.C11124i.vf
            /* JADX INFO: renamed from: t */
            public void mo29386t() {
                if (C9590dt.this.f43021dt == null) {
                    return;
                }
                C9590dt.this.f43021dt.mo29386t();
                C9590dt c9590dt = C9590dt.this;
                c9590dt.m45975vf(c9590dt.f43027y);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m45975vf(String str) {
        if (this.f43020a == null || TextUtils.isEmpty(str)) {
            return;
        }
        HashMap map = new HashMap();
        map.put("material_meta", this.f43020a);
        map.put(AtomString.ATOM_EXT_context, this.f43025vf);
        C10556t.m51584vf(str, this.f43020a.m28288ll(), map);
    }
}
