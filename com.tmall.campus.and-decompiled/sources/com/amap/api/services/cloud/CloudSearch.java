package com.amap.api.services.cloud;

import android.content.Context;
import com.amap.api.col.p094s.C4120ad;
import com.amap.api.col.p094s.C4147bd;
import com.amap.api.col.p094s.C4249j;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.interfaces.ICloudSearch;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class CloudSearch {

    /* JADX INFO: renamed from: a */
    private ICloudSearch f9417a;

    public interface OnCloudSearchListener {
        void onCloudItemDetailSearched(CloudItemDetail cloudItemDetail, int i);

        void onCloudSearched(CloudResult cloudResult, int i);
    }

    public CloudSearch(Context context) throws AMapException {
        if (this.f9417a == null) {
            try {
                this.f9417a = new C4147bd(context);
            } catch (Exception e) {
                e.printStackTrace();
                if (e instanceof AMapException) {
                    throw ((AMapException) e);
                }
            }
        }
    }

    public void setOnCloudSearchListener(OnCloudSearchListener onCloudSearchListener) {
        ICloudSearch iCloudSearch = this.f9417a;
        if (iCloudSearch != null) {
            iCloudSearch.setOnCloudSearchListener(onCloudSearchListener);
        }
    }

    public void searchCloudAsyn(Query query) {
        ICloudSearch iCloudSearch = this.f9417a;
        if (iCloudSearch != null) {
            iCloudSearch.searchCloudAsyn(query);
        }
    }

    public void searchCloudDetailAsyn(String str, String str2) {
        ICloudSearch iCloudSearch = this.f9417a;
        if (iCloudSearch != null) {
            iCloudSearch.searchCloudDetailAsyn(str, str2);
        }
    }

    public static class Query implements Cloneable {

        /* JADX INFO: renamed from: a */
        private String f9418a;

        /* JADX INFO: renamed from: d */
        private String f9421d;

        /* JADX INFO: renamed from: e */
        private SearchBound f9422e;

        /* JADX INFO: renamed from: f */
        private Sortingrules f9423f;

        /* JADX INFO: renamed from: b */
        private int f9419b = 1;

        /* JADX INFO: renamed from: c */
        private int f9420c = 20;

        /* JADX INFO: renamed from: g */
        private ArrayList<C4120ad> f9424g = new ArrayList<>();

        /* JADX INFO: renamed from: h */
        private List<String> f9425h = new ArrayList();

        public Query(String str, String str2, SearchBound searchBound) throws AMapException {
            if (C4249j.m6619a(str) || searchBound == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            this.f9421d = str;
            this.f9418a = str2;
            this.f9422e = searchBound;
        }

        private Query() {
        }

        public String getQueryString() {
            return this.f9418a;
        }

        public void setTableID(String str) {
            this.f9421d = str;
        }

        public String getTableID() {
            return this.f9421d;
        }

        public int getPageNum() {
            return this.f9419b;
        }

        public void setPageNum(int i) {
            this.f9419b = i;
        }

        public void setPageSize(int i) {
            if (i <= 0) {
                this.f9420c = 20;
            } else if (i > 100) {
                this.f9420c = 100;
            } else {
                this.f9420c = i;
            }
        }

        public int getPageSize() {
            return this.f9420c;
        }

        public void setBound(SearchBound searchBound) {
            this.f9422e = searchBound;
        }

        public SearchBound getBound() {
            return this.f9422e;
        }

        public void addFilterString(String str, String str2) {
            if (str == null || str2 == null) {
                return;
            }
            this.f9425h.add(str + str2);
        }

        public String getFilterString() {
            StringBuffer stringBuffer = new StringBuffer();
            try {
                int size = this.f9425h.size();
                for (int i = 0; i < size; i++) {
                    stringBuffer.append(this.f9425h.get(i));
                    if (i != size - 1) {
                        stringBuffer.append("&&");
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            return stringBuffer.toString();
        }

        public void addFilterNum(String str, String str2, String str3) {
            this.f9424g.add(new C4120ad(str, str2, str3));
        }

        /* JADX INFO: renamed from: a */
        private ArrayList<C4120ad> m6989a() {
            if (this.f9424g == null) {
                return null;
            }
            ArrayList<C4120ad> arrayList = new ArrayList<>();
            arrayList.addAll(this.f9424g);
            return arrayList;
        }

        /* JADX INFO: renamed from: b */
        private ArrayList<String> m6992b() {
            if (this.f9425h == null) {
                return null;
            }
            ArrayList<String> arrayList = new ArrayList<>();
            arrayList.addAll(this.f9425h);
            return arrayList;
        }

        public String getFilterNumString() {
            StringBuffer stringBuffer = new StringBuffer();
            try {
                int size = this.f9424g.size();
                for (int i = 0; i < size; i++) {
                    C4120ad c4120ad = this.f9424g.get(i);
                    stringBuffer.append(c4120ad.m5720a());
                    stringBuffer.append(">=");
                    stringBuffer.append(c4120ad.m5721b());
                    stringBuffer.append("&&");
                    stringBuffer.append(c4120ad.m5720a());
                    stringBuffer.append("<=");
                    stringBuffer.append(c4120ad.m5722c());
                    if (i != size - 1) {
                        stringBuffer.append("&&");
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            return stringBuffer.toString();
        }

        public void setSortingrules(Sortingrules sortingrules) {
            this.f9423f = sortingrules;
        }

        public Sortingrules getSortingrules() {
            return this.f9423f;
        }

        /* JADX INFO: renamed from: a */
        private static boolean m6990a(SearchBound searchBound, SearchBound searchBound2) {
            if (searchBound == null && searchBound2 == null) {
                return true;
            }
            if (searchBound == null || searchBound2 == null) {
                return false;
            }
            return searchBound.equals(searchBound2);
        }

        /* JADX INFO: renamed from: a */
        private static boolean m6991a(Sortingrules sortingrules, Sortingrules sortingrules2) {
            if (sortingrules == null && sortingrules2 == null) {
                return true;
            }
            if (sortingrules == null || sortingrules2 == null) {
                return false;
            }
            return sortingrules.equals(sortingrules2);
        }

        public boolean queryEquals(Query query) {
            if (query == null) {
                return false;
            }
            if (query == this) {
                return true;
            }
            return CloudSearch.m6988b(query.f9418a, this.f9418a) && CloudSearch.m6988b(query.getTableID(), getTableID()) && CloudSearch.m6988b(query.getFilterString(), getFilterString()) && CloudSearch.m6988b(query.getFilterNumString(), getFilterNumString()) && query.f9420c == this.f9420c && m6990a(query.getBound(), getBound()) && m6991a(query.getSortingrules(), getSortingrules());
        }

        public int hashCode() {
            ArrayList<C4120ad> arrayList = this.f9424g;
            int iHashCode = ((arrayList == null ? 0 : arrayList.hashCode()) + 31) * 31;
            List<String> list = this.f9425h;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            SearchBound searchBound = this.f9422e;
            int iHashCode3 = (((((iHashCode2 + (searchBound == null ? 0 : searchBound.hashCode())) * 31) + this.f9419b) * 31) + this.f9420c) * 31;
            String str = this.f9418a;
            int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
            Sortingrules sortingrules = this.f9423f;
            int iHashCode5 = (iHashCode4 + (sortingrules == null ? 0 : sortingrules.hashCode())) * 31;
            String str2 = this.f9421d;
            return iHashCode5 + (str2 != null ? str2.hashCode() : 0);
        }

        public boolean equals(Object obj) {
            if (obj != null && (obj instanceof Query)) {
                if (obj == this) {
                    return true;
                }
                Query query = (Query) obj;
                if (queryEquals(query) && query.f9419b == this.f9419b) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public Query m86954clone() {
            Query query;
            AMapException e;
            try {
                super.clone();
            } catch (CloneNotSupportedException e2) {
                e2.printStackTrace();
            }
            try {
                query = new Query(this.f9421d, this.f9418a, this.f9422e);
                try {
                    query.setPageNum(this.f9419b);
                    query.setPageSize(this.f9420c);
                    query.setSortingrules(getSortingrules());
                    query.f9424g = m6989a();
                    query.f9425h = m6992b();
                } catch (AMapException e3) {
                    e = e3;
                    e.printStackTrace();
                }
            } catch (AMapException e4) {
                query = null;
                e = e4;
            }
            return query == null ? new Query() : query;
        }
    }

    public static class Sortingrules {
        public static final int DISTANCE = 1;
        public static final int WEIGHT = 0;

        /* JADX INFO: renamed from: a */
        private int f9433a;

        /* JADX INFO: renamed from: b */
        private String f9434b;

        /* JADX INFO: renamed from: c */
        private boolean f9435c;

        public Sortingrules(String str, boolean z) {
            this.f9433a = 0;
            this.f9434b = str;
            this.f9435c = z;
        }

        public Sortingrules(int i) {
            this.f9435c = true;
            this.f9433a = i;
        }

        public String toString() {
            if (C4249j.m6619a(this.f9434b)) {
                int i = this.f9433a;
                if (i == 0) {
                    return "_weight:desc";
                }
                if (i != 1) {
                    return "";
                }
                return "_distance:asc";
            }
            if (this.f9435c) {
                return this.f9434b + ":asc";
            }
            return this.f9434b + ":desc";
        }

        public int hashCode() {
            int i = ((this.f9435c ? 1231 : 1237) + 31) * 31;
            String str = this.f9434b;
            return ((i + (str == null ? 0 : str.hashCode())) * 31) + this.f9433a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Sortingrules sortingrules = (Sortingrules) obj;
            if (this.f9435c != sortingrules.f9435c) {
                return false;
            }
            String str = this.f9434b;
            if (str == null) {
                if (sortingrules.f9434b != null) {
                    return false;
                }
            } else if (!str.equals(sortingrules.f9434b)) {
                return false;
            }
            return this.f9433a == sortingrules.f9433a;
        }
    }

    public static class SearchBound implements Cloneable {
        public static final String BOUND_SHAPE = "Bound";
        public static final String LOCAL_SHAPE = "Local";
        public static final String POLYGON_SHAPE = "Polygon";
        public static final String RECTANGLE_SHAPE = "Rectangle";

        /* JADX INFO: renamed from: a */
        private LatLonPoint f9426a;

        /* JADX INFO: renamed from: b */
        private LatLonPoint f9427b;

        /* JADX INFO: renamed from: c */
        private int f9428c;

        /* JADX INFO: renamed from: d */
        private LatLonPoint f9429d;

        /* JADX INFO: renamed from: e */
        private String f9430e;

        /* JADX INFO: renamed from: f */
        private List<LatLonPoint> f9431f;

        /* JADX INFO: renamed from: g */
        private String f9432g;

        public SearchBound(LatLonPoint latLonPoint, int i) {
            this.f9430e = "Bound";
            this.f9428c = i;
            this.f9429d = latLonPoint;
        }

        public SearchBound(LatLonPoint latLonPoint, LatLonPoint latLonPoint2) {
            this.f9430e = "Rectangle";
            if (m6994a(latLonPoint, latLonPoint2)) {
                return;
            }
            new IllegalArgumentException("invalid rect ").printStackTrace();
        }

        public SearchBound(List<LatLonPoint> list) {
            this.f9430e = "Polygon";
            this.f9431f = list;
        }

        public SearchBound(String str) {
            this.f9430e = LOCAL_SHAPE;
            this.f9432g = str;
        }

        /* JADX INFO: renamed from: a */
        private boolean m6994a(LatLonPoint latLonPoint, LatLonPoint latLonPoint2) {
            this.f9426a = latLonPoint;
            this.f9427b = latLonPoint2;
            return latLonPoint != null && latLonPoint2 != null && latLonPoint.getLatitude() < this.f9427b.getLatitude() && this.f9426a.getLongitude() < this.f9427b.getLongitude();
        }

        public LatLonPoint getLowerLeft() {
            return this.f9426a;
        }

        public LatLonPoint getUpperRight() {
            return this.f9427b;
        }

        public LatLonPoint getCenter() {
            return this.f9429d;
        }

        public int getRange() {
            return this.f9428c;
        }

        public String getShape() {
            return this.f9430e;
        }

        public String getCity() {
            return this.f9432g;
        }

        public List<LatLonPoint> getPolyGonList() {
            return this.f9431f;
        }

        /* JADX INFO: renamed from: a */
        private static boolean m6995a(List<LatLonPoint> list, List<LatLonPoint> list2) {
            if (list == null && list2 == null) {
                return true;
            }
            if (list == null || list2 == null || list.size() != list2.size()) {
                return false;
            }
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (!list.get(i).equals(list2.get(i))) {
                    return false;
                }
            }
            return true;
        }

        public int hashCode() {
            LatLonPoint latLonPoint = this.f9429d;
            int iHashCode = ((latLonPoint == null ? 0 : latLonPoint.hashCode()) + 31) * 31;
            LatLonPoint latLonPoint2 = this.f9426a;
            int iHashCode2 = (iHashCode + (latLonPoint2 == null ? 0 : latLonPoint2.hashCode())) * 31;
            LatLonPoint latLonPoint3 = this.f9427b;
            int iHashCode3 = (iHashCode2 + (latLonPoint3 == null ? 0 : latLonPoint3.hashCode())) * 31;
            List<LatLonPoint> list = this.f9431f;
            int iHashCode4 = (((iHashCode3 + (list == null ? 0 : list.hashCode())) * 31) + this.f9428c) * 31;
            String str = this.f9430e;
            int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f9432g;
            return iHashCode5 + (str2 != null ? str2.hashCode() : 0);
        }

        public boolean equals(Object obj) {
            if (obj != null && (obj instanceof SearchBound)) {
                SearchBound searchBound = (SearchBound) obj;
                if (!getShape().equalsIgnoreCase(searchBound.getShape())) {
                    return false;
                }
                if (getShape().equals("Bound")) {
                    return searchBound.f9429d.equals(this.f9429d) && searchBound.f9428c == this.f9428c;
                }
                if (getShape().equals("Polygon")) {
                    return m6995a(searchBound.f9431f, this.f9431f);
                }
                if (getShape().equals(LOCAL_SHAPE)) {
                    return searchBound.f9432g.equals(this.f9432g);
                }
                if (searchBound.f9426a.equals(this.f9426a) && searchBound.f9427b.equals(this.f9427b)) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: a */
        private List<LatLonPoint> m6993a() {
            if (this.f9431f == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (LatLonPoint latLonPoint : this.f9431f) {
                arrayList.add(new LatLonPoint(latLonPoint.getLatitude(), latLonPoint.getLongitude()));
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public SearchBound m86955clone() {
            try {
                super.clone();
            } catch (CloneNotSupportedException e) {
                e.printStackTrace();
            }
            if (getShape().equals("Bound")) {
                return new SearchBound(this.f9429d, this.f9428c);
            }
            if (getShape().equals("Polygon")) {
                return new SearchBound(m6993a());
            }
            if (getShape().equals(LOCAL_SHAPE)) {
                return new SearchBound(this.f9432g);
            }
            return new SearchBound(this.f9426a, this.f9427b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static boolean m6988b(String str, String str2) {
        if (str == null && str2 == null) {
            return true;
        }
        if (str == null || str2 == null) {
            return false;
        }
        return str.equals(str2);
    }
}
