package com.byazt.p698uh;

import android.view.View;
import com.byazt.p271az.C7076fo;
import com.byazt.p419hr.C8154vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.sto.AbstractViewOnClickListenerC10009dt;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.uh.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_OPENED_TIME, 15})
public class C10216t {

    /* JADX INFO: renamed from: dt */
    public View f46194dt;

    /* JADX INFO: renamed from: i */
    public volatile int f46195i;

    /* JADX INFO: renamed from: t */
    public C7076fo f46197t;

    /* JADX INFO: renamed from: y */
    public final AbstractViewOnClickListenerC10009dt f46200y;

    /* JADX INFO: renamed from: vf */
    public List<AbstractC10217vf> f46198vf = new ArrayList();

    /* JADX INFO: renamed from: a */
    public Map<String, Object> f46193a = new HashMap();

    /* JADX INFO: renamed from: w */
    public volatile int f46199w = 0;

    /* JADX INFO: renamed from: mj */
    public long f46196mj = -1;

    public C10216t(AbstractViewOnClickListenerC10009dt abstractViewOnClickListenerC10009dt) {
        this.f46200y = abstractViewOnClickListenerC10009dt;
    }

    /* JADX INFO: renamed from: vf */
    public long m49871vf() {
        return this.f46196mj;
    }

    /* JADX INFO: renamed from: vf */
    public void m49873vf(View view) {
        this.f46194dt = view;
    }

    /* JADX INFO: renamed from: vf */
    public void m49875vf(AbstractC10217vf abstractC10217vf) {
        this.f46198vf.add(abstractC10217vf);
    }

    /* JADX INFO: renamed from: vf */
    public void m49874vf(C7076fo c7076fo) {
        this.f46197t = c7076fo;
        Iterator<AbstractC10217vf> it = this.f46198vf.iterator();
        while (it.hasNext()) {
            it.next().m49877vf(this.f46197t);
        }
    }

    /* JADX INFO: renamed from: t */
    private void m49868t() {
        this.f46195i = 0;
        this.f46199w = 0;
    }

    /* JADX INFO: renamed from: a */
    public void m49870a() {
        this.f46196mj = System.currentTimeMillis();
        ((C8154vf) this.f46200y.m48344vf(C8154vf.class)).m36854vf(false);
        m49868t();
        m49869vf(0);
    }

    /* JADX INFO: renamed from: vf */
    private void m49869vf(int i) {
        int size = this.f46198vf.size();
        while (i < size) {
            int i2 = i + 1;
            this.f46195i = i2;
            AbstractC10217vf abstractC10217vf = this.f46198vf.get(i);
            abstractC10217vf.mo49876vf(this.f46194dt);
            this.f46199w = abstractC10217vf.mo36836vf(this.f46193a, this);
            if (this.f46199w != 0) {
                if (this.f46199w == 2) {
                    ((C8154vf) this.f46200y.m48344vf(C8154vf.class)).mo36836vf(this.f46193a, this);
                    return;
                }
                return;
            }
            i = i2;
        }
    }

    /* JADX INFO: renamed from: vf */
    public <T extends AbstractC10217vf> T m49872vf(Class<T> cls) {
        return (T) this.f46200y.m48344vf(cls);
    }
}
