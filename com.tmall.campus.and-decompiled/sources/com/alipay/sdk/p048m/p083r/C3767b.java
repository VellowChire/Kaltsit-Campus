package com.alipay.sdk.p048m.p083r;

import android.text.TextUtils;
import com.alipay.sdk.p048m.p085s.C3771b;
import com.alipay.sdk.p048m.p086t.C3772a;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.alipay.sdk.m.r.b */
/* JADX INFO: loaded from: classes2.dex */
public class C3767b {

    /* JADX INFO: renamed from: a */
    public EnumC3766a f5492a;

    /* JADX INFO: renamed from: b */
    public String f5493b;

    /* JADX INFO: renamed from: c */
    public String[] f5494c;

    public C3767b(String str) {
        this.f5493b = str;
    }

    /* JADX INFO: renamed from: a */
    public static void m2855a(C3767b c3767b) {
        String[] strArrM2860c = c3767b.m2860c();
        if (strArrM2860c.length == 3 && TextUtils.equals("tid", strArrM2860c[0])) {
            C3772a c3772aM2908a = C3772a.m2908a(C3771b.m2902d().m2906b());
            if (TextUtils.isEmpty(strArrM2860c[1]) || TextUtils.isEmpty(strArrM2860c[2])) {
                return;
            }
            c3772aM2908a.m2919a(strArrM2860c[1], strArrM2860c[2]);
        }
    }

    /* JADX INFO: renamed from: b */
    public static String[] m2857b(String str) {
        ArrayList arrayList = new ArrayList();
        int iIndexOf = str.indexOf(40);
        int iLastIndexOf = str.lastIndexOf(41);
        if (iIndexOf == -1 || iLastIndexOf == -1 || iLastIndexOf <= iIndexOf) {
            return null;
        }
        for (String str2 : str.substring(iIndexOf + 1, iLastIndexOf).split("' *, *'", -1)) {
            arrayList.add(str2.trim().replaceAll(DXBindingXConstant.SINGLE_QUOTE, "").replaceAll("\"", ""));
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    /* JADX INFO: renamed from: c */
    public String[] m2860c() {
        return this.f5494c;
    }

    public C3767b(String str, EnumC3766a enumC3766a) {
        this.f5493b = str;
        this.f5492a = enumC3766a;
    }

    /* JADX INFO: renamed from: a */
    public static List<C3767b> m2854a(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        if (jSONObject == null) {
            return arrayList;
        }
        String[] strArrM2856a = m2856a(jSONObject.optString("name", ""));
        for (int i = 0; i < strArrM2856a.length; i++) {
            EnumC3766a enumC3766aM2853a = EnumC3766a.m2853a(strArrM2856a[i]);
            if (enumC3766aM2853a != EnumC3766a.None) {
                C3767b c3767b = new C3767b(strArrM2856a[i], enumC3766aM2853a);
                c3767b.f5494c = m2857b(strArrM2856a[i]);
                arrayList.add(c3767b);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public String m2859b() {
        return this.f5493b;
    }

    /* JADX INFO: renamed from: a */
    public static String[] m2856a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return str.split(";");
    }

    /* JADX INFO: renamed from: a */
    public EnumC3766a m2858a() {
        return this.f5492a;
    }
}
