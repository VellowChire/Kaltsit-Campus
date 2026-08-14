package com.byazt.p422hu;

import android.text.TextUtils;
import android.view.View;
import com.byazt.p334dt.C7555a;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p413hl.C8138vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p802yz.AbstractC11027a;
import com.byazt.p815zl.C11095w;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.hu.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 775, 16})
public class C8166vf {

    /* JADX INFO: renamed from: a */
    public JSONArray f35613a;

    /* JADX INFO: renamed from: dt */
    public JSONArray f35614dt;

    /* JADX INFO: renamed from: i */
    public JSONArray f35615i;

    /* JADX INFO: renamed from: mj */
    public final AbstractViewOnTouchListenerC8137t f35616mj;

    /* JADX INFO: renamed from: t */
    public JSONArray f35617t;

    /* JADX INFO: renamed from: vf */
    public JSONArray f35618vf;

    /* JADX INFO: renamed from: w */
    public JSONArray f35619w;

    public C8166vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t) {
        this.f35616mj = abstractViewOnTouchListenerC8137t;
    }

    /* JADX INFO: renamed from: vf */
    public JSONObject m36987vf() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        this.f35618vf = new JSONArray();
        this.f35613a = new JSONArray();
        this.f35617t = new JSONArray();
        this.f35614dt = new JSONArray();
        this.f35615i = new JSONArray();
        this.f35619w = new JSONArray();
        m36984vf(this.f35616mj);
        if (this.f35618vf.length() > 0) {
            jSONObject.putOpt("close", this.f35618vf);
        }
        if (this.f35613a.length() > 0) {
            jSONObject.putOpt("convert", this.f35613a);
        }
        if (this.f35617t.length() > 0) {
            jSONObject.putOpt(C7555a.AD_TAG_DISLIKE, this.f35617t);
        }
        if (this.f35614dt.length() > 0) {
            jSONObject.putOpt("muteVideo", this.f35614dt);
        }
        if (this.f35615i.length() > 0) {
            jSONObject.putOpt("openPrivacy", this.f35615i);
        }
        if (this.f35619w.length() > 0) {
            jSONObject.putOpt("skip", this.f35619w);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: vf */
    private void m36984vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t) {
        if (abstractViewOnTouchListenerC8137t == null) {
            return;
        }
        if (abstractViewOnTouchListenerC8137t instanceof C8138vf) {
            m36985vf((C8138vf<?>) abstractViewOnTouchListenerC8137t);
        } else {
            m36983a(abstractViewOnTouchListenerC8137t);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m36985vf(C8138vf<?> c8138vf) {
        m36983a(c8138vf);
        List<AbstractViewOnTouchListenerC8137t<View>> listM36740mj = c8138vf.m36740mj();
        if (listM36740mj == null || listM36740mj.isEmpty()) {
            return;
        }
        Iterator<AbstractViewOnTouchListenerC8137t<View>> it = listM36740mj.iterator();
        while (it.hasNext()) {
            m36984vf(it.next());
        }
    }

    /* JADX INFO: renamed from: a */
    private void m36983a(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t) {
        Map<String, List<AbstractC11027a>> mapM54121y;
        if (abstractViewOnTouchListenerC8137t == null || abstractViewOnTouchListenerC8137t.m36710u() == null || (mapM54121y = abstractViewOnTouchListenerC8137t.m36710u().m54121y()) == null) {
            return;
        }
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        for (List<AbstractC11027a> list : mapM54121y.values()) {
            if (list != null && !list.isEmpty()) {
                Iterator<AbstractC11027a> it = list.iterator();
                while (it.hasNext()) {
                    List<C11095w.vf> listM54126a = it.next().m53819fo().m54126a();
                    if (listM54126a != null && !listM54126a.isEmpty()) {
                        for (C11095w.vf vfVar : listM54126a) {
                            if (vfVar != null && !TextUtils.isEmpty(vfVar.m54130a())) {
                                String strM54130a = vfVar.m54130a();
                                strM54130a.hashCode();
                                switch (strM54130a) {
                                    case "openPrivacy":
                                        if (!z5) {
                                            m36986vf(this.f35615i, abstractViewOnTouchListenerC8137t);
                                        }
                                        z5 = true;
                                        break;
                                    case "skip":
                                        if (!z6) {
                                            m36986vf(this.f35619w, abstractViewOnTouchListenerC8137t);
                                        }
                                        z6 = true;
                                        break;
                                    case "close":
                                        if (!z) {
                                            m36986vf(this.f35618vf, abstractViewOnTouchListenerC8137t);
                                        }
                                        z = true;
                                        break;
                                    case "convert":
                                        if (!z2) {
                                            m36986vf(this.f35613a, abstractViewOnTouchListenerC8137t);
                                        }
                                        z2 = true;
                                        break;
                                    case "muteVideo":
                                        if (!z4) {
                                            m36986vf(this.f35614dt, abstractViewOnTouchListenerC8137t);
                                        }
                                        z4 = true;
                                        break;
                                    case "dislike":
                                        if (!z3) {
                                            m36986vf(this.f35617t, abstractViewOnTouchListenerC8137t);
                                        }
                                        z3 = true;
                                        break;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m36986vf(JSONArray jSONArray, AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t) {
        View viewM36677g;
        View viewM36677g2;
        if (jSONArray == null || abstractViewOnTouchListenerC8137t == null || (viewM36677g = abstractViewOnTouchListenerC8137t.m36677g()) == null || (viewM36677g2 = this.f35616mj.m36677g()) == null) {
            return;
        }
        int[] iArr = new int[2];
        viewM36677g.getLocationInWindow(iArr);
        int[] iArr2 = new int[2];
        viewM36677g2.getLocationInWindow(iArr2);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("id", abstractViewOnTouchListenerC8137t.m36693n());
            jSONObject.putOpt("width", Integer.valueOf(viewM36677g.getWidth()));
            jSONObject.putOpt("height", Integer.valueOf(viewM36677g.getHeight()));
            jSONObject.putOpt("x", Integer.valueOf(iArr[0] - iArr2[0]));
            jSONObject.putOpt("y", Integer.valueOf(iArr[1] - iArr2[1]));
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
        jSONArray.put(jSONObject);
    }
}
