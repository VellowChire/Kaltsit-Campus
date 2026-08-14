package com.amap.api.col.p094s;

import android.content.Context;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.weather.LocalWeatherForecast;
import com.amap.api.services.weather.WeatherSearchQuery;

/* JADX INFO: renamed from: com.amap.api.col.s.ax */
/* JADX INFO: compiled from: WeatherForecastHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4140ax extends AbstractC4142az<WeatherSearchQuery, LocalWeatherForecast> {

    /* JADX INFO: renamed from: g */
    public LocalWeatherForecast f8154g;

    @Override // com.amap.api.col.p094s.AbstractC4142az, com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: h */
    public final /* bridge */ /* synthetic */ String mo5711h() {
        return super.mo5711h();
    }

    public C4140ax(Context context, WeatherSearchQuery weatherSearchQuery) {
        super(context, weatherSearchQuery);
        this.f8154g = new LocalWeatherForecast();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.p094s.AbstractC4143b
    /* JADX INFO: renamed from: a_ */
    public final String mo5710a_() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("output=json");
        String city = ((WeatherSearchQuery) ((AbstractC4116a) this).f8082b).getCity();
        if (!C4257r.m6702i(city)) {
            String strM5807b = AbstractC4143b.m5807b(city);
            stringBuffer.append("&city=");
            stringBuffer.append(strM5807b);
        }
        stringBuffer.append("&extensions=all");
        stringBuffer.append("&key=" + C4161br.m5925f(((AbstractC4116a) this).f8085e));
        return stringBuffer.toString();
    }

    @Override // com.amap.api.col.p094s.AbstractC4143b, com.amap.api.col.p094s.AbstractC4116a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final LocalWeatherForecast mo5698a(String str) throws AMapException {
        LocalWeatherForecast localWeatherForecastM6698h = C4257r.m6698h(str);
        this.f8154g = localWeatherForecastM6698h;
        return localWeatherForecastM6698h;
    }
}
