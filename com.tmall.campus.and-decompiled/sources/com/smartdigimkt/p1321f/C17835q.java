package com.smartdigimkt.p1321f;

import android.text.TextUtils;
import com.smartdigimkt.p1327g.C17889o;
import com.smartdigimkt.p1327g.C17890p;
import com.smartdigimkt.p1327g.C17892r;
import com.smartdigimkt.p1327g.InterfaceC17871a;
import com.smartdigimkt.p1327g.RunnableC17884j;
import com.smartdigimkt.p1339i.C18030i;
import com.smartdigimkt.p1339i.RunnableC18023b;
import com.smartdigimkt.p1339i.RunnableC18024c;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18079h;
import com.smartdigimkt.p1367m3.C18240c;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1440y2.C19229g;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.smartdigimkt.f.q */
/* JADX INFO: loaded from: classes6.dex */
public final class C17835q implements InterfaceC17871a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17839u f65975a;

    public C17835q(C17839u c17839u) {
        this.f65975a = c17839u;
    }

    @Override // com.smartdigimkt.p1327g.InterfaceC17871a
    /* JADX INFO: renamed from: a */
    public final void mo76799a(C17892r c17892r, long j, long j2) {
        String str = c17892r.f66152o;
        this.f65975a.f65985b.size();
        ConcurrentHashMap concurrentHashMap = this.f65975a.f65986c;
        if (concurrentHashMap != null) {
            concurrentHashMap.put(c17892r.f66152o, c17892r);
        }
        if (j < j2) {
            C17839u c17839u = this.f65975a;
            String str2 = "正在下载： " + c17892r.f66140c;
            c17839u.getClass();
            C19202e.m78157a().m78162a(new RunnableC17838t(c17839u, str2));
            C18030i c18030iM77030a = C18030i.m77030a(this.f65975a.f65984a);
            c18030iM77030a.getClass();
            C19202e.m78157a().m78162a(new RunnableC18023b(j, j2, c17892r, c18030iM77030a, true));
        }
        this.f65975a.m76816e(c17892r);
        C17889o c17889o = this.f65975a.f65998o;
        if (c17889o != null) {
            c17889o.m76851a(c17892r, "at_offer_action_1");
        }
        this.f65975a.m76817f(c17892r);
        AbstractC19029h.m77934a(c17892r.f66138a, c17892r.f66143f, c17892r.f66139b, 1, (String) null, 0L, j2, c17892r.f66147j, 0, 0L);
    }

    @Override // com.smartdigimkt.p1327g.InterfaceC17871a
    /* JADX INFO: renamed from: b */
    public final void mo76802b(C17892r c17892r, long j, long j2) {
        if (c17892r == null) {
            return;
        }
        C18030i c18030iM77030a = C18030i.m77030a(this.f65975a.f65984a);
        c18030iM77030a.getClass();
        C19202e.m78157a().m78162a(new RunnableC18023b(j, j2, c17892r, c18030iM77030a, false));
        C17889o c17889o = this.f65975a.f65998o;
        if (c17889o != null) {
            c17889o.f66123c.m78164b(new RunnableC17884j(c17889o, c17892r));
        }
        ConcurrentHashMap concurrentHashMap = this.f65975a.f65986c;
        if (concurrentHashMap != null) {
            if (c17892r.f66133C != 2) {
                c17892r.f66133C = concurrentHashMap.size() < 2 ? 1 : 2;
            }
        }
    }

    @Override // com.smartdigimkt.p1327g.InterfaceC17871a
    /* JADX INFO: renamed from: a */
    public final void mo76798a(C17892r c17892r, long j) {
        String str;
        int i;
        String str2;
        if (c17892r == null) {
            return;
        }
        C18030i c18030iM77030a = C18030i.m77030a(this.f65975a.f65984a);
        c18030iM77030a.getClass();
        C19202e.m78157a().m78162a(new RunnableC18024c(c18030iM77030a, c17892r));
        C17839u c17839u = this.f65975a;
        c17839u.getClass();
        int i2 = C19229g.m78213f().f70877l ? 1 : 2;
        C17890p c17890p = c17839u.f66000q;
        if (c17890p != null) {
            c17890p.m76854a(c17892r, i2);
        }
        this.f65975a.m76816e(c17892r);
        C17889o c17889o = this.f65975a.f65998o;
        if (c17889o != null) {
            c17889o.m76851a(c17892r, "at_offer_action_2");
        }
        this.f65975a.f65988e.remove(c17892r.f66152o);
        this.f65975a.f65986c.remove(c17892r.f66152o);
        C17839u c17839u2 = this.f65975a;
        if (c17839u2.f65989f == null) {
            c17839u2.f65989f = new ConcurrentHashMap();
        }
        this.f65975a.f65989f.put(c17892r.f66152o, c17892r);
        this.f65975a.m76810b();
        this.f65975a.m76817f(c17892r);
        AbstractC19029h.m77934a(c17892r.f66138a, c17892r.f66143f, c17892r.f66139b, 2, (String) null, j, c17892r.f66145h, c17892r.f66147j, 0, 0L);
        String str3 = c17892r.f66138a;
        String str4 = c17892r.f66157t;
        long j2 = c17892r.f66132B;
        String str5 = c17892r.f66159v;
        String str6 = c17892r.f66158u;
        AbstractC18074c abstractC18074c = c17892r.f66147j;
        if (abstractC18074c instanceof AbstractC18079h) {
            str = ((AbstractC18079h) abstractC18074c).f67010o0;
        } else {
            str = "";
        }
        String str7 = c17892r.f66143f;
        String strM76856a = c17892r.m76856a();
        String str8 = c17892r.f66142e;
        int i3 = c17892r.f66161x;
        if (TextUtils.isEmpty(c17892r.f66135E)) {
            c17892r.f66135E = "1";
        }
        String str9 = c17892r.f66135E;
        String strValueOf = String.valueOf(c17892r.f66134D);
        int i4 = c17892r.f66133C;
        long j3 = c17892r.f66145h;
        long j4 = c17892r.f66146i;
        AbstractC18074c abstractC18074c2 = c17892r.f66147j;
        String str10 = abstractC18074c2 != null ? abstractC18074c2.f66761W : null;
        if (abstractC18074c2 != null) {
            str2 = abstractC18074c2.f66762X;
            i = i4;
        } else {
            i = i4;
            str2 = null;
        }
        C18240c c18240c = new C18240c(null, str5);
        c18240c.f67763a = "1004711";
        c18240c.f67764b = str3;
        c18240c.f67759Q = str10;
        c18240c.f67760R = str2;
        c18240c.f67765c = str4;
        c18240c.f67770h = String.valueOf(j2);
        c18240c.f67774l = str5;
        c18240c.f67775m = str6;
        c18240c.f67776n = str;
        c18240c.f67777o = str7;
        if (!TextUtils.isEmpty(strM76856a)) {
            c18240c.f67778p = String.valueOf(strM76856a.contains("data/data") ? 1 : 2);
        }
        c18240c.f67779q = str8;
        c18240c.f67780r = String.valueOf(i3);
        c18240c.f67781s = str9;
        if (!"1".equals(str9)) {
            c18240c.f67782t = strValueOf;
        }
        c18240c.f67783u = String.valueOf(i);
        c18240c.f67784v = String.valueOf(j3 / 1024.0f);
        c18240c.f67785w = String.valueOf(j4);
        AbstractC19029h.m77931a(c18240c);
    }

    @Override // com.smartdigimkt.p1327g.InterfaceC17871a
    /* JADX INFO: renamed from: a */
    public final void mo76801a(C17892r c17892r, String str) {
        if (c17892r == null) {
            return;
        }
        c17892r.m76857a(4);
        C17839u c17839u = this.f65975a;
        String str2 = "下载失败： " + c17892r.f66140c;
        c17839u.getClass();
        C19202e.m78157a().m78162a(new RunnableC17838t(c17839u, str2));
        C18030i c18030iM77030a = C18030i.m77030a(this.f65975a.f65984a);
        c18030iM77030a.getClass();
        C19202e.m78157a().m78162a(new RunnableC18023b(0L, 100L, c17892r, c18030iM77030a, true));
        this.f65975a.m76816e(c17892r);
        this.f65975a.f65988e.remove(c17892r.f66152o);
        this.f65975a.f65986c.remove(c17892r.f66152o);
        C17839u c17839u2 = this.f65975a;
        if (c17839u2.f65992i == null) {
            c17839u2.f65992i = new ConcurrentHashMap();
        }
        this.f65975a.f65992i.put(c17892r.f66152o, c17892r);
        this.f65975a.m76810b();
        this.f65975a.m76817f(c17892r);
        AbstractC19029h.m77934a(c17892r.f66138a, c17892r.f66143f, c17892r.f66139b, 3, str, 0L, c17892r.f66145h, c17892r.f66147j, 0, 0L);
    }

    @Override // com.smartdigimkt.p1327g.InterfaceC17871a
    /* JADX INFO: renamed from: a */
    public final void mo76800a(C17892r c17892r, long j, long j2, int i) {
        String str = c17892r.f66152o;
        c17892r.m76857a(2);
        this.f65975a.m76816e(c17892r);
        this.f65975a.f65986c.remove(c17892r.f66152o);
        if (i == 2) {
            C18030i c18030iM77030a = C18030i.m77030a(this.f65975a.f65984a);
            c18030iM77030a.getClass();
            C19202e.m78157a().m78162a(new RunnableC18023b(j, j2, c17892r, c18030iM77030a, true));
            ConcurrentHashMap concurrentHashMap = this.f65975a.f65987d;
            if (concurrentHashMap != null) {
                concurrentHashMap.put(c17892r.f66152o, c17892r);
            }
            this.f65975a.m76810b();
        }
        this.f65975a.m76817f(c17892r);
    }
}
