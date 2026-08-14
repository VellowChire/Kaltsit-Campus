package com.smartdigimkt.p1320e5;

import com.anythink.core.api.ATAdConst;
import com.smartdigimkt.p1306c5.C17620a;
import com.smartdigimkt.p1313d5.C17724a;
import com.smartdigimkt.p1332g4.AbstractC17996b;
import com.smartdigimkt.p1338h4.InterfaceC18021b;
import com.smartdigimkt.p1368m4.C18248f;
import com.smartdigimkt.p1374n4.C18350e;
import com.smartdigimkt.p1424v4.C19112e;
import com.smartdigimkt.p1424v4.C19113f;
import com.smartdigimkt.p1430w4.C19185e;
import com.smartdigimkt.p1430w4.C19186f;
import com.smartdigimkt.sdk.api.ISDMAdManager;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.e5.e */
/* JADX INFO: loaded from: classes6.dex */
public final class C17803e implements ISDMAdManager.BidTokenCallBack {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17620a f65911a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ List f65912b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f65913c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C19185e f65914d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C19186f f65915e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C17806h f65916f;

    public C17803e(C17806h c17806h, C17620a c17620a, ArrayList arrayList, String str, C19185e c19185e, C19186f c19186f) {
        this.f65916f = c17806h;
        this.f65911a = c17620a;
        this.f65912b = arrayList;
        this.f65913c = str;
        this.f65914d = c19185e;
        this.f65915e = c19186f;
    }

    @Override // com.smartdigimkt.sdk.api.ISDMAdManager.BidTokenCallBack
    public final void onComplete(JSONObject jSONObject) {
        if (jSONObject == null) {
            this.f65911a.m76588a(AbstractC17996b.m77003a("10008", "bid token is empty"));
            C17806h c17806h = this.f65916f;
            C17620a c17620a = this.f65911a;
            c17806h.getClass();
            C17806h.m76789a("fail", c17620a);
            this.f65916f.m76589a(this.f65911a);
            return;
        }
        try {
            jSONObject.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.GET_OFFER, 2);
            C17620a c17620a2 = this.f65911a;
            long jCurrentTimeMillis = System.currentTimeMillis();
            C17724a c17724a = c17620a2.f65328i;
            if (c17724a != null) {
                c17724a.f65614e = jCurrentTimeMillis;
            }
            this.f65912b.add(jSONObject);
            String str = this.f65913c;
            C19185e c19185e = this.f65914d;
            C18350e c18350e = new C18350e(str, c19185e, this.f65912b);
            if (C19113f.f70400a == null) {
                synchronized (C19113f.class) {
                    try {
                        if (C19113f.f70400a == null) {
                            C19113f.f70400a = new C19113f();
                        }
                    } finally {
                    }
                }
            }
            C19113f c19113f = C19113f.f70400a;
            C17802d c17802d = new C17802d(this);
            c19113f.getClass();
            if (c19185e == null) {
                c17802d.m76787a(AbstractC17996b.m77003a("10008", "The placeStrategy is null."));
                return;
            }
            try {
                new C18248f(c18350e).mo76528a(0, (InterfaceC18021b) new C19112e(c19185e.f70706e, c17802d));
            } catch (Throwable th) {
                c17802d.m76787a(AbstractC17996b.m77003a("10008", "start bid request with an exception." + th));
            }
        } catch (Throwable unused) {
            this.f65911a.m76588a(AbstractC17996b.m77003a("10008", "bid token handle fail"));
            C17806h c17806h2 = this.f65916f;
            C17620a c17620a3 = this.f65911a;
            c17806h2.getClass();
            C17806h.m76789a("fail", c17620a3);
            this.f65916f.m76589a(this.f65911a);
        }
    }
}
