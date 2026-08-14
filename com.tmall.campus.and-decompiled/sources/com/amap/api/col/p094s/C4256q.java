package com.amap.api.col.p094s;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.help.InputtipsQuery;
import com.amap.api.services.help.Tip;
import java.util.ArrayList;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.amap.api.col.s.q */
/* JADX INFO: compiled from: InputtipsHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4256q extends AbstractC4143b<InputtipsQuery, ArrayList<Tip>> {
    @Override // com.amap.api.col.p094s.AbstractC4143b, com.amap.api.col.p094s.AbstractC4116a
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object mo5698a(String str) throws AMapException {
        return m6631c(str);
    }

    public C4256q(Context context, InputtipsQuery inputtipsQuery) {
        super(context, inputtipsQuery);
    }

    /* JADX INFO: renamed from: c */
    private static ArrayList<Tip> m6631c(String str) throws AMapException {
        try {
            return C4257r.m6704j(new JSONObject(str));
        } catch (JSONException e) {
            C4249j.m6618a(e, "InputtipsHandler", "paseJSON");
            return null;
        }
    }

    @Override // com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: h */
    public final String mo5711h() {
        return C4248i.m6604a() + "/assistant/inputtips?";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.p094s.AbstractC4143b
    /* JADX INFO: renamed from: a_ */
    public final String mo5710a_() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("output=json");
        String strM5807b = AbstractC4143b.m5807b(((InputtipsQuery) ((AbstractC4116a) this).f8082b).getKeyword());
        if (!TextUtils.isEmpty(strM5807b)) {
            stringBuffer.append("&keywords=");
            stringBuffer.append(strM5807b);
        }
        String city = ((InputtipsQuery) ((AbstractC4116a) this).f8082b).getCity();
        if (!C4257r.m6702i(city)) {
            String strM5807b2 = AbstractC4143b.m5807b(city);
            stringBuffer.append("&city=");
            stringBuffer.append(strM5807b2);
        }
        String type = ((InputtipsQuery) ((AbstractC4116a) this).f8082b).getType();
        if (!C4257r.m6702i(type)) {
            String strM5807b3 = AbstractC4143b.m5807b(type);
            stringBuffer.append("&type=");
            stringBuffer.append(strM5807b3);
        }
        if (((InputtipsQuery) ((AbstractC4116a) this).f8082b).getCityLimit()) {
            stringBuffer.append("&citylimit=true");
        } else {
            stringBuffer.append("&citylimit=false");
        }
        LatLonPoint location = ((InputtipsQuery) ((AbstractC4116a) this).f8082b).getLocation();
        if (location != null) {
            stringBuffer.append("&location=");
            stringBuffer.append(location.getLongitude());
            stringBuffer.append(SymbolExpUtil.SYMBOL_COMMA);
            stringBuffer.append(location.getLatitude());
        }
        stringBuffer.append("&key=");
        stringBuffer.append(C4161br.m5925f(((AbstractC4116a) this).f8085e));
        return stringBuffer.toString();
    }
}
