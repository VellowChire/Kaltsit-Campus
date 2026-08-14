package com.smartdigimkt.p1320e5;

import android.os.Bundle;
import android.text.TextUtils;
import com.anythink.core.bridge.C4489a;
import com.smartdigimkt.p1306c5.AbstractC17622c;
import com.smartdigimkt.p1306c5.C17620a;
import com.smartdigimkt.p1332g4.AbstractC17996b;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1355k3.C18147b;
import com.smartdigimkt.p1424v4.C19120m;
import com.smartdigimkt.p1430w4.C19185e;
import com.smartdigimkt.p1430w4.C19186f;
import com.smartdigimkt.p1436x4.AbstractC19205a;
import com.smartdigimkt.p1442y4.AbstractC19237b0;
import com.smartdigimkt.p1446z2.AbstractC19302b;
import com.smartdigimkt.sdk.api.SDMAdRequest;
import com.smartdigimkt.sdk.core.bridge.entity.LoadInfoEntity;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.e5.i */
/* JADX INFO: loaded from: classes6.dex */
public final class C17807i extends AbstractC17622c {
    /* JADX WARN: Removed duplicated region for block: B:12:0x0029  */
    @Override // com.smartdigimkt.p1306c5.AbstractC17622c
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean mo76590b(C17620a c17620a) {
        LoadInfoEntity loadInfoEntity;
        SDMAdRequest sDMAdRequest = c17620a.f65321b;
        C19186f c19186f = null;
        c19186f = null;
        c19186f = null;
        c19186f = null;
        c19186f = null;
        c19186f = null;
        c19186f = null;
        Map<String, Object> extraMap = sDMAdRequest != null ? sDMAdRequest.getExtraMap() : null;
        if (extraMap == null || extraMap.isEmpty()) {
            loadInfoEntity = null;
        } else {
            Object obj = extraMap.get(C4489a.a.f10528c);
            if (obj instanceof Bundle) {
                loadInfoEntity = (LoadInfoEntity) AbstractC19302b.m78403a((Bundle) obj, LoadInfoEntity.class);
            }
        }
        if (loadInfoEntity == null) {
            return true;
        }
        if (!loadInfoEntity.isValid()) {
            c17620a.m76588a(AbstractC17996b.m77003a("10009", "It's request from mediation sdk, the loadInfoEntity is not valid, fail message:" + loadInfoEntity.getValidCheckMessage() + "."));
            return false;
        }
        C18016a c18016aConvertToBaseAdRequestInfo = loadInfoEntity.getRequestInfoEntity() != null ? loadInfoEntity.getRequestInfoEntity().convertToBaseAdRequestInfo() : null;
        if (c18016aConvertToBaseAdRequestInfo == null) {
            c17620a.m76588a(AbstractC17996b.m77003a("10009", "It's request from mediation sdk, the baseAdRequestInfo is not valid."));
            return false;
        }
        C18147b c18147bConverToBiddingResult = loadInfoEntity.getBiddingResultInfoEntity() != null ? loadInfoEntity.getBiddingResultInfoEntity().converToBiddingResult() : null;
        if (c18147bConverToBiddingResult == null) {
            c17620a.m76588a(AbstractC17996b.m77003a("10009", "It's request from mediation sdk, the biddingResult is not valid."));
            return false;
        }
        C19185e c19185eM78071a = C19120m.m78070a().m78071a(c17620a.f65324e);
        if (c19185eM78071a == null || c19185eM78071a.m78145b()) {
            Object obj2 = extraMap.get(C4489a.a.f10529d);
            if (obj2 instanceof JSONObject) {
                c19185eM78071a = C19185e.m78144b(c17620a.f65324e, (JSONObject) obj2);
            }
        }
        if (c19185eM78071a == null) {
            c17620a.m76588a(AbstractC17996b.m77003a("10009", "It's request from mediation sdk, the placeStrategy is not valid."));
            return false;
        }
        C19120m.m78070a().m78073a(c17620a.f65324e, c19185eM78071a, null);
        int i = c18016aConvertToBaseAdRequestInfo.f66597j;
        if (i == 35) {
            String str = c18016aConvertToBaseAdRequestInfo.f66592e;
            if (!TextUtils.isEmpty(str)) {
                List list = c19185eM78071a.f70705H;
                if (!list.isEmpty()) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= list.size()) {
                            break;
                        }
                        if (TextUtils.equals(str, ((C19186f) list.get(i2)).f70741k)) {
                            c19186f = (C19186f) list.get(i2);
                            break;
                        }
                        i2++;
                    }
                }
            }
        } else if (i != 67) {
            ArrayList arrayListM78167a = AbstractC19205a.m78167a(c19185eM78071a, c19185eM78071a.f70718q, 3, 4);
            if (!arrayListM78167a.isEmpty()) {
                c19186f = (C19186f) arrayListM78167a.get(0);
            }
        } else {
            String str2 = c18016aConvertToBaseAdRequestInfo.f66592e;
            if (!TextUtils.isEmpty(str2)) {
                ArrayList arrayListM78167a2 = AbstractC19205a.m78167a(c19185eM78071a, c19185eM78071a.f70719r, 7, 8);
                if (!arrayListM78167a2.isEmpty()) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= arrayListM78167a2.size()) {
                            break;
                        }
                        if (TextUtils.equals(str2, ((C19186f) arrayListM78167a2.get(i3)).f70741k)) {
                            c19186f = (C19186f) arrayListM78167a2.get(i3);
                            break;
                        }
                        i3++;
                    }
                }
            }
        }
        if (c19186f == null) {
            c17620a.m76588a(AbstractC17996b.m77003a("10009", "It's request from mediation sdk, the unitGroupInfo is not valid."));
            return false;
        }
        c19186f.f70731a = c18147bConverToBiddingResult;
        c19186f.m78146a(c18147bConverToBiddingResult, c18147bConverToBiddingResult.f67433a ? 1 : 0);
        c17620a.f65330k = true;
        c17620a.f65326g = c18016aConvertToBaseAdRequestInfo.f66593f;
        c17620a.f65331l = c19185eM78071a;
        c17620a.f65332m = c19186f;
        c17620a.f65333n = c18016aConvertToBaseAdRequestInfo;
        c17620a.f65335p = c18147bConverToBiddingResult;
        c17620a.f65338s = AbstractC19237b0.m78243a(c17620a);
        return true;
    }
}
