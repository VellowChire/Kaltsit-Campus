package p007cj.mobile.p015wm.appsdkdex.ads;

import android.content.Context;
import android.os.Bundle;
import java.util.Map;
import p007cj.mobile.p015wm.appsdkdex.Iparameter.INativeExpressParameter;
import p007cj.mobile.p015wm.appsdkdex.WMDexAdHelper;
import p007cj.mobile.p015wm.common.IAdLoader;
import p007cj.mobile.p015wm.common.Iinterface.IGetBuyerIdListener;
import p007cj.mobile.p015wm.common.Iinterface.INativeExpressInterface;
import p007cj.mobile.p015wm.common.Ilistener.XAdNativeExpressListener;
import p007cj.mobile.p015wm.common.bean.NativeExpressBean;
import p007cj.mobile.p015wm.common.bean.WMAdSlot;
import p007cj.mobile.p015wm.common.utils.DebugLog;
import p007cj.mobile.p015wm.common.utils.ErrorInfo;
import p007cj.mobile.p015wm.common.utils.ReportUtils;
import p007cj.mobile.p015wm.dexa;
import p007cj.mobile.p015wm.dexc;

/* JADX INFO: loaded from: classes.dex */
public class WMAdNativeExpress implements INativeExpressInterface, INativeExpressParameter {
    public int adHeight;
    public XAdNativeExpressListener adListener;
    public String adSlotId;
    public int adWidth;
    public boolean isMuted;
    public INativeExpressInterface nativeExpressInterface;

    public WMAdNativeExpress(WMAdSlot wMAdSlot, XAdNativeExpressListener xAdNativeExpressListener) {
        if (parametersIsValid(wMAdSlot, xAdNativeExpressListener)) {
            this.adSlotId = wMAdSlot.getSlotId();
            this.isMuted = wMAdSlot.isMuted();
            this.adListener = xAdNativeExpressListener;
            this.adWidth = wMAdSlot.getAdWidth();
            this.adHeight = wMAdSlot.getAdHeight();
            loadAd();
        }
    }

    private void loadAd() {
        dexa.dexa(getContext(), this.adSlotId, new dexa.dexb() { // from class: cj.mobile.wm.appsdkdex.ads.WMAdNativeExpress.1
            @Override // cj.mobile.wm.dexa.dexb
            public void onFailed(String str) {
                String str2 = dexc.dexa("XNFyqsfttBe!cvjme!beMpbefs!gbjm-") + str;
                DebugLog.common_e(str2);
                if (WMAdNativeExpress.this.adListener != null) {
                    WMAdNativeExpress.this.adListener.onNoAd(str2);
                }
            }

            @Override // cj.mobile.wm.dexa.dexb
            public void onLoaded(IAdLoader iAdLoader) {
                if (iAdLoader != null) {
                    iAdLoader.fetchNativeExpressAd(WMAdNativeExpress.this);
                    return;
                }
                String strDexa = dexc.dexa("XNFyqsfttBe!poMpbefe!gbjm-BeMpbefs!jt!ovmm");
                DebugLog.common_e(strDexa);
                WMAdNativeExpress.this.onError(ErrorInfo.Code.WM_200022, dexc.dexa("��撋鰸粃楲鵦"), strDexa, true);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onError(int i, String str, String str2, boolean z) {
        XAdNativeExpressListener xAdNativeExpressListener;
        if (z && (xAdNativeExpressListener = this.adListener) != null) {
            xAdNativeExpressListener.onNoAd(str2);
        }
        ReportUtils.exReport(getContext(), this.adSlotId, i, str, str2);
    }

    @Override // p007cj.mobile.p015wm.common.Iinterface.INativeExpressInterface
    public void destroy() {
        try {
            INativeExpressInterface iNativeExpressInterface = this.nativeExpressInterface;
            if (iNativeExpressInterface != null) {
                iNativeExpressInterface.destroy();
                this.nativeExpressInterface = null;
            }
            this.adListener = null;
        } catch (Throwable th) {
            String str = dexc.dexa("XNFyqsfttBe!eftuspz!gbjm!") + th;
            DebugLog.common_weak(str);
            onError(ErrorInfo.Code.WM_900013, dexc.dexa("邛摉���炰綂穢����撋楅葇楲鵦"), str, false);
        }
    }

    @Override // p007cj.mobile.p015wm.common.Ibase.IBaseParameter
    public int getAdHeight() {
        DebugLog.common_all(dexc.dexa("XNFyqsfttBe!beIfjhiu>") + this.adHeight);
        return this.adHeight;
    }

    @Override // p007cj.mobile.p015wm.common.Iinterface.INativeExpressInterface
    public Map getAdInfo() {
        INativeExpressInterface iNativeExpressInterface = this.nativeExpressInterface;
        if (iNativeExpressInterface != null) {
            return iNativeExpressInterface.getAdInfo();
        }
        return null;
    }

    @Override // p007cj.mobile.p015wm.common.Ibase.IBaseParameter
    public String getAdSlotId() {
        return this.adSlotId;
    }

    @Override // p007cj.mobile.p015wm.common.Ibase.IBaseParameter
    public int getAdWidth() {
        DebugLog.common_all(dexc.dexa("XNFyqsfttBe!beXjeui>") + this.adWidth);
        return this.adWidth;
    }

    @Override // p007cj.mobile.p015wm.common.Ibase.IBaseParameter
    public IGetBuyerIdListener getBuyerIdListener() {
        return null;
    }

    @Override // p007cj.mobile.p015wm.common.Ibase.IBaseParameter
    public Context getContext() {
        return WMDexAdHelper.gapc();
    }

    @Override // p007cj.mobile.p015wm.common.Ibase.IBaseInterface
    public String getCurrentVCode() {
        try {
            INativeExpressInterface iNativeExpressInterface = this.nativeExpressInterface;
            if (iNativeExpressInterface != null) {
                return iNativeExpressInterface.getCurrentVCode();
            }
            return null;
        } catch (Throwable th) {
            String str = dexc.dexa("XNFyqsfttBe!hfuDvssfouWDpef!gbjm!") + th;
            DebugLog.common_e(str);
            onError(ErrorInfo.Code.WM_900013, dexc.dexa("邛摉���炰綂穢����撋楅葇楲鵦"), str, false);
            return null;
        }
    }

    @Override // p007cj.mobile.p015wm.common.Ibase.IBaseInterface
    public int getECPM() {
        INativeExpressInterface iNativeExpressInterface = this.nativeExpressInterface;
        if (iNativeExpressInterface != null) {
            return iNativeExpressInterface.getECPM();
        }
        return 0;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // p007cj.mobile.p015wm.common.Ibase.IBaseParameter
    public NativeExpressBean getExtraBean() {
        return null;
    }

    @Override // p007cj.mobile.p015wm.appsdkdex.Iparameter.INativeExpressParameter
    public XAdNativeExpressListener getNativeExpressListener() {
        return this.adListener;
    }

    @Override // p007cj.mobile.p015wm.common.Ibase.IBaseInterface
    public String getRequestId() {
        try {
            INativeExpressInterface iNativeExpressInterface = this.nativeExpressInterface;
            if (iNativeExpressInterface != null) {
                return iNativeExpressInterface.getRequestId();
            }
            return null;
        } catch (Throwable th) {
            String str = dexc.dexa("XNFyqsfttBe!hfuSfrvftuJe!gbjm!") + th;
            DebugLog.common_e(str);
            onError(ErrorInfo.Code.WM_900013, dexc.dexa("邛摉���炰綂穢����撋楅葇楲鵦"), str, false);
            return null;
        }
    }

    @Override // p007cj.mobile.p015wm.common.Ibase.IBaseParameter
    public String getServerBidToken() {
        return null;
    }

    @Override // p007cj.mobile.p015wm.appsdkdex.Iparameter.INativeExpressParameter
    public boolean isMuted() {
        return this.isMuted;
    }

    @Override // p007cj.mobile.p015wm.common.Ibase.IBaseInterface
    public boolean isReady() {
        INativeExpressInterface iNativeExpressInterface = this.nativeExpressInterface;
        if (iNativeExpressInterface != null) {
            return iNativeExpressInterface.isReady();
        }
        return false;
    }

    public boolean parametersIsValid(WMAdSlot wMAdSlot, XAdNativeExpressListener xAdNativeExpressListener) {
        DebugLog.common_all(dexc.dexa("XNFyqsfttBe!mpbe!tubsu"));
        if (wMAdSlot == null) {
            String strDexa = dexc.dexa("XNFyqsfttBe!beTmpu!jt!ovmm");
            DebugLog.common_e(strDexa);
            onError(ErrorInfo.Code.WM_200022, dexc.dexa("��撋鰸粃楲鵦"), strDexa, false);
            return false;
        }
        if (xAdNativeExpressListener != null) {
            return true;
        }
        String strDexa2 = dexc.dexa("XNFyqsfttBe!beMjtufofs!jt!ovmm");
        DebugLog.common_e(strDexa2);
        onError(ErrorInfo.Code.WM_200022, dexc.dexa("��撋鰸粃楲鵦"), strDexa2, false);
        return false;
    }

    @Override // p007cj.mobile.p015wm.common.Ibase.IBaseInterface
    public void sendLossNotificationWithInfo(Bundle bundle) {
        INativeExpressInterface iNativeExpressInterface = this.nativeExpressInterface;
        if (iNativeExpressInterface != null) {
            iNativeExpressInterface.sendLossNotificationWithInfo(bundle);
        }
    }

    @Override // p007cj.mobile.p015wm.common.Ibase.IBaseInterface
    public void sendWinNotificationWithInfo(Bundle bundle) {
        INativeExpressInterface iNativeExpressInterface = this.nativeExpressInterface;
        if (iNativeExpressInterface != null) {
            iNativeExpressInterface.sendWinNotificationWithInfo(bundle);
        }
    }

    @Override // p007cj.mobile.p015wm.common.Ibase.IBaseInterface
    public void setImplement(INativeExpressInterface iNativeExpressInterface) {
        this.nativeExpressInterface = iNativeExpressInterface;
    }
}
