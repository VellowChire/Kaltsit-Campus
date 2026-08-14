package com.amap.api.col.p0933l;

import android.content.Context;
import com.amap.api.col.p0933l.C3876cr;
import com.amap.api.maps.MapsInitializer;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;
import com.autonavi.base.amap.mapcore.FileUtil;
import java.io.File;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.amap.api.col.3l.cs */
/* JADX INFO: compiled from: CustomStyleTask.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3877cs extends AbstractRunnableC4048jb {

    /* JADX INFO: renamed from: a */
    public Context f6160a;

    /* JADX INFO: renamed from: b */
    public IAMapDelegate f6161b;

    /* JADX INFO: renamed from: c */
    public C3876cr f6162c;

    /* JADX INFO: renamed from: d */
    public String f6163d;

    /* JADX INFO: renamed from: e */
    public String f6164e;

    /* JADX INFO: renamed from: g */
    public String f6165g;

    /* JADX INFO: renamed from: h */
    public a f6166h;

    /* JADX INFO: renamed from: i */
    public int f6167i;

    /* JADX INFO: renamed from: com.amap.api.col.3l.cs$a */
    /* JADX INFO: compiled from: CustomStyleTask.java */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo3699a(byte[] bArr, int i);

        /* JADX INFO: renamed from: b */
        void mo3700b(byte[] bArr, int i);
    }

    public C3877cs(Context context, a aVar, int i, String str) {
        this.f6163d = null;
        this.f6164e = null;
        this.f6165g = null;
        this.f6160a = context;
        this.f6166h = aVar;
        this.f6167i = i;
        if (this.f6162c == null) {
            this.f6162c = new C3876cr(context, "", i != 0);
        }
        this.f6162c.m3689b(str);
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        sb.append(str == null ? "" : str);
        sb.append(".amapstyle");
        this.f6163d = sb.toString();
        this.f6164e = context.getCacheDir().getPath();
    }

    public C3877cs(Context context, IAMapDelegate iAMapDelegate) {
        this.f6163d = null;
        this.f6164e = null;
        this.f6165g = null;
        this.f6167i = 0;
        this.f6160a = context;
        this.f6161b = iAMapDelegate;
        if (this.f6162c == null) {
            this.f6162c = new C3876cr(context, "");
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3693a(String str) {
        C3876cr c3876cr = this.f6162c;
        if (c3876cr != null) {
            c3876cr.m3690c(str);
        }
        this.f6165g = str;
    }

    /* JADX INFO: renamed from: b */
    public final byte[] m3697b(String str) {
        if (str == null || this.f6164e == null) {
            return null;
        }
        return FileUtil.readFileContents(this.f6164e + File.separator + str);
    }

    /* JADX INFO: renamed from: a */
    public final void m3695a(String str, byte[] bArr) {
        if (str == null || bArr == null || this.f6164e == null) {
            return;
        }
        FileUtil.saveFileContents(this.f6164e + File.separator + str, bArr);
    }

    /* JADX INFO: renamed from: c */
    public final String m3698c(String str) {
        if (str == null) {
            return null;
        }
        Object objM3895b = C3904dt.m3895b(this.f6160a, "amap_style_config", "lastModified".concat(str), "");
        if (!(objM3895b instanceof String) || objM3895b == "") {
            return null;
        }
        return (String) objM3895b;
    }

    /* JADX INFO: renamed from: a */
    public final void m3694a(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        C3904dt.m3894a(this.f6160a, "amap_style_config", "lastModified".concat(str), str2);
    }

    @Override // com.amap.api.col.p0933l.AbstractRunnableC4048jb
    public final void runTask() {
        byte[] bArr;
        JSONObject jSONObject;
        try {
            if (MapsInitializer.getNetWorkEnable()) {
                if (this.f6162c != null) {
                    String str = this.f6165g + this.f6163d;
                    String strM3698c = m3698c(str);
                    if (strM3698c != null) {
                        this.f6162c.m3691d(strM3698c);
                    }
                    byte[] bArrM3697b = m3697b(str);
                    a aVar = this.f6166h;
                    if (aVar != null && bArrM3697b != null) {
                        aVar.mo3699a(bArrM3697b, this.f6167i);
                    }
                    C3876cr.a aVarM4227d = this.f6162c.m4227d();
                    if (aVarM4227d != null && (bArr = aVarM4227d.f6156a) != null) {
                        try {
                            jSONObject = new JSONObject(new String(bArr));
                        } catch (JSONException unused) {
                            jSONObject = null;
                        }
                        if (jSONObject == null) {
                            if (this.f6166h != null) {
                                if (!Arrays.equals(aVarM4227d.f6156a, bArrM3697b)) {
                                    this.f6166h.mo3700b(aVarM4227d.f6156a, this.f6167i);
                                }
                            } else {
                                IAMapDelegate iAMapDelegate = this.f6161b;
                                if (iAMapDelegate != null) {
                                    iAMapDelegate.setCustomMapStyle(iAMapDelegate.getMapConfig().isCustomStyleEnable(), aVarM4227d.f6156a);
                                }
                            }
                            m3695a(str, aVarM4227d.f6156a);
                            m3694a(str, aVarM4227d.f6158c);
                        }
                    }
                }
                C3987gv.m4780a(this.f6160a, C3908dx.m3941a());
                IAMapDelegate iAMapDelegate2 = this.f6161b;
                if (iAMapDelegate2 != null) {
                    iAMapDelegate2.setRunLowFrame(false);
                }
            }
        } catch (Throwable th) {
            C3987gv.m4789b(th, "CustomStyleTask", "download customStyle");
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3692a() {
        this.f6160a = null;
        if (this.f6162c != null) {
            this.f6162c = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m3696b() {
        C3906dv.m3917a().m3920a(this);
    }
}
