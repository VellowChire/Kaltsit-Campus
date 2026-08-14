package com.smartdigimkt.p1439y1;

import android.text.TextUtils;
import com.alibaba.wireless.security.SecExceptionCode;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1308d0.C17639l;
import com.smartdigimkt.p1330g2.AbstractC17949c;
import com.smartdigimkt.p1330g2.AbstractC17955f;
import com.smartdigimkt.p1330g2.C17976z;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18079h;
import com.smartdigimkt.p1343i3.C18081j;
import com.smartdigimkt.p1404s3.C18865b;
import com.smartdigimkt.p1404s3.C18867d;
import com.smartdigimkt.p1415u1.InterfaceC19011k;
import com.smartdigimkt.p1419v.AbstractC19070p;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.smartdigimkt.y1.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C19218a implements InterfaceC19011k {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19221d f70809a;

    public C19218a(C19221d c19221d) {
        this.f70809a = c19221d;
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19011k
    /* JADX INFO: renamed from: a */
    public final void mo77556a() {
        C19221d c19221d = this.f70809a;
        String str = c19221d.f70812a;
        c19221d.m78200a(107);
        C19221d c19221d2 = this.f70809a;
        InterfaceC19220c interfaceC19220c = c19221d2.f70821j;
        if (interfaceC19220c != null) {
            C17639l c17639lMo77040a = interfaceC19220c.mo77040a();
            AbstractC19070p.m77974a(5, c19221d2.f70815d, c17639lMo77040a);
            AbstractC19070p.m77974a(31, c19221d2.f70815d, c17639lMo77040a);
        }
        InterfaceC19011k interfaceC19011k = this.f70809a.f70820i;
        if (interfaceC19011k != null) {
            interfaceC19011k.mo77556a();
        }
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19011k
    /* JADX INFO: renamed from: b */
    public final void mo77561b(long j) {
        C18081j c18081j;
        HashMap map;
        if (this.f70809a.f70818g != null) {
            HashMap map2 = new HashMap();
            map2.put("video_progress", Long.valueOf(j));
            this.f70809a.f70818g.m76932a(map2);
        }
        this.f70809a.m78200a(125);
        C19221d c19221d = this.f70809a;
        AbstractC18074c abstractC18074c = c19221d.f70815d;
        if ((abstractC18074c instanceof AbstractC18079h) && (c18081j = ((AbstractC18079h) abstractC18074c).f67004i0) != null && (map = c18081j.f67025G) != null && map.size() > 0) {
            if (c19221d.f70830s == null) {
                c19221d.f70830s = new ConcurrentHashMap();
            }
            long j2 = j / 1000;
            for (Integer num : map.keySet()) {
                if (c19221d.f70830s.get(num) == null || !((Boolean) c19221d.f70830s.get(num)).booleanValue()) {
                    if (j2 >= num.intValue() && c19221d.f70821j != null) {
                        c19221d.f70830s.put(num, Boolean.TRUE);
                        C17639l c17639lMo77040a = c19221d.f70821j.mo77040a();
                        c17639lMo77040a.f65419h.f65435h = num.intValue();
                        AbstractC19070p.m77974a(32, c19221d.f70815d, c17639lMo77040a);
                    }
                }
            }
        }
        InterfaceC19011k interfaceC19011k = this.f70809a.f70820i;
        if (interfaceC19011k != null) {
            interfaceC19011k.mo77561b(j);
        }
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19011k
    /* JADX INFO: renamed from: c */
    public final void mo77562c() {
        C19221d c19221d = this.f70809a;
        String str = c19221d.f70812a;
        InterfaceC19011k interfaceC19011k = c19221d.f70820i;
        if (interfaceC19011k != null) {
            interfaceC19011k.mo77562c();
        }
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19011k
    /* JADX INFO: renamed from: d */
    public final void mo77563d() {
        C19221d c19221d = this.f70809a;
        String str = c19221d.f70812a;
        InterfaceC19220c interfaceC19220c = c19221d.f70821j;
        if (interfaceC19220c != null) {
            C17639l c17639lMo77040a = interfaceC19220c.mo77040a();
            c17639lMo77040a.f65418g = c19221d.f70821j.mo77041b();
            AbstractC19070p.m77974a(13, c19221d.f70815d, c17639lMo77040a);
        }
        InterfaceC19011k interfaceC19011k = this.f70809a.f70820i;
        if (interfaceC19011k != null) {
            interfaceC19011k.mo77563d();
        }
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19011k
    /* JADX INFO: renamed from: e */
    public final void mo77564e() {
        C18865b c18865b;
        String str = this.f70809a.f70812a;
        C18867d c18867dM77611a = C18867d.m77611a();
        String str2 = this.f70809a.f70815d.f66777i;
        synchronized (c18867dM77611a) {
            if (!TextUtils.isEmpty(str2) && (c18865b = (C18865b) c18867dM77611a.f68892a.get(str2)) != null) {
                c18865b.m77607c();
                c18865b.f68882k = true;
                if (c18865b.m77607c()) {
                    c18865b.m77608d();
                    c18865b.f68878g = 1;
                    c18865b.m77576b();
                }
            }
        }
        InterfaceC19011k interfaceC19011k = this.f70809a.f70820i;
        if (interfaceC19011k != null) {
            interfaceC19011k.mo77564e();
        }
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19011k
    /* JADX INFO: renamed from: f */
    public final void mo77565f() {
        C17976z c17976z;
        C18016a c18016a;
        C19221d c19221d = this.f70809a;
        String str = c19221d.f70812a;
        c19221d.m78200a(101);
        C19221d c19221d2 = this.f70809a;
        AbstractC17949c abstractC17949c = c19221d2.f70818g;
        if (abstractC17949c != null) {
            long videoLength = c19221d2.f70819h.getVideoLength();
            ArrayList arrayList = abstractC17949c.f66454e;
            if (arrayList == null || arrayList.size() <= 0) {
                c17976z = null;
                if (c17976z != null && (c18016a = c17976z.f66465c) != null && !TextUtils.equals(String.valueOf(c18016a.f66589b), "4")) {
                    c17976z.f66526j = videoLength;
                }
            } else {
                for (AbstractC17955f abstractC17955f : abstractC17949c.f66454e) {
                    if (abstractC17955f instanceof C17976z) {
                        c17976z = (C17976z) abstractC17955f;
                        break;
                    }
                }
                c17976z = null;
                if (c17976z != null) {
                    c17976z.f66526j = videoLength;
                }
            }
        }
        this.f70809a.f70822k = System.currentTimeMillis();
        C19221d c19221d3 = this.f70809a;
        InterfaceC19220c interfaceC19220c = c19221d3.f70821j;
        if (interfaceC19220c != null) {
            AbstractC19070p.m77974a(1, c19221d3.f70815d, interfaceC19220c.mo77040a());
        }
        InterfaceC19011k interfaceC19011k = this.f70809a.f70820i;
        if (interfaceC19011k != null) {
            interfaceC19011k.mo77565f();
            this.f70809a.f70820i.mo77561b(0L);
        }
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19011k
    /* JADX INFO: renamed from: g */
    public final void mo77566g() {
        C19221d c19221d = this.f70809a;
        String str = c19221d.f70812a;
        InterfaceC19220c interfaceC19220c = c19221d.f70821j;
        if (interfaceC19220c != null) {
            C17639l c17639lMo77040a = interfaceC19220c.mo77040a();
            c17639lMo77040a.f65418g = c19221d.f70821j.mo77041b();
            AbstractC19070p.m77974a(14, c19221d.f70815d, c17639lMo77040a);
        }
        InterfaceC19011k interfaceC19011k = this.f70809a.f70820i;
        if (interfaceC19011k != null) {
            interfaceC19011k.mo77566g();
        }
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19011k
    /* JADX INFO: renamed from: a */
    public final void mo77559a(C17633f c17633f) {
        String str = this.f70809a.f70812a;
        c17633f.m76608a();
        if (this.f70809a.f70818g != null) {
            HashMap map = new HashMap();
            map.put("video_play_fail_message", c17633f.m76608a());
            this.f70809a.f70818g.m76932a(map);
        }
        this.f70809a.m78200a(108);
        C19221d c19221d = this.f70809a;
        InterfaceC19220c interfaceC19220c = c19221d.f70821j;
        if (interfaceC19220c != null) {
            C17639l c17639lMo77040a = interfaceC19220c.mo77040a();
            c17639lMo77040a.f65419h = c19221d.m78199a(false);
            AbstractC19070p.m77974a(17, c19221d.f70815d, c17639lMo77040a);
        }
        InterfaceC19011k interfaceC19011k = this.f70809a.f70820i;
        if (interfaceC19011k != null) {
            interfaceC19011k.mo77559a(c17633f);
        }
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19011k
    /* JADX INFO: renamed from: a */
    public final void mo77557a(int i) {
        C19221d c19221d = this.f70809a;
        InterfaceC19220c interfaceC19220c = c19221d.f70821j;
        if (interfaceC19220c != null) {
            C17639l c17639lMo77040a = interfaceC19220c.mo77040a();
            if (i == 25) {
                AbstractC19070p.m77974a(2, c19221d.f70815d, c17639lMo77040a);
            } else if (i == 50) {
                AbstractC19070p.m77974a(3, c19221d.f70815d, c17639lMo77040a);
            } else if (i == 75) {
                AbstractC19070p.m77974a(4, c19221d.f70815d, c17639lMo77040a);
            }
        }
        InterfaceC19011k interfaceC19011k = this.f70809a.f70820i;
        if (interfaceC19011k != null) {
            interfaceC19011k.mo77557a(i);
        }
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19011k
    /* JADX INFO: renamed from: b */
    public final void mo77560b() {
        C19221d c19221d = this.f70809a;
        String str = c19221d.f70812a;
        InterfaceC19220c interfaceC19220c = c19221d.f70821j;
        if (interfaceC19220c != null) {
            C17639l c17639lMo77040a = interfaceC19220c.mo77040a();
            c17639lMo77040a.f65418g = c19221d.f70821j.mo77041b();
            AbstractC19070p.m77974a(12, c19221d.f70815d, c17639lMo77040a);
        }
        InterfaceC19011k interfaceC19011k = this.f70809a.f70820i;
        if (interfaceC19011k != null) {
            interfaceC19011k.mo77560b();
        }
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19011k
    /* JADX INFO: renamed from: a */
    public final void mo77558a(long j) {
        C19221d c19221d = this.f70809a;
        String str = c19221d.f70812a;
        if (c19221d.f70818g != null) {
            HashMap map = new HashMap();
            map.put("video_length", Long.valueOf(j));
            this.f70809a.f70818g.m76932a(map);
        }
        this.f70809a.m78200a(SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE);
        C19221d c19221d2 = this.f70809a;
        InterfaceC19220c interfaceC19220c = c19221d2.f70821j;
        if (interfaceC19220c != null) {
            AbstractC19070p.m77974a(35, c19221d2.f70815d, interfaceC19220c.mo77040a());
        }
        InterfaceC19011k interfaceC19011k = this.f70809a.f70820i;
        if (interfaceC19011k != null) {
            interfaceC19011k.mo77558a(j);
        }
    }
}
