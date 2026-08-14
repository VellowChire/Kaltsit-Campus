package com.amap.api.col.p094s;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.amap.api.col.p094s.C4171ca;
import com.amap.api.col.p094s.HandlerC4260u;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.core.PoiItemV2;
import com.amap.api.services.interfaces.IPoiSearchV2;
import com.amap.api.services.poisearch.PoiResultV2;
import com.amap.api.services.poisearch.PoiSearchV2;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.amap.api.col.s.bk */
/* JADX INFO: compiled from: PoiSearchCoreV2.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4154bk implements IPoiSearchV2 {

    /* JADX INFO: renamed from: i */
    public static HashMap<Integer, PoiResultV2> f8241i;

    /* JADX INFO: renamed from: a */
    public PoiSearchV2.SearchBound f8242a;

    /* JADX INFO: renamed from: b */
    public PoiSearchV2.Query f8243b;

    /* JADX INFO: renamed from: c */
    public Context f8244c;

    /* JADX INFO: renamed from: d */
    public PoiSearchV2.OnPoiSearchListener f8245d;

    /* JADX INFO: renamed from: e */
    public String f8246e = "zh-CN";

    /* JADX INFO: renamed from: f */
    public PoiSearchV2.Query f8247f;

    /* JADX INFO: renamed from: g */
    public PoiSearchV2.SearchBound f8248g;

    /* JADX INFO: renamed from: h */
    public int f8249h;

    /* JADX INFO: renamed from: j */
    public Handler f8250j;

    public C4154bk(Context context, PoiSearchV2.Query query) throws AMapException {
        this.f8250j = null;
        C4172cb c4172cbM6099a = C4171ca.m6099a(context, C4248i.m6603a(false));
        if (c4172cbM6099a.f8524a != C4171ca.c.SuccessCode) {
            String str = c4172cbM6099a.f8525b;
            throw new AMapException(str, 1, str, c4172cbM6099a.f8524a.m6124a());
        }
        this.f8244c = context.getApplicationContext();
        setQuery(query);
        this.f8250j = HandlerC4260u.m6747a();
    }

    @Override // com.amap.api.services.interfaces.IPoiSearchV2
    public final void setOnPoiSearchListener(PoiSearchV2.OnPoiSearchListener onPoiSearchListener) {
        this.f8245d = onPoiSearchListener;
    }

    @Override // com.amap.api.services.interfaces.IPoiSearchV2
    public final void setLanguage(String str) {
        if ("en".equals(str)) {
            this.f8246e = "en";
        } else {
            this.f8246e = "zh-CN";
        }
    }

    @Override // com.amap.api.services.interfaces.IPoiSearchV2
    public final String getLanguage() {
        return this.f8246e;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m5878a() {
        PoiSearchV2.Query query = this.f8243b;
        if (query == null) {
            return false;
        }
        return (C4249j.m6619a(query.getQueryString()) && C4249j.m6619a(this.f8243b.getCategory())) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m5879b() {
        PoiSearchV2.SearchBound bound = getBound();
        return bound != null && bound.getShape().equals("Bound");
    }

    /* JADX INFO: renamed from: c */
    public final boolean m5881c() {
        PoiSearchV2.SearchBound bound = getBound();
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

    @Override // com.amap.api.services.interfaces.IPoiSearchV2
    public final PoiResultV2 searchPOI() throws AMapException {
        try {
            C4258s.m6737a(this.f8244c);
            if (!m5879b() && !m5878a()) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            if (!m5881c()) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            PoiSearchV2.Query query = this.f8243b;
            if (query == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            if ((!query.queryEquals(this.f8247f) && this.f8242a == null) || (!this.f8243b.queryEquals(this.f8247f) && !this.f8242a.equals(this.f8248g))) {
                this.f8249h = 0;
                this.f8247f = this.f8243b.m86959clone();
                PoiSearchV2.SearchBound searchBound = this.f8242a;
                if (searchBound != null) {
                    this.f8248g = searchBound.m86960clone();
                }
                HashMap<Integer, PoiResultV2> map = f8241i;
                if (map != null) {
                    map.clear();
                }
            }
            PoiSearchV2.SearchBound searchBound2 = this.f8242a;
            PoiSearchV2.SearchBound searchBoundClone = searchBound2 != null ? searchBound2.m86960clone() : null;
            C4128al.m5753a().m5759a(this.f8243b.getQueryString());
            this.f8243b.setPageNum(C4128al.m5753a().m5780k(this.f8243b.getPageNum()));
            this.f8243b.setPageSize(C4128al.m5753a().m5781l(this.f8243b.getPageSize()));
            if (this.f8249h == 0) {
                PoiResultV2 poiResultV2M5702b = new C4119ac(this.f8244c, new C4123ag(this.f8243b.m86959clone(), searchBoundClone)).m5702b();
                m5877a(poiResultV2M5702b);
                return poiResultV2M5702b;
            }
            PoiResultV2 poiResultV2M5876a = m5876a(this.f8243b.getPageNum());
            if (poiResultV2M5876a != null) {
                return poiResultV2M5876a;
            }
            PoiResultV2 poiResultV2M5702b2 = new C4119ac(this.f8244c, new C4123ag(this.f8243b.m86959clone(), searchBoundClone)).m5702b();
            f8241i.put(Integer.valueOf(this.f8243b.getPageNum()), poiResultV2M5702b2);
            return poiResultV2M5702b2;
        } catch (AMapException e) {
            C4249j.m6618a(e, "PoiSearch", "searchPOI");
            throw new AMapException(e.getErrorMessage());
        }
    }

    @Override // com.amap.api.services.interfaces.IPoiSearchV2
    public final void searchPOIAsyn() {
        try {
            C4136at.m5798a().m5800a(new Runnable() { // from class: com.amap.api.col.s.bk.1
                @Override // java.lang.Runnable
                public final void run() {
                    HandlerC4260u.j jVar;
                    Message messageObtainMessage = C4154bk.this.f8250j.obtainMessage();
                    messageObtainMessage.arg1 = 19;
                    messageObtainMessage.what = 603;
                    Bundle bundle = new Bundle();
                    PoiResultV2 poiResultV2SearchPOI = null;
                    try {
                        try {
                            poiResultV2SearchPOI = C4154bk.this.searchPOI();
                            bundle.putInt("errorCode", 1000);
                            jVar = new HandlerC4260u.j();
                        } catch (AMapException e) {
                            bundle.putInt("errorCode", e.getErrorCode());
                            jVar = new HandlerC4260u.j();
                        }
                        jVar.f9013b = C4154bk.this.f8245d;
                        jVar.f9012a = poiResultV2SearchPOI;
                        messageObtainMessage.obj = jVar;
                        messageObtainMessage.setData(bundle);
                        C4154bk.this.f8250j.sendMessage(messageObtainMessage);
                    } catch (Throwable th) {
                        HandlerC4260u.j jVar2 = new HandlerC4260u.j();
                        jVar2.f9013b = C4154bk.this.f8245d;
                        jVar2.f9012a = poiResultV2SearchPOI;
                        messageObtainMessage.obj = jVar2;
                        messageObtainMessage.setData(bundle);
                        C4154bk.this.f8250j.sendMessage(messageObtainMessage);
                        throw th;
                    }
                }
            });
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.services.interfaces.IPoiSearchV2
    public final PoiItemV2 searchPOIId(String str) throws AMapException {
        C4258s.m6737a(this.f8244c);
        PoiSearchV2.Query query = this.f8243b;
        return new C4117aa(this.f8244c, str, query != null ? query.m86959clone() : null).m5702b();
    }

    @Override // com.amap.api.services.interfaces.IPoiSearchV2
    public final void searchPOIIdAsyn(final String str) {
        C4136at.m5798a().m5800a(new Runnable() { // from class: com.amap.api.col.s.bk.2
            @Override // java.lang.Runnable
            public final void run() {
                HandlerC4260u.h hVar;
                Message messageObtainMessage = HandlerC4260u.m6747a().obtainMessage();
                messageObtainMessage.arg1 = 19;
                messageObtainMessage.what = 604;
                Bundle bundle = new Bundle();
                PoiItemV2 poiItemV2SearchPOIId = null;
                try {
                    try {
                        poiItemV2SearchPOIId = C4154bk.this.searchPOIId(str);
                        bundle.putInt("errorCode", 1000);
                        hVar = new HandlerC4260u.h();
                    } catch (AMapException e) {
                        C4249j.m6618a(e, "PoiSearch", "searchPOIIdAsyn");
                        bundle.putInt("errorCode", e.getErrorCode());
                        hVar = new HandlerC4260u.h();
                    }
                    hVar.f9009b = C4154bk.this.f8245d;
                    hVar.f9008a = poiItemV2SearchPOIId;
                    messageObtainMessage.obj = hVar;
                    messageObtainMessage.setData(bundle);
                    C4154bk.this.f8250j.sendMessage(messageObtainMessage);
                } catch (Throwable th) {
                    HandlerC4260u.h hVar2 = new HandlerC4260u.h();
                    hVar2.f9009b = C4154bk.this.f8245d;
                    hVar2.f9008a = poiItemV2SearchPOIId;
                    messageObtainMessage.obj = hVar2;
                    messageObtainMessage.setData(bundle);
                    C4154bk.this.f8250j.sendMessage(messageObtainMessage);
                    throw th;
                }
            }
        });
    }

    @Override // com.amap.api.services.interfaces.IPoiSearchV2
    public final void setQuery(PoiSearchV2.Query query) {
        this.f8243b = query;
    }

    @Override // com.amap.api.services.interfaces.IPoiSearchV2
    public final void setBound(PoiSearchV2.SearchBound searchBound) {
        this.f8242a = searchBound;
    }

    @Override // com.amap.api.services.interfaces.IPoiSearchV2
    public final PoiSearchV2.Query getQuery() {
        return this.f8243b;
    }

    @Override // com.amap.api.services.interfaces.IPoiSearchV2
    public final PoiSearchV2.SearchBound getBound() {
        return this.f8242a;
    }

    /* JADX INFO: renamed from: a */
    public final void m5877a(PoiResultV2 poiResultV2) {
        int i;
        f8241i = new HashMap<>();
        PoiSearchV2.Query query = this.f8243b;
        if (query == null || poiResultV2 == null || (i = this.f8249h) <= 0 || i <= query.getPageNum()) {
            return;
        }
        f8241i.put(Integer.valueOf(this.f8243b.getPageNum()), poiResultV2);
    }

    /* JADX INFO: renamed from: a */
    public final PoiResultV2 m5876a(int i) {
        if (!m5880b(i)) {
            throw new IllegalArgumentException("page out of range");
        }
        return f8241i.get(Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: b */
    public final boolean m5880b(int i) {
        return i <= this.f8249h && i >= 0;
    }
}
