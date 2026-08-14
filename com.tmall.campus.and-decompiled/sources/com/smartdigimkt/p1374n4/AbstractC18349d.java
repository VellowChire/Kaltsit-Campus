package com.smartdigimkt.p1374n4;

import android.text.TextUtils;
import com.anythink.core.common.p157m.C4902f;
import com.smartdigimkt.p1338h4.AbstractC18020a;
import com.smartdigimkt.p1344i4.C18085c;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19240d;
import com.smartdigimkt.p1442y4.AbstractC19245i;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPOutputStream;
import mtopsdk.common.util.SymbolExpUtil;
import mtopsdk.network.util.Constants;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.n4.d */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC18349d {
    /* JADX INFO: renamed from: a */
    public static byte[] m77363a(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(str.getBytes(SymbolExpUtil.CHARSET_UTF8));
            gZIPOutputStream.close();
        } catch (Throwable unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX INFO: renamed from: b */
    public JSONObject mo76532b() {
        return AbstractC18020a.m77025a(mo76533c());
    }

    /* JADX INFO: renamed from: c */
    public int mo76533c() {
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public List mo77362d() {
        return null;
    }

    /* JADX INFO: renamed from: e */
    public Map mo76534e() {
        HashMap map = new HashMap();
        map.put(Constants.Protocol.CONTENT_ENCODING, "gzip");
        map.put("Content-Type", "application/json;charset=utf-8");
        return map;
    }

    /* JADX INFO: renamed from: f */
    public C18085c mo76535f() {
        return null;
    }

    /* JADX INFO: renamed from: g */
    public JSONObject mo77361g() {
        return AbstractC18020a.m77026a(mo76533c(), mo77362d());
    }

    /* JADX INFO: renamed from: h */
    public byte[] mo76536h() {
        String strMo76537i = mo76537i();
        if (TextUtils.isEmpty(strMo76537i)) {
            return new byte[0];
        }
        try {
            return strMo76537i.getBytes(SymbolExpUtil.CHARSET_UTF8);
        } catch (Throwable unused) {
            return strMo76537i.getBytes();
        }
    }

    /* JADX INFO: renamed from: i */
    public String mo76537i() {
        try {
            HashMap map = new HashMap();
            String strM78249b = AbstractC19240d.m78249b(mo76532b().toString());
            String strM78249b2 = AbstractC19240d.m78249b(mo77361g().toString());
            map.put(C4902f.f15113P, "1.0");
            map.put("p", strM78249b);
            map.put(C4902f.f15121X, strM78249b2);
            ArrayList<String> arrayList = new ArrayList(map.size());
            arrayList.addAll(map.keySet());
            Collections.sort(arrayList);
            StringBuilder sb = new StringBuilder();
            for (String str : arrayList) {
                if (sb.length() > 0) {
                    sb.append("&");
                }
                sb.append(str);
                sb.append("=");
                sb.append(map.get(str));
            }
            map.put("sign", AbstractC19245i.m78313a(mo76531a() + sb.toString()));
            Set<String> setKeySet = map.keySet();
            JSONObject jSONObject = new JSONObject();
            try {
                for (String str2 : setKeySet) {
                    jSONObject.put(str2, String.valueOf(map.get(str2)));
                }
                return jSONObject.toString();
            } catch (OutOfMemoryError unused) {
                System.gc();
                return "";
            }
        } catch (Throwable unused2) {
            return "";
        }
    }

    /* JADX INFO: renamed from: j */
    public abstract int mo76538j();

    /* JADX INFO: renamed from: k */
    public abstract String mo76539k();

    /* JADX INFO: renamed from: a */
    public String mo76531a() {
        return C19229g.m78213f().m78222b();
    }
}
