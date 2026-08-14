package com.amap.api.services.poisearch;

import android.content.Context;
import com.amap.api.col.p094s.C4154bk;
import com.amap.api.col.p094s.C4249j;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.core.PoiItemV2;
import com.amap.api.services.interfaces.IPoiSearchV2;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class PoiSearchV2 {
    public static final String CHINESE = "zh-CN";
    public static final String ENGLISH = "en";

    /* JADX INFO: renamed from: a */
    private IPoiSearchV2 f9669a;

    public interface OnPoiSearchListener {
        void onPoiItemSearched(PoiItemV2 poiItemV2, int i);

        void onPoiSearched(PoiResultV2 poiResultV2, int i);
    }

    public enum PremiumType {
        DEFAULT(""),
        ENTIRETY("entirety_poi");


        /* JADX INFO: renamed from: a */
        private final String f9671a;

        PremiumType(String str) {
            this.f9671a = str;
        }

        /* JADX INFO: renamed from: a */
        public final String m7039a() {
            return this.f9671a;
        }

        /* JADX INFO: renamed from: a */
        public static PremiumType m7038a(String str) {
            PremiumType premiumType = DEFAULT;
            if (str.equals(premiumType.m7039a())) {
                return premiumType;
            }
            PremiumType premiumType2 = ENTIRETY;
            return str.equals(premiumType2.m7039a()) ? premiumType2 : premiumType;
        }
    }

    public PoiSearchV2(Context context, Query query) throws AMapException {
        this.f9669a = null;
        try {
            this.f9669a = new C4154bk(context, query);
        } catch (Exception e) {
            e.printStackTrace();
            if (e instanceof AMapException) {
                throw ((AMapException) e);
            }
        }
    }

    public void setOnPoiSearchListener(OnPoiSearchListener onPoiSearchListener) {
        IPoiSearchV2 iPoiSearchV2 = this.f9669a;
        if (iPoiSearchV2 != null) {
            iPoiSearchV2.setOnPoiSearchListener(onPoiSearchListener);
        }
    }

    public PoiResultV2 searchPOI() throws AMapException {
        IPoiSearchV2 iPoiSearchV2 = this.f9669a;
        if (iPoiSearchV2 != null) {
            return iPoiSearchV2.searchPOI();
        }
        return null;
    }

    public void searchPOIAsyn() {
        IPoiSearchV2 iPoiSearchV2 = this.f9669a;
        if (iPoiSearchV2 != null) {
            iPoiSearchV2.searchPOIAsyn();
        }
    }

    public PoiItemV2 searchPOIId(String str) throws AMapException {
        IPoiSearchV2 iPoiSearchV2 = this.f9669a;
        if (iPoiSearchV2 != null) {
            return iPoiSearchV2.searchPOIId(str);
        }
        return null;
    }

    public void searchPOIIdAsyn(String str) {
        IPoiSearchV2 iPoiSearchV2 = this.f9669a;
        if (iPoiSearchV2 != null) {
            iPoiSearchV2.searchPOIIdAsyn(str);
        }
    }

    public void setQuery(Query query) {
        IPoiSearchV2 iPoiSearchV2 = this.f9669a;
        if (iPoiSearchV2 != null) {
            iPoiSearchV2.setQuery(query);
        }
    }

    public void setBound(SearchBound searchBound) {
        IPoiSearchV2 iPoiSearchV2 = this.f9669a;
        if (iPoiSearchV2 != null) {
            iPoiSearchV2.setBound(searchBound);
        }
    }

    public Query getQuery() {
        IPoiSearchV2 iPoiSearchV2 = this.f9669a;
        if (iPoiSearchV2 != null) {
            return iPoiSearchV2.getQuery();
        }
        return null;
    }

    public SearchBound getBound() {
        IPoiSearchV2 iPoiSearchV2 = this.f9669a;
        if (iPoiSearchV2 != null) {
            return iPoiSearchV2.getBound();
        }
        return null;
    }

    public static class ShowFields {
        public static final int ALL = -1;
        public static final int BUSINESS = 2;
        public static final int CHILDREN = 1;
        public static final int DEFAULT = 0;
        public static final int INDOOR = 4;
        public static final int NAVI = 8;
        public static final int PHOTOS = 16;
        public int value;

        public ShowFields() {
            this.value = 0;
        }

        public ShowFields(int i) {
            this.value = i;
        }

        public int getValue() {
            return this.value;
        }

        public void setValue(int i) {
            this.value = i;
        }
    }

    public static class Query implements Cloneable {

        /* JADX INFO: renamed from: a */
        private String f9672a;

        /* JADX INFO: renamed from: b */
        private String f9673b;

        /* JADX INFO: renamed from: c */
        private String f9674c;

        /* JADX INFO: renamed from: d */
        private int f9675d;

        /* JADX INFO: renamed from: e */
        private int f9676e;

        /* JADX INFO: renamed from: f */
        private String f9677f;

        /* JADX INFO: renamed from: g */
        private boolean f9678g;

        /* JADX INFO: renamed from: h */
        private String f9679h;

        /* JADX INFO: renamed from: i */
        private boolean f9680i;

        /* JADX INFO: renamed from: j */
        private LatLonPoint f9681j;

        /* JADX INFO: renamed from: k */
        private boolean f9682k;

        /* JADX INFO: renamed from: l */
        private String f9683l;

        /* JADX INFO: renamed from: m */
        private String f9684m;

        /* JADX INFO: renamed from: n */
        private ShowFields f9685n;

        public Query(String str, String str2) {
            this(str, str2, null);
        }

        public Query(String str, String str2, String str3) {
            this.f9675d = 1;
            this.f9676e = 20;
            this.f9677f = "zh-CN";
            this.f9678g = false;
            this.f9680i = true;
            this.f9682k = true;
            this.f9684m = PremiumType.DEFAULT.m7039a();
            this.f9685n = new ShowFields();
            this.f9672a = str;
            this.f9673b = str2;
            this.f9674c = str3;
        }

        public String getBuilding() {
            return this.f9679h;
        }

        public void setBuilding(String str) {
            this.f9679h = str;
        }

        public String getQueryString() {
            return this.f9672a;
        }

        public void setQueryLanguage(String str) {
            if ("en".equals(str)) {
                this.f9677f = "en";
            } else {
                this.f9677f = "zh-CN";
            }
        }

        public String getQueryLanguage() {
            return this.f9677f;
        }

        public String getCategory() {
            String str = this.f9673b;
            if (str == null || str.equals("00") || this.f9673b.equals("00|")) {
                return m7040a();
            }
            return this.f9673b;
        }

        /* JADX INFO: renamed from: a */
        private static String m7040a() {
            return "";
        }

        public String getCity() {
            return this.f9674c;
        }

        public int getPageNum() {
            return this.f9675d;
        }

        public void setPageNum(int i) {
            if (i <= 0) {
                i = 1;
            }
            this.f9675d = i;
        }

        public void setPageSize(int i) {
            if (i <= 0) {
                this.f9676e = 20;
            } else if (i > 30) {
                this.f9676e = 30;
            } else {
                this.f9676e = i;
            }
        }

        public int getPageSize() {
            return this.f9676e;
        }

        public void setCityLimit(boolean z) {
            this.f9678g = z;
        }

        public boolean getCityLimit() {
            return this.f9678g;
        }

        public boolean isDistanceSort() {
            return this.f9680i;
        }

        public void setDistanceSort(boolean z) {
            this.f9680i = z;
        }

        public LatLonPoint getLocation() {
            return this.f9681j;
        }

        public void setLocation(LatLonPoint latLonPoint) {
            this.f9681j = latLonPoint;
        }

        public boolean isSpecial() {
            return this.f9682k;
        }

        public void setSpecial(boolean z) {
            this.f9682k = z;
        }

        public ShowFields getShowFields() {
            return this.f9685n;
        }

        public void setShowFields(ShowFields showFields) {
            if (showFields == null) {
                this.f9685n = new ShowFields();
            } else {
                this.f9685n = showFields;
            }
        }

        public void setChannel(String str) {
            this.f9683l = str;
        }

        public String getChannel() {
            return this.f9683l;
        }

        public void setPremium(PremiumType premiumType) {
            if (premiumType == null) {
                return;
            }
            this.f9684m = premiumType.m7039a();
        }

        public String getPremium() {
            return this.f9684m;
        }

        public boolean queryEquals(Query query) {
            if (query == null) {
                return false;
            }
            if (query == this) {
                return true;
            }
            return PoiSearchV2.m7037b(query.f9672a, this.f9672a) && PoiSearchV2.m7037b(query.f9673b, this.f9673b) && PoiSearchV2.m7037b(query.f9677f, this.f9677f) && PoiSearchV2.m7037b(query.f9674c, this.f9674c) && PoiSearchV2.m7037b(query.f9679h, this.f9679h) && PoiSearchV2.m7037b(query.f9683l, this.f9683l) && PoiSearchV2.m7037b(query.f9684m, this.f9684m) && query.f9678g == this.f9678g && query.f9676e == this.f9676e && query.f9680i == this.f9680i && query.f9682k == this.f9682k && query.f9685n.value == this.f9685n.value;
        }

        public int hashCode() {
            String str = this.f9673b;
            int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
            String str2 = this.f9683l;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.f9684m;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.f9674c;
            int iHashCode4 = (((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + (this.f9678g ? 1231 : 1237)) * 31;
            String str5 = this.f9677f;
            int iHashCode5 = (((((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.f9675d) * 31) + this.f9676e) * 31;
            String str6 = this.f9672a;
            int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.f9679h;
            return ((iHashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31) + (this.f9685n.value % 1024);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Query query = (Query) obj;
            String str = this.f9673b;
            if (str == null) {
                if (query.f9673b != null) {
                    return false;
                }
            } else if (!str.equals(query.f9673b)) {
                return false;
            }
            String str2 = this.f9674c;
            if (str2 == null) {
                if (query.f9674c != null) {
                    return false;
                }
            } else if (!str2.equals(query.f9674c)) {
                return false;
            }
            String str3 = this.f9677f;
            if (str3 == null) {
                if (query.f9677f != null) {
                    return false;
                }
            } else if (!str3.equals(query.f9677f)) {
                return false;
            }
            if (this.f9675d != query.f9675d || this.f9676e != query.f9676e) {
                return false;
            }
            String str4 = this.f9672a;
            if (str4 == null) {
                if (query.f9672a != null) {
                    return false;
                }
            } else if (!str4.equals(query.f9672a)) {
                return false;
            }
            String str5 = this.f9683l;
            if (str5 == null) {
                if (query.f9683l != null) {
                    return false;
                }
            } else if (!str5.equals(query.f9683l)) {
                return false;
            }
            String str6 = this.f9684m;
            if (str6 == null) {
                if (query.f9684m != null) {
                    return false;
                }
            } else if (!str6.equals(query.f9684m)) {
                return false;
            }
            String str7 = this.f9679h;
            if (str7 == null) {
                if (query.f9679h != null) {
                    return false;
                }
            } else if (!str7.equals(query.f9679h)) {
                return false;
            }
            if (this.f9678g != query.f9678g || this.f9682k != query.f9682k) {
                return false;
            }
            int i = this.f9685n.value;
            return true;
        }

        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public Query m86959clone() {
            try {
                super.clone();
            } catch (CloneNotSupportedException e) {
                C4249j.m6618a(e, "PoiSearch", "queryclone");
            }
            Query query = new Query(this.f9672a, this.f9673b, this.f9674c);
            query.setPageNum(this.f9675d);
            query.setPageSize(this.f9676e);
            query.setQueryLanguage(this.f9677f);
            query.setCityLimit(this.f9678g);
            query.setBuilding(this.f9679h);
            query.setLocation(this.f9681j);
            query.setDistanceSort(this.f9680i);
            query.setSpecial(this.f9682k);
            query.setChannel(this.f9683l);
            query.setPremium(PremiumType.m7038a(this.f9684m));
            query.setShowFields(new ShowFields(this.f9685n.value));
            return query;
        }
    }

    public static class SearchBound implements Cloneable {
        public static final String BOUND_SHAPE = "Bound";
        public static final String ELLIPSE_SHAPE = "Ellipse";
        public static final String POLYGON_SHAPE = "Polygon";
        public static final String RECTANGLE_SHAPE = "Rectangle";

        /* JADX INFO: renamed from: a */
        private LatLonPoint f9686a;

        /* JADX INFO: renamed from: b */
        private LatLonPoint f9687b;

        /* JADX INFO: renamed from: c */
        private int f9688c;

        /* JADX INFO: renamed from: d */
        private LatLonPoint f9689d;

        /* JADX INFO: renamed from: e */
        private String f9690e;

        /* JADX INFO: renamed from: f */
        private boolean f9691f;

        /* JADX INFO: renamed from: g */
        private List<LatLonPoint> f9692g;

        public SearchBound(LatLonPoint latLonPoint, int i) {
            this.f9691f = true;
            this.f9690e = "Bound";
            this.f9688c = i;
            this.f9689d = latLonPoint;
        }

        public SearchBound(LatLonPoint latLonPoint, int i, boolean z) {
            this.f9690e = "Bound";
            this.f9688c = i;
            this.f9689d = latLonPoint;
            this.f9691f = z;
        }

        public SearchBound(LatLonPoint latLonPoint, LatLonPoint latLonPoint2) {
            this.f9688c = 1500;
            this.f9691f = true;
            this.f9690e = "Rectangle";
            m7041a(latLonPoint, latLonPoint2);
        }

        public SearchBound(List<LatLonPoint> list) {
            this.f9688c = 1500;
            this.f9691f = true;
            this.f9690e = "Polygon";
            this.f9692g = list;
        }

        private SearchBound(LatLonPoint latLonPoint, LatLonPoint latLonPoint2, int i, LatLonPoint latLonPoint3, String str, List<LatLonPoint> list, boolean z) {
            this.f9686a = latLonPoint;
            this.f9687b = latLonPoint2;
            this.f9688c = i;
            this.f9689d = latLonPoint3;
            this.f9690e = str;
            this.f9692g = list;
            this.f9691f = z;
        }

        /* JADX INFO: renamed from: a */
        private void m7041a(LatLonPoint latLonPoint, LatLonPoint latLonPoint2) {
            this.f9686a = latLonPoint;
            this.f9687b = latLonPoint2;
            if (latLonPoint.getLatitude() >= this.f9687b.getLatitude() || this.f9686a.getLongitude() >= this.f9687b.getLongitude()) {
                new IllegalArgumentException("invalid rect ").printStackTrace();
            }
            this.f9689d = new LatLonPoint((this.f9686a.getLatitude() + this.f9687b.getLatitude()) / 2.0d, (this.f9686a.getLongitude() + this.f9687b.getLongitude()) / 2.0d);
        }

        public LatLonPoint getLowerLeft() {
            return this.f9686a;
        }

        public LatLonPoint getUpperRight() {
            return this.f9687b;
        }

        public LatLonPoint getCenter() {
            return this.f9689d;
        }

        public int getRange() {
            return this.f9688c;
        }

        public String getShape() {
            return this.f9690e;
        }

        public boolean isDistanceSort() {
            return this.f9691f;
        }

        public List<LatLonPoint> getPolyGonList() {
            return this.f9692g;
        }

        public int hashCode() {
            LatLonPoint latLonPoint = this.f9689d;
            int iHashCode = ((((latLonPoint == null ? 0 : latLonPoint.hashCode()) + 31) * 31) + (this.f9691f ? 1231 : 1237)) * 31;
            LatLonPoint latLonPoint2 = this.f9686a;
            int iHashCode2 = (iHashCode + (latLonPoint2 == null ? 0 : latLonPoint2.hashCode())) * 31;
            LatLonPoint latLonPoint3 = this.f9687b;
            int iHashCode3 = (iHashCode2 + (latLonPoint3 == null ? 0 : latLonPoint3.hashCode())) * 31;
            List<LatLonPoint> list = this.f9692g;
            int iHashCode4 = (((iHashCode3 + (list == null ? 0 : list.hashCode())) * 31) + this.f9688c) * 31;
            String str = this.f9690e;
            return iHashCode4 + (str != null ? str.hashCode() : 0);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            SearchBound searchBound = (SearchBound) obj;
            LatLonPoint latLonPoint = this.f9689d;
            if (latLonPoint == null) {
                if (searchBound.f9689d != null) {
                    return false;
                }
            } else if (!latLonPoint.equals(searchBound.f9689d)) {
                return false;
            }
            if (this.f9691f != searchBound.f9691f) {
                return false;
            }
            LatLonPoint latLonPoint2 = this.f9686a;
            if (latLonPoint2 == null) {
                if (searchBound.f9686a != null) {
                    return false;
                }
            } else if (!latLonPoint2.equals(searchBound.f9686a)) {
                return false;
            }
            LatLonPoint latLonPoint3 = this.f9687b;
            if (latLonPoint3 == null) {
                if (searchBound.f9687b != null) {
                    return false;
                }
            } else if (!latLonPoint3.equals(searchBound.f9687b)) {
                return false;
            }
            List<LatLonPoint> list = this.f9692g;
            if (list == null) {
                if (searchBound.f9692g != null) {
                    return false;
                }
            } else if (!list.equals(searchBound.f9692g)) {
                return false;
            }
            if (this.f9688c != searchBound.f9688c) {
                return false;
            }
            String str = this.f9690e;
            if (str == null) {
                if (searchBound.f9690e != null) {
                    return false;
                }
            } else if (!str.equals(searchBound.f9690e)) {
                return false;
            }
            return true;
        }

        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public SearchBound m86960clone() {
            try {
                super.clone();
            } catch (CloneNotSupportedException e) {
                C4249j.m6618a(e, "PoiSearch", "SearchBoundClone");
            }
            return new SearchBound(this.f9686a, this.f9687b, this.f9688c, this.f9689d, this.f9690e, this.f9692g, this.f9691f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static boolean m7037b(String str, String str2) {
        if (str == null && str2 == null) {
            return true;
        }
        if (str == null || str2 == null) {
            return false;
        }
        return str.equals(str2);
    }
}
