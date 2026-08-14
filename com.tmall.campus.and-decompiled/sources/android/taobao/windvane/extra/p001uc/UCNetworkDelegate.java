package android.taobao.windvane.extra.p001uc;

import android.os.Handler;
import android.os.Message;
import android.taobao.windvane.util.TaoLog;
import android.taobao.windvane.util.WVUrlUtil;
import android.text.TextUtils;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.nav.Nav;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class UCNetworkDelegate implements Handler.Callback {
    public static UCNetworkDelegate instance = new UCNetworkDelegate();
    public ConcurrentHashMap<WeakReference<WVUCWebView>, String> mWebViewsInfoMap = new ConcurrentHashMap<>();
    public Handler mHandler = new WVThread("Windvane", this).getHandler();

    public static synchronized UCNetworkDelegate getInstance() {
        return instance;
    }

    public void removeWebview(WVUCWebView wVUCWebView) {
        Message messageObtainMessage = this.mHandler.obtainMessage();
        messageObtainMessage.what = MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_HTTP_RES_FINSIH_TIME;
        messageObtainMessage.obj = wVUCWebView;
        this.mHandler.sendMessage(messageObtainMessage);
    }

    public void onUrlChange(WVUCWebView wVUCWebView, String str) {
        Message messageObtainMessage = this.mHandler.obtainMessage();
        messageObtainMessage.what = MediaPlayer.MEDIA_PLAYER_OPTION_POST_PREPARE;
        ArrayList arrayList = new ArrayList();
        arrayList.add(wVUCWebView);
        arrayList.add(str);
        messageObtainMessage.obj = arrayList;
        this.mHandler.sendMessage(messageObtainMessage);
    }

    public void onSendRequest(Map<String, String> map, String str) {
        if (this.mWebViewsInfoMap == null || map == null || str == null) {
            return;
        }
        Message messageObtainMessage = this.mHandler.obtainMessage();
        messageObtainMessage.what = MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_HTTP_REQ_FINSIH_TIME;
        Hashtable hashtable = new Hashtable();
        hashtable.put("url", str);
        String str2 = map.get("Referer");
        hashtable.put(Nav.KExtraReferrer, TextUtils.isEmpty(str2) ? "" : str2);
        hashtable.put("start", String.valueOf(System.currentTimeMillis()));
        messageObtainMessage.obj = hashtable;
        TaoLog.m17d("UCNetworkDelegate", "onSendRequest : " + str + " Referer: " + str2);
        this.mHandler.sendMessage(messageObtainMessage);
    }

    public void onFinish(int i, String str) {
        if (this.mWebViewsInfoMap == null || str == null) {
            return;
        }
        Message messageObtainMessage = this.mHandler.obtainMessage();
        messageObtainMessage.what = MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_HTTP_RES_FINSIH_TIME;
        Hashtable hashtable = new Hashtable();
        hashtable.put("url", str);
        String strValueOf = String.valueOf(i);
        hashtable.put("statusCode", strValueOf);
        hashtable.put("end", String.valueOf(System.currentTimeMillis()));
        messageObtainMessage.obj = hashtable;
        TaoLog.m17d("UCNetworkDelegate", "onFinish : " + str + " statusCode: " + strValueOf);
        this.mHandler.sendMessage(messageObtainMessage);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        switch (message.what) {
            case MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_HTTP_REQ_FINSIH_TIME /* 273 */:
                dealSendRequest(message.obj);
                return false;
            case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_HTTP_RES_FINSIH_TIME /* 274 */:
                dealReceiveResponse(message.obj);
                return false;
            case MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_HTTP_RES_FINSIH_TIME /* 275 */:
                dealRemoveWebView(message.obj);
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_POST_PREPARE /* 276 */:
                break;
            default:
                return false;
        }
        dealUrlChange(message.obj);
        return false;
    }

    public final void dealRemoveWebView(Object obj) {
        ConcurrentHashMap<WeakReference<WVUCWebView>, String> concurrentHashMap;
        if (!(obj instanceof WVUCWebView) || (concurrentHashMap = this.mWebViewsInfoMap) == null) {
            return;
        }
        Enumeration<WeakReference<WVUCWebView>> enumerationKeys = concurrentHashMap.keys();
        while (enumerationKeys.hasMoreElements()) {
            WeakReference<WVUCWebView> weakReferenceNextElement = enumerationKeys.nextElement();
            WVUCWebView wVUCWebView = weakReferenceNextElement.get();
            if (wVUCWebView != null && obj.equals(wVUCWebView)) {
                this.mWebViewsInfoMap.remove(weakReferenceNextElement);
                return;
            }
        }
    }

    public final void dealUrlChange(Object obj) {
        if (obj instanceof ArrayList) {
            ArrayList arrayList = (ArrayList) obj;
            if ((arrayList.get(0) instanceof WVUCWebView) && (arrayList.get(1) instanceof String)) {
                WVUCWebView wVUCWebView = (WVUCWebView) arrayList.get(0);
                String strRemoveHashCode = WVUrlUtil.removeHashCode(WVUrlUtil.removeScheme((String) arrayList.get(1)));
                Enumeration<WeakReference<WVUCWebView>> enumerationKeys = this.mWebViewsInfoMap.keys();
                while (enumerationKeys.hasMoreElements()) {
                    WeakReference<WVUCWebView> weakReferenceNextElement = enumerationKeys.nextElement();
                    WVUCWebView wVUCWebView2 = weakReferenceNextElement.get();
                    if (wVUCWebView2 != null && wVUCWebView.equals(wVUCWebView2)) {
                        wVUCWebView2.clearH5MonitorData();
                        this.mWebViewsInfoMap.put(weakReferenceNextElement, strRemoveHashCode);
                        return;
                    }
                }
                this.mWebViewsInfoMap.put(new WeakReference<>(wVUCWebView), strRemoveHashCode);
            }
        }
    }

    public final void dealSendRequest(Object obj) {
        if (obj instanceof Hashtable) {
            Hashtable<String, String> hashtable = (Hashtable) obj;
            String strRemoveHashCode = WVUrlUtil.removeHashCode(WVUrlUtil.removeScheme(hashtable.get("url")));
            String strRemoveScheme = WVUrlUtil.removeScheme(hashtable.get(Nav.KExtraReferrer));
            if (!TextUtils.isEmpty(strRemoveScheme)) {
                if (this.mWebViewsInfoMap.containsValue(strRemoveScheme)) {
                    Enumeration<WeakReference<WVUCWebView>> enumerationKeys = this.mWebViewsInfoMap.keys();
                    while (enumerationKeys.hasMoreElements()) {
                        WeakReference<WVUCWebView> weakReferenceNextElement = enumerationKeys.nextElement();
                        if (weakReferenceNextElement.get() != null && this.mWebViewsInfoMap.get(weakReferenceNextElement).equals(strRemoveScheme)) {
                            assembleRequestData(hashtable, strRemoveHashCode, strRemoveScheme, weakReferenceNextElement);
                            return;
                        }
                    }
                    return;
                }
                Enumeration<WeakReference<WVUCWebView>> enumerationKeys2 = this.mWebViewsInfoMap.keys();
                while (enumerationKeys2.hasMoreElements()) {
                    WeakReference<WVUCWebView> weakReferenceNextElement2 = enumerationKeys2.nextElement();
                    if (weakReferenceNextElement2.get() != null && weakReferenceNextElement2.get().containsH5MonitorData(strRemoveScheme)) {
                        assembleRequestData(hashtable, strRemoveHashCode, strRemoveScheme, weakReferenceNextElement2);
                        return;
                    }
                }
                return;
            }
            if (this.mWebViewsInfoMap.containsValue(strRemoveHashCode)) {
                Enumeration<WeakReference<WVUCWebView>> enumerationKeys3 = this.mWebViewsInfoMap.keys();
                while (enumerationKeys3.hasMoreElements()) {
                    WeakReference<WVUCWebView> weakReferenceNextElement3 = enumerationKeys3.nextElement();
                    weakReferenceNextElement3.get();
                    if (weakReferenceNextElement3.get() != null && this.mWebViewsInfoMap.get(weakReferenceNextElement3).equals(strRemoveHashCode)) {
                        assembleRequestData(hashtable, strRemoveHashCode, strRemoveScheme, weakReferenceNextElement3);
                        return;
                    }
                }
            }
        }
    }

    public final void assembleRequestData(Hashtable<String, String> hashtable, String str, String str2, WeakReference<WVUCWebView> weakReference) {
        WVUCWebView wVUCWebView = weakReference.get();
        if (wVUCWebView == null) {
            return;
        }
        wVUCWebView.insertH5MonitorData(str, "url", TextUtils.isEmpty(str) ? "" : str);
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        wVUCWebView.insertH5MonitorData(str, Nav.KExtraReferrer, str2);
        wVUCWebView.insertH5MonitorData(str, "start", String.valueOf(Long.parseLong(hashtable.get("start")) - wVUCWebView.mPageStart));
    }

    public final void dealReceiveResponse(Object obj) {
        if (obj instanceof Hashtable) {
            Hashtable<String, String> hashtable = (Hashtable) obj;
            String strRemoveHashCode = WVUrlUtil.removeHashCode(WVUrlUtil.removeScheme(hashtable.get("url")));
            Enumeration<WeakReference<WVUCWebView>> enumerationKeys = this.mWebViewsInfoMap.keys();
            while (enumerationKeys.hasMoreElements()) {
                WeakReference<WVUCWebView> weakReferenceNextElement = enumerationKeys.nextElement();
                String str = this.mWebViewsInfoMap.get(weakReferenceNextElement);
                if (str != null && str.contains(strRemoveHashCode)) {
                    assembleResponseData(hashtable, strRemoveHashCode, weakReferenceNextElement);
                    return;
                }
            }
            Enumeration<WeakReference<WVUCWebView>> enumerationKeys2 = this.mWebViewsInfoMap.keys();
            while (enumerationKeys2.hasMoreElements()) {
                WeakReference<WVUCWebView> weakReferenceNextElement2 = enumerationKeys2.nextElement();
                WVUCWebView wVUCWebView = weakReferenceNextElement2.get();
                if (wVUCWebView != null && wVUCWebView.containsH5MonitorData(strRemoveHashCode)) {
                    assembleResponseData(hashtable, strRemoveHashCode, weakReferenceNextElement2);
                    return;
                }
            }
        }
    }

    public final void assembleResponseData(Hashtable<String, String> hashtable, String str, WeakReference<WVUCWebView> weakReference) {
        WVUCWebView wVUCWebView = weakReference.get();
        if (wVUCWebView == null) {
            return;
        }
        wVUCWebView.insertH5MonitorData(str, "statusCode", hashtable.get("statusCode"));
        wVUCWebView.insertH5MonitorData(str, "end", String.valueOf(Long.parseLong(hashtable.get("end")) - wVUCWebView.mPageStart));
    }

    public String getBizCodeByUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        Enumeration<WeakReference<WVUCWebView>> enumerationKeys = this.mWebViewsInfoMap.keys();
        while (enumerationKeys.hasMoreElements()) {
            WeakReference<WVUCWebView> weakReferenceNextElement = enumerationKeys.nextElement();
            WVUCWebView wVUCWebView = weakReferenceNextElement.get();
            if (wVUCWebView != null && str.equals(WVUrlUtil.removeQueryParam(this.mWebViewsInfoMap.get(weakReferenceNextElement)))) {
                TaoLog.m22i("UCNetworkDelegate", "Get bizCode : " + wVUCWebView.bizCode);
                return wVUCWebView.bizCode;
            }
        }
        return "";
    }
}
