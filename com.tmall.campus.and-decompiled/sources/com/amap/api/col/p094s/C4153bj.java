package com.amap.api.col.p094s;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.amap.api.col.p094s.C4171ca;
import com.amap.api.col.p094s.HandlerC4260u;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.core.PoiItem;
import com.amap.api.services.interfaces.IPoiSearch;
import com.amap.api.services.poisearch.PoiResult;
import com.amap.api.services.poisearch.PoiSearch;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.amap.api.col.s.bj */
/* JADX INFO: compiled from: PoiSearchCore.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4153bj implements IPoiSearch {

    /* JADX INFO: renamed from: i */
    public static HashMap<Integer, PoiResult> f8228i;

    /* JADX INFO: renamed from: a */
    public PoiSearch.SearchBound f8229a;

    /* JADX INFO: renamed from: b */
    public PoiSearch.Query f8230b;

    /* JADX INFO: renamed from: c */
    public Context f8231c;

    /* JADX INFO: renamed from: d */
    public PoiSearch.OnPoiSearchListener f8232d;

    /* JADX INFO: renamed from: e */
    public String f8233e = "zh-CN";

    /* JADX INFO: renamed from: f */
    public PoiSearch.Query f8234f;

    /* JADX INFO: renamed from: g */
    public PoiSearch.SearchBound f8235g;

    /* JADX INFO: renamed from: h */
    public int f8236h;

    /* JADX INFO: renamed from: j */
    public Handler f8237j;

    public C4153bj(Context context, PoiSearch.Query query) throws AMapException {
        this.f8237j = null;
        C4172cb c4172cbM6099a = C4171ca.m6099a(context, C4248i.m6603a(false));
        if (c4172cbM6099a.f8524a != C4171ca.c.SuccessCode) {
            String str = c4172cbM6099a.f8525b;
            throw new AMapException(str, 1, str, c4172cbM6099a.f8524a.m6124a());
        }
        this.f8231c = context.getApplicationContext();
        setQuery(query);
        this.f8237j = HandlerC4260u.m6747a();
    }

    @Override // com.amap.api.services.interfaces.IPoiSearch
    public final void setOnPoiSearchListener(PoiSearch.OnPoiSearchListener onPoiSearchListener) {
        this.f8232d = onPoiSearchListener;
    }

    @Override // com.amap.api.services.interfaces.IPoiSearch
    public final void setLanguage(String str) {
        if ("en".equals(str)) {
            this.f8233e = "en";
        } else {
            this.f8233e = "zh-CN";
        }
    }

    @Override // com.amap.api.services.interfaces.IPoiSearch
    public final String getLanguage() {
        return this.f8233e;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m5870a() {
        PoiSearch.Query query = this.f8230b;
        if (query == null) {
            return false;
        }
        return (C4249j.m6619a(query.getQueryString()) && C4249j.m6619a(this.f8230b.getCategory())) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m5871b() {
        PoiSearch.SearchBound bound = getBound();
        return bound != null && bound.getShape().equals("Bound");
    }

    /* JADX INFO: renamed from: c */
    public final boolean m5873c() {
        PoiSearch.SearchBound bound = getBound();
        if (bound == null) {
            return true;
        }
        if (bound.getShape().equals("Bound")) {
            return bound.getCenter() != null;
        }
        if (bound.getShape().equals("Polygon")) {
            List<LatLonPoint> polyGonList = bound.getPolyGonList();
            if (polyGonList == null || polyGonList.size() == 0) {
                return false;
            }
            for (int i = 0; i < polyGonList.size(); i++) {
                if (polyGonList.get(i) == null) {
                    return false;
                }
            }
            return true;
        }
        if (!bound.getShape().equals("Rectangle")) {
            return true;
        }
        LatLonPoint lowerLeft = bound.getLowerLeft();
        LatLonPoint upperRight = bound.getUpperRight();
        return lowerLeft != null && upperRight != null && lowerLeft.getLatitude() < upperRight.getLatitude() && lowerLeft.getLongitude() < upperRight.getLongitude();
    }

    @Override // com.amap.api.services.interfaces.IPoiSearch
    public final PoiResult searchPOI() throws AMapException {
        try {
            C4258s.m6737a(this.f8231c);
            if (!m5871b() && !m5870a()) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            if (!m5873c()) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            PoiSearch.Query query = this.f8230b;
            if (query == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            if ((!query.queryEquals(this.f8234f) && this.f8229a == null) || (!this.f8230b.queryEquals(this.f8234f) && !this.f8229a.equals(this.f8235g))) {
                this.f8236h = 0;
                this.f8234f = this.f8230b.m86957clone();
                PoiSearch.SearchBound searchBound = this.f8229a;
                if (searchBound != null) {
                    this.f8235g = searchBound.m86958clone();
                }
                HashMap<Integer, PoiResult> map = f8228i;
                if (map != null) {
                    map.clear();
                }
            }
            PoiSearch.SearchBound searchBound2 = this.f8229a;
            PoiSearch.SearchBound searchBoundClone = searchBound2 != null ? searchBound2.m86958clone() : null;
            C4128al.m5753a().m5759a(this.f8230b.getQueryString());
            this.f8230b.setPageNum(C4128al.m5753a().m5780k(this.f8230b.getPageNum()));
            this.f8230b.setPageSize(C4128al.m5753a().m5781l(this.f8230b.getPageSize()));
            if (this.f8236h == 0) {
                PoiResult poiResultM5702b = new C4118ab(this.f8231c, new C4122af(this.f8230b.m86957clone(), searchBoundClone)).m5702b();
                m5869a(poiResultM5702b);
                return poiResultM5702b;
            }
            PoiResult poiResultM5868a = m5868a(this.f8230b.getPageNum());
            if (poiResultM5868a != null) {
                return poiResultM5868a;
            }
            PoiResult poiResultM5702b2 = new C4118ab(this.f8231c, new C4122af(this.f8230b.m86957clone(), searchBoundClone)).m5702b();
            f8228i.put(Integer.valueOf(this.f8230b.getPageNum()), poiResultM5702b2);
            return poiResultM5702b2;
        } catch (AMapException e) {
            C4249j.m6618a(e, "PoiSearch", "searchPOI");
            throw new AMapException(e.getErrorMessage());
        }
    }

    @Override // com.amap.api.services.interfaces.IPoiSearch
    public final void searchPOIAsyn() {
        try {
            C4136at.m5798a().m5800a(new Runnable() { // from class: com.amap.api.col.s.bj.1
                @Override // java.lang.Runnable
                public final void run() {
                    HandlerC4260u.i iVar;
                    Message messageObtainMessage = C4153bj.this.f8237j.obtainMessage();
                    messageObtainMessage.arg1 = 6;
                    messageObtainMessage.what = 600;
                    Bundle bundle = new Bundle();
                    PoiResult poiResultSearchPOI = null;
                    try {
                        try {
                            poiResultSearchPOI = C4153bj.this.searchPOI();
                            bundle.putInt("errorCode", 1000);
                            iVar = new HandlerC4260u.i();
                        } catch (AMapException e) {
                            bundle.putInt("errorCode", e.getErrorCode());
                            iVar = new HandlerC4260u.i();
                        }
                        iVar.f9011b = C4153bj.this.f8232d;
                        iVar.f9010a = poiResultSearchPOI;
                        messageObtainMessage.obj = iVar;
                        messageObtainMessage.setData(bundle);
                        C4153bj.this.f8237j.sendMessage(messageObtainMessage);
                    } catch (Throwable th) {
                        HandlerC4260u.i iVar2 = new HandlerC4260u.i();
                        iVar2.f9011b = C4153bj.this.f8232d;
                        iVar2.f9010a = poiResultSearchPOI;
                        messageObtainMessage.obj = iVar2;
                        messageObtainMessage.setData(bundle);
                        C4153bj.this.f8237j.sendMessage(messageObtainMessage);
                        throw th;
                    }
                }
            });
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.services.interfaces.IPoiSearch
    public final PoiItem searchPOIId(String str) throws AMapException {
        C4258s.m6737a(this.f8231c);
        PoiSearch.Query query = this.f8230b;
        return new C4265z(this.f8231c, str, query != null ? query.m86957clone() : null).m5702b();
    }

    @Override // com.amap.api.services.interfaces.IPoiSearch
    public final void searchPOIIdAsyn(final String str) {
        C4136at.m5798a().m5800a(new Runnable() { // from class: com.amap.api.col.s.bj.2
            @Override // java.lang.Runnable
            public final void run() {
                HandlerC4260u.g gVar;
                Message messageObtainMessage = HandlerC4260u.m6747a().obtainMessage();
                messageObtainMessage.arg1 = 6;
                messageObtainMessage.what = 602;
                Bundle bundle = new Bundle();
                PoiItem poiItemSearchPOIId = null;
                try {
                    try {
                        poiItemSearchPOIId = C4153bj.this.searchPOIId(str);
                        bundle.putInt("errorCode", 1000);
                        gVar = new HandlerC4260u.g();
                    } catch (AMapException e) {
                        C4249j.m6618a(e, "PoiSearch", "searchPOIIdAsyn");
                        bundle.putInt("errorCode", e.getErrorCode());
                        gVar = new HandlerC4260u.g();
                    }
                    gVar.f9007b = C4153bj.this.f8232d;
                    gVar.f9006a = poiItemSearchPOIId;
                    messageObtainMessage.obj = gVar;
                    messageObtainMessage.setData(bundle);
                    C4153bj.this.f8237j.sendMessage(messageObtainMessage);
                } catch (Throwable th) {
                    HandlerC4260u.g gVar2 = new HandlerC4260u.g();
                    gVar2.f9007b = C4153bj.this.f8232d;
                    gVar2.f9006a = poiItemSearchPOIId;
                    messageObtainMessage.obj = gVar2;
                    messageObtainMessage.setData(bundle);
                    C4153bj.this.f8237j.sendMessage(messageObtainMessage);
                    throw th;
                }
            }
        });
    }

    @Override // com.amap.api.services.interfaces.IPoiSearch
    public final void setQuery(PoiSearch.Query query) {
        this.f8230b = query;
    }

    @Override // com.amap.api.services.interfaces.IPoiSearch
    public final void setBound(PoiSearch.SearchBound searchBound) {
        this.f8229a = searchBound;
    }

    @Override // com.amap.api.services.interfaces.IPoiSearch
    public final PoiSearch.Query getQuery() {
        return this.f8230b;
    }

    @Override // com.amap.api.services.interfaces.IPoiSearch
    public final PoiSearch.SearchBound getBound() {
        return this.f8229a;
    }

    /* JADX INFO: renamed from: a */
    public final void m5869a(PoiResult poiResult) {
        int i;
        f8228i = new HashMap<>();
        PoiSearch.Query query = this.f8230b;
        if (query == null || poiResult == null || (i = this.f8236h) <= 0 || i <= query.getPageNum()) {
            return;
        }
        f8228i.put(Integer.valueOf(this.f8230b.getPageNum()), poiResult);
    }

    /* JADX INFO: renamed from: a */
    public final PoiResult m5868a(int i) {
        if (!m5872b(i)) {
            throw new IllegalArgumentException("page out of range");
        }
        return f8228i.get(Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: b */
    public final boolean m5872b(int i) {
        return i <= this.f8236h && i >= 0;
    }
}
