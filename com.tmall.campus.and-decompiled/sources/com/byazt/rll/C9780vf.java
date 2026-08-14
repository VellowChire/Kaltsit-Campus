package com.byazt.rll;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.byazt.cxp.C7461dt;
import com.byazt.p481ki.C8625vf;
import com.byazt.p481ki.InterfaceC8616a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.C8831vf;
import com.byazt.p575oy.C9390c;
import com.byazt.p595pw.C9530i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p720vi.C10339t;
import com.byazt.p767xh.C10726dt;
import com.byazt.p794yq.C10944h;
import com.byazt.p809zf.C11065a;
import com.byazt.p817zn.C11136po;
import com.nirvana.tools.logger.cache.p1216db.DBHelpTool;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.rll.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1259, 16})
public class C9780vf implements InterfaceC8616a {

    /* JADX INFO: renamed from: a */
    public static final FileFilter f44013a = new FileFilter() { // from class: com.byazt.rll.vf.1
        @Override // java.io.FileFilter
        public boolean accept(File file) {
            String name = file.getName();
            if (!name.startsWith("cpu")) {
                return false;
            }
            for (int i = 3; i < name.length(); i++) {
                if (!Character.isDigit(name.charAt(i))) {
                    return false;
                }
            }
            return true;
        }
    };

    /* JADX INFO: renamed from: vf */
    public static volatile C9780vf f44014vf;

    /* JADX INFO: renamed from: vf */
    public static C9780vf m47147vf() {
        if (f44014vf == null) {
            synchronized (C9780vf.class) {
                try {
                    if (f44014vf == null) {
                        f44014vf = new C9780vf();
                    }
                } finally {
                }
            }
        }
        return f44014vf;
    }

    @TargetApi(16)
    /* JADX INFO: renamed from: vf */
    public static long m47146vf(Context context) {
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
        return memoryInfo.totalMem;
    }

    /* JADX INFO: renamed from: t */
    public static int m47143t() {
        int i = -1;
        for (int i2 = 0; i2 < m47138dt(); i2++) {
            try {
                File file = new File("/sys/devices/system/cpu/cpu" + i2 + "/cpufreq/cpuinfo_max_freq");
                if (file.exists() && file.canRead()) {
                    byte[] bArr = new byte[128];
                    FileInputStream fileInputStream = new FileInputStream(file);
                    try {
                        fileInputStream.read(bArr);
                        int i3 = 0;
                        while (Character.isDigit(bArr[i3]) && i3 < 128) {
                            i3++;
                        }
                        int i4 = Integer.parseInt(new String(bArr, 0, i3));
                        if (i4 > i) {
                            i = i4;
                        }
                    } catch (NumberFormatException unused) {
                    } catch (Throwable th) {
                        fileInputStream.close();
                        throw th;
                    }
                    fileInputStream.close();
                }
            } catch (IOException unused2) {
                return -1;
            }
        }
        if (i == -1) {
            FileInputStream fileInputStream2 = new FileInputStream("/proc/cpuinfo");
            try {
                int iM47144vf = m47144vf("cpu MHz", fileInputStream2) * 1000;
                if (iM47144vf > i) {
                    i = iM47144vf;
                }
            } finally {
                fileInputStream2.close();
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: dt */
    public static int m47138dt() {
        try {
            int iM47139dt = m47139dt("/sys/devices/system/cpu/possible");
            if (iM47139dt == -1) {
                iM47139dt = m47139dt("/sys/devices/system/cpu/present");
            }
            return iM47139dt == -1 ? new File("/sys/devices/system/cpu/").listFiles(f44013a).length : iM47139dt;
        } catch (NullPointerException | SecurityException unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: dt */
    private static int m47139dt(String str) {
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
                String line = bufferedReader.readLine();
                bufferedReader.close();
                int iM47141i = m47141i(line);
                fileInputStream.close();
                return iM47141i;
            } finally {
            }
        } catch (IOException unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: i */
    private static int m47141i(String str) {
        if (str == null || !str.matches("0-[\\d]+$")) {
            return -1;
        }
        return Integer.valueOf(str.substring(2)).intValue() + 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0038, code lost:
    
        continue;
     */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static int m47144vf(String str, FileInputStream fileInputStream) {
        byte[] bArr = new byte[1024];
        try {
            int i = fileInputStream.read(bArr);
            int i2 = 0;
            while (i2 < i) {
                byte b = bArr[i2];
                if (b == 10 || i2 == 0) {
                    if (b == 10) {
                        i2++;
                    }
                    for (int i3 = i2; i3 < i; i3++) {
                        int i4 = i3 - i2;
                        if (bArr[i3] == str.charAt(i4)) {
                            if (i4 == str.length() - 1) {
                                return m47145vf(bArr, i3);
                            }
                        }
                    }
                }
                i2++;
            }
            return -1;
        } catch (IOException | NumberFormatException e) {
            C8826qa.m41139vf(e);
            return -1;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static int m47145vf(byte[] bArr, int i) {
        byte b;
        while (i < bArr.length && (b = bArr[i]) != 10) {
            if (Character.isDigit(b)) {
                int i2 = i + 1;
                while (i2 < bArr.length && Character.isDigit(bArr[i2])) {
                    i2++;
                }
                return Integer.parseInt(new String(bArr, 0, i, i2 - i));
            }
            i++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: vf */
    public void m47152vf(String str) {
        if (C9390c.m44357a().m52340om() && m47150a(str)) {
            m47142mj(str);
        }
        try {
            if (Double.parseDouble(C8625vf.m39967vf().m39969vf("DeviceRate", "bytebench_value", str)) <= 0.0d || (C9390c.m44357a().m52222az() && m47151t(str))) {
                m47149w(str);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: w */
    private void m47149w(String str) {
        try {
            C10339t c10339tM53994t = C9530i.m45672vf().m45673a().m53994t();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("os", "android");
            jSONObject.put("device_model", Build.MODEL);
            c10339tM53994t.m50510vf(Uri.parse(C11136po.m54588z("/api/ad/union/sdk/device_score")).buildUpon().appendQueryParameter("is_bidding", "1").appendQueryParameter("extra", C8831vf.m41160a(jSONObject.toString())).toString());
            C11065a c11065aMo50499vf = c10339tM53994t.mo50499vf();
            if (c11065aMo50499vf == null || !c11065aMo50499vf.m53977g()) {
                return;
            }
            JSONObject jSONObject2 = new JSONObject(c11065aMo50499vf.m53978i());
            if (jSONObject2.optInt("code") == 200) {
                double dOptDouble = jSONObject2.optDouble("score");
                if (dOptDouble > 0.0d) {
                    mo32202vf("bytebench_update_time", String.valueOf(System.currentTimeMillis()), str);
                    mo32202vf("bytebench_value", String.valueOf(dOptDouble), str);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("score", dOptDouble);
                    C10944h.m53426vf().m53454mj(jSONObject3);
                    return;
                }
                mo32202vf("bytebench_value", "-1.0", str);
                return;
            }
            mo32202vf("bytebench_value", "-1.0", str);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
            JSONObject jSONObject4 = new JSONObject();
            try {
                jSONObject4.put("score", -1);
                C10944h.m53426vf().m53454mj(jSONObject4);
            } catch (JSONException e2) {
                C8826qa.m41139vf(e2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001f  */
    /* JADX INFO: renamed from: mj */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int m47142mj(String str) {
        int iM47137a = m47137a(C9390c.getContext());
        int iM47140i = m47140i();
        int i = 2;
        if (iM47137a != 0 && iM47137a != 1 && iM47140i != 0) {
            if (iM47137a != 2 || iM47140i <= 0) {
                i = iM47137a > 2 ? iM47140i > 1 ? 0 : 1 : -1000;
            }
        }
        mo32202vf("ram_level", String.valueOf(iM47137a), str);
        mo32202vf("cpu_level", String.valueOf(iM47140i), str);
        mo32202vf("update_time", String.valueOf(System.currentTimeMillis()), str);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ram", iM47137a);
            jSONObject.put("cpu", iM47140i);
            jSONObject.put(DBHelpTool.RecordEntry.COLUMN_NAME_LEVEL, i);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        C10944h.m53426vf().m53495w(jSONObject);
        m47148vf(i, str);
        return i;
    }

    /* JADX INFO: renamed from: a */
    public boolean m47150a(String str) {
        String strMo32201vf = mo32201vf("update_time", str);
        return strMo32201vf.isEmpty() || System.currentTimeMillis() - Long.parseLong(strMo32201vf) >= 2592000000L;
    }

    /* JADX INFO: renamed from: t */
    public boolean m47151t(String str) {
        String strMo32201vf = mo32201vf("bytebench_update_time", str);
        return strMo32201vf.isEmpty() || System.currentTimeMillis() - Long.parseLong(strMo32201vf) >= 2592000000L;
    }

    /* JADX INFO: renamed from: a */
    private static int m47137a(Context context) {
        long jM47146vf = m47146vf(context) / 1048576;
        if (jM47146vf <= 2000) {
            return 0;
        }
        if (jM47146vf <= C3774b.f5560a) {
            return 1;
        }
        if (jM47146vf <= 4000) {
            return 2;
        }
        return jM47146vf <= 6000 ? 3 : 4;
    }

    /* JADX INFO: renamed from: i */
    private static int m47140i() {
        int iM47143t = m47143t() / 1000;
        if (iM47143t <= 1600) {
            return 0;
        }
        if (iM47143t <= 2000) {
            return 1;
        }
        return iM47143t <= 2500 ? 2 : 3;
    }

    @Override // com.byazt.p481ki.InterfaceC8616a
    /* JADX INFO: renamed from: a */
    public String mo32200a() {
        return "DeviceRate";
    }

    @Override // com.byazt.p481ki.InterfaceC8616a
    /* JADX INFO: renamed from: vf */
    public String mo32201vf(String str, String str2) {
        return C10726dt.m52709vf(null, mo32200a()).get(str, "");
    }

    @Override // com.byazt.p481ki.InterfaceC8616a
    /* JADX INFO: renamed from: vf */
    public void mo32202vf(String str, String str2, String str3) {
        C10726dt.m52709vf(null, mo32200a()).put(str, str2);
    }

    /* JADX INFO: renamed from: vf */
    private void m47148vf(int i, String str) {
        mo32202vf("device_level", String.valueOf(i), str);
        C7461dt.m31667vf().m31715y(i);
    }
}
