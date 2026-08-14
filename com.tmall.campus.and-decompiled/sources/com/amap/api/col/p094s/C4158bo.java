package com.amap.api.col.p094s;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import com.amap.api.col.p094s.C4171ca;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.core.LatLonSharePoint;
import com.amap.api.services.core.PoiItem;
import com.amap.api.services.interfaces.IShareSearch;
import com.amap.api.services.share.ShareSearch;

/* JADX INFO: renamed from: com.amap.api.col.s.bo */
/* JADX INFO: compiled from: ShareSearchCore.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4158bo implements IShareSearch {

    /* JADX INFO: renamed from: b */
    public static String f8287b = "http://wb.amap.com/?r=%f,%f,%s,%f,%f,%s,%d,%d,%d,%s,%s,%s&sourceapplication=openapi/0";

    /* JADX INFO: renamed from: c */
    public static String f8288c = "http://wb.amap.com/?q=%f,%f,%s&sourceapplication=openapi/0";

    /* JADX INFO: renamed from: d */
    public static String f8289d = "http://wb.amap.com/?n=%f,%f,%f,%f,%d&sourceapplication=openapi/0";

    /* JADX INFO: renamed from: e */
    public static String f8290e = "http://wb.amap.com/?p=%s,%f,%f,%s,%s&sourceapplication=openapi/0";

    /* JADX INFO: renamed from: f */
    public static final String f8291f = "";

    /* JADX INFO: renamed from: a */
    public Context f8292a;

    /* JADX INFO: renamed from: g */
    public ShareSearch.OnShareSearchListener f8293g;

    public C4158bo(Context context) throws AMapException {
        C4172cb c4172cbM6099a = C4171ca.m6099a(context, C4248i.m6603a(false));
        if (c4172cbM6099a.f8524a != C4171ca.c.SuccessCode) {
            String str = c4172cbM6099a.f8525b;
            throw new AMapException(str, 1, str, c4172cbM6099a.f8524a.m6124a());
        }
        this.f8292a = context;
    }

    @Override // com.amap.api.services.interfaces.IShareSearch
    public final void setOnShareSearchListener(ShareSearch.OnShareSearchListener onShareSearchListener) {
        this.f8293g = onShareSearchListener;
    }

    @Override // com.amap.api.services.interfaces.IShareSearch
    public final void searchPoiShareUrlAsyn(final PoiItem poiItem) {
        try {
            C4136at.m5798a().m5800a(new Runnable() { // from class: com.amap.api.col.s.bo.1
                @Override // java.lang.Runnable
                public final void run() {
                    if (C4158bo.this.f8293g == null) {
                        return;
                    }
                    Message messageObtainMessage = HandlerC4260u.m6747a().obtainMessage();
                    messageObtainMessage.arg1 = 11;
                    messageObtainMessage.what = 1100;
                    messageObtainMessage.obj = C4158bo.this.f8293g;
                    try {
                        try {
                            String strSearchPoiShareUrl = C4158bo.this.searchPoiShareUrl(poiItem);
                            Bundle bundle = new Bundle();
                            bundle.putString("shareurlkey", strSearchPoiShareUrl);
                            messageObtainMessage.setData(bundle);
                            messageObtainMessage.arg2 = 1000;
                        } catch (AMapException e) {
                            messageObtainMessage.arg2 = e.getErrorCode();
                        }
                    } finally {
                        HandlerC4260u.m6747a().sendMessage(messageObtainMessage);
                    }
                }
            });
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.services.interfaces.IShareSearch
    public final void searchBusRouteShareUrlAsyn(final ShareSearch.ShareBusRouteQuery shareBusRouteQuery) {
        try {
            C4136at.m5798a().m5800a(new Runnable() { // from class: com.amap.api.col.s.bo.2
                @Override // java.lang.Runnable
                public final void run() {
                    if (C4158bo.this.f8293g == null) {
                        return;
                    }
                    Message messageObtainMessage = HandlerC4260u.m6747a().obtainMessage();
                    messageObtainMessage.arg1 = 11;
                    messageObtainMessage.what = 1103;
                    messageObtainMessage.obj = C4158bo.this.f8293g;
                    try {
                        try {
                            String strSearchBusRouteShareUrl = C4158bo.this.searchBusRouteShareUrl(shareBusRouteQuery);
                            Bundle bundle = new Bundle();
                            bundle.putString("shareurlkey", strSearchBusRouteShareUrl);
                            messageObtainMessage.setData(bundle);
                            messageObtainMessage.arg2 = 1000;
                        } catch (AMapException e) {
                            messageObtainMessage.arg2 = e.getErrorCode();
                        }
                    } finally {
                        HandlerC4260u.m6747a().sendMessage(messageObtainMessage);
                    }
                }
            });
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.services.interfaces.IShareSearch
    public final void searchWalkRouteShareUrlAsyn(final ShareSearch.ShareWalkRouteQuery shareWalkRouteQuery) {
        try {
            C4136at.m5798a().m5800a(new Runnable() { // from class: com.amap.api.col.s.bo.3
                @Override // java.lang.Runnable
                public final void run() {
                    if (C4158bo.this.f8293g == null) {
                        return;
                    }
                    Message messageObtainMessage = HandlerC4260u.m6747a().obtainMessage();
                    messageObtainMessage.arg1 = 11;
                    messageObtainMessage.what = 1105;
                    messageObtainMessage.obj = C4158bo.this.f8293g;
                    try {
                        try {
                            String strSearchWalkRouteShareUrl = C4158bo.this.searchWalkRouteShareUrl(shareWalkRouteQuery);
                            Bundle bundle = new Bundle();
                            bundle.putString("shareurlkey", strSearchWalkRouteShareUrl);
                            messageObtainMessage.setData(bundle);
                            messageObtainMessage.arg2 = 1000;
                        } catch (AMapException e) {
                            messageObtainMessage.arg2 = e.getErrorCode();
                        }
                    } finally {
                        HandlerC4260u.m6747a().sendMessage(messageObtainMessage);
                    }
                }
            });
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.services.interfaces.IShareSearch
    public final void searchDrivingRouteShareUrlAsyn(final ShareSearch.ShareDrivingRouteQuery shareDrivingRouteQuery) {
        try {
            C4136at.m5798a().m5800a(new Runnable() { // from class: com.amap.api.col.s.bo.4
                @Override // java.lang.Runnable
                public final void run() {
                    if (C4158bo.this.f8293g == null) {
                        return;
                    }
                    Message messageObtainMessage = HandlerC4260u.m6747a().obtainMessage();
                    messageObtainMessage.arg1 = 11;
                    messageObtainMessage.what = 1104;
                    messageObtainMessage.obj = C4158bo.this.f8293g;
                    try {
                        try {
                            String strSearchDrivingRouteShareUrl = C4158bo.this.searchDrivingRouteShareUrl(shareDrivingRouteQuery);
                            Bundle bundle = new Bundle();
                            bundle.putString("shareurlkey", strSearchDrivingRouteShareUrl);
                            messageObtainMessage.setData(bundle);
                            messageObtainMessage.arg2 = 1000;
                        } catch (AMapException e) {
                            messageObtainMessage.arg2 = e.getErrorCode();
                        }
                    } finally {
                        HandlerC4260u.m6747a().sendMessage(messageObtainMessage);
                    }
                }
            });
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.services.interfaces.IShareSearch
    public final void searchNaviShareUrlAsyn(final ShareSearch.ShareNaviQuery shareNaviQuery) {
        try {
            C4136at.m5798a().m5800a(new Runnable() { // from class: com.amap.api.col.s.bo.5
                @Override // java.lang.Runnable
                public final void run() {
                    if (C4158bo.this.f8293g == null) {
                        return;
                    }
                    Message messageObtainMessage = HandlerC4260u.m6747a().obtainMessage();
                    messageObtainMessage.arg1 = 11;
                    messageObtainMessage.what = 1102;
                    messageObtainMessage.obj = C4158bo.this.f8293g;
                    try {
                        try {
                            String strSearchNaviShareUrl = C4158bo.this.searchNaviShareUrl(shareNaviQuery);
                            Bundle bundle = new Bundle();
                            bundle.putString("shareurlkey", strSearchNaviShareUrl);
                            messageObtainMessage.setData(bundle);
                            messageObtainMessage.arg2 = 1000;
                        } catch (AMapException e) {
                            messageObtainMessage.arg2 = e.getErrorCode();
                        }
                    } finally {
                        HandlerC4260u.m6747a().sendMessage(messageObtainMessage);
                    }
                }
            });
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.services.interfaces.IShareSearch
    public final void searchLocationShareUrlAsyn(final LatLonSharePoint latLonSharePoint) {
        try {
            C4136at.m5798a().m5800a(new Runnable() { // from class: com.amap.api.col.s.bo.6
                @Override // java.lang.Runnable
                public final void run() {
                    if (C4158bo.this.f8293g == null) {
                        return;
                    }
                    Message messageObtainMessage = HandlerC4260u.m6747a().obtainMessage();
                    messageObtainMessage.arg1 = 11;
                    messageObtainMessage.what = 1101;
                    messageObtainMessage.obj = C4158bo.this.f8293g;
                    try {
                        try {
                            String strSearchLocationShareUrl = C4158bo.this.searchLocationShareUrl(latLonSharePoint);
                            Bundle bundle = new Bundle();
                            bundle.putString("shareurlkey", strSearchLocationShareUrl);
                            messageObtainMessage.setData(bundle);
                            messageObtainMessage.arg2 = 1000;
                        } catch (AMapException e) {
                            messageObtainMessage.arg2 = e.getErrorCode();
                        }
                    } finally {
                        HandlerC4260u.m6747a().sendMessage(messageObtainMessage);
                    }
                }
            });
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.services.interfaces.IShareSearch
    public final String searchPoiShareUrl(PoiItem poiItem) throws AMapException {
        if (poiItem != null) {
            try {
                if (poiItem.getLatLonPoint() != null) {
                    LatLonPoint latLonPoint = poiItem.getLatLonPoint();
                    return new C4133aq(this.f8292a, String.format(f8290e, poiItem.getPoiId(), Double.valueOf(latLonPoint.getLatitude()), Double.valueOf(latLonPoint.getLongitude()), poiItem.getTitle(), poiItem.getSnippet())).m5702b();
                }
            } catch (AMapException e) {
                C4249j.m6618a(e, "ShareSearch", "searchPoiShareUrl");
                throw e;
            }
        }
        throw new AMapException("无效的参数 - IllegalArgumentException");
    }

    @Override // com.amap.api.services.interfaces.IShareSearch
    public final String searchNaviShareUrl(ShareSearch.ShareNaviQuery shareNaviQuery) throws AMapException {
        String str;
        try {
            if (shareNaviQuery == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            ShareSearch.ShareFromAndTo fromAndTo = shareNaviQuery.getFromAndTo();
            if (fromAndTo.getTo() == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            LatLonPoint from = fromAndTo.getFrom();
            LatLonPoint to = fromAndTo.getTo();
            int naviMode = shareNaviQuery.getNaviMode();
            if (fromAndTo.getFrom() == null) {
                str = String.format(f8289d, null, null, Double.valueOf(to.getLatitude()), Double.valueOf(to.getLongitude()), Integer.valueOf(naviMode));
            } else {
                str = String.format(f8289d, Double.valueOf(from.getLatitude()), Double.valueOf(from.getLongitude()), Double.valueOf(to.getLatitude()), Double.valueOf(to.getLongitude()), Integer.valueOf(naviMode));
            }
            return new C4133aq(this.f8292a, str).m5702b();
        } catch (AMapException e) {
            C4249j.m6618a(e, "ShareSearch", "searchNaviShareUrl");
            throw e;
        }
    }

    @Override // com.amap.api.services.interfaces.IShareSearch
    public final String searchLocationShareUrl(LatLonSharePoint latLonSharePoint) throws AMapException {
        try {
            if (latLonSharePoint == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            return new C4133aq(this.f8292a, String.format(f8288c, Double.valueOf(latLonSharePoint.getLatitude()), Double.valueOf(latLonSharePoint.getLongitude()), latLonSharePoint.getSharePointName())).m5702b();
        } catch (AMapException e) {
            C4249j.m6618a(e, "ShareSearch", "searchLocationShareUrl");
            throw e;
        }
    }

    @Override // com.amap.api.services.interfaces.IShareSearch
    public final String searchBusRouteShareUrl(ShareSearch.ShareBusRouteQuery shareBusRouteQuery) throws AMapException {
        try {
            if (shareBusRouteQuery == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            int busMode = shareBusRouteQuery.getBusMode();
            ShareSearch.ShareFromAndTo shareFromAndTo = shareBusRouteQuery.getShareFromAndTo();
            if (shareFromAndTo.getFrom() == null || shareFromAndTo.getTo() == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            LatLonPoint from = shareFromAndTo.getFrom();
            LatLonPoint to = shareFromAndTo.getTo();
            String fromName = shareFromAndTo.getFromName();
            String toName = shareFromAndTo.getToName();
            String str = f8287b;
            String str2 = f8291f;
            return new C4133aq(this.f8292a, String.format(str, Double.valueOf(from.getLatitude()), Double.valueOf(from.getLongitude()), fromName, Double.valueOf(to.getLatitude()), Double.valueOf(to.getLongitude()), toName, Integer.valueOf(busMode), 1, 0, str2, str2, str2)).m5702b();
        } catch (AMapException e) {
            C4249j.m6618a(e, "ShareSearch", "searchBusRouteShareUrl");
            throw e;
        }
    }

    @Override // com.amap.api.services.interfaces.IShareSearch
    public final String searchDrivingRouteShareUrl(ShareSearch.ShareDrivingRouteQuery shareDrivingRouteQuery) throws AMapException {
        try {
            if (shareDrivingRouteQuery == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            int drivingMode = shareDrivingRouteQuery.getDrivingMode();
            ShareSearch.ShareFromAndTo shareFromAndTo = shareDrivingRouteQuery.getShareFromAndTo();
            if (shareFromAndTo.getFrom() == null || shareFromAndTo.getTo() == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            LatLonPoint from = shareFromAndTo.getFrom();
            LatLonPoint to = shareFromAndTo.getTo();
            String fromName = shareFromAndTo.getFromName();
            String toName = shareFromAndTo.getToName();
            String str = f8287b;
            String str2 = f8291f;
            return new C4133aq(this.f8292a, String.format(str, Double.valueOf(from.getLatitude()), Double.valueOf(from.getLongitude()), fromName, Double.valueOf(to.getLatitude()), Double.valueOf(to.getLongitude()), toName, Integer.valueOf(drivingMode), 0, 0, str2, str2, str2)).m5702b();
        } catch (AMapException e) {
            C4249j.m6618a(e, "ShareSearch", "searchDrivingRouteShareUrl");
            throw e;
        }
    }

    @Override // com.amap.api.services.interfaces.IShareSearch
    public final String searchWalkRouteShareUrl(ShareSearch.ShareWalkRouteQuery shareWalkRouteQuery) throws AMapException {
        try {
            if (shareWalkRouteQuery == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            int walkMode = shareWalkRouteQuery.getWalkMode();
            ShareSearch.ShareFromAndTo shareFromAndTo = shareWalkRouteQuery.getShareFromAndTo();
            if (shareFromAndTo.getFrom() == null || shareFromAndTo.getTo() == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            LatLonPoint from = shareFromAndTo.getFrom();
            LatLonPoint to = shareFromAndTo.getTo();
            String fromName = shareFromAndTo.getFromName();
            String toName = shareFromAndTo.getToName();
            String str = f8287b;
            String str2 = f8291f;
            return new C4133aq(this.f8292a, String.format(str, Double.valueOf(from.getLatitude()), Double.valueOf(from.getLongitude()), fromName, Double.valueOf(to.getLatitude()), Double.valueOf(to.getLongitude()), toName, Integer.valueOf(walkMode), 2, 0, str2, str2, str2)).m5702b();
        } catch (AMapException e) {
            C4249j.m6618a(e, "ShareSearch", "searchWalkRouteShareUrl");
            throw e;
        }
    }
}
