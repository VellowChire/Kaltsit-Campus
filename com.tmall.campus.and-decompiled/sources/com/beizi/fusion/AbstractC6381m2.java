package com.beizi.fusion;

import android.content.Context;
import android.text.TextUtils;
import com.beizi.fusion.InterfaceC6336kd;
import com.beizi.fusion.asnp.common.analyse2.base.model.biz.AnalyseAdCommon;
import com.beizi.fusion.asnp.common.analyse2.base.model.biz.AnalyseAdEventLog;
import com.beizi.fusion.asnp.common.analyse2.base.model.biz.AnalyseSimpleLog;
import com.beizi.fusion.asnp.common.analyse2.p245db.AnalyseEventDBModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.beizi.fusion.m2 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6381m2 {
    /* JADX INFO: renamed from: a */
    public static AnalyseEventDBModel m22884a(Context context, String str, String str2, InterfaceC6325k2 interfaceC6325k2, List list) {
        if (interfaceC6325k2 == null || list == null || list.isEmpty()) {
            return null;
        }
        interfaceC6325k2.mo20033a(list);
        return m22885a(context, str, str2, interfaceC6325k2.mo20036a());
    }

    /* JADX INFO: renamed from: b */
    public static AnalyseEventDBModel m22887b(Context context, String str, String str2, InterfaceC6325k2 interfaceC6325k2, List list) {
        if (interfaceC6325k2 == null || list.isEmpty()) {
            return null;
        }
        return m22885a(context, str, str2, m22886a(interfaceC6325k2, list).mo20036a());
    }

    /* JADX INFO: renamed from: a */
    private static AnalyseEventDBModel m22885a(Context context, String str, String str2, byte[] bArr) {
        AnalyseEventDBModel analyseEventDBModel = new AnalyseEventDBModel();
        analyseEventDBModel.m20053b(str);
        analyseEventDBModel.m20049a(str2);
        analyseEventDBModel.setEventTime(System.currentTimeMillis() + "");
        byte[] bArrMo21205b = ((InterfaceC6336kd) C6229gh.m21489a().m25701b(context)).mo21205b(bArr, str2, InterfaceC6336kd.a.NOT_APPEND, false);
        if (bArrMo21205b == null) {
            return null;
        }
        analyseEventDBModel.m20051a(bArrMo21205b);
        return analyseEventDBModel;
    }

    /* JADX INFO: renamed from: a */
    private static InterfaceC6325k2 m22886a(InterfaceC6325k2 interfaceC6325k2, List list) {
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            AnalyseSimpleLog analyseSimpleLog = (AnalyseSimpleLog) it.next();
            if (analyseSimpleLog instanceof AnalyseAdEventLog) {
                AnalyseAdCommon analyseAdCommonM20003b = ((AnalyseAdEventLog) analyseSimpleLog).m20003b();
                if (analyseAdCommonM20003b != null && !TextUtils.isEmpty(analyseAdCommonM20003b.m20000b())) {
                    hashSet.add(analyseAdCommonM20003b.m20000b());
                }
            } else {
                i++;
            }
        }
        ArrayList arrayList = new ArrayList(i);
        Map map = new HashMap((int) ((((double) hashSet.size()) / 0.75d) + 1.0d));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            AnalyseSimpleLog analyseSimpleLog2 = (AnalyseSimpleLog) it2.next();
            if (analyseSimpleLog2 instanceof AnalyseAdEventLog) {
                AnalyseAdEventLog analyseAdEventLog = (AnalyseAdEventLog) analyseSimpleLog2;
                AnalyseAdCommon analyseAdCommonM20003b2 = analyseAdEventLog.m20003b();
                if (analyseAdCommonM20003b2 != null && !TextUtils.isEmpty(analyseAdCommonM20003b2.m20000b())) {
                    String strM20000b = analyseAdCommonM20003b2.m20000b();
                    LinkedList linkedList = (LinkedList) map.get(strM20000b);
                    if (linkedList == null) {
                        linkedList = new LinkedList();
                        map.put(strM20000b, linkedList);
                    }
                    linkedList.add(analyseAdEventLog);
                }
            } else {
                arrayList.add(analyseSimpleLog2);
            }
        }
        if (!arrayList.isEmpty()) {
            interfaceC6325k2.mo20038c(arrayList);
        }
        if (!map.isEmpty()) {
            interfaceC6325k2.mo20034a(map);
        }
        return interfaceC6325k2;
    }
}
