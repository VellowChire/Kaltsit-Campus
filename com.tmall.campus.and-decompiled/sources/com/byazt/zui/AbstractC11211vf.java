package com.byazt.zui;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.kow.C8668vf;
import com.byazt.mrm.C8985t;
import com.byazt.ogx.C9285a;
import com.byazt.p271az.C7064cp;
import com.byazt.p271az.C7065cz;
import com.byazt.p271az.C7088k;
import com.byazt.p468js.C8567dt;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p794yq.C10944h;
import com.byazt.p817zn.C11132mp;
import com.byazt.p817zn.C11136po;
import com.byazt.uwb.InterfaceC10279g;
import java.util.Iterator;
import java.util.Map;
import java.util.function.Function;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.zui.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 62, 16})
public abstract class AbstractC11211vf implements InterfaceC11207dt {

    /* JADX INFO: renamed from: a */
    public volatile String f51368a;

    /* JADX INFO: renamed from: t */
    public JSONObject f51369t;

    /* JADX INFO: renamed from: vf */
    public volatile Function<SparseArray<Object>, Object> f51370vf = null;

    /* JADX INFO: renamed from: a_ */
    public void mo55023a_(String str) {
    }

    /* JADX INFO: renamed from: r_ */
    public abstract boolean mo54984r_();

    @Override // com.byazt.zui.InterfaceC11207dt
    /* JADX INFO: renamed from: t */
    public long mo54966t() {
        return -1L;
    }

    @Override // com.byazt.zui.InterfaceC11207dt
    /* JADX INFO: renamed from: t */
    public void mo54967t(InterfaceC10279g interfaceC10279g) {
    }

    @Override // com.byazt.zui.InterfaceC11207dt
    /* JADX INFO: renamed from: vf */
    public void mo54973vf() {
    }

    @Override // com.byazt.zui.InterfaceC11207dt
    /* JADX INFO: renamed from: vf */
    public void mo54975vf(String str, C7088k c7088k, long j) {
    }

    @Override // com.byazt.zui.InterfaceC11207dt
    /* JADX INFO: renamed from: vf */
    public void mo54977vf(Function<SparseArray<Object>, Object> function) {
        if (function == null) {
            return;
        }
        this.f51370vf = function;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m55028vf(InterfaceC10279g interfaceC10279g) {
        if (interfaceC10279g == null) {
            return false;
        }
        return mo54978vf(interfaceC10279g.mo28200fo(), interfaceC10279g.mo28235i());
    }

    @Override // com.byazt.zui.InterfaceC11207dt
    /* JADX INFO: renamed from: vf */
    public boolean mo54978vf(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            if (Long.parseLong(str) <= 0) {
                return false;
            }
            switch (i) {
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: vf */
    public long m55024vf(C7088k c7088k) {
        if (c7088k == null) {
            return 0L;
        }
        String strMo28200fo = c7088k.mo28200fo();
        if (TextUtils.isEmpty(strMo28200fo)) {
            strMo28200fo = m55025vf(c7088k.mo28227h());
        }
        try {
            return Long.parseLong(strMo28200fo);
        } catch (Exception unused) {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: vf */
    public String m55025vf(C7065cz c7065cz) {
        Map<String, String> mapM54440vf;
        if (c7065cz == null) {
            return null;
        }
        String strM27665a = c7065cz.m27665a();
        if (TextUtils.isEmpty(strM27665a)) {
            return null;
        }
        if ((strM27665a.startsWith("snssdk2329") || strM27665a.startsWith("snssdk1128")) && (mapM54440vf = C11132mp.m54440vf(strM27665a)) != null) {
            return mapM54440vf.get("room_id");
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public String m55026vf(InterfaceC10279g interfaceC10279g, String str, Map map) {
        if (map == null) {
            return str;
        }
        try {
            String str2 = (String) map.get("dpa_tag");
            if (TextUtils.isEmpty(str2)) {
                return str;
            }
            String strM27655i = C7064cp.m27655i(interfaceC10279g.mo28264ju(), str2);
            if (TextUtils.isEmpty(strM27655i)) {
                return str;
            }
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObject2 = new JSONObject(strM27655i);
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject.putOpt(next, jSONObject2.opt(next));
            }
            return jSONObject.toString();
        } catch (Exception e) {
            C8826qa.m41123a(C8985t.TAG, e);
            C10944h.m53426vf().m53487vf("getEcomLiveParams", e);
            return str;
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m55027vf(C7088k c7088k, String str, int i, int i2, int i3) {
        C8567dt.m39483vf(c7088k, str, i, i2, i3, mo54984r_());
    }

    /* JADX INFO: renamed from: vf */
    public boolean m55029vf(InterfaceC10279g interfaceC10279g, int i) {
        return interfaceC10279g.mo28235i() == 7 || i == 103;
    }

    /* JADX INFO: renamed from: a */
    public int m55022a(InterfaceC10279g interfaceC10279g) {
        C7065cz c7065czMo28227h;
        if (1 != C9285a.m43852vf().m43858i()) {
            return 2;
        }
        if (!C8668vf.m40111vf(interfaceC10279g)) {
            return 3;
        }
        if (C11136po.m54579ww() && (c7065czMo28227h = interfaceC10279g.mo28227h()) != null) {
            String strM27665a = c7065czMo28227h.m27665a();
            if (!TextUtils.isEmpty(strM27665a)) {
                Uri uri = Uri.parse(strM27665a);
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(uri);
                return C11136po.m54477a(intent, true) ? 0 : 4;
            }
        }
        return 0;
    }
}
