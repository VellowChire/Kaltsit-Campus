package p007cj.mobile.p013jt.core.nativead;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import p007cj.mobile.p013jt.core.modle.AppInformation;
import p007cj.mobile.p013jt.core.modle.IJuTuiBiddingAdData;

/* JADX INFO: loaded from: classes.dex */
public interface JuTuiNativeAdData extends IJuTuiBiddingAdData {
    void bindAdToView(Context context, ViewGroup viewGroup, List<View> list, View view);

    void destroy();

    int getAdMaterialType();

    View getAdMediaView();

    AppInformation getAppInformation();

    String getAppName();

    String getCreativeId();

    String getDescription();

    String getDownloadUrl();

    String getImgUrl();

    List<String> getImgUrls();

    String getLogoUrl();

    View getShakeView(Context context);

    String getSource();

    String getTitle();

    boolean isValid();

    void onPause();

    void onResume();

    void setNativeAdEventListener(NativeAdEventListener nativeAdEventListener);

    void setVideoListener(NativeVideoListener nativeVideoListener);
}
