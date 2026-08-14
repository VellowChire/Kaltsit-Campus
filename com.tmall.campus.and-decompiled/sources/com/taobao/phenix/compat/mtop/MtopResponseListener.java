package com.taobao.phenix.compat.mtop;

import android.os.RemoteException;
import android.text.TextUtils;
import anetwork.channel.NetworkCallBack$FinishListener;
import anetwork.channel.NetworkCallBack$InputStreamListener;
import anetwork.channel.NetworkCallBack$ResponseCodeListener;
import anetwork.channel.NetworkEvent$FinishEvent;
import anetwork.channel.aidl.ParcelableInputStream;
import anetwork.channel.statist.StatisticData;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.phenix.common.UnitedLog;
import com.taobao.phenix.entity.ResponseData;
import com.taobao.phenix.loader.network.HttpCodeResponseException;
import com.taobao.phenix.loader.network.HttpLoader;
import com.taobao.phenix.loader.network.IncompleteResponseException;
import com.taobao.phenix.loader.network.NetworkResponseException;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class MtopResponseListener implements NetworkCallBack$ResponseCodeListener, NetworkCallBack$InputStreamListener, NetworkCallBack$FinishListener {
    public final HttpLoader.FinishCallback mFinishCallback;
    public final Map<String, String> mLoadExtras;
    public boolean mOnceCalled;

    public MtopResponseListener(HttpLoader.FinishCallback finishCallback, Map<String, String> map) {
        this.mFinishCallback = finishCallback;
        this.mLoadExtras = map;
    }

    private NetworkResponseException classifyException(NetworkEvent$FinishEvent networkEvent$FinishEvent) {
        int httpCode = networkEvent$FinishEvent != null ? networkEvent$FinishEvent.getHttpCode() : 0;
        if (httpCode == -205) {
            return new MtopBgForbiddenException(httpCode);
        }
        if (httpCode != -204) {
            if (httpCode != -202) {
                if (httpCode == -102) {
                    return new MtopInvalidUrlException(httpCode);
                }
                if (httpCode == 200) {
                    return new IncompleteResponseException();
                }
                switch (httpCode) {
                    case -406:
                        return new MtopConnectException(httpCode);
                    case -405:
                    case -403:
                        return new MtopInvalidHostException(httpCode);
                    case -404:
                        return new MtopIOException(httpCode);
                    case -402:
                        return new MtopCertificateException(httpCode);
                    case -401:
                    case -400:
                        break;
                    default:
                        return new MtopIndifferentException(httpCode, networkEvent$FinishEvent != null ? networkEvent$FinishEvent.getDesc() : "unknown");
                }
            }
            return new MtopConnectTimeoutException(httpCode);
        }
        return new MtopRequestCancelException(httpCode);
    }

    @Override // anetwork.channel.NetworkCallBack$FinishListener
    public void onFinished(NetworkEvent$FinishEvent networkEvent$FinishEvent, Object obj) {
        StatisticData statisticData;
        if (this.mLoadExtras != null && networkEvent$FinishEvent != null && (statisticData = networkEvent$FinishEvent.getStatisticData()) != null) {
            this.mLoadExtras.put("mtop_extra_connect_type", statisticData.connectionType);
            this.mLoadExtras.put("mtop_extra_ip_port", statisticData.ip_port);
            this.mLoadExtras.put("mtop_extra_first_data", String.valueOf(statisticData.firstDataTime));
            this.mLoadExtras.put("mtop_extra_send_before", String.valueOf(statisticData.sendBeforeTime));
            this.mLoadExtras.put("mtop_extra_server_rt", String.valueOf(statisticData.serverRT));
        }
        if (this.mOnceCalled) {
            return;
        }
        this.mOnceCalled = true;
        this.mFinishCallback.onError(classifyException(networkEvent$FinishEvent));
    }

    @Override // anetwork.channel.NetworkCallBack$InputStreamListener
    public void onInputStreamGet(ParcelableInputStream parcelableInputStream, Object obj) {
        int length;
        if (this.mOnceCalled || parcelableInputStream == null) {
            return;
        }
        MtopResponseInputStream mtopResponseInputStream = new MtopResponseInputStream(parcelableInputStream);
        int i = 0;
        try {
            length = parcelableInputStream.length();
        } catch (RemoteException unused) {
        }
        try {
            UnitedLog.m78568d("Network", "%s get content length(%d) from stream success", "MtopHttpLoader", Integer.valueOf(length));
        } catch (RemoteException unused2) {
            i = length;
            UnitedLog.m78573e("Network", "%s get content length from stream failed", "MtopHttpLoader");
            length = i;
        }
        this.mOnceCalled = true;
        this.mFinishCallback.onFinished(new ResponseData(mtopResponseInputStream, length));
    }

    private String getHeaderValue(Map<String, List<String>> map, String str) {
        List<String> list = map.get(str);
        String lowerCase = str.toLowerCase();
        if (list == null && !str.equals(lowerCase)) {
            list = map.get(lowerCase);
        }
        if (list == null || list.size() <= 0) {
            return null;
        }
        return list.get(0);
    }

    private String getMaxAge(String str) {
        String[] strArrSplit;
        String[] strArrSplit2;
        if (TextUtils.isEmpty(str) || (strArrSplit = str.replace(TextNode.PADDING_TEXT, "").split(SymbolExpUtil.SYMBOL_COMMA)) == null || strArrSplit.length <= 0) {
            return "";
        }
        for (int i = 0; i < strArrSplit.length; i++) {
            if (!TextUtils.isEmpty(strArrSplit[i]) && (strArrSplit2 = strArrSplit[i].split("=")) != null && strArrSplit2.length > 1 && "max-age".equals(strArrSplit2[0])) {
                return strArrSplit2[1];
            }
        }
        return "";
    }

    @Override // anetwork.channel.NetworkCallBack$ResponseCodeListener
    public boolean onResponseCode(int i, Map<String, List<String>> map, Object obj) {
        String headerValue;
        String headerValue2;
        String headerValue3;
        if (map != null) {
            headerValue = getHeaderValue(map, "eagleid");
            headerValue3 = getHeaderValue(map, "Cache-Control");
            headerValue2 = getHeaderValue(map, "via");
        } else {
            headerValue = null;
            headerValue2 = null;
            headerValue3 = null;
        }
        if (this.mLoadExtras != null) {
            if (!TextUtils.isEmpty(headerValue2)) {
                this.mLoadExtras.put("mtop_extra_hit_cdn_cache", headerValue2.contains(",H]") ? "1" : "0");
            }
            if (!TextUtils.isEmpty(headerValue)) {
                this.mLoadExtras.put("eagleid", headerValue);
            }
            String maxAge = getMaxAge(headerValue3);
            if (!TextUtils.isEmpty(maxAge)) {
                this.mLoadExtras.put("max-age", maxAge);
            }
            String str = this.mLoadExtras.get("inner_network_start_time");
            if (str != null) {
                this.mLoadExtras.put("mtop_extra_response_code", String.valueOf(System.currentTimeMillis() - Long.parseLong(str)));
            }
            this.mLoadExtras.put("via", headerValue2);
            if (!TextUtils.isEmpty(headerValue3)) {
                this.mLoadExtras.put("Cache-Control", headerValue3);
            }
        }
        if (!this.mOnceCalled && i != 200) {
            this.mOnceCalled = true;
            this.mFinishCallback.onError(new HttpCodeResponseException(i));
        }
        return true;
    }
}
