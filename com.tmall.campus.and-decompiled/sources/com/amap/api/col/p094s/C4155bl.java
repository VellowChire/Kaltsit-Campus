package com.amap.api.col.p094s;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.amap.api.col.p094s.C4171ca;
import com.amap.api.col.p094s.HandlerC4260u;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.interfaces.IRoutePOISearch;
import com.amap.api.services.routepoisearch.RoutePOISearch;
import com.amap.api.services.routepoisearch.RoutePOISearchQuery;
import com.amap.api.services.routepoisearch.RoutePOISearchResult;

/* JADX INFO: renamed from: com.amap.api.col.s.bl */
/* JADX INFO: compiled from: RoutePOISearchCore.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4155bl implements IRoutePOISearch {

    /* JADX INFO: renamed from: a */
    public RoutePOISearchQuery f8254a;

    /* JADX INFO: renamed from: b */
    public Context f8255b;

    /* JADX INFO: renamed from: c */
    public RoutePOISearch.OnRoutePOISearchListener f8256c;

    /* JADX INFO: renamed from: d */
    public Handler f8257d;

    public C4155bl(Context context, RoutePOISearchQuery routePOISearchQuery) throws AMapException {
        this.f8257d = null;
        C4172cb c4172cbM6099a = C4171ca.m6099a(context, C4248i.m6603a(false));
        if (c4172cbM6099a.f8524a != C4171ca.c.SuccessCode) {
            String str = c4172cbM6099a.f8525b;
            throw new AMapException(str, 1, str, c4172cbM6099a.f8524a.m6124a());
        }
        this.f8255b = context;
        this.f8254a = routePOISearchQuery;
        this.f8257d = HandlerC4260u.m6747a();
    }

    @Override // com.amap.api.services.interfaces.IRoutePOISearch
    public final void setRoutePOISearchListener(RoutePOISearch.OnRoutePOISearchListener onRoutePOISearchListener) {
        this.f8256c = onRoutePOISearchListener;
    }

    @Override // com.amap.api.services.interfaces.IRoutePOISearch
    public final void searchRoutePOIAsyn() {
        C4136at.m5798a().m5800a(new Runnable() { // from class: com.amap.api.col.s.bl.1
            @Override // java.lang.Runnable
            public final void run() {
                HandlerC4260u.l lVar;
                Message messageObtainMessage = C4155bl.this.f8257d.obtainMessage();
                messageObtainMessage.arg1 = 14;
                Bundle bundle = new Bundle();
                RoutePOISearchResult routePOISearchResultSearchRoutePOI = null;
                try {
                    try {
                        routePOISearchResultSearchRoutePOI = C4155bl.this.searchRoutePOI();
                        bundle.putInt("errorCode", 1000);
                        lVar = new HandlerC4260u.l();
                    } catch (AMapException e) {
                        bundle.putInt("errorCode", e.getErrorCode());
                        lVar = new HandlerC4260u.l();
                    }
                    lVar.f9017b = C4155bl.this.f8256c;
                    lVar.f9016a = routePOISearchResultSearchRoutePOI;
                    messageObtainMessage.obj = lVar;
                    messageObtainMessage.setData(bundle);
                    C4155bl.this.f8257d.sendMessage(messageObtainMessage);
                } catch (Throwable th) {
                    HandlerC4260u.l lVar2 = new HandlerC4260u.l();
                    lVar2.f9017b = C4155bl.this.f8256c;
                    lVar2.f9016a = routePOISearchResultSearchRoutePOI;
                    messageObtainMessage.obj = lVar2;
                    messageObtainMessage.setData(bundle);
                    C4155bl.this.f8257d.sendMessage(messageObtainMessage);
                    throw th;
                }
            }
        });
    }

    @Override // com.amap.api.services.interfaces.IRoutePOISearch
    public final void setQuery(RoutePOISearchQuery routePOISearchQuery) {
        this.f8254a = routePOISearchQuery;
    }

    @Override // com.amap.api.services.interfaces.IRoutePOISearch
    public final RoutePOISearchQuery getQuery() {
        return this.f8254a;
    }

    @Override // com.amap.api.services.interfaces.IRoutePOISearch
    public final RoutePOISearchResult searchRoutePOI() throws AMapException {
        try {
            C4258s.m6737a(this.f8255b);
            if (!m5884a()) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            return new C4132ap(this.f8255b, this.f8254a.m86974clone()).m5702b();
        } catch (AMapException e) {
            C4249j.m6618a(e, "RoutePOISearchCore", "searchRoutePOI");
            throw e;
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m5884a() {
        RoutePOISearchQuery routePOISearchQuery = this.f8254a;
        if (routePOISearchQuery == null || routePOISearchQuery.getSearchType() == null) {
            return false;
        }
        return (this.f8254a.getFrom() == null && this.f8254a.getTo() == null && this.f8254a.getPolylines() == null) ? false : true;
    }
}
