package com.taobao.phenix.compat.mtop;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import anetwork.channel.degrade.DegradableNetwork;
import anetwork.channel.entity.RequestImpl;
import com.kwad.sdk.api.core.RequestParamsUtils;
import com.taobao.analysis.scene.SceneIdentifier;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.android.weex_framework.common.MUSConfig;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.phenix.common.UnitedLog;
import com.taobao.phenix.compat.TBNetwork4Phenix;
import com.taobao.phenix.intf.Phenix;
import com.taobao.phenix.loader.network.HttpLoader;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Future;
import mtopsdk.common.util.HttpHeaderConstant;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class MtopHttpLoader implements HttpLoader {
    public int mConnectTimeout;
    public final Context mContext;
    public int mReadTimeout;
    public String mVersionName;

    public MtopHttpLoader(Context context) {
        this.mContext = context;
    }

    @Override // com.taobao.phenix.loader.network.HttpLoader
    public void connectTimeout(int i) {
        this.mConnectTimeout = i;
    }

    @Override // com.taobao.phenix.loader.network.HttpLoader
    public void readTimeout(int i) {
        this.mReadTimeout = i;
    }

    @Override // com.taobao.phenix.loader.network.HttpLoader
    public Future<?> load(String str, Map<String, String> map, HttpLoader.FinishCallback finishCallback) {
        String str2;
        String str3;
        String str4;
        UnitedLog.m78569dp("Network", str, "%s async download image", "MtopHttpLoader");
        RequestImpl requestImpl = new RequestImpl(getConvertPath(str, map));
        requestImpl.setCookieEnabled(false);
        requestImpl.setFollowRedirects(true);
        requestImpl.setConnectTimeout(this.mConnectTimeout);
        requestImpl.setReadTimeout(this.mReadTimeout);
        requestImpl.addHeader(HttpHeaderConstant.F_REFER, "picture");
        if ((!Phenix.instance().isCloseHeic() || SceneIdentifier.getDeviceLevel() != 3) && Phenix.instance().supportHeif() && !Phenix.instance().isTurnOffServerAdaptiveFormat() && ((map == null || !Boolean.parseBoolean(map.get("retry_request"))) && !TextUtils.isEmpty(str) && (str.contains("/O1CN") || HostConvertUtils.isWhiteListHost(str)))) {
            Object[] objArr = new Object[1];
            objArr[0] = Phenix.instance().supportHeifAlpha() ? ",image/heia" : "";
            requestImpl.addHeader("Accept", String.format("image/heic%s,image/webp,image/*;q=0.9,*/*;q=0.8", objArr));
        }
        if (map != null) {
            str2 = map.get("f-traceId");
            if (str2 != null) {
                requestImpl.setExtProperty("f-traceId", str2);
            }
        } else {
            str2 = null;
        }
        if (map != null && (str4 = map.get("open_trace_context")) != null) {
            requestImpl.setTraceContext(convertStrToMap(str4));
        }
        if (!TextUtils.isEmpty(str2) && TBNetwork4Phenix.isUserAgentAddTraceId()) {
            StringBuilder sb = new StringBuilder(64);
            sb.append("TBAndroid/Native");
            sb.append(TextNode.PADDING_TEXT);
            if (Phenix.instance().isCloseWebp() && SceneIdentifier.getDeviceLevel() == 3) {
                sb.append("nowebp_lowdevicedemote");
                sb.append(TextNode.PADDING_TEXT);
            }
            sb.append(this.mContext.getPackageName());
            sb.append(TextNode.PADDING_TEXT);
            sb.append(getVersionName(this.mContext));
            sb.append(TextNode.PADDING_TEXT);
            sb.append(MUSConfig.ANDROID);
            sb.append(Build.VERSION.RELEASE);
            sb.append(TextNode.PADDING_TEXT);
            sb.append(str2);
            if (Phenix.instance().isUaAndLevel()) {
                sb.append(TextNode.PADDING_TEXT);
                sb.append(DeviceLevelUtils.getDeviceLevelStr(SceneIdentifier.getDeviceLevel()));
            }
            requestImpl.addHeader(RequestParamsUtils.USER_AGENT_KEY, sb.toString());
        } else {
            StringBuilder sb2 = new StringBuilder(64);
            sb2.append("TBAndroid/Native");
            sb2.append(TextNode.PADDING_TEXT);
            if (Phenix.instance().isCloseWebp() && SceneIdentifier.getDeviceLevel() == 3) {
                sb2.append("nowebp_lowdevicedemote");
                sb2.append(TextNode.PADDING_TEXT);
            }
            sb2.append(this.mContext.getPackageName());
            sb2.append(TextNode.PADDING_TEXT);
            sb2.append(getVersionName(this.mContext));
            sb2.append(TextNode.PADDING_TEXT);
            sb2.append(MUSConfig.ANDROID);
            sb2.append(Build.VERSION.RELEASE);
            if (Phenix.instance().isUaAndLevel()) {
                sb2.append(TextNode.PADDING_TEXT);
                sb2.append(DeviceLevelUtils.getDeviceLevelStr(SceneIdentifier.getDeviceLevel()));
            }
            requestImpl.addHeader(RequestParamsUtils.USER_AGENT_KEY, sb2.toString());
        }
        if (map != null && map.containsKey("Image-Gray-Traffic")) {
            requestImpl.addHeader("Image-Gray-Traffic", AtomString.ATOM_EXT_gray);
        }
        if (map != null && (str3 = map.get("bundle_biz_code")) != null) {
            try {
                requestImpl.setBizId(Integer.parseInt(str3));
            } catch (NumberFormatException e) {
                UnitedLog.m78569dp("Network", str, "%s get biz code from extras error=%s", "MtopHttpLoader", e);
            }
        }
        return new DegradableNetwork(this.mContext).asyncSend(requestImpl, null, null, TBNetwork4Phenix.isUseNewThread() ? new MtopNewResponseListener(finishCallback, map) : new MtopResponseListener(finishCallback, map));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String getConvertPath(String str, Map<String, String> map) {
        boolean z;
        Pair<String, Boolean> pairConvertJPEGRequestUrl;
        if ((Phenix.instance().isCloseHeic() || Phenix.instance().isCloseWebp()) && SceneIdentifier.getDeviceLevel() == 3) {
            return str;
        }
        if (map != null) {
            String str2 = map.get("retry_request");
            z = !TextUtils.isEmpty(str2) && Boolean.parseBoolean(str2);
        }
        if (!Phenix.instance().supportHeif() || z) {
            if (map != null) {
                map.put("heicCodecReady", String.valueOf(Phenix.instance().supportHeif()));
            }
            pairConvertJPEGRequestUrl = null;
        } else {
            pairConvertJPEGRequestUrl = HostConvertUtils.convertJPEGRequestUrl(str);
            if (map != null && ((Boolean) pairConvertJPEGRequestUrl.second).booleanValue()) {
                map.put("convert_format", "jpeg");
                map.put("heicCodecReady", "true");
            }
        }
        return pairConvertJPEGRequestUrl != null ? (String) pairConvertJPEGRequestUrl.first : str;
    }

    public final Map<String, String> convertStrToMap(String str) {
        String[] strArrSplit = str.split(SymbolExpUtil.SYMBOL_COMMA);
        HashMap map = new HashMap();
        for (String str2 : strArrSplit) {
            String[] strArrSplit2 = str2.split(SymbolExpUtil.SYMBOL_COLON);
            if (strArrSplit2.length == 2) {
                map.put(strArrSplit2[0].trim(), strArrSplit2[1]);
            } else {
                map.put(strArrSplit2[0].trim(), "");
            }
        }
        return map;
    }

    public final String getVersionName(Context context) {
        if (!TextUtils.isEmpty(this.mVersionName)) {
            return this.mVersionName;
        }
        if (context != null) {
            try {
                this.mVersionName = context.getPackageManager().getPackageInfo(this.mContext.getPackageName(), 0).versionName;
            } catch (Throwable th) {
                UnitedLog.m78573e("MtopHttpLoader", "getVersionName error=%s", th);
            }
        }
        return this.mVersionName;
    }
}
