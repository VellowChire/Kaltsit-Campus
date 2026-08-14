package com.vivo.push.cache;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.vivo.push.model.C24054a;
import com.vivo.push.util.C24068f;
import com.vivo.push.util.C24077o;
import java.util.ArrayList;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.vivo.push.cache.e */
/* JADX INFO: compiled from: PushConfigSettings.java */
/* JADX INFO: loaded from: classes8.dex */
public final class C24042e extends AbstractC24040c<C24054a> {
    public C24042e(Context context) {
        super(context);
    }

    @Override // com.vivo.push.cache.AbstractC24040c
    /* JADX INFO: renamed from: a */
    public final List<C24054a> mo83479a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str2 : str.trim().split("@#")) {
            String strTrim = str2.trim();
            String[] strArrSplit = strTrim.trim().split(SymbolExpUtil.SYMBOL_COMMA);
            if (strArrSplit.length >= 2) {
                try {
                    String str3 = strArrSplit[0];
                    arrayList.add(new C24054a(str3, strTrim.substring(str3.length() + 1)));
                } catch (Exception e) {
                    C24077o.m83645d("PushConfigSettings", "str2Clients E: ".concat(String.valueOf(e)));
                }
            }
        }
        return arrayList;
    }

    @Override // com.vivo.push.cache.AbstractC24040c
    /* JADX INFO: renamed from: a */
    public final String mo83478a() {
        return "com.vivo.pushservice.other";
    }

    /* JADX INFO: renamed from: c */
    public final String m83492c(String str) {
        synchronized (AbstractC24040c.f75713a) {
            try {
                for (T t : this.f75714b) {
                    if (!TextUtils.isEmpty(t.m83550a()) && t.m83550a().equals(str)) {
                        return t.m83551b();
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.vivo.push.cache.AbstractC24040c
    /* JADX INFO: renamed from: b */
    public final String mo83481b(String str) throws Exception {
        return new String(C24068f.m83606a(C24068f.m83605a(m83490e()), C24068f.m83605a(m83491f()), Base64.decode(str, 2)), SymbolExpUtil.CHARSET_UTF8);
    }
}
