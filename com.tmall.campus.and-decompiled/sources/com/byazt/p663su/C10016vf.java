package com.byazt.p663su;

import android.util.Pair;
import com.byazt.aka.DispatchAdSdkInitializerHolder;
import com.byazt.kmn.C8663vf;
import com.byazt.lag.C8764vf;
import com.byazt.p255ae.C6964vf;
import com.byazt.p388gh.C7969a;
import com.byazt.p421ht.C8160vf;
import com.byazt.p481ki.C8626w;
import com.byazt.p575oy.AdSdkInitializerHolder;
import com.byazt.p610qo.C9618a;
import com.byazt.p610qo.C9619dt;
import com.byazt.p610qo.C9622i;
import com.byazt.p610qo.C9623ju;
import com.byazt.p610qo.C9624l;
import com.byazt.p610qo.C9625mj;
import com.byazt.p610qo.C9626t;
import com.byazt.p610qo.C9628w;
import com.byazt.p610qo.C9629y;
import com.byazt.p610qo.C9630z;
import com.byazt.p610qo.InterfaceC9621g;
import com.byazt.p634rp.InterfaceC9827vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p679tl.C10126vf;
import com.byazt.p750wq.C10503vf;
import com.byazt.p767xh.C10728t;
import com.byazt.p772xn.C10798po;
import com.byazt.p794yq.C10941dt;
import com.byazt.p794yq.C10949t;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.su.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1743, 16})
public class C10016vf {

    /* JADX INFO: renamed from: vf */
    public InterfaceC9621g f45122vf;

    /* JADX INFO: renamed from: vf */
    private <T> T m48363vf(String str, InterfaceC9827vf interfaceC9827vf) {
        switch (str.hashCode()) {
            case -1535463234:
                return (T) new C9624l();
            case -1083272647:
                return (T) new C7969a(C8663vf.getContext(), C8663vf.m40087a());
            case -1006435087:
                return (T) new C10728t();
            case -987979858:
                return (T) new C8626w();
            case -691529373:
                return (T) new C10798po();
            case -428682880:
                return (T) new C9623ju();
            case 109:
                return (T) new DispatchAdSdkInitializerHolder();
            case 107809:
                return (T) new C9629y();
            case 93922211:
                return (T) new AdSdkInitializerHolder();
            case 96891546:
                return (T) new C10949t();
            case 103593094:
                return (T) new C9625mj();
            case 585701159:
                return (T) new C10503vf();
            case 620599127:
                return (T) new C10126vf();
            case 658907061:
                return (T) new C9626t();
            case 788550538:
                return (T) new C6964vf(interfaceC9827vf);
            case 1209788376:
                return (T) new C9628w();
            case 1390272937:
                return (T) new C10941dt();
            case 1407715928:
                return (T) new C8160vf(C8663vf.getContext(), C8663vf.m40088vf());
            case 1572865224:
                return (T) new C9622i(interfaceC9827vf);
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public InterfaceC9827vf m48365vf(String str) {
        return new C9618a(str);
    }

    /* JADX INFO: renamed from: vf */
    public void m48366vf(InterfaceC9621g interfaceC9621g) {
        this.f45122vf = interfaceC9621g;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0085  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Pair<Function, Object> m48364vf(C9630z c9630z, InterfaceC9827vf interfaceC9827vf, boolean z) {
        Function functionM46119a;
        Object objM40751vf;
        InterfaceC9621g interfaceC9621g;
        Function c9619dt;
        Object objM48363vf = null;
        if (z) {
            try {
                if (c9630z.m46129w()) {
                    functionM46119a = c9630z.m46119a();
                    if (functionM46119a != null) {
                        try {
                            objM40751vf = C8764vf.m40751vf(functionM46119a, c9630z.f43264w, interfaceC9827vf);
                        } catch (Throwable th) {
                            th = th;
                            interfaceC9621g = this.f45122vf;
                            if (interfaceC9621g != null) {
                            }
                            c9619dt = functionM46119a;
                            return new Pair<>(c9619dt, objM48363vf);
                        }
                    } else {
                        objM40751vf = null;
                    }
                } else {
                    functionM46119a = null;
                    objM40751vf = null;
                }
                try {
                    if (c9630z.f43262t < 0) {
                        InterfaceC9621g interfaceC9621g2 = this.f45122vf;
                        if (interfaceC9621g2 != null) {
                            interfaceC9621g2.mo46092vf(c9630z.f43264w, new IllegalStateException("version is not valid"));
                        }
                        return null;
                    }
                    Pair<Function, Object> pairM48362vf = m48362vf(c9630z, interfaceC9827vf);
                    if (pairM48362vf != null) {
                        return pairM48362vf;
                    }
                    try {
                        synchronized (c9630z) {
                            try {
                                Pair<Function, Object> pairM48362vf2 = m48362vf(c9630z, interfaceC9827vf);
                                if (pairM48362vf2 != null) {
                                    return pairM48362vf2;
                                }
                                Object objM46125vf = c9630z.m46125vf(interfaceC9827vf);
                                if (objM46125vf != null) {
                                    return new Pair<>(functionM46119a, objM46125vf);
                                }
                                objM48363vf = m48363vf(c9630z.f43264w, interfaceC9827vf);
                                c9619dt = C9619dt.getInstance();
                                try {
                                    InterfaceC9621g interfaceC9621g3 = this.f45122vf;
                                    if (interfaceC9621g3 != null) {
                                        interfaceC9621g3.mo46089vf(c9630z.f43264w, objM48363vf, c9630z.f43262t);
                                    }
                                    c9630z.m46126vf(c9630z.m46122i());
                                } catch (Throwable th2) {
                                    functionM46119a = c9619dt;
                                    th = th2;
                                    interfaceC9621g = this.f45122vf;
                                    if (interfaceC9621g != null) {
                                        interfaceC9621g.mo46092vf(c9630z.f43264w, th);
                                    }
                                    c9619dt = functionM46119a;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                throw th;
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    objM48363vf = objM40751vf;
                }
            } catch (Throwable th6) {
                th = th6;
                functionM46119a = null;
            }
        }
        return new Pair<>(c9619dt, objM48363vf);
    }

    /* JADX INFO: renamed from: vf */
    private Pair m48362vf(C9630z c9630z, InterfaceC9827vf interfaceC9827vf) {
        Object objM46125vf = c9630z.m46125vf(interfaceC9827vf);
        if (!(objM46125vf instanceof Function)) {
            return null;
        }
        Function functionM40746a = C8764vf.m40746a((Function) objM46125vf);
        Function functionM46119a = c9630z.m46119a();
        if (functionM46119a == null) {
            functionM46119a = C9619dt.getInstance();
        }
        return new Pair(functionM46119a, functionM40746a);
    }
}
