package com.amap.api.services.share;

import android.content.Context;
import com.amap.api.col.p094s.C4158bo;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.core.LatLonSharePoint;
import com.amap.api.services.core.PoiItem;
import com.amap.api.services.interfaces.IShareSearch;

/* JADX INFO: loaded from: classes2.dex */
public class ShareSearch {
    public static final int BusComfortable = 4;
    public static final int BusDefault = 0;
    public static final int BusLeaseChange = 2;
    public static final int BusLeaseWalk = 3;
    public static final int BusNoSubway = 5;
    public static final int BusSaveMoney = 1;
    public static final int DrivingAvoidCongestion = 4;
    public static final int DrivingDefault = 0;
    public static final int DrivingNoHighWay = 3;
    public static final int DrivingNoHighWayAvoidCongestion = 6;
    public static final int DrivingNoHighWaySaveMoney = 5;
    public static final int DrivingNoHighWaySaveMoneyAvoidCongestion = 8;
    public static final int DrivingSaveMoney = 1;
    public static final int DrivingSaveMoneyAvoidCongestion = 7;
    public static final int DrivingShortDistance = 2;
    public static final int NaviAvoidCongestion = 4;
    public static final int NaviDefault = 0;
    public static final int NaviNoHighWay = 3;
    public static final int NaviNoHighWayAvoidCongestion = 6;
    public static final int NaviNoHighWaySaveMoney = 5;
    public static final int NaviNoHighWaySaveMoneyAvoidCongestion = 8;
    public static final int NaviSaveMoney = 1;
    public static final int NaviSaveMoneyAvoidCongestion = 7;
    public static final int NaviShortDistance = 2;

    /* JADX INFO: renamed from: a */
    private IShareSearch f10089a;

    public interface OnShareSearchListener {
        void onBusRouteShareUrlSearched(String str, int i);

        void onDrivingRouteShareUrlSearched(String str, int i);

        void onLocationShareUrlSearched(String str, int i);

        void onNaviShareUrlSearched(String str, int i);

        void onPoiShareUrlSearched(String str, int i);

        void onWalkRouteShareUrlSearched(String str, int i);
    }

    public ShareSearch(Context context) throws AMapException {
        if (this.f10089a == null) {
            try {
                this.f10089a = new C4158bo(context);
            } catch (Exception e) {
                e.printStackTrace();
                if (e instanceof AMapException) {
                    throw ((AMapException) e);
                }
            }
        }
    }

    public void setOnShareSearchListener(OnShareSearchListener onShareSearchListener) {
        IShareSearch iShareSearch = this.f10089a;
        if (iShareSearch != null) {
            iShareSearch.setOnShareSearchListener(onShareSearchListener);
        }
    }

    public void searchPoiShareUrlAsyn(PoiItem poiItem) {
        IShareSearch iShareSearch = this.f10089a;
        if (iShareSearch != null) {
            iShareSearch.searchPoiShareUrlAsyn(poiItem);
        }
    }

    public void searchBusRouteShareUrlAsyn(ShareBusRouteQuery shareBusRouteQuery) {
        IShareSearch iShareSearch = this.f10089a;
        if (iShareSearch != null) {
            iShareSearch.searchBusRouteShareUrlAsyn(shareBusRouteQuery);
        }
    }

    public void searchWalkRouteShareUrlAsyn(ShareWalkRouteQuery shareWalkRouteQuery) {
        IShareSearch iShareSearch = this.f10089a;
        if (iShareSearch != null) {
            iShareSearch.searchWalkRouteShareUrlAsyn(shareWalkRouteQuery);
        }
    }

    public void searchDrivingRouteShareUrlAsyn(ShareDrivingRouteQuery shareDrivingRouteQuery) {
        IShareSearch iShareSearch = this.f10089a;
        if (iShareSearch != null) {
            iShareSearch.searchDrivingRouteShareUrlAsyn(shareDrivingRouteQuery);
        }
    }

    public void searchNaviShareUrlAsyn(ShareNaviQuery shareNaviQuery) {
        IShareSearch iShareSearch = this.f10089a;
        if (iShareSearch != null) {
            iShareSearch.searchNaviShareUrlAsyn(shareNaviQuery);
        }
    }

    public void searchLocationShareUrlAsyn(LatLonSharePoint latLonSharePoint) {
        IShareSearch iShareSearch = this.f10089a;
        if (iShareSearch != null) {
            iShareSearch.searchLocationShareUrlAsyn(latLonSharePoint);
        }
    }

    public String searchPoiShareUrl(PoiItem poiItem) throws AMapException {
        IShareSearch iShareSearch = this.f10089a;
        if (iShareSearch == null) {
            return null;
        }
        iShareSearch.searchPoiShareUrl(poiItem);
        return null;
    }

    public String searchNaviShareUrl(ShareNaviQuery shareNaviQuery) throws AMapException {
        IShareSearch iShareSearch = this.f10089a;
        if (iShareSearch == null) {
            return null;
        }
        iShareSearch.searchNaviShareUrl(shareNaviQuery);
        return null;
    }

    public String searchLocationShareUrl(LatLonSharePoint latLonSharePoint) throws AMapException {
        IShareSearch iShareSearch = this.f10089a;
        if (iShareSearch == null) {
            return null;
        }
        iShareSearch.searchLocationShareUrl(latLonSharePoint);
        return null;
    }

    public String searchBusRouteShareUrl(ShareBusRouteQuery shareBusRouteQuery) throws AMapException {
        IShareSearch iShareSearch = this.f10089a;
        if (iShareSearch == null) {
            return null;
        }
        iShareSearch.searchBusRouteShareUrl(shareBusRouteQuery);
        return null;
    }

    public String searchDrivingRouteShareUrl(ShareDrivingRouteQuery shareDrivingRouteQuery) throws AMapException {
        IShareSearch iShareSearch = this.f10089a;
        if (iShareSearch == null) {
            return null;
        }
        iShareSearch.searchDrivingRouteShareUrl(shareDrivingRouteQuery);
        return null;
    }

    public String searchWalkRouteShareUrl(ShareWalkRouteQuery shareWalkRouteQuery) throws AMapException {
        IShareSearch iShareSearch = this.f10089a;
        if (iShareSearch == null) {
            return null;
        }
        iShareSearch.searchWalkRouteShareUrl(shareWalkRouteQuery);
        return null;
    }

    public static class ShareNaviQuery {

        /* JADX INFO: renamed from: a */
        private ShareFromAndTo f10098a;

        /* JADX INFO: renamed from: b */
        private int f10099b;

        public ShareNaviQuery(ShareFromAndTo shareFromAndTo, int i) {
            this.f10098a = shareFromAndTo;
            this.f10099b = i;
        }

        public ShareFromAndTo getFromAndTo() {
            return this.f10098a;
        }

        public int getNaviMode() {
            return this.f10099b;
        }
    }

    public static class ShareWalkRouteQuery {

        /* JADX INFO: renamed from: a */
        private ShareFromAndTo f10100a;

        /* JADX INFO: renamed from: b */
        private int f10101b;

        public ShareWalkRouteQuery(ShareFromAndTo shareFromAndTo, int i) {
            this.f10100a = shareFromAndTo;
            this.f10101b = i;
        }

        public int getWalkMode() {
            return this.f10101b;
        }

        public ShareFromAndTo getShareFromAndTo() {
            return this.f10100a;
        }
    }

    public static class ShareDrivingRouteQuery {

        /* JADX INFO: renamed from: a */
        private ShareFromAndTo f10092a;

        /* JADX INFO: renamed from: b */
        private int f10093b;

        public ShareDrivingRouteQuery(ShareFromAndTo shareFromAndTo, int i) {
            this.f10092a = shareFromAndTo;
            this.f10093b = i;
        }

        public int getDrivingMode() {
            return this.f10093b;
        }

        public ShareFromAndTo getShareFromAndTo() {
            return this.f10092a;
        }
    }

    public static class ShareBusRouteQuery {

        /* JADX INFO: renamed from: a */
        private ShareFromAndTo f10090a;

        /* JADX INFO: renamed from: b */
        private int f10091b;

        public ShareBusRouteQuery(ShareFromAndTo shareFromAndTo, int i) {
            this.f10090a = shareFromAndTo;
            this.f10091b = i;
        }

        public int getBusMode() {
            return this.f10091b;
        }

        public ShareFromAndTo getShareFromAndTo() {
            return this.f10090a;
        }
    }

    public static class ShareFromAndTo {

        /* JADX INFO: renamed from: a */
        private LatLonPoint f10094a;

        /* JADX INFO: renamed from: b */
        private LatLonPoint f10095b;

        /* JADX INFO: renamed from: c */
        private String f10096c = "起点";

        /* JADX INFO: renamed from: d */
        private String f10097d = "终点";

        public ShareFromAndTo(LatLonPoint latLonPoint, LatLonPoint latLonPoint2) {
            this.f10094a = latLonPoint;
            this.f10095b = latLonPoint2;
        }

        public void setFromName(String str) {
            this.f10096c = str;
        }

        public void setToName(String str) {
            this.f10097d = str;
        }

        public LatLonPoint getFrom() {
            return this.f10094a;
        }

        public LatLonPoint getTo() {
            return this.f10095b;
        }

        public String getFromName() {
            return this.f10096c;
        }

        public String getToName() {
            return this.f10097d;
        }
    }
}
