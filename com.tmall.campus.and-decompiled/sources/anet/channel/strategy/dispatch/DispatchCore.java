package anet.channel.strategy.dispatch;

import android.text.TextUtils;
import android.util.Base64InputStream;
import android.util.Pair;
import anet.channel.AwcnConfig;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.encode.EncodingHelper;
import anet.channel.encode.ZstdAttributes;
import anet.channel.encode.ZstdDictHelper;
import anet.channel.encode.ZstdResponseHelper;
import anet.channel.entity.ENV;
import anet.channel.flow.FlowStat;
import anet.channel.flow.NetworkAnalysis;
import anet.channel.statist.AmdcStatistic;
import anet.channel.statist.PublicNetworkErrorStatistic;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.ConnEvent;
import anet.channel.strategy.IConnStrategy;
import anet.channel.strategy.StrategyCenter;
import anet.channel.strategy.utils.AmdcThreadPoolExecutor;
import anet.channel.strategy.utils.Utils;
import anet.channel.util.ALog;
import anet.channel.util.ByteCounterInputStream;
import anet.channel.util.Inet64Util;
import com.android.taobao.zstd.ZstdInputStream;
import com.android.taobao.zstd.ZstdStreamInflater;
import com.android.taobao.zstd.dict.ZstdDecompressDict;
import com.anythink.core.p215e.C5263b;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.android.weex_framework.MUSAppMonitor;
import com.ubixnow.ooooo.oO00o00;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: loaded from: classes.dex */
public class DispatchCore {
    public static AtomicInteger seq = new AtomicInteger(0);
    public static HostnameVerifier hostnameVerifier = new HostnameVerifier() { // from class: anet.channel.strategy.dispatch.DispatchCore.1
        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return HttpsURLConnection.getDefaultHostnameVerifier().verify(DispatchConstants.getAmdcServerDomain(), sSLSession);
        }
    };
    public static Random random = new Random();
    public static AtomicBoolean isFirstAmdcRequest = new AtomicBoolean(false);
    public static List<FirstAmdcTask> firstAmdcTaskList = null;

    public static void sendRequest(Map map, AmdcStatistic amdcStatistic) {
        if (map == null || amdcStatistic == null) {
            return;
        }
        String[] amdcServerFixIpv6 = Inet64Util.isIPv6OnlyNetwork() ? DispatchConstants.getAmdcServerFixIpv6() : null;
        if (AwcnConfig.isAllowForceAmdcEnable() && AwcnConfig.isVpnOptOpened() && NetworkStatusHelper.isVpn() && (isFirstAmdcRequest.compareAndSet(false, true) || amdcStatistic.isVpnProxy)) {
            ALog.m356e("awcn.DispatchCore", "[ap]  isFirstAmdcRequest true", amdcStatistic.seqNo, "isVpnOptOpened", Boolean.valueOf(AwcnConfig.isVpnOptOpened()), "isVpnProxy", Boolean.valueOf(amdcStatistic.isVpnProxy));
            HashMap map2 = new HashMap(map);
            String[] strArr = amdcServerFixIpv6;
            FirstAmdcTask firstAmdcTask = new FirstAmdcTask(amdcStatistic, map2, 0, strArr, false);
            FirstAmdcTask firstAmdcTask2 = new FirstAmdcTask(amdcStatistic, map2, 1, strArr, false);
            FirstAmdcTask firstAmdcTask3 = new FirstAmdcTask(amdcStatistic, map2, 2, strArr, false);
            FirstAmdcTask firstAmdcTask4 = new FirstAmdcTask(amdcStatistic, map2, 3, strArr, false);
            AmdcThreadPoolExecutor.submitTask(firstAmdcTask);
            AmdcThreadPoolExecutor.scheduleTask(firstAmdcTask2, 250L);
            AmdcThreadPoolExecutor.scheduleTask(firstAmdcTask3, 500L);
            AmdcThreadPoolExecutor.scheduleTask(firstAmdcTask4, 750L);
            return;
        }
        for (int i = 0; i < 4; i++) {
            HashMap map3 = new HashMap(map);
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strTryStrategyBuildUrl = tryStrategyBuildUrl(map3, null, i, amdcServerFixIpv6, false, amdcStatistic);
            amdcStatistic.tryStrategyBuildUrlTime = System.currentTimeMillis() - jCurrentTimeMillis;
            amdcStatistic.strategyTime = System.currentTimeMillis() - amdcStatistic.buildParamEndTime;
            int iSendOneNetworkRequest = sendOneNetworkRequest(amdcStatistic, strTryStrategyBuildUrl, map3, i);
            if (iSendOneNetworkRequest == 0 || iSendOneNetworkRequest == 2) {
                ALog.m356e("awcn.DispatchCore", "ret status=" + iSendOneNetworkRequest + " ,urlString=" + strTryStrategyBuildUrl, amdcStatistic.seqNo, "retry", Integer.valueOf(i));
                return;
            }
        }
    }

    public static class FirstAmdcTask implements Runnable {
        public AmdcStatistic amdcStatistic;
        public String[] ipv6s;
        public boolean isIpv6Fail;
        public Map map;
        public int retry;
        public int status = -1;
        public IConnStrategy connStrategy = null;

        public FirstAmdcTask(AmdcStatistic amdcStatistic, Map map, int i, String[] strArr, boolean z) {
            this.map = map;
            this.retry = i;
            this.amdcStatistic = amdcStatistic;
            this.ipv6s = strArr;
            this.isIpv6Fail = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            String str = this.amdcStatistic.seqNo + "_[" + this.retry + "]";
            ALog.m356e("awcn.DispatchCore", "[ap] FirstAmdcTask run. ", str, new Object[0]);
            if (this.retry == 0) {
                DispatchCore.clearFirstAmdcTaskList();
            }
            DispatchCore.addFirstAmdcTaskList(this);
            if (this.retry == 0 || !DispatchCore.isExistAmdcTaskReturn(str)) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                String strTryStrategyBuildUrl = DispatchCore.tryStrategyBuildUrl(this.map, this.connStrategy, this.retry, this.ipv6s, this.isIpv6Fail, this.amdcStatistic);
                if (strTryStrategyBuildUrl == null || strTryStrategyBuildUrl.isEmpty()) {
                    ALog.m356e("awcn.DispatchCore", "[ap] start fail, get urlString null!", str, new Object[0]);
                    return;
                }
                this.amdcStatistic.tryStrategyBuildUrlTime = System.currentTimeMillis() - jCurrentTimeMillis;
                this.amdcStatistic.strategyTime = System.currentTimeMillis() - this.amdcStatistic.buildParamEndTime;
                ALog.m356e("awcn.DispatchCore", "[ap] start send, urlString=" + strTryStrategyBuildUrl, str, new Object[0]);
                this.status = DispatchCore.sendOneNetworkRequest(this.amdcStatistic, strTryStrategyBuildUrl, this.map, this.retry);
                ALog.m356e("awcn.DispatchCore", "[ap] end, ret status=" + this.status + " ,urlString=" + strTryStrategyBuildUrl, str, new Object[0]);
            }
        }
    }

    public static synchronized void clearFirstAmdcTaskList() {
        List<FirstAmdcTask> list = firstAmdcTaskList;
        if (list != null && !list.isEmpty()) {
            firstAmdcTaskList.clear();
        }
    }

    public static synchronized void addFirstAmdcTaskList(FirstAmdcTask firstAmdcTask) {
        try {
            if (firstAmdcTaskList == null) {
                firstAmdcTaskList = new ArrayList();
            }
            firstAmdcTaskList.add(firstAmdcTask);
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized boolean isExistAmdcTaskReturn(String str) {
        FirstAmdcTask next;
        try {
            Iterator<FirstAmdcTask> it = firstAmdcTaskList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    return false;
                }
                next = it.next();
                int i = next.status;
                if (i == 0 || i == 2) {
                    break;
                }
                next.connStrategy = null;
            }
            ALog.m356e("awcn.DispatchCore", "[ap] isExistAmdcTaskReturn=true, this task status=" + next.status + " , end task.", "task[" + next.retry + "]", str);
            if (next.connStrategy != null) {
                ConnEvent connEvent = new ConnEvent();
                connEvent.isSuccess = next.status == 0;
                StrategyCenter.getInstance().notifyConnEvent(DispatchConstants.getAmdcServerDomain(), next.connStrategy, connEvent);
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static String tryStrategyBuildUrl(Map map, IConnStrategy iConnStrategy, int i, String[] strArr, boolean z, AmdcStatistic amdcStatistic) {
        String[] amdcServerOverSeaIp;
        String schemeByHost = StrategyCenter.getInstance().getSchemeByHost(DispatchConstants.getAmdcServerDomain(), "http");
        if (i == 0) {
            List<IConnStrategy> listPrepareConnStrategy = DispatchHelper.prepareConnStrategy(schemeByHost, DispatchConstants.getAmdcServerDomain());
            if (listPrepareConnStrategy != null && !listPrepareConnStrategy.isEmpty()) {
                iConnStrategy = listPrepareConnStrategy.remove(0);
            }
            if (iConnStrategy != null) {
                amdcStatistic.isNotConnStrategy = false;
                amdcStatistic.strategyType = 0;
                String strBuildRequestUrl = buildRequestUrl(schemeByHost, iConnStrategy.getIp(), iConnStrategy.getPort(), map, i);
                ALog.m356e("awcn.DispatchCore", "[amdc] buildRequestUrl use connStrategy!, urlString=" + strBuildRequestUrl, amdcStatistic.seqNo, "retry", Integer.valueOf(i));
                return strBuildRequestUrl;
            }
            amdcStatistic.isNotConnStrategy = true;
        }
        if (i == 0 || !amdcStatistic.isUseLocalStrategy) {
            List<IConnStrategy> localDnsConnStrategyListByHost = StrategyCenter.getInstance().getLocalDnsConnStrategyListByHost(DispatchConstants.getAmdcServerDomain());
            if (localDnsConnStrategyListByHost != null && !localDnsConnStrategyListByHost.isEmpty()) {
                iConnStrategy = localDnsConnStrategyListByHost.remove(0);
            }
            amdcStatistic.isUseLocalStrategy = true;
            if (iConnStrategy == null) {
                if (AwcnConfig.isStrategyRetryEnable()) {
                    amdcStatistic.isUseLocalStrategy = false;
                } else {
                    amdcStatistic.strategyType = 5;
                    String strBuildRequestUrl2 = buildRequestUrl(schemeByHost, null, 0, map, i);
                    ALog.m356e("awcn.DispatchCore", "[amdc] buildRequestUrl, local null, use host!, urlString=" + strBuildRequestUrl2, amdcStatistic.seqNo, "retry", Integer.valueOf(i), "isIpv6Fail", Boolean.valueOf(z));
                    return strBuildRequestUrl2;
                }
            } else {
                amdcStatistic.strategyType = 1;
                String strBuildRequestUrl3 = buildRequestUrl(schemeByHost, iConnStrategy.getIp(), iConnStrategy.getPort(), map, i);
                ALog.m356e("awcn.DispatchCore", "[amdc] buildRequestUrl use localDnsStrategy!, urlString=" + strBuildRequestUrl3, amdcStatistic.seqNo, "retry", Integer.valueOf(i));
                return strBuildRequestUrl3;
            }
        }
        if (!amdcStatistic.isUsePreSetVip) {
            amdcStatistic.isUsePreSetVip = true;
            if (strArr != null && strArr.length > 0 && !z) {
                amdcStatistic.strategyType = 2;
                String strBuildRequestUrl4 = buildRequestUrl(schemeByHost, strArr[random.nextInt(strArr.length)], 0, map, i);
                ALog.m356e("awcn.DispatchCore", "[amdc] buildRequestUrl use preset v6 ip!, urlString=" + strBuildRequestUrl4, amdcStatistic.seqNo, "retry", Integer.valueOf(i));
                return strBuildRequestUrl4;
            }
            String[] amdcServerFixIp = DispatchConstants.getAmdcServerFixIp();
            if (amdcServerFixIp != null && amdcServerFixIp.length > 0) {
                amdcStatistic.strategyType = 3;
                String strBuildRequestUrl5 = buildRequestUrl(schemeByHost, amdcServerFixIp[random.nextInt(amdcServerFixIp.length)], 0, map, i);
                ALog.m356e("awcn.DispatchCore", "[amdc] buildRequestUrl use preset v4 ip!, urlString=" + strBuildRequestUrl5, amdcStatistic.seqNo, "retry", Integer.valueOf(i), "isIpv6Fail", Boolean.valueOf(z));
                return strBuildRequestUrl5;
            }
            amdcStatistic.strategyType = 5;
            String strBuildRequestUrl6 = buildRequestUrl(schemeByHost, null, 0, map, i);
            ALog.m356e("awcn.DispatchCore", "[amdc] buildRequestUrl use host!, urlString=" + strBuildRequestUrl6, amdcStatistic.seqNo, "retry", Integer.valueOf(i), "isIpv6Fail", Boolean.valueOf(z));
            return strBuildRequestUrl6;
        }
        if (i == 3 && (amdcServerOverSeaIp = DispatchConstants.getAmdcServerOverSeaIp()) != null && amdcServerOverSeaIp.length > 0) {
            amdcStatistic.strategyType = 4;
            String strBuildRequestUrl7 = buildRequestUrl(schemeByHost, amdcServerOverSeaIp[random.nextInt(amdcServerOverSeaIp.length)], 0, map, i);
            ALog.m356e("awcn.DispatchCore", "[amdc] buildRequestUrl use preset v4 overSea ip!, urlString=" + strBuildRequestUrl7, amdcStatistic.seqNo, "retry", Integer.valueOf(i));
            return strBuildRequestUrl7;
        }
        amdcStatistic.strategyType = 5;
        String strBuildRequestUrl8 = buildRequestUrl(schemeByHost, null, 0, map, i);
        ALog.m356e("awcn.DispatchCore", "[amdc] buildRequestUrl final use host!, urlString=" + strBuildRequestUrl8, amdcStatistic.seqNo, "retry", Integer.valueOf(i), "isIpv6Fail", Boolean.valueOf(z));
        return strBuildRequestUrl8;
    }

    public static String buildRequestUrl(String str, String str2, int i, Map<String, String> map, int i2) {
        StringBuilder sb = new StringBuilder(64);
        sb.append(DispatchHelper.buildRequestUrl(str, str2, i, DispatchConstants.getAmdcServerDomain(), "/amdc/mobileDispatch", i2 == 2));
        TreeMap treeMap = new TreeMap();
        treeMap.put("appkey", map.remove("appkey"));
        treeMap.put("v", map.remove("v"));
        treeMap.put("appVersion", map.remove("appVersion"));
        treeMap.put("cv", map.remove("cv"));
        sb.append('?');
        sb.append(Utils.encodeQueryParams(treeMap, SymbolExpUtil.CHARSET_UTF8));
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:121:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x048c  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x054a A[Catch: all -> 0x052d, TRY_LEAVE, TryCatch #10 {all -> 0x052d, blocks: (B:186:0x051a, B:188:0x0525, B:189:0x0529, B:197:0x0541, B:199:0x054a, B:205:0x0569, B:207:0x0573, B:209:0x0579, B:211:0x057f, B:213:0x0585, B:217:0x0592, B:216:0x0590, B:223:0x05d5, B:224:0x05e0, B:228:0x05ed, B:230:0x0624, B:237:0x063c, B:239:0x064a, B:245:0x0660, B:227:0x05eb, B:193:0x0532, B:195:0x0538), top: B:315:0x051a }] */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0569 A[Catch: all -> 0x052d, TRY_ENTER, TryCatch #10 {all -> 0x052d, blocks: (B:186:0x051a, B:188:0x0525, B:189:0x0529, B:197:0x0541, B:199:0x054a, B:205:0x0569, B:207:0x0573, B:209:0x0579, B:211:0x057f, B:213:0x0585, B:217:0x0592, B:216:0x0590, B:223:0x05d5, B:224:0x05e0, B:228:0x05ed, B:230:0x0624, B:237:0x063c, B:239:0x064a, B:245:0x0660, B:227:0x05eb, B:193:0x0532, B:195:0x0538), top: B:315:0x051a }] */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0738 A[Catch: all -> 0x073e, TryCatch #16 {all -> 0x073e, blocks: (B:277:0x072e, B:279:0x0738, B:283:0x0741), top: B:326:0x072e }] */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0759 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:367:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [anet.channel.strategy.dispatch.DispatchEvent] */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v38 */
    /* JADX WARN: Type inference failed for: r4v49 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int sendOneNetworkRequest(AmdcStatistic amdcStatistic, String str, Map map, int i) {
        StringBuilder sb;
        String str2;
        String str3;
        ?? r4;
        HttpURLConnection httpURLConnection;
        String message;
        HttpURLConnection httpURLConnection2;
        String str4;
        PublicNetworkErrorStatistic publicNetworkErrorStatistic;
        boolean z;
        String str5;
        byte[] bytes;
        int responseCode;
        String str6;
        String str7;
        Object obj;
        String str8;
        String str9;
        DispatchZstdDictEvent dispatchZstdDictEvent;
        String str10;
        String str11;
        String str12;
        long j;
        int length;
        int i2;
        String str13;
        if (amdcStatistic == null) {
            return 1;
        }
        amdcStatistic.oneStartTime = System.currentTimeMillis();
        amdcStatistic.f131st = parseObjectString(map, "st");
        String str14 = amdcStatistic.seqNo;
        if (str14 == null || str14.isEmpty()) {
            sb = new StringBuilder();
            sb.append("AMDC");
            sb.append(seq.incrementAndGet());
        } else {
            sb = new StringBuilder();
            sb.append(amdcStatistic.seqNo);
            sb.append("_");
            sb.append(i);
        }
        String string = sb.toString();
        String string2 = map.get(C5263b.a.f18272H).toString();
        if (string2 != null && !string2.isEmpty()) {
            amdcStatistic.domainCount = string2.split(TextNode.PADDING_TEXT) != null ? string2.split(TextNode.PADDING_TEXT).length : 0;
        }
        ALog.m356e("awcn.DispatchCore", "[ap] send amdc request isVpnProxy=" + amdcStatistic.isVpnProxy, string, "retry", Integer.valueOf(i), "url", str, "\nhost", string2);
        ENV env = (ENV) map.remove("Env");
        String str15 = (String) map.remove("networkId");
        try {
            URL url = new URL(str);
            amdcStatistic.host = url.getHost();
            amdcStatistic.url = url.toString();
            httpURLConnection2 = amdcStatistic.isForceCellular ? (HttpURLConnection) NetworkStatusHelper.getCellularNetwork().openConnection(url) : (HttpURLConnection) url.openConnection();
            try {
                httpURLConnection2.setConnectTimeout(AwcnConfig.getAmdcTimeout());
                httpURLConnection2.setReadTimeout(AwcnConfig.getAmdcTimeout());
                httpURLConnection2.setRequestMethod("POST");
                httpURLConnection2.setDoOutput(true);
                httpURLConnection2.setDoInput(true);
                httpURLConnection2.addRequestProperty("Connection", "close");
                String path = url.getPath();
                str4 = DispatchConstants.getAmdcServerDomain() + path;
                long jCurrentTimeMillis = System.currentTimeMillis();
                amdcStatistic.onePreParamStartTime = jCurrentTimeMillis;
                try {
                    amdcStatistic.onePreParamTime = jCurrentTimeMillis - amdcStatistic.oneStartTime;
                    publicNetworkErrorStatistic = new PublicNetworkErrorStatistic(str4, url.toString(), "zstd-d");
                    publicNetworkErrorStatistic.strArg2 = "not_exist_dict";
                    z = EncodingHelper.isZstdValid() && AwcnConfig.isZstdDictDecompressOpened() && AwcnConfig.isZstdDictDecompressWhiteList(str4) && AwcnConfig.isZstdDictDecompressChannelEnable();
                    if (z) {
                        publicNetworkErrorStatistic.val3 = 1L;
                        httpURLConnection2.addRequestProperty("Accept-Encoding", "gzip, zstd-d");
                        publicNetworkErrorStatistic.strArg3 = "expect_zstd-d";
                        ZstdAttributes zstdAttributesByUrlKey = ZstdDictHelper.getZstdAttributesByUrlKey(str4, string);
                        if (zstdAttributesByUrlKey != null) {
                            if (path != null && !path.isEmpty() && !path.endsWith("/")) {
                                path = path + "/";
                            }
                            if (path == null || (str13 = zstdAttributesByUrlKey.matchPath) == null || !path.startsWith(str13)) {
                                ALog.m356e("awcn.DispatchCore", "[zstd-d] request match fail!", string, "matchPath", zstdAttributesByUrlKey.matchPath, "urlKey", str4);
                            } else {
                                ALog.m356e("awcn.DispatchCore", "[zstd-d] request match success!", string, "matchPath", zstdAttributesByUrlKey.matchPath);
                                String dictKeyByZstdAttributes = ZstdDictHelper.getDictKeyByZstdAttributes(str4, zstdAttributesByUrlKey, string);
                                if (dictKeyByZstdAttributes == null || dictKeyByZstdAttributes.isEmpty() || ZstdDictHelper.isAbandon(str4, dictKeyByZstdAttributes, string)) {
                                    ALog.m356e("awcn.DispatchCore", "[zstd-d] dict not abandon, dictKey null, urlKey=" + str4, string, new Object[0]);
                                } else {
                                    zstdAttributesByUrlKey.setCanUpdate(false);
                                    httpURLConnection2.addRequestProperty("Sec-Available-Dictionary", dictKeyByZstdAttributes);
                                    publicNetworkErrorStatistic.strArg2 = "exist_dict";
                                    ALog.m356e("awcn.DispatchCore", "[zstd-d] dict not abandon, can add Sec-Available-Dictionary=" + dictKeyByZstdAttributes + " ,urlKey=" + str4, string, new Object[0]);
                                }
                            }
                        }
                    } else {
                        publicNetworkErrorStatistic.val3 = 0L;
                        httpURLConnection2.addRequestProperty("Accept-Encoding", "gzip");
                        publicNetworkErrorStatistic.strArg3 = "expect_gzip";
                    }
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    amdcStatistic.oneAcceptEncodeStartTime = jCurrentTimeMillis2;
                    str5 = "zstd-d";
                    amdcStatistic.oneAcceptEncodeTime = jCurrentTimeMillis2 - amdcStatistic.onePreParamStartTime;
                    httpURLConnection2.setInstanceFollowRedirects(false);
                    if (url.getProtocol().equals("https")) {
                        ((HttpsURLConnection) httpURLConnection2).setHostnameVerifier(hostnameVerifier);
                    }
                    OutputStream outputStream = httpURLConnection2.getOutputStream();
                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                    amdcStatistic.onePostGetStreamStartTime = jCurrentTimeMillis3;
                    amdcStatistic.onePostGetStreamTime = jCurrentTimeMillis3 - amdcStatistic.oneAcceptEncodeStartTime;
                    bytes = Utils.encodeQueryParams(map, SymbolExpUtil.CHARSET_UTF8).getBytes();
                    long jCurrentTimeMillis4 = System.currentTimeMillis();
                    amdcStatistic.onePostEncodeParamStartTime = jCurrentTimeMillis4;
                    amdcStatistic.onePostEncodeParamTime = jCurrentTimeMillis4 - amdcStatistic.onePostGetStreamStartTime;
                    outputStream.write(bytes);
                    long jCurrentTimeMillis5 = System.currentTimeMillis();
                    amdcStatistic.onePostWriteStartTime = jCurrentTimeMillis5;
                    amdcStatistic.onePostWriteTime = jCurrentTimeMillis5 - amdcStatistic.onePostEncodeParamStartTime;
                    long jCurrentTimeMillis6 = System.currentTimeMillis();
                    amdcStatistic.onePostStartTime = jCurrentTimeMillis6;
                    amdcStatistic.onePostTime = jCurrentTimeMillis6 - amdcStatistic.oneAcceptEncodeStartTime;
                    responseCode = httpURLConnection2.getResponseCode();
                    long jCurrentTimeMillis7 = System.currentTimeMillis();
                    amdcStatistic.oneResponseStartTime = jCurrentTimeMillis7;
                    amdcStatistic.oneResponseTime = jCurrentTimeMillis7 - amdcStatistic.onePostStartTime;
                    if (ALog.isPrintLog(1)) {
                        ALog.m354d("awcn.DispatchCore", "amdc response. code: " + responseCode, string, "\nheaders", httpURLConnection2.getHeaderFields());
                    }
                    try {
                        String host = httpURLConnection2.getURL().getHost();
                        int port = httpURLConnection2.getURL().getPort();
                        amdcStatistic.f129ip = host;
                        amdcStatistic.port = port;
                    } catch (Exception e) {
                        ALog.m354d("awcn.DispatchCore", "amdc get ip port fail! e=" + e.toString(), string, new Object[0]);
                    }
                    String headerField = httpURLConnection2.getHeaderField("x-am-rm");
                    amdcStatistic.f130rm = headerField;
                    amdcStatistic.amdcType = "l".equalsIgnoreCase(headerField) ? 1 : 0;
                } catch (Throwable th) {
                    th = th;
                    httpURLConnection = httpURLConnection2;
                    str2 = "awcn.DispatchCore";
                    str3 = "http disconnect failed";
                }
            } catch (Throwable th2) {
                th = th2;
                httpURLConnection = httpURLConnection2;
                str2 = "awcn.DispatchCore";
                str3 = "http disconnect failed";
            }
        } catch (Throwable th3) {
            th = th3;
            str2 = "awcn.DispatchCore";
            str3 = "http disconnect failed";
            r4 = 0;
            httpURLConnection = null;
        }
        try {
            if (responseCode == 200) {
                httpURLConnection = httpURLConnection2;
                str6 = "awcn.DispatchCore";
                str7 = "http disconnect failed";
                obj = null;
                try {
                    String headerField2 = httpURLConnection.getHeaderField("x-am-code");
                    if (MUSAppMonitor.AvailErrorCode.TEMPLATE_ERROR.equals(headerField2)) {
                        try {
                            if ("l".equalsIgnoreCase(amdcStatistic.f130rm)) {
                                str9 = null;
                            } else {
                                try {
                                    String headerField3 = httpURLConnection.getHeaderField("x-am-sign");
                                    if (TextUtils.isEmpty(headerField3)) {
                                        commitStatistic(amdcStatistic, oO00o00.ubix_show_error, "response sign is empty", i, 1, "");
                                        try {
                                            httpURLConnection.disconnect();
                                            return 1;
                                        } catch (Exception e2) {
                                            ALog.m355e(str6, str7, null, e2, new Object[0]);
                                            return 1;
                                        }
                                    }
                                    str9 = headerField3;
                                } catch (Throwable th4) {
                                    th = th4;
                                    r4 = 0;
                                }
                                String str16 = str6;
                                str3 = str7;
                                str2 = str16;
                            }
                            String contentEncoding = httpURLConnection.getContentEncoding();
                            amdcStatistic.contentEncode = contentEncoding;
                            long jCurrentTimeMillis8 = System.currentTimeMillis();
                            InputStream inputStream = httpURLConnection.getInputStream();
                            try {
                                amdcStatistic.oneInputStreamTime = System.currentTimeMillis() - jCurrentTimeMillis8;
                                String headerField4 = httpURLConnection.getHeaderField("Use-As-Dictionary");
                                String headerField5 = httpURLConnection.getHeaderField("Latest-Dictionary");
                                if (headerField5 != null) {
                                    try {
                                        ZstdAttributes zstdAttributesByUrlKey2 = ZstdDictHelper.getZstdAttributesByUrlKey(str4, string);
                                        if (zstdAttributesByUrlKey2 == null || zstdAttributesByUrlKey2.isCanUpdate()) {
                                            str6 = str6;
                                        } else {
                                            zstdAttributesByUrlKey2.setAbandon(true);
                                            str6 = str6;
                                            try {
                                                ALog.m356e(str6, "[zstd-d] dict using, not can update, set dict abandon", string, new Object[0]);
                                                str5 = str5;
                                            } catch (Throwable th5) {
                                                th = th5;
                                                r4 = 0;
                                                String str162 = str6;
                                                str3 = str7;
                                                str2 = str162;
                                            }
                                        }
                                        boolean zEqualsIgnoreCase = str5.equalsIgnoreCase(contentEncoding);
                                        publicNetworkErrorStatistic.strArg5 = (EncodingHelper.isZstdValid() || !zEqualsIgnoreCase) ? "not_zstd_notReady_use" : "is_zstd_notReady_use";
                                        if (headerField4 == null && headerField5 == null && !zEqualsIgnoreCase) {
                                            str10 = str15;
                                            str11 = str9;
                                            dispatchZstdDictEvent = null;
                                        } else {
                                            dispatchZstdDictEvent = new DispatchZstdDictEvent(z, str4, contentEncoding, headerField4, headerField5);
                                            str10 = str15;
                                            str11 = str9;
                                        }
                                        long jCurrentTimeMillis9 = System.currentTimeMillis();
                                        amdcStatistic.oneResponseHeaderStartTime = jCurrentTimeMillis9;
                                        String str17 = str10;
                                        String str18 = str6;
                                        try {
                                            amdcStatistic.oneResponseHeaderTime = jCurrentTimeMillis9 - amdcStatistic.oneResponseStartTime;
                                            String str19 = str11;
                                            str3 = str7;
                                            try {
                                                String answer = readAnswer(inputStream, "gzip".equalsIgnoreCase(contentEncoding), dispatchZstdDictEvent, httpURLConnection.getContentLength(), publicNetworkErrorStatistic, string, amdcStatistic);
                                                long jCurrentTimeMillis10 = System.currentTimeMillis();
                                                amdcStatistic.oneReceiveDataStartTime = jCurrentTimeMillis10;
                                                amdcStatistic.oneReceiveDataTime = jCurrentTimeMillis10 - amdcStatistic.oneResponseHeaderStartTime;
                                                str2 = str18;
                                                try {
                                                    ALog.m356e(str2, "amdc response body", string, "\nbody", answer, "\nisVpnProxy", Boolean.valueOf(amdcStatistic.isVpnProxy), "requestMode", amdcStatistic.f130rm);
                                                    long length2 = bytes.length;
                                                    if (httpURLConnection.getContentLength() > 0) {
                                                        length = httpURLConnection.getContentLength();
                                                    } else if (answer == null || answer.isEmpty()) {
                                                        str12 = str;
                                                        j = 0;
                                                        commitFlow(str12, length2, j);
                                                        if (!TextUtils.isEmpty(answer)) {
                                                            commitStatistic(amdcStatistic, "-1002", "read answer error", i, 1, "");
                                                            try {
                                                                httpURLConnection.disconnect();
                                                                return 1;
                                                            } catch (Exception e3) {
                                                                ALog.m355e(str2, str3, null, e3, new Object[0]);
                                                                return 1;
                                                            }
                                                        }
                                                        if (!"l".equalsIgnoreCase(amdcStatistic.f130rm)) {
                                                            IAmdcSign sign = AmdcRuntimeInfo.getSign();
                                                            String strSign = sign != null ? sign.sign(answer) : null;
                                                            if (!strSign.equalsIgnoreCase(str19)) {
                                                                publicNetworkErrorStatistic.strArg4 = "2";
                                                                ZstdDictHelper.LruCache<String, byte[]> lruCache = ZstdDictHelper.zstdDcitLruCache;
                                                                publicNetworkErrorStatistic.val4 = lruCache == null ? 0L : lruCache.dictSumLen;
                                                                ALog.m356e(str2, "check ret sign failed", string, "retSign", str19, "checkSign", strSign);
                                                                long jCurrentTimeMillis11 = System.currentTimeMillis();
                                                                amdcStatistic.oneCheckSignStartTime = jCurrentTimeMillis11;
                                                                amdcStatistic.oneCheckSignTime = jCurrentTimeMillis11 - amdcStatistic.oneReceiveDataStartTime;
                                                                commitStatistic(amdcStatistic, "-1003", "check sign failed", i, 1, "");
                                                                try {
                                                                    httpURLConnection.disconnect();
                                                                    return 1;
                                                                } catch (Exception e4) {
                                                                    ALog.m355e(str2, str3, null, e4, new Object[0]);
                                                                    return 1;
                                                                }
                                                            }
                                                        }
                                                        try {
                                                            long jCurrentTimeMillis12 = System.currentTimeMillis();
                                                            amdcStatistic.oneCheckSignStartTime = jCurrentTimeMillis12;
                                                            amdcStatistic.oneCheckSignTime = jCurrentTimeMillis12 - amdcStatistic.oneReceiveDataStartTime;
                                                            try {
                                                                publicNetworkErrorStatistic.strArg4 = "1";
                                                                ZstdDictHelper.LruCache<String, byte[]> lruCache2 = ZstdDictHelper.zstdDcitLruCache;
                                                                publicNetworkErrorStatistic.val4 = lruCache2 == null ? 0L : lruCache2.dictSumLen;
                                                                AppMonitor.getInstance().commitStat(publicNetworkErrorStatistic);
                                                                ALog.m356e(str2, "[zstd-d] commitErrorStatistic amdc ps=" + publicNetworkErrorStatistic.toString(), string, new Object[0]);
                                                                JSONObject jSONObject = (JSONObject) new JSONTokener(answer).nextValue();
                                                                if (GlobalAppRuntimeInfo.getEnv() != env) {
                                                                    ALog.m359w(str2, "env change, do not notify result", string, new Object[0]);
                                                                    try {
                                                                        httpURLConnection.disconnect();
                                                                    } catch (Exception e5) {
                                                                        ALog.m355e(str2, str3, null, e5, new Object[0]);
                                                                    }
                                                                    return 0;
                                                                }
                                                                if (!NetworkStatusHelper.getUniqueId(NetworkStatusHelper.getStatus()).equals(str17)) {
                                                                    ALog.m356e(str2, "the network has changed ! do not notify result", string, new Object[0]);
                                                                    try {
                                                                        httpURLConnection.disconnect();
                                                                    } catch (Exception e6) {
                                                                        ALog.m355e(str2, str3, null, e6, new Object[0]);
                                                                    }
                                                                    return 0;
                                                                }
                                                                ALog.m356e(str2, "[zstd-d] fireEvent start, isVpnProxy=" + amdcStatistic.isVpnProxy, string, new Object[0]);
                                                                DispatchEvent dispatchEvent = new DispatchEvent(1, jSONObject, amdcStatistic);
                                                                try {
                                                                    HttpDispatcher.getInstance().fireEvent(dispatchEvent);
                                                                    long jCurrentTimeMillis13 = System.currentTimeMillis();
                                                                    amdcStatistic.oneStrategyParseStartTime = jCurrentTimeMillis13;
                                                                    amdcStatistic.oneStrategyParseTime = jCurrentTimeMillis13 - amdcStatistic.oneCheckSignStartTime;
                                                                    ALog.m356e(str2, "[zstd-d] fireEvent end, isVpnProxy=" + amdcStatistic.isVpnProxy, string, new Object[0]);
                                                                    commitStatistic(amdcStatistic, headerField2, "request success", i, 0, getAccessPoint(dispatchEvent));
                                                                    ALog.m356e(str2, "[zstd-d] amdc SUCCESS", string, new Object[0]);
                                                                    try {
                                                                        httpURLConnection.disconnect();
                                                                    } catch (Exception e7) {
                                                                        ALog.m355e(str2, str3, null, e7, new Object[0]);
                                                                    }
                                                                    return 0;
                                                                } catch (JSONException unused) {
                                                                    r4 = dispatchEvent;
                                                                    try {
                                                                        DispatchEvent dispatchEvent2 = new DispatchEvent(0, null, amdcStatistic);
                                                                        HttpDispatcher.getInstance().fireEvent(dispatchEvent2);
                                                                        ALog.m356e(str2, "resolve amdc anser failed", string, new Object[0]);
                                                                        commitStatistic(amdcStatistic, "-1004", "resolve answer failed", i, 1, getAccessPoint(dispatchEvent2));
                                                                        try {
                                                                            httpURLConnection.disconnect();
                                                                            return 1;
                                                                        } catch (Exception e8) {
                                                                            ALog.m355e(str2, str3, null, e8, new Object[0]);
                                                                            return 1;
                                                                        }
                                                                    } catch (Throwable th6) {
                                                                        th = th6;
                                                                    }
                                                                }
                                                            } catch (JSONException unused2) {
                                                                r4 = 0;
                                                            }
                                                        } catch (Throwable th7) {
                                                            th = th7;
                                                            r4 = bytes;
                                                        }
                                                    } else {
                                                        length = answer.length();
                                                    }
                                                    j = length;
                                                    str12 = str;
                                                    commitFlow(str12, length2, j);
                                                    if (!TextUtils.isEmpty(answer)) {
                                                    }
                                                } catch (Throwable th8) {
                                                    th = th8;
                                                    r4 = 0;
                                                }
                                            } catch (Throwable th9) {
                                                th = th9;
                                                str2 = str18;
                                                r4 = 0;
                                                message = th.getMessage();
                                                if (TextUtils.isEmpty(message)) {
                                                }
                                                commitStatistic(amdcStatistic, oO00o00.ubix_no_ad, message, i, 1, getAccessPoint(r4));
                                                ALog.m355e(str2, "amdc request fail", string, th, new Object[0]);
                                                if (httpURLConnection != null) {
                                                }
                                            }
                                        } catch (Throwable th10) {
                                            th = th10;
                                            str3 = str7;
                                        }
                                    } catch (Throwable th11) {
                                        th = th11;
                                        str6 = str6;
                                    }
                                }
                            } catch (Throwable th12) {
                                th = th12;
                                str3 = str7;
                                str2 = str6;
                            }
                        } catch (Throwable th13) {
                            th = th13;
                            String str20 = str6;
                            str3 = str7;
                            str2 = str20;
                        }
                    } else {
                        try {
                            if (!MUSAppMonitor.AvailErrorCode.JSLOG_ERROR.equals(headerField2)) {
                                try {
                                    int i3 = MUSAppMonitor.AvailErrorCode.CUSTOM_ERROR.equals(headerField2) ? 2 : 1;
                                    str8 = str7;
                                    try {
                                        commitStatistic(amdcStatistic, headerField2, "return code: " + headerField2, i, i3, "");
                                        try {
                                            httpURLConnection.disconnect();
                                        } catch (Exception e9) {
                                            ALog.m355e(str6, str8, null, e9, new Object[0]);
                                        }
                                        return i3;
                                    } catch (Throwable th14) {
                                        th = th14;
                                        r4 = 0;
                                        str2 = str6;
                                        str3 = str8;
                                        message = th.getMessage();
                                        if (TextUtils.isEmpty(message)) {
                                        }
                                        commitStatistic(amdcStatistic, oO00o00.ubix_no_ad, message, i, 1, getAccessPoint(r4));
                                        ALog.m355e(str2, "amdc request fail", string, th, new Object[0]);
                                        if (httpURLConnection != null) {
                                        }
                                    }
                                } catch (Throwable th15) {
                                    th = th15;
                                }
                            }
                        } catch (Throwable th16) {
                            th = th16;
                            str8 = str7;
                        }
                    }
                } catch (Throwable th17) {
                    th = th17;
                    str2 = str6;
                    str3 = str7;
                }
                message = th.getMessage();
                if (TextUtils.isEmpty(message)) {
                    message = th.toString();
                }
                commitStatistic(amdcStatistic, oO00o00.ubix_no_ad, message, i, 1, getAccessPoint(r4));
                ALog.m355e(str2, "amdc request fail", string, th, new Object[0]);
                if (httpURLConnection != null) {
                    return 1;
                }
                try {
                    httpURLConnection.disconnect();
                    return 1;
                } catch (Exception e10) {
                    ALog.m355e(str2, str3, null, e10, new Object[0]);
                    return 1;
                }
            }
            if (responseCode == 302 || responseCode == 307) {
                try {
                    int i4 = AwcnConfig.isAmdcLocationRetryEnable() ? 1 : 2;
                    amdcStatistic.locationUrl = httpURLConnection2.getHeaderField("Location");
                    ALog.m356e("awcn.DispatchCore", "amdc response. code: " + responseCode, string, "isAmdcLocationRetryEnable", Boolean.valueOf(AwcnConfig.isAmdcLocationRetryEnable()), "\nheaders", httpURLConnection2.getHeaderFields());
                    i2 = i4;
                } catch (Throwable th18) {
                    th = th18;
                    httpURLConnection = httpURLConnection2;
                    str6 = "awcn.DispatchCore";
                    str7 = "http disconnect failed";
                    obj = null;
                }
            } else {
                i2 = 1;
            }
            httpURLConnection = httpURLConnection2;
            obj = null;
            str6 = "awcn.DispatchCore";
            try {
                commitStatistic(amdcStatistic, String.valueOf(responseCode), "response code not 200", i, i2, "");
                try {
                    httpURLConnection.disconnect();
                } catch (Exception e11) {
                    ALog.m355e(str6, "http disconnect failed", null, e11, new Object[0]);
                }
                return i2;
            } catch (Throwable th19) {
                th = th19;
                str7 = "http disconnect failed";
            }
            message = th.getMessage();
            if (TextUtils.isEmpty(message)) {
            }
            commitStatistic(amdcStatistic, oO00o00.ubix_no_ad, message, i, 1, getAccessPoint(r4));
            ALog.m355e(str2, "amdc request fail", string, th, new Object[0]);
            if (httpURLConnection != null) {
            }
        } finally {
        }
        r4 = obj;
        str2 = str6;
        str3 = str7;
    }

    public static String parseObjectString(Map map, String str) {
        Object obj;
        if (map == null || map.isEmpty() || str == null || str.isEmpty() || (obj = map.get(str)) == null || !(obj instanceof String)) {
            return "";
        }
        return (String) obj;
    }

    public static String getAccessPoint(DispatchEvent dispatchEvent) {
        if (dispatchEvent == null) {
            return "def";
        }
        return dispatchEvent.accessPoint;
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x0309 A[Catch: all -> 0x0305, TryCatch #22 {all -> 0x0305, blocks: (B:159:0x02fd, B:163:0x0309, B:165:0x0313, B:168:0x0326, B:169:0x032f, B:166:0x031e), top: B:195:0x02fd }] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0313 A[Catch: all -> 0x0305, TryCatch #22 {all -> 0x0305, blocks: (B:159:0x02fd, B:163:0x0309, B:165:0x0313, B:168:0x0326, B:169:0x032f, B:166:0x031e), top: B:195:0x02fd }] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x031e A[Catch: all -> 0x0305, TryCatch #22 {all -> 0x0305, blocks: (B:159:0x02fd, B:163:0x0309, B:165:0x0313, B:168:0x0326, B:169:0x032f, B:166:0x031e), top: B:195:0x02fd }] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0326 A[Catch: all -> 0x0305, TryCatch #22 {all -> 0x0305, blocks: (B:159:0x02fd, B:163:0x0309, B:165:0x0313, B:168:0x0326, B:169:0x032f, B:166:0x031e), top: B:195:0x02fd }] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x032f A[Catch: all -> 0x0305, TRY_LEAVE, TryCatch #22 {all -> 0x0305, blocks: (B:159:0x02fd, B:163:0x0309, B:165:0x0313, B:168:0x0326, B:169:0x032f, B:166:0x031e), top: B:195:0x02fd }] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0366 A[Catch: all -> 0x0361, TryCatch #1 {all -> 0x0361, blocks: (B:177:0x035b, B:182:0x0366, B:184:0x0370, B:187:0x0383, B:188:0x038c, B:185:0x037b), top: B:192:0x035b }] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0370 A[Catch: all -> 0x0361, TryCatch #1 {all -> 0x0361, blocks: (B:177:0x035b, B:182:0x0366, B:184:0x0370, B:187:0x0383, B:188:0x038c, B:185:0x037b), top: B:192:0x035b }] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x037b A[Catch: all -> 0x0361, TryCatch #1 {all -> 0x0361, blocks: (B:177:0x035b, B:182:0x0366, B:184:0x0370, B:187:0x0383, B:188:0x038c, B:185:0x037b), top: B:192:0x035b }] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0383 A[Catch: all -> 0x0361, TryCatch #1 {all -> 0x0361, blocks: (B:177:0x035b, B:182:0x0366, B:184:0x0370, B:187:0x0383, B:188:0x038c, B:185:0x037b), top: B:192:0x035b }] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x038c A[Catch: all -> 0x0361, TRY_LEAVE, TryCatch #1 {all -> 0x0361, blocks: (B:177:0x035b, B:182:0x0366, B:184:0x0370, B:187:0x0383, B:188:0x038c, B:185:0x037b), top: B:192:0x035b }] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x02fd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String readAnswer(InputStream inputStream, boolean z, DispatchZstdDictEvent dispatchZstdDictEvent, int i, PublicNetworkErrorStatistic publicNetworkErrorStatistic, String str, AmdcStatistic amdcStatistic) throws Throwable {
        String str2;
        String str3;
        String str4;
        String str5;
        Throwable th;
        String str6;
        ZstdDecompressDict zstdDecompressDict;
        ZstdStreamInflater zstdStreamInflater;
        String str7;
        InputStream base64InputStream;
        int i2;
        int i3;
        int i4;
        Pair pair;
        boolean z2;
        String str8;
        ZstdStreamInflater zstdStreamInflater2;
        StringBuilder sb;
        String str9;
        String str10;
        String str11;
        Throwable th2;
        ByteArrayInputStream byteArrayInputStream;
        InputStream inputStream2;
        GZIPInputStream gZIPInputStream;
        InputStream inputStream3;
        String str12 = "readAnswer decompressDict close";
        String str13 = "readAnswer zstdStreamInflater close";
        InputStream inputStream4 = null;
        ZstdStreamInflater zstdStreamInflater3 = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteCounterInputStream(inputStream).getByteArrayOutputStream(str);
            if (byteArrayOutputStream == null) {
                try {
                    ALog.m356e("awcn.DispatchCore", "readAnswer inputStream null", str, new Object[0]);
                    try {
                        ALog.m356e("awcn.DispatchCore", "readAnswer inputStream null", str, new Object[0]);
                        ALog.m356e("awcn.DispatchCore", "readAnswer zstdStreamInflater null", str, new Object[0]);
                        ALog.m356e("awcn.DispatchCore", "readAnswer decompressDict null", str, new Object[0]);
                    } catch (Throwable th3) {
                        ALog.m356e("awcn.DispatchCore", "readAnswer inputStream close fail, e=" + th3.toString(), str, new Object[0]);
                    }
                    return null;
                } catch (IOException e) {
                    e = e;
                    str7 = "readAnswer inputStream null";
                    base64InputStream = null;
                    zstdDecompressDict = null;
                    str2 = "readAnswer inputStream close fail, e=";
                    str3 = "readAnswer zstdStreamInflater null";
                    str4 = "readAnswer decompressDict null";
                    str5 = "readAnswer decompressDict close";
                    publicNetworkErrorStatistic.strArg4 = "0";
                    ALog.m356e("awcn.DispatchCore", "error=" + e.toString(), str, new Object[0]);
                    if (base64InputStream == null) {
                    }
                    if (base64InputStream != null) {
                    }
                    if (zstdStreamInflater3 == null) {
                    }
                    if (zstdDecompressDict != null) {
                    }
                } catch (Throwable th4) {
                    th = th4;
                    zstdDecompressDict = null;
                    zstdStreamInflater = null;
                    str5 = "readAnswer decompressDict close";
                    str6 = "readAnswer inputStream null";
                    str2 = "readAnswer inputStream close fail, e=";
                    str3 = "readAnswer zstdStreamInflater null";
                    str4 = "readAnswer decompressDict null";
                    if (inputStream4 == null) {
                    }
                    if (inputStream4 != null) {
                    }
                    if (zstdStreamInflater != null) {
                    }
                    if (zstdDecompressDict == null) {
                    }
                }
            } else {
                publicNetworkErrorStatistic.val1 = byteArrayOutputStream.size();
                amdcStatistic.deflateSize = publicNetworkErrorStatistic.val1;
                Pair<ZstdInputStream, Pair<ZstdDecompressDict, ZstdStreamInflater>> zstdInputStream = ZstdResponseHelper.getZstdInputStream(new ByteArrayInputStream(byteArrayOutputStream.toByteArray()), dispatchZstdDictEvent, i, publicNetworkErrorStatistic, str);
                if (zstdInputStream != null) {
                    try {
                        base64InputStream = (InputStream) zstdInputStream.first;
                        pair = (Pair) zstdInputStream.second;
                    } catch (IOException e2) {
                        e = e2;
                        str7 = "readAnswer inputStream null";
                        zstdStreamInflater3 = null;
                        base64InputStream = null;
                        zstdDecompressDict = null;
                        str2 = "readAnswer inputStream close fail, e=";
                        str3 = "readAnswer zstdStreamInflater null";
                        str4 = "readAnswer decompressDict null";
                        str5 = "readAnswer decompressDict close";
                        publicNetworkErrorStatistic.strArg4 = "0";
                        ALog.m356e("awcn.DispatchCore", "error=" + e.toString(), str, new Object[0]);
                        if (base64InputStream == null) {
                        }
                        if (base64InputStream != null) {
                        }
                        if (zstdStreamInflater3 == null) {
                        }
                        if (zstdDecompressDict != null) {
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        inputStream4 = null;
                        zstdDecompressDict = null;
                        zstdStreamInflater = null;
                        str5 = "readAnswer decompressDict close";
                        str6 = "readAnswer inputStream null";
                        str2 = "readAnswer inputStream close fail, e=";
                        str3 = "readAnswer zstdStreamInflater null";
                        str4 = "readAnswer decompressDict null";
                        if (inputStream4 == null) {
                        }
                        if (inputStream4 != null) {
                        }
                        if (zstdStreamInflater != null) {
                        }
                        if (zstdDecompressDict == null) {
                        }
                    }
                } else {
                    pair = null;
                    base64InputStream = null;
                }
                if (pair != null) {
                    zstdDecompressDict = (ZstdDecompressDict) pair.first;
                    try {
                        zstdStreamInflater3 = (ZstdStreamInflater) pair.second;
                    } catch (IOException e3) {
                        e = e3;
                        str7 = "readAnswer inputStream null";
                        zstdStreamInflater3 = null;
                        base64InputStream = null;
                        str2 = "readAnswer inputStream close fail, e=";
                        str3 = "readAnswer zstdStreamInflater null";
                        str4 = "readAnswer decompressDict null";
                        str5 = "readAnswer decompressDict close";
                        publicNetworkErrorStatistic.strArg4 = "0";
                        ALog.m356e("awcn.DispatchCore", "error=" + e.toString(), str, new Object[0]);
                        if (base64InputStream == null) {
                        }
                        if (base64InputStream != null) {
                        }
                        if (zstdStreamInflater3 == null) {
                        }
                        if (zstdDecompressDict != null) {
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        inputStream4 = null;
                        zstdStreamInflater = null;
                        str5 = "readAnswer decompressDict close";
                        str6 = "readAnswer inputStream null";
                        str2 = "readAnswer inputStream close fail, e=";
                        str3 = "readAnswer zstdStreamInflater null";
                        str4 = "readAnswer decompressDict null";
                        if (inputStream4 == null) {
                        }
                        if (inputStream4 != null) {
                        }
                        if (zstdStreamInflater != null) {
                        }
                        if (zstdDecompressDict == null) {
                        }
                    }
                } else {
                    zstdStreamInflater3 = null;
                    zstdDecompressDict = null;
                }
                if (base64InputStream != null) {
                    try {
                        amdcStatistic.realDecompressType = 1;
                        str7 = "readAnswer inputStream null";
                        inputStream3 = base64InputStream;
                    } catch (IOException e4) {
                        e = e4;
                        str7 = "readAnswer inputStream null";
                    } catch (Throwable th7) {
                        th = th7;
                        str7 = "readAnswer inputStream null";
                        inputStream3 = base64InputStream;
                    }
                    try {
                        ALog.m356e("awcn.DispatchCore", "[zstd-d] readAnswer use zstd-d inputStream", str, new Object[0]);
                        base64InputStream = inputStream3;
                        z2 = true;
                    } catch (IOException e5) {
                        e = e5;
                        base64InputStream = inputStream3;
                        str2 = "readAnswer inputStream close fail, e=";
                        str3 = "readAnswer zstdStreamInflater null";
                        str4 = "readAnswer decompressDict null";
                        str5 = "readAnswer decompressDict close";
                        publicNetworkErrorStatistic.strArg4 = "0";
                        ALog.m356e("awcn.DispatchCore", "error=" + e.toString(), str, new Object[0]);
                        if (base64InputStream == null) {
                        }
                        if (base64InputStream != null) {
                        }
                        if (zstdStreamInflater3 == null) {
                        }
                        if (zstdDecompressDict != null) {
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        th = th;
                        str2 = "readAnswer inputStream close fail, e=";
                        str3 = "readAnswer zstdStreamInflater null";
                        zstdStreamInflater = zstdStreamInflater3;
                        inputStream4 = inputStream3;
                        str4 = "readAnswer decompressDict null";
                        str5 = "readAnswer decompressDict close";
                        str6 = str7;
                        if (inputStream4 == null) {
                        }
                        if (inputStream4 != null) {
                        }
                        if (zstdStreamInflater != null) {
                        }
                        if (zstdDecompressDict == null) {
                        }
                    }
                } else {
                    str7 = "readAnswer inputStream null";
                    z2 = false;
                    base64InputStream = null;
                }
                if (!z || z2) {
                    str8 = "readAnswer inputStream close fail, e=";
                    base64InputStream = base64InputStream;
                } else {
                    try {
                        inputStream2 = base64InputStream;
                        try {
                            str8 = "readAnswer inputStream close fail, e=";
                            try {
                                GZIPInputStream gZIPInputStream2 = new GZIPInputStream(new ByteArrayInputStream(byteArrayOutputStream.toByteArray()));
                                try {
                                    publicNetworkErrorStatistic.strArg1 = "real_gzip";
                                    amdcStatistic.realDecompressType = 0;
                                    gZIPInputStream = gZIPInputStream2;
                                    try {
                                        ALog.m356e("awcn.DispatchCore", "[zstd-d] readAnswer use gzip inputStream", str, new Object[0]);
                                        base64InputStream = gZIPInputStream;
                                    } catch (IOException e6) {
                                        e = e6;
                                        base64InputStream = gZIPInputStream;
                                        str3 = "readAnswer zstdStreamInflater null";
                                        str2 = str8;
                                        str4 = "readAnswer decompressDict null";
                                        str5 = "readAnswer decompressDict close";
                                        publicNetworkErrorStatistic.strArg4 = "0";
                                        ALog.m356e("awcn.DispatchCore", "error=" + e.toString(), str, new Object[0]);
                                        if (base64InputStream == null) {
                                        }
                                        if (base64InputStream != null) {
                                        }
                                        if (zstdStreamInflater3 == null) {
                                        }
                                        if (zstdDecompressDict != null) {
                                        }
                                    } catch (Throwable th9) {
                                        th = th9;
                                        th = th;
                                        str3 = "readAnswer zstdStreamInflater null";
                                        zstdStreamInflater = zstdStreamInflater3;
                                        str2 = str8;
                                        inputStream4 = gZIPInputStream;
                                        str4 = "readAnswer decompressDict null";
                                        str5 = "readAnswer decompressDict close";
                                        str6 = str7;
                                        if (inputStream4 == null) {
                                        }
                                        if (inputStream4 != null) {
                                        }
                                        if (zstdStreamInflater != null) {
                                        }
                                        if (zstdDecompressDict == null) {
                                        }
                                    }
                                } catch (IOException e7) {
                                    e = e7;
                                    gZIPInputStream = gZIPInputStream2;
                                } catch (Throwable th10) {
                                    th = th10;
                                    gZIPInputStream = gZIPInputStream2;
                                }
                            } catch (IOException e8) {
                                e = e8;
                                base64InputStream = inputStream2;
                                str3 = "readAnswer zstdStreamInflater null";
                                str2 = str8;
                                str4 = "readAnswer decompressDict null";
                                str5 = "readAnswer decompressDict close";
                                publicNetworkErrorStatistic.strArg4 = "0";
                                ALog.m356e("awcn.DispatchCore", "error=" + e.toString(), str, new Object[0]);
                                if (base64InputStream == null) {
                                }
                                if (base64InputStream != null) {
                                }
                                if (zstdStreamInflater3 == null) {
                                }
                                if (zstdDecompressDict != null) {
                                }
                            } catch (Throwable th11) {
                                th = th11;
                                th = th;
                                str3 = "readAnswer zstdStreamInflater null";
                                zstdStreamInflater = zstdStreamInflater3;
                                str2 = str8;
                                inputStream4 = inputStream2;
                                str4 = "readAnswer decompressDict null";
                                str5 = "readAnswer decompressDict close";
                                str6 = str7;
                                if (inputStream4 == null) {
                                }
                                if (inputStream4 != null) {
                                }
                                if (zstdStreamInflater != null) {
                                }
                                if (zstdDecompressDict == null) {
                                }
                            }
                        } catch (IOException e9) {
                            e = e9;
                            str8 = "readAnswer inputStream close fail, e=";
                        } catch (Throwable th12) {
                            th = th12;
                            str8 = "readAnswer inputStream close fail, e=";
                        }
                    } catch (IOException e10) {
                        e = e10;
                        str8 = "readAnswer inputStream close fail, e=";
                    } catch (Throwable th13) {
                        th = th13;
                        str8 = "readAnswer inputStream close fail, e=";
                        inputStream2 = base64InputStream;
                    }
                }
                if (!z2) {
                    if (base64InputStream == null) {
                        try {
                            byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                        } catch (IOException e11) {
                            e = e11;
                        } catch (Throwable th14) {
                            th = th14;
                            str3 = "readAnswer zstdStreamInflater null";
                            zstdStreamInflater = zstdStreamInflater3;
                            inputStream4 = base64InputStream;
                            str2 = str8;
                        }
                        try {
                            ALog.m356e("awcn.DispatchCore", "[zstd-d] readAnswer use gzip inputStream null, start", str, new Object[0]);
                            publicNetworkErrorStatistic.strArg1 = "real_not";
                            base64InputStream = byteArrayInputStream;
                        } catch (IOException e12) {
                            e = e12;
                            base64InputStream = byteArrayInputStream;
                            str3 = "readAnswer zstdStreamInflater null";
                            str2 = str8;
                            str4 = "readAnswer decompressDict null";
                            str5 = "readAnswer decompressDict close";
                            publicNetworkErrorStatistic.strArg4 = "0";
                            ALog.m356e("awcn.DispatchCore", "error=" + e.toString(), str, new Object[0]);
                            if (base64InputStream == null) {
                            }
                            if (base64InputStream != null) {
                            }
                            if (zstdStreamInflater3 == null) {
                            }
                            if (zstdDecompressDict != null) {
                            }
                        } catch (Throwable th15) {
                            th = th15;
                            zstdStreamInflater = zstdStreamInflater3;
                            str2 = str8;
                            inputStream4 = byteArrayInputStream;
                            str3 = "readAnswer zstdStreamInflater null";
                            str4 = "readAnswer decompressDict null";
                            str5 = "readAnswer decompressDict close";
                            str6 = str7;
                            if (inputStream4 == null) {
                            }
                            if (inputStream4 != null) {
                            }
                            if (zstdStreamInflater != null) {
                            }
                            if (zstdDecompressDict == null) {
                            }
                        }
                    }
                    base64InputStream = new Base64InputStream(base64InputStream, 0);
                }
                try {
                    byte[] bArr = new byte[1024];
                    String str14 = "readAnswer zstdStreamInflater null";
                    try {
                        publicNetworkErrorStatistic.val2 = 0L;
                        sb = new StringBuilder();
                        while (true) {
                            int i5 = base64InputStream.read(bArr);
                            str9 = str14;
                            if (i5 == -1) {
                                break;
                            }
                            String str15 = str12;
                            str11 = str13;
                            try {
                                str10 = str15;
                                zstdStreamInflater2 = zstdStreamInflater3;
                                try {
                                    publicNetworkErrorStatistic.val2 += (long) i5;
                                    sb.append(new String(bArr, 0, i5, SymbolExpUtil.CHARSET_UTF8));
                                    str14 = str9;
                                    str12 = str10;
                                    zstdStreamInflater3 = zstdStreamInflater2;
                                    str13 = str11;
                                } catch (IOException e13) {
                                    e = e13;
                                    str3 = str9;
                                    str5 = str10;
                                    zstdStreamInflater3 = zstdStreamInflater2;
                                    str4 = "readAnswer decompressDict null";
                                    str2 = str8;
                                    str13 = str11;
                                    publicNetworkErrorStatistic.strArg4 = "0";
                                    ALog.m356e("awcn.DispatchCore", "error=" + e.toString(), str, new Object[0]);
                                    if (base64InputStream == null) {
                                    }
                                    if (base64InputStream != null) {
                                    }
                                    if (zstdStreamInflater3 == null) {
                                    }
                                    if (zstdDecompressDict != null) {
                                    }
                                } catch (Throwable th16) {
                                    th2 = th16;
                                    str3 = str9;
                                    str5 = str10;
                                    zstdStreamInflater = zstdStreamInflater2;
                                    th = th2;
                                    str4 = "readAnswer decompressDict null";
                                    inputStream4 = base64InputStream;
                                    str6 = str7;
                                    str2 = str8;
                                    str13 = str11;
                                    if (inputStream4 == null) {
                                    }
                                    if (inputStream4 != null) {
                                    }
                                    if (zstdStreamInflater != null) {
                                    }
                                    if (zstdDecompressDict == null) {
                                    }
                                }
                            } catch (IOException e14) {
                                e = e14;
                                str3 = str9;
                                str5 = str15;
                                str4 = "readAnswer decompressDict null";
                                str2 = str8;
                                str13 = str11;
                                publicNetworkErrorStatistic.strArg4 = "0";
                                ALog.m356e("awcn.DispatchCore", "error=" + e.toString(), str, new Object[0]);
                                if (base64InputStream == null) {
                                }
                                if (base64InputStream != null) {
                                }
                                if (zstdStreamInflater3 == null) {
                                }
                                if (zstdDecompressDict != null) {
                                }
                            } catch (Throwable th17) {
                                th2 = th17;
                                str10 = str15;
                                zstdStreamInflater2 = zstdStreamInflater3;
                                str3 = str9;
                                str5 = str10;
                                zstdStreamInflater = zstdStreamInflater2;
                                th = th2;
                                str4 = "readAnswer decompressDict null";
                                inputStream4 = base64InputStream;
                                str6 = str7;
                                str2 = str8;
                                str13 = str11;
                                if (inputStream4 == null) {
                                }
                                if (inputStream4 != null) {
                                }
                                if (zstdStreamInflater != null) {
                                }
                                if (zstdDecompressDict == null) {
                                }
                            }
                        }
                        str10 = str12;
                        str11 = str13;
                        zstdStreamInflater2 = zstdStreamInflater3;
                    } catch (IOException e15) {
                        e = e15;
                        str5 = str12;
                        str3 = str14;
                        str4 = "readAnswer decompressDict null";
                        str2 = str8;
                    } catch (Throwable th18) {
                        th = th18;
                        str5 = str12;
                        str3 = str14;
                        zstdStreamInflater2 = zstdStreamInflater3;
                        str4 = "readAnswer decompressDict null";
                        str2 = str8;
                    }
                } catch (IOException e16) {
                    e = e16;
                    str3 = "readAnswer zstdStreamInflater null";
                    str2 = str8;
                    str4 = "readAnswer decompressDict null";
                    str5 = "readAnswer decompressDict close";
                } catch (Throwable th19) {
                    th = th19;
                    str3 = "readAnswer zstdStreamInflater null";
                    zstdStreamInflater2 = zstdStreamInflater3;
                    str2 = str8;
                    str4 = "readAnswer decompressDict null";
                    str5 = "readAnswer decompressDict close";
                }
                try {
                    amdcStatistic.inflateSize = publicNetworkErrorStatistic.val2;
                    String string = sb.toString();
                    if (z2) {
                        ALog.m356e("awcn.DispatchCore", "[zstd-d] readAnswer=" + string, str, new Object[0]);
                    }
                    int i6 = 0;
                    try {
                        ALog.m356e("awcn.DispatchCore", "readAnswer inputStream close", str, new Object[0]);
                        base64InputStream.close();
                        if (zstdStreamInflater2 != null) {
                            ALog.m356e("awcn.DispatchCore", str11, str, new Object[0]);
                            zstdStreamInflater2.close();
                            i6 = 0;
                        } else {
                            ALog.m356e("awcn.DispatchCore", str9, str, new Object[0]);
                        }
                        if (zstdDecompressDict != null) {
                            ALog.m356e("awcn.DispatchCore", str10, str, new Object[i6]);
                            zstdDecompressDict.close();
                        } else {
                            ALog.m356e("awcn.DispatchCore", "readAnswer decompressDict null", str, new Object[i6]);
                        }
                    } catch (Throwable th20) {
                        ALog.m356e("awcn.DispatchCore", str8 + th20.toString(), str, new Object[0]);
                    }
                    return string;
                } catch (IOException e17) {
                    e = e17;
                    str3 = str9;
                    str5 = str10;
                    str4 = "readAnswer decompressDict null";
                    str2 = str8;
                    str13 = str11;
                    zstdStreamInflater3 = zstdStreamInflater2;
                } catch (Throwable th21) {
                    th = th21;
                    str3 = str9;
                    str5 = str10;
                    str4 = "readAnswer decompressDict null";
                    str2 = str8;
                    str13 = str11;
                    zstdStreamInflater = zstdStreamInflater2;
                    th = th;
                    inputStream4 = base64InputStream;
                    str6 = str7;
                    if (inputStream4 == null) {
                    }
                    if (inputStream4 != null) {
                    }
                    if (zstdStreamInflater != null) {
                    }
                    if (zstdDecompressDict == null) {
                    }
                }
            }
        } catch (IOException e18) {
            e = e18;
            str7 = "readAnswer inputStream null";
            str2 = "readAnswer inputStream close fail, e=";
            str3 = "readAnswer zstdStreamInflater null";
            str4 = "readAnswer decompressDict null";
            str5 = "readAnswer decompressDict close";
            zstdStreamInflater3 = null;
            base64InputStream = null;
            zstdDecompressDict = null;
        } catch (Throwable th22) {
            str2 = "readAnswer inputStream close fail, e=";
            str3 = "readAnswer zstdStreamInflater null";
            str4 = "readAnswer decompressDict null";
            str5 = "readAnswer decompressDict close";
            th = th22;
            str6 = "readAnswer inputStream null";
            inputStream4 = null;
            zstdDecompressDict = null;
            zstdStreamInflater = null;
        }
        try {
            publicNetworkErrorStatistic.strArg4 = "0";
            ALog.m356e("awcn.DispatchCore", "error=" + e.toString(), str, new Object[0]);
            if (base64InputStream == null) {
                try {
                    ALog.m356e("awcn.DispatchCore", str7, str, new Object[0]);
                } catch (Throwable th23) {
                    ALog.m356e("awcn.DispatchCore", str2 + th23.toString(), str, new Object[0]);
                    return null;
                }
            }
            if (base64InputStream != null) {
                ALog.m356e("awcn.DispatchCore", "readAnswer inputStream close", str, new Object[0]);
                base64InputStream.close();
            }
            if (zstdStreamInflater3 == null) {
                ALog.m356e("awcn.DispatchCore", str13, str, new Object[0]);
                zstdStreamInflater3.close();
                i4 = 0;
            } else {
                i4 = 0;
                ALog.m356e("awcn.DispatchCore", str3, str, new Object[0]);
            }
            if (zstdDecompressDict != null) {
                ALog.m356e("awcn.DispatchCore", str4, str, new Object[i4]);
                return null;
            }
            ALog.m356e("awcn.DispatchCore", str5, str, new Object[i4]);
            zstdDecompressDict.close();
            return null;
        } catch (Throwable th24) {
            str6 = str7;
            th = th24;
            zstdStreamInflater = zstdStreamInflater3;
            inputStream4 = base64InputStream;
            if (inputStream4 == null) {
                i2 = 0;
                try {
                    ALog.m356e("awcn.DispatchCore", str6, str, new Object[0]);
                } catch (Throwable th25) {
                    ALog.m356e("awcn.DispatchCore", str2 + th25.toString(), str, new Object[0]);
                    throw th;
                }
            } else {
                i2 = 0;
            }
            if (inputStream4 != null) {
                ALog.m356e("awcn.DispatchCore", "readAnswer inputStream close", str, new Object[i2]);
                inputStream4.close();
            }
            if (zstdStreamInflater != null) {
                ALog.m356e("awcn.DispatchCore", str13, str, new Object[0]);
                zstdStreamInflater.close();
                i3 = 0;
            } else {
                i3 = 0;
                ALog.m356e("awcn.DispatchCore", str3, str, new Object[0]);
            }
            if (zstdDecompressDict == null) {
                ALog.m356e("awcn.DispatchCore", str4, str, new Object[i3]);
                throw th;
            }
            ALog.m356e("awcn.DispatchCore", str5, str, new Object[i3]);
            zstdDecompressDict.close();
            throw th;
        }
    }

    public static void commitStatistic(AmdcStatistic amdcStatistic, String str, String str2, int i, int i2, String str3) {
        if ((i2 != 1 || i == 2) && GlobalAppRuntimeInfo.isTargetProcess() && amdcStatistic != null) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                amdcStatistic.totalTime = jCurrentTimeMillis - amdcStatistic.startTime;
                amdcStatistic.requestTime = jCurrentTimeMillis - amdcStatistic.oneStartTime;
                amdcStatistic.errorCode = str;
                amdcStatistic.errorMsg = str2;
                amdcStatistic.retryTimes = i;
                amdcStatistic.accessPoint = str3;
                amdcStatistic.ret = i2;
                AppMonitor.getInstance().commitStat(amdcStatistic);
            } catch (Exception unused) {
            }
        }
    }

    public static void commitFlow(String str, long j, long j2) {
        try {
            FlowStat flowStat = new FlowStat();
            flowStat.refer = "amdc";
            flowStat.protocoltype = "http";
            flowStat.req_identifier = str;
            flowStat.upstream = j;
            flowStat.downstream = j2;
            NetworkAnalysis.getInstance().commitFlow(flowStat);
        } catch (Exception e) {
            ALog.m355e("awcn.DispatchCore", "commit flow info failed!", null, e, new Object[0]);
        }
    }
}
