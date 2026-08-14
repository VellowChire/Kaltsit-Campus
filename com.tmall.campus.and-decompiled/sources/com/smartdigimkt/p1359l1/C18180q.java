package com.smartdigimkt.p1359l1;

import android.text.TextUtils;
import com.anythink.core.bridge.C4489a;
import com.anythink.core.p109c.p113d.C4515c;
import com.smartdigimkt.p1292a5.AbstractC17490a0;
import com.smartdigimkt.p1292a5.C17492b0;
import com.smartdigimkt.p1297b3.C17544k;
import com.smartdigimkt.p1297b3.C17549p;
import com.smartdigimkt.p1297b3.RunnableC17541h;
import com.smartdigimkt.p1297b3.RunnableC17547n;
import com.smartdigimkt.p1297b3.RunnableC17548o;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1323f1.AbstractC17852f;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1338h4.InterfaceC18021b;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1343i3.AbstractC18079h;
import com.smartdigimkt.p1343i3.C18073b;
import com.smartdigimkt.p1355k3.C18147b;
import com.smartdigimkt.p1367m3.C18238a;
import com.smartdigimkt.p1367m3.C18240c;
import com.smartdigimkt.p1368m4.C18250h;
import com.smartdigimkt.p1372n2.C18333o;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1417u3.C19025d;
import com.smartdigimkt.p1424v4.C19116i;
import com.smartdigimkt.p1424v4.C19117j;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1437y.AbstractC19212g;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19244h;
import com.smartdigimkt.sdk.api.format.SDMLossInfo;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.smartdigimkt.l1.q */
/* JADX INFO: loaded from: classes6.dex */
public final class C18180q implements InterfaceC18164a, InterfaceC18170g, InterfaceC18181r {

    /* JADX INFO: renamed from: a */
    public final AbstractC17852f f67570a;

    /* JADX INFO: renamed from: b */
    public final AbstractC18079h f67571b;

    /* JADX INFO: renamed from: c */
    public final C18238a f67572c;

    /* JADX INFO: renamed from: g */
    public final InterfaceC18164a f67576g;

    /* JADX INFO: renamed from: f */
    public int f67575f = 0;

    /* JADX INFO: renamed from: d */
    public boolean f67573d = false;

    /* JADX INFO: renamed from: e */
    public boolean f67574e = false;

    public C18180q(AbstractC17852f abstractC17852f, InterfaceC18164a interfaceC18164a) {
        this.f67570a = abstractC17852f;
        this.f67571b = abstractC17852f.f66030e;
        this.f67572c = abstractC17852f.f66037l;
        this.f67576g = interfaceC18164a;
    }

    @Override // com.smartdigimkt.p1359l1.InterfaceC18181r
    /* JADX INFO: renamed from: a */
    public final void mo76492a(int i) {
        C19202e.m78157a().m78162a(new RunnableC18179p(this, i));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:186|43|(1:193)|(1:(7:(1:48)|51|52|184|(1:(2:(1:57)|60)(1:58))(1:59)|183|60)(1:49))(1:50)|192|51|52|184|(0)(0)|183|60) */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00f1 A[Catch: all -> 0x00f3, TRY_LEAVE, TryCatch #0 {all -> 0x00f3, blocks: (B:57:0x00eb, B:58:0x00ee, B:59:0x00f1), top: B:184:0x00e4 }] */
    @Override // com.smartdigimkt.p1359l1.InterfaceC18164a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onAdClick(C18183t c18183t) {
        AbstractC17852f abstractC17852f;
        C18016a c18016a;
        int i;
        int iM77079c;
        int iM77076b;
        int i2;
        this.f67575f++;
        AbstractC18079h abstractC18079h = this.f67571b;
        if (abstractC18079h instanceof C18073b) {
            C18073b c18073b = (C18073b) abstractC18079h;
            if (c18073b.f66737v0 == 1 && this.f67572c != null && !this.f67574e) {
                this.f67574e = true;
                C17549p c17549pM76513b = C17549p.m76513b();
                String str = this.f67572c.f67705a;
                c17549pM76513b.getClass();
                C19202e.m78157a().m78165c(new RunnableC17548o(c17549pM76513b, str, c18073b));
            }
        }
        AbstractC18075d abstractC18075d = this.f67571b.f66791w;
        boolean z = false;
        boolean z2 = abstractC18075d != null && this.f67575f <= abstractC18075d.f66800B1;
        if (c18183t != null) {
            int i3 = c18183t.f67577a;
            int i4 = c18183t.f67578b;
            Map map = this.f67570a.f66033h;
            if (map != null) {
                map.put(C4489a.b.f10537h, Integer.valueOf(i3));
                map.put(C4489a.b.f10538i, Integer.valueOf(i4));
                map.put(C4489a.b.f10532c, Integer.valueOf(c18183t.f67581e));
                if (z2) {
                    map.put(C4489a.b.f10539j, 28);
                } else {
                    map.put(C4489a.b.f10539j, 6);
                }
            }
            C18238a c18238a = this.f67572c;
            c18238a.f67738y = i3;
            c18238a.f67739z = i4;
            c18238a.f67737x = c18183t.f67581e;
            if (z2) {
                c18238a.f67679A = true;
            } else {
                c18238a.f67679A = false;
            }
        }
        C19025d.m77907a(C19229g.m78213f().m78225d()).m77909a(6, this.f67572c);
        if (c18183t != null) {
            int i5 = c18183t.f67577a;
            C19117j c19117jM78063b = C19117j.m78063b();
            c19117jM78063b.getClass();
            int i6 = i5 != 4 ? i5 != 18 ? i5 != 19 ? 0 : 3 : 2 : 1;
            if (i6 > 0) {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (i6 == 1) {
                        c19117jM78063b.f70414e = jCurrentTimeMillis;
                    } else if (i6 != 2) {
                        if (i6 == 3) {
                            c19117jM78063b.f70418i = jCurrentTimeMillis;
                        }
                        int iM78067b = c19117jM78063b.m78067b(i6) + 1;
                        if (i6 != 1) {
                            c19117jM78063b.f70415f = iM78067b;
                        } else if (i6 != 2) {
                            if (i6 == 3) {
                                c19117jM78063b.f70419j = iM78067b;
                            }
                            c19117jM78063b.f70412c = jCurrentTimeMillis;
                            c19117jM78063b.f70413d++;
                            C19202e.m78157a().m78161a(new C19116i(c19117jM78063b), 1);
                        } else {
                            c19117jM78063b.f70417h = iM78067b;
                        }
                        c19117jM78063b.f70412c = jCurrentTimeMillis;
                        c19117jM78063b.f70413d++;
                        C19202e.m78157a().m78161a(new C19116i(c19117jM78063b), 1);
                    } else {
                        c19117jM78063b.f70416g = jCurrentTimeMillis;
                    }
                    int iM78067b2 = c19117jM78063b.m78067b(i6) + 1;
                    if (i6 != 1) {
                    }
                    c19117jM78063b.f70412c = jCurrentTimeMillis;
                    c19117jM78063b.f70413d++;
                    C19202e.m78157a().m78161a(new C19116i(c19117jM78063b), 1);
                } catch (Throwable unused) {
                }
            }
        }
        if (c18183t != null && (abstractC17852f = this.f67570a) != null && (c18016a = abstractC17852f.f66028c) != null && this.f67571b != null) {
            int iM78310y = AbstractC19244h.m78310y(C19229g.m78213f().m78225d());
            AbstractC18079h abstractC18079h2 = this.f67571b;
            synchronized (abstractC18079h2) {
                i = abstractC18079h2.f66747I;
            }
            if (i <= 0 || this.f67571b.m77076b() <= 0) {
                iM77079c = 0;
                iM77076b = 0;
            } else {
                iM77079c = this.f67571b.m77079c();
                iM77076b = this.f67571b.m77076b();
            }
            if (iM77079c <= 0 || iM77076b <= 0) {
                AbstractC18079h abstractC18079h3 = this.f67571b;
                int i7 = abstractC18079h3.f66749K;
                iM77076b = abstractC18079h3.f66750L;
                iM77079c = i7;
            }
            char c = (iM77079c <= 0 || iM77076b <= 0 || iM77079c <= iM77076b) ? (char) 1 : (char) 2;
            int i8 = c18183t.f67577a;
            int i9 = c18183t.f67578b;
            boolean z3 = i8 == 5 || i8 == 6 || i8 == 7;
            int iM77346b = C18333o.m77346b(i8, i9);
            if (!z3 && (iM77346b == 0 || iM77346b == 1)) {
                z = true;
            }
            int i10 = iM77346b == 2 ? 1 : iM77346b == 5 ? 3 : iM77346b == 1 ? 4 : 2;
            AbstractC18079h abstractC18079h4 = this.f67571b;
            if (abstractC18079h4 != null && c18016a.f66605r != null) {
                C18240c c18240c = new C18240c(String.valueOf(c18016a.f66589b), "66");
                c18240c.f67763a = "1004736";
                c18240c.m77297a(c18016a);
                c18240c.f67774l = String.valueOf(c18016a.f66589b);
                if (abstractC18079h4 instanceof C18073b) {
                    c18240c.f67775m = abstractC18079h4.f66765a;
                    c18240c.f67776n = ((C18073b) abstractC18079h4).f67010o0;
                }
                c18240c.f67777o = 1 == abstractC18079h4.f67002g0 ? "2" : "1";
                AbstractC18075d abstractC18075d2 = c18016a.f66605r;
                c18240c.f67778p = (abstractC18075d2 == null || C19229g.m78213f().m78221a("sensor_deny") || ((i2 = abstractC18075d2.f66851S1) > 0 ? i2 != 1 : abstractC18075d2.f66825K != 1)) ? "2" : "1";
                c18240c.f67779q = iM78310y == 1 ? "2" : "1";
                c18240c.f67780r = c == 1 ? "2" : "1";
                c18240c.f67781s = "";
                c18240c.f67782t = i10 + "";
                c18240c.f67783u = z ? "1" : "2";
                if (i10 == 1) {
                    AbstractC18075d abstractC18075d3 = c18016a.f66605r;
                    int i11 = abstractC18075d3.f66839O1;
                    if (i11 == 1) {
                        int i12 = abstractC18075d3.f66842P1;
                        List list = abstractC18075d3.f66845Q1;
                        if (list != null && !list.isEmpty()) {
                            c18240c.f67784v = list.toString() + SymbolExpUtil.SYMBOL_COMMA + i12;
                        }
                    } else if (i11 == 2) {
                        c18240c.f67784v = AbstractC19212g.m78189a(new StringBuilder(), c18016a.f66605r.f66848R1, "");
                    }
                    c18240c.f67785w = i11 + "";
                }
                if (i10 == 3) {
                    JSONArray jSONArray = new JSONArray();
                    float f = abstractC18075d2.f66860V1;
                    float f2 = abstractC18075d2.f66863W1;
                    float f3 = abstractC18075d2.f66866X1;
                    try {
                        jSONArray.put(f);
                        jSONArray.put(f2);
                        jSONArray.put(f3);
                    } catch (Throwable unused2) {
                    }
                    c18240c.f67786x = jSONArray.toString();
                } else if (i10 == 4) {
                    c18240c.f67787y = AbstractC19212g.m78189a(new StringBuilder(), abstractC18075d2.f66854T1, "");
                }
                c18240c.f67788z = AbstractC19212g.m78189a(new StringBuilder(), abstractC18075d2.f66857U1, "");
                c18240c.f67743A = AbstractC19212g.m78189a(new StringBuilder(), abstractC18079h4.f66783o, "");
                c18240c.f67744B = abstractC18079h4.f66780l;
                c18240c.f67745C = abstractC18079h4.f66779k;
                c18240c.f67747E = c18016a.f66598k;
                AbstractC19029h.m77931a(c18240c);
            }
        }
        if (!z2 || this.f67572c.f67735v) {
            C19202e.m78157a().m78162a(new RunnableC18172i(this, c18183t));
        }
    }

    @Override // com.smartdigimkt.p1359l1.InterfaceC18164a
    public final void onAdClosed() {
        C19202e.m78157a().m78162a(new RunnableC18176m(this));
    }

    @Override // com.smartdigimkt.p1359l1.InterfaceC18164a
    public final void onAdShow(C18183t c18183t) {
        AbstractC17852f abstractC17852f;
        C18147b c18147b;
        AbstractC18079h abstractC18079h = this.f67571b;
        if (abstractC18079h instanceof C18073b) {
            C18073b c18073b = (C18073b) abstractC18079h;
            if (c18073b.f66737v0 == 1) {
                C17544k c17544kM76508a = C17544k.m76508a();
                c17544kM76508a.getClass();
                C19202e.m78157a().m78165c(new RunnableC17541h(c17544kM76508a, c18073b));
                if (this.f67572c != null && !this.f67573d) {
                    this.f67573d = true;
                    C17549p c17549pM76513b = C17549p.m76513b();
                    String str = this.f67572c.f67705a;
                    c17549pM76513b.getClass();
                    C19202e.m78157a().m78165c(new RunnableC17547n(c17549pM76513b, str, c18073b));
                }
            }
        }
        Map map = this.f67570a.f66033h;
        if (c18183t != null) {
            int i = this.f67571b.f66752N;
            int i2 = c18183t.f67581e;
            if (map != null) {
                map.put(C4489a.b.f10531b, Integer.valueOf(i));
                map.put(C4489a.b.f10532c, Integer.valueOf(c18183t.f67581e));
            }
            C18238a c18238a = this.f67572c;
            if (c18238a != null) {
                c18238a.f67736w = i;
                c18238a.f67737x = i2;
            }
        }
        if (c18183t != null) {
            int i3 = this.f67570a.f66028c.f66589b;
            if (i3 == 1) {
                if (map != null) {
                    map.put(C4489a.b.f10533d, Integer.valueOf(c18183t.f67579c));
                    map.put(C4489a.b.f10534e, Integer.valueOf(c18183t.f67583g));
                }
                C18238a c18238a2 = this.f67572c;
                c18238a2.f67685G = c18183t.f67579c;
                c18238a2.f67684F = c18183t.f67583g;
            } else if (i3 == 3 && map != null) {
                map.put(C4489a.b.f10534e, Integer.valueOf(c18183t.f67583g));
                map.put(C4489a.b.f10535f, Integer.valueOf(c18183t.f67580d));
                int i4 = c18183t.f67582f ? c18183t.f67580d == 1 ? 3 : 1 : c18183t.f67580d == 1 ? 4 : 2;
                map.put(C4489a.b.f10536g, Integer.valueOf(i4));
                C18238a c18238a3 = this.f67572c;
                c18238a3.f67686H = c18183t.f67580d;
                c18238a3.f67684F = c18183t.f67583g;
                c18238a3.f67683E = i4;
            }
        }
        C19025d.m77907a(C19229g.m78213f().m78225d()).m77909a(4, this.f67572c);
        C18238a c18238a4 = this.f67572c;
        if (c18238a4 != null && !c18238a4.f67735v && (abstractC17852f = this.f67570a) != null && (c18147b = abstractC17852f.f66036k) != null) {
            double d = c18147b.f67445A;
            String str2 = c18147b.f67474y;
            if (c18147b.f67471v) {
                double d2 = d > 0.0d ? c18147b.f67436d * d : c18147b.f67436d;
                if (TextUtils.isEmpty(str2)) {
                    str2 = c18147b.f67441i;
                }
                if (!TextUtils.isEmpty(str2)) {
                    new C18250h(str2.replace(C4515c.f10820b, C17492b0.m76483a(c18147b, d2))).mo76528a(0, (InterfaceC18021b) null);
                }
            } else {
                String strReplace = c18147b.f67441i;
                if (!TextUtils.isEmpty(strReplace)) {
                    SDMLossInfo sDMLossInfo = c18147b.f67472w;
                    if (sDMLossInfo != null) {
                        SDMLossInfo.LOSS_REASON lossReason = sDMLossInfo.getLossReason();
                        String str3 = "103";
                        if (lossReason != null) {
                            int i5 = AbstractC17490a0.f65029a[lossReason.ordinal()];
                            if (i5 == 1) {
                                str3 = "100";
                            } else if (i5 == 2) {
                                str3 = "2";
                            } else if (i5 == 3) {
                                str3 = "102";
                            }
                        }
                        strReplace = strReplace.replace(C4515c.f10822d, str3);
                    }
                    new C18250h(strReplace).mo76528a(0, (InterfaceC18021b) null);
                }
            }
        }
        C19202e.m78157a().m78162a(new RunnableC18171h(this, c18183t));
    }

    @Override // com.smartdigimkt.p1359l1.InterfaceC18164a
    public final void onDeeplinkCallback(boolean z) {
        AbstractC18075d abstractC18075d = this.f67571b.f66791w;
        boolean z2 = abstractC18075d != null && this.f67575f <= abstractC18075d.f66800B1;
        if (this.f67572c.f67735v || z2) {
            return;
        }
        C19202e.m78157a().m78162a(new RunnableC18177n(this, z));
    }

    @Override // com.smartdigimkt.p1359l1.InterfaceC18170g
    public final void onRewarded() {
        C19202e.m78157a().m78162a(new RunnableC18175l(this));
    }

    @Override // com.smartdigimkt.p1359l1.InterfaceC18164a
    public final void onShowFailed(C17633f c17633f) {
        C19202e.m78157a().m78162a(new RunnableC18178o(this, c17633f));
    }

    @Override // com.smartdigimkt.p1359l1.InterfaceC18170g
    public final void onVideoAdPlayEnd() {
        C19025d.m77907a(C19229g.m78213f().m78225d()).m77909a(9, this.f67572c);
        C19202e.m78157a().m78162a(new RunnableC18174k(this));
    }

    @Override // com.smartdigimkt.p1359l1.InterfaceC18170g
    public final void onVideoAdPlayStart() {
        C19025d.m77907a(C19229g.m78213f().m78225d()).m77909a(8, this.f67572c);
        C19202e.m78157a().m78162a(new RunnableC18173j(this));
    }
}
