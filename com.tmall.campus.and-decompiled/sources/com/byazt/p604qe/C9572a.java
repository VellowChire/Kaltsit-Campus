package com.byazt.p604qe;

import android.text.TextUtils;
import com.byazt.p399gv.C8076z;
import com.byazt.p505ln.C8811fo;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.C8832w;
import com.byazt.p575oy.C9389a;
import com.byazt.p575oy.C9390c;
import com.byazt.p595pw.C9530i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p682tq.AbstractC10149vf;
import com.byazt.p720vi.AbstractC10337dt;
import com.byazt.p720vi.C10336a;
import com.byazt.p809zf.C11065a;
import com.byazt.p809zf.C11066vf;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.qe.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 750, 63})
public class C9572a {

    /* JADX INFO: renamed from: a */
    public ReentrantLock f42945a;

    /* JADX INFO: renamed from: t */
    public Set<String> f42946t;

    /* JADX INFO: renamed from: vf */
    public Map<String, C9573vf> f42947vf;

    /* JADX INFO: renamed from: com.byazt.qe.a$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 750, 108})
    public static final class vf {

        /* JADX INFO: renamed from: vf */
        public static final C9572a f42954vf = new C9572a();
    }

    /* JADX INFO: renamed from: vf */
    public static C9572a m45900vf() {
        return vf.f42954vf;
    }

    private C9572a() {
        this.f42947vf = new HashMap();
        this.f42945a = new ReentrantLock();
        this.f42946t = new HashSet();
        String str = C9389a.m44356vf().get("sdk_brand_video_cahce", "");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                m45895a(jSONArray.optJSONObject(i));
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private C11066vf m45894a() {
        return C9530i.m45672vf().m45673a();
    }

    /* JADX INFO: renamed from: a */
    private void m45895a(JSONObject jSONObject) {
        if (jSONObject != null) {
            C9573vf c9573vf = new C9573vf(jSONObject);
            this.f42947vf.put(c9573vf.m45911a(), c9573vf);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m45908vf(JSONObject jSONObject) {
        final JSONArray jSONArrayM45899t = m45899t(jSONObject);
        if (jSONArrayM45899t == null || jSONArrayM45899t.length() == 0) {
            return;
        }
        C8811fo.m41000vf().postDelayed(new Runnable() { // from class: com.byazt.qe.a.1
            @Override // java.lang.Runnable
            public void run() {
                jSONArrayM45899t.length();
                C9572a.this.m45907vf(jSONArrayM45899t);
            }
        }, 20000L);
    }

    /* JADX INFO: renamed from: t */
    private JSONArray m45899t(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("creatives");
        JSONArray jSONArray = new JSONArray();
        if (jSONArrayOptJSONArray2 == null) {
            return jSONArray;
        }
        for (int i = 0; i < jSONArrayOptJSONArray2.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray2.optJSONObject(i);
            if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("precache_brand_video")) != null) {
                for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                    jSONArray.put(jSONArrayOptJSONArray.opt(i2));
                }
            }
        }
        return jSONArray;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m45907vf(JSONArray jSONArray) {
        try {
            this.f42945a.lock();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                m45895a(jSONArray.optJSONObject(i));
            }
            Map<String, C9573vf> mapM45897i = m45897i();
            int iM45898t = m45898t();
            m45896dt();
            delete(mapM45897i);
            this.f42945a.unlock();
            m45902vf(iM45898t);
        } catch (Throwable th) {
            this.f42945a.unlock();
            throw th;
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m45902vf(int i) {
        File[] fileArrListFiles = new File(C8076z.m36217vf()).listFiles();
        int iM52359qm = C9390c.m44357a().m52359qm();
        if (fileArrListFiles == null || fileArrListFiles.length <= iM52359qm - i) {
            return;
        }
        for (int i2 = 0; i2 < fileArrListFiles.length; i2++) {
            String strM45901vf = m45901vf(fileArrListFiles[i2]);
            if (!this.f42947vf.containsKey(strM45901vf) && fileArrListFiles[i2].exists()) {
                fileArrListFiles[i2].delete();
                C8826qa.m41121a("BrandVideoCacheManager", "delete not need:".concat(String.valueOf(strM45901vf)));
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private String m45901vf(File file) {
        String name = file.getName();
        int iLastIndexOf = name.lastIndexOf(".");
        return iLastIndexOf != -1 ? name.substring(0, iLastIndexOf) : name;
    }

    private void delete(Map<String, C9573vf> map) {
        Iterator<String> it = map.keySet().iterator();
        while (it.hasNext()) {
            map.get(it.next()).m45912a(C8076z.m36217vf());
        }
    }

    /* JADX INFO: renamed from: t */
    private int m45898t() {
        Iterator<String> it = this.f42947vf.keySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            C9573vf c9573vf = this.f42947vf.get(it.next());
            if (c9573vf != null) {
                String strM36217vf = C8076z.m36217vf();
                String strM45911a = c9573vf.m45911a();
                if (TextUtils.isEmpty(strM45911a)) {
                    strM45911a = C8832w.m41168a(c9573vf.m45917vf());
                }
                String strM45917vf = c9573vf.m45917vf();
                File file = new File(strM36217vf, strM45911a);
                if (!file.exists() || file.length() <= 0) {
                    i++;
                    if (this.f42946t.contains(strM45911a)) {
                        C8826qa.m41136vf("BrandVideoCacheManager", " task :" + strM45911a + " is running!");
                    } else {
                        this.f42946t.add(strM45911a);
                        m45906vf(strM45917vf, strM36217vf, strM45911a);
                    }
                }
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: vf */
    private void m45906vf(final String str, String str2, final String str3) {
        C10336a c10336aM53992dt = m45894a().m53992dt();
        c10336aM53992dt.m50510vf(str);
        c10336aM53992dt.m50501vf(str2, str3);
        c10336aM53992dt.m50500vf(new AbstractC10149vf() { // from class: com.byazt.qe.a.2
            @Override // com.byazt.p682tq.AbstractC10149vf
            /* JADX INFO: renamed from: vf */
            public void mo28623vf(AbstractC10337dt abstractC10337dt, C11065a c11065a) {
                C9572a.this.m45905vf(str3);
            }

            @Override // com.byazt.p682tq.AbstractC10149vf
            /* JADX INFO: renamed from: vf */
            public void mo28624vf(AbstractC10337dt abstractC10337dt, IOException iOException) {
                C8826qa.m41121a("BrandVideoCacheManager", "download " + str + " failed: " + iOException);
                C9572a.this.m45905vf(str3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m45905vf(String str) {
        try {
            this.f42945a.lock();
            this.f42946t.remove(str);
        } finally {
            this.f42945a.unlock();
        }
    }

    /* JADX INFO: renamed from: dt */
    private void m45896dt() {
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = this.f42947vf.keySet().iterator();
        while (it.hasNext()) {
            C9573vf c9573vf = this.f42947vf.get(it.next());
            if (c9573vf != null) {
                jSONArray.put(c9573vf.m45914i());
            }
        }
        C9389a.m44356vf().put("sdk_brand_video_cahce", jSONArray.toString());
    }

    /* JADX INFO: renamed from: i */
    private Map<String, C9573vf> m45897i() {
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, C9573vf>> it = this.f42947vf.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, C9573vf> next = it.next();
            if (next.getValue().m45913dt()) {
                map.put(next.getKey(), next.getValue());
                it.remove();
            } else {
                arrayList.add(next.getValue());
            }
        }
        int size = this.f42947vf.size() - C9390c.m44357a().m52359qm();
        if (size > 0) {
            Collections.sort(arrayList, new Comparator<C9573vf>() { // from class: com.byazt.qe.a.3
                @Override // java.util.Comparator
                /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
                public int compare(C9573vf c9573vf, C9573vf c9573vf2) {
                    long jM45915t = c9573vf2.m45915t() - c9573vf.m45915t();
                    if (jM45915t == 0) {
                        String strM36217vf = C8076z.m36217vf();
                        jM45915t = c9573vf.m45916vf(strM36217vf) - c9573vf2.m45916vf(strM36217vf);
                    }
                    return (int) jM45915t;
                }
            });
            for (int i = 0; i < size; i++) {
                C9573vf c9573vf = (C9573vf) arrayList.get(i);
                this.f42947vf.remove(c9573vf.m45911a());
                map.put(c9573vf.m45911a(), c9573vf);
            }
        }
        return map;
    }
}
