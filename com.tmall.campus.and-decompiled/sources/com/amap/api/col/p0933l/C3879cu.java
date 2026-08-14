package com.amap.api.col.p0933l;

import android.content.Context;
import com.amap.api.col.p0933l.C3878ct;
import com.amap.api.maps.MapsInitializer;
import com.autonavi.base.amap.mapcore.FileUtil;

/* JADX INFO: renamed from: com.amap.api.col.3l.cu */
/* JADX INFO: compiled from: CustomStyleTextureTask.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3879cu extends AbstractRunnableC4048jb {

    /* JADX INFO: renamed from: a */
    public Context f6170a;

    /* JADX INFO: renamed from: b */
    public C3878ct f6171b;

    /* JADX INFO: renamed from: c */
    public C3886da f6172c;

    /* JADX INFO: renamed from: d */
    public a f6173d;

    /* JADX INFO: renamed from: com.amap.api.col.3l.cu$a */
    /* JADX INFO: compiled from: CustomStyleTextureTask.java */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo3710a(String str, C3886da c3886da);
    }

    public C3879cu(Context context) {
        this.f6170a = context;
        if (this.f6171b == null) {
            this.f6171b = new C3878ct(context, "");
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3708a(String str) {
        C3878ct c3878ct = this.f6171b;
        if (c3878ct != null) {
            c3878ct.m3702b(str);
        }
    }

    @Override // com.amap.api.col.p0933l.AbstractRunnableC4048jb
    public final void runTask() {
        String str;
        try {
            if (MapsInitializer.getNetWorkEnable()) {
                C3878ct c3878ct = this.f6171b;
                if (c3878ct != null) {
                    C3878ct.a aVarM4227d = c3878ct.m4227d();
                    if (aVarM4227d == null || aVarM4227d.f6168a == null) {
                        str = null;
                    } else {
                        str = m3703a(this.f6170a) + "/custom_texture_data";
                        m3704a(str, aVarM4227d.f6168a);
                    }
                    a aVar = this.f6173d;
                    if (aVar != null) {
                        aVar.mo3710a(str, this.f6172c);
                    }
                }
                C3987gv.m4780a(this.f6170a, C3908dx.m3941a());
            }
        } catch (Throwable th) {
            C3987gv.m4789b(th, "CustomStyleTask", "download customStyle");
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m3704a(String str, byte[] bArr) throws Throwable {
        FileUtil.writeDatasToFile(str, bArr);
    }

    /* JADX INFO: renamed from: a */
    public static String m3703a(Context context) {
        return FileUtil.getMapBaseStorage(context);
    }

    /* JADX INFO: renamed from: a */
    public final void m3705a() {
        this.f6170a = null;
        if (this.f6171b != null) {
            this.f6171b = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m3709b() {
        C3906dv.m3917a().m3920a(this);
    }

    /* JADX INFO: renamed from: a */
    public final void m3706a(a aVar) {
        this.f6173d = aVar;
    }

    /* JADX INFO: renamed from: a */
    public final void m3707a(C3886da c3886da) {
        this.f6172c = c3886da;
    }
}
