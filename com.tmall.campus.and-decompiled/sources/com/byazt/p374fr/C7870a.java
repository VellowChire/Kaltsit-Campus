package com.byazt.p374fr;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.C8832w;
import com.byazt.p505ln.C8834y;
import com.byazt.p613qr.C9652dt;
import com.byazt.p650sf.C9914vf;
import com.byazt.p657sn.InterfaceSharedPreferencesC9951i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p682tq.AbstractC10149vf;
import com.byazt.p720vi.AbstractC10337dt;
import com.byazt.p720vi.C10339t;
import com.byazt.p772xn.InterfaceC10779cp;
import com.byazt.p772xn.InterfaceC10782e;
import com.byazt.p772xn.InterfaceC10800qa;
import com.byazt.p809zf.C11065a;
import java.io.File;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.fr.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 771, 63})
public class C7870a {

    /* JADX INFO: renamed from: a */
    public static final String f33705a;

    /* JADX INFO: renamed from: dt */
    public static volatile C7870a f33706dt;

    /* JADX INFO: renamed from: vf */
    public static final String f33707vf;

    /* JADX INFO: renamed from: t */
    public final InterfaceSharedPreferencesC9951i f33708t = new C9652dt.vf().m46171vf("lottie_tpl_info").m46170vf(C9914vf.m47892vf().m47896t().getContext()).m46169vf(1).m46172vf(C9914vf.m47892vf().m47896t().mo44666l()).m46173vf();

    /* JADX INFO: renamed from: com.byazt.fr.a$vf */
    public interface vf<T> {
        /* JADX INFO: renamed from: vf */
        void mo34709vf(int i, String str);

        /* JADX INFO: renamed from: vf */
        void mo34710vf(T t);
    }

    static {
        StringBuilder sb = new StringBuilder("tt_derive");
        String str = File.separator;
        sb.append(str);
        sb.append("lottie");
        sb.append(str);
        sb.append("audio");
        f33707vf = sb.toString();
        f33705a = "tt_derive" + str + "lottie" + str + "anim_img";
    }

    private C7870a() {
    }

    /* JADX INFO: renamed from: vf */
    public static C7870a m34700vf() {
        if (f33706dt == null) {
            synchronized (C7870a.class) {
                try {
                    if (f33706dt == null) {
                        f33706dt = new C7870a();
                    }
                } finally {
                }
            }
        }
        return f33706dt;
    }

    /* JADX INFO: renamed from: vf */
    public void m34706vf(Context context, C7871vf c7871vf) {
        if (c7871vf != null) {
            String strM34722t = c7871vf.m34722t();
            if (!TextUtils.isEmpty(strM34722t)) {
                m34703a(strM34722t, null);
            }
            String strM34723vf = c7871vf.m34723vf();
            if (TextUtils.isEmpty(strM34723vf) || !TextUtils.isEmpty(m34705vf(strM34723vf))) {
                return;
            }
            m34708vf(strM34723vf, (vf<String>) null);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m34708vf(final String str, final vf<String> vfVar) {
        C10339t c10339tMo44664i = C9914vf.m47892vf().m47896t().mo44664i();
        if (c10339tMo44664i == null) {
            return;
        }
        c10339tMo44664i.m50510vf(str);
        c10339tMo44664i.m50524vf(new AbstractC10149vf() { // from class: com.byazt.fr.a.1
            @Override // com.byazt.p682tq.AbstractC10149vf
            /* JADX INFO: renamed from: vf */
            public void mo28623vf(AbstractC10337dt abstractC10337dt, C11065a c11065a) {
                String strM53978i;
                boolean z = false;
                if (c11065a != null) {
                    try {
                        if (c11065a.m53977g() && (strM53978i = c11065a.m53978i()) != null) {
                            try {
                                C8826qa.m41136vf("TTDeriveTplManager", "lottie content is ok, version: " + new JSONObject(strM53978i).optString("v"));
                                C7870a.this.m34702vf(str, strM53978i);
                                vf vfVar2 = vfVar;
                                if (vfVar2 != null) {
                                    vfVar2.mo34710vf(strM53978i);
                                    return;
                                }
                                return;
                            } catch (JSONException e) {
                                C8826qa.m41139vf(e);
                                if (vfVar != null) {
                                    String message = e.getMessage();
                                    if (message != null && message.length() > 100) {
                                        message = message.substring(0, 100);
                                    }
                                    vfVar.mo34709vf(10006, "lottieJsonUrl加载失败0, " + message);
                                    return;
                                }
                                return;
                            }
                        }
                    } catch (Throwable th) {
                        C8826qa.m41139vf(th);
                        vf vfVar3 = vfVar;
                        if (vfVar3 != null) {
                            vfVar3.mo34709vf(10001, "lottieJsonUrl加载失败2, " + th.getMessage());
                            return;
                        }
                        return;
                    }
                }
                vf vfVar4 = vfVar;
                if (vfVar4 != null) {
                    StringBuilder sb = new StringBuilder("lottieJsonUrl加载失败1, response is not null:");
                    sb.append(c11065a != null);
                    sb.append(", isSuccess:");
                    if (c11065a != null && c11065a.m53977g()) {
                        z = true;
                    }
                    sb.append(z);
                    vfVar4.mo34709vf(10001, sb.toString());
                }
            }

            @Override // com.byazt.p682tq.AbstractC10149vf
            /* JADX INFO: renamed from: vf */
            public void mo28624vf(AbstractC10337dt abstractC10337dt, IOException iOException) {
                vf vfVar2 = vfVar;
                if (vfVar2 != null) {
                    vfVar2.mo34709vf(10001, "lottieJsonUrl加载失败3, " + iOException.getMessage());
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public void m34707vf(Context context, String str, final vf<Bitmap> vfVar) {
        InterfaceC10779cp interfaceC10779cpM47895i = C9914vf.m47892vf().m47895i();
        if (interfaceC10779cpM47895i != null) {
            interfaceC10779cpM47895i.from(str).cacheDir(m34704vf(context)).config(Bitmap.Config.ARGB_4444).type(2).mo35635to(new InterfaceC10782e<Bitmap>() { // from class: com.byazt.fr.a.2
                @Override // com.byazt.p772xn.InterfaceC10782e
                public void onSuccess(InterfaceC10800qa<Bitmap> interfaceC10800qa) {
                    vf vfVar2;
                    try {
                        Bitmap result = interfaceC10800qa.getResult();
                        if (result == null || (vfVar2 = vfVar) == null) {
                            return;
                        }
                        vfVar2.mo34710vf(result);
                    } catch (Throwable th) {
                        C8826qa.m41139vf(th);
                    }
                }

                @Override // com.byazt.p772xn.InterfaceC10782e
                public void onFailed(int i, String str2, Throwable th) {
                    vf vfVar2 = vfVar;
                    if (vfVar2 != null) {
                        vfVar2.mo34709vf(i, "load lottie pic fail: ".concat(String.valueOf(str2)));
                    }
                }
            }, 4);
        } else if (vfVar != null) {
            vfVar.mo34709vf(-1, "imageCenter is null");
        }
    }

    /* JADX INFO: renamed from: a */
    public void m34703a(String str, final vf<Bitmap> vfVar) {
        InterfaceC10779cp interfaceC10779cpM47895i = C9914vf.m47892vf().m47895i();
        if (interfaceC10779cpM47895i != null) {
            interfaceC10779cpM47895i.from(str).config(Bitmap.Config.ARGB_4444).type(2).mo35635to(new InterfaceC10782e<Bitmap>() { // from class: com.byazt.fr.a.3
                @Override // com.byazt.p772xn.InterfaceC10782e
                public void onSuccess(InterfaceC10800qa<Bitmap> interfaceC10800qa) {
                    vf vfVar2;
                    try {
                        Bitmap result = interfaceC10800qa.getResult();
                        if (result == null || (vfVar2 = vfVar) == null) {
                            return;
                        }
                        vfVar2.mo34710vf(result);
                    } catch (Throwable th) {
                        C8826qa.m41139vf(th);
                    }
                }

                @Override // com.byazt.p772xn.InterfaceC10782e
                public void onFailed(int i, String str2, Throwable th) {
                    vf vfVar2 = vfVar;
                    if (vfVar2 != null) {
                        vfVar2.mo34709vf(i, "load ad pic fail: ".concat(String.valueOf(str2)));
                    }
                }
            }, 4);
        } else if (vfVar != null) {
            vfVar.mo34709vf(-1, "imageCenter is null");
        }
    }

    /* JADX INFO: renamed from: vf */
    public String m34705vf(String str) {
        String strM41168a = C8832w.m41168a(str);
        if (TextUtils.isEmpty(strM41168a)) {
            return null;
        }
        return this.f33708t.get(strM41168a, "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m34702vf(String str, String str2) {
        String strM41168a = C8832w.m41168a(str);
        if (TextUtils.isEmpty(strM41168a)) {
            return;
        }
        this.f33708t.put(strM41168a, str2);
    }

    /* JADX INFO: renamed from: vf */
    public String m34704vf(Context context) {
        return C8834y.m41186vf(context, C9914vf.m47892vf().m47896t().mo44666l(), f33705a).getAbsolutePath();
    }
}
