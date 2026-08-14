package com.byazt.p361fa;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.p433if.C8317w;
import com.byazt.p610qo.C9619dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p772xn.InterfaceC10782e;
import com.byazt.p772xn.InterfaceC10800qa;
import com.byazt.p772xn.InterfaceC10808ww;
import com.byazt.p772xn.InterfaceC10811yz;
import java.io.File;

/* JADX INFO: renamed from: com.byazt.fa.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 764, 16})
public class C7744vf {

    /* JADX INFO: renamed from: vf */
    public static volatile C7744vf f33013vf;

    /* JADX INFO: renamed from: a */
    public Context f33014a;

    private C7744vf() {
    }

    /* JADX INFO: renamed from: vf */
    public static C7744vf m33846vf() {
        if (f33013vf == null) {
            synchronized (C7744vf.class) {
                try {
                    if (f33013vf == null) {
                        f33013vf = new C7744vf();
                    }
                } finally {
                }
            }
        }
        return f33013vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m33851vf(Context context) {
        if (context == null || this.f33014a != null) {
            return;
        }
        this.f33014a = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: vf */
    public void m33852vf(C8317w.a aVar, String str, InterfaceC7740g interfaceC7740g) {
        C7739dt c7739dt;
        if (interfaceC7740g == null) {
            return;
        }
        if (C7745w.m33854vf().m33866t()) {
            interfaceC7740g.mo30620vf();
            return;
        }
        if (aVar == null || (c7739dt = aVar.f36679y) == null) {
            interfaceC7740g.mo30620vf();
            return;
        }
        String strM33830vf = c7739dt.m33830vf();
        if (TextUtils.isEmpty(strM33830vf)) {
            interfaceC7740g.mo30620vf();
            return;
        }
        String strM33881t = C7746y.m33877vf().m33881t(strM33830vf);
        if (TextUtils.isEmpty(strM33881t)) {
            interfaceC7740g.mo30620vf();
            return;
        }
        String strM33848vf = m33848vf(str);
        if (TextUtils.isEmpty(strM33848vf)) {
            interfaceC7740g.mo30620vf();
        } else if (!new File(strM33881t, strM33848vf).exists()) {
            interfaceC7740g.mo30620vf();
        } else {
            m33850vf(strM33830vf, strM33881t, strM33848vf, interfaceC7740g);
        }
    }

    /* JADX INFO: renamed from: vf */
    private String m33848vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!str.startsWith("http")) {
            return str;
        }
        try {
            String lastPathSegment = Uri.parse(str).getLastPathSegment();
            if (!TextUtils.isEmpty(lastPathSegment)) {
                return lastPathSegment;
            }
            int iLastIndexOf = str.lastIndexOf(47);
            return (iLastIndexOf < 0 || iLastIndexOf >= str.length() + (-1)) ? str : str.substring(iLastIndexOf + 1);
        } catch (Exception unused) {
            return str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m33845a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C7746y.m33877vf().m33880a(str);
    }

    /* JADX INFO: renamed from: vf */
    private void m33850vf(final String str, String str2, String str3, final InterfaceC7740g interfaceC7740g) {
        ((InterfaceC10808ww) C9619dt.getService("local_img_loader")).from(m33847vf(str2, str3)).cacheDir(str2).isLocalRes(true).sync(false).config(Bitmap.Config.ARGB_8888).type(2).mo35634to(new InterfaceC10782e() { // from class: com.byazt.fa.vf.1
            @Override // com.byazt.p772xn.InterfaceC10782e
            public void onSuccess(InterfaceC10800qa interfaceC10800qa) {
                Bitmap bitmap = interfaceC10800qa != null ? (Bitmap) interfaceC10800qa.getResult() : null;
                if (bitmap != null && !bitmap.isRecycled()) {
                    C7744vf.this.m33845a(str);
                    interfaceC7740g.mo30621vf(bitmap);
                } else {
                    interfaceC7740g.mo30620vf();
                }
            }

            @Override // com.byazt.p772xn.InterfaceC10782e
            public void onFailed(int i, String str4, Throwable th) {
                interfaceC7740g.mo30620vf();
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    private static InterfaceC10811yz m33847vf(final String str, final String str2) {
        return new InterfaceC10811yz() { // from class: com.byazt.fa.vf.2
            @Override // com.byazt.p772xn.InterfaceC10811yz
            public SparseArray<Object> extra() {
                return null;
            }

            @Override // com.byazt.p772xn.InterfaceC10811yz
            public int getMemoryCacheSize() {
                return 1048576;
            }

            @Override // com.byazt.p772xn.InterfaceC10811yz
            public int getRawCacheSize() {
                return 0;
            }

            @Override // com.byazt.p772xn.InterfaceC10811yz
            public String getCacheDir() {
                return str;
            }

            @Override // com.byazt.p772xn.InterfaceC10811yz
            public String getName() {
                return str2;
            }
        };
    }
}
