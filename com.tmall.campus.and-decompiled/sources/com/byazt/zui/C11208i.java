package com.byazt.zui;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.byazt.mad.C8891dt;
import com.byazt.mrm.C8985t;
import com.byazt.ogx.C9286t;
import com.byazt.p271az.C7065cz;
import com.byazt.p271az.C7088k;
import com.byazt.p337dw.C7578vf;
import com.byazt.p399gv.C8075y;
import com.byazt.p412hj.AbstractC8134a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p562oh.C9289dt;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11136po;
import com.byazt.uwb.InterfaceC10279g;
import com.byazt.wuj.C10554vf;
import com.byazt.wuu.C10556t;
import com.p1265qm.advlib.trdparty.identifier.p1268pb.InnoMain;
import com.ubixnow.ooooo.oO00OOOo;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.zui.i */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 62, 73})
public class C11208i extends AbstractC11211vf {
    @Override // com.byazt.zui.InterfaceC11207dt
    /* JADX INFO: renamed from: dt */
    public void mo54963dt() {
    }

    @Override // com.byazt.zui.AbstractC11211vf
    /* JADX INFO: renamed from: r_ */
    public boolean mo54984r_() {
        return true;
    }

    @Override // com.byazt.zui.InterfaceC11207dt
    /* JADX INFO: renamed from: vf */
    public int mo54968vf(Context context, C7088k c7088k, Map<String, Object> map) {
        return -1;
    }

    @Override // com.byazt.zui.InterfaceC11207dt
    /* JADX INFO: renamed from: vf */
    public int mo54970vf(AbstractC8134a abstractC8134a, boolean z) {
        return 0;
    }

    @Override // com.byazt.zui.InterfaceC11207dt
    /* JADX INFO: renamed from: vf */
    public void mo54974vf(C8891dt c8891dt) {
    }

    @Override // com.byazt.zui.InterfaceC11207dt
    /* JADX INFO: renamed from: vf */
    public void mo54976vf(String str, boolean z) {
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0097  */
    @Override // com.byazt.zui.InterfaceC11207dt
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int mo54969vf(Context context, InterfaceC10279g interfaceC10279g, Map<String, Object> map) {
        String str;
        int i;
        String str2;
        if (context == null || interfaceC10279g == null) {
            return -1;
        }
        if (!m55028vf(interfaceC10279g)) {
            C8826qa.m41136vf(C8985t.TAG, "mata has not le property");
            return -1;
        }
        if (map == null) {
            str = "";
        } else {
            str = (String) map.get("event_tag");
        }
        String str3 = str;
        int iMo28235i = interfaceC10279g.mo28235i();
        int iIntValue = 1;
        if (!mo54979w()) {
            m55027vf(C10556t.m51574vf(interfaceC10279g, map), str3, iMo28235i, 1, iMo28235i == 7 ? 1 : 2);
            return 1;
        }
        if (this.f51370vf != null) {
            int iM55022a = 0;
            Object objApply = this.f51370vf.apply(C9289dt.m43885vf().m43888vf(0).m43890vf(Integer.class).m43889vf(0, m54981a(interfaceC10279g, map)).m43887a());
            iIntValue = objApply != null ? ((Integer) objApply).intValue() : 0;
            if (iIntValue == 0) {
                if (m55029vf(interfaceC10279g, 0) && (iM55022a = m55022a(interfaceC10279g)) == 0) {
                    try {
                        new C7578vf().m32425vf(str3).m32426vf(context, map, interfaceC10279g);
                    } catch (Exception e) {
                        C8826qa.m41139vf(e);
                        iM55022a = 3;
                    }
                }
                if (iIntValue != 0) {
                    str2 = "le openliv succ";
                } else {
                    str2 = "callR: " + iIntValue;
                }
                C8826qa.m41136vf(C8985t.TAG, str2);
                i = iM55022a;
            } else {
                iM55022a = 3;
                if (iIntValue != 0) {
                }
                C8826qa.m41136vf(C8985t.TAG, str2);
                i = iM55022a;
            }
        } else {
            i = 1;
        }
        m55027vf(C10556t.m51574vf(interfaceC10279g, map), str3, iMo28235i, iMo28235i, i);
        return iIntValue;
    }

    /* JADX INFO: renamed from: a */
    private String m54981a(InterfaceC10279g interfaceC10279g, Map<String, Object> map) {
        if (interfaceC10279g == null) {
            return "";
        }
        try {
            Uri uriM43879vf = C9286t.m43879vf(Uri.parse("sslocal://webcast_room"), m54985vf(interfaceC10279g, map));
            C8826qa.m41136vf(C8985t.TAG, "link: " + uriM43879vf.toString());
            return uriM43879vf.toString();
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            C8826qa.m41125dt(C8985t.TAG, "link: null");
            return "";
        }
    }

    /* JADX INFO: renamed from: vf */
    public Map<String, String> m54985vf(InterfaceC10279g interfaceC10279g, Map<String, Object> map) {
        HashMap map2 = new HashMap();
        if (interfaceC10279g == null) {
            return map2;
        }
        map2.put("room_id", interfaceC10279g.mo28200fo());
        if (this.f51370vf != null) {
            int iM54586z = C11136po.m54586z(C10556t.m51574vf(interfaceC10279g, map));
            String str = (String) this.f51370vf.apply(C9289dt.m43885vf().m43888vf(1).m43890vf(String.class).m43889vf(0, Integer.valueOf(iM54586z)).m43887a());
            String str2 = (String) this.f51370vf.apply(C9289dt.m43885vf().m43888vf(2).m43890vf(String.class).m43889vf(0, Integer.valueOf(iM54586z)).m43889vf(1, Boolean.valueOf(C10554vf.m51549vf(C10556t.m51574vf(interfaceC10279g, map)))).m43887a());
            map2.put("enter_from_merge", str);
            map2.put("enter_method", str2);
        }
        map2.put("host", "aweme");
        map2.put("is_other_channel", "union_ad");
        String strM55026vf = m55026vf(interfaceC10279g, interfaceC10279g.mo28278l(), map);
        if (!TextUtils.isEmpty(strM55026vf)) {
            map2.put("ecom_live_params", strM55026vf);
        }
        C7065cz c7065czMo28227h = interfaceC10279g.mo28227h();
        if (c7065czMo28227h != null && !TextUtils.isEmpty(c7065czMo28227h.m27665a())) {
            try {
                Uri uri = Uri.parse(c7065czMo28227h.m27665a());
                JSONObject jSONObject = new JSONObject(uri.getQueryParameter("ad_data_params"));
                String strOptString = jSONObject.optString("log_extra");
                JSONObject jSONObject2 = new JSONObject();
                if (!TextUtils.isEmpty(strOptString)) {
                    JSONObject jSONObject3 = new JSONObject(strOptString);
                    jSONObject3.put("ad_event_aid", jSONObject.optString(oO00OOOo.OooO0OO));
                    jSONObject3.put("ad_event_source", C9286t.m43880vf(uri, "source"));
                    jSONObject3.put("ad_event_gd_label", C9286t.m43880vf(uri, "gd_label"));
                    jSONObject3.put("ad_event_union_user_id", C9286t.m43880vf(uri, "union_user_id"));
                    jSONObject3.put("ad_event_app_siteid", C9420y.m44864qa().m44925ot());
                    jSONObject3.put("ad_event_live_type", "1");
                    map2.put("log_extra", jSONObject3.toString());
                    jSONObject2.put("log_extra", jSONObject3.toString());
                }
                String strOptString2 = jSONObject.optString(InnoMain.INNO_KEY_CID);
                jSONObject2.put("creativeID", strOptString2);
                map2.put("creative_id", strOptString2);
                map2.put("IESLiveEffectAdTrackExtraServiceKey", jSONObject2.toString());
                String strM43880vf = C9286t.m43880vf(uri, "owner_open_id");
                if (TextUtils.isEmpty(strM43880vf)) {
                    strM43880vf = C9286t.m43880vf(uri, "user_id");
                }
                map2.put("owner_open_id", strM43880vf);
                String strM43880vf2 = C9286t.m43880vf(uri, "pangle_live_room_data");
                if (!TextUtils.isEmpty(strM43880vf2)) {
                    map2.put("pangle_live_room_data", strM43880vf2);
                }
                map2.put("request_id", C9286t.m43880vf(uri, "request_id"));
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
        }
        return map2;
    }

    @Override // com.byazt.zui.InterfaceC11207dt
    /* JADX INFO: renamed from: a_ */
    public boolean mo54962a_(C7088k c7088k) {
        return m55028vf((InterfaceC10279g) c7088k) && this.f51370vf != null;
    }

    @Override // com.byazt.zui.AbstractC11211vf, com.byazt.zui.InterfaceC11207dt
    /* JADX INFO: renamed from: vf */
    public void mo54975vf(final String str, final C7088k c7088k, final long j) {
        C8075y.m36200a(new Runnable() { // from class: com.byazt.zui.i.1
            @Override // java.lang.Runnable
            public void run() {
                C11208i.this.m54982a(str, c7088k, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m54982a(String str, C7088k c7088k, long j) {
        try {
            if (this.f51370vf == null) {
                return;
            }
            Map<String, String> mapM54985vf = m54985vf(c7088k, (Map<String, Object>) null);
            Map<String, String> mapM51547vf = C10554vf.m51547vf(C9390c.getContext());
            mapM51547vf.put("room_id", mapM54985vf.get("room_id"));
            mapM51547vf.put("anchor_id", mapM54985vf.get("owner_open_id"));
            mapM51547vf.put("enter_from_merge", mapM54985vf.get("enter_from_merge"));
            mapM51547vf.put("enter_method", mapM54985vf.get("enter_method"));
            mapM51547vf.put("action_type", "click");
            mapM51547vf.put("request_id", mapM54985vf.get("request_id"));
            StringBuilder sb = new StringBuilder();
            sb.append(j);
            mapM51547vf.put("duration", sb.toString());
            mapM51547vf.put("is_other_channel", "union_ad");
            mapM51547vf.put("IESLiveEffectAdTrackExtraServiceKey", mapM54985vf.get("IESLiveEffectAdTrackExtraServiceKey"));
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry<String, String> entry : mapM51547vf.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
            this.f51370vf.apply(C9289dt.m43885vf().m43888vf(4).m43890vf(Void.class).m43889vf(0, str).m43889vf(1, jSONObject).m43887a());
        } catch (Throwable th) {
            if (C8826qa.m41130t()) {
                C8826qa.m41128t("TTInnerLiveHelper", "Throwable : ", th);
            }
        }
    }

    @Override // com.byazt.zui.InterfaceC11207dt
    /* JADX INFO: renamed from: a */
    public int mo54960a() {
        if (this.f51370vf != null) {
            try {
                Object objApply = this.f51370vf.apply(C9289dt.m43885vf().m43888vf(3).m43890vf(Object.class).m43889vf(0, 1).m43887a());
                if (objApply instanceof Integer) {
                    return ((Integer) objApply).intValue();
                }
            } catch (Throwable th) {
                C8826qa.m41123a(C8985t.TAG, th);
            }
        }
        return 0;
    }

    @Override // com.byazt.zui.InterfaceC11207dt
    /* JADX INFO: renamed from: a */
    public int mo54961a(C7088k c7088k) {
        if (this.f51370vf != null) {
            long jM55024vf = m55024vf(c7088k);
            if (jM55024vf == 0) {
                return 1;
            }
            try {
                Bundle bundle = new Bundle();
                bundle.putLong("room_id", jM55024vf);
                Object objApply = this.f51370vf.apply(C9289dt.m43885vf().m43888vf(3).m43890vf(Object.class).m43889vf(0, 2).m43889vf(1, bundle).m43887a());
                if (objApply instanceof Integer) {
                    return ((Integer) objApply).intValue();
                }
            } catch (Throwable th) {
                C8826qa.m41123a(C8985t.TAG, th);
            }
        }
        return 0;
    }

    @Override // com.byazt.zui.InterfaceC11207dt
    /* JADX INFO: renamed from: i */
    public int mo54964i() {
        if (this.f51370vf == null) {
            return 1;
        }
        try {
            Object objApply = this.f51370vf.apply(C9289dt.m43885vf().m43888vf(3).m43890vf(Object.class).m43889vf(0, 3).m43887a());
            if (objApply instanceof Boolean) {
                return ((Boolean) objApply).booleanValue() ? 2 : 1;
            }
            return 1;
        } catch (Throwable th) {
            C8826qa.m41123a(C8985t.TAG, th);
            return 1;
        }
    }

    @Override // com.byazt.zui.InterfaceC11207dt
    /* JADX INFO: renamed from: w */
    public boolean mo54979w() {
        return mo54960a() == 2;
    }

    @Override // com.byazt.zui.InterfaceC11207dt
    /* JADX INFO: renamed from: mj */
    public String mo54965mj() {
        if (this.f51370vf == null) {
            return null;
        }
        try {
            Object objApply = this.f51370vf.apply(C9289dt.m43885vf().m43888vf(3).m43890vf(Object.class).m43889vf(0, 4).m43887a());
            if (objApply instanceof String) {
                return (String) objApply;
            }
            return null;
        } catch (Throwable th) {
            C8826qa.m41123a(C8985t.TAG, th);
            return null;
        }
    }

    @Override // com.byazt.zui.InterfaceC11207dt
    /* JADX INFO: renamed from: vf */
    public int mo54971vf(InterfaceC10279g interfaceC10279g, InterfaceC11210t interfaceC11210t, String str, Map<String, Object> map) {
        if (interfaceC10279g == null || TextUtils.isEmpty(interfaceC10279g.mo28396t_()) || this.f51370vf == null) {
            return -1;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putString("schema", interfaceC10279g.mo28396t_());
            Object objApply = this.f51370vf.apply(C9289dt.m43885vf().m43888vf(3).m43890vf(Object.class).m43889vf(0, 5).m43889vf(1, bundle).m43887a());
            if (objApply == null) {
                return 4;
            }
            if (objApply instanceof Integer) {
                return ((Integer) objApply).intValue();
            }
        } catch (Throwable unused) {
        }
        return -1;
    }

    @Override // com.byazt.zui.InterfaceC11207dt
    /* JADX INFO: renamed from: y */
    public JSONObject mo54980y() {
        return this.f51369t;
    }

    @Override // com.byazt.zui.InterfaceC11207dt
    /* JADX INFO: renamed from: vf */
    public int mo54972vf(String str) {
        try {
            Bundle bundle = new Bundle();
            bundle.putString("schema", str);
            Object objApply = this.f51370vf.apply(C9289dt.m43885vf().m43888vf(3).m43890vf(Object.class).m43889vf(0, 6).m43889vf(1, bundle).m43887a());
            if (objApply instanceof Integer) {
                return ((Integer) objApply).intValue();
            }
        } catch (Throwable unused) {
        }
        return 0;
    }
}
