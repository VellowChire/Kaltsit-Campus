package com.byazt.p358ex;

import android.text.TextUtils;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.ex.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1288, 16})
public class C7721vf {
    /* JADX INFO: renamed from: vf */
    public static String m33714vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return "key_tt_csj_node_line_";
        }
        if ("ad_show".equals(str)) {
            return "key_tt_csj_node_line_" + str + "_";
        }
        return "key_tt_csj_other_node_line_" + str + "_";
    }
}
