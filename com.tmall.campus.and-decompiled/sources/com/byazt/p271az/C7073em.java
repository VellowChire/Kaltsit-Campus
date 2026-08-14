package com.byazt.p271az;

import android.text.TextUtils;
import com.byazt.p427hz.C8192dt;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.az.em */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 315, 611})
public class C7073em {

    /* JADX INFO: renamed from: vf */
    public int f28966vf;

    public C7073em(JSONObject jSONObject) {
        this.f28966vf = 0;
        if (jSONObject == null) {
            return;
        }
        this.f28966vf = jSONObject.optInt("playable_reward_type", 0);
    }

    /* JADX INFO: renamed from: vf */
    public void m27825vf(JSONObject jSONObject) {
        try {
            jSONObject.put("playable_reward_type", this.f28966vf);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: t */
    private static C7073em m27823t(C7088k c7088k) {
        if (c7088k == null) {
            return null;
        }
        return c7088k.m28146ce();
    }

    /* JADX INFO: renamed from: vf */
    public static int m27824vf(C7088k c7088k) {
        int i;
        C7073em c7073emM27823t = m27823t(c7088k);
        if (c7073emM27823t == null || (i = c7073emM27823t.f28966vf) < 0 || i > 1) {
            return 0;
        }
        if (!TextUtils.isEmpty(C9390c.m44357a().m52396u()) || C7115tn.m28855ju(c7088k)) {
            return c7073emM27823t.f28966vf;
        }
        return 1;
    }

    /* JADX INFO: renamed from: a */
    public static int m27822a(C7088k c7088k) {
        C8192dt c8192dtM28714h = C7104ox.m28714h(c7088k);
        String resolution = c8192dtM28714h != null ? c8192dtM28714h.getResolution() : null;
        try {
            if (TextUtils.isEmpty(resolution)) {
                return 0;
            }
            String[] strArrSplit = resolution.split("x");
            if (strArrSplit.length < 2) {
                return 0;
            }
            if (Integer.parseInt(strArrSplit[0]) > Integer.parseInt(strArrSplit[1])) {
                return 1;
            }
        } catch (Exception unused) {
        }
        return 0;
    }
}
