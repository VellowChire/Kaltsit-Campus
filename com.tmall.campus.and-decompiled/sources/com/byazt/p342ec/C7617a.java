package com.byazt.p342ec;

import android.text.TextUtils;
import com.byazt.p457je.C8511mj;
import com.byazt.p551nt.C9244td;
import com.byazt.p622rc.C9711fo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p680tm.C10127a;
import com.byazt.p709ux.AbstractC10288t;
import com.p1574uc.crashsdk.export.LogType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.ec.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, LogType.UNEXP_ANR, 63})
public class C7617a implements InterfaceC7620vf {
    @Override // com.byazt.p342ec.InterfaceC7620vf
    /* JADX INFO: renamed from: vf */
    public boolean mo32996vf(C10127a c10127a, AbstractC10288t abstractC10288t, List<C9711fo> list) {
        if (abstractC10288t == null || c10127a == null) {
            return false;
        }
        if (c10127a.m49355cz().m49433w(C8511mj.m39006vf(c10127a.m49381qa(), abstractC10288t)) == 0) {
            return true;
        }
        return m32997vf(abstractC10288t, list);
    }

    /* JADX INFO: renamed from: vf */
    public boolean m32997vf(AbstractC10288t abstractC10288t, List<C9711fo> list) {
        if (abstractC10288t == null || TextUtils.isEmpty(abstractC10288t.getAdNetworkSlotId()) || !abstractC10288t.isNormalAd() || C9244td.m43603vf(list)) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        Collections.sort(arrayList);
        return !C9244td.m43602a(arrayList) && abstractC10288t.getAdNetworkSlotId().equals(((C9711fo) arrayList.get(0)).m46698jq());
    }
}
