package com.anythink.core.common.p157m.p161c;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.common.p157m.p160b.C4872d;
import com.anythink.core.common.p157m.p160b.C4874f;
import com.anythink.core.common.p157m.p160b.C4875g;
import com.anythink.core.common.p202v.C5173ad;
import java.util.Map;

/* JADX INFO: renamed from: com.anythink.core.common.m.c.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4878a extends AbstractC4881d {
    public C4878a(Context context) {
        super(context);
    }

    @Override // com.anythink.core.common.p157m.p161c.AbstractC4881d, com.anythink.core.common.p157m.p161c.InterfaceC4886i
    /* JADX INFO: renamed from: a */
    public final C4874f mo11705a(C4872d c4872d) {
        if (!mo11707b(c4872d)) {
            return null;
        }
        C4874f c4874fMo11705a = super.mo11705a(c4872d);
        if (c4874fMo11705a != null && c4874fMo11705a.m11698e()) {
            c4874fMo11705a.m11695b(699);
        }
        return c4874fMo11705a;
    }

    @Override // com.anythink.core.common.p157m.p161c.InterfaceC4886i
    /* JADX INFO: renamed from: a */
    public final void mo11706a(C4874f c4874f, C4872d c4872d) {
        if (!mo11707b(c4872d) || c4874f == null) {
            return;
        }
        int iM11696c = c4874f.m11696c();
        String strM11694b = c4874f.m11694b();
        long jM11697d = c4874f.m11697d();
        if (iM11696c != 699 || jM11697d <= 0) {
            return;
        }
        synchronized (this.f15014d) {
            try {
                Map<String, Long> map = this.f15013c;
                if (map != null) {
                    map.put(strM11694b, Long.valueOf(jM11697d));
                }
                C5173ad.m14308a(this.f15012b, "anythink_app_pl_cl_retry", strM11694b, jM11697d);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.anythink.core.common.p157m.p161c.AbstractC4881d
    /* JADX INFO: renamed from: b */
    public final boolean mo11707b(C4872d c4872d) {
        if (this.f15012b != null && c4872d != null) {
            String strM11687b = c4872d.m11687b();
            String strM11686a = c4872d.m11686a();
            if ((C4875g.f14987b.equals(strM11687b) || C4875g.f14986a.equals(strM11687b) || C4875g.f14990e.equals(strM11687b)) && !TextUtils.isEmpty(strM11686a)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private void m11704a(String str, long j) {
        Map<String, Long> map = this.f15013c;
        if (map != null) {
            map.put(str, Long.valueOf(j));
        }
        C5173ad.m14308a(this.f15012b, "anythink_app_pl_cl_retry", str, j);
    }
}
