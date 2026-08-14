package com.smartdigimkt.p1418u4;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.common.p117d.C4570t;
import com.smartdigimkt.p1399r4.C18806c;
import com.smartdigimkt.p1399r4.C18807d;
import com.smartdigimkt.p1399r4.InterfaceC18804a;
import com.smartdigimkt.p1405s4.C18898z;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.smartdigimkt.u4.e */
/* JADX INFO: loaded from: classes6.dex */
public final class C19045e implements InterfaceC18804a {

    /* JADX INFO: renamed from: a */
    public final C19042b f70234a;

    /* JADX INFO: renamed from: b */
    public final C19046f f70235b;

    /* JADX INFO: renamed from: c */
    public final C18807d f70236c;

    /* JADX INFO: renamed from: d */
    public final String f70237d;

    /* JADX INFO: renamed from: e */
    public final int f70238e;

    public C19045e(C18807d c18807d) {
        this.f70236c = c18807d;
        this.f70237d = c18807d.f68818b;
        this.f70238e = c18807d.f68819c;
        this.f70234a = AbstractC19044d.m77957a(c18807d);
        this.f70235b = new C19046f(c18807d);
    }

    @Override // com.smartdigimkt.p1399r4.InterfaceC18804a
    /* JADX INFO: renamed from: a */
    public final void mo77577a(Object obj, String str) {
        C18807d c18807d = this.f70236c;
        if (c18807d != null) {
            mo77578a(str, obj, c18807d.f68820d);
        } else {
            mo77578a(str, obj, 1);
        }
    }

    @Override // com.smartdigimkt.p1399r4.InterfaceC18804a
    /* JADX INFO: renamed from: b */
    public final Object mo77580b(Object obj, String str) {
        C19046f c19046f;
        C19042b c19042bM77957a = null;
        if (m77958a(str)) {
            C18807d c18807d = this.f70236c;
            if (c18807d != null) {
                int i = c18807d.f68820d;
                Context context = c18807d.f68817a;
                int i2 = c18807d.f68819c;
                TextUtils.isEmpty("sdm_adx_rp_place_data_tkv");
                c19042bM77957a = AbstractC19044d.m77957a(new C18807d(context, "sdm_adx_rp_place_data_tkv", i2, i));
            }
            return c19042bM77957a != null ? c19042bM77957a.mo77580b(obj, str) : obj;
        }
        if (this.f70238e == 0 && (c19046f = this.f70235b) != null) {
            return c19046f.mo77580b(obj, str);
        }
        C19042b c19042b = this.f70234a;
        if (c19042b == null) {
            return obj;
        }
        Object objMo77580b = c19042b.mo77580b(obj, str);
        if (objMo77580b != null && objMo77580b != obj) {
            return objMo77580b;
        }
        C19046f c19046f2 = this.f70235b;
        if (c19046f2 != null) {
            return c19046f2.mo77580b(obj, str);
        }
        return null;
    }

    @Override // com.smartdigimkt.p1399r4.InterfaceC18804a
    public final void clear() {
        C19042b c19042b;
        if (this.f70238e == 1 && (c19042b = this.f70234a) != null) {
            c19042b.clear();
            return;
        }
        C19046f c19046f = this.f70235b;
        if (c19046f != null) {
            c19046f.clear();
        }
    }

    @Override // com.smartdigimkt.p1399r4.InterfaceC18804a
    public final Map getAll() {
        C19042b c19042b;
        if (this.f70238e == 1 && (c19042b = this.f70234a) != null) {
            return c19042b.getAll();
        }
        C19046f c19046f = this.f70235b;
        if (c19046f != null) {
            return c19046f.getAll();
        }
        return null;
    }

    @Override // com.smartdigimkt.p1399r4.InterfaceC18804a
    public final void remove(String str) {
        C19042b c19042b;
        C19042b c19042bM77957a;
        if (!m77958a(str)) {
            if (this.f70238e == 1 && (c19042b = this.f70234a) != null) {
                c19042b.remove(str);
                return;
            }
            C19046f c19046f = this.f70235b;
            if (c19046f != null) {
                c19046f.remove(str);
                return;
            }
            return;
        }
        C18807d c18807d = this.f70236c;
        if (c18807d != null) {
            int i = c18807d.f68820d;
            Context context = c18807d.f68817a;
            int i2 = c18807d.f68819c;
            TextUtils.isEmpty("sdm_adx_rp_place_data_tkv");
            c19042bM77957a = AbstractC19044d.m77957a(new C18807d(context, "sdm_adx_rp_place_data_tkv", i2, i));
        } else {
            c19042bM77957a = null;
        }
        if (c19042bM77957a != null) {
            c19042bM77957a.remove(str);
        }
    }

    @Override // com.smartdigimkt.p1399r4.InterfaceC18804a
    /* JADX INFO: renamed from: a */
    public final void mo77578a(String str, Object obj, int i) {
        C19042b c19042b;
        C19042b c19042bM77957a;
        if (m77958a(str)) {
            C18807d c18807d = this.f70236c;
            if (c18807d == null) {
                c19042bM77957a = null;
            } else {
                Context context = c18807d.f68817a;
                int i2 = c18807d.f68819c;
                TextUtils.isEmpty("sdm_adx_rp_place_data_tkv");
                c19042bM77957a = AbstractC19044d.m77957a(new C18807d(context, "sdm_adx_rp_place_data_tkv", i2, i));
            }
            if (c19042bM77957a != null) {
                c19042bM77957a.mo77578a(str, obj, c19042bM77957a.f70232b);
                return;
            }
            return;
        }
        if (this.f70238e == 1 && (c19042b = this.f70234a) != null) {
            c19042b.mo77578a(str, obj, i);
            return;
        }
        C19046f c19046f = this.f70235b;
        if (c19046f != null) {
            c19046f.mo77578a(str, obj, i);
        }
    }

    @Override // com.smartdigimkt.p1399r4.InterfaceC18804a
    /* JADX INFO: renamed from: a */
    public final void mo77579a(HashMap map) {
        C19042b c19042b;
        C18898z c18898z;
        C19042b c19042b2;
        C18898z c18898z2;
        C18807d c18807d = this.f70236c;
        if (c18807d != null) {
            int i = c18807d.f68820d;
            if (this.f70238e == 1 && (c19042b2 = this.f70234a) != null) {
                if (map.isEmpty() || (c18898z2 = c19042b2.f70231a) == null) {
                    return;
                }
                try {
                    c18898z2.m77639a(map);
                    c19042b2.m77956a(i);
                    return;
                } catch (Throwable th) {
                    th.getMessage();
                    return;
                }
            }
            C19046f c19046f = this.f70235b;
            if (c19046f != null) {
                c19046f.m77960a(i, map);
                return;
            }
            return;
        }
        if (this.f70238e == 1 && (c19042b = this.f70234a) != null) {
            if (map.isEmpty() || (c18898z = c19042b.f70231a) == null) {
                return;
            }
            try {
                c18898z.m77639a(map);
                c19042b.m77956a(1);
                return;
            } catch (Throwable th2) {
                th2.getMessage();
                return;
            }
        }
        C19046f c19046f2 = this.f70235b;
        if (c19046f2 != null) {
            c19046f2.m77960a(1, map);
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m77958a(String str) {
        C18806c.m77581a().getClass();
        return !TextUtils.isEmpty(str) && (str.endsWith(C4570t.a.f11842n) || str.endsWith(C4570t.a.f11841m)) && "sdm_adx_rp_sdk".equals(this.f70237d);
    }
}
