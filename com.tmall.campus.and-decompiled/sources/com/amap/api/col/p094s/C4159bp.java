package com.amap.api.col.p094s;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.amap.api.col.p094s.C4171ca;
import com.amap.api.col.p094s.HandlerC4260u;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.interfaces.IWeatherSearch;
import com.amap.api.services.weather.LocalWeatherForecastResult;
import com.amap.api.services.weather.LocalWeatherLiveResult;
import com.amap.api.services.weather.WeatherSearch;
import com.amap.api.services.weather.WeatherSearchQuery;

/* JADX INFO: renamed from: com.amap.api.col.s.bp */
/* JADX INFO: compiled from: WeatherSearchCore.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4159bp implements IWeatherSearch {

    /* JADX INFO: renamed from: a */
    public Context f8306a;

    /* JADX INFO: renamed from: b */
    public WeatherSearchQuery f8307b;

    /* JADX INFO: renamed from: c */
    public WeatherSearch.OnWeatherSearchListener f8308c;

    /* JADX INFO: renamed from: d */
    public LocalWeatherLiveResult f8309d;

    /* JADX INFO: renamed from: e */
    public LocalWeatherForecastResult f8310e;

    /* JADX INFO: renamed from: f */
    public Handler f8311f;

    public C4159bp(Context context) throws AMapException {
        this.f8311f = null;
        C4172cb c4172cbM6099a = C4171ca.m6099a(context, C4248i.m6603a(false));
        if (c4172cbM6099a.f8524a != C4171ca.c.SuccessCode) {
            String str = c4172cbM6099a.f8525b;
            throw new AMapException(str, 1, str, c4172cbM6099a.f8524a.m6124a());
        }
        this.f8306a = context.getApplicationContext();
        this.f8311f = HandlerC4260u.m6747a();
    }

    @Override // com.amap.api.services.interfaces.IWeatherSearch
    public final WeatherSearchQuery getQuery() {
        return this.f8307b;
    }

    @Override // com.amap.api.services.interfaces.IWeatherSearch
    public final void setQuery(WeatherSearchQuery weatherSearchQuery) {
        this.f8307b = weatherSearchQuery;
    }

    @Override // com.amap.api.services.interfaces.IWeatherSearch
    public final void searchWeatherAsyn() {
        try {
            C4136at.m5798a().m5800a(new Runnable() { // from class: com.amap.api.col.s.bp.1
                @Override // java.lang.Runnable
                public final void run() {
                    Message messageObtainMessage = HandlerC4260u.m6747a().obtainMessage();
                    messageObtainMessage.arg1 = 13;
                    Bundle bundle = new Bundle();
                    if (C4159bp.this.f8307b == null) {
                        try {
                            throw new AMapException("无效的参数 - IllegalArgumentException");
                        } catch (AMapException e) {
                            C4249j.m6618a(e, "WeatherSearch", "searchWeatherAsyn");
                            return;
                        }
                    }
                    if (C4159bp.this.f8307b.getType() == 1) {
                        try {
                            C4159bp c4159bp = C4159bp.this;
                            c4159bp.f8309d = c4159bp.m5903a();
                            bundle.putInt("errorCode", 1000);
                            return;
                        } catch (AMapException e2) {
                            bundle.putInt("errorCode", e2.getErrorCode());
                            C4249j.m6618a(e2, "WeatherSearch", "searchWeatherAsyn");
                            return;
                        } catch (Throwable th) {
                            C4249j.m6618a(th, "WeatherSearch", "searchWeatherAnsyThrowable");
                            return;
                        } finally {
                            HandlerC4260u.n nVar = new HandlerC4260u.n();
                            messageObtainMessage.what = 1301;
                            nVar.f9021b = C4159bp.this.f8308c;
                            nVar.f9020a = C4159bp.this.f8309d;
                            messageObtainMessage.obj = nVar;
                            messageObtainMessage.setData(bundle);
                            C4159bp.this.f8311f.sendMessage(messageObtainMessage);
                        }
                    }
                    if (C4159bp.this.f8307b.getType() == 2) {
                        try {
                            C4159bp c4159bp2 = C4159bp.this;
                            c4159bp2.f8310e = c4159bp2.m5904b();
                            bundle.putInt("errorCode", 1000);
                        } catch (AMapException e3) {
                            bundle.putInt("errorCode", e3.getErrorCode());
                            C4249j.m6618a(e3, "WeatherSearch", "searchWeatherAsyn");
                        } catch (Throwable th2) {
                            C4249j.m6618a(th2, "WeatherSearch", "searchWeatherAnsyThrowable");
                        } finally {
                            HandlerC4260u.m mVar = new HandlerC4260u.m();
                            messageObtainMessage.what = 1302;
                            mVar.f9019b = C4159bp.this.f8308c;
                            mVar.f9018a = C4159bp.this.f8310e;
                            messageObtainMessage.obj = mVar;
                            messageObtainMessage.setData(bundle);
                            C4159bp.this.f8311f.sendMessage(messageObtainMessage);
                        }
                    }
                }
            });
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final LocalWeatherLiveResult m5903a() throws AMapException {
        C4258s.m6737a(this.f8306a);
        WeatherSearchQuery weatherSearchQuery = this.f8307b;
        if (weatherSearchQuery == null) {
            throw new AMapException("无效的参数 - IllegalArgumentException");
        }
        C4141ay c4141ay = new C4141ay(this.f8306a, weatherSearchQuery);
        return LocalWeatherLiveResult.createPagedResult(c4141ay.m5806c_(), c4141ay.m5702b());
    }

    /* JADX INFO: renamed from: b */
    public final LocalWeatherForecastResult m5904b() throws AMapException {
        C4258s.m6737a(this.f8306a);
        WeatherSearchQuery weatherSearchQuery = this.f8307b;
        if (weatherSearchQuery == null) {
            throw new AMapException("无效的参数 - IllegalArgumentException");
        }
        C4140ax c4140ax = new C4140ax(this.f8306a, weatherSearchQuery);
        return LocalWeatherForecastResult.createPagedResult(c4140ax.m5806c_(), c4140ax.m5702b());
    }

    @Override // com.amap.api.services.interfaces.IWeatherSearch
    public final void setOnWeatherSearchListener(WeatherSearch.OnWeatherSearchListener onWeatherSearchListener) {
        this.f8308c = onWeatherSearchListener;
    }
}
