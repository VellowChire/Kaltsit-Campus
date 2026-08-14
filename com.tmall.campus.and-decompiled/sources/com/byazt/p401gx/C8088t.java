package com.byazt.p401gx;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.p505ln.C8832w;
import com.byazt.p505ln.C8834y;
import com.byazt.p650sf.C9914vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p682tq.AbstractC10149vf;
import com.byazt.p720vi.AbstractC10337dt;
import com.byazt.p720vi.C10336a;
import com.byazt.p809zf.C11065a;
import java.io.File;
import java.io.IOException;

/* JADX INFO: renamed from: com.byazt.gx.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1318, 15})
public class C8088t {

    /* JADX INFO: renamed from: a */
    public static final String f34950a;

    /* JADX INFO: renamed from: vf */
    public static final String f34951vf;

    /* JADX INFO: renamed from: com.byazt.gx.t$vf */
    public interface vf<T> {
        /* JADX INFO: renamed from: vf */
        void mo32001vf(int i, String str);

        /* JADX INFO: renamed from: vf */
        void mo32002vf(T t);
    }

    static {
        StringBuilder sb = new StringBuilder("tt_derive");
        String str = File.separator;
        sb.append(str);
        sb.append("lottie");
        sb.append(str);
        sb.append("anim_img");
        f34951vf = sb.toString();
        f34950a = "tt_derive" + str + "lottie" + str + "anim_video";
    }

    /* JADX INFO: renamed from: vf */
    public static String m36322vf(Context context) {
        return C8834y.m41186vf(context, C9914vf.m47892vf().m47896t().mo44666l(), f34951vf).getAbsolutePath();
    }

    /* JADX INFO: renamed from: a */
    public static String m36321a(Context context) {
        return C8834y.m41186vf(context, C9914vf.m47892vf().m47896t().mo44666l(), f34950a).getAbsolutePath();
    }

    /* JADX INFO: renamed from: vf */
    public static void m36323vf(String str, Context context, final vf<File> vfVar) {
        if (context == null || TextUtils.isEmpty(str)) {
            if (vfVar != null) {
                vfVar.mo32001vf(2, "url is empty");
                return;
            }
            return;
        }
        C10336a c10336aMo44660dt = C9914vf.m47892vf().m47896t().mo44660dt();
        if (c10336aMo44660dt == null) {
            if (vfVar != null) {
                vfVar.mo32001vf(3, "exec is null");
            }
        } else {
            final String strM36322vf = m36322vf(context);
            final String strM41168a = C8832w.m41168a(str);
            c10336aMo44660dt.m50510vf(str);
            c10336aMo44660dt.m50501vf(strM36322vf, strM41168a);
            c10336aMo44660dt.m50500vf(new AbstractC10149vf() { // from class: com.byazt.gx.t.1
                @Override // com.byazt.p682tq.AbstractC10149vf
                /* JADX INFO: renamed from: vf */
                public void mo28623vf(AbstractC10337dt abstractC10337dt, C11065a c11065a) {
                    if (vfVar != null) {
                        File file = new File(strM36322vf, strM41168a);
                        if (file.exists()) {
                            vfVar.mo32002vf(file);
                        } else {
                            vfVar.mo32001vf(4, "file not exist");
                        }
                    }
                }

                @Override // com.byazt.p682tq.AbstractC10149vf
                /* JADX INFO: renamed from: vf */
                public void mo28624vf(AbstractC10337dt abstractC10337dt, IOException iOException) {
                    vf vfVar2 = vfVar;
                    if (vfVar2 != null) {
                        vfVar2.mo32001vf(1, "net err: " + iOException.getMessage());
                    }
                }
            });
        }
    }
}
