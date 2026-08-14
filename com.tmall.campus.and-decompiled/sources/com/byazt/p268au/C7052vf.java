package com.byazt.p268au;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.byazt.aka.C6997a;
import com.byazt.evl.C7715vf;
import com.byazt.p288bt.InterfaceC7273a;
import com.byazt.p291bw.C7303vf;
import com.byazt.p299cf.C7340vf;
import com.byazt.p315cx.C7452ju;
import com.byazt.p627rh.AbstractC9759mj;
import com.byazt.p649se.AbstractC9895a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p710uy.C10292vf;
import com.byazt.p824zu.InterfaceC11202a;
import com.byazt.p824zu.InterfaceC11203dt;
import com.byazt.qrv.C9660vf;
import com.byazt.szf.C10078a;
import com.byazt.szf.C10079vf;
import com.byazt.zjs.C11074a;
import com.byazt.zjs.C11075t;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.au.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1456, 16})
public class C7052vf extends AbstractC9895a {

    /* JADX INFO: renamed from: a */
    public C10079vf f28755a;

    /* JADX INFO: renamed from: dt */
    public C9660vf f28756dt;

    /* JADX INFO: renamed from: i */
    public InterfaceC11203dt f28757i = new InterfaceC11203dt() { // from class: com.byazt.au.vf.2
        @Override // com.byazt.p824zu.InterfaceC11203dt
        public Activity getActivity() {
            return null;
        }

        @Override // com.byazt.p824zu.InterfaceC11203dt
        /* JADX INFO: renamed from: vf */
        public void mo27520vf() {
            if (C7052vf.this.f28758t != null) {
                C7052vf.this.f28758t.mo39222vf(C7052vf.this);
            }
        }

        @Override // com.byazt.p824zu.InterfaceC11203dt
        /* JADX INFO: renamed from: a */
        public void mo27518a() {
            if (C7052vf.this.f28758t != null) {
                C7052vf.this.f28758t.mo39220a();
            }
        }

        @Override // com.byazt.p824zu.InterfaceC11203dt
        /* JADX INFO: renamed from: t */
        public void mo27519t() {
            if (C7052vf.this.f28758t != null) {
                C7052vf.this.f28758t.mo39221vf();
            }
        }
    };

    /* JADX INFO: renamed from: t */
    public C10078a f28758t;

    /* JADX INFO: renamed from: vf */
    public C7452ju f28759vf;

    @Override // com.byazt.p649se.AbstractC9895a
    public String getLifecycleId() {
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9908y
    public void loss(Double d, String str, String str2) {
    }

    @Override // com.byazt.p649se.AbstractC9908y
    public void setPrice(Double d) {
    }

    @Override // com.byazt.p649se.AbstractC9908y
    public void win(Double d) {
    }

    @Override // com.byazt.p649se.AbstractC9895a
    public PluginValueSet values() {
        return C7715vf.m33672vf(super.values()).m33676vf(1, C6997a.m26889vf()).m33673a();
    }

    public C7052vf(C7452ju c7452ju, C9660vf c9660vf) {
        this.f28759vf = c7452ju;
        this.f28756dt = c9660vf;
        m27512vf();
    }

    /* JADX INFO: renamed from: vf */
    private void m27512vf() {
        this.f28759vf.m31490vf(new InterfaceC11202a() { // from class: com.byazt.au.vf.1
            @Override // com.byazt.p824zu.InterfaceC11202a
            /* JADX INFO: renamed from: dt */
            public void mo27514dt() {
                if (C7052vf.this.f28755a != null) {
                    C7052vf.this.f28755a.mo39217a(C7052vf.this);
                }
            }

            @Override // com.byazt.p824zu.InterfaceC11202a
            /* JADX INFO: renamed from: i */
            public void mo27515i() {
                if (C7052vf.this.f28755a != null) {
                    C7052vf.this.f28755a.mo39218vf(C7052vf.this);
                }
            }

            @Override // com.byazt.p824zu.InterfaceC11202a
            /* JADX INFO: renamed from: vf */
            public void mo27517vf(C7303vf c7303vf) {
                if (C7052vf.this.f28756dt == null || c7303vf == null) {
                    return;
                }
                C7052vf.this.f28756dt.mo39209vf(C7052vf.this, new C7340vf(c7303vf.f30746vf, c7303vf.f30742a));
            }

            @Override // com.byazt.p824zu.InterfaceC11202a
            /* JADX INFO: renamed from: vf */
            public void mo27516vf(int i) {
                if (C7052vf.this.f28755a != null) {
                    C7052vf.this.f28755a.mo39219vf(C7052vf.this, i);
                }
            }

            @Override // com.byazt.p824zu.InterfaceC11202a
            /* JADX INFO: renamed from: a */
            public void mo27513a(int i) {
                if (C7052vf.this.f28755a != null) {
                    C7052vf.this.f28755a.mo39219vf(C7052vf.this, i);
                }
            }
        });
        this.f28759vf.m31491vf(this.f28757i);
    }

    @Override // com.byazt.p649se.AbstractC9895a
    public View getSplashView() {
        C7452ju c7452ju = this.f28759vf;
        if (c7452ju != null) {
            return c7452ju.m31480cp();
        }
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9895a
    public View getSplashCardView() {
        C7452ju c7452ju = this.f28759vf;
        if (c7452ju != null) {
            return c7452ju.m31492w();
        }
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9895a
    public int getInteractionType() {
        C7452ju c7452ju = this.f28759vf;
        if (c7452ju != null) {
            return c7452ju.m31403qa();
        }
        return -1;
    }

    @Override // com.byazt.p649se.AbstractC9895a
    public Map<String, Object> getMediaExtraInfo() {
        C7452ju c7452ju = this.f28759vf;
        if (c7452ju != null) {
            return c7452ju.m31393cz();
        }
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9895a
    public void hideSkipButton() {
        C7452ju c7452ju = this.f28759vf;
        if (c7452ju != null) {
            c7452ju.m31481e();
        }
    }

    @Override // com.byazt.p649se.AbstractC9895a
    public void setDownloadListener(final C11075t c11075t) {
        C7452ju c7452ju = this.f28759vf;
        if (c7452ju != null) {
            c7452ju.m31406vf(new InterfaceC7273a() { // from class: com.byazt.au.vf.3
                @Override // com.byazt.p288bt.InterfaceC7273a
                /* JADX INFO: renamed from: a */
                public void mo27521a() {
                }

                @Override // com.byazt.p288bt.InterfaceC7273a
                /* JADX INFO: renamed from: vf */
                public void mo27523vf() {
                    C11075t c11075t2 = c11075t;
                    if (c11075t2 != null) {
                        c11075t2.mo39213vf();
                    }
                }

                @Override // com.byazt.p288bt.InterfaceC7273a
                /* JADX INFO: renamed from: vf */
                public void mo27524vf(long j, long j2, int i, int i2, @Nullable String str, @Nullable String str2) {
                    C11075t c11075t2 = c11075t;
                    if (c11075t2 != null) {
                        c11075t2.mo39214vf(j, j2, str, str2);
                    }
                }

                @Override // com.byazt.p288bt.InterfaceC7273a
                /* JADX INFO: renamed from: vf */
                public void mo27525vf(long j, long j2, @Nullable String str, @Nullable String str2) {
                    C11075t c11075t2 = c11075t;
                    if (c11075t2 != null) {
                        c11075t2.mo39211a(j, j2, str, str2);
                    }
                }

                @Override // com.byazt.p288bt.InterfaceC7273a
                /* JADX INFO: renamed from: a */
                public void mo27522a(long j, long j2, @Nullable String str, @Nullable String str2) {
                    C11075t c11075t2 = c11075t;
                    if (c11075t2 != null) {
                        c11075t2.mo39212t(j, j2, str, str2);
                    }
                }

                @Override // com.byazt.p288bt.InterfaceC7273a
                /* JADX INFO: renamed from: vf */
                public void mo27526vf(long j, @Nullable String str, @Nullable String str2) {
                    C11075t c11075t2 = c11075t;
                    if (c11075t2 != null) {
                        c11075t2.mo39215vf(j, str, str2);
                    }
                }

                @Override // com.byazt.p288bt.InterfaceC7273a
                /* JADX INFO: renamed from: vf */
                public void mo27527vf(@Nullable String str, @Nullable String str2) {
                    C11075t c11075t2 = c11075t;
                    if (c11075t2 != null) {
                        c11075t2.mo39216vf(str, str2);
                    }
                }
            });
        }
    }

    @Override // com.byazt.p649se.AbstractC9895a
    public void setSplashAdListener(C10079vf c10079vf) {
        this.f28755a = c10079vf;
    }

    @Override // com.byazt.p649se.AbstractC9895a
    public void setSplashCardListener(C10078a c10078a) {
        this.f28758t = c10078a;
    }

    @Override // com.byazt.p649se.AbstractC9895a
    public void showSplashView(ViewGroup viewGroup) {
        C7452ju c7452ju = this.f28759vf;
        if (c7452ju == null || viewGroup == null) {
            return;
        }
        c7452ju.m31487vf(viewGroup);
    }

    @Override // com.byazt.p649se.AbstractC9895a
    public void showSplashCardView(ViewGroup viewGroup, Activity activity) {
        C7452ju c7452ju = this.f28759vf;
        if (c7452ju == null || viewGroup == null || activity == null) {
            return;
        }
        c7452ju.m31488vf(viewGroup, activity);
    }

    @Override // com.byazt.p649se.AbstractC9895a
    public AbstractC9759mj getMediationManager() {
        return new C10292vf(new C7050a(this.f28759vf));
    }

    @Override // com.byazt.p649se.AbstractC9908y
    public void setAdInteractionListener(C11074a c11074a) {
        C7452ju c7452ju = this.f28759vf;
        if (c7452ju != null) {
            c7452ju.m31410vf(c11074a);
        }
    }
}
