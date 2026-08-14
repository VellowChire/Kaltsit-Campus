package com.meishu.sdk.meishu_ad;

import android.text.TextUtils;
import android.view.View;
import com.meishu.sdk.core.exception.ErrorCodeUtil;
import com.meishu.sdk.core.safe.C16038n;
import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.core.utils.C16110p1;
import com.meishu.sdk.core.utils.SdkHandler;
import com.meishu.sdk.meishu_ad.splash.C16264c;
import com.meishu.sdk.meishu_ad.splash.C16265d;
import com.meishu.sdk.meishu_ad.splash.InterfaceC16262a;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.z */
/* JADX INFO: compiled from: AdNative.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16305z extends C16038n {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C16265d f61120a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC16262a f61121b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C16264c f61122c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f61123d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f61124e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ View f61125f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C16276v f61126g;

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.z$a */
    /* JADX INFO: compiled from: AdNative.java */
    public class a extends RunnableC16036l {
        public a() {
        }

        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            try {
            } catch (Throwable th) {
                th.printStackTrace();
            }
            if (C16305z.this.f61126g.f60887u == 1) {
                return;
            }
            if (TextUtils.isEmpty(C16305z.this.f61120a.getVideo_cover()) && TextUtils.isEmpty(C16305z.this.f61120a.getDefImage())) {
                C16305z c16305z = C16305z.this;
                c16305z.f61126g.m72164a(c16305z.f61121b, "video load error", ErrorCodeUtil.RES_LOAD_ERROR);
                try {
                    C16110p1.m71955c(C16305z.this.f61122c.f60813b.getEventUrl(), ErrorCodeUtil.RENDER_AD_RESULT, "video 加载超时 cid:" + C16305z.this.f61120a.getCid());
                    return;
                } catch (Throwable th2) {
                    th2.printStackTrace();
                    return;
                }
            }
            if (C16305z.this.f61126g.f60888v != 1 && C16305z.this.f61126g.f60889w != 1) {
                C16305z c16305z2 = C16305z.this;
                c16305z2.f61126g.m72164a(c16305z2.f61121b, "video load error", ErrorCodeUtil.RES_LOAD_ERROR);
                try {
                    C16110p1.m71955c(C16305z.this.f61122c.f60813b.getEventUrl(), ErrorCodeUtil.RENDER_AD_RESULT, "video 加载超时 cid:" + C16305z.this.f61120a.getCid());
                    return;
                } catch (Throwable th3) {
                    th3.printStackTrace();
                    return;
                }
            }
            try {
                C16110p1.m71955c(C16305z.this.f61122c.f60813b.getEventUrl(), ErrorCodeUtil.RENDER_AD_RESULT, "video 加载超时 cid:" + C16305z.this.f61120a.getCid());
            } catch (Throwable th4) {
                th4.printStackTrace();
            }
            if (C16305z.this.f61126g.f60887u != 1) {
                C16305z c16305z3 = C16305z.this;
                C16276v.m72149a(c16305z3.f61126g, c16305z3.f61122c, c16305z3.f61120a, c16305z3.f61123d, c16305z3.f61124e, c16305z3.f61121b, c16305z3.f61125f);
                return;
            }
            return;
            th.printStackTrace();
        }
    }

    public C16305z(C16276v c16276v, C16265d c16265d, InterfaceC16262a interfaceC16262a, C16264c c16264c, int i, int i2, View view) {
        this.f61126g = c16276v;
        this.f61120a = c16265d;
        this.f61121b = interfaceC16262a;
        this.f61122c = c16264c;
        this.f61123d = i;
        this.f61124e = i2;
        this.f61125f = view;
    }

    @Override // com.meishu.sdk.core.safe.C16038n
    /* JADX INFO: renamed from: a */
    public void mo71784a() {
        this.f61126g.f60877k = true;
        cancel();
        SdkHandler.getInstance().runOnUiThread(new a());
    }
}
