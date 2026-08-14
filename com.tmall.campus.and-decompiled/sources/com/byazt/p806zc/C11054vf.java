package com.byazt.p806zc;

import android.content.Context;
import android.view.View;
import com.byazt.p271az.C7072e;
import com.byazt.p271az.C7076fo;
import com.byazt.p271az.C7088k;
import com.byazt.p370fm.InterfaceC7838t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p698uh.C10216t;
import com.byazt.p817zn.C11112ab;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.zc.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SET_LIVE_ABR_CHECK_ENHANCE, 16})
public class C11054vf extends AbstractC11050a {

    /* JADX INFO: renamed from: i */
    public InterfaceC7838t f50705i;

    /* JADX INFO: renamed from: w */
    public int f50706w;

    public C11054vf() {
    }

    public C11054vf(C7088k c7088k, Context context) {
        this.f46204vf = c7088k;
        this.f46201a = context;
    }

    /* JADX INFO: renamed from: vf */
    public void m53970vf(InterfaceC7838t interfaceC7838t) {
        this.f50705i = interfaceC7838t;
    }

    /* JADX INFO: renamed from: vf */
    public void m53969vf(int i) {
        this.f50706w = i;
    }

    @Override // com.byazt.p698uh.AbstractC10217vf
    /* JADX INFO: renamed from: vf */
    public void mo49876vf(View view) {
        this.f46202dt = view;
    }

    @Override // com.byazt.p698uh.AbstractC10217vf
    /* JADX INFO: renamed from: vf */
    public int mo36836vf(Map<String, Object> map, C10216t c10216t) {
        if (this.f50705i == null) {
            return 0;
        }
        if (this.f46203t == null) {
            this.f46203t = new C7076fo();
        }
        View viewM27869g = this.f46203t.m27869g();
        int[] iArrM54287vf = new int[2];
        int[] iArrM54260t = new int[2];
        if (viewM27869g != null) {
            iArrM54287vf = C11112ab.m54287vf(viewM27869g);
            iArrM54260t = C11112ab.m54260t(viewM27869g);
        }
        this.f50705i.mo34354vf(this.f46202dt, this.f50706w, new C7072e.vf().m27805dt(this.f46203t.m27862cz()).m27810t(this.f46203t.m27873jq()).m27801a(this.f46203t.m27887tn()).m27814vf(this.f46203t.m27860c()).m27803a(this.f46203t.m27876lg()).m27816vf(this.f46203t.m27881qa()).m27815vf(iArrM54287vf[0]).m27802a(iArrM54287vf[1]).m27811t(iArrM54260t[0]).m27806dt(iArrM54260t[1]).m27820vf(this.f46203t.m27899y()).m27817vf(this.f46203t.m27874ju()).m27821vf());
        return 1;
    }
}
