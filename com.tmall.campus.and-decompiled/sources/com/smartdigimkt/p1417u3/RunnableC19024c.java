package com.smartdigimkt.p1417u3;

import android.text.TextUtils;
import com.smartdigimkt.p1367m3.C18238a;
import com.smartdigimkt.p1367m3.C18239b;
import com.smartdigimkt.p1424v4.C19111d;
import com.smartdigimkt.p1430w4.C19181a;
import com.smartdigimkt.p1440y2.C19229g;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.smartdigimkt.u3.c */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC19024c implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f70175a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C18238a f70176b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f70177c = -1;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C19025d f70178d;

    public RunnableC19024c(C19025d c19025d, int i, C18238a c18238a) {
        this.f70178d = c19025d;
        this.f70175a = i;
        this.f70176b = c18238a;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008b A[EDGE_INSN: B:72:0x008b->B:28:0x008b BREAK  A[LOOP:0: B:12:0x004e->B:16:0x005b]] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x012b  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Map map;
        String str;
        C19025d c19025d = this.f70178d;
        int i = this.f70175a;
        C18238a c18238a = this.f70176b;
        long jCurrentTimeMillis = this.f70177c;
        c19025d.getClass();
        C19181a c19181aM78058a = C19111d.m78055c().m78058a();
        C18239b c18239b = new C18239b();
        c18239b.f67740a = i;
        c18239b.f67741b = c18238a;
        if (jCurrentTimeMillis <= 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        c18239b.f67742c = jCurrentTimeMillis;
        boolean z = false;
        if (C19229g.m78213f().m78230j()) {
            c18239b = null;
        } else {
            String str2 = c19181aM78058a.f70638I;
            if (TextUtils.isEmpty(str2)) {
                map = c19181aM78058a.f70682v;
                if (map != null) {
                    str = (String) map.get(String.valueOf(i));
                    if (!TextUtils.isEmpty(str)) {
                    }
                }
            } else {
                try {
                    JSONArray jSONArray = new JSONArray(str2);
                    int length = jSONArray.length();
                    String strValueOf = String.valueOf(c18238a.f67693O);
                    for (int i2 = 0; i2 < length; i2++) {
                        if (TextUtils.equals(strValueOf, jSONArray.optString(i2))) {
                            break;
                        }
                    }
                } catch (Throwable unused) {
                }
                map = c19181aM78058a.f70682v;
                if (map != null && map.containsKey(String.valueOf(i))) {
                    str = (String) map.get(String.valueOf(i));
                    if (!TextUtils.isEmpty(str)) {
                        String str3 = c18238a.f67709c;
                        if (TextUtils.isEmpty(str3) || str.contains(str3)) {
                        }
                    }
                }
            }
        }
        if (c18239b == null) {
            return;
        }
        C19025d c19025d2 = this.f70178d;
        int i3 = this.f70175a;
        C18238a c18238a2 = this.f70176b;
        c19025d2.getClass();
        int i4 = c18238a2.f67693O;
        if (i4 != 67 && i3 != 4 && i3 != 6) {
            if (i4 != 0 && !TextUtils.isEmpty(c18238a2.f67709c)) {
                if (TextUtils.isEmpty(c18238a2.f67687I) && TextUtils.isEmpty(c18238a2.f67688J)) {
                    Map map2 = C19111d.m78055c().m78058a().f70684x;
                    Map map3 = map2 != null ? (Map) map2.get("" + i3) : null;
                    if (map3 != null) {
                        if (map3.containsKey("0")) {
                            String str4 = (String) map3.get("0");
                            if (!TextUtils.isEmpty(str4) && str4.contains(c18238a2.f67709c)) {
                            }
                        } else if (map3.containsKey(String.valueOf(c18238a2.f67693O))) {
                            String str5 = (String) map3.get(String.valueOf(c18238a2.f67693O));
                            if (!TextUtils.isEmpty(str5) && str5.contains(c18238a2.f67709c)) {
                            }
                        }
                    }
                } else {
                    z = true;
                }
            }
        }
        c19025d2.m77951a(c18239b, z);
    }
}
