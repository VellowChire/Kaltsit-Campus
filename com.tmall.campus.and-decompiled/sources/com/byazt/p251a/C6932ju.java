package com.byazt.p251a;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.byazt.p360f.C7735t;
import com.byazt.p425hx.C8187vf;
import com.byazt.p675tg.InterfaceC10114vf;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import p007cj.mobile.utils.Common;

/* JADX INFO: renamed from: com.byazt.a.ju */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 63, 3})
public class C6932ju extends AbstractC6936vf {
    public C6932ju(Context context, C8187vf c8187vf, String str) {
        super(context, c8187vf, str);
    }

    @Override // com.byazt.p251a.InterfaceC6931i
    /* JADX INFO: renamed from: a */
    public Intent mo26484a() {
        String strM37114t = this.f28119a.m37114t("s");
        String strM33802vf = C7735t.m33802vf(this.f28119a.m37114t("bb"), strM37114t);
        if (!TextUtils.isEmpty(strM33802vf) && strM33802vf.split(SymbolExpUtil.SYMBOL_COMMA).length == 2) {
            String strM33802vf2 = C7735t.m33802vf(this.f28119a.m37114t("bc"), strM37114t);
            if (!TextUtils.isEmpty(strM33802vf2) && strM33802vf2.split(SymbolExpUtil.SYMBOL_COMMA).length == 2) {
                String[] strArrSplit = strM33802vf.split(SymbolExpUtil.SYMBOL_COMMA);
                String[] strArrSplit2 = strM33802vf2.split(SymbolExpUtil.SYMBOL_COMMA);
                String strM33802vf3 = C7735t.m33802vf(this.f28119a.m37114t(Common.bdStr), strM37114t);
                String strM33802vf4 = C7735t.m33802vf(this.f28119a.m37114t("be"), strM37114t);
                String strM33802vf5 = C7735t.m33802vf(this.f28119a.m37114t("bf"), strM37114t);
                HashMap map = new HashMap();
                map.put(strArrSplit[0], strArrSplit[1]);
                map.put(strArrSplit2[0], strArrSplit2[1]);
                map.put(strM33802vf3, this.f28120t);
                Intent intent = new Intent();
                intent.setAction(strM33802vf5);
                intent.setData(Uri.parse(strM33802vf4 + m26487vf(map)));
                intent.addFlags(268468224);
                return intent;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public static String m26487vf(Map<String, String> map) {
        if (map == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            stringBuffer.append(entry.getKey());
            stringBuffer.append("=");
            stringBuffer.append(URLEncoder.encode(entry.getValue()));
            stringBuffer.append("&");
        }
        String string = stringBuffer.toString();
        return string.endsWith("&") ? string.substring(0, string.length() - 1) : string;
    }
}
