package com.amap.api.services.nearby;

import android.content.Context;
import com.amap.api.col.p094s.C4152bi;
import com.amap.api.col.p094s.C4249j;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.interfaces.INearbySearch;

/* JADX INFO: loaded from: classes2.dex */
public class NearbySearch {
    public static final int AMAP = 1;
    public static final int GPS = 0;

    /* JADX INFO: renamed from: a */
    private static NearbySearch f9598a;

    /* JADX INFO: renamed from: b */
    private INearbySearch f9599b;

    public interface NearbyListener {
        void onNearbyInfoSearched(NearbySearchResult nearbySearchResult, int i);

        void onNearbyInfoUploaded(int i);

        void onUserInfoCleared(int i);
    }

    public static synchronized NearbySearch getInstance(Context context) throws AMapException {
        if (f9598a == null) {
            try {
                f9598a = new NearbySearch(context);
            } catch (AMapException e) {
                throw e;
            }
        }
        return f9598a;
    }

    private NearbySearch(Context context) throws AMapException {
        if (this.f9599b == null) {
            try {
                this.f9599b = new C4152bi(context);
            } catch (Exception e) {
                e.printStackTrace();
                if (e instanceof AMapException) {
                    throw ((AMapException) e);
                }
            }
        }
    }

    public synchronized void addNearbyListener(NearbyListener nearbyListener) {
        INearbySearch iNearbySearch = this.f9599b;
        if (iNearbySearch != null) {
            iNearbySearch.addNearbyListener(nearbyListener);
        }
    }

    public synchronized void removeNearbyListener(NearbyListener nearbyListener) {
        INearbySearch iNearbySearch = this.f9599b;
        if (iNearbySearch != null) {
            iNearbySearch.removeNearbyListener(nearbyListener);
        }
    }

    public void clearUserInfoAsyn() {
        INearbySearch iNearbySearch = this.f9599b;
        if (iNearbySearch != null) {
            iNearbySearch.clearUserInfoAsyn();
        }
    }

    public void setUserID(String str) {
        INearbySearch iNearbySearch = this.f9599b;
        if (iNearbySearch != null) {
            iNearbySearch.setUserID(str);
        }
    }

    public synchronized void startUploadNearbyInfoAuto(UploadInfoCallback uploadInfoCallback, int i) {
        INearbySearch iNearbySearch = this.f9599b;
        if (iNearbySearch != null) {
            iNearbySearch.startUploadNearbyInfoAuto(uploadInfoCallback, i);
        }
    }

    public synchronized void stopUploadNearbyInfoAuto() {
        INearbySearch iNearbySearch = this.f9599b;
        if (iNearbySearch != null) {
            iNearbySearch.stopUploadNearbyInfoAuto();
        }
    }

    public void uploadNearbyInfoAsyn(UploadInfo uploadInfo) {
        INearbySearch iNearbySearch = this.f9599b;
        if (iNearbySearch != null) {
            iNearbySearch.uploadNearbyInfoAsyn(uploadInfo);
        }
    }

    public void searchNearbyInfoAsyn(NearbyQuery nearbyQuery) {
        INearbySearch iNearbySearch = this.f9599b;
        if (iNearbySearch != null) {
            iNearbySearch.searchNearbyInfoAsyn(nearbyQuery);
        }
    }

    public NearbySearchResult searchNearbyInfo(NearbyQuery nearbyQuery) throws AMapException {
        INearbySearch iNearbySearch = this.f9599b;
        if (iNearbySearch != null) {
            return iNearbySearch.searchNearbyInfo(nearbyQuery);
        }
        return null;
    }

    public static class NearbyQuery {

        /* JADX INFO: renamed from: a */
        private LatLonPoint f9601a;

        /* JADX INFO: renamed from: b */
        private NearbySearchFunctionType f9602b = NearbySearchFunctionType.DISTANCE_SEARCH;

        /* JADX INFO: renamed from: c */
        private int f9603c = 1000;

        /* JADX INFO: renamed from: d */
        private int f9604d = 1800;

        /* JADX INFO: renamed from: e */
        private int f9605e = 1;

        public void setCenterPoint(LatLonPoint latLonPoint) {
            this.f9601a = latLonPoint;
        }

        public LatLonPoint getCenterPoint() {
            return this.f9601a;
        }

        public int getRadius() {
            return this.f9603c;
        }

        public void setRadius(int i) {
            if (i > 10000) {
                i = 10000;
            }
            this.f9603c = i;
        }

        public void setType(NearbySearchFunctionType nearbySearchFunctionType) {
            this.f9602b = nearbySearchFunctionType;
        }

        public int getType() {
            int i = C43301.f9600a[this.f9602b.ordinal()];
            return (i == 1 || i != 2) ? 0 : 1;
        }

        public void setCoordType(int i) {
            if (i != 0 && i != 1) {
                this.f9605e = 1;
            } else {
                this.f9605e = i;
            }
        }

        public int getCoordType() {
            return this.f9605e;
        }

        /* JADX WARN: Removed duplicated region for block: B:4:0x0003 A[PHI: r0
  0x0003: PHI (r0v2 int) = (r0v0 int), (r0v1 int) binds: [B:3:0x0001, B:6:0x0008] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void setTimeRange(int i) {
            int i2 = 5;
            if (i < 5) {
                i = i2;
            } else {
                i2 = 86400;
                if (i > 86400) {
                }
            }
            this.f9604d = i;
        }

        public int getTimeRange() {
            return this.f9604d;
        }
    }

    /* JADX INFO: renamed from: com.amap.api.services.nearby.NearbySearch$1 */
    public static /* synthetic */ class C43301 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f9600a;

        static {
            int[] iArr = new int[NearbySearchFunctionType.values().length];
            f9600a = iArr;
            try {
                iArr[NearbySearchFunctionType.DISTANCE_SEARCH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9600a[NearbySearchFunctionType.DRIVING_DISTANCE_SEARCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static synchronized void destroy() {
        try {
            NearbySearch nearbySearch = f9598a;
            if (nearbySearch != null) {
                try {
                    nearbySearch.m7020a();
                } catch (Throwable th) {
                    C4249j.m6618a(th, "NearbySearch", "destryoy");
                }
            }
            f9598a = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m7020a() {
        INearbySearch iNearbySearch = this.f9599b;
        if (iNearbySearch != null) {
            iNearbySearch.destroy();
        }
        this.f9599b = null;
    }
}
