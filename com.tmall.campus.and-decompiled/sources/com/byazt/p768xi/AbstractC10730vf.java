package com.byazt.p768xi;

import android.text.TextUtils;
import com.byazt.p420hs.C8155a;
import com.byazt.p551nt.C9223cp;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p709ux.AbstractC10288t;
import com.byazt.p791yk.C10923w;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.byazt.xi.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1004, 16})
public abstract class AbstractC10730vf {

    /* JADX INFO: renamed from: vf */
    public C10105a f49142vf;

    /* JADX INFO: renamed from: vf */
    public static String m52717vf(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str3)) {
            return str2;
        }
        if (!TextUtils.equals(str, "gdt") && !TextUtils.equals(str, MediationConstant.ADN_PANGLE)) {
            return str2;
        }
        return str2 + "_" + str3;
    }

    /* JADX INFO: renamed from: vf */
    public static String m52716vf(String str, String str2) {
        String[] strArrSplit;
        if (TextUtils.isEmpty(str2)) {
            return "";
        }
        if (TextUtils.equals(str, MediationConstant.ADN_PANGLE)) {
            String[] strArrSplit2 = str2.split("message:");
            if (strArrSplit2 != null && strArrSplit2.length > 0) {
                String str3 = strArrSplit2[0];
                if (!TextUtils.isEmpty(str3) && (strArrSplit = str3.trim().split(SymbolExpUtil.SYMBOL_COLON)) != null && strArrSplit.length >= 2) {
                    String str4 = strArrSplit[1];
                    if (!TextUtils.isEmpty(str4)) {
                        return str4.trim();
                    }
                }
            }
            return "";
        }
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        char[] charArray = str2.toCharArray();
        int i = 0;
        while (true) {
            if (i >= charArray.length) {
                break;
            }
            char c = charArray[i];
            if (c >= '0' && c <= '9') {
                sb.append(c);
                if (i == charArray.length - 1) {
                    arrayList.add(sb.toString());
                    break;
                }
            } else if (sb.length() > 0) {
                arrayList.add(sb.toString());
                sb.delete(0, sb.length());
            }
            if (arrayList.size() > 0) {
                return (String) arrayList.get(0);
            }
            i++;
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            sb2.append((String) it.next());
            sb2.append("_");
        }
        if (sb2.length() > 0) {
            sb2.delete(sb2.length() - 1, sb2.length());
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m52718vf() {
        boolean zM43488t = C9223cp.m43488t(C8155a.getContext());
        boolean zM43486a = C9223cp.m43486a(C8155a.getContext());
        if (C8155a.m36855a().m41506qa()) {
            return zM43488t || zM43486a;
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public final void m52719vf(AbstractC10288t abstractC10288t, String str, Map<String, Object> map) {
        if (abstractC10288t == null || abstractC10288t.getAdType() != 5) {
            return;
        }
        C10923w.m53327vf(abstractC10288t, this.f49142vf, str);
    }
}
