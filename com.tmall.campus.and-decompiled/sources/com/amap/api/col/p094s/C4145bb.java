package com.amap.api.col.p094s;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import com.amap.api.col.p094s.C4171ca;
import com.amap.api.col.p094s.HandlerC4260u;
import com.amap.api.services.busline.BusLineQuery;
import com.amap.api.services.busline.BusLineResult;
import com.amap.api.services.busline.BusLineSearch;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.interfaces.IBusLineSearch;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.amap.api.col.s.bb */
/* JADX INFO: compiled from: BusLineSearchCore.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4145bb implements IBusLineSearch {

    /* JADX INFO: renamed from: a */
    public Context f8157a;

    /* JADX INFO: renamed from: b */
    public BusLineSearch.OnBusLineSearchListener f8158b;

    /* JADX INFO: renamed from: c */
    public BusLineQuery f8159c;

    /* JADX INFO: renamed from: d */
    public BusLineQuery f8160d;

    /* JADX INFO: renamed from: e */
    public int f8161e;

    /* JADX INFO: renamed from: f */
    public ArrayList<BusLineResult> f8162f = new ArrayList<>();

    /* JADX INFO: renamed from: g */
    public Handler f8163g;

    public C4145bb(Context context, BusLineQuery busLineQuery) throws AMapException {
        this.f8163g = null;
        C4172cb c4172cbM6099a = C4171ca.m6099a(context, C4248i.m6603a(false));
        if (c4172cbM6099a.f8524a != C4171ca.c.SuccessCode) {
            String str = c4172cbM6099a.f8525b;
            throw new AMapException(str, 1, str, c4172cbM6099a.f8524a.m6124a());
        }
        this.f8157a = context.getApplicationContext();
        this.f8159c = busLineQuery;
        if (busLineQuery != null) {
            this.f8160d = busLineQuery.m86952clone();
        }
        this.f8163g = HandlerC4260u.m6747a();
    }

    @Override // com.amap.api.services.interfaces.IBusLineSearch
    public final BusLineResult searchBusLine() throws AMapException {
        try {
            C4258s.m6737a(this.f8157a);
            if (this.f8160d == null || !m5818a()) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            if (!this.f8159c.weakEquals(this.f8160d)) {
                this.f8160d = this.f8159c.m86952clone();
                this.f8161e = 0;
                ArrayList<BusLineResult> arrayList = this.f8162f;
                if (arrayList != null) {
                    arrayList.clear();
                }
            }
            if (this.f8161e == 0) {
                BusLineResult busLineResult = (BusLineResult) new C4223e(this.f8157a, this.f8159c.m86952clone()).m5702b();
                m5817a(busLineResult);
                return busLineResult;
            }
            BusLineResult busLineResultM5820b = m5820b(this.f8159c.getPageNumber());
            if (busLineResultM5820b != null) {
                return busLineResultM5820b;
            }
            BusLineResult busLineResult2 = (BusLineResult) new C4223e(this.f8157a, this.f8159c).m5702b();
            this.f8162f.set(this.f8159c.getPageNumber(), busLineResult2);
            return busLineResult2;
        } catch (AMapException e) {
            C4249j.m6618a(e, "BusLineSearch", "searchBusLine");
            throw new AMapException(e.getErrorMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m5817a(BusLineResult busLineResult) {
        int i;
        this.f8162f = new ArrayList<>();
        int i2 = 0;
        while (true) {
            i = this.f8161e;
            if (i2 >= i) {
                break;
            }
            this.f8162f.add(null);
            i2++;
        }
        if (i < 0 || !m5819a(this.f8159c.getPageNumber())) {
            return;
        }
        this.f8162f.set(this.f8159c.getPageNumber(), busLineResult);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m5819a(int i) {
        return i < this.f8161e && i >= 0;
    }

    /* JADX INFO: renamed from: b */
    public final BusLineResult m5820b(int i) {
        if (!m5819a(i)) {
            throw new IllegalArgumentException("page out of range");
        }
        return this.f8162f.get(i);
    }

    @Override // com.amap.api.services.interfaces.IBusLineSearch
    public final void setOnBusLineSearchListener(BusLineSearch.OnBusLineSearchListener onBusLineSearchListener) {
        this.f8158b = onBusLineSearchListener;
    }

    @Override // com.amap.api.services.interfaces.IBusLineSearch
    public final void searchBusLineAsyn() {
        try {
            C4136at.m5798a().m5800a(new Runnable() { // from class: com.amap.api.col.s.bb.1
                @Override // java.lang.Runnable
                public final void run() {
                    Message messageObtainMessage = HandlerC4260u.m6747a().obtainMessage();
                    try {
                        try {
                            messageObtainMessage.arg1 = 3;
                            messageObtainMessage.what = 1000;
                            HandlerC4260u.a aVar = new HandlerC4260u.a();
                            messageObtainMessage.obj = aVar;
                            aVar.f8995b = C4145bb.this.f8158b;
                            aVar.f8994a = C4145bb.this.searchBusLine();
                        } catch (AMapException e) {
                            messageObtainMessage.what = e.getErrorCode();
                        }
                    } finally {
                        C4145bb.this.f8163g.sendMessage(messageObtainMessage);
                    }
                }
            });
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.services.interfaces.IBusLineSearch
    public final void setQuery(BusLineQuery busLineQuery) {
        if (this.f8159c.weakEquals(busLineQuery)) {
            return;
        }
        this.f8159c = busLineQuery;
        this.f8160d = busLineQuery.m86952clone();
    }

    @Override // com.amap.api.services.interfaces.IBusLineSearch
    public final BusLineQuery getQuery() {
        return this.f8159c;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m5818a() {
        BusLineQuery busLineQuery = this.f8159c;
        return (busLineQuery == null || C4249j.m6619a(busLineQuery.getQueryString())) ? false : true;
    }
}
