package com.huawei.hms.hatool;

import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: renamed from: com.huawei.hms.hatool.l0 */
/* JADX INFO: loaded from: classes5.dex */
public class C12645l0 implements InterfaceRunnableC12648m0 {

    /* JADX INFO: renamed from: a */
    public String f53374a;

    /* JADX INFO: renamed from: b */
    public String f53375b;

    /* JADX INFO: renamed from: c */
    public String f53376c;

    /* JADX INFO: renamed from: d */
    public List<C12656q> f53377d;

    public C12645l0(List<C12656q> list, String str, String str2, String str3) {
        this.f53374a = str;
        this.f53375b = str2;
        this.f53376c = str3;
        this.f53377d = list;
    }

    /* JADX INFO: renamed from: a */
    public final void m56926a() {
        C12630g0.m56802a(AbstractC12614b.m56702f(), "backup_event", AbstractC12661s0.m56993a(this.f53374a, this.f53376c, this.f53375b));
    }

    @Override // java.lang.Runnable
    public void run() {
        List<C12656q> list = this.f53377d;
        if (list == null || list.size() == 0) {
            C12672y.m57057d("hmsSdk", "failed events is empty");
            return;
        }
        if (C12655p0.m56960a(AbstractC12614b.m56702f(), "cached_v2_1", AbstractC12614b.m56704h() * 1048576)) {
            C12672y.m57059e("hmsSdk", "The cacheFile is full,Can not writing data! reqID:" + this.f53375b);
            return;
        }
        String strM56992a = AbstractC12661s0.m56992a(this.f53374a, this.f53376c);
        List<C12656q> list2 = C12668w.m57021b(AbstractC12614b.m56702f(), "cached_v2_1", strM56992a).get(strM56992a);
        if (list2 != null && list2.size() != 0) {
            this.f53377d.addAll(list2);
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<C12656q> it = this.f53377d.iterator();
        while (it.hasNext()) {
            try {
                jSONArray.put(it.next().m56968d());
            } catch (JSONException unused) {
                C12672y.m57059e("hmsSdk", "event to json error");
            }
        }
        String string = jSONArray.toString();
        if (string.length() > AbstractC12614b.m56701e() * 1048576) {
            C12672y.m57059e("hmsSdk", "this failed data is too long,can not writing it");
            this.f53377d = null;
            return;
        }
        C12672y.m57057d("hmsSdk", "data send failed, write to cache file...reqID:" + this.f53375b);
        C12630g0.m56805b(AbstractC12614b.m56702f(), "cached_v2_1", strM56992a, string);
        m56926a();
    }
}
