package com.p1274qq.p1275e.ads.immersive;

import android.content.Context;
import android.text.TextUtils;
import com.p1274qq.p1275e.ads.AbstractAD;
import com.p1274qq.p1275e.ads.cfg.VideoOption;
import com.p1274qq.p1275e.comm.adevent.ADEvent;
import com.p1274qq.p1275e.comm.adevent.ADListener;
import com.p1274qq.p1275e.comm.p1276pi.IAFD;
import com.p1274qq.p1275e.comm.p1276pi.POFactory;
import com.p1274qq.p1275e.comm.util.AdError;
import com.p1274qq.p1275e.comm.util.AdErrorConvertor;
import com.p1274qq.p1275e.comm.util.GDTLogger;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class ImmersiveADFlow extends AbstractAD<IAFD> implements IAFD {

    /* JADX INFO: renamed from: h */
    private final ImmersiveADFlowListener f64673h;

    /* JADX INFO: renamed from: i */
    private final ADListenerAdapter f64674i;

    /* JADX INFO: renamed from: j */
    private final Map<String, String> f64675j;

    /* JADX INFO: renamed from: k */
    private VideoOption f64676k;

    /* JADX INFO: renamed from: l */
    private boolean f64677l = false;

    /* JADX INFO: renamed from: m */
    private boolean f64678m = false;

    public static class ADListenerAdapter implements ADListener {
        public ImmersiveADFlowListener adListener;

        public ADListenerAdapter(ImmersiveADFlowListener immersiveADFlowListener) {
            this.adListener = immersiveADFlowListener;
        }

        @Override // com.p1274qq.p1275e.comm.adevent.ADListener
        public void onADEvent(ADEvent aDEvent) {
            if (this.adListener == null) {
            }
            switch (aDEvent.getType()) {
                case 100:
                    this.adListener.onADLoaded();
                    break;
                case 101:
                    AdError adError = AdErrorConvertor.getAdError(aDEvent);
                    this.adListener.onNoAD(adError);
                    if (adError.getErrorCode() == 6000) {
                        GDTLogger.m76282e(getClass().getSimpleName() + ":未找到RecyclerView依赖或当前不支持平板设备");
                    }
                    break;
                case 102:
                    this.adListener.onADPageShow();
                    break;
                case 103:
                    String str = (String) aDEvent.getParam(String.class);
                    this.adListener.onADExpose(str != null ? str : "");
                    break;
                case 105:
                    String str2 = (String) aDEvent.getParam(String.class);
                    this.adListener.onADClick(str2 != null ? str2 : "");
                    break;
                case 106:
                    this.adListener.onADPageDestroy();
                    break;
            }
        }
    }

    public ImmersiveADFlow(Context context, String str, ImmersiveADFlowListener immersiveADFlowListener, Map<String, String> map) {
        this.f64673h = immersiveADFlowListener;
        this.f64674i = new ADListenerAdapter(immersiveADFlowListener);
        this.f64675j = map;
        String str2 = map != null ? map.get("TOKEN") : "";
        if (TextUtils.isEmpty(str2)) {
            m76117a(context, str);
        } else {
            m76118a(context, str, str2);
        }
    }

    @Override // com.p1274qq.p1275e.ads.AbstractAD
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public IAFD mo76115a(Context context, POFactory pOFactory, String str, String str2, String str3) {
        return pOFactory.getImmersiveADFlowDelegate(context, str, str2, str3, this.f64674i, this.f64675j);
    }

    @Override // com.p1274qq.p1275e.comm.p1276pi.IAFD
    public String getOperationInfo() {
        T t = this.f64599a;
        if (t != 0) {
            return ((IAFD) t).getOperationInfo();
        }
        m76120a("getOperationInfo");
        return "";
    }

    @Override // com.p1274qq.p1275e.comm.p1276pi.IAFD
    public void preloadImmersiveADFlow() {
        T t = this.f64599a;
        if (t != 0) {
            ((IAFD) t).preloadImmersiveADFlow();
        } else {
            this.f64677l = true;
        }
    }

    @Override // com.p1274qq.p1275e.comm.p1276pi.IAFD
    public void setVideoOption(VideoOption videoOption) {
        this.f64676k = videoOption;
        T t = this.f64599a;
        if (t == 0 || videoOption == null) {
            return;
        }
        ((IAFD) t).setVideoOption(videoOption);
    }

    @Override // com.p1274qq.p1275e.comm.p1276pi.IAFD
    public void showImmersiveADFlow() {
        T t = this.f64599a;
        if (t != 0) {
            ((IAFD) t).showImmersiveADFlow();
        } else {
            this.f64678m = true;
        }
    }

    @Override // com.p1274qq.p1275e.ads.AbstractAD
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo76119a(IAFD iafd) {
        T t;
        T t2;
        T t3;
        VideoOption videoOption = this.f64676k;
        if (videoOption != null && (t3 = this.f64599a) != 0) {
            ((IAFD) t3).setVideoOption(videoOption);
        }
        if (this.f64678m && (t2 = this.f64599a) != 0) {
            ((IAFD) t2).showImmersiveADFlow();
            this.f64678m = false;
        } else {
            if (!this.f64677l || (t = this.f64599a) == 0) {
                return;
            }
            ((IAFD) t).preloadImmersiveADFlow();
            this.f64677l = false;
        }
    }

    @Override // com.p1274qq.p1275e.ads.AbstractAD
    /* JADX INFO: renamed from: b */
    public void mo76122b(int i) {
        ImmersiveADFlowListener immersiveADFlowListener = this.f64673h;
        if (immersiveADFlowListener != null) {
            immersiveADFlowListener.onNoAD(AdErrorConvertor.formatErrorCode(i));
        }
    }
}
