package com.byazt.p667sy;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Environment;
import android.os.StatFs;
import android.os.SystemClock;
import android.text.TextUtils;
import com.anythink.core.common.p157m.C4902f;
import com.byazt.p271az.C7079gq;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11117e;
import com.byazt.p817zn.C11143tn;
import com.kuaishou.weapon.p887p0.C13009t;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.sy.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2449, 16})
public class C10075vf {

    /* JADX INFO: renamed from: vf */
    public static final C10075vf f45499vf = new C10075vf();

    /* JADX INFO: renamed from: g */
    public int[] f45502g;

    /* JADX INFO: renamed from: mj */
    public C7079gq f45504mj;

    /* JADX INFO: renamed from: y */
    public boolean f45507y;

    /* JADX INFO: renamed from: a */
    public String f45500a = "";

    /* JADX INFO: renamed from: t */
    public String f45505t = "";

    /* JADX INFO: renamed from: dt */
    public String f45501dt = "";

    /* JADX INFO: renamed from: i */
    public String f45503i = "";

    /* JADX INFO: renamed from: w */
    public JSONArray f45506w = new JSONArray();

    /* JADX INFO: renamed from: vf */
    public static C10075vf m49046vf() {
        return f45499vf;
    }

    private C10075vf() {
    }

    /* JADX INFO: renamed from: vf */
    public void m49047vf(Context context) {
        if (!C9390c.m44357a().m52343ot()) {
            this.f45507y = false;
            return;
        }
        if (this.f45507y) {
            return;
        }
        try {
            m49042a();
            m49043dt();
            m49044t();
            m49041a(context);
            m49045t(context);
            this.f45504mj = C11117e.m54336z();
            this.f45507y = true;
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m49048vf(C7079gq c7079gq) {
        this.f45504mj = c7079gq;
    }

    /* JADX INFO: renamed from: vf */
    public void m49050vf(int[] iArr) {
        this.f45502g = iArr;
    }

    /* JADX INFO: renamed from: a */
    private String m49042a() {
        String strM54634t = C11143tn.m54634t();
        this.f45500a = strM54634t;
        return strM54634t;
    }

    /* JADX INFO: renamed from: t */
    private Long m49044t() {
        Long lValueOf = Long.valueOf(new StatFs(Environment.getExternalStorageDirectory().getPath()).getTotalBytes());
        this.f45505t = lValueOf.toString();
        return lValueOf;
    }

    /* JADX INFO: renamed from: a */
    private ActivityManager.MemoryInfo m49041a(Context context) {
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
        this.f45501dt = String.valueOf(memoryInfo.totalMem);
        return memoryInfo;
    }

    /* JADX INFO: renamed from: dt */
    private Long m49043dt() {
        long jCurrentTimeMillis = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        this.f45503i = String.valueOf(jCurrentTimeMillis);
        return Long.valueOf(jCurrentTimeMillis);
    }

    /* JADX INFO: renamed from: t */
    private JSONArray m49045t(Context context) {
        JSONArray jSONArray = new JSONArray();
        try {
            HashMap map = new HashMap();
            map.put("com.ss.android.ugc.aweme", "a");
            map.put("com.ss.android.ugc.aweme.lite", "al");
            map.put("com.dragon.read", C13009t.f54750k);
            map.put("com.ss.android.article.news", "n");
            map.put("com.ss.android.article.lite", "nl");
            PackageManager packageManager = context.getPackageManager();
            for (Map.Entry entry : map.entrySet()) {
                try {
                    PackageInfo packageInfo = packageManager.getPackageInfo((String) entry.getKey(), 0);
                    long j = packageInfo.firstInstallTime;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("n", entry.getValue());
                    jSONObject.put("i", j);
                    if (TextUtils.equals((CharSequence) entry.getValue(), "a") || TextUtils.equals((CharSequence) entry.getValue(), "n")) {
                        jSONObject.put(C13009t.f54748i, packageInfo.lastUpdateTime);
                    }
                    jSONArray.put(jSONObject);
                } catch (Throwable unused) {
                }
            }
            this.f45506w = jSONArray;
        } catch (Throwable unused2) {
        }
        return jSONArray;
    }

    /* JADX INFO: renamed from: vf */
    public void m49049vf(JSONObject jSONObject) {
        if (C9390c.m44357a().m52343ot()) {
            try {
                C7079gq c7079gq = this.f45504mj;
                if (c7079gq != null) {
                    JSONObject jSONObjectM27986t = c7079gq.m27986t();
                    jSONObjectM27986t.put("sl", 0);
                    jSONObject.put(C4902f.f15178bA, jSONObjectM27986t);
                }
                jSONObject.put("boot_time_sec", this.f45503i);
                jSONObject.put("memory", this.f45501dt);
                jSONObject.put("disk", this.f45505t);
                jSONObject.put("client_tun", this.f45500a);
                jSONObject.put("pkg_info", this.f45506w);
                int[] iArr = this.f45502g;
                if (iArr != null) {
                    jSONObject.put("inode", Arrays.toString(iArr));
                }
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
        }
    }
}
