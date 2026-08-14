package com.byazt.p271az;

import android.text.TextUtils;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.byazt.az.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 315, 120})
public class C7095mj {

    /* JADX INFO: renamed from: a */
    public List<String> f29388a;

    /* JADX INFO: renamed from: vf */
    public String f29389vf;

    public C7095mj(Map<String, Object> map) {
        this.f29389vf = "";
        this.f29388a = new ArrayList();
        try {
            this.f29389vf = (String) map.get("auto_test_param");
            String str = (String) map.get("auto_test_hosts");
            if (TextUtils.isEmpty(str)) {
                return;
            }
            JSONArray jSONArray = new JSONArray(str);
            this.f29388a = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                this.f29388a.add(jSONArray.optString(i));
            }
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: vf */
    public String m28586vf() {
        return this.f29389vf;
    }

    /* JADX INFO: renamed from: a */
    public List<String> m28585a() {
        return this.f29388a;
    }
}
