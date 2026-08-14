package com.byazt.gvs;

import android.content.Context;
import com.byazt.ajc.C6988dt;
import com.byazt.ajc.C6991t;
import com.byazt.njz.C9150vf;
import com.byazt.nmf.C9185t;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.File;

/* JADX INFO: renamed from: com.byazt.gvs.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 885, 63})
public class C8077a extends AbstractC8079vf {

    /* JADX INFO: renamed from: vf */
    public final File f34863vf;

    /* JADX INFO: renamed from: vf */
    public void m36225vf() {
        C9150vf.m42940vf(new Runnable() { // from class: com.byazt.gvs.a.1
            @Override // java.lang.Runnable
            public void run() {
                C8077a.this.m36221a();
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m36221a() {
        C6991t.m26849vf().m26851a();
        Context context = C6988dt.getContext();
        if (context != null) {
            C9185t.m43249vf(context).m43250vf(1);
        }
        for (File file : this.f34863vf.listFiles()) {
            try {
                file.delete();
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.byazt.gvs.AbstractC8079vf
    /* JADX INFO: renamed from: t */
    public File mo36224t(String str) {
        return m36223i(str);
    }

    @Override // com.byazt.gvs.AbstractC8079vf
    /* JADX INFO: renamed from: dt */
    public File mo36222dt(String str) {
        return m36223i(str);
    }

    /* JADX INFO: renamed from: i */
    public File m36223i(String str) {
        return new File(this.f34863vf, str);
    }
}
