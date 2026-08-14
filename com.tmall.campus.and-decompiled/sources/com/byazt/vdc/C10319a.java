package com.byazt.vdc;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7096mp;
import com.byazt.p271az.C7104ox;
import com.byazt.p386gf.C7966vf;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p427hz.C8192dt;
import com.byazt.p465jp.InterfaceC8551t;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9416vf;
import com.byazt.p611qp.InterfaceC9641mj;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.vdc.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 715, 63})
public class C10319a extends AbstractViewOnTouchListenerC8137t<NativeVideoView> {

    /* JADX INFO: renamed from: fk */
    public String f46897fk;

    /* JADX INFO: renamed from: fy */
    public vf f46898fy;

    /* JADX INFO: renamed from: gm */
    public boolean f46899gm;

    /* JADX INFO: renamed from: lz */
    public String f46900lz;

    /* JADX INFO: renamed from: st */
    public String f46901st;

    /* JADX INFO: renamed from: ud */
    public C8192dt f46902ud;

    /* JADX INFO: renamed from: vf */
    public boolean f46903vf;

    /* JADX INFO: renamed from: wm */
    public C7088k f46904wm;

    public C10319a(Context context) {
        super(context);
        this.f46899gm = false;
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: mj, reason: merged with bridge method [inline-methods] */
    public NativeVideoView mo29260vf() {
        NativeVideoView nativeVideoView = new NativeVideoView(this.f35222a);
        nativeVideoView.m50403vf(this);
        return nativeVideoView;
    }

    /* JADX INFO: renamed from: yf */
    private void m50412yf() {
        if (this.f46903vf) {
            if (!TextUtils.isEmpty(this.f46901st)) {
                try {
                    this.f46904wm = C9416vf.m44827vf(new JSONObject(this.f46901st));
                    this.f46901st = null;
                } catch (JSONException e) {
                    C8826qa.m41139vf(e);
                }
            }
            C7088k c7088k = this.f46904wm;
            if (c7088k == null) {
                this.f46904wm = new C7088k();
                this.f46902ud = new C8192dt();
                return;
            }
            C8192dt c8192dtM28719lg = C7104ox.m28719lg(c7088k);
            this.f46902ud = c8192dtM28719lg;
            if (c8192dtM28719lg == null) {
                this.f46902ud = new C8192dt();
                return;
            }
            return;
        }
        this.f46904wm = new C7088k();
        this.f46902ud = new C8192dt();
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: a */
    public void mo27545a() {
        super.mo27545a();
        m50412yf();
        this.f46902ud.setVideo_url(this.f46900lz);
        this.f46902ud.setResolution(this.f35267ju + "x" + this.f35258h);
        this.f46902ud.setCover_url(this.f46897fk);
        this.f46904wm.m28472vf(this.f46902ud);
        ((NativeVideoView) this.f35261i).setMaterialMeta(this.f46904wm);
        ((NativeVideoView) this.f35261i).setIsAutoPlay(true);
        ((NativeVideoView) this.f35261i).setIsQuiet(this.f46899gm);
        ((NativeVideoView) this.f35261i).setVisibility(0);
        ((NativeVideoView) this.f35261i).setEnableAutoCheck(false);
        ((NativeVideoView) this.f35261i).m51148vf(this.f35222a, 25, this.f46897fk);
        ((NativeVideoView) this.f35261i).mo50405vf(0L, true, false);
        ((NativeVideoView) this.f35261i).m51150vf(this.f46897fk);
        InterfaceC8551t nativeVideoController = ((NativeVideoView) this.f35261i).getNativeVideoController();
        if (nativeVideoController != null) {
            vf vfVar = new vf();
            this.f46898fy = vfVar;
            nativeVideoController.mo34040vf(vfVar);
        }
    }

    /* JADX INFO: renamed from: dt */
    public void m50416dt(boolean z) {
        this.f46899gm = z;
        T t = this.f35261i;
        if (t == 0 || ((NativeVideoView) t).getNativeVideoController() == null) {
            return;
        }
        ((NativeVideoView) this.f35261i).getNativeVideoController().mo33180a(z);
    }

    /* JADX INFO: renamed from: y */
    public boolean m50425y() {
        T t = this.f35261i;
        if (t != 0 && ((NativeVideoView) t).getNativeVideoController() != null) {
            return ((NativeVideoView) this.f35261i).getNativeVideoController().mo33206tn();
        }
        return this.f46899gm;
    }

    /* JADX INFO: renamed from: au */
    public void m50413au() {
        m50421vf((C7966vf) null);
    }

    /* JADX INFO: renamed from: vf */
    public void m50421vf(C7966vf c7966vf) {
        C7088k c7088k;
        if (m36676fo() != null && (c7088k = this.f46904wm) != null) {
            if (c7088k.m28539zc() == 0) {
                int iOptInt = m36676fo().optInt("image_mode");
                this.f46904wm.m28271k(iOptInt);
                this.f46904wm.m28448vf(new C7096mp(m36676fo()));
                if (iOptInt == 166) {
                    this.f46904wm.m28162dd(-2);
                    ((NativeVideoView) this.f35261i).setPlayerType(-2);
                }
            }
        } else {
            ((NativeVideoView) this.f35261i).setPlayerType(0);
        }
        if (c7966vf != null) {
            InterfaceC8551t nativeVideoController = ((NativeVideoView) this.f35261i).getNativeVideoController();
            nativeVideoController.mo34008dt(c7966vf.f34336dt);
            nativeVideoController.mo33180a(c7966vf.f34342y);
            if (c7966vf.f34340vf) {
                nativeVideoController.mo33175a(0L);
            } else {
                nativeVideoController.mo33175a(c7966vf.f34338mj);
            }
        }
        ((NativeVideoView) this.f35261i).mo50401dt();
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: vf */
    public void mo29969vf(JSONObject jSONObject) {
        super.mo29969vf(jSONObject);
    }

    /* JADX INFO: renamed from: dd */
    public void m50414dd() {
        T t = this.f35261i;
        if (t != 0) {
            ((NativeVideoView) t).m50400S_();
        }
    }

    /* JADX INFO: renamed from: xp */
    public void m50424xp() {
        T t = this.f35261i;
        if (t != 0) {
            ((NativeVideoView) t).m50406y();
            if (this.f46903vf) {
                ((NativeVideoView) this.f35261i).m50404vf(true, false);
            } else {
                ((NativeVideoView) this.f35261i).m51150vf(this.f46897fk);
            }
        }
    }

    /* JADX INFO: renamed from: tc */
    public void m50420tc() {
        T t = this.f35261i;
        if (t != 0) {
            ((NativeVideoView) t).mo50402i();
            ((NativeVideoView) this.f35261i).m51150vf(this.f46897fk);
        }
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: vf */
    public void mo27549vf(String str, String str2) {
        super.mo27549vf(str, str2);
        str.hashCode();
        switch (str) {
            case "coverSrc":
                this.f46897fk = str2;
                break;
            case "src":
                this.f46900lz = str2;
                break;
            case "isLp":
                try {
                    boolean zBooleanValue = Boolean.valueOf(str2).booleanValue();
                    this.f46903vf = zBooleanValue;
                    T t = this.f35261i;
                    if (t != 0) {
                        ((NativeVideoView) t).setLp(zBooleanValue);
                    }
                    break;
                } catch (Exception unused) {
                    return;
                }
                break;
            case "mate":
                this.f46901st = str2;
                break;
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m50422vf(Map<String, Object> map) {
        T t = this.f35261i;
        if (t != 0) {
            ((NativeVideoView) t).setExtraMap(map);
        }
    }

    /* JADX INFO: renamed from: dg */
    public boolean m50415dg() {
        InterfaceC9641mj interfaceC9641mjMo33183cz;
        T t = this.f35261i;
        if (t == 0 || ((NativeVideoView) t).getNativeVideoController() == null || (interfaceC9641mjMo33183cz = ((NativeVideoView) this.f35261i).getNativeVideoController().mo33183cz()) == null) {
            return false;
        }
        return interfaceC9641mjMo33183cz.isPlaying();
    }

    /* JADX INFO: renamed from: ls */
    public boolean m50418ls() {
        InterfaceC9641mj interfaceC9641mjMo33183cz;
        T t = this.f35261i;
        if (t == 0 || ((NativeVideoView) t).getNativeVideoController() == null || (interfaceC9641mjMo33183cz = ((NativeVideoView) this.f35261i).getNativeVideoController().mo33183cz()) == null) {
            return false;
        }
        return interfaceC9641mjMo33183cz.isCompleted();
    }

    /* JADX INFO: renamed from: x */
    public void m50423x() {
        if (m50418ls()) {
            T t = this.f35261i;
            if (t != 0) {
                ((NativeVideoView) t).m51145tn();
                return;
            }
            return;
        }
        if (m50415dg()) {
            m50424xp();
        } else {
            m50414dd();
        }
    }

    /* JADX INFO: renamed from: i */
    public void m50417i(boolean z) {
        T t = this.f35261i;
        if (t != 0) {
            ((NativeVideoView) t).setNeedNativeVideoPlayBtnVisible(z);
        }
    }

    /* JADX INFO: renamed from: com.byazt.vdc.a$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 715, 108})
    public class vf implements InterfaceC8551t.vf {

        /* JADX INFO: renamed from: vf */
        public InterfaceC8551t.vf f46906vf;

        private vf() {
        }

        @Override // com.byazt.p465jp.InterfaceC8551t.vf
        /* JADX INFO: renamed from: vf */
        public void mo39434vf(long j, int i) {
            if (C10319a.this.f46903vf) {
                if (C10319a.this.f35261i != null) {
                    ((NativeVideoView) C10319a.this.f35261i).setComplete(true);
                }
                if (C10319a.this.f35261i != null) {
                    ((NativeVideoView) C10319a.this.f35261i).m50404vf(true, true);
                }
            }
            InterfaceC8551t.vf vfVar = this.f46906vf;
            if (vfVar != null) {
                vfVar.mo39434vf(j, i);
            }
        }

        @Override // com.byazt.p465jp.InterfaceC8551t.vf
        /* JADX INFO: renamed from: a */
        public void mo39432a(long j, int i) {
            InterfaceC8551t.vf vfVar = this.f46906vf;
            if (vfVar != null) {
                vfVar.mo39432a(j, i);
            }
        }

        @Override // com.byazt.p465jp.InterfaceC8551t.vf
        /* JADX INFO: renamed from: vf */
        public void mo39433vf() {
            InterfaceC8551t.vf vfVar = this.f46906vf;
            if (vfVar != null) {
                vfVar.mo39433vf();
            }
        }

        @Override // com.byazt.p465jp.InterfaceC8551t.vf
        /* JADX INFO: renamed from: vf */
        public void mo39435vf(long j, long j2) {
            InterfaceC8551t.vf vfVar = this.f46906vf;
            if (vfVar != null) {
                vfVar.mo39435vf(j, j2);
            }
        }
    }
}
