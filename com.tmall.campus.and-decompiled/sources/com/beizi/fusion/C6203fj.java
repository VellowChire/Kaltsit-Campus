package com.beizi.fusion;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.beizi.fusion.widget.BZVideoView;

/* JADX INFO: renamed from: com.beizi.fusion.fj */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6203fj extends AbstractC6326k3 {
    public C6203fj(Context context, ViewGroup viewGroup, View view, String str) {
        viewGroup.setPadding(0, 0, 0, 0);
        this.f24826a = new C6231gj(context, viewGroup, view, str);
    }

    /* JADX INFO: renamed from: a */
    public void m21209a(int i, int i2, int i3, int i4) {
    }

    /* JADX INFO: renamed from: a */
    public void m21213a(AbstractC6480p1 abstractC6480p1) {
        AbstractC6354l3 abstractC6354l3 = this.f24826a;
        if (abstractC6354l3 != null && (abstractC6354l3 instanceof C6231gj)) {
            ((C6231gj) abstractC6354l3).m21547a(abstractC6480p1);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m21215b(View.OnTouchListener onTouchListener) {
        AbstractC6354l3 abstractC6354l3 = this.f24826a;
        if (abstractC6354l3 != null && (abstractC6354l3 instanceof C6231gj)) {
            ((C6231gj) abstractC6354l3).m21549b(onTouchListener);
        }
    }

    /* JADX INFO: renamed from: x */
    public void m21216x() {
        AbstractC6354l3 abstractC6354l3 = this.f24826a;
        if (abstractC6354l3 != null && (abstractC6354l3 instanceof C6231gj)) {
            ((C6231gj) abstractC6354l3).m21540Q();
        }
    }

    /* JADX INFO: renamed from: y */
    public BZVideoView m21217y() {
        AbstractC6354l3 abstractC6354l3 = this.f24826a;
        if (abstractC6354l3 != null && (abstractC6354l3 instanceof C6231gj)) {
            return ((C6231gj) abstractC6354l3).m21541R();
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m21212a(InterfaceC6122cm interfaceC6122cm) {
        AbstractC6354l3 abstractC6354l3 = this.f24826a;
        if (abstractC6354l3 != null && (abstractC6354l3 instanceof C6231gj)) {
            ((C6231gj) abstractC6354l3).m21545a(interfaceC6122cm);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m21211a(View view) {
        AbstractC6354l3 abstractC6354l3 = this.f24826a;
        if (abstractC6354l3 != null && (abstractC6354l3 instanceof C6231gj)) {
            ((C6231gj) abstractC6354l3).m21544a(view);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m21208a(int i, int i2) {
        AbstractC6354l3 abstractC6354l3 = this.f24826a;
        if (abstractC6354l3 != null && (abstractC6354l3 instanceof C6231gj)) {
            ((C6231gj) abstractC6354l3).m21548b(i, i2);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m21210a(View.OnTouchListener onTouchListener) {
        AbstractC6354l3 abstractC6354l3 = this.f24826a;
        if (abstractC6354l3 != null && (abstractC6354l3 instanceof C6231gj)) {
            ((C6231gj) abstractC6354l3).m21543a(onTouchListener);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m21214a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, int i2) {
        AbstractC6354l3 abstractC6354l3 = this.f24826a;
        if (abstractC6354l3 != null && (abstractC6354l3 instanceof C6231gj)) {
            C6245h5 c6245h5 = new C6245h5();
            if (!TextUtils.isEmpty(str)) {
                c6245h5.m21776g(str);
            }
            if (!TextUtils.isEmpty(str2)) {
                c6245h5.m21778h(str2);
            }
            if (!TextUtils.isEmpty(str3)) {
                c6245h5.m21772e(str3);
            }
            if (!TextUtils.isEmpty(str4)) {
                c6245h5.m21774f(str4);
            }
            if (!TextUtils.isEmpty(str5)) {
                c6245h5.m21768c(str5);
            }
            if (!TextUtils.isEmpty(str6)) {
                c6245h5.m21770d(str6);
            }
            if (!TextUtils.isEmpty(str7)) {
                c6245h5.m21764a(str7);
            }
            if (!TextUtils.isEmpty(str8)) {
                c6245h5.m21766b(str8);
            }
            c6245h5.m21763a(i2);
            ((C6231gj) this.f24826a).m21546a(c6245h5, i);
        }
    }
}
