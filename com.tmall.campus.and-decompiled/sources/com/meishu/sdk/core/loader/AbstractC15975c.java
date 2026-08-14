package com.meishu.sdk.core.loader;

import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.anythink.core.p212d.p214b.C5255e;
import com.byazt.p545nl.PluginConstants;
import com.google.gson.Gson;
import com.meishu.sdk.activity.C15897a;
import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.MSAdConfig;
import com.meishu.sdk.core.domain.ClickIdResponse;
import com.meishu.sdk.core.domain.HttpResponse;
import com.meishu.sdk.core.domain.MeishuAdInfo;
import com.meishu.sdk.core.domain.SdkAdInfo;
import com.meishu.sdk.core.exception.C15971a;
import com.meishu.sdk.core.exception.ErrorCodeUtil;
import com.meishu.sdk.core.loader.IAdLoadListener;
import com.meishu.sdk.core.loader.concurrent.C15983e;
import com.meishu.sdk.core.loader.strategy.C15993e;
import com.meishu.sdk.core.loader.strategy.InterfaceC15989a;
import com.meishu.sdk.core.p1175ad.AdType;
import com.meishu.sdk.core.p1175ad.banner.BannerAdLoader;
import com.meishu.sdk.core.p1175ad.draw.DrawAdLoader;
import com.meishu.sdk.core.p1175ad.fullscreenvideo.FullScreenVideoAdLoader;
import com.meishu.sdk.core.p1175ad.interstitial.InterstitialAdLoader;
import com.meishu.sdk.core.p1175ad.paster.PasterAdLoader;
import com.meishu.sdk.core.p1175ad.recycler.RecyclerMixAdLoader;
import com.meishu.sdk.core.p1175ad.reward.RewardVideoLoader;
import com.meishu.sdk.core.p1175ad.splash.SplashAdLoader;
import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16069c;
import com.meishu.sdk.core.utils.C16072d;
import com.meishu.sdk.core.utils.C16074d1;
import com.meishu.sdk.core.utils.C16079f0;
import com.meishu.sdk.core.utils.C16083g1;
import com.meishu.sdk.core.utils.C16084h;
import com.meishu.sdk.core.utils.C16085h0;
import com.meishu.sdk.core.utils.C16086h1;
import com.meishu.sdk.core.utils.C16087i;
import com.meishu.sdk.core.utils.C16088i0;
import com.meishu.sdk.core.utils.C16090j;
import com.meishu.sdk.core.utils.C16094k0;
import com.meishu.sdk.core.utils.C16101m1;
import com.meishu.sdk.core.utils.C16112q0;
import com.meishu.sdk.core.utils.C16114r;
import com.meishu.sdk.core.utils.C16115r0;
import com.meishu.sdk.core.utils.C16123u;
import com.meishu.sdk.core.utils.C16126v;
import com.meishu.sdk.core.utils.C16127v0;
import com.meishu.sdk.core.utils.C16135y0;
import com.meishu.sdk.core.utils.InterfaceC16134y;
import com.meishu.sdk.core.utils.InterfaceC16136z;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.core.utils.PackageBean;
import com.meishu.sdk.core.utils.SdkHandler;
import com.meishu.sdk.platform.ADPlatformHelper;
import com.meishu.sdk.platform.p1179ms.C16466d;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.Thread;
import java.net.InetAddress;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicLong;
import java.util.zip.GZIPInputStream;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import mtopsdk.common.util.SymbolExpUtil;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.meishu.sdk.core.loader.c */
/* JADX INFO: compiled from: AdLoader.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC15975c<T extends IAdLoadListener> implements IAdLoader {
    public static final String KEY_TOKEN = "KEY_TOKEN";
    private static final String TAG = "AdLoader";
    private static final AtomicLong adCounter;
    private static final Map<AdType, AtomicLong> adTypeCounter;
    private static String checkSupport;
    private static Cipher cryptCipher;
    private static byte[] cryptKey;
    private static String cryptKeyStr;
    private static final Map<String, String> hashParams;
    private static final String[] queryParams;

    /* JADX INFO: renamed from: T1 */
    private long f59881T1;
    private long T10;

    /* JADX INFO: renamed from: T2 */
    private long f59882T2;

    /* JADX INFO: renamed from: T3 */
    private long f59883T3;

    /* JADX INFO: renamed from: T8 */
    private long f59884T8;

    /* JADX INFO: renamed from: T9 */
    private long f59885T9;
    public Integer accept_ad_height;
    public Integer accept_ad_width;
    public String channel;
    public Context context;
    private volatile boolean isLoadSucc;
    private volatile boolean isLoadTimeout;
    public T loaderListener;
    private C15983e loaderManager;
    public String posId;
    public long startLoadTime;

    /* JADX INFO: renamed from: com.meishu.sdk.core.loader.c$a */
    /* JADX INFO: compiled from: AdLoader.java */
    public class a implements InterfaceC16134y {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Map f59886a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Map f59887b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Map f59888c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ Map f59889d;

        public a(Map map, Map map2, Map map3, Map map4) {
            this.f59886a = map;
            this.f59887b = map2;
            this.f59888c = map3;
            this.f59889d = map4;
        }

        @Override // com.meishu.sdk.core.utils.InterfaceC16134y
        public void onFailure(@NotNull IOException iOException) {
            LogUtil.m71802e(AbstractC15975c.TAG, "onFailure: " + iOException);
            if (AbstractC15975c.this.isLoadTimeout) {
                return;
            }
            AbstractC15975c.this.isLoadSucc = true;
            try {
                if (iOException.getMessage().contains("CLEARTEXT")) {
                    AbstractC15975c abstractC15975c = AbstractC15975c.this;
                    abstractC15975c.retryNet(abstractC15975c.getRequestBody("https://sdk.1rtb.net/sdk/req_ad", this.f59886a, this.f59887b, this.f59888c), this.f59889d);
                    return;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            AbstractC15975c.this.handleNoAd(iOException.toString());
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0047  */
        @Override // com.meishu.sdk.core.utils.InterfaceC16134y
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onResponse(HttpResponse<byte[]> httpResponse) throws IOException {
            String strDecode;
            if (AbstractC15975c.this.isLoadTimeout) {
                return;
            }
            AbstractC15975c.this.isLoadSucc = true;
            AbstractC15975c.this.f59885T9 = System.currentTimeMillis();
            if (httpResponse.getErrorCode() == 200) {
                AbstractC15975c.this.onLoadSuccess(httpResponse.getResponseBody(), this.f59889d);
                return;
            }
            Headers header = httpResponse.getHeader();
            if (header != null) {
                String str = header.get("Err_msg");
                strDecode = !TextUtils.isEmpty(str) ? URLDecoder.decode(str, "UTF-8") : "";
            }
            StringBuilder sbM71655a = C15897a.m71655a("http code: ");
            sbM71655a.append(httpResponse.getErrorCode());
            sbM71655a.append(",errMsg=");
            sbM71655a.append(strDecode);
            LogUtil.m71801d(AbstractC15975c.TAG, sbM71655a.toString());
            AbstractC15975c abstractC15975c = AbstractC15975c.this;
            StringBuilder sbM71655a2 = C15897a.m71655a("错误码为：");
            sbM71655a2.append(httpResponse.getErrorCode());
            sbM71655a2.append(",msg=");
            sbM71655a2.append(strDecode);
            abstractC15975c.handleNoAd(sbM71655a2.toString());
            String[] strArr = ErrorCodeUtil.ERROR_REPORT_URL;
            if (strArr == null || strArr.length <= 0) {
                return;
            }
            C16063a0.m71819a(strArr[0], Integer.valueOf(httpResponse.getErrorCode()), httpResponse.getErrorDescription());
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.core.loader.c$b */
    /* JADX INFO: compiled from: AdLoader.java */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (AbstractC15975c.this.isLoadSucc) {
                    return;
                }
                AbstractC15975c.this.isLoadTimeout = true;
                AbstractC15975c.this.handleNoAd("load ad timeout");
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.core.loader.c$c */
    /* JADX INFO: compiled from: AdLoader.java */
    public class c implements InterfaceC16134y {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Map f59892a;

        public c(Map map) {
            this.f59892a = map;
        }

        @Override // com.meishu.sdk.core.utils.InterfaceC16134y
        public void onFailure(@NotNull IOException iOException) {
            LogUtil.m71802e(AbstractC15975c.TAG, "onFailure: " + iOException);
            AbstractC15975c.this.handleNoAd(iOException.toString());
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x002f  */
        @Override // com.meishu.sdk.core.utils.InterfaceC16134y
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onResponse(HttpResponse<byte[]> httpResponse) throws IOException {
            String strDecode;
            if (httpResponse.getErrorCode() == 200) {
                AbstractC15975c.this.onLoadSuccess(httpResponse.getResponseBody(), this.f59892a);
                return;
            }
            Headers header = httpResponse.getHeader();
            if (header != null) {
                String str = header.get("Err_msg");
                strDecode = !TextUtils.isEmpty(str) ? URLDecoder.decode(str, "UTF-8") : "";
            }
            StringBuilder sbM71655a = C15897a.m71655a("http code: ");
            sbM71655a.append(httpResponse.getErrorCode());
            sbM71655a.append(",errMsg=");
            sbM71655a.append(strDecode);
            LogUtil.m71801d(AbstractC15975c.TAG, sbM71655a.toString());
            AbstractC15975c abstractC15975c = AbstractC15975c.this;
            StringBuilder sbM71655a2 = C15897a.m71655a("错误码为：");
            sbM71655a2.append(httpResponse.getErrorCode());
            sbM71655a2.append(",msg=");
            sbM71655a2.append(strDecode);
            abstractC15975c.handleNoAd(sbM71655a2.toString());
            String[] strArr = ErrorCodeUtil.ERROR_REPORT_URL;
            if (strArr == null || strArr.length <= 0) {
                return;
            }
            C16063a0.m71819a(strArr[0], Integer.valueOf(httpResponse.getErrorCode()), httpResponse.getErrorDescription());
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.core.loader.c$d */
    /* JADX INFO: compiled from: AdLoader.java */
    public class d extends RunnableC16036l {
        public d(AbstractC15975c abstractC15975c) {
        }

        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            try {
                List<InetAddress> listAsList = Arrays.asList(InetAddress.getAllByName("sdk.1rtb.net"));
                synchronized (C16123u.class) {
                    C16123u.f60326a = listAsList;
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.core.loader.c$e */
    /* JADX INFO: compiled from: AdLoader.java */
    public class e extends RunnableC16036l {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f59894a;

        public e(AbstractC15975c abstractC15975c, String str) {
            this.f59894a = str;
        }

        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            C16127v0.m71994a(this.f59894a, 1);
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.core.loader.c$f */
    /* JADX INFO: compiled from: AdLoader.java */
    public class f implements InterfaceC16136z<C16112q0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ MeishuAdInfo f59895a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Map f59896b;

        public f(MeishuAdInfo meishuAdInfo, Map map) {
            this.f59895a = meishuAdInfo;
            this.f59896b = map;
        }

        @Override // com.meishu.sdk.core.utils.InterfaceC16136z
        /* JADX INFO: renamed from: a */
        public void mo71711a(C16112q0 c16112q0) throws IOException {
            C16112q0 c16112q02 = c16112q0;
            try {
                if (!c16112q02.f60253a) {
                    LogUtil.m71801d(AbstractC15975c.TAG, "onResponse: 从dUrl请求clickId失败");
                    AbstractC15975c.this.handleNoAd("onResponse: 从dUrl请求clickId失败");
                    return;
                }
                ClickIdResponse clickIdResponse = (ClickIdResponse) C16126v.f60327a.fromJson(c16112q02.f60255c, ClickIdResponse.class);
                if (clickIdResponse != null) {
                    this.f59895a.setClickid(clickIdResponse.getData().getClickid());
                    this.f59895a.setdUrl(new String[]{clickIdResponse.getData().getDstlink()});
                }
                AbstractC15975c.this.loadAd(this.f59895a, this.f59896b);
            } catch (Exception e) {
                LogUtil.m71803e(AbstractC15975c.TAG, "onResponse: ", e);
                AbstractC15975c.this.handleNoAd(e.toString());
            }
        }

        @Override // com.meishu.sdk.core.utils.InterfaceC16136z
        public void onFailure(@NotNull IOException iOException) {
            LogUtil.m71802e(AbstractC15975c.TAG, "onFailure: " + iOException);
            AbstractC15975c.this.handleNoAd(iOException.toString());
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.core.loader.c$g */
    /* JADX INFO: compiled from: AdLoader.java */
    public class g extends RunnableC16036l {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ MeishuAdInfo f59898a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Map f59899b;

        /* JADX INFO: renamed from: com.meishu.sdk.core.loader.c$g$a */
        /* JADX INFO: compiled from: AdLoader.java */
        public class a extends RunnableC16036l {
            public a() {
            }

            @Override // com.meishu.sdk.core.safe.RunnableC16036l
            public void safeRun() {
                C16079f0.m71883a(g.this.f59898a.getDefImage(), false, null);
                C16074d1.m71845b(g.this.f59898a.getReward_tmp_url());
                C16074d1.m71845b(g.this.f59898a.getWebTempUrl());
            }
        }

        public g(MeishuAdInfo meishuAdInfo, Map map) {
            this.f59898a = meishuAdInfo;
            this.f59899b = map;
        }

        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            boolean z;
            C16127v0.m71994a(AbstractC15975c.this.posId, 2);
            String[] rstUrl = this.f59898a.getRstUrl();
            if (rstUrl != null) {
                for (String str : rstUrl) {
                    C16063a0.m71815a(AbstractC15975c.this.getContext(), C16088i0.m71902a(str.replace("__MS_STAT__", AbstractC15975c.this.f59884T8 + "." + AbstractC15975c.this.f59885T9 + "." + AbstractC15975c.this.T10)), new C16087i());
                }
            }
            if (this.f59898a.getMonitorUrl() == null || this.f59898a.getMonitorUrl().length <= 0 || !ADPlatformHelper.checkTypeSupport(AbstractC15975c.this, "MS")) {
                z = false;
            } else {
                z = true;
                this.f59898a.setHasMeishuAd(true);
            }
            AbstractC15975c.this.handleDynamicClick(this.f59898a);
            AbstractC15975c.this.handleCsj(this.f59898a);
            ExecutorService executorService = C16085h0.f60202a;
            C16085h0.b.f60206a.m71901a(new a());
            SdkAdInfo[] sdkAdInfoArrFilterValidSdk = ADPlatformHelper.filterValidSdk(AbstractC15975c.this.getContext(), this.f59898a.getSdk(), AbstractC15975c.this);
            AbstractC15975c abstractC15975c = AbstractC15975c.this;
            abstractC15975c.loaderManager = new C15983e(abstractC15975c.getContext(), AbstractC15975c.this, this.f59898a, this.f59899b);
            if (z) {
                if (this.f59898a.getLayout() != null) {
                    C16069c c16069c = C16069c.a.f60135a;
                    Context context = AbstractC15975c.this.context;
                    c16069c.f60134a = this.f59898a.getLayout();
                    try {
                        String json = new Gson().toJson(c16069c.f60134a);
                        File file = new File(context.getExternalCacheDir(), "ms_cache");
                        if (!file.exists()) {
                            file.mkdirs();
                        }
                        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(new File(file.getAbsolutePath(), "ms_temp.json")));
                        bufferedWriter.write(json);
                        bufferedWriter.flush();
                        bufferedWriter.close();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                MeishuAdInfo meishuAdInfo = this.f59898a;
                try {
                    meishuAdInfo.setEventUrl(C16088i0.m71912a(meishuAdInfo.getSourceEventUrl(), meishuAdInfo.getFrom_id()));
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                AbstractC15975c abstractC15975c2 = AbstractC15975c.this;
                AbstractC15975c.this.loaderManager.f59924f = abstractC15975c2.createMeishuAdDelegate(abstractC15975c2.context, this.f59898a);
            }
            if (sdkAdInfoArrFilterValidSdk != null && sdkAdInfoArrFilterValidSdk.length > 0) {
                AbstractC15975c.this.loaderManager.m71723a(sdkAdInfoArrFilterValidSdk, this.f59898a);
                return;
            }
            if (!z) {
                AbstractC15975c.this.handleNoAd("加载平台为空");
                return;
            }
            C15983e c15983e = AbstractC15975c.this.loaderManager;
            if (c15983e.m71724b(null, c15983e.f59920b)) {
                return;
            }
            c15983e.m71722a(false);
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.core.loader.c$h */
    /* JADX INFO: compiled from: AdLoader.java */
    public class h extends RunnableC16036l {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f59902a;

        public h(String str) {
            this.f59902a = str;
        }

        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            new C16466d(this.f59902a, ErrorCodeUtil.AD_LOAD_ERROR).post(AbstractC15975c.this.loaderListener);
        }
    }

    static {
        HashMap map = new HashMap();
        hashParams = map;
        map.put("device_imei", "");
        adCounter = new AtomicLong();
        adTypeCounter = new HashMap();
        for (AdType adType : AdType.values()) {
            adTypeCounter.put(adType, new AtomicLong());
        }
        queryParams = new String[]{"app_id", "pid", "accept_ad_type", PluginConstants.KEY_SDK_VERSION, "sdk_version_code", "device_os"};
        try {
            cryptKey = new byte[16];
            new SecureRandom().nextBytes(cryptKey);
            cryptKeyStr = C16101m1.m71934a(cryptKey).toLowerCase();
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            cryptCipher = cipher;
            cipher.init(2, new SecretKeySpec(cryptKey, "AES"), new IvParameterSpec(MessageDigest.getInstance("MD5").digest((cryptKeyStr + MSAdConfig.initUUID()).getBytes())));
        } catch (Exception e2) {
            cryptKeyStr = null;
            cryptCipher = null;
            e2.printStackTrace();
        }
    }

    private void asynGetDns() {
        ExecutorService executorService = C16085h0.f60202a;
        C16085h0.b.f60206a.m71901a(new d(this));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:8|(9:94|9|117|10|115|11|12|113|13)|(3:14|(1:16)(1:120)|93)|21|111|22|105|26|27|93) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0080 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x007b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:121:? A[Catch: all -> 0x0039, SYNTHETIC, TRY_ENTER, TRY_LEAVE, TryCatch #14 {, blocks: (B:5:0x0005, B:22:0x0035, B:26:0x003c, B:27:0x003f, B:59:0x007b, B:61:0x0080, B:63:0x0085, B:64:0x0088, B:49:0x0067, B:51:0x006c, B:53:0x0071, B:71:0x00e3, B:73:0x00e9, B:76:0x00f3, B:70:0x00e0, B:65:0x0089, B:67:0x008f), top: B:104:0x0005, inners: #4, #18 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0071 A[Catch: all -> 0x0039, IOException -> 0x0089, TRY_ENTER, TRY_LEAVE, TryCatch #6 {IOException -> 0x0089, blocks: (B:27:0x003f, B:53:0x0071), top: B:94:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x008f A[Catch: all -> 0x00df, TRY_LEAVE, TryCatch #18 {all -> 0x00df, blocks: (B:65:0x0089, B:67:0x008f), top: B:109:0x0089, outer: #14 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e9 A[Catch: all -> 0x0039, Exception -> 0x00f2, TRY_LEAVE, TryCatch #4 {Exception -> 0x00f2, blocks: (B:71:0x00e3, B:73:0x00e9), top: B:91:0x00e3, outer: #14 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x006c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0067 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0085 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private synchronized String decryptBody(byte[] bArr) {
        String str;
        ?? r1;
        GZIPInputStream gZIPInputStream;
        ByteArrayInputStream byteArrayInputStream;
        Exception e2;
        ?? r12;
        ?? r13;
        ByteArrayOutputStream byteArrayOutputStream;
        byte[] bArr2;
        str = "";
        if (bArr != null) {
            Cipher cipher = cryptCipher;
            if (cipher != null) {
                ByteArrayInputStream byteArrayInputStream2 = null;
                ?? r3 = 0;
                try {
                    try {
                        byteArrayInputStream = new ByteArrayInputStream(cipher.doFinal(bArr));
                    } catch (IOException unused) {
                    }
                    try {
                        byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
                            try {
                                bArr2 = new byte[1024];
                            } catch (Exception e3) {
                                e2 = e3;
                                r12 = byteArrayOutputStream;
                                try {
                                    e2.printStackTrace();
                                    if (r12 != 0) {
                                        try {
                                            r12.close();
                                        } catch (IOException unused2) {
                                        }
                                    }
                                    if (gZIPInputStream != null) {
                                        try {
                                            gZIPInputStream.close();
                                        } catch (IOException unused3) {
                                        }
                                    }
                                    if (byteArrayInputStream != null) {
                                        byteArrayInputStream.close();
                                    }
                                    if (TextUtils.isEmpty(str)) {
                                    }
                                    if (TextUtils.isEmpty(str)) {
                                    }
                                    return str;
                                } catch (Throwable th) {
                                    th = th;
                                    byteArrayInputStream2 = byteArrayInputStream;
                                    r1 = r12;
                                    byteArrayInputStream = byteArrayInputStream2;
                                    r13 = r1;
                                    r3 = r13;
                                    if (r3 != 0) {
                                        try {
                                            r3.close();
                                        } catch (IOException unused4) {
                                        }
                                    }
                                    if (gZIPInputStream != null) {
                                        try {
                                            gZIPInputStream.close();
                                        } catch (IOException unused5) {
                                        }
                                    }
                                    if (byteArrayInputStream != null) {
                                        throw th;
                                    }
                                    try {
                                        byteArrayInputStream.close();
                                        throw th;
                                    } catch (IOException unused6) {
                                        throw th;
                                    }
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                r13 = byteArrayOutputStream;
                                r3 = r13;
                                if (r3 != 0) {
                                }
                                if (gZIPInputStream != null) {
                                }
                                if (byteArrayInputStream != null) {
                                }
                            }
                        } catch (Exception e4) {
                            gZIPInputStream = null;
                            e2 = e4;
                            r12 = byteArrayOutputStream;
                        } catch (Throwable th3) {
                            th = th3;
                            gZIPInputStream = null;
                            r13 = byteArrayOutputStream;
                        }
                    } catch (Exception e5) {
                        e = e5;
                        gZIPInputStream = null;
                        e2 = e;
                        r12 = gZIPInputStream;
                        e2.printStackTrace();
                        if (r12 != 0) {
                        }
                        if (gZIPInputStream != null) {
                        }
                        if (byteArrayInputStream != null) {
                        }
                        if (TextUtils.isEmpty(str)) {
                        }
                        if (TextUtils.isEmpty(str)) {
                        }
                        return str;
                    } catch (Throwable th4) {
                        th = th4;
                        gZIPInputStream = null;
                        if (r3 != 0) {
                        }
                        if (gZIPInputStream != null) {
                        }
                        if (byteArrayInputStream != null) {
                        }
                    }
                } catch (Exception e6) {
                    e = e6;
                    byteArrayInputStream = null;
                    gZIPInputStream = null;
                } catch (Throwable th5) {
                    th = th5;
                    r1 = 0;
                    gZIPInputStream = null;
                    byteArrayInputStream = byteArrayInputStream2;
                    r13 = r1;
                    r3 = r13;
                    if (r3 != 0) {
                    }
                    if (gZIPInputStream != null) {
                    }
                    if (byteArrayInputStream != null) {
                    }
                }
                while (true) {
                    int i = gZIPInputStream.read(bArr2);
                    if (i == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr2, 0, i);
                }
                str = byteArrayOutputStream.toString();
                byteArrayOutputStream.close();
                gZIPInputStream.close();
                byteArrayInputStream.close();
            }
            try {
                if (TextUtils.isEmpty(str)) {
                    Cipher cipher2 = Cipher.getInstance("AES/CBC/PKCS7Padding");
                    cryptCipher = cipher2;
                    cipher2.init(2, new SecretKeySpec(cryptKey, "AES"), new IvParameterSpec(MessageDigest.getInstance("MD5").digest((cryptKeyStr + MSAdConfig.initUUID()).getBytes())));
                    str = new String(cryptCipher.doFinal(Base64.decode(bArr, 0)), "UTF-8");
                }
            } catch (Throwable th6) {
                th6.printStackTrace();
            }
            try {
                if (TextUtils.isEmpty(str)) {
                    str = new String(bArr, "UTF-8");
                }
            } catch (Exception e7) {
                e7.printStackTrace();
            }
        }
        return str;
    }

    private Map<String, String> generateParams(Map<String, String> map) {
        Integer num = this.accept_ad_width;
        if (num != null && num.intValue() >= 0) {
            map.put("accept_ad_width", String.valueOf(this.accept_ad_width));
        }
        Integer num2 = this.accept_ad_height;
        if (num2 != null && num2.intValue() >= 0) {
            map.put("accept_ad_height", String.valueOf(this.accept_ad_height));
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Request getRequestBody(String str, Map<String, String> map, Map<String, String> map2, Map<String, String> map3) {
        String str2 = "message=" + map2.get("message") + "&nonce=" + map2.get("nonce") + "&" + ProtocolConst.KEY_SIGNATURE + "=" + map2.get(ProtocolConst.KEY_SIGNATURE) + "&enc=" + map2.get("enc") + "&s0=" + this.f59881T1 + "." + this.f59882T2 + "." + this.f59883T3 + "&s1=" + C16114r.f60260e + "." + C16114r.f60261f + "." + C16063a0.f60105d + "." + C16063a0.f60106e;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if ("app_id".equals(key)) {
                    value = URLEncoder.encode(value);
                }
                if (!TextUtils.isEmpty(key) && !TextUtils.isEmpty(value)) {
                    if (sb.toString().contains("?")) {
                        sb.append("&");
                        sb.append(key);
                        sb.append("=");
                        sb.append(value);
                    } else {
                        sb.append("?");
                        sb.append(key);
                        sb.append("=");
                        sb.append(value);
                    }
                }
            }
        }
        Request.Builder builderUrl = new Request.Builder().url(sb.toString());
        builderUrl.post(RequestBody.create(MediaType.parse("application/x-www-form-urlencoded; charset=utf-8"), str2));
        if (map3 != null) {
            Headers.Builder builder = new Headers.Builder();
            for (Map.Entry<String, String> entry2 : map3.entrySet()) {
                builder.add(entry2.getKey(), entry2.getValue());
            }
            builderUrl.headers(builder.build());
        }
        return builderUrl.build();
    }

    private C16086h1 getUrlFromToken(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return (C16086h1) new Gson().fromJson(new String(C16083g1.m71890a(str.split(SymbolExpUtil.SYMBOL_VERTICALBAR)[1])), C16086h1.class);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleCsj(MeishuAdInfo meishuAdInfo) {
        SdkAdInfo[] sdk = meishuAdInfo.getSdk();
        if (sdk != null) {
            for (SdkAdInfo sdkAdInfo : sdk) {
                if ("CSJ-GM".equals(sdkAdInfo.getSdk())) {
                    sdkAdInfo.setCsjGM(true);
                    C16094k0.f60216b = true;
                    sdkAdInfo.setSdk("CSJ");
                    if ("bidding".equals(sdkAdInfo.getOtype())) {
                        sdkAdInfo.setOtype(C5255e.a.f18114h);
                        sdkAdInfo.setCsjGMBidding(true);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleDynamicClick(MeishuAdInfo meishuAdInfo) {
        StringBuilder sbM71655a = C15897a.m71655a("act_type=");
        sbM71655a.append(meishuAdInfo.getAct_type());
        LogUtil.m71801d(TAG, sbM71655a.toString());
        MeishuAdInfo.DClickData dclk = meishuAdInfo.getDclk();
        if (dclk != null) {
            int power = dclk.getPower();
            if (dclk.getPtime() <= 0 || power >= meishuAdInfo.getPower_index()) {
                return;
            }
            HashMap<String, C16127v0.a> map = C16127v0.f60328a;
            C16127v0.m71994a(meishuAdInfo.getPid(), 6);
        }
    }

    private void handleTimeout() {
        this.isLoadTimeout = false;
        this.isLoadSucc = false;
        if (getAdType() != AdType.SPLASH || getFetchDelay() <= 0) {
            return;
        }
        int i = 500;
        try {
            PackageBean.AdBean adBean = C16115r0.f60278m;
            if (adBean != null && adBean.getSplash() != null) {
                int to = C16115r0.f60278m.getSplash().getTo();
                if (to >= 0) {
                    i = to;
                }
            }
        } catch (Throwable unused) {
        }
        SdkHandler.getInstance().postDelay(new b(), getFetchDelay() + i);
    }

    public static String isSupportTurn() {
        if ((TextUtils.isEmpty(checkSupport) || "false".equalsIgnoreCase(checkSupport)) && AdSdk.getContext() != null) {
            if (C16084h.m71899e(C16114r.m71956a().m71957a("shake_act_type", 0))) {
                checkSupport = "true";
            } else {
                checkSupport = "false";
            }
        }
        return checkSupport;
    }

    private void loadGDTAD(MeishuAdInfo meishuAdInfo, Map<String, Object> map) {
        C16063a0.m71821a(meishuAdInfo.getdUrl()[0], (Map<String, String>) null, new f(meishuAdInfo, map));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onLoadSuccess(byte[] bArr, Map<String, Object> map) {
        try {
            MeishuAdInfo meishuAdInfoFromJson = MeishuAdInfo.fromJson(decryptBody(bArr), getAdType());
            this.T10 = System.currentTimeMillis();
            if (meishuAdInfoFromJson == null) {
                handleNoAd("meishuAdInfo is null");
                return;
            }
            meishuAdInfoFromJson.setPid(this.posId);
            meishuAdInfoFromJson.setLoadedTime(SystemClock.uptimeMillis());
            saveWxAppid(meishuAdInfoFromJson.getWx_appid());
            if (meishuAdInfoFromJson.getTarget_type() == 1 && "GDT".equalsIgnoreCase(meishuAdInfoFromJson.getFrom())) {
                loadGDTAD(meishuAdInfoFromJson, map);
            } else {
                loadAd(meishuAdInfoFromJson, map);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            handleNoAd(e2.toString());
        }
    }

    private void preLoadVideo(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            getUrlFromToken(str);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void retryNet(Request request, Map<String, Object> map) {
        C16063a0.m71823a(request, new c(map));
    }

    private void saveLoadRecord(String str, int i) {
        ExecutorService executorService = C16085h0.f60202a;
        C16085h0.b.f60206a.m71901a(new e(this, str));
    }

    private void saveWxAppid(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        AdSdk.getSharedPreferences().edit().putString("wx_appid", str).apply();
    }

    private Map<String, String> wrapParams(Map<String, String> map) {
        try {
            try {
                Map<String, String> mapWrapParams = AdParallelLoader.wrapParams(map);
                this.f59883T3 = System.currentTimeMillis();
                if (mapWrapParams != null) {
                    return mapWrapParams;
                }
                return null;
            } catch (Exception unused) {
                String hexString = Long.toHexString(((System.currentTimeMillis() / 3) * 3) + 1);
                JSONObject jSONObject = new JSONObject();
                ArrayList arrayList = new ArrayList();
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    String value = entry.getValue();
                    if (hashParams.containsKey(entry.getKey())) {
                        try {
                            value = C16101m1.m71934a(MessageDigest.getInstance("MD5").digest(value.getBytes())).toLowerCase();
                        } catch (Exception unused2) {
                        }
                    }
                    if (!"pid".equals(entry.getKey())) {
                        jSONObject.put(entry.getKey(), value);
                        arrayList.add(entry.getKey() + "=" + value);
                    }
                }
                arrayList.add("5317f4377245bfb8efdc42c45d71bd43");
                arrayList.add(hexString);
                Collections.sort(arrayList);
                HashMap map2 = new HashMap();
                map2.put("message", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                map2.put("nonce", hexString);
                map2.put(ProtocolConst.KEY_SIGNATURE, Base64.encodeToString(MessageDigest.getInstance("SHA-256").digest(TextUtils.join("&", arrayList).getBytes()), 2));
                return map2;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public void clearErrorState() {
    }

    public abstract InterfaceC15986d createDelegate(SdkAdInfo sdkAdInfo, MeishuAdInfo meishuAdInfo);

    public abstract InterfaceC15986d createMeishuAdDelegate(Context context, MeishuAdInfo meishuAdInfo);

    @Override // com.meishu.sdk.core.loader.IAdLoader
    public void destroy() {
        InterfaceC15989a interfaceC15989a;
        C15983e c15983e = this.loaderManager;
        if (c15983e == null || (interfaceC15989a = c15983e.f59922d) == null) {
            return;
        }
        C15993e c15993e = (C15993e) interfaceC15989a;
        Handler handler = c15993e.f59959l;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        try {
            List<InterfaceC15986d> list = c15993e.f59967t;
            if (list == null || list.size() <= 0) {
                return;
            }
            for (InterfaceC15986d interfaceC15986d : c15993e.f59967t) {
                if (interfaceC15986d != null) {
                    try {
                        interfaceC15986d.destroy();
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            }
            c15993e.f59967t.clear();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public Integer getAccept_ad_height() {
        return this.accept_ad_height;
    }

    public Integer getAccept_ad_width() {
        return this.accept_ad_width;
    }

    public AdType getAdType() {
        if (this instanceof RecyclerMixAdLoader) {
            return AdType.FEED_MIX;
        }
        if (this instanceof BannerAdLoader) {
            return AdType.BANNER;
        }
        if (this instanceof SplashAdLoader) {
            return AdType.SPLASH;
        }
        if (this instanceof InterstitialAdLoader) {
            return AdType.INTERSTITIAL;
        }
        if (this instanceof PasterAdLoader) {
            return AdType.PASTER;
        }
        if (this instanceof RewardVideoLoader) {
            return AdType.REWARD;
        }
        if (this instanceof DrawAdLoader) {
            return AdType.DRAW;
        }
        if (this instanceof FullScreenVideoAdLoader) {
            return AdType.FULL_SCREEN_VIDEO;
        }
        return null;
    }

    @Override // com.meishu.sdk.core.loader.IAdLoader
    public Context getContext() {
        return this.context;
    }

    public int getFetchDelay() {
        return 0;
    }

    @Override // com.meishu.sdk.core.loader.IAdLoader
    public T getLoaderListener() {
        return this.loaderListener;
    }

    public String getPosId() {
        return this.posId;
    }

    public long getT1() {
        return this.f59881T1;
    }

    public void handleNoAd(String str) {
        try {
            if (this.loaderListener != null) {
                SdkHandler.getInstance().runOnUiThread(new h(str));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void init(Context context, String str, T t) {
        this.context = context;
        this.posId = str;
        this.loaderListener = t;
    }

    @Override // com.meishu.sdk.core.loader.IAdLoader
    public void loadAd() {
        loadAd(new HashMap());
    }

    public void loadAd(Map<String, Object> map) {
        try {
            if (AdSdk.adConfig() == null) {
                Log.e("meishusdk", "SDK IS NOT INITED ！");
                handleNoAd("SDK IS NOT INITED！");
                return;
            }
            this.startLoadTime = System.currentTimeMillis();
            asynGetDns();
            boolean z = C16090j.f60211b;
            C16090j.m71920b(AdSdk.getContext());
            if (TextUtils.isEmpty(this.posId)) {
                LogUtil.m71802e(TAG, "pid不能为空！");
                handleNoAd("pid不能为空！");
                return;
            }
            AdType adType = getAdType();
            if (adType == null) {
                LogUtil.m71802e(TAG, "AdType is null！");
                handleNoAd("AdType is null！");
                return;
            }
            handleTimeout();
            clearErrorState();
            this.f59881T1 = System.currentTimeMillis();
            Map<String, String> mapGenerateParams = generateParams(C16135y0.m72009b(this.context, this.posId, adType, adCounter.incrementAndGet(), adTypeCounter.get(adType).incrementAndGet()));
            mapGenerateParams.put("msec", this.startLoadTime + "");
            try {
                if (map.containsKey(KEY_TOKEN)) {
                    String str = (String) map.get(KEY_TOKEN);
                    mapGenerateParams.put("token", str);
                    preLoadVideo(str);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            boolean z2 = false;
            if (z) {
                C16072d.b.f60166a.m71841a(true, false);
            }
            if (!TextUtils.isEmpty(this.channel)) {
                mapGenerateParams.put("channel", this.channel);
            }
            if (AdSdk.adConfig().getCanUseSdkPersonalRecommend()) {
                mapGenerateParams.put("impersonal", "0");
            } else {
                mapGenerateParams.put("impersonal", "1");
            }
            this.f59882T2 = System.currentTimeMillis();
            if (cryptCipher != null) {
                mapGenerateParams.put("gzip_crypt_key", cryptKeyStr);
            }
            HashMap map2 = new HashMap();
            map2.put("MS-SDK-Version", "Android-" + mapGenerateParams.get(PluginConstants.KEY_SDK_VERSION));
            map2.put("Content-Type", "application/x-www-form-urlencoded");
            Map<String, String> mapWrapParams = wrapParams(mapGenerateParams);
            HashMap map3 = new HashMap();
            for (String str2 : queryParams) {
                String str3 = mapGenerateParams.get(str2);
                if (!TextUtils.isEmpty(str3)) {
                    map3.put(str2, str3);
                }
            }
            saveLoadRecord(this.posId, 1);
            Request requestBody = getRequestBody((AdSdk.adConfig().secure() == 1 || C16115r0.f60277l == 1) ? "https://sdk.1rtb.net/sdk/req_ad" : "http://sdk.1rtb.net/sdk/req_ad", map3, mapWrapParams, map2);
            this.f59884T8 = System.currentTimeMillis();
            C16063a0.m71823a(requestBody, new a(map3, mapWrapParams, map2, map));
            if (C16115r0.f60284s == 0) {
                Context context = AdSdk.getContext();
                if (AdSdk.adConfig() != null && AdSdk.adConfig().isTest()) {
                    z2 = true;
                }
                if (C15971a.f59865b) {
                    Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                    if (defaultUncaughtExceptionHandler instanceof C15971a.b) {
                        return;
                    }
                    Thread.setDefaultUncaughtExceptionHandler(new C15971a.b(context, z2, defaultUncaughtExceptionHandler));
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            handleNoAd(e2.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadAd(MeishuAdInfo meishuAdInfo, Map<String, Object> map) {
        SdkHandler.runOnMainThread(new g(meishuAdInfo, map));
    }
}
