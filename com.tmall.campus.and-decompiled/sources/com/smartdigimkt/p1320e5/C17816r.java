package com.smartdigimkt.p1320e5;

import android.text.TextUtils;
import com.smartdigimkt.p1306c5.C17620a;
import com.smartdigimkt.p1313d5.C17724a;
import com.smartdigimkt.p1332g4.AbstractC17996b;
import com.smartdigimkt.p1332g4.C17995a;
import com.smartdigimkt.p1367m3.C18238a;
import com.smartdigimkt.p1417u3.C19025d;
import com.smartdigimkt.p1424v4.InterfaceC19119l;
import com.smartdigimkt.p1430w4.C19185e;
import com.smartdigimkt.p1430w4.C19186f;
import com.smartdigimkt.p1436x4.AbstractC19205a;
import com.smartdigimkt.p1442y4.AbstractC19237b0;
import com.smartdigimkt.p1442y4.AbstractC19246j;
import com.smartdigimkt.p1442y4.AbstractC19259w;
import com.smartdigimkt.p1442y4.RunnableC19256t;
import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.SDMSDK;
import java.util.ArrayList;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: renamed from: com.smartdigimkt.e5.r */
/* JADX INFO: loaded from: classes6.dex */
public final class C17816r implements InterfaceC19119l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17620a f65933a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19185e f65934b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C18238a f65935c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C17818t f65936d;

    public C17816r(C17818t c17818t, C17620a c17620a, C19185e c19185e, C18238a c18238a) {
        this.f65936d = c17818t;
        this.f65933a = c17620a;
        this.f65934b = c19185e;
        this.f65935c = c18238a;
    }

    @Override // com.smartdigimkt.p1424v4.InterfaceC19119l
    /* JADX INFO: renamed from: a */
    public final void mo76790a() {
    }

    @Override // com.smartdigimkt.p1424v4.InterfaceC19119l
    /* JADX INFO: renamed from: b */
    public final void mo76793b() {
    }

    @Override // com.smartdigimkt.p1424v4.InterfaceC19119l
    /* JADX INFO: renamed from: b */
    public final void mo76794b(C19185e c19185e) {
    }

    @Override // com.smartdigimkt.p1424v4.InterfaceC19119l
    /* JADX INFO: renamed from: a */
    public final void mo76792a(C19185e c19185e) {
        C17995a c17995aM77003a;
        int i;
        int i2;
        C17818t c17818t = this.f65936d;
        C17620a c17620a = this.f65933a;
        c17818t.getClass();
        if (c19185e == null) {
            c17995aM77003a = AbstractC17996b.m77003a("10006", "The placeStrategy is null.");
        } else {
            ArrayList arrayListM78167a = AbstractC19205a.m78167a(c19185e, c19185e.f70718q, 3, 4);
            C19186f c19186f = !arrayListM78167a.isEmpty() ? (C19186f) arrayListM78167a.get(0) : null;
            String str = c19186f == null ? "The placeStrategy does not has ADX ad source." : "";
            if (TextUtils.isEmpty(str) && (i = c17620a.f65322c) != (i2 = c19185e.f70714m)) {
                str = "Format corresponding to API: " + AbstractC19246j.m78318a(String.valueOf(i)) + ", Format corresponding to placement strategy: " + AbstractC19246j.m78318a(String.valueOf(i2));
            }
            if (TextUtils.isEmpty(str) && c19185e.f70711j != 1) {
                str = "Placement Ads switch is close.";
            }
            c17620a.f65332m = c19186f;
            c17620a.f65331l = c19185e;
            c17995aM77003a = !TextUtils.isEmpty(str) ? AbstractC17996b.m77003a("10006", str) : null;
        }
        if (c17995aM77003a != null) {
            this.f65933a.m76588a(c17995aM77003a);
            this.f65936d.m76589a(this.f65933a);
            return;
        }
        C17620a c17620a2 = this.f65933a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C17724a c17724a = c17620a2.f65328i;
        if (c17724a != null) {
            c17724a.f65612c = jCurrentTimeMillis;
        }
        C18238a c18238a = this.f65933a.f65338s;
        if (c18238a != null) {
            if (c19185e == this.f65934b) {
                c18238a.f67734u = 1;
            } else {
                c18238a.f67734u = 2;
            }
        }
        AbstractC19237b0.m78244a(c18238a, c19185e);
        C19025d.m77907a(this.f65933a.f65320a).m77909a(10, c18238a);
        this.f65936d.m76589a(this.f65933a);
    }

    @Override // com.smartdigimkt.p1424v4.InterfaceC19119l
    /* JADX INFO: renamed from: a */
    public final void mo76791a(AdError adError) {
        ThreadPoolExecutor threadPoolExecutor;
        C17620a c17620a = this.f65933a;
        String str = c17620a.f65324e;
        String strM78318a = AbstractC19246j.m78318a(String.valueOf(c17620a.f65322c));
        String errorInfo = adError.getErrorInfo();
        ThreadPoolExecutor threadPoolExecutor2 = AbstractC19259w.f71040a;
        if (SDMSDK.getInstance().isNetworkLogDebug() && (threadPoolExecutor = AbstractC19259w.f71040a) != null) {
            threadPoolExecutor.execute(new RunnableC19256t(str, strM78318a, errorInfo));
        }
        this.f65933a.m76588a(AbstractC17996b.m77003a("10006", adError.getErrorInfo()));
        C17620a c17620a2 = this.f65933a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C17724a c17724a = c17620a2.f65328i;
        if (c17724a != null) {
            c17724a.f65612c = jCurrentTimeMillis;
        }
        AbstractC19237b0.m78244a(this.f65933a.f65338s, this.f65934b);
        C19025d.m77907a(this.f65933a.f65320a).m77909a(10, this.f65935c);
        this.f65936d.m76589a(this.f65933a);
    }
}
