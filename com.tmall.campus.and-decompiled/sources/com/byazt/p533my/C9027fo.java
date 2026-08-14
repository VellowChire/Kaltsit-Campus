package com.byazt.p533my;

import android.text.TextUtils;
import com.byazt.p295cb.C7321l;
import com.byazt.p675tg.InterfaceC10114vf;
import com.p1449ss.android.downloadlib.activity.TTDelegateActivity;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.my.fo */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1396, 88})
public class C9027fo {

    /* JADX INFO: renamed from: vf */
    public static Map<String, vf> f40147vf = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: com.byazt.my.fo$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo30890vf();

        /* JADX INFO: renamed from: vf */
        void mo30891vf(String str);
    }

    /* JADX INFO: renamed from: vf */
    public static void m42351vf(String[] strArr, vf vfVar) {
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        String strValueOf = String.valueOf(System.currentTimeMillis());
        m42349vf(strValueOf, vfVar);
        TTDelegateActivity.m78442vf(strValueOf, strArr);
    }

    /* JADX INFO: renamed from: vf */
    public static void m42348vf(String str) {
        vf vfVarM42347t;
        if (TextUtils.isEmpty(str) || (vfVarM42347t = m42347t(str)) == null) {
            return;
        }
        vfVarM42347t.mo30890vf();
    }

    /* JADX INFO: renamed from: vf */
    public static void m42350vf(String str, String str2) {
        vf vfVarM42347t;
        if (TextUtils.isEmpty(str) || (vfVarM42347t = m42347t(str)) == null) {
            return;
        }
        vfVarM42347t.mo30891vf(str2);
    }

    /* JADX INFO: renamed from: vf */
    private static void m42349vf(String str, vf vfVar) {
        if (TextUtils.isEmpty(str) || vfVar == null) {
            return;
        }
        f40147vf.put(str, vfVar);
    }

    /* JADX INFO: renamed from: t */
    private static vf m42347t(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return f40147vf.remove(str);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m42346a(String str) {
        return C7321l.m30803i().mo39041vf(C7321l.getContext(), str);
    }
}
