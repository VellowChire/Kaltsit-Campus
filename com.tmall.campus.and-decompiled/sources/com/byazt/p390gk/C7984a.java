package com.byazt.p390gk;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.gk.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 803, 63})
public class C7984a {

    /* JADX INFO: renamed from: com.byazt.gk.a$vf */
    public interface vf<T> {
        /* JADX INFO: renamed from: a */
        T mo35682a();
    }

    /* JADX INFO: renamed from: vf */
    public static <T> T m35680vf(boolean z, String str, @NonNull vf<T> vfVar) {
        try {
            return vfVar.mo35682a();
        } catch (Throwable th) {
            if (th instanceof C7986vf) {
                throw th;
            }
            C7985t.m35686vf().m35692vf(z, th, str);
            if (TextUtils.isEmpty(str)) {
                throw th;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static <T> T m35679vf(vf<T> vfVar) {
        return (T) m35680vf(true, null, vfVar);
    }

    /* JADX INFO: renamed from: vf */
    public static void m35681vf(final Runnable runnable) {
        m35679vf(new vf<Void>() { // from class: com.byazt.gk.a.1
            @Override // com.byazt.p390gk.C7984a.vf
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Void mo35682a() {
                runnable.run();
                return null;
            }
        });
    }
}
