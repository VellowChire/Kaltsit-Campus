package com.amap.api.services.poisearch;

import android.content.Context;
import com.amap.api.col.p094s.C4153bj;
import com.amap.api.col.p094s.C4249j;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.core.PoiItem;
import com.amap.api.services.interfaces.IPoiSearch;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class PoiSearch {
    public static final String CHINESE = "zh-CN";
    public static final String ENGLISH = "en";
    public static final String EXTENSIONS_ALL = "all";
    public static final String EXTENSIONS_BASE = "base";

    /* JADX INFO: renamed from: a */
    private IPoiSearch f9648a;

    public interface OnPoiSearchListener {
        void onPoiItemSearched(PoiItem poiItem, int i);

        void onPoiSearched(PoiResult poiResult, int i);
    }

    public PoiSearch(Context context, Query query) throws AMapException {
        this.f9648a = null;
        try {
            this.f9648a = new C4153bj(context, query);
        } catch (Exception e) {
            e.printStackTrace();
            if (e instanceof AMapException) {
                throw ((AMapException) e);
            }
        }
    }

    public void setOnPoiSearchListener(OnPoiSearchListener onPoiSearchListener) {
        IPoiSearch iPoiSearch = this.f9648a;
        if (iPoiSearch != null) {
            iPoiSearch.setOnPoiSearchListener(onPoiSearchListener);
        }
    }

    public void setLanguage(String str) {
        IPoiSearch iPoiSearch = this.f9648a;
        if (iPoiSearch != null) {
            iPoiSearch.setLanguage(str);
        }
    }

    public String getLanguage() {
        IPoiSearch iPoiSearch = this.f9648a;
        if (iPoiSearch != null) {
            return iPoiSearch.getLanguage();
        }
        return null;
    }

    public PoiResult searchPOI() throws AMapException {
        IPoiSearch iPoiSearch = this.f9648a;
        if (iPoiSearch != null) {
            return iPoiSearch.searchPOI();
        }
        return null;
    }

    public void searchPOIAsyn() {
        IPoiSearch iPoiSearch = this.f9648a;
        if (iPoiSearch != null) {
            iPoiSearch.searchPOIAsyn();
        }
    }

    public PoiItem searchPOIId(String str) throws AMapException {
        IPoiSearch iPoiSearch = this.f9648a;
        if (iPoiSearch != null) {
            return iPoiSearch.searchPOIId(str);
        }
        return null;
    }

    public void searchPOIIdAsyn(String str) {
        IPoiSearch iPoiSearch = this.f9648a;
        if (iPoiSearch != null) {
            iPoiSearch.searchPOIIdAsyn(str);
        }
    }

    public void setQuery(Query query) {
        IPoiSearch iPoiSearch = this.f9648a;
        if (iPoiSearch != null) {
            iPoiSearch.setQuery(query);
        }
    }

    public void setBound(SearchBound searchBound) {
        IPoiSearch iPoiSearch = this.f9648a;
        if (iPoiSearch != null) {
            iPoiSearch.setBound(searchBound);
        }
    }

    public Query getQuery() {
        IPoiSearch iPoiSearch = this.f9648a;
        if (iPoiSearch != null) {
            return iPoiSearch.getQuery();
        }
        return null;
    }

    public SearchBound getBound() {
        IPoiSearch iPoiSearch = this.f9648a;
        if (iPoiSearch != null) {
            return iPoiSearch.getBound();
        }
        return null;
    }

    public static class Query implements Cloneable {

        /* JADX INFO: renamed from: a */
        private String f9649a;

        /* JADX INFO: renamed from: b */
        private String f9650b;

        /* JADX INFO: renamed from: c */
        private String f9651c;

        /* JADX INFO: renamed from: d */
        private int f9652d;

        /* JADX INFO: renamed from: e */
        private int f9653e;

        /* JADX INFO: renamed from: f */
        private String f9654f;

        /* JADX INFO: renamed from: g */
        private boolean f9655g;

        /* JADX INFO: renamed from: h */
        private boolean f9656h;

        /* JADX INFO: renamed from: i */
        private String f9657i;

        /* JADX INFO: renamed from: j */
        private boolean f9658j;

        /* JADX INFO: renamed from: k */
        private LatLonPoint f9659k;

        /* JADX INFO: renamed from: l */
        private boolean f9660l;

        /* JADX INFO: renamed from: m */
        private String f9661m;

        public Query(String str, String str2) {
            this(str, str2, null);
        }

        public Query(String str, String str2, String str3) {
            this.f9652d = 1;
            this.f9653e = 20;
            this.f9654f = "zh-CN";
            this.f9655g = false;
            this.f9656h = false;
            this.f9658j = true;
            this.f9660l = true;
            this.f9661m = "base";
            this.f9649a = str;
            this.f9650b = str2;
            this.f9651c = str3;
        }

        public String getBuilding() {
            return this.f9657i;
        }

        public void setBuilding(String str) {
            this.f9657i = str;
        }

        public String getQueryString() {
            return this.f9649a;
        }

        public void setQueryLanguage(String str) {
            if ("en".equals(str)) {
                this.f9654f = "en";
            } else {
                this.f9654f = "zh-CN";
            }
        }

        public String getQueryLanguage() {
            return this.f9654f;
        }

        public String getCategory() {
            String str = this.f9650b;
            if (str == null || str.equals("00") || this.f9650b.equals("00|")) {
                return m7034a();
            }
            return this.f9650b;
        }

        /* JADX INFO: renamed from: a */
        private static String m7034a() {
            return "";
        }

        public String getCity() {
            return this.f9651c;
        }

        public int getPageNum() {
            return this.f9652d;
        }

        public void setPageNum(int i) {
            if (i <= 0) {
                i = 1;
            }
            this.f9652d = i;
        }

        public void setPageSize(int i) {
            if (i <= 0) {
                this.f9653e = 20;
            } else if (i > 30) {
                this.f9653e = 30;
            } else {
                this.f9653e = i;
            }
        }

        public int getPageSize() {
            return this.f9653e;
        }

        public void setCityLimit(boolean z) {
            this.f9655g = z;
        }

        public boolean getCityLimit() {
            return this.f9655g;
        }

        public void requireSubPois(boolean z) {
            this.f9656h = z;
        }

        public boolean isRequireSubPois() {
            return this.f9656h;
        }

        public boolean isDistanceSort() {
            return this.f9658j;
        }

        public void setDistanceSort(boolean z) {
            this.f9658j = z;
        }

        public LatLonPoint getLocation() {
            return this.f9659k;
        }

        public void setLocation(LatLonPoint latLonPoint) {
            this.f9659k = latLonPoint;
        }

        public boolean isSpecial() {
            return this.f9660l;
        }

        public void setSpecial(boolean z) {
            this.f9660l = z;
        }

        public String getExtensions() {
            return this.f9661m;
        }

        public void setExtensions(String str) {
            this.f9661m = str;
        }

        public boolean queryEquals(Query query) {
            if (query == null) {
                return false;
            }
            if (query == this) {
                return true;
            }
            return PoiSearch.m7033b(query.f9649a, this.f9649a) && PoiSearch.m7033b(query.f9650b, this.f9650b) && PoiSearch.m7033b(query.f9654f, this.f9654f) && PoiSearch.m7033b(query.f9651c, this.f9651c) && PoiSearch.m7033b(query.f9661m, this.f9661m) && PoiSearch.m7033b(query.f9657i, this.f9657i) && query.f9655g == this.f9655g && query.f9653e == this.f9653e && query.f9658j == this.f9658j && query.f9660l == this.f9660l;
        }

        public int hashCode() {
            String str = this.f9650b;
            int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
            String str2 = this.f9651c;
            int iHashCode2 = (((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.f9655g ? 1231 : 1237)) * 31) + (this.f9656h ? 1231 : 1237)) * 31;
            String str3 = this.f9654f;
            int iHashCode3 = (((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.f9652d) * 31) + this.f9653e) * 31;
            String str4 = this.f9649a;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.f9657i;
            return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Query query = (Query) obj;
            String str = this.f9650b;
            if (str == null) {
                if (query.f9650b != null) {
                    return false;
                }
            } else if (!str.equals(query.f9650b)) {
                return false;
            }
            String str2 = this.f9651c;
            if (str2 == null) {
                if (query.f9651c != null) {
                    return false;
                }
            } else if (!str2.equals(query.f9651c)) {
                return false;
            }
            String str3 = this.f9654f;
            if (str3 == null) {
                if (query.f9654f != null) {
                    return false;
                }
            } else if (!str3.equals(query.f9654f)) {
                return false;
            }
            if (this.f9652d != query.f9652d || this.f9653e != query.f9653e) {
                return false;
            }
            String str4 = this.f9649a;
            if (str4 == null) {
                if (query.f9649a != null) {
                    return false;
                }
            } else if (!str4.equals(query.f9649a)) {
                return false;
            }
            String str5 = this.f9657i;
            if (str5 == null) {
                if (query.f9657i != null) {
                    return false;
                }
            } else if (!str5.equals(query.f9657i)) {
                return false;
            }
            if (this.f9655g != query.f9655g || this.f9656h != query.f9656h || this.f9660l != query.f9660l) {
                return false;
            }
            String str6 = this.f9661m;
            if (str6 == null) {
                if (query.f9661m != null) {
                    return false;
                }
            } else if (!str6.equals(query.f9661m)) {
                return false;
            }
            return true;
        }

        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public Query m86957clone() {
            try {
                super.clone();
            } catch (CloneNotSupportedException e) {
                C4249j.m6618a(e, "PoiSearch", "queryclone");
            }
            Query query = new Query(this.f9649a, this.f9650b, this.f9651c);
            query.setPageNum(this.f9652d);
            query.setPageSize(this.f9653e);
            query.setQueryLanguage(this.f9654f);
            query.setCityLimit(this.f9655g);
            query.requireSubPois(this.f9656h);
            query.setBuilding(this.f9657i);
            query.setLocation(this.f9659k);
            query.setDistanceSort(this.f9658j);
            query.setSpecial(this.f9660l);
            query.setExtensions(this.f9661m);
            return query;
        }
    }

    public static class SearchBound implements Cloneable {
        public static final String BOUND_SHAPE = "Bound";
        public static final String ELLIPSE_SHAPE = "Ellipse";
        public static final String POLYGON_SHAPE = "Polygon";
        public static final String RECTANGLE_SHAPE = "Rectangle";

        /* JADX INFO: renamed from: a */
        private LatLonPoint f9662a;

        /* JADX INFO: renamed from: b */
        private LatLonPoint f9663b;

        /* JADX INFO: renamed from: c */
        private int f9664c;

        /* JADX INFO: renamed from: d */
        private LatLonPoint f9665d;

        /* JADX INFO: renamed from: e */
        private String f9666e;

        /* JADX INFO: renamed from: f */
        private boolean f9667f;

        /* JADX INFO: renamed from: g */
        private List<LatLonPoint> f9668g;

        public SearchBound(LatLonPoint latLonPoint, int i) {
            this.f9667f = true;
            this.f9666e = "Bound";
            this.f9664c = i;
            this.f9665d = latLonPoint;
        }

        public SearchBound(LatLonPoint latLonPoint, int i, boolean z) {
            this.f9666e = "Bound";
            this.f9664c = i;
            this.f9665d = latLonPoint;
            this.f9667f = z;
        }

        public SearchBound(LatLonPoint latLonPoint, LatLonPoint latLonPoint2) {
            this.f9664c = 1500;
            this.f9667f = true;
            this.f9666e = "Rectangle";
            m7035a(latLonPoint, latLonPoint2);
        }

        public SearchBound(List<LatLonPoint> list) {
            this.f9664c = 1500;
            this.f9667f = true;
            this.f9666e = "Polygon";
            this.f9668g = list;
        }

        private SearchBound(LatLonPoint latLonPoint, LatLonPoint latLonPoint2, int i, LatLonPoint latLonPoint3, String str, List<LatLonPoint> list, boolean z) {
            this.f9662a = latLonPoint;
            this.f9663b = latLonPoint2;
            this.f9664c = i;
            this.f9665d = latLonPoint3;
            this.f9666e = str;
            this.f9668g = list;
            this.f9667f = z;
        }

        /* JADX INFO: renamed from: a */
        private void m7035a(LatLonPoint latLonPoint, LatLonPoint latLonPoint2) {
            this.f9662a = latLonPoint;
            this.f9663b = latLonPoint2;
            if (latLonPoint.getLatitude() >= this.f9663b.getLatitude() || this.f9662a.getLongitude() >= this.f9663b.getLongitude()) {
                new IllegalArgumentException("invalid rect ").printStackTrace();
            }
            this.f9665d = new LatLonPoint((this.f9662a.getLatitude() + this.f9663b.getLatitude()) / 2.0d, (this.f9662a.getLongitude() + this.f9663b.getLongitude()) / 2.0d);
        }

        public LatLonPoint getLowerLeft() {
            return this.f9662a;
        }

        public LatLonPoint getUpperRight() {
            return this.f9663b;
        }

        public LatLonPoint getCenter() {
            return this.f9665d;
        }

        public int getRange() {
            return this.f9664c;
        }

        public String getShape() {
            return this.f9666e;
        }

        public boolean isDistanceSort() {
            return this.f9667f;
        }

        public List<LatLonPoint> getPolyGonList() {
            return this.f9668g;
        }

        public int hashCode() {
            LatLonPoint latLonPoint = this.f9665d;
            int iHashCode = ((((latLonPoint == null ? 0 : latLonPoint.hashCode()) + 31) * 31) + (this.f9667f ? 1231 : 1237)) * 31;
            LatLonPoint latLonPoint2 = this.f9662a;
            int iHashCode2 = (iHashCode + (latLonPoint2 == null ? 0 : latLonPoint2.hashCode())) * 31;
            LatLonPoint latLonPoint3 = this.f9663b;
            int iHashCode3 = (iHashCode2 + (latLonPoint3 == null ? 0 : latLonPoint3.hashCode())) * 31;
            List<LatLonPoint> list = this.f9668g;
            int iHashCode4 = (((iHashCode3 + (list == null ? 0 : list.hashCode())) * 31) + this.f9664c) * 31;
            String str = this.f9666e;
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
            LatLonPoint latLonPoint = this.f9665d;
            if (latLonPoint == null) {
                if (searchBound.f9665d != null) {
                    return false;
                }
            } else if (!latLonPoint.equals(searchBound.f9665d)) {
                return false;
            }
            if (this.f9667f != searchBound.f9667f) {
                return false;
            }
            LatLonPoint latLonPoint2 = this.f9662a;
            if (latLonPoint2 == null) {
                if (searchBound.f9662a != null) {
                    return false;
                }
            } else if (!latLonPoint2.equals(searchBound.f9662a)) {
                return false;
            }
            LatLonPoint latLonPoint3 = this.f9663b;
            if (latLonPoint3 == null) {
                if (searchBound.f9663b != null) {
                    return false;
                }
            } else if (!latLonPoint3.equals(searchBound.f9663b)) {
                return false;
            }
            List<LatLonPoint> list = this.f9668g;
            if (list == null) {
                if (searchBound.f9668g != null) {
                    return false;
                }
            } else if (!list.equals(searchBound.f9668g)) {
                return false;
            }
            if (this.f9664c != searchBound.f9664c) {
                return false;
            }
            String str = this.f9666e;
            if (str == null) {
                if (searchBound.f9666e != null) {
                    return false;
                }
            } else if (!str.equals(searchBound.f9666e)) {
                return false;
            }
            return true;
        }

        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public SearchBound m86958clone() {
            try {
                super.clone();
            } catch (CloneNotSupportedException e) {
                C4249j.m6618a(e, "PoiSearch", "SearchBoundClone");
            }
            return new SearchBound(this.f9662a, this.f9663b, this.f9664c, this.f9665d, this.f9666e, this.f9668g, this.f9667f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static boolean m7033b(String str, String str2) {
        if (str == null && str2 == null) {
            return true;
        }
        if (str == null || str2 == null) {
            return false;
        }
        return str.equals(str2);
    }
}
