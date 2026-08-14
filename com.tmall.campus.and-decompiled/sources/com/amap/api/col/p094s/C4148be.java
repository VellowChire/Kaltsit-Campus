package com.amap.api.col.p094s;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.amap.api.col.p094s.C4171ca;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.interfaces.IDistanceSearch;
import com.amap.api.services.route.DistanceResult;
import com.amap.api.services.route.DistanceSearch;

/* JADX INFO: renamed from: com.amap.api.col.s.be */
/* JADX INFO: compiled from: DistanceSearchCore.java */
/* JADX INFO: loaded from: classes2.dex */
public class C4148be implements IDistanceSearch {

    /* JADX INFO: renamed from: a */
    public static final String f8184a = "be";

    /* JADX INFO: renamed from: b */
    public Context f8185b;

    /* JADX INFO: renamed from: c */
    public Handler f8186c;

    /* JADX INFO: renamed from: d */
    public DistanceSearch.OnDistanceSearchListener f8187d;

    public C4148be(Context context) throws AMapException {
        C4172cb c4172cbM6099a = C4171ca.m6099a(context, C4248i.m6603a(false));
        if (c4172cbM6099a.f8524a != C4171ca.c.SuccessCode) {
            String str = c4172cbM6099a.f8525b;
            throw new AMapException(str, 1, str, c4172cbM6099a.f8524a.m6124a());
        }
        this.f8185b = context.getApplicationContext();
        this.f8186c = HandlerC4260u.m6747a();
    }

    @Override // com.amap.api.services.interfaces.IDistanceSearch
    public DistanceResult calculateRouteDistance(DistanceSearch.DistanceQuery distanceQuery) throws AMapException {
        try {
            C4258s.m6737a(this.f8185b);
            if (distanceQuery == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            if (m5838a(distanceQuery)) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            DistanceSearch.DistanceQuery distanceQueryClone = distanceQuery.m86961clone();
            DistanceResult distanceResultM5702b = new C4250k(this.f8185b, distanceQueryClone).m5702b();
            if (distanceResultM5702b != null) {
                distanceResultM5702b.setDistanceQuery(distanceQueryClone);
            }
            return distanceResultM5702b;
        } catch (AMapException e) {
            C4249j.m6618a(e, f8184a, "calculateWalkRoute");
            throw e;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m5838a(DistanceSearch.DistanceQuery distanceQuery) {
        return distanceQuery.getDestination() == null || distanceQuery.getOrigins() == null || distanceQuery.getOrigins().size() <= 0;
    }

    @Override // com.amap.api.services.interfaces.IDistanceSearch
    public void calculateRouteDistanceAsyn(final DistanceSearch.DistanceQuery distanceQuery) {
        C4136at.m5798a().m5800a(new Runnable() { // from class: com.amap.api.col.s.be.1
            @Override // java.lang.Runnable
            public final void run() {
                Message messageObtainMessage = HandlerC4260u.m6747a().obtainMessage();
                messageObtainMessage.what = 400;
                messageObtainMessage.arg1 = 16;
                Bundle bundle = new Bundle();
                DistanceResult distanceResultCalculateRouteDistance = null;
                try {
                    try {
                        distanceResultCalculateRouteDistance = C4148be.this.calculateRouteDistance(distanceQuery);
                        bundle.putInt("errorCode", 1000);
                    } catch (AMapException e) {
                        bundle.putInt("errorCode", e.getErrorCode());
                    }
                } finally {
                    messageObtainMessage.obj = C4148be.this.f8187d;
                    bundle.putParcelable("result", distanceResultCalculateRouteDistance);
                    messageObtainMessage.setData(bundle);
                    C4148be.this.f8186c.sendMessage(messageObtainMessage);
                }
            }
        });
    }

    @Override // com.amap.api.services.interfaces.IDistanceSearch
    public void setDistanceSearchListener(DistanceSearch.OnDistanceSearchListener onDistanceSearchListener) {
        this.f8187d = onDistanceSearchListener;
    }
}
