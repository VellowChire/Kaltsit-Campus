package com.smartdigimkt.p1372n2;

import android.view.ViewGroup;
import android.widget.ImageView;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1396r1.InterfaceC18584b3;

/* JADX INFO: renamed from: com.smartdigimkt.n2.n */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC18332n {
    /* JADX INFO: renamed from: a */
    public static void m77344a(ImageView imageView, boolean z) {
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        layoutParams.width = 0;
        if (z) {
            layoutParams.height = 0;
        }
        imageView.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: a */
    public static float m77343a(InterfaceC18584b3 interfaceC18584b3, boolean z, C18016a c18016a, boolean z2) {
        int i;
        AbstractC18075d abstractC18075d;
        AbstractC18075d abstractC18075d2;
        if (c18016a == null || (abstractC18075d2 = c18016a.f66605r) == null) {
            i = 1;
        } else if (z) {
            i = abstractC18075d2.f66946z;
        } else {
            i = abstractC18075d2.f66843Q;
        }
        float f = 1.0f;
        if (interfaceC18584b3 != null) {
            if (i == 2) {
                f = 1.5f;
            } else if (i == 3) {
                f = 0.75f;
            } else if (i == 4) {
                f = 0.5f;
            }
            double d = (z && z2) ? 1.0d : (c18016a == null || (abstractC18075d = c18016a.f66605r) == null) ? 1.0d : abstractC18075d.f66921q1;
            interfaceC18584b3.setClickAreaScaleFactor(f);
            interfaceC18584b3.setClickViewAlpha(d);
        }
        return f;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m77345a(long j, C18016a c18016a) {
        long j2;
        AbstractC18075d abstractC18075d;
        if (c18016a == null || (abstractC18075d = c18016a.f66605r) == null) {
            j2 = 0;
        } else {
            j2 = abstractC18075d.f66924r1;
            if (j2 < 0) {
                return true;
            }
        }
        if (j <= 0) {
            return false;
        }
        boolean z = System.currentTimeMillis() - j > j2;
        System.currentTimeMillis();
        return z;
    }
}
