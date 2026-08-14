package com.byazt.p271az;

import android.text.TextUtils;
import com.byazt.bmr.C7250a;
import com.byazt.p575oy.C9389a;
import com.byazt.p595pw.C9530i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p682tq.AbstractC10149vf;
import com.byazt.p720vi.AbstractC10337dt;
import com.byazt.p720vi.C10339t;
import com.byazt.p809zf.C11065a;
import com.byazt.xlh.InterfaceC10751t;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.az.n */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 315, 48})
public class C7099n {

    /* JADX INFO: renamed from: a */
    public String f29420a;

    /* JADX INFO: renamed from: t */
    public List<C7250a> f29421t = new ArrayList();

    /* JADX INFO: renamed from: vf */
    public String f29422vf;

    public C7099n(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.f29422vf = jSONObject.optString("id");
        this.f29420a = jSONObject.optString("url");
        m28616t();
    }

    public C7099n(String str, JSONArray jSONArray) {
        this.f29422vf = str;
        m28620vf(jSONArray);
    }

    /* JADX INFO: renamed from: vf */
    public String m28622vf() {
        return this.f29422vf;
    }

    /* JADX INFO: renamed from: a */
    public List<C7250a> m28621a() {
        return this.f29421t;
    }

    /* JADX INFO: renamed from: t */
    private void m28616t() {
        String strM28618vf = m28618vf(this.f29422vf);
        if (!TextUtils.isEmpty(strM28618vf)) {
            m28615a(strM28618vf);
            return;
        }
        C10339t c10339tM53994t = C9530i.m45672vf().m45673a().m53994t();
        if (c10339tM53994t == null || TextUtils.isEmpty(this.f29420a)) {
            return;
        }
        c10339tM53994t.m50510vf(this.f29420a);
        c10339tM53994t.m50524vf(new AbstractC10149vf() { // from class: com.byazt.az.n.1
            @Override // com.byazt.p682tq.AbstractC10149vf
            /* JADX INFO: renamed from: vf */
            public void mo28624vf(AbstractC10337dt abstractC10337dt, IOException iOException) {
            }

            @Override // com.byazt.p682tq.AbstractC10149vf
            /* JADX INFO: renamed from: vf */
            public void mo28623vf(AbstractC10337dt abstractC10337dt, C11065a c11065a) {
                if (c11065a != null) {
                    try {
                        if (!c11065a.m53977g() || c11065a.m53978i() == null) {
                            return;
                        }
                        InterfaceC10751t interfaceC10751tM44356vf = C9389a.m44356vf();
                        String strM53978i = c11065a.m53978i();
                        interfaceC10751tM44356vf.put(C7099n.this.f29422vf, strM53978i);
                        C7099n.this.m28615a(strM53978i);
                    } catch (Exception unused) {
                    }
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    private String m28618vf(String str) {
        InterfaceC10751t interfaceC10751tM44356vf;
        if (TextUtils.isEmpty(str) || (interfaceC10751tM44356vf = C9389a.m44356vf()) == null) {
            return null;
        }
        return interfaceC10751tM44356vf.get(str, "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m28615a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONObject(str).getJSONArray("pattern");
            for (int i = 0; i < jSONArray.length(); i++) {
                this.f29421t.add(new C7250a(jSONArray.getJSONObject(i)));
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m28620vf(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                this.f29421t.add(new C7250a(jSONArray.getJSONObject(i)));
            } catch (Exception unused) {
                return;
            }
        }
    }
}
