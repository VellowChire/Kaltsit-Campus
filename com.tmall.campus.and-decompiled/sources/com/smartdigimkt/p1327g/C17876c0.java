package com.smartdigimkt.p1327g;

import com.anythink.core.common.inner.p124b.C4691b;
import com.smartdigimkt.p1343i3.AbstractC18074c;

/* JADX INFO: renamed from: com.smartdigimkt.g.c0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C17876c0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17878d0 f66093a;

    public C17876c0(C17878d0 c17878d0) {
        this.f66093a = c17878d0;
    }

    /* JADX INFO: renamed from: a */
    public final void m76843a(int i) {
        C17892r c17892r;
        C17892r c17892r2;
        C17892r c17892r3;
        int iM76859a = AbstractC17895u.m76859a(i);
        if (iM76859a == 2) {
            C17892r c17892r4 = this.f66093a.f66083a;
            if (c17892r4 != null) {
                AbstractC18074c abstractC18074c = c17892r4.f66147j;
                if (abstractC18074c != null) {
                    abstractC18074c.f66746H = 4;
                }
                c17892r4.f66156s = EnumC17875c.LOADING;
                return;
            }
            return;
        }
        if (iM76859a == 3) {
            C17892r c17892r5 = this.f66093a.f66083a;
            if (c17892r5 != null) {
                AbstractC18074c abstractC18074c2 = c17892r5.f66147j;
                if (abstractC18074c2 != null) {
                    abstractC18074c2.f66746H = 7;
                }
                c17892r5.f66156s = EnumC17875c.PAUSE;
            }
            C17878d0 c17878d0 = this.f66093a;
            InterfaceC17871a interfaceC17871a = c17878d0.f66096d;
            if (interfaceC17871a == null || (c17892r = c17878d0.f66083a) == null) {
                return;
            }
            interfaceC17871a.mo76800a(c17892r, c17892r.f66144g, c17892r.f66145h, 2);
            return;
        }
        if (iM76859a == 4) {
            C17892r c17892r6 = this.f66093a.f66083a;
            if (c17892r6 != null) {
                AbstractC18074c abstractC18074c3 = c17892r6.f66147j;
                if (abstractC18074c3 != null) {
                    abstractC18074c3.f66746H = 7;
                }
                c17892r6.f66156s = EnumC17875c.STOP;
            }
            C17878d0 c17878d02 = this.f66093a;
            InterfaceC17871a interfaceC17871a2 = c17878d02.f66096d;
            if (interfaceC17871a2 == null || (c17892r2 = c17878d02.f66083a) == null) {
                return;
            }
            interfaceC17871a2.mo76800a(c17892r2, c17892r2.f66144g, c17892r2.f66145h, 3);
            return;
        }
        if (iM76859a != 5) {
            if (iM76859a == 6 && (c17892r3 = this.f66093a.f66083a) != null) {
                AbstractC18074c abstractC18074c4 = c17892r3.f66147j;
                if (abstractC18074c4 != null) {
                    abstractC18074c4.f66746H = 6;
                }
                c17892r3.f66156s = EnumC17875c.FAIL;
                return;
            }
            return;
        }
        C17892r c17892r7 = this.f66093a.f66083a;
        if (c17892r7 != null) {
            AbstractC18074c abstractC18074c5 = c17892r7.f66147j;
            if (abstractC18074c5 != null) {
                abstractC18074c5.f66746H = 5;
            }
            c17892r7.f66156s = EnumC17875c.FINISH;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m76844a(int i, String str) {
        String str2;
        C17878d0 c17878d0 = this.f66093a;
        InterfaceC17871a interfaceC17871a = c17878d0.f66096d;
        if (interfaceC17871a != null) {
            C17892r c17892r = c17878d0.f66083a;
            if (i == 1) {
                str2 = "10001";
            } else {
                str2 = i == 2 ? C4691b.f13849d : C4691b.f13847b;
            }
            interfaceC17871a.mo76801a(c17892r, "code[ " + str2 + " ],desc[ " + str + " ]");
        }
    }
}
