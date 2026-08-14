package com.vivo.push.cache;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.alipay.mobile.bqcscanservice.BQCCameraParam;
import com.vivo.push.model.C24054a;
import com.vivo.push.util.C24068f;
import com.vivo.push.util.C24077o;
import com.vivo.push.util.C24088z;
import java.util.ArrayList;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.vivo.push.cache.a */
/* JADX INFO: compiled from: AppConfigSettings.java */
/* JADX INFO: loaded from: classes8.dex */
public final class C24038a extends AbstractC24040c<C24054a> {
    public C24038a(Context context) {
        super(context);
    }

    @Override // com.vivo.push.cache.AbstractC24040c
    /* JADX INFO: renamed from: a */
    public final List<C24054a> mo83479a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str)) {
            for (String str2 : str.trim().split("@#")) {
                String strTrim = str2.trim();
                String[] strArrSplit = strTrim.trim().split(SymbolExpUtil.SYMBOL_COMMA);
                if (strArrSplit.length >= 2) {
                    try {
                        String str3 = strArrSplit[0];
                        arrayList.add(new C24054a(str3, strTrim.substring(str3.length() + 1)));
                    } catch (Exception e) {
                        C24077o.m83645d("AppConfigSettings", "str2Clients E: ".concat(String.valueOf(e)));
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // com.vivo.push.cache.AbstractC24040c
    /* JADX INFO: renamed from: b */
    public final String mo83481b(String str) throws Exception {
        return new String(C24068f.m83606a(C24068f.m83605a(m83490e()), C24068f.m83605a(m83491f()), Base64.decode(str, 2)), SymbolExpUtil.CHARSET_UTF8);
    }

    /* JADX INFO: renamed from: c */
    public final C24054a m83482c(String str) {
        synchronized (AbstractC24040c.f75713a) {
            try {
                for (T t : this.f75714b) {
                    if (!TextUtils.isEmpty(t.m83550a()) && t.m83550a().equals(str)) {
                        return t;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.vivo.push.cache.AbstractC24040c
    /* JADX INFO: renamed from: a */
    public final String mo83478a() {
        return "com.vivo.pushservice.back_up";
    }

    /* JADX INFO: renamed from: b */
    public final int m83480b() {
        C24054a c24054aM83482c = m83482c("push_mode");
        if (c24054aM83482c != null && !TextUtils.isEmpty(c24054aM83482c.m83551b())) {
            try {
                return Integer.parseInt(c24054aM83482c.m83551b());
            } catch (Exception unused) {
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m83477a(int i) {
        if (i != -1) {
            return (i & 1) != 0;
        }
        return C24088z.m83688b("persist.sys.log.ctrl", BQCCameraParam.VALUE_NO).equals(BQCCameraParam.VALUE_YES);
    }
}
