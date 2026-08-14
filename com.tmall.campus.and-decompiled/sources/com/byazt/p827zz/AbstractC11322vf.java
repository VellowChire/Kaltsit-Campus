package com.byazt.p827zz;

import android.webkit.JavascriptInterface;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.byazt.zz.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_OPEN_VIDEO_FIRST, 16})
public abstract class AbstractC11322vf {

    /* JADX INFO: renamed from: a */
    public final String f51704a;

    /* JADX INFO: renamed from: vf */
    public final Object f51705vf;

    public AbstractC11322vf(Object obj, String str) {
        this.f51705vf = obj;
        this.f51704a = str;
    }

    /* JADX INFO: renamed from: vf */
    public Object m55161vf() {
        return this.f51705vf;
    }

    /* JADX INFO: renamed from: a */
    public String m55160a() {
        return this.f51704a;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0024 A[Catch: Exception -> 0x0017, TryCatch #0 {Exception -> 0x0017, blocks: (B:4:0x0003, B:6:0x0006, B:7:0x0009, B:9:0x000c, B:12:0x0019, B:14:0x0030, B:13:0x0024), top: B:18:0x0003 }] */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Object m55159vf(String str, Object... objArr) {
        Method declaredMethod;
        if (objArr != null) {
            try {
                if (objArr.length > 0) {
                    Class<?>[] clsArr = new Class[objArr.length];
                    for (int i = 0; i < objArr.length; i++) {
                        clsArr[i] = objArr[i].getClass();
                    }
                    declaredMethod = this.f51705vf.getClass().getDeclaredMethod(str, clsArr);
                } else {
                    declaredMethod = this.f51705vf.getClass().getDeclaredMethod(str, new Class[0]);
                }
            } catch (Exception e) {
                C8826qa.m41122a("JavascriptInterfaceProxy", "invokeMethod name= ".concat(String.valueOf(str)), e);
                return null;
            }
        }
        declaredMethod.setAccessible(true);
        return declaredMethod.invoke(this.f51705vf, objArr);
    }

    @JavascriptInterface
    public Object invokeMethod(String str) {
        return m55159vf("invokeMethod", str);
    }

    @JavascriptInterface
    public String adInfo() {
        Object objM55159vf = m55159vf("adInfo", new Object[0]);
        return objM55159vf != null ? objM55159vf.toString() : "";
    }

    @JavascriptInterface
    public String appInfo() {
        Object objM55159vf = m55159vf("appInfo", new Object[0]);
        return objM55159vf != null ? objM55159vf.toString() : "";
    }

    @JavascriptInterface
    public String getTemplateInfo() {
        Object objM55159vf = m55159vf("getTemplateInfo", new Object[0]);
        return objM55159vf != null ? objM55159vf.toString() : "";
    }

    @JavascriptInterface
    public void renderDidFinish(String str) {
        m55159vf("renderDidFinish", str);
    }

    @JavascriptInterface
    public void adAnalysisData(String str) {
        m55159vf("adAnalysisData", str);
    }

    @JavascriptInterface
    public void muteVideo(String str) {
        m55159vf("muteVideo", str);
    }

    @JavascriptInterface
    public void dynamicTrack(String str) {
        m55159vf("dynamicTrack", str);
    }

    @JavascriptInterface
    public void changeVideoState(String str) {
        m55159vf("changeVideoState", str);
    }

    @JavascriptInterface
    public void clickEvent(String str) {
        m55159vf("clickEvent", str);
    }

    @JavascriptInterface
    public void skipVideo() {
        m55159vf("skipVideo", new Object[0]);
    }

    @JavascriptInterface
    public String getCurrentVideoState() {
        Object objM55159vf = m55159vf("getCurrentVideoState", new Object[0]);
        return objM55159vf != null ? objM55159vf.toString() : "";
    }

    @JavascriptInterface
    public void initRenderFinish() {
        m55159vf("initRenderFinish", new Object[0]);
    }

    @JavascriptInterface
    public void requestPauseVideo(String str) {
        m55159vf("requestPauseVideo", str);
    }

    @JavascriptInterface
    public String getData(String str) {
        Object objM55159vf = m55159vf("getData", str);
        return objM55159vf != null ? objM55159vf.toString() : "";
    }

    @JavascriptInterface
    public String sendNetworkSwitch(String str) {
        Object objM55159vf = m55159vf("sendNetworkSwitch", str);
        return objM55159vf != null ? objM55159vf.toString() : "";
    }

    @JavascriptInterface
    public int getNetOperatorType() {
        Object objM55159vf = m55159vf("getNetOperatorType", new Object[0]);
        if (objM55159vf instanceof Integer) {
            return ((Integer) objM55159vf).intValue();
        }
        return -3;
    }

    @JavascriptInterface
    public void readPercent(String str) {
        m55159vf("readPercent", str);
    }

    @JavascriptInterface
    public void getUrl(String str) {
        m55159vf("getUrl", str);
    }

    @JavascriptInterface
    public void readHtml(String str, String str2) {
        m55159vf("readHtml", str, str2);
    }
}
