package com.byazt.p569op;

import android.app.Activity;
import androidx.annotation.Nullable;
import com.byazt.p288bt.InterfaceC7273a;
import com.byazt.p291bw.C7303vf;
import com.byazt.p310cs.C7417a;
import com.byazt.p315cx.C7456vf;
import com.byazt.p438ik.InterfaceC8368vf;
import com.byazt.p627rh.AbstractC9757dt;
import com.byazt.p649se.AbstractC9909z;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p812zi.InterfaceC11070vf;
import com.byazt.ygc.C10905vf;
import com.byazt.zjs.C11074a;
import com.byazt.zjs.C11075t;
import java.util.Map;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: renamed from: com.byazt.op.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 232, 73})
public class C9326i extends AbstractC9909z {

    /* JADX INFO: renamed from: a */
    public C10905vf f41312a;

    /* JADX INFO: renamed from: vf */
    public C7456vf f41313vf;

    @Override // com.byazt.p649se.AbstractC9909z
    public long getExpirationTimestamp() {
        return LongCompanionObject.MAX_VALUE;
    }

    @Override // com.byazt.p649se.AbstractC9909z
    public int getFullVideoAdType() {
        return 0;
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

    public C9326i(C7456vf c7456vf) {
        this.f41313vf = c7456vf;
        m44051vf();
    }

    /* JADX INFO: renamed from: vf */
    private void m44051vf() {
        C7456vf c7456vf = this.f41313vf;
        if (c7456vf == null) {
            return;
        }
        c7456vf.m31559vf(new InterfaceC11070vf() { // from class: com.byazt.op.i.1
            @Override // com.byazt.p812zi.InterfaceC11070vf
            /* JADX INFO: renamed from: vf */
            public void mo44057vf() {
                if (C9326i.this.f41312a != null) {
                    C9326i.this.f41312a.mo32158vf(null);
                }
            }

            @Override // com.byazt.p812zi.InterfaceC11070vf
            /* JADX INFO: renamed from: vf */
            public void mo44058vf(C7303vf c7303vf) {
                if (c7303vf == null || !(C9326i.this.f41312a instanceof C7417a)) {
                    return;
                }
                ((C7417a) C9326i.this.f41312a).m31232vf(c7303vf.f30746vf, c7303vf.f30742a);
            }

            @Override // com.byazt.p812zi.InterfaceC11070vf
            /* JADX INFO: renamed from: a */
            public void mo44052a() {
                if (C9326i.this.f41312a != null) {
                    C9326i.this.f41312a.mo32157vf();
                }
            }

            @Override // com.byazt.p812zi.InterfaceC11070vf
            /* JADX INFO: renamed from: t */
            public void mo44056t() {
                if (C9326i.this.f41312a != null) {
                    C9326i.this.f41312a.mo32154a();
                }
            }

            @Override // com.byazt.p812zi.InterfaceC11070vf
            /* JADX INFO: renamed from: dt */
            public void mo44053dt() {
                if (C9326i.this.f41312a != null) {
                    C9326i.this.f41312a.mo32156t();
                }
            }

            @Override // com.byazt.p812zi.InterfaceC11070vf
            /* JADX INFO: renamed from: i */
            public void mo44054i() {
                if (C9326i.this.f41312a instanceof C7417a) {
                    ((C7417a) C9326i.this.f41312a).m31230i();
                }
            }

            @Override // com.byazt.p812zi.InterfaceC11070vf
            /* JADX INFO: renamed from: w */
            public void mo44060w() {
                if (C9326i.this.f41312a != null) {
                    C9326i.this.f41312a.mo32155dt();
                }
            }

            @Override // com.byazt.p812zi.InterfaceC11070vf
            /* JADX INFO: renamed from: mj */
            public void mo44055mj() {
                if (C9326i.this.f41312a instanceof C7417a) {
                    ((C7417a) C9326i.this.f41312a).m31233w();
                }
            }

            @Override // com.byazt.p812zi.InterfaceC11070vf
            /* JADX INFO: renamed from: y */
            public void mo44061y() {
                if (C9326i.this.f41312a instanceof C7417a) {
                    ((C7417a) C9326i.this.f41312a).m31231mj();
                }
            }

            @Override // com.byazt.p812zi.InterfaceC11070vf
            /* JADX INFO: renamed from: vf */
            public void mo44059vf(InterfaceC8368vf interfaceC8368vf) {
                if (C9326i.this.f41312a instanceof C7417a) {
                    ((C7417a) C9326i.this.f41312a).m31229a(C9325dt.m44049vf(interfaceC8368vf));
                }
            }
        });
    }

    @Override // com.byazt.p649se.AbstractC9909z
    public void setFullScreenVideoAdInteractionListener(C10905vf c10905vf) {
        this.f41312a = c10905vf;
    }

    @Override // com.byazt.p649se.AbstractC9909z
    public void setDownloadListener(final C11075t c11075t) {
        C7456vf c7456vf = this.f41313vf;
        if (c7456vf != null) {
            c7456vf.m31406vf(new InterfaceC7273a() { // from class: com.byazt.op.i.2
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

    @Override // com.byazt.p649se.AbstractC9909z
    public int getInteractionType() {
        C7456vf c7456vf = this.f41313vf;
        if (c7456vf != null) {
            return c7456vf.m31403qa();
        }
        return -1;
    }

    @Override // com.byazt.p649se.AbstractC9909z
    public void showFullScreenVideoAd(Activity activity) {
        C7456vf c7456vf = this.f41313vf;
        if (c7456vf != null) {
            c7456vf.m31557vf(activity);
        }
    }

    @Override // com.byazt.p649se.AbstractC9909z
    public void showFullScreenVideoAd(Activity activity, Object obj, String str) {
        C7456vf c7456vf = this.f41313vf;
        if (c7456vf != null) {
            c7456vf.mo31443vf(activity, obj, str);
        }
    }

    @Override // com.byazt.p649se.AbstractC9909z
    public Map<String, Object> getMediaExtraInfo() {
        C7456vf c7456vf = this.f41313vf;
        if (c7456vf != null) {
            return c7456vf.m31393cz();
        }
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9909z
    public AbstractC9757dt getMediationManager() {
        return new C9331y(new C9330w(this.f41313vf));
    }

    @Override // com.byazt.p649se.AbstractC9908y
    public void setAdInteractionListener(C11074a c11074a) {
        C7456vf c7456vf = this.f41313vf;
        if (c7456vf != null) {
            c7456vf.m31410vf(c11074a);
        }
    }
}
