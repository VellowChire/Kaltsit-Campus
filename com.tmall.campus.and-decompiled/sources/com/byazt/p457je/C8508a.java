package com.byazt.p457je;

import android.content.Context;
import com.byazt.hft.C8123vf;
import com.byazt.ive.C8450i;
import com.byazt.ive.C8453w;
import com.byazt.p268au.C7051t;
import com.byazt.p355er.C7692t;
import com.byazt.p483kk.C8651a;
import com.byazt.p569op.C9327mj;
import com.byazt.p569op.C9328t;
import com.byazt.p586pk.C9484t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p685tt.C10153t;
import com.byazt.p701ul.C10233vf;
import com.byazt.p786yd.C10881a;
import com.byazt.p786yd.C10885vf;
import com.byazt.qrv.C9655a;
import com.byazt.qrv.C9656dt;
import com.byazt.qrv.C9658mj;
import com.byazt.qrv.C9659t;
import com.byazt.qrv.C9660vf;
import com.byazt.qrv.C9661w;

/* JADX INFO: renamed from: com.byazt.je.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 936, 63})
public class C8508a {
    /* JADX INFO: renamed from: vf */
    public static void m38983vf(Context context, C10885vf c10885vf, C9661w c9661w, boolean z) {
        C10881a c10881aM53109yz;
        if (c10885vf != null && (c10881aM53109yz = c10885vf.m53109yz()) != null && c10881aM53109yz.m53083fo() == null) {
            C8651a.m40003dt("TMe", "使用聚合信息流广告自渲染模版混用场景时，需设置MediationNativeToBannerListener监听回调否则会影响相关功能使用，具体可以参考接入文档，若不能及时设置，建议修改瀑布流配置为模版信息流广告暂不进行混用。");
        }
        new C8450i(context, c10885vf, c9661w, z).mo27501vf();
    }

    /* JADX INFO: renamed from: vf */
    public static void m38982vf(Context context, C10885vf c10885vf, C9659t c9659t, boolean z) {
        new C8453w(context, c10885vf, c9659t, z).mo27501vf();
    }

    /* JADX INFO: renamed from: vf */
    public static void m38979vf(Context context, C10885vf c10885vf, C9655a c9655a) {
        new C7692t(context, c10885vf, c9655a).mo27501vf();
    }

    /* JADX INFO: renamed from: vf */
    public static void m38981vf(Context context, C10885vf c10885vf, C9658mj c9658mj) {
        new C10153t(context, c10885vf, c9658mj).mo27501vf();
    }

    /* JADX INFO: renamed from: vf */
    public static void m38984vf(Context context, C10885vf c10885vf, C10233vf c10233vf, boolean z) {
        new C9484t(context, c10885vf, c10233vf, z).mo27501vf();
    }

    /* JADX INFO: renamed from: vf */
    public static void m38978vf(Context context, C10885vf c10885vf, C8123vf c8123vf, C9660vf c9660vf, boolean z) {
        C7051t c7051t = new C7051t(context, c10885vf, c9660vf, z);
        if (c8123vf != null && c8123vf.m36522g() != 0) {
            c7051t.mo27502vf(c8123vf.m36522g());
        } else {
            c7051t.mo27501vf();
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m38980vf(Context context, C10885vf c10885vf, C9656dt c9656dt) {
        new C9328t(context, c10885vf, c9656dt).mo27501vf();
    }

    /* JADX INFO: renamed from: a */
    public static void m38977a(Context context, C10885vf c10885vf, C9656dt c9656dt) {
        new C9327mj(context, c10885vf, c9656dt).mo27501vf();
    }
}
