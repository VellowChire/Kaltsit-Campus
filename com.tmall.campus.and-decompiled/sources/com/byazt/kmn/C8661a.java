package com.byazt.kmn;

import android.widget.ImageView;
import com.byazt.ckr.C7387t;
import com.byazt.p271az.C7109r;
import com.byazt.p334dt.InterfaceC7559vf;
import com.byazt.p610qo.C9619dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p772xn.InterfaceC10779cp;
import com.byazt.p772xn.InterfaceC10787h;
import com.byazt.p817zn.C11119fj;
import java.io.InputStream;

/* JADX INFO: renamed from: com.byazt.kmn.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1046, 63})
public class C8661a {
    /* JADX INFO: renamed from: vf */
    public static InterfaceC7559vf m40081vf() {
        return new InterfaceC7559vf() { // from class: com.byazt.kmn.a.1
            @Override // com.byazt.p334dt.InterfaceC7559vf
            /* JADX INFO: renamed from: vf */
            public void mo32306vf(ImageView imageView, String str) {
                C8661a.m40084vf(C7387t.m31143vf(str)).mo35633to(imageView);
            }
        };
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC10787h m40084vf(String str) {
        return m40083vf(m40080a().from(str));
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC10787h m40082vf(C7109r c7109r) {
        return m40083vf(m40080a().from(c7109r.m28759vf()).width(c7109r.m28752a()).height(c7109r.m28758t()).key(c7109r.m28757mj()));
    }

    /* JADX INFO: renamed from: vf */
    public static InputStream m40085vf(String str, String str2) {
        return m40080a().getCacheStream(str, str2);
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC10779cp m40080a() {
        return (InterfaceC10779cp) C9619dt.getService("img_service");
    }

    /* JADX INFO: renamed from: vf */
    private static InterfaceC10787h m40083vf(InterfaceC10787h interfaceC10787h) {
        return C11119fj.m54346vf() ? interfaceC10787h.track(new C8662t()) : interfaceC10787h;
    }
}
