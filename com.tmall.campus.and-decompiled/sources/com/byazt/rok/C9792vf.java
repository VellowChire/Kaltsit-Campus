package com.byazt.rok;

import android.graphics.Rect;
import android.view.View;
import com.byazt.p369fl.C7798y;
import com.byazt.p664sv.C10051i;
import com.byazt.p664sv.RecyclerView;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.rok.C9790i;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.rok.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1021, 16})
public class C9792vf {

    /* JADX INFO: renamed from: a */
    public static int f44050a = 1;

    /* JADX INFO: renamed from: vf */
    public static int f44051vf;

    /* JADX INFO: renamed from: dt */
    public int f44052dt = 60;

    /* JADX INFO: renamed from: i */
    public int f44053i = f44050a;

    /* JADX INFO: renamed from: t */
    public C9790i.vf f44054t;

    /* JADX INFO: renamed from: vf */
    public int m47215vf(RecyclerView recyclerView) {
        C9790i.vf vfVar;
        View viewMo47204t;
        C9790i.vf vfVar2 = null;
        C10051i c10051i = recyclerView.getLayoutManager() instanceof C10051i ? (C10051i) recyclerView.getLayoutManager() : null;
        if (c10051i != null) {
            int iM48913z = c10051i.m48913z();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (int iM48897fo = c10051i.m48897fo(); iM48897fo <= iM48913z; iM48897fo++) {
                Object objM48444t = recyclerView.m48444t(iM48897fo);
                if ((objM48444t instanceof C9790i.vf) && (viewMo47204t = (vfVar = (C9790i.vf) objM48444t).mo47204t()) != null && m47214vf(viewMo47204t, this.f44052dt)) {
                    if (this.f44053i == f44051vf) {
                        vfVar.mo47203Q_();
                        this.f44054t = vfVar;
                        return iM48897fo;
                    }
                    linkedHashMap.put(Integer.valueOf(iM48897fo), vfVar);
                }
            }
            int i = Integer.MAX_VALUE;
            int iIntValue = -1;
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                int iM47212a = m47212a(((C9790i.vf) entry.getValue()).mo47204t());
                if (iM47212a < i) {
                    C9790i.vf vfVar3 = (C9790i.vf) entry.getValue();
                    iIntValue = ((Integer) entry.getKey()).intValue();
                    vfVar2 = vfVar3;
                    i = iM47212a;
                }
            }
            C9790i.vf vfVar4 = this.f44054t;
            if (vfVar4 != vfVar2) {
                if (vfVar4 != null) {
                    vfVar4.mo47202P_();
                }
                this.f44054t = vfVar2;
            }
            C9790i.vf vfVar5 = this.f44054t;
            if (vfVar5 != null) {
                vfVar5.mo47203Q_();
                return iIntValue;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: vf */
    public void m47216vf() {
        C9790i.vf vfVar = this.f44054t;
        if (vfVar == null || vfVar.mo47204t() == null || m47214vf(this.f44054t.mo47204t(), this.f44052dt)) {
            return;
        }
        this.f44054t.mo47202P_();
    }

    /* JADX INFO: renamed from: vf */
    private int m47213vf(View view) {
        Rect rect = new Rect();
        if (!view.getLocalVisibleRect(rect) || view.getMeasuredHeight() <= 0) {
            return -1;
        }
        return (rect.height() * 100) / view.getMeasuredHeight();
    }

    /* JADX INFO: renamed from: vf */
    private boolean m47214vf(View view, int i) {
        return view.getLocalVisibleRect(new Rect()) && view.getVisibility() == 0 && m47213vf(view) >= i;
    }

    /* JADX INFO: renamed from: a */
    private int m47212a(View view) {
        int iM34337vf = (int) (((double) C7798y.m34337vf(view.getContext())) / 2.3d);
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return Math.abs((iArr[1] + (view.getHeight() / 2)) - iM34337vf);
    }
}
