package com.amap.api.col.p094s;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.amap.api.col.p094s.C4171ca;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.district.DistrictResult;
import com.amap.api.services.district.DistrictSearch;
import com.amap.api.services.district.DistrictSearchQuery;
import com.amap.api.services.interfaces.IDistrictSearch;
import java.util.HashMap;

/* JADX INFO: renamed from: com.amap.api.col.s.bf */
/* JADX INFO: compiled from: DistrictSearchCore.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4149bf implements IDistrictSearch {

    /* JADX INFO: renamed from: f */
    public static HashMap<Integer, DistrictResult> f8190f;

    /* JADX INFO: renamed from: a */
    public Context f8191a;

    /* JADX INFO: renamed from: b */
    public DistrictSearchQuery f8192b;

    /* JADX INFO: renamed from: c */
    public DistrictSearch.OnDistrictSearchListener f8193c;

    /* JADX INFO: renamed from: d */
    public DistrictSearchQuery f8194d;

    /* JADX INFO: renamed from: e */
    public int f8195e;

    /* JADX INFO: renamed from: g */
    public Handler f8196g;

    public C4149bf(Context context) throws AMapException {
        C4172cb c4172cbM6099a = C4171ca.m6099a(context, C4248i.m6603a(false));
        if (c4172cbM6099a.f8524a != C4171ca.c.SuccessCode) {
            String str = c4172cbM6099a.f8525b;
            throw new AMapException(str, 1, str, c4172cbM6099a.f8524a.m6124a());
        }
        this.f8191a = context.getApplicationContext();
        this.f8196g = HandlerC4260u.m6747a();
    }

    /* JADX INFO: renamed from: a */
    public final void m5844a(DistrictResult districtResult) {
        int i;
        f8190f = new HashMap<>();
        DistrictSearchQuery districtSearchQuery = this.f8192b;
        if (districtSearchQuery == null || districtResult == null || (i = this.f8195e) <= 0 || i <= districtSearchQuery.getPageNum()) {
            return;
        }
        f8190f.put(Integer.valueOf(this.f8192b.getPageNum()), districtResult);
    }

    @Override // com.amap.api.services.interfaces.IDistrictSearch
    public final DistrictSearchQuery getQuery() {
        return this.f8192b;
    }

    @Override // com.amap.api.services.interfaces.IDistrictSearch
    public final void setQuery(DistrictSearchQuery districtSearchQuery) {
        this.f8192b = districtSearchQuery;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m5845a() {
        return this.f8192b != null;
    }

    /* JADX INFO: renamed from: a */
    public final DistrictResult m5843a(int i) throws AMapException {
        if (!m5846b(i)) {
            throw new AMapException("无效的参数 - IllegalArgumentException");
        }
        return f8190f.get(Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: b */
    public final boolean m5846b(int i) {
        return i < this.f8195e && i >= 0;
    }

    @Override // com.amap.api.services.interfaces.IDistrictSearch
    public final DistrictResult searchDistrict() throws AMapException {
        DistrictResult districtResultM5843a;
        int i;
        try {
            DistrictResult districtResult = new DistrictResult();
            C4258s.m6737a(this.f8191a);
            if (!m5845a()) {
                this.f8192b = new DistrictSearchQuery();
            }
            districtResult.setQuery(this.f8192b.m86956clone());
            if (!this.f8192b.weakEquals(this.f8194d)) {
                this.f8195e = 0;
                this.f8194d = this.f8192b.m86956clone();
                HashMap<Integer, DistrictResult> map = f8190f;
                if (map != null) {
                    map.clear();
                }
            }
            if (this.f8195e == 0) {
                districtResultM5843a = new C4251l(this.f8191a, this.f8192b.m86956clone()).m5702b();
                if (districtResultM5843a == null) {
                    return districtResultM5843a;
                }
                this.f8195e = districtResultM5843a.getPageCount();
                m5844a(districtResultM5843a);
            } else {
                districtResultM5843a = m5843a(this.f8192b.getPageNum());
                if (districtResultM5843a == null) {
                    districtResultM5843a = new C4251l(this.f8191a, this.f8192b.m86956clone()).m5702b();
                    DistrictSearchQuery districtSearchQuery = this.f8192b;
                    if (districtSearchQuery != null && districtResultM5843a != null && (i = this.f8195e) > 0 && i > districtSearchQuery.getPageNum()) {
                        f8190f.put(Integer.valueOf(this.f8192b.getPageNum()), districtResultM5843a);
                    }
                }
            }
            return districtResultM5843a;
        } catch (AMapException e) {
            C4249j.m6618a(e, "DistrictSearch", "searchDistrict");
            throw e;
        }
    }

    @Override // com.amap.api.services.interfaces.IDistrictSearch
    public final void searchDistrictAsyn() {
        try {
            C4136at.m5798a().m5800a(new Runnable() { // from class: com.amap.api.col.s.bf.1
                @Override // java.lang.Runnable
                public final void run() {
                    Message messageObtainMessage = HandlerC4260u.m6747a().obtainMessage();
                    DistrictResult districtResult = new DistrictResult();
                    districtResult.setQuery(C4149bf.this.f8192b);
                    try {
                        try {
                            try {
                                districtResult = C4149bf.this.searchDistrict();
                                if (districtResult != null) {
                                    districtResult.setAMapException(new AMapException());
                                }
                                messageObtainMessage.arg1 = 4;
                                messageObtainMessage.obj = C4149bf.this.f8193c;
                                Bundle bundle = new Bundle();
                                bundle.putParcelable("result", districtResult);
                                messageObtainMessage.setData(bundle);
                                if (C4149bf.this.f8196g != null) {
                                    C4149bf.this.f8196g.sendMessage(messageObtainMessage);
                                }
                            } catch (AMapException e) {
                                districtResult.setAMapException(e);
                                messageObtainMessage.arg1 = 4;
                                messageObtainMessage.obj = C4149bf.this.f8193c;
                                Bundle bundle2 = new Bundle();
                                bundle2.putParcelable("result", districtResult);
                                messageObtainMessage.setData(bundle2);
                                if (C4149bf.this.f8196g != null) {
                                    C4149bf.this.f8196g.sendMessage(messageObtainMessage);
                                }
                            }
                        } catch (Throwable th) {
                            C4249j.m6618a(th, "DistrictSearch", "searchDistrictAnsyThrowable");
                            messageObtainMessage.arg1 = 4;
                            messageObtainMessage.obj = C4149bf.this.f8193c;
                            Bundle bundle3 = new Bundle();
                            bundle3.putParcelable("result", districtResult);
                            messageObtainMessage.setData(bundle3);
                            if (C4149bf.this.f8196g != null) {
                                C4149bf.this.f8196g.sendMessage(messageObtainMessage);
                            }
                        }
                    } catch (Throwable th2) {
                        messageObtainMessage.arg1 = 4;
                        messageObtainMessage.obj = C4149bf.this.f8193c;
                        Bundle bundle4 = new Bundle();
                        bundle4.putParcelable("result", districtResult);
                        messageObtainMessage.setData(bundle4);
                        if (C4149bf.this.f8196g != null) {
                            C4149bf.this.f8196g.sendMessage(messageObtainMessage);
                        }
                        throw th2;
                    }
                }
            });
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.services.interfaces.IDistrictSearch
    public final void searchDistrictAnsy() {
        searchDistrictAsyn();
    }

    @Override // com.amap.api.services.interfaces.IDistrictSearch
    public final void setOnDistrictSearchListener(DistrictSearch.OnDistrictSearchListener onDistrictSearchListener) {
        this.f8193c = onDistrictSearchListener;
    }
}
