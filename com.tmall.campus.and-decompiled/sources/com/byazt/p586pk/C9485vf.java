package com.byazt.p586pk;

import android.app.Activity;
import android.app.Dialog;
import android.view.View;
import com.byazt.hqs.C8151vf;
import com.byazt.hwf.InterfaceC8181vf;
import com.byazt.p291bw.C7303vf;
import com.byazt.p315cx.C7459z;
import com.byazt.p354eq.C7677fo;
import com.byazt.p627rh.AbstractC9758i;
import com.byazt.p649se.AbstractC9896dt;
import com.byazt.p649se.AbstractC9899h;
import com.byazt.p649se.AbstractC9904mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p730vw.C10373a;
import com.byazt.p730vw.C10374t;
import com.byazt.p730vw.C10375vf;
import com.byazt.zjs.C11074a;
import com.byazt.zjs.C11075t;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.pk.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1036, 16})
public class C9485vf extends AbstractC9899h {

    /* JADX INFO: renamed from: a */
    public C8151vf f42368a;

    /* JADX INFO: renamed from: dt */
    public C10373a f42369dt;

    /* JADX INFO: renamed from: i */
    public View f42370i = null;

    /* JADX INFO: renamed from: mj */
    public C10374t f42371mj;

    /* JADX INFO: renamed from: t */
    public C10375vf f42372t;

    /* JADX INFO: renamed from: vf */
    public final C7459z f42373vf;

    /* JADX INFO: renamed from: w */
    public C11075t f42374w;

    /* JADX INFO: renamed from: y */
    public C11074a f42375y;

    @Override // com.byazt.p649se.AbstractC9899h
    public String getLifecycleId() {
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9908y
    public void loss(Double d, String str, String str2) {
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public void registerClickableRects(JSONObject jSONObject) {
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public void setCanInterruptVideoPlay(boolean z) {
    }

    @Override // com.byazt.p649se.AbstractC9908y
    public void setPrice(Double d) {
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public void setSlideIntervalTime(int i) {
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public void showInteractionExpressAd(Activity activity) {
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public void unRegisterRects() {
    }

    @Override // com.byazt.p649se.AbstractC9908y
    public void win(Double d) {
    }

    public C9485vf(C7459z c7459z) {
        this.f42373vf = c7459z;
        m45348vf();
    }

    /* JADX INFO: renamed from: vf */
    private void m45348vf() {
        C7459z c7459z = this.f42373vf;
        if (c7459z != null) {
            c7459z.m31648vf(new InterfaceC8181vf() { // from class: com.byazt.pk.vf.1
                @Override // com.byazt.hwf.InterfaceC8181vf
                /* JADX INFO: renamed from: vf */
                public void mo31578vf(C7303vf c7303vf) {
                }

                @Override // com.byazt.hwf.InterfaceC8181vf
                /* JADX INFO: renamed from: vf */
                public void mo31574vf() {
                    if (C9485vf.this.f42368a != null) {
                        C9485vf.this.f42368a.mo31585vf(0, "ad closed", true);
                    }
                    if (C9485vf.this.f42372t != null) {
                        C9485vf.this.f42372t.m50632vf();
                    }
                }

                @Override // com.byazt.hwf.InterfaceC8181vf
                /* JADX INFO: renamed from: vf */
                public void mo31577vf(View view) {
                    if (C9485vf.this.f42369dt != null) {
                        C9485vf.this.f42369dt.mo37174vf(view, 0);
                    }
                    if (C9485vf.this.f42372t != null) {
                        C9485vf.this.f42372t.mo37174vf(view, 0);
                    }
                }

                @Override // com.byazt.hwf.InterfaceC8181vf
                /* JADX INFO: renamed from: a */
                public void mo31565a(View view) {
                    if (C9485vf.this.f42369dt != null) {
                        C9485vf.this.f42369dt.mo37172a(view, 0);
                    }
                    if (C9485vf.this.f42372t != null) {
                        C9485vf.this.f42372t.mo37172a(view, 0);
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    private void m45343a() {
        C11075t c11075t;
        C7459z c7459z = this.f42373vf;
        if (c7459z == null || (c11075t = this.f42374w) == null) {
            return;
        }
        c7459z.m31652vf(c11075t);
    }

    /* JADX INFO: renamed from: t */
    private void m45346t() {
        C11074a c11074a;
        C7459z c7459z = this.f42373vf;
        if (c7459z == null || (c11074a = this.f42375y) == null) {
            return;
        }
        c7459z.m31651vf(c11074a);
    }

    /* JADX INFO: renamed from: dt */
    private void m45344dt() {
        C10374t c10374t;
        C7459z c7459z = this.f42373vf;
        if (c7459z == null || (c10374t = this.f42371mj) == null) {
            return;
        }
        c7459z.m31650vf(c10374t);
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public View getExpressAdView() {
        C7459z c7459z;
        if (this.f42370i == null && (c7459z = this.f42373vf) != null) {
            this.f42370i = c7459z.m31638i();
        }
        m45343a();
        m45344dt();
        m45346t();
        return this.f42370i;
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public int getImageMode() {
        C7459z c7459z = this.f42373vf;
        if (c7459z != null) {
            return c7459z.m31654w();
        }
        return 0;
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public void setExpressInteractionListener(C10373a c10373a) {
        this.f42369dt = c10373a;
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public void setExpressInteractionListener(C10375vf c10375vf) {
        this.f42372t = c10375vf;
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public void setDownloadListener(C11075t c11075t) {
        this.f42374w = c11075t;
        m45343a();
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public int getInteractionType() {
        C7459z c7459z = this.f42373vf;
        if (c7459z != null) {
            return c7459z.m31639ju();
        }
        return -1;
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public void render() {
        C10373a c10373a = this.f42369dt;
        if (c10373a != null) {
            c10373a.mo37173vf(this.f42370i, 0.0f, 0.0f);
        }
        C10375vf c10375vf = this.f42372t;
        if (c10375vf != null) {
            c10375vf.mo37173vf(this.f42370i, 0.0f, 0.0f);
        }
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public void destroy() {
        if (this.f42370i != null) {
            this.f42370i = null;
        }
        C7459z c7459z = this.f42373vf;
        if (c7459z != null) {
            c7459z.m31642t();
        }
        if (this.f42374w != null) {
            this.f42374w = null;
        }
        if (this.f42371mj != null) {
            this.f42371mj = null;
        }
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public void setDislikeCallback(Activity activity, C8151vf c8151vf) {
        this.f42368a = c8151vf;
        C7459z c7459z = this.f42373vf;
        if (c7459z != null) {
            c7459z.m31645vf(activity, c8151vf);
        }
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public void setDislikeDialog(Dialog dialog, Integer[] numArr) {
        C7459z c7459z = this.f42373vf;
        if (c7459z != null) {
            c7459z.m31646vf(dialog, numArr);
        }
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public void uploadDislikeEvent(String str) {
        C7459z c7459z = this.f42373vf;
        if (c7459z != null) {
            c7459z.m31653vf(str);
        }
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public AbstractC9904mj getDislikeDialog(Activity activity) {
        C7459z c7459z = this.f42373vf;
        if (c7459z != null) {
            return c7459z.m31643vf(activity);
        }
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public AbstractC9896dt getDislikeInfo() {
        C7459z c7459z = this.f42373vf;
        if (c7459z != null) {
            return c7459z.m31637h();
        }
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public void setVideoAdListener(C10374t c10374t) {
        this.f42371mj = c10374t;
        m45344dt();
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public Map<String, Object> getMediaExtraInfo() {
        C7459z c7459z = this.f42373vf;
        if (c7459z != null) {
            return c7459z.m31641mj();
        }
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public AbstractC9758i getMediationManager() {
        return new C7677fo(new C9483a(this.f42373vf));
    }

    @Override // com.byazt.p649se.AbstractC9908y
    public void setAdInteractionListener(C11074a c11074a) {
        this.f42375y = c11074a;
        C7459z c7459z = this.f42373vf;
        if (c7459z != null) {
            c7459z.m31651vf(c11074a);
        }
    }
}
