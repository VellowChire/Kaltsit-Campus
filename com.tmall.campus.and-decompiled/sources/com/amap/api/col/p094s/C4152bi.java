package com.amap.api.col.p094s;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import com.amap.api.col.p094s.C4171ca;
import com.amap.api.col.p094s.HandlerC4260u;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.interfaces.INearbySearch;
import com.amap.api.services.nearby.NearbySearch;
import com.amap.api.services.nearby.NearbySearchResult;
import com.amap.api.services.nearby.UploadInfo;
import com.amap.api.services.nearby.UploadInfoCallback;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.amap.api.col.s.bi */
/* JADX INFO: compiled from: NearbySearchCore.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4152bi implements INearbySearch {

    /* JADX INFO: renamed from: e */
    public static long f8210e;

    /* JADX INFO: renamed from: b */
    public String f8212b;

    /* JADX INFO: renamed from: c */
    public Context f8213c;

    /* JADX INFO: renamed from: d */
    public HandlerC4260u f8214d;

    /* JADX INFO: renamed from: f */
    public ExecutorService f8215f;

    /* JADX INFO: renamed from: k */
    public UploadInfoCallback f8220k;

    /* JADX INFO: renamed from: l */
    public TimerTask f8221l;

    /* JADX INFO: renamed from: a */
    public List<NearbySearch.NearbyListener> f8211a = new ArrayList();

    /* JADX INFO: renamed from: g */
    public LatLonPoint f8216g = null;

    /* JADX INFO: renamed from: h */
    public String f8217h = null;

    /* JADX INFO: renamed from: i */
    public boolean f8218i = false;

    /* JADX INFO: renamed from: j */
    public Timer f8219j = new Timer();

    public C4152bi(Context context) throws AMapException {
        C4172cb c4172cbM6099a = C4171ca.m6099a(context, C4248i.m6603a(false));
        if (c4172cbM6099a.f8524a != C4171ca.c.SuccessCode) {
            String str = c4172cbM6099a.f8525b;
            throw new AMapException(str, 1, str, c4172cbM6099a.f8524a.m6124a());
        }
        this.f8213c = context.getApplicationContext();
        this.f8214d = HandlerC4260u.m6747a();
    }

    @Override // com.amap.api.services.interfaces.INearbySearch
    public final synchronized void addNearbyListener(NearbySearch.NearbyListener nearbyListener) {
        try {
            this.f8211a.add(nearbyListener);
        } catch (Throwable th) {
            C4249j.m6618a(th, "NearbySearch", "addNearbyListener");
        }
    }

    @Override // com.amap.api.services.interfaces.INearbySearch
    public final synchronized void removeNearbyListener(NearbySearch.NearbyListener nearbyListener) {
        if (nearbyListener == null) {
            return;
        }
        try {
            this.f8211a.remove(nearbyListener);
        } catch (Throwable th) {
            C4249j.m6618a(th, "NearbySearch", "removeNearbyListener");
        }
    }

    @Override // com.amap.api.services.interfaces.INearbySearch
    public final void clearUserInfoAsyn() {
        try {
            C4136at.m5798a().m5800a(new Runnable() { // from class: com.amap.api.col.s.bi.1
                @Override // java.lang.Runnable
                public final void run() {
                    Message messageObtainMessage = C4152bi.this.f8214d.obtainMessage();
                    messageObtainMessage.arg1 = 8;
                    messageObtainMessage.obj = C4152bi.this.f8211a;
                    try {
                        try {
                            C4152bi.this.m5863a();
                            messageObtainMessage.what = 1000;
                            if (C4152bi.this.f8214d == null) {
                                return;
                            }
                        } catch (AMapException e) {
                            messageObtainMessage.what = e.getErrorCode();
                            C4249j.m6618a(e, "NearbySearch", "clearUserInfoAsyn");
                            if (C4152bi.this.f8214d == null) {
                                return;
                            }
                        }
                        C4152bi.this.f8214d.sendMessage(messageObtainMessage);
                    } catch (Throwable th) {
                        if (C4152bi.this.f8214d != null) {
                            C4152bi.this.f8214d.sendMessage(messageObtainMessage);
                        }
                        throw th;
                    }
                }
            });
        } catch (Throwable th) {
            C4249j.m6618a(th, "NearbySearch", "clearUserInfoAsynThrowable");
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m5863a() throws AMapException {
        try {
            if (this.f8218i) {
                throw new AMapException(AMapException.AMAP_CLIENT_UPLOADAUTO_STARTED_ERROR);
            }
            if (!m5858a(this.f8212b)) {
                throw new AMapException(AMapException.AMAP_CLIENT_USERID_ILLEGAL);
            }
            C4258s.m6737a(this.f8213c);
            return new C4261v(this.f8213c, this.f8212b).m5702b().intValue();
        } catch (AMapException e) {
            throw e;
        }
    }

    @Override // com.amap.api.services.interfaces.INearbySearch
    public final void setUserID(String str) {
        this.f8212b = str;
    }

    @Override // com.amap.api.services.interfaces.INearbySearch
    public final synchronized void startUploadNearbyInfoAuto(UploadInfoCallback uploadInfoCallback, int i) {
        TimerTask timerTask;
        if (i < 7000) {
            i = 7000;
        }
        try {
            this.f8220k = uploadInfoCallback;
            if (this.f8218i && (timerTask = this.f8221l) != null) {
                timerTask.cancel();
            }
            this.f8218i = true;
            a aVar = new a(this, (byte) 0);
            this.f8221l = aVar;
            this.f8219j.schedule(aVar, 0L, i);
        } catch (Throwable th) {
            C4249j.m6618a(th, "NearbySearch", "startUploadNearbyInfoAuto");
        }
    }

    @Override // com.amap.api.services.interfaces.INearbySearch
    public final synchronized void stopUploadNearbyInfoAuto() {
        TimerTask timerTask;
        try {
            timerTask = this.f8221l;
        } finally {
        }
        if (timerTask != null) {
            timerTask.cancel();
            this.f8218i = false;
            this.f8221l = null;
        } else {
            this.f8218i = false;
            this.f8221l = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m5864a(UploadInfo uploadInfo) {
        if (this.f8218i) {
            return 2200;
        }
        return m5865b(uploadInfo);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m5858a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return Pattern.compile("^[a-z0-9A-Z_-]{1,32}$").matcher(str).find();
    }

    /* JADX INFO: renamed from: b */
    public final int m5865b(UploadInfo uploadInfo) {
        try {
            C4258s.m6737a(this.f8213c);
            if (uploadInfo == null) {
                return 2202;
            }
            long time = new Date().getTime();
            if (time - f8210e < 6500) {
                return 2203;
            }
            f8210e = time;
            String userID = uploadInfo.getUserID();
            if (!m5858a(userID)) {
                return 2201;
            }
            if (TextUtils.isEmpty(this.f8217h)) {
                this.f8217h = userID;
            }
            if (!userID.equals(this.f8217h)) {
                return 2201;
            }
            LatLonPoint point = uploadInfo.getPoint();
            if (point != null && !point.equals(this.f8216g)) {
                new C4263x(this.f8213c, uploadInfo).m5702b();
                this.f8216g = point.copy();
                return 1000;
            }
            return 2204;
        } catch (AMapException e) {
            return e.getErrorCode();
        } catch (Throwable unused) {
            return 1900;
        }
    }

    @Override // com.amap.api.services.interfaces.INearbySearch
    public final void uploadNearbyInfoAsyn(final UploadInfo uploadInfo) {
        if (this.f8215f == null) {
            this.f8215f = Executors.newSingleThreadExecutor();
        }
        this.f8215f.submit(new Runnable() { // from class: com.amap.api.col.s.bi.2
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    Message messageObtainMessage = C4152bi.this.f8214d.obtainMessage();
                    messageObtainMessage.arg1 = 10;
                    messageObtainMessage.obj = C4152bi.this.f8211a;
                    messageObtainMessage.what = C4152bi.this.m5864a(uploadInfo);
                    C4152bi.this.f8214d.sendMessage(messageObtainMessage);
                } catch (Throwable th) {
                    C4249j.m6618a(th, "NearbySearch", "uploadNearbyInfoAsyn");
                }
            }
        });
    }

    @Override // com.amap.api.services.interfaces.INearbySearch
    public final void searchNearbyInfoAsyn(final NearbySearch.NearbyQuery nearbyQuery) {
        try {
            C4136at.m5798a().m5800a(new Runnable() { // from class: com.amap.api.col.s.bi.3
                @Override // java.lang.Runnable
                public final void run() {
                    Message messageObtainMessage = C4152bi.this.f8214d.obtainMessage();
                    messageObtainMessage.arg1 = 9;
                    HandlerC4260u.f fVar = new HandlerC4260u.f();
                    fVar.f9004a = C4152bi.this.f8211a;
                    messageObtainMessage.obj = fVar;
                    try {
                        try {
                            fVar.f9005b = C4152bi.this.searchNearbyInfo(nearbyQuery);
                            messageObtainMessage.what = 1000;
                            if (C4152bi.this.f8214d == null) {
                                return;
                            }
                        } catch (AMapException e) {
                            messageObtainMessage.what = e.getErrorCode();
                            C4249j.m6618a(e, "NearbySearch", "searchNearbyInfoAsyn");
                            if (C4152bi.this.f8214d == null) {
                                return;
                            }
                        }
                        C4152bi.this.f8214d.sendMessage(messageObtainMessage);
                    } catch (Throwable th) {
                        if (C4152bi.this.f8214d != null) {
                            C4152bi.this.f8214d.sendMessage(messageObtainMessage);
                        }
                        throw th;
                    }
                }
            });
        } catch (Throwable th) {
            C4249j.m6618a(th, "NearbySearch", "searchNearbyInfoAsynThrowable");
        }
    }

    @Override // com.amap.api.services.interfaces.INearbySearch
    public final NearbySearchResult searchNearbyInfo(NearbySearch.NearbyQuery nearbyQuery) throws AMapException {
        try {
            C4258s.m6737a(this.f8213c);
            if (!m5857a(nearbyQuery)) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            return new C4262w(this.f8213c, nearbyQuery).m5702b();
        } catch (AMapException e) {
            throw e;
        } catch (Throwable th) {
            C4249j.m6618a(th, "NearbySearch", "searchNearbyInfo");
            throw new AMapException(AMapException.AMAP_CLIENT_UNKNOWN_ERROR);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m5857a(NearbySearch.NearbyQuery nearbyQuery) {
        return (nearbyQuery == null || nearbyQuery.getCenterPoint() == null) ? false : true;
    }

    @Override // com.amap.api.services.interfaces.INearbySearch
    public final synchronized void destroy() {
        try {
            this.f8219j.cancel();
        } catch (Throwable th) {
            C4249j.m6618a(th, "NearbySearch", "destryoy");
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.s.bi$a */
    /* JADX INFO: compiled from: NearbySearchCore.java */
    public class a extends TimerTask {
        public a() {
        }

        public /* synthetic */ a(C4152bi c4152bi, byte b) {
            this();
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public final void run() {
            try {
                if (C4152bi.this.f8220k != null) {
                    int iM5865b = C4152bi.this.m5865b(C4152bi.this.f8220k.OnUploadInfoCallback());
                    Message messageObtainMessage = C4152bi.this.f8214d.obtainMessage();
                    messageObtainMessage.arg1 = 10;
                    messageObtainMessage.obj = C4152bi.this.f8211a;
                    messageObtainMessage.what = iM5865b;
                    C4152bi.this.f8214d.sendMessage(messageObtainMessage);
                }
            } catch (Throwable th) {
                C4249j.m6618a(th, "NearbySearch", "UpdateDataTask");
            }
        }
    }
}
