package com.amap.api.col.p094s;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import com.amap.api.col.p094s.C4171ca;
import com.amap.api.col.p094s.HandlerC4260u;
import com.amap.api.services.busline.BusStationQuery;
import com.amap.api.services.busline.BusStationResult;
import com.amap.api.services.busline.BusStationSearch;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.interfaces.IBusStationSearch;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.amap.api.col.s.bc */
/* JADX INFO: compiled from: BusStationSearchCore.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4146bc implements IBusStationSearch {

    /* JADX INFO: renamed from: a */
    public Context f8165a;

    /* JADX INFO: renamed from: b */
    public BusStationSearch.OnBusStationSearchListener f8166b;

    /* JADX INFO: renamed from: c */
    public BusStationQuery f8167c;

    /* JADX INFO: renamed from: d */
    public BusStationQuery f8168d;

    /* JADX INFO: renamed from: e */
    public ArrayList<BusStationResult> f8169e = new ArrayList<>();

    /* JADX INFO: renamed from: f */
    public int f8170f;

    /* JADX INFO: renamed from: g */
    public Handler f8171g;

    public C4146bc(Context context, BusStationQuery busStationQuery) throws AMapException {
        C4172cb c4172cbM6099a = C4171ca.m6099a(context, C4248i.m6603a(false));
        if (c4172cbM6099a.f8524a != C4171ca.c.SuccessCode) {
            String str = c4172cbM6099a.f8525b;
            throw new AMapException(str, 1, str, c4172cbM6099a.f8524a.m6124a());
        }
        this.f8165a = context.getApplicationContext();
        this.f8167c = busStationQuery;
        this.f8171g = HandlerC4260u.m6747a();
    }

    @Override // com.amap.api.services.interfaces.IBusStationSearch
    public final BusStationResult searchBusStation() throws AMapException {
        try {
            C4258s.m6737a(this.f8165a);
            if (!m5824a()) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            if (!this.f8167c.weakEquals(this.f8168d)) {
                this.f8168d = this.f8167c.m86953clone();
                this.f8170f = 0;
                ArrayList<BusStationResult> arrayList = this.f8169e;
                if (arrayList != null) {
                    arrayList.clear();
                }
            }
            if (this.f8170f == 0) {
                BusStationResult busStationResult = (BusStationResult) new C4223e(this.f8165a, this.f8167c).m5702b();
                this.f8170f = busStationResult.getPageCount();
                m5823a(busStationResult);
                return busStationResult;
            }
            BusStationResult busStationResultM5826b = m5826b(this.f8167c.getPageNumber());
            if (busStationResultM5826b != null) {
                return busStationResultM5826b;
            }
            BusStationResult busStationResult2 = (BusStationResult) new C4223e(this.f8165a, this.f8167c).m5702b();
            this.f8169e.set(this.f8167c.getPageNumber(), busStationResult2);
            return busStationResult2;
        } catch (AMapException e) {
            C4249j.m6618a(e, "BusStationSearch", "searchBusStation");
            throw new AMapException(e.getErrorMessage());
        } catch (Throwable th) {
            C4249j.m6618a(th, "BusStationSearch", "searchBusStation");
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m5823a(BusStationResult busStationResult) {
        int i;
        this.f8169e = new ArrayList<>();
        int i2 = 0;
        while (true) {
            i = this.f8170f;
            if (i2 > i) {
                break;
            }
            this.f8169e.add(null);
            i2++;
        }
        if (i > 0) {
            this.f8169e.set(this.f8167c.getPageNumber(), busStationResult);
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m5825a(int i) {
        return i <= this.f8170f && i >= 0;
    }

    /* JADX INFO: renamed from: b */
    public final BusStationResult m5826b(int i) {
        if (!m5825a(i)) {
            throw new IllegalArgumentException("page out of range");
        }
        return this.f8169e.get(i);
    }

    @Override // com.amap.api.services.interfaces.IBusStationSearch
    public final void setOnBusStationSearchListener(BusStationSearch.OnBusStationSearchListener onBusStationSearchListener) {
        this.f8166b = onBusStationSearchListener;
    }

    @Override // com.amap.api.services.interfaces.IBusStationSearch
    public final void searchBusStationAsyn() {
        try {
            C4136at.m5798a().m5800a(new Runnable() { // from class: com.amap.api.col.s.bc.1
                @Override // java.lang.Runnable
                public final void run() {
                    Message messageObtainMessage = HandlerC4260u.m6747a().obtainMessage();
                    try {
                        try {
                            messageObtainMessage.arg1 = 7;
                            HandlerC4260u.b bVar = new HandlerC4260u.b();
                            bVar.f8997b = C4146bc.this.f8166b;
                            messageObtainMessage.obj = bVar;
                            BusStationResult busStationResultSearchBusStation = C4146bc.this.searchBusStation();
                            messageObtainMessage.what = 1000;
                            bVar.f8996a = busStationResultSearchBusStation;
                        } catch (AMapException e) {
                            messageObtainMessage.what = e.getErrorCode();
                        }
                    } finally {
                        C4146bc.this.f8171g.sendMessage(messageObtainMessage);
                    }
                }
            });
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.services.interfaces.IBusStationSearch
    public final void setQuery(BusStationQuery busStationQuery) {
        if (busStationQuery.weakEquals(this.f8167c)) {
            return;
        }
        this.f8167c = busStationQuery;
    }

    @Override // com.amap.api.services.interfaces.IBusStationSearch
    public final BusStationQuery getQuery() {
        return this.f8167c;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m5824a() {
        BusStationQuery busStationQuery = this.f8167c;
        return (busStationQuery == null || C4249j.m6619a(busStationQuery.getQueryString())) ? false : true;
    }
}
