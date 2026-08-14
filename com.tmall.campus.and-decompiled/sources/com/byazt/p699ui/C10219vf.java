package com.byazt.p699ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import com.alibaba.wireless.security.SecExceptionCode;
import com.anythink.core.p212d.p214b.C5255e;
import com.byazt.kql.C8684a;
import com.byazt.kql.C8687mj;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7104ox;
import com.byazt.p364fe.C7762a;
import com.byazt.p399gv.C8065dt;
import com.byazt.p505ln.C8821mj;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.C8834y;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p814zk.C11079i;
import com.byazt.p817zn.C11134ot;
import com.byazt.wuj.C10554vf;
import com.p1265qm.advlib.trdparty.identifier.p1268pb.InnoMain;
import com.ubixnow.ooooo.oO00OOOo;
import java.io.File;
import java.io.FileFilter;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ui.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_SAFETOKEN_UNSUPPORTED, 16})
public class C10219vf {

    /* JADX INFO: renamed from: vf */
    @SuppressLint({"StaticFieldLeak"})
    public static volatile C10219vf f46205vf;

    /* JADX INFO: renamed from: a */
    public final Context f46206a;

    /* JADX INFO: renamed from: dt */
    public long f46207dt;

    /* JADX INFO: renamed from: t */
    public final C10218a f46208t;

    /* JADX INFO: renamed from: vf */
    public static C10219vf m49880vf() {
        if (f46205vf == null) {
            synchronized (C10219vf.class) {
                try {
                    if (f46205vf == null) {
                        f46205vf = new C10219vf(C9390c.getContext());
                    }
                } finally {
                }
            }
        }
        return f46205vf;
    }

    private C10219vf(Context context) {
        this.f46206a = context == null ? C9390c.getContext() : context.getApplicationContext();
        this.f46208t = new C10218a();
    }

    /* JADX INFO: renamed from: a */
    public void m49883a() {
        File fileM41056dt;
        File[] fileArrListFiles;
        C11079i.m54043vf(7).m54051vf();
        C11079i.m54043vf(8).m54051vf();
        if (("mounted".equals(C8065dt.m36149vf()) || !Environment.isExternalStorageRemovable()) && C8821mj.m41056dt(this.f46206a, false, null) != null) {
            fileM41056dt = C8821mj.m41056dt(this.f46206a, false, null);
        } else {
            fileM41056dt = C8821mj.m41055a(this.f46206a, false, null);
        }
        if (fileM41056dt == null || !fileM41056dt.exists() || !fileM41056dt.isDirectory() || (fileArrListFiles = fileM41056dt.listFiles(new FileFilter() { // from class: com.byazt.ui.vf.1
            @Override // java.io.FileFilter
            public boolean accept(File file) {
                if (file != null) {
                    return file.getName().contains("reward_video_cache");
                }
                return false;
            }
        })) == null || fileArrListFiles.length <= 0) {
            return;
        }
        for (File file : fileArrListFiles) {
            try {
                C8834y.m41185t(file);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public String m49886vf(boolean z, String str) {
        long jM52383t = C9390c.m44357a().m52383t(str);
        if (jM52383t > 0 && System.currentTimeMillis() - this.f46207dt < jM52383t) {
            return "1";
        }
        int i = z ? 7 : 8;
        C7088k c7088kM49882a = m49882a(z, str);
        if (c7088kM49882a == null) {
            return "0";
        }
        if (c7088kM49882a.m28234hz() + c7088kM49882a.m28131au() < System.currentTimeMillis()) {
            C11079i.m54043vf(i).m54053vf(str);
            return "1";
        }
        JSONObject jSONObjectM49881vf = m49881vf(c7088kM49882a);
        if (jSONObjectM49881vf != null) {
            this.f46207dt = System.currentTimeMillis();
            return jSONObjectM49881vf.toString();
        }
        return "0";
    }

    /* JADX INFO: renamed from: vf */
    private JSONObject m49881vf(C7088k c7088k) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("req_id", c7088k.m28498x());
            jSONObject.put(oO00OOOo.OooO0OO, Long.valueOf(c7088k.mo28335p()));
            jSONObject.put(InnoMain.INNO_KEY_CID, Long.valueOf(c7088k.mo28171dt()));
            jSONObject.put(C5255e.a.f18114h, c7088k.m28274kn());
            jSONObject.put("material_key", c7088k.m28327or());
            jSONObject.put("s_send_ts", c7088k.m28234hz());
            jSONObject.put("cache_time", c7088k.m28131au());
            jSONObject.put("ext", c7088k.m28161dd());
            return jSONObject;
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m49887vf(C7762a c7762a, String str) {
        this.f46208t.m49879vf(str, c7762a);
    }

    /* JADX INFO: renamed from: vf */
    public C7762a m49885vf(C7088k c7088k, String str) {
        return this.f46208t.m49878vf(c7088k == null ? null : c7088k.m28184el(), str);
    }

    /* JADX INFO: renamed from: a */
    public void m49884a(C7762a c7762a, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m49887vf(c7762a, str);
    }

    /* JADX INFO: renamed from: a */
    public synchronized C7088k m49882a(boolean z, String str) {
        C7088k c7088kM40280vf;
        try {
            if (z) {
                c7088kM40280vf = C8687mj.m40272vf().m40280vf(str, 0);
            } else {
                c7088kM40280vf = C8684a.m40251vf().m40280vf(str, 0);
            }
            if (c7088kM40280vf == null) {
                return null;
            }
            if (C11134ot.m54451t(c7088kM40280vf)) {
                if (TextUtils.isEmpty(str) || !str.endsWith("again")) {
                    return c7088kM40280vf;
                }
                return null;
            }
            if (C10554vf.m51549vf(c7088kM40280vf)) {
                return c7088kM40280vf;
            }
            if (C7104ox.m28719lg(c7088kM40280vf) == null) {
                return null;
            }
            return c7088kM40280vf;
        } catch (Throwable th) {
            throw th;
        }
    }
}
