package com.byazt.gmr;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import com.byazt.ogx.C9285a;
import com.byazt.p271az.C7088k;
import com.byazt.p500lg.C8786dt;
import com.byazt.p608qk.InterfaceC9607vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.uwb.InterfaceC10279g;
import com.byazt.wuu.C10556t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.gmr.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AE_SRC_PEAK, 80})
public class C8005w implements InterfaceC9607vf {

    /* JADX INFO: renamed from: a */
    public Context f34610a;

    /* JADX INFO: renamed from: dt */
    public String f34611dt;

    /* JADX INFO: renamed from: g */
    public Map<String, Object> f34612g;

    /* JADX INFO: renamed from: i */
    public int f34613i;

    /* JADX INFO: renamed from: mj */
    public Map<String, Object> f34614mj;

    /* JADX INFO: renamed from: t */
    public String f34615t;

    /* JADX INFO: renamed from: vf */
    public InterfaceC9607vf f34616vf;

    /* JADX INFO: renamed from: w */
    public View f34617w;

    /* JADX INFO: renamed from: y */
    public InterfaceC10279g f34618y;

    /* JADX INFO: renamed from: vf */
    public static boolean m35806vf(int i) {
        switch (i) {
            case 101:
            case 102:
            case 103:
            case 104:
                return true;
            default:
                return false;
        }
    }

    public C8005w(InterfaceC10279g interfaceC10279g, Context context, String str, String str2, Map<String, Object> map) {
        this.f34618y = interfaceC10279g;
        this.f34610a = context;
        this.f34615t = str;
        this.f34611dt = str2;
        this.f34612g = map;
        m35802a();
    }

    @Override // com.byazt.p608qk.InterfaceC9607vf
    /* JADX INFO: renamed from: vf */
    public boolean mo35721vf(Map<String, Object> map) {
        boolean zM35805vf = m35805vf();
        m35802a();
        if (zM35805vf) {
            return true;
        }
        HashMap map2 = new HashMap(2);
        map2.put("event_tag", this.f34615t);
        if (!TextUtils.isEmpty(this.f34611dt)) {
            map2.put("dpa_tag", this.f34611dt);
        }
        map2.put("material_meta", m35803t());
        int iM43864vf = C9285a.m43852vf().m43864vf(this.f34610a, this.f34618y, map2) & 255;
        m35804t(iM43864vf);
        if (iM43864vf == 0) {
            return true;
        }
        InterfaceC9607vf interfaceC9607vf = this.f34616vf;
        return interfaceC9607vf != null && interfaceC9607vf.mo35721vf(map);
    }

    /* JADX INFO: renamed from: vf */
    private boolean m35805vf() {
        if (this.f34613i < 2) {
            return false;
        }
        HashMap map = new HashMap(2);
        if (m35806vf(this.f34613i)) {
            map.put("live_saas_param_interaction_type", Integer.valueOf(this.f34613i));
        }
        if (this.f34612g.containsKey("saas_status_while_click")) {
            map.put("saas_status_while_click", this.f34612g.get("saas_status_while_click"));
        }
        map.put("event_tag", this.f34615t);
        String str = this.f34611dt;
        if (str != null) {
            map.put("dpa_tag", str);
        }
        map.put("material_meta", m35803t());
        if (this.f34614mj == null) {
            this.f34614mj = new HashMap();
        }
        C9285a.m43852vf().m43868vf(this.f34617w, this.f34618y.mo28533z(), map, this.f34614mj);
        int iM43864vf = C9285a.m43852vf().m43864vf(this.f34610a, this.f34618y, map);
        int i = iM43864vf & 255;
        int i2 = (iM43864vf & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
        if (i2 > 0) {
            this.f34614mj.put("click_saas_action", Integer.valueOf(i2));
        }
        return i == 0;
    }

    /* JADX INFO: renamed from: a */
    public void m35808a(Map<String, Object> map) {
        this.f34614mj = map;
    }

    /* JADX INFO: renamed from: a */
    private void m35802a() {
        InterfaceC10279g interfaceC10279g = this.f34618y;
        if (interfaceC10279g != null) {
            this.f34613i = interfaceC10279g.mo28235i();
        } else {
            this.f34613i = -1;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m35807a(int i) {
        this.f34613i = i;
    }

    /* JADX INFO: renamed from: vf */
    public void m35809vf(View view) {
        this.f34617w = view;
    }

    /* JADX INFO: renamed from: t */
    private C7088k m35803t() {
        return C10556t.m51574vf(this.f34618y, this.f34612g);
    }

    /* JADX INFO: renamed from: t */
    private void m35804t(int i) {
        C8786dt c8786dt;
        if (i == 0) {
            c8786dt = C8786dt.f38991t;
        } else if (i == 1) {
            c8786dt = C8786dt.f38989i;
        } else if (i == 3) {
            c8786dt = C8786dt.f38990mj;
        } else if (i == 4) {
            c8786dt = C8786dt.f38992w;
        } else {
            c8786dt = C8786dt.f38988dt;
        }
        C10556t.m51587vf(this.f34612g, c8786dt);
    }
}
