package com.byazt.zui;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.gfo.C7967vf;
import com.byazt.gmr.C8005w;
import com.byazt.kow.C8667t;
import com.byazt.mrm.C8985t;
import com.byazt.ogx.C9286t;
import com.byazt.p271az.C7061b;
import com.byazt.p271az.C7065cz;
import com.byazt.p271az.C7068dd;
import com.byazt.p271az.C7074f;
import com.byazt.p271az.C7088k;
import com.byazt.p337dw.C7578vf;
import com.byazt.p412hj.AbstractC8134a;
import com.byazt.p468js.C8569g;
import com.byazt.p505ln.C8811fo;
import com.byazt.p505ln.C8826qa;
import com.byazt.p562oh.C9289dt;
import com.byazt.p575oy.C9407ot;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p794yq.C10944h;
import com.byazt.p817zn.C11136po;
import com.byazt.p817zn.C11139r;
import com.byazt.uwb.InterfaceC10279g;
import com.byazt.wuj.C10554vf;
import com.byazt.wuu.C10556t;
import com.bytedance.android.metrics.EnterFromMerge;
import com.bytedance.android.metrics.EnterMethod;
import com.p1265qm.advlib.trdparty.identifier.p1268pb.InnoMain;
import com.taobao.android.weex_framework.util.AtomString;
import com.ubixnow.ooooo.oO00OOOo;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.zui.w */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 62, 80})
public abstract class AbstractC11212w extends AbstractC11211vf {

    /* JADX INFO: renamed from: dt */
    public String f51371dt;

    /* JADX INFO: renamed from: i */
    public String f51372i;

    /* JADX INFO: renamed from: w */
    public volatile SoftReference<C7088k> f51373w;

    /* JADX INFO: renamed from: com.byazt.zui.w$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo55021vf(boolean z);
    }

    @Override // com.byazt.zui.InterfaceC11207dt
    @Deprecated
    /* JADX INFO: renamed from: a */
    public int mo54961a(C7088k c7088k) {
        return 2;
    }

    @Override // com.byazt.zui.AbstractC11211vf
    /* JADX INFO: renamed from: r_ */
    public boolean mo54984r_() {
        return false;
    }

    @Override // com.byazt.zui.InterfaceC11207dt
    /* JADX INFO: renamed from: vf */
    public int mo54971vf(InterfaceC10279g interfaceC10279g, InterfaceC11210t interfaceC11210t, String str, Map<String, Object> map) {
        return -1;
    }

    @Override // com.byazt.zui.AbstractC11211vf, com.byazt.zui.InterfaceC11207dt
    /* JADX INFO: renamed from: vf */
    public void mo54977vf(Function<SparseArray<Object>, Object> function) {
        super.mo54977vf(function);
    }

    @Override // com.byazt.zui.AbstractC11211vf
    /* JADX INFO: renamed from: a_ */
    public void mo55023a_(String str) {
        this.f51372i = str;
    }

    @Override // com.byazt.zui.InterfaceC11207dt
    /* JADX INFO: renamed from: vf */
    public int mo54969vf(final Context context, final InterfaceC10279g interfaceC10279g, final Map<String, Object> map) {
        String str;
        mo54967t(interfaceC10279g);
        final int iMo28235i = interfaceC10279g.mo28235i();
        int i = (iMo28235i != 9 || !Objects.equals(map.get("saas_status_while_click"), 2) || interfaceC10279g.mo28115D_() == null || interfaceC10279g.mo28115D_().m29018t() == null) ? iMo28235i : 2;
        if (!mo54978vf(interfaceC10279g.mo28200fo(), i)) {
            return 6;
        }
        if (map == null) {
            str = "";
        } else {
            str = (String) map.get("event_tag");
        }
        final String str2 = str;
        if (!mo54979w()) {
            m55027vf(C10556t.m51574vf(interfaceC10279g, map), str2, iMo28235i, 1, i == 7 ? 1 : 2);
            return 1;
        }
        C10556t.m51574vf(interfaceC10279g, map).m28480vp();
        if (this.f51370vf == null) {
            return 4;
        }
        this.f51368a = str2;
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        vf vfVar = new vf() { // from class: com.byazt.zui.w.1
            @Override // com.byazt.zui.AbstractC11212w.vf
            /* JADX INFO: renamed from: vf */
            public void mo55021vf(boolean z) {
                boolean z2;
                if (atomicBoolean.compareAndSet(false, true)) {
                    AbstractC11212w abstractC11212w = AbstractC11212w.this;
                    abstractC11212w.m55033vf(context, interfaceC10279g, iMo28235i, abstractC11212w.f51368a, (Map<String, Object>) map);
                    z2 = false;
                } else {
                    z2 = true;
                }
                C10944h.m53426vf().m53471vf(C10556t.m51574vf(interfaceC10279g, (Map<String, Object>) map), System.currentTimeMillis() - jCurrentTimeMillis, z, z2);
            }
        };
        if (mo54964i() != 2 && m55037vf(interfaceC10279g, vfVar, true, map)) {
            C7068dd c7068ddMo28114C_ = interfaceC10279g.mo28114C_();
            if (interfaceC10279g.mo28235i() == 9) {
                c7068ddMo28114C_ = interfaceC10279g.mo28115D_() != null ? interfaceC10279g.mo28115D_().m29016dt() : null;
            }
            C7068dd c7068dd = c7068ddMo28114C_;
            if (c7068dd != null) {
                long jM27747i = c7068dd.m27747i();
                if (jM27747i > 0) {
                    C8811fo.m40999t().postDelayed(new Runnable() { // from class: com.byazt.zui.w.2
                        @Override // java.lang.Runnable
                        public void run() {
                            if (atomicBoolean.compareAndSet(false, true)) {
                                AbstractC11212w.this.m55033vf(context, interfaceC10279g, iMo28235i, str2, (Map<String, Object>) map);
                            }
                        }
                    }, jM27747i);
                }
                if (c7068dd.m27750w() == 1 && C9420y.m44864qa().m44932t() != null) {
                    new C8569g().m39571vf(new C8569g.vf() { // from class: com.byazt.zui.w.3
                        @Override // com.byazt.p468js.C8569g.vf
                        /* JADX INFO: renamed from: vf */
                        public void mo35770vf(boolean z) {
                        }

                        @Override // com.byazt.p468js.C8569g.vf
                        /* JADX INFO: renamed from: vf */
                        public void mo35768vf(long j) {
                            if (atomicBoolean.compareAndSet(false, true)) {
                                AbstractC11212w.this.m55033vf(context, interfaceC10279g, iMo28235i, str2, (Map<String, Object>) map);
                            }
                        }

                        @Override // com.byazt.p468js.C8569g.vf
                        /* JADX INFO: renamed from: vf */
                        public void mo35769vf(String str3) {
                            if (atomicBoolean.compareAndSet(false, true)) {
                                AbstractC11212w.this.m55033vf(context, interfaceC10279g, iMo28235i, str2, (Map<String, Object>) map);
                            }
                        }
                    });
                }
            }
            return 0;
        }
        return m55033vf(context, interfaceC10279g, i, str2, map);
    }

    /* JADX INFO: renamed from: vf */
    public boolean m55037vf(InterfaceC10279g interfaceC10279g, final vf vfVar, boolean z, Map<String, Object> map) {
        if (this.f51372i == null) {
            return false;
        }
        C7068dd c7068ddMo28114C_ = interfaceC10279g.mo28114C_();
        if (interfaceC10279g.mo28235i() == 9) {
            c7068ddMo28114C_ = interfaceC10279g.mo28115D_() != null ? interfaceC10279g.mo28115D_().m29016dt() : null;
        }
        if (c7068ddMo28114C_ == null || c7068ddMo28114C_.m27748t() == 0) {
            return false;
        }
        try {
            if (Integer.parseInt(this.f51372i.replaceAll("\\.", "")) < 211413) {
                return false;
            }
        } catch (Exception unused) {
        }
        int iM27745a = c7068ddMo28114C_.m27745a();
        boolean z2 = iM27745a > 0;
        if (!z ? z2 : iM27745a == 3) {
            this.f51373w = new SoftReference<>(C10556t.m51574vf(interfaceC10279g, map));
            if (mo54970vf(new AbstractC8134a() { // from class: com.byazt.zui.w.4
                @Override // com.byazt.p412hj.AbstractC8134a
                /* JADX INFO: renamed from: vf */
                public void mo36630vf(Object obj) {
                    if (obj instanceof Map) {
                        Map map2 = (Map) obj;
                        if (map2.containsKey("code")) {
                            Object obj2 = map2.get("code");
                            if (obj2 instanceof String) {
                                try {
                                    int i = Integer.parseInt((String) obj2);
                                    z = i == 1;
                                    C8826qa.m41136vf(C8985t.TAG, "requestDyAuth result:".concat(String.valueOf(i)));
                                } catch (NumberFormatException unused2) {
                                }
                            }
                        }
                    }
                    vfVar.mo55021vf(z);
                }
            }, iM27745a == 3) == 1) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public int m55033vf(Context context, InterfaceC10279g interfaceC10279g, int i, String str, Map<String, Object> map) {
        int iIntValue;
        int i2;
        int i3;
        int i4;
        int i5;
        C8826qa.m41136vf(C8985t.TAG, "openLive key:" + C10556t.m51574vf(interfaceC10279g, map).m28480vp());
        if (this.f51370vf != null) {
            int iM55022a = 0;
            Object objApply = this.f51370vf.apply(C9289dt.m43885vf().m43888vf(0).m43890vf(Integer.class).m43889vf(0, new C11139r().m54614vf(AtomString.ATOM_EXT_context, context).m54614vf("bundle", m55030a(context, interfaceC10279g, map))).m43887a());
            iIntValue = objApply != null ? ((Integer) objApply).intValue() : 0;
            this.f51368a = str;
            this.f51371dt = interfaceC10279g.mo28330ot();
            if (iIntValue == 0) {
                this.f51373w = new SoftReference<>(C10556t.m51574vf(interfaceC10279g, map));
                int iM40108vf = C8667t.m40108vf(map);
                if (iM40108vf == 101 || iM40108vf == 102) {
                    iIntValue |= iM40108vf << 8;
                } else {
                    i5 = 2;
                    if (m55029vf(interfaceC10279g, iM40108vf)) {
                        iM55022a = m55022a(interfaceC10279g);
                        i = 7;
                        if (iM55022a == 0) {
                            try {
                                new C7578vf().m32425vf(str).m32426vf(context, map, interfaceC10279g);
                                iIntValue |= iM40108vf << 8;
                            } catch (Exception e) {
                                C8826qa.m41139vf(e);
                            }
                        }
                        i2 = i;
                        i4 = iM55022a;
                        i3 = i5;
                    } else {
                        if (interfaceC10279g.mo28235i() != 9) {
                        }
                        i2 = i;
                        i4 = iM55022a;
                        i3 = i5;
                    }
                }
            } else {
                iM55022a = 3;
            }
            i5 = i;
            i2 = i;
            i4 = iM55022a;
            i3 = i5;
        } else {
            iIntValue = 4;
            i2 = i;
            i3 = i2;
            i4 = 1;
        }
        m55027vf(C10556t.m51574vf(interfaceC10279g, map), str, i2, i3, i4);
        return iIntValue;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0373 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0338 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0169 A[Catch: Exception -> 0x0151, TryCatch #11 {Exception -> 0x0151, blocks: (B:89:0x0147, B:98:0x0169, B:100:0x0173), top: B:197:0x0147 }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Bundle m55030a(Context context, InterfaceC10279g interfaceC10279g, Map<String, Object> map) {
        C7065cz c7065cz;
        int iM40108vf;
        C7068dd c7068ddMo28114C_;
        int i;
        C7074f c7074fMo28533z;
        String strMo28278l;
        int i2;
        String strM55035vf;
        JSONObject jSONObject;
        int i3;
        int i4;
        Map<String, Object> map2 = map;
        Bundle bundle = new Bundle();
        if (interfaceC10279g != null) {
            try {
                bundle.putLong("room_id", Long.parseLong(interfaceC10279g.mo28200fo()));
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
            Bundle bundle2 = new Bundle();
            C7065cz c7065czMo28227h = interfaceC10279g.mo28227h();
            if (interfaceC10279g.mo28235i() == 9) {
                if (interfaceC10279g.mo28115D_() != null) {
                    c7065czMo28227h = interfaceC10279g.mo28115D_().m29018t();
                    c7065cz = c7065czMo28227h;
                    iM40108vf = C8667t.m40108vf(map);
                    c7068ddMo28114C_ = interfaceC10279g.mo28114C_();
                    if (interfaceC10279g.mo28235i() == 9) {
                    }
                    if (c7068ddMo28114C_ != null) {
                        i = iM40108vf;
                        int iMo28235i = interfaceC10279g.mo28235i();
                        int iM55032dt = m55032dt(interfaceC10279g);
                        c7074fMo28533z = interfaceC10279g.mo28533z();
                        if (interfaceC10279g.mo28235i() == 9) {
                        }
                        strMo28278l = interfaceC10279g.mo28278l();
                        if (interfaceC10279g.mo28235i() == 9) {
                        }
                        if (!C8005w.m35806vf(i)) {
                        }
                        if (c7074fMo28533z != null) {
                        }
                        if (c7065cz != null) {
                        }
                    }
                } else {
                    c7065cz = null;
                    iM40108vf = C8667t.m40108vf(map);
                    c7068ddMo28114C_ = interfaceC10279g.mo28114C_();
                    if (interfaceC10279g.mo28235i() == 9) {
                    }
                    if (c7068ddMo28114C_ != null) {
                    }
                }
            } else {
                c7065cz = c7065czMo28227h;
                iM40108vf = C8667t.m40108vf(map);
                c7068ddMo28114C_ = interfaceC10279g.mo28114C_();
                if (interfaceC10279g.mo28235i() == 9) {
                    c7068ddMo28114C_ = interfaceC10279g.mo28115D_() != null ? interfaceC10279g.mo28115D_().m29016dt() : null;
                }
                if (c7068ddMo28114C_ != null && c7068ddMo28114C_.m27748t() == 0) {
                    int iM27745a = c7068ddMo28114C_.m27745a();
                    if (iM27745a == 1) {
                        i = 101;
                    } else if (iM27745a == 3) {
                        i = 104;
                    }
                    int iMo28235i2 = interfaceC10279g.mo28235i();
                    int iM55032dt2 = m55032dt(interfaceC10279g);
                    c7074fMo28533z = interfaceC10279g.mo28533z();
                    if (interfaceC10279g.mo28235i() == 9) {
                    }
                    strMo28278l = interfaceC10279g.mo28278l();
                    if (interfaceC10279g.mo28235i() == 9) {
                    }
                    if (!C8005w.m35806vf(i)) {
                    }
                    if (c7074fMo28533z != null) {
                    }
                    if (c7065cz != null) {
                        strM55035vf = null;
                        if (TextUtils.isEmpty(strM55035vf)) {
                        }
                        bundle2.putString("enter_from_merge", strM55035vf);
                        bundle2.putString("enter_method", m55031a(C11136po.m54586z(C10556t.m51574vf(interfaceC10279g, map))));
                        bundle2.putInt("live_pangle_interaction_type", i);
                        bundle.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", bundle2);
                        if (i2 != -1) {
                        }
                        map2 = map;
                        bundle.putString("ecom_live_params", m55026vf(interfaceC10279g, strMo28278l, map2));
                    }
                } else {
                    i = iM40108vf;
                    int iMo28235i22 = interfaceC10279g.mo28235i();
                    int iM55032dt22 = m55032dt(interfaceC10279g);
                    c7074fMo28533z = interfaceC10279g.mo28533z();
                    if (interfaceC10279g.mo28235i() == 9) {
                        c7074fMo28533z = interfaceC10279g.mo28115D_() != null ? interfaceC10279g.mo28115D_().m29020w() : null;
                    }
                    strMo28278l = interfaceC10279g.mo28278l();
                    if (interfaceC10279g.mo28235i() == 9) {
                        strMo28278l = interfaceC10279g.mo28115D_() != null ? interfaceC10279g.mo28115D_().m29017i() : null;
                    }
                    if (!C8005w.m35806vf(i)) {
                        if (iM55032dt22 > 0 && mo54964i() != 2) {
                            JSONObject jSONObject2 = new JSONObject();
                            try {
                                C9407ot.m44700vf(interfaceC10279g.mo28330ot(), new Integer(1), Integer.class);
                                jSONObject2.put("auth_reward_gold", iM55032dt22);
                                bundle2.putString("live_auth_extra_info", jSONObject2.toString());
                            } catch (JSONException e2) {
                                C8826qa.m41123a(C8985t.TAG, e2);
                            }
                        } else if (m55022a(interfaceC10279g) == 0) {
                            if (interfaceC10279g.mo28235i() == 7) {
                                bundle2.putInt("live_popup_dou_auth_dialog", 1);
                            } else if (interfaceC10279g.mo28235i() == 8) {
                                bundle2.putInt("live_popup_dou_deeplink_dialog", 1);
                                bundle2.putString("live_popup_dou_deeplink_url", c7065cz != null ? c7065cz.m27665a() : "");
                            }
                        }
                        i = iMo28235i22;
                        i2 = -1;
                    } else if (i == 101 || i == 102 || i == 104) {
                        try {
                            jSONObject = new JSONObject();
                            if (c7074fMo28533z != null) {
                                i2 = i == 101 ? 1 : i == 104 ? 3 : 2;
                                try {
                                    jSONObject.put("live_auto_auth_login_source", i2);
                                    int i5 = i2;
                                    try {
                                        jSONObject.put("live_auto_auth_success_has_ticket", C8667t.m40109vf(strMo28278l));
                                        jSONObject.put("live_auto_auth_promotion_id", c7074fMo28533z.m27827a());
                                        i2 = i5;
                                        if (iM55032dt22 <= 0) {
                                            i3 = i2;
                                            i4 = i;
                                        } else if (jSONObject == null) {
                                            try {
                                                jSONObject = new JSONObject();
                                                try {
                                                    i3 = i2;
                                                } catch (Exception e3) {
                                                    e = e3;
                                                }
                                            } catch (Exception e4) {
                                                e = e4;
                                                C8826qa.m41123a(C8985t.TAG, e);
                                                if (c7074fMo28533z != null) {
                                                }
                                                if (c7065cz != null) {
                                                }
                                                if (!interfaceC10279g.mo28519y_()) {
                                                }
                                            }
                                            try {
                                                i4 = i;
                                            } catch (Exception e5) {
                                                e = e5;
                                                i2 = i3;
                                                C8826qa.m41123a(C8985t.TAG, e);
                                            }
                                            try {
                                                C9407ot.m44700vf(interfaceC10279g.mo28330ot(), new Integer(1), Integer.class);
                                                jSONObject.put("auth_reward_gold", iM55032dt22);
                                            } catch (Exception e6) {
                                                e = e6;
                                                i2 = i3;
                                                i = i4;
                                                C8826qa.m41123a(C8985t.TAG, e);
                                            }
                                        } else {
                                            i3 = i2;
                                            i4 = i;
                                            C9407ot.m44700vf(interfaceC10279g.mo28330ot(), new Integer(1), Integer.class);
                                            jSONObject.put("auth_reward_gold", iM55032dt22);
                                        }
                                        if (jSONObject != null) {
                                            String string = jSONObject.toString();
                                            if (!TextUtils.isEmpty(string)) {
                                                bundle2.putString("live_auth_extra_info", string);
                                            }
                                        }
                                        i2 = i3;
                                        i = i4;
                                    } catch (Exception e7) {
                                        e = e7;
                                        i = iMo28235i22;
                                        i2 = i5;
                                        C8826qa.m41123a(C8985t.TAG, e);
                                        if (c7074fMo28533z != null) {
                                        }
                                        if (c7065cz != null) {
                                        }
                                        if (!interfaceC10279g.mo28519y_()) {
                                        }
                                    }
                                } catch (Exception e8) {
                                    e = e8;
                                    i = iMo28235i22;
                                }
                            } else {
                                i = iMo28235i22;
                                i2 = -1;
                                if (iM55032dt22 <= 0) {
                                }
                                if (jSONObject != null) {
                                }
                                i2 = i3;
                                i = i4;
                            }
                        } catch (Exception e9) {
                            e = e9;
                            i = iMo28235i22;
                            i2 = -1;
                            C8826qa.m41123a(C8985t.TAG, e);
                            if (c7074fMo28533z != null) {
                            }
                            if (c7065cz != null) {
                            }
                            if (!interfaceC10279g.mo28519y_()) {
                            }
                        }
                    } else {
                        if (i == 103) {
                            try {
                                bundle2.putInt("live_popup_dou_auth_dialog", 1);
                            } catch (Exception e10) {
                                e = e10;
                                i2 = -1;
                                C8826qa.m41123a(C8985t.TAG, e);
                                if (c7074fMo28533z != null) {
                                }
                                if (c7065cz != null) {
                                }
                                if (!interfaceC10279g.mo28519y_()) {
                                }
                            }
                        } else {
                            i = iMo28235i22;
                        }
                        jSONObject = null;
                        i2 = -1;
                        if (iM55032dt22 <= 0) {
                        }
                        if (jSONObject != null) {
                        }
                        i2 = i3;
                        i = i4;
                    }
                    if (c7074fMo28533z != null) {
                        if (!TextUtils.isEmpty(c7074fMo28533z.m27832mj())) {
                            bundle2.putString("live_csj_libra_param", c7074fMo28533z.m27832mj());
                        }
                        JSONArray jSONArrayM27836y = c7074fMo28533z.m27836y();
                        if (jSONArrayM27836y != null) {
                            m55036vf(jSONArrayM27836y, interfaceC10279g);
                            bundle.putString("live_tob_task_center_config", jSONArrayM27836y.toString());
                            bundle.putString("live_tob_task_key", interfaceC10279g.mo28330ot());
                        }
                    }
                    if (c7065cz != null && !TextUtils.isEmpty(c7065cz.m27665a())) {
                        try {
                            Uri uri = Uri.parse(c7065cz.m27665a());
                            JSONObject jSONObject3 = new JSONObject(uri.getQueryParameter("ad_data_params"));
                            String strOptString = jSONObject3.optString("log_extra");
                            HashMap map3 = new HashMap();
                            JSONObject jSONObject4 = new JSONObject();
                            if (!TextUtils.isEmpty(strOptString)) {
                                JSONObject jSONObject5 = new JSONObject(strOptString);
                                jSONObject5.put("ad_event_aid", jSONObject3.optString(oO00OOOo.OooO0OO));
                                jSONObject5.put("ad_event_source", C9286t.m43880vf(uri, "source"));
                                jSONObject5.put("ad_event_gd_label", C9286t.m43880vf(uri, "gd_label"));
                                jSONObject5.put("ad_event_union_user_id", C9286t.m43880vf(uri, "union_user_id"));
                                jSONObject5.put("ad_event_app_siteid", C9420y.m44864qa().m44925ot());
                                jSONObject5.put("ad_event_live_type", "1");
                                map3.put("log_extra", jSONObject5.toString());
                                jSONObject4.put("log_extra", jSONObject5.toString());
                            }
                            String strOptString2 = jSONObject3.optString(InnoMain.INNO_KEY_CID);
                            jSONObject4.put("creativeID", strOptString2);
                            bundle.putString("IESLiveEffectAdTrackExtraServiceKey", jSONObject4.toString());
                            map3.put("is_other_channel", "union_ad");
                            map3.put("value", strOptString2);
                            bundle.putSerializable("live_effect_ad_log_extra_map", map3);
                            String strM43880vf = C9286t.m43880vf(uri, "pangle_live_room_data");
                            if (!TextUtils.isEmpty(strM43880vf)) {
                                bundle.putString("pangle_live_room_data", strM43880vf);
                            }
                            String strM43880vf2 = C9286t.m43880vf(uri, "owner_open_id");
                            if (TextUtils.isEmpty(strM43880vf2)) {
                                strM43880vf2 = C9286t.m43880vf(uri, "user_id");
                            }
                            bundle2.putString("anchor_id", strM43880vf2);
                            bundle2.putString("live.intent.extra.REQUEST_ID", C9286t.m43880vf(uri, "request_id"));
                            strM55035vf = C9286t.m43880vf(uri, "enter_from_merge");
                        } catch (Exception e11) {
                            C8826qa.m41139vf(e11);
                            strM55035vf = null;
                        }
                        if (TextUtils.isEmpty(strM55035vf)) {
                        }
                        bundle2.putString("enter_from_merge", strM55035vf);
                        bundle2.putString("enter_method", m55031a(C11136po.m54586z(C10556t.m51574vf(interfaceC10279g, map))));
                        bundle2.putInt("live_pangle_interaction_type", i);
                        bundle.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", bundle2);
                        if (i2 != -1) {
                        }
                        map2 = map;
                        bundle.putString("ecom_live_params", m55026vf(interfaceC10279g, strMo28278l, map2));
                    } else {
                        strM55035vf = null;
                        if (TextUtils.isEmpty(strM55035vf)) {
                            strM55035vf = m55035vf(C11136po.m54586z(C10556t.m51574vf(interfaceC10279g, map)));
                        }
                        bundle2.putString("enter_from_merge", strM55035vf);
                        bundle2.putString("enter_method", m55031a(C11136po.m54586z(C10556t.m51574vf(interfaceC10279g, map))));
                        bundle2.putInt("live_pangle_interaction_type", i);
                        bundle.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", bundle2);
                        if (i2 != -1) {
                            try {
                                if (!TextUtils.isEmpty(strMo28278l)) {
                                    JSONObject jSONObject6 = new JSONObject(strMo28278l);
                                    JSONObject jSONObjectOptJSONObject = jSONObject6.optJSONObject("enter_request");
                                    JSONObject jSONObject7 = new JSONObject();
                                    jSONObject7.put("live_auto_auth_login_source", i2);
                                    jSONObjectOptJSONObject.put("live_commerce_sdk_custom_params", jSONObject7);
                                    jSONObject6.remove("enter_request");
                                    jSONObject6.put("enter_request", jSONObjectOptJSONObject);
                                    strMo28278l = jSONObject6.toString();
                                }
                            } catch (Exception unused) {
                            }
                        }
                        map2 = map;
                        bundle.putString("ecom_live_params", m55026vf(interfaceC10279g, strMo28278l, map2));
                    }
                }
            }
        }
        if (!interfaceC10279g.mo28519y_()) {
            return bundle;
        }
        Object obj = map2.get("reward_countdown");
        if (obj instanceof Long) {
            long jLongValue = ((Long) obj).longValue();
            if (jLongValue > 0) {
                bundle.putLong("csj.reward_countdown_duration_ms", jLongValue);
                bundle.putInt("android.app.activity.request_code", 1);
                if (map2.containsKey("reward_live_scene") && ((Integer) map2.get("reward_live_scene")).intValue() == 1) {
                    bundle.putInt("live_popup_reward_auth", 1);
                    C8826qa.m41136vf("rewardAuthFlag", "liv pop rew auth:  1");
                }
            }
        }
        return bundle;
    }

    /* JADX INFO: renamed from: vf */
    private void m55036vf(JSONArray jSONArray, InterfaceC10279g interfaceC10279g) {
        C7967vf c7967vf;
        if (interfaceC10279g == null || jSONArray == null || (c7967vf = (C7967vf) C9407ot.m44698vf(interfaceC10279g.mo28330ot(), C7967vf.class)) == null || c7967vf.f34343a.isEmpty()) {
            return;
        }
        String strMo28171dt = interfaceC10279g.mo28171dt();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                String strOptString = jSONObject.optString("type");
                if (c7967vf.f34343a.contains(strMo28171dt + "_" + strOptString)) {
                    jSONObject.put("status", 1);
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: dt */
    private int m55032dt(InterfaceC10279g interfaceC10279g) {
        String strMo28352qa = interfaceC10279g.mo28352qa();
        Integer num = (Integer) C9407ot.m44698vf(interfaceC10279g.mo28330ot(), Integer.class);
        if ((num != null && num.intValue() > 0) || TextUtils.isEmpty(strMo28352qa)) {
            return 0;
        }
        try {
            return new JSONObject(strMo28352qa).optInt("auth_reward_gold");
        } catch (Throwable th) {
            C8826qa.m41129t(C8985t.TAG, th);
            return 0;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static String m55035vf(int i) {
        if (i == 7) {
            return EnterFromMerge.AD_UNION_EXCITATION.lowerName();
        }
        if (i == 8) {
            return EnterFromMerge.AD_UNION_INSERT.lowerName();
        }
        if (i == 5) {
            return EnterFromMerge.AD_UNION_FEED.lowerName();
        }
        if (i == 9) {
            return EnterFromMerge.AD_UNION_DRAW.lowerName();
        }
        if (i == 1) {
            return "ad_union_banner";
        }
        if (i == 3 || i == 4) {
            return "ad_union_topview";
        }
        if (i == 2) {
            return "ad_union_former_insert";
        }
        if (i == 6) {
            return "ad_union_patch";
        }
        return EnterFromMerge.NO_VALUE.lowerName();
    }

    /* JADX INFO: renamed from: a */
    public static String m55031a(int i) {
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 6:
            case 7:
            case 8:
            case 9:
                return EnterMethod.LIVE_CELL.lowerName();
            case 5:
                return EnterMethod.LIVE_CARD.lowerName();
            default:
                return EnterMethod.NO_VALUE.lowerName();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001f  */
    @Override // com.byazt.zui.InterfaceC11207dt
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int mo54968vf(Context context, C7088k c7088k, Map<String, Object> map) {
        Object obj;
        long jLongValue;
        if (map != null) {
            try {
                obj = map.get("reward_countdown");
            } catch (Exception e) {
                C8826qa.m41121a(C8985t.TAG, e.toString());
            }
            jLongValue = obj instanceof Long ? ((Long) obj).longValue() : 0L;
        }
        if (context == null || c7088k == null) {
            return 5;
        }
        if (!(context instanceof Activity)) {
            return 7;
        }
        if (!C7061b.m27605vf(c7088k)) {
            return 5;
        }
        if (jLongValue < 0) {
            return 8;
        }
        if (C7061b.m27595a(c7088k) == 1) {
            return 9;
        }
        return mo54969vf(context, (InterfaceC10279g) c7088k, map);
    }

    @Override // com.byazt.zui.InterfaceC11207dt
    /* JADX INFO: renamed from: a_ */
    public boolean mo54962a_(C7088k c7088k) {
        return m55028vf((InterfaceC10279g) c7088k);
    }

    @Override // com.byazt.zui.InterfaceC11207dt
    /* JADX INFO: renamed from: mj */
    public String mo54965mj() {
        return this.f51372i;
    }

    @Override // com.byazt.zui.InterfaceC11207dt
    /* JADX INFO: renamed from: vf */
    public int mo54972vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return 15;
        }
        if (this.f51370vf == null) {
            return 12;
        }
        if (!mo54979w()) {
            return 11;
        }
        Object objM44965xp = C9420y.m44864qa().m44965xp();
        if (objM44965xp == null) {
            return 13;
        }
        try {
            Object objApply = this.f51370vf.apply(C9289dt.m43885vf().m43888vf(8).m43890vf(Boolean.class).m43889vf(0, new C11139r().m54614vf(AtomString.ATOM_EXT_context, objM44965xp).m54614vf("scheme_uri", str)).m43887a());
            if (objApply != null) {
                return ((Boolean) objApply).booleanValue() ? 1 : 10;
            }
            return 10;
        } catch (Exception unused) {
            return 14;
        }
    }

    @Override // com.byazt.zui.InterfaceC11207dt
    /* JADX INFO: renamed from: vf */
    public int mo54970vf(AbstractC8134a abstractC8134a, boolean z) {
        if (this.f51370vf == null) {
            return 12;
        }
        if (!mo54979w()) {
            return 11;
        }
        HashMap map = new HashMap();
        map.put("expand_method_name", "requestDyAuth");
        map.put("expand_method_param", new Object[]{C9420y.m44864qa().m44965xp(), abstractC8134a, Boolean.valueOf(z)});
        C8826qa.m41136vf(C8985t.TAG, "requestDyAuth:" + this.f51370vf.apply(C9289dt.m43885vf().m43888vf(7).m43890vf(Void.class).m43889vf(0, map).m43887a()) + ", syncAuth = " + z);
        return 1;
    }

    @Override // com.byazt.zui.AbstractC11211vf, com.byazt.zui.InterfaceC11207dt
    /* JADX INFO: renamed from: vf */
    public void mo54975vf(String str, C7088k c7088k, long j) {
        C10554vf.m51548vf(str, c7088k, j);
    }

    @Override // com.byazt.zui.InterfaceC11207dt
    /* JADX INFO: renamed from: vf */
    public void mo54976vf(String str, boolean z) {
        if (this.f51370vf != null && mo54979w()) {
            HashMap map = new HashMap();
            map.put("expand_method_name", str);
            map.put("expand_method_param", new Object[]{Boolean.valueOf(z)});
            this.f51370vf.apply(C9289dt.m43885vf().m43888vf(7).m43890vf(Void.class).m43889vf(0, map).m43887a());
        }
    }
}
