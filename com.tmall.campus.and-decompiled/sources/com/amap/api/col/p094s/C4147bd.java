package com.amap.api.col.p094s;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import com.amap.api.col.p094s.C4171ca;
import com.amap.api.col.p094s.HandlerC4260u;
import com.amap.api.services.cloud.CloudItemDetail;
import com.amap.api.services.cloud.CloudResult;
import com.amap.api.services.cloud.CloudSearch;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.interfaces.ICloudSearch;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.amap.api.col.s.bd */
/* JADX INFO: compiled from: CloudSearchCore.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4147bd implements ICloudSearch {

    /* JADX INFO: renamed from: a */
    public Context f8173a;

    /* JADX INFO: renamed from: b */
    public CloudSearch.OnCloudSearchListener f8174b;

    /* JADX INFO: renamed from: c */
    public CloudSearch.Query f8175c;

    /* JADX INFO: renamed from: d */
    public int f8176d;

    /* JADX INFO: renamed from: e */
    public HashMap<Integer, CloudResult> f8177e;

    /* JADX INFO: renamed from: f */
    public Handler f8178f;

    public C4147bd(Context context) throws AMapException {
        C4172cb c4172cbM6099a = C4171ca.m6099a(context, C4248i.m6603a(false));
        if (c4172cbM6099a.f8524a != C4171ca.c.SuccessCode) {
            String str = c4172cbM6099a.f8525b;
            throw new AMapException(str, 1, str, c4172cbM6099a.f8524a.m6124a());
        }
        this.f8173a = context.getApplicationContext();
        this.f8178f = HandlerC4260u.m6747a();
    }

    @Override // com.amap.api.services.interfaces.ICloudSearch
    public final void setOnCloudSearchListener(CloudSearch.OnCloudSearchListener onCloudSearchListener) {
        this.f8174b = onCloudSearchListener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r1v13, types: [com.amap.api.services.cloud.CloudResult] */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.amap.api.services.cloud.CloudResult] */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /* JADX INFO: renamed from: a */
    public final CloudResult m5834a(CloudSearch.Query query) throws AMapException {
        ?? r0;
        ?? r02 = 0;
        try {
        } catch (Throwable th) {
            th = th;
        }
        if (!m5831b(query)) {
            throw new AMapException("无效的参数 - IllegalArgumentException");
        }
        if (!query.queryEquals(this.f8175c)) {
            this.f8176d = 0;
            this.f8175c = query.m86954clone();
            HashMap<Integer, CloudResult> map = this.f8177e;
            if (map != null) {
                map.clear();
            }
        }
        ?? r1 = this.f8176d;
        try {
        } catch (Throwable th2) {
            th = th2;
            r02 = r1;
            C4249j.m6618a(th, "CloudSearch", "searchCloud");
            if (th instanceof AMapException) {
                throw th;
            }
            th.printStackTrace();
            r0 = r02;
        }
        if (r1 == 0) {
            CloudResult cloudResultM5702b = new C4247h(this.f8173a, query).m5702b();
            m5835a(cloudResultM5702b, query);
            r1 = cloudResultM5702b;
        } else {
            CloudResult cloudResultM5833a = m5833a(query.getPageNum());
            r0 = cloudResultM5833a;
            if (cloudResultM5833a == null) {
                CloudResult cloudResultM5702b2 = new C4247h(this.f8173a, query).m5702b();
                this.f8177e.put(Integer.valueOf(query.getPageNum()), cloudResultM5702b2);
                r1 = cloudResultM5702b2;
            }
            return r0;
        }
        return r1;
    }

    @Override // com.amap.api.services.interfaces.ICloudSearch
    public final void searchCloudAsyn(final CloudSearch.Query query) {
        try {
            C4136at.m5798a().m5800a(new Runnable() { // from class: com.amap.api.col.s.bd.1
                @Override // java.lang.Runnable
                public final void run() {
                    Message messageObtainMessage = HandlerC4260u.m6747a().obtainMessage();
                    try {
                        try {
                            messageObtainMessage.arg1 = 12;
                            messageObtainMessage.what = 700;
                            HandlerC4260u.d dVar = new HandlerC4260u.d();
                            dVar.f9001b = C4147bd.this.f8174b;
                            messageObtainMessage.obj = dVar;
                            dVar.f9000a = C4147bd.this.m5834a(query);
                            messageObtainMessage.arg2 = 1000;
                        } catch (AMapException e) {
                            messageObtainMessage.arg2 = e.getErrorCode();
                        }
                    } finally {
                        C4147bd.this.f8178f.sendMessage(messageObtainMessage);
                    }
                }
            });
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final CloudItemDetail m5832a(String str, String str2) throws AMapException {
        if (str == null || str.trim().equals("")) {
            throw new AMapException("无效的参数 - IllegalArgumentException");
        }
        if (str2 == null || str2.trim().equals("")) {
            throw new AMapException("无效的参数 - IllegalArgumentException");
        }
        try {
            return new C4246g(this.f8173a, new C4121ae(str, str2)).m5702b();
        } catch (Throwable th) {
            C4249j.m6618a(th, "CloudSearch", "searchCloudDetail");
            if (th instanceof AMapException) {
                throw th;
            }
            th.printStackTrace();
            return null;
        }
    }

    @Override // com.amap.api.services.interfaces.ICloudSearch
    public final void searchCloudDetailAsyn(final String str, final String str2) {
        try {
            C4136at.m5798a().m5800a(new Runnable() { // from class: com.amap.api.col.s.bd.2
                @Override // java.lang.Runnable
                public final void run() {
                    Message messageObtainMessage = HandlerC4260u.m6747a().obtainMessage();
                    try {
                        try {
                            messageObtainMessage.arg1 = 12;
                            messageObtainMessage.what = 701;
                            HandlerC4260u.c cVar = new HandlerC4260u.c();
                            cVar.f8999b = C4147bd.this.f8174b;
                            messageObtainMessage.obj = cVar;
                            cVar.f8998a = C4147bd.this.m5832a(str, str2);
                            messageObtainMessage.arg2 = 1000;
                        } catch (AMapException e) {
                            messageObtainMessage.arg2 = e.getErrorCode();
                        }
                    } finally {
                        C4147bd.this.f8178f.sendMessage(messageObtainMessage);
                    }
                }
            });
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m5835a(CloudResult cloudResult, CloudSearch.Query query) {
        HashMap<Integer, CloudResult> map = new HashMap<>();
        this.f8177e = map;
        if (this.f8176d > 0) {
            map.put(Integer.valueOf(query.getPageNum()), cloudResult);
        }
    }

    /* JADX INFO: renamed from: a */
    public final CloudResult m5833a(int i) {
        if (!m5836b(i)) {
            throw new IllegalArgumentException("page out of range");
        }
        return this.f8177e.get(Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: b */
    public final boolean m5836b(int i) {
        return i <= this.f8176d && i > 0;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m5831b(CloudSearch.Query query) {
        if (query == null || C4249j.m6619a(query.getTableID()) || query.getBound() == null) {
            return false;
        }
        if (query.getBound() != null && query.getBound().getShape().equals("Bound") && query.getBound().getCenter() == null) {
            return false;
        }
        if (query.getBound() != null && query.getBound().getShape().equals("Rectangle")) {
            LatLonPoint lowerLeft = query.getBound().getLowerLeft();
            LatLonPoint upperRight = query.getBound().getUpperRight();
            if (lowerLeft == null || upperRight == null || lowerLeft.getLatitude() >= upperRight.getLatitude() || lowerLeft.getLongitude() >= upperRight.getLongitude()) {
                return false;
            }
        }
        if (query.getBound() == null || !query.getBound().getShape().equals("Polygon")) {
            return true;
        }
        List<LatLonPoint> polyGonList = query.getBound().getPolyGonList();
        for (int i = 0; i < polyGonList.size(); i++) {
            if (polyGonList.get(i) == null) {
                return false;
            }
        }
        return true;
    }
}
