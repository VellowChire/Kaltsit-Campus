package com.smartdigimkt.p1396r1;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.smartdigimkt.p1385p3.C18478m;
import com.smartdigimkt.p1385p3.C18480o;
import com.smartdigimkt.p1424v4.C19111d;
import com.smartdigimkt.p1430w4.C19181a;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1443z.AbstractC19283s;
import com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.smartdigimkt.r1.n0 */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18677n0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18728u0 f68655a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BaseScreenATView f68656b;

    public RunnableC18677n0(BaseScreenATView baseScreenATView, C18728u0 c18728u0) {
        this.f68656b = baseScreenATView;
        this.f68655a = c18728u0;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0053 A[EDGE_INSN: B:56:0x0053->B:26:0x0053 BREAK  A[LOOP:0: B:17:0x0038->B:24:0x004e], EDGE_INSN: B:57:0x0053->B:26:0x0053 BREAK  A[LOOP:0: B:17:0x0038->B:24:0x004e]] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0061 A[PHI: r0
  0x0061: PHI (r0v3 java.util.ArrayList) = (r0v2 java.util.ArrayList), (r0v15 java.util.ArrayList) binds: [B:32:0x0065, B:28:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ArrayList arrayList;
        C19181a c19181aM78058a = C19111d.m78055c().m78058a();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i = this.f68656b.f69096O;
        int iMin = 0;
        if (i == 2) {
            arrayList = c19181aM78058a.f70658c0;
            if (arrayList == null) {
                arrayList2 = new ArrayList();
            }
        } else if (i == 3) {
            arrayList = c19181aM78058a.f70659d0;
            arrayList2 = arrayList == null ? new ArrayList() : arrayList;
        } else if (i == 5) {
            ArrayList arrayList4 = c19181aM78058a.f70661e0;
            if (arrayList4 == null) {
                arrayList4 = new ArrayList();
            }
            arrayList2 = arrayList4;
            boolean z = arrayList2.size() >= 4;
            if (z) {
                for (int i2 = 0; i2 < 4; i2++) {
                    String str = (String) arrayList2.get(i2);
                    if (TextUtils.isEmpty(str) || !AbstractC19283s.m78383a(3, str)) {
                        break;
                    }
                }
                if (!z) {
                    arrayList2.clear();
                }
            } else if (!z) {
            }
        }
        if (arrayList2.size() == 0) {
            C19202e.m78157a().m78162a(new RunnableC18661l0(this, arrayList3));
            return;
        }
        if (arrayList2.size() > 0) {
            try {
                iMin = Math.min(this.f68656b.getResources().getDisplayMetrics().widthPixels, this.f68656b.getResources().getDisplayMetrics().heightPixels) / 2;
            } catch (Throwable unused) {
            }
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                Bitmap bitmapM77462b = C18478m.m77456a(this.f68656b.getContext()).m77462b(new C18480o(3, (String) it.next()), iMin, iMin);
                if (bitmapM77462b != null) {
                    arrayList3.add(bitmapM77462b);
                }
            }
            if (arrayList3.size() != arrayList2.size()) {
                arrayList3.clear();
            }
        }
        C19202e.m78157a().m78162a(new RunnableC18669m0(this, arrayList3));
    }
}
