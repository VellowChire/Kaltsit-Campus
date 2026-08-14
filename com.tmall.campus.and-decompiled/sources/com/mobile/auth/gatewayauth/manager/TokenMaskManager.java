package com.mobile.auth.gatewayauth.manager;

import android.text.TextUtils;
import android.util.LruCache;
import com.mobile.auth.O0Oo0;
import com.mobile.auth.O0Oo000;
import com.mobile.auth.OO0000o;
import com.mobile.auth.OO000OO;
import com.mobile.auth.Oo0OOo;
import com.mobile.auth.gatewayauth.Constant;
import com.mobile.auth.gatewayauth.ExceptionProcessor;
import com.mobile.auth.gatewayauth.ResultCode;
import com.mobile.auth.gatewayauth.annotations.SafeProtector;
import com.mobile.auth.gatewayauth.manager.O000000o;
import com.mobile.auth.gatewayauth.manager.base.Cache;
import com.mobile.auth.gatewayauth.manager.base.CacheKey;
import com.mobile.auth.gatewayauth.model.LoginPhoneInfo;
import com.mobile.auth.gatewayauth.model.MonitorStruct;
import com.mobile.auth.gatewayauth.network.DispatchInfoItem;
import com.mobile.auth.gatewayauth.network.DispatchInfoRespone;
import com.mobile.auth.gatewayauth.network.RequestUtil;
import com.mobile.auth.gatewayauth.network.UTSharedPreferencesHelper;
import com.mobile.auth.gatewayauth.utils.EncryptUtils;
import com.mobile.auth.gatewayauth.utils.O0000OOo;
import com.mobile.auth.gatewayauth.utils.TokenGenerator;
import com.mobile.auth.ooO0Ooo;
import com.nirvana.tools.cache.CacheHandler;
import com.nirvana.tools.cache.CacheManager;
import com.nirvana.tools.cache.SharedPreferenceTemplate;
import com.nirvana.tools.core.CryptUtil;
import com.nirvana.tools.core.ExecutorManager;
import com.nirvana.tools.jsoner.JSONUtils;
import com.nirvana.tools.jsoner.JsonType;
import com.nirvana.tools.requestqueue.Callback;
import com.nirvana.tools.requestqueue.RequestQueue;
import com.nirvana.tools.requestqueue.Response;
import com.nirvana.tools.requestqueue.strategy.ThreadStrategy;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class TokenMaskManager {
    private O00000Oo O000000o;
    private SystemManager O00000Oo;
    private VendorSdkInfoManager O00000o;
    private O00000o O00000o0;
    private O0000O0o O00000oO;
    private TokenGenerator O00000oo;
    private O0Oo000 O0000O0o;
    private CacheHandler O0000Ooo;
    private CacheHandler O0000o0;
    private CacheHandler O0000o00;
    private CacheHandler O0000o0O;
    private CacheManager O0000o0o;
    private volatile Map<String, LoginPhoneInfo> O0000OOo = new ConcurrentHashMap();
    private volatile Cache<LoginPhoneInfo> O0000Oo0 = null;
    private volatile LruCache<String, Cache<String>> O0000Oo = new LruCache<>(10);
    private volatile LruCache<String, Cache<String>> O0000OoO = new LruCache<>(10);

    public TokenMaskManager(O00000Oo o00000Oo, SystemManager systemManager, O00000o o00000o, O0000O0o o0000O0o, VendorSdkInfoManager vendorSdkInfoManager) {
        this.O000000o = o00000Oo;
        this.O00000Oo = systemManager;
        this.O00000o0 = o00000o;
        O0Oo000 o0Oo000O000000o = o00000o.O000000o();
        this.O0000O0o = o0Oo000O000000o;
        this.O00000o = vendorSdkInfoManager;
        this.O00000oO = o0000O0o;
        this.O00000oo = new TokenGenerator(o0Oo000O000000o, this.O00000Oo, vendorSdkInfoManager);
        this.O0000o0o = CacheManager.getInstance(this.O00000Oo.O00000oO());
        O00000Oo();
        O0000OOo.O000000o(new Runnable() { // from class: com.mobile.auth.gatewayauth.manager.TokenMaskManager.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    TokenMaskManager.O000000o(TokenMaskManager.this);
                    TokenMaskManager.O00000Oo(TokenMaskManager.this);
                    TokenMaskManager.O00000o0(TokenMaskManager.this);
                } catch (Throwable th) {
                    try {
                        ExceptionProcessor.processException(th);
                    } catch (Throwable th2) {
                        ExceptionProcessor.processException(th2);
                    }
                }
            }
        });
    }

    public static /* synthetic */ String O000000o(TokenMaskManager tokenMaskManager, String str, String str2, boolean z, LoginPhoneInfo loginPhoneInfo) {
        try {
            return tokenMaskManager.O000000o(str, str2, z, loginPhoneInfo);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    private String O000000o(String str, CacheKey cacheKey, long j) {
        try {
            return popToken(str, cacheKey, this.O0000Ooo, this.O0000Oo, j);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    private String O000000o(String str, String str2, CacheKey cacheKey, long j) {
        try {
            return popToken(str, cacheKey, this.O0000o00, this.O0000OoO, j);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    private String O000000o(String str, String str2, boolean z, LoginPhoneInfo loginPhoneInfo) {
        boolean zIsDispatchFlag;
        String phoneNumber;
        String channelCode;
        try {
            O000000o O000000o = this.O00000oO.O000000o(str2);
            if (loginPhoneInfo != null) {
                phoneNumber = loginPhoneInfo.getPhoneNumber();
                zIsDispatchFlag = loginPhoneInfo.isDispatchFlag();
                channelCode = loginPhoneInfo.getChannelCode();
            } else {
                zIsDispatchFlag = false;
                phoneNumber = null;
                channelCode = null;
            }
            return this.O00000oo.O000000o(this.O00000Oo.O00000oO(), EncryptUtils.generateAesKey(), str, str2, z, O000000o.O000000o(), O000000o.O00000Oo(), this.O00000Oo.O00000o0(str2), this.O00000o.O00000o0(), phoneNumber, zIsDispatchFlag, channelCode);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public static /* synthetic */ void O000000o(TokenMaskManager tokenMaskManager) {
        try {
            tokenMaskManager.O00000o0();
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public static /* synthetic */ void O000000o(TokenMaskManager tokenMaskManager, CacheKey cacheKey, LoginPhoneInfo loginPhoneInfo, String str) {
        try {
            tokenMaskManager.O000000o(cacheKey, loginPhoneInfo, str);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public static /* synthetic */ void O000000o(TokenMaskManager tokenMaskManager, String str, String str2, CacheKey cacheKey, String str3, long j, LoginPhoneInfo loginPhoneInfo) {
        try {
            tokenMaskManager.O00000Oo(str, str2, cacheKey, str3, j, loginPhoneInfo);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    private synchronized void O000000o(CacheKey cacheKey, LoginPhoneInfo loginPhoneInfo, String str) {
        if (loginPhoneInfo == null) {
            return;
        }
        try {
            if (O00000Oo(cacheKey)) {
                cacheKey = this.O00000Oo.getSimCacheKey(false, str);
            }
            if (O00000Oo(cacheKey)) {
                return;
            }
            if (cacheKey.isLocalIp()) {
                this.O0000Oo0 = Cache.newIpCache().O000000o(cacheKey.getKey()).O000000o(loginPhoneInfo).O000000o(System.currentTimeMillis() + 86400000).O000000o();
                O0000OOo.O000000o(new Runnable() { // from class: com.mobile.auth.gatewayauth.manager.TokenMaskManager.10
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            TokenMaskManager.O0000O0o(TokenMaskManager.this).save(TokenMaskManager.O00000oo(TokenMaskManager.this).encryptContent(TokenMaskManager.O00000oO(TokenMaskManager.this).toJson().toString()));
                        } catch (Throwable th) {
                            try {
                                ExceptionProcessor.processException(th);
                            } catch (Throwable th2) {
                                ExceptionProcessor.processException(th2);
                            }
                        }
                    }
                });
            } else {
                try {
                    this.O0000OOo.put(cacheKey.getKey(), loginPhoneInfo);
                    final JSONObject jSONObject = new JSONObject();
                    for (Map.Entry<String, LoginPhoneInfo> entry : this.O0000OOo.entrySet()) {
                        jSONObject.put(entry.getKey(), JSONUtils.toJson(entry.getValue(), null));
                    }
                    O0000OOo.O000000o(new Runnable() { // from class: com.mobile.auth.gatewayauth.manager.TokenMaskManager.11
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                TokenMaskManager.O0000OOo(TokenMaskManager.this).save(TokenMaskManager.O00000oo(TokenMaskManager.this).encryptContent(jSONObject.toString()));
                            } catch (Throwable th) {
                                try {
                                    ExceptionProcessor.processException(th);
                                } catch (Throwable th2) {
                                    ExceptionProcessor.processException(th2);
                                }
                            }
                        }
                    });
                } catch (Exception e) {
                    this.O0000O0o.O00000o("Cache mask error!", ExecutorManager.getErrorInfoFromException(e));
                }
            }
        } finally {
        }
    }

    private void O000000o(String str, int i) {
        long j;
        boolean z;
        ArrayList arrayList;
        try {
            if (TextUtils.isEmpty(this.O00000o.O00000Oo())) {
                return;
            }
            MonitorStruct monitorStruct = new MonitorStruct();
            long jCurrentTimeMillis = System.currentTimeMillis();
            monitorStruct.setStartTime(jCurrentTimeMillis);
            monitorStruct.setAction(Constant.ACTION_SDK_VENDOTLIST_DISPATCH);
            monitorStruct.setRequestId(this.O00000o0.O00000oO());
            monitorStruct.setSessionId(this.O00000o0.O00000o0());
            monitorStruct.setUrgency(1);
            DispatchInfoRespone dispatchInfoResponeQueryDispatchInfo = RequestUtil.queryDispatchInfo(this.O00000Oo.O00000oO(), this.O00000o.O00000Oo(), this.O00000o0.O0000Oo(), str, i);
            if (dispatchInfoResponeQueryDispatchInfo == null || !dispatchInfoResponeQueryDispatchInfo.isSuccess() || dispatchInfoResponeQueryDispatchInfo.getData() == null || dispatchInfoResponeQueryDispatchInfo.getItems() == null || dispatchInfoResponeQueryDispatchInfo.getItems().size() <= 0) {
                j = jCurrentTimeMillis;
                if ("1".equals(str)) {
                    com.mobile.auth.gatewayauth.utils.O00000o0.O000000o().O000000o(true);
                    com.mobile.auth.gatewayauth.utils.O00000o0.O000000o().O00000Oo(false);
                    z = false;
                } else {
                    com.mobile.auth.gatewayauth.utils.O00000o0.O000000o().O00000o(true);
                    z = false;
                    com.mobile.auth.gatewayauth.utils.O00000o0.O000000o().O00000o0(false);
                }
                monitorStruct.setSuccess(z);
            } else {
                monitorStruct.setSuccess(true);
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                ArrayList arrayList5 = arrayList2;
                int iRandom = (int) (Math.random() * 100.0d);
                List<DispatchInfoItem> items = dispatchInfoResponeQueryDispatchInfo.getItems();
                int i2 = 0;
                while (i2 < items.size()) {
                    DispatchInfoItem dispatchInfoItem = items.get(i2);
                    int dispatchRatio = dispatchInfoItem.getDispatchRatio();
                    List<DispatchInfoItem> list = items;
                    long j2 = jCurrentTimeMillis;
                    if (dispatchInfoItem.getOperator() == 1) {
                        if (dispatchRatio >= iRandom) {
                            int i3 = dispatchRatio - iRandom;
                            linkedHashMap3.put(Integer.valueOf(i3), dispatchInfoItem);
                            arrayList4.add(Integer.valueOf(i3));
                        }
                    } else if (dispatchInfoItem.getOperator() != 2) {
                        if (dispatchInfoItem.getOperator() == 3 && dispatchRatio >= iRandom) {
                            int i4 = dispatchRatio - iRandom;
                            linkedHashMap.put(Integer.valueOf(i4), dispatchInfoItem);
                            arrayList = arrayList5;
                            arrayList.add(Integer.valueOf(i4));
                        }
                        i2++;
                        arrayList5 = arrayList;
                        items = list;
                        jCurrentTimeMillis = j2;
                    } else if (dispatchRatio >= iRandom) {
                        int i5 = dispatchRatio - iRandom;
                        linkedHashMap2.put(Integer.valueOf(i5), dispatchInfoItem);
                        arrayList3.add(Integer.valueOf(i5));
                    }
                    arrayList = arrayList5;
                    i2++;
                    arrayList5 = arrayList;
                    items = list;
                    jCurrentTimeMillis = j2;
                }
                j = jCurrentTimeMillis;
                ArrayList arrayList6 = arrayList5;
                if (!linkedHashMap3.isEmpty()) {
                    if (linkedHashMap3.size() > 1) {
                        Collections.sort(arrayList4, new Comparator<Integer>() { // from class: com.mobile.auth.gatewayauth.manager.TokenMaskManager.2
                            public int O000000o(Integer num, Integer num2) {
                                try {
                                    return num.intValue() < num2.intValue() ? -1 : 1;
                                } catch (Throwable th) {
                                    try {
                                        ExceptionProcessor.processException(th);
                                        return -1;
                                    } catch (Throwable th2) {
                                        ExceptionProcessor.processException(th2);
                                        return -1;
                                    }
                                }
                            }

                            @Override // java.util.Comparator
                            public /* synthetic */ int compare(Integer num, Integer num2) {
                                try {
                                    return O000000o(num, num2);
                                } catch (Throwable th) {
                                    try {
                                        ExceptionProcessor.processException(th);
                                        return -1;
                                    } catch (Throwable th2) {
                                        ExceptionProcessor.processException(th2);
                                        return -1;
                                    }
                                }
                            }
                        });
                    }
                    this.O00000o.O000000o((DispatchInfoItem) linkedHashMap3.get(arrayList4.get(0)));
                    this.O00000o.O000000o(System.currentTimeMillis());
                }
                if (!linkedHashMap2.isEmpty()) {
                    if (linkedHashMap2.size() > 1) {
                        Collections.sort(arrayList3, new Comparator<Integer>() { // from class: com.mobile.auth.gatewayauth.manager.TokenMaskManager.3
                            public int O000000o(Integer num, Integer num2) {
                                try {
                                    return num.intValue() < num2.intValue() ? -1 : 1;
                                } catch (Throwable th) {
                                    try {
                                        ExceptionProcessor.processException(th);
                                        return -1;
                                    } catch (Throwable th2) {
                                        ExceptionProcessor.processException(th2);
                                        return -1;
                                    }
                                }
                            }

                            @Override // java.util.Comparator
                            public /* synthetic */ int compare(Integer num, Integer num2) {
                                try {
                                    return O000000o(num, num2);
                                } catch (Throwable th) {
                                    try {
                                        ExceptionProcessor.processException(th);
                                        return -1;
                                    } catch (Throwable th2) {
                                        ExceptionProcessor.processException(th2);
                                        return -1;
                                    }
                                }
                            }
                        });
                    }
                    this.O00000o.O00000Oo((DispatchInfoItem) linkedHashMap2.get(arrayList3.get(0)));
                    this.O00000o.O000000o(System.currentTimeMillis());
                }
                if (!linkedHashMap.isEmpty()) {
                    if (linkedHashMap.size() > 1) {
                        Collections.sort(arrayList6, new Comparator<Integer>() { // from class: com.mobile.auth.gatewayauth.manager.TokenMaskManager.4
                            public int O000000o(Integer num, Integer num2) {
                                try {
                                    return num.intValue() < num2.intValue() ? -1 : 1;
                                } catch (Throwable th) {
                                    try {
                                        ExceptionProcessor.processException(th);
                                        return -1;
                                    } catch (Throwable th2) {
                                        ExceptionProcessor.processException(th2);
                                        return -1;
                                    }
                                }
                            }

                            @Override // java.util.Comparator
                            public /* synthetic */ int compare(Integer num, Integer num2) {
                                try {
                                    return O000000o(num, num2);
                                } catch (Throwable th) {
                                    try {
                                        ExceptionProcessor.processException(th);
                                        return -1;
                                    } catch (Throwable th2) {
                                        ExceptionProcessor.processException(th2);
                                        return -1;
                                    }
                                }
                            }
                        });
                    }
                    this.O00000o.O00000o0((DispatchInfoItem) linkedHashMap.get(arrayList6.get(0)));
                    this.O00000o.O000000o(System.currentTimeMillis());
                }
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            monitorStruct.setEndTime(jCurrentTimeMillis2);
            monitorStruct.setWholeMS(jCurrentTimeMillis2 - j);
            this.O0000O0o.O000000o(this.O00000o0.O000000o(monitorStruct), monitorStruct.getUrgency());
            this.O00000oO.O000000o(this.O00000o, true, "1".equals(str));
            this.O00000o.O00000Oo("2".equals(str));
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    private synchronized void O000000o(String str, String str2, CacheKey cacheKey, String str3, long j, LoginPhoneInfo loginPhoneInfo) {
        try {
            if (TextUtils.isEmpty(str3)) {
                return;
            }
            if (O00000Oo(cacheKey)) {
                cacheKey = this.O00000Oo.getSimCacheKey(false, str2);
            }
            if (O00000Oo(cacheKey)) {
                return;
            }
            Cache cacheO000000o = this.O0000OoO.get(str);
            if (cacheO000000o == null) {
                cacheO000000o = Cache.newIpCache().O000000o();
                this.O0000OoO.put(str, cacheO000000o);
            }
            cacheO000000o.setKey(cacheKey.getKey());
            cacheO000000o.setValue(O000000o(str3, str2, false, loginPhoneInfo));
            cacheO000000o.setExpiredTime(j);
            JSONObject jSONObject = new JSONObject();
            try {
                for (Map.Entry<String, Cache<String>> entry : this.O0000OoO.snapshot().entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue().toJson());
                }
            } catch (Exception e) {
                this.O0000O0o.O00000o("Cache verify token error!", ExecutorManager.getErrorInfoFromException(e));
            }
            this.O0000o00.save(this.O00000Oo.encryptContent(jSONObject.toString()));
        } finally {
        }
    }

    private boolean O000000o(String str, String str2, long j) {
        try {
            if (this.O0000Oo == null) {
                return false;
            }
            return O000000o(str, str2, this.O0000Oo, j);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return false;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return false;
            }
        }
    }

    private synchronized boolean O000000o(String str, String str2, LruCache<String, Cache<String>> lruCache, long j) {
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            return this.O00000Oo.O000000o(str2, lruCache.get(str), j);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return false;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return false;
            }
        }
    }

    private void O00000Oo() {
        try {
            CacheHandler cacheHandler = this.O0000o0o.getCacheHandler("key_handler_login_token");
            this.O0000Ooo = cacheHandler;
            if (cacheHandler == null) {
                this.O0000Ooo = this.O0000o0o.registerCacheHandler("key_handler_login_token", new SharedPreferenceTemplate(1, true, "AUTH_APP_INFO", UTSharedPreferencesHelper.LOGIN_TOKEN_KEY));
            }
            CacheHandler cacheHandler2 = this.O0000o0o.getCacheHandler("key_handler_verify_token");
            this.O0000o00 = cacheHandler2;
            if (cacheHandler2 == null) {
                this.O0000o00 = this.O0000o0o.registerCacheHandler("key_handler_verify_token", new SharedPreferenceTemplate(1, true, "AUTH_APP_INFO", UTSharedPreferencesHelper.VERIFY_TOKEN_KEY));
            }
            CacheHandler cacheHandler3 = this.O0000o0o.getCacheHandler("key_handler_imsi_mask");
            this.O0000o0 = cacheHandler3;
            if (cacheHandler3 == null) {
                this.O0000o0 = this.O0000o0o.registerCacheHandler("key_handler_imsi_mask", new SharedPreferenceTemplate(1, true, "AUTH_APP_INFO", UTSharedPreferencesHelper.MASK_IMSI_KEY));
            }
            CacheHandler cacheHandler4 = this.O0000o0o.getCacheHandler("key_handler_ip_mask");
            this.O0000o0O = cacheHandler4;
            if (cacheHandler4 == null) {
                this.O0000o0O = this.O0000o0o.registerCacheHandler("key_handler_ip_mask", new SharedPreferenceTemplate(1, true, "AUTH_APP_INFO", UTSharedPreferencesHelper.MASK_LOCAL_IP_KEY));
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public static /* synthetic */ void O00000Oo(TokenMaskManager tokenMaskManager) {
        try {
            tokenMaskManager.O00000o();
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public static /* synthetic */ void O00000Oo(TokenMaskManager tokenMaskManager, String str, String str2, CacheKey cacheKey, String str3, long j, LoginPhoneInfo loginPhoneInfo) {
        try {
            tokenMaskManager.O000000o(str, str2, cacheKey, str3, j, loginPhoneInfo);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    private synchronized void O00000Oo(String str, String str2, CacheKey cacheKey, String str3, long j, LoginPhoneInfo loginPhoneInfo) {
        try {
            if (TextUtils.isEmpty(str3) && O00000Oo(cacheKey)) {
                return;
            }
            Cache cacheO000000o = this.O0000Oo.get(str);
            if (cacheO000000o == null) {
                cacheO000000o = Cache.newIpCache().O000000o();
                this.O0000Oo.put(str, cacheO000000o);
            }
            cacheO000000o.setKey(cacheKey.getKey());
            cacheO000000o.setValue(O000000o(str3, str2, true, loginPhoneInfo));
            cacheO000000o.setExpiredTime(j);
            JSONObject jSONObject = new JSONObject();
            try {
                for (Map.Entry<String, Cache<String>> entry : this.O0000Oo.snapshot().entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue().toJson());
                }
            } catch (Exception e) {
                this.O0000O0o.O00000o("Cache login token error!", ExecutorManager.getErrorInfoFromException(e));
            }
            this.O0000Ooo.save(this.O00000Oo.encryptContent(jSONObject.toString()));
        } finally {
        }
    }

    private boolean O00000Oo(CacheKey cacheKey) {
        if (cacheKey != null) {
            try {
                if (!TextUtils.isEmpty(cacheKey.getKey())) {
                    return false;
                }
            } catch (Throwable th) {
                try {
                    ExceptionProcessor.processException(th);
                    return false;
                } catch (Throwable th2) {
                    ExceptionProcessor.processException(th2);
                    return false;
                }
            }
        }
        return true;
    }

    private boolean O00000Oo(String str, String str2, long j) {
        try {
            if (this.O0000OoO == null) {
                return false;
            }
            return O000000o(str, str2, this.O0000OoO, j);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return false;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return false;
            }
        }
    }

    public static /* synthetic */ O0Oo000 O00000o(TokenMaskManager tokenMaskManager) {
        try {
            return tokenMaskManager.O0000O0o;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    private synchronized void O00000o() {
        try {
            try {
                String strDecryptContent = this.O00000Oo.decryptContent(this.O0000Ooo.load());
                if (!TextUtils.isEmpty(strDecryptContent)) {
                    JSONObject jSONObject = new JSONObject(strDecryptContent);
                    map = jSONObject.length() > 0 ? new HashMap(jSONObject.length()) : null;
                    Iterator<String> itKeys = jSONObject.keys();
                    JsonType<String> jsonType = new JsonType<String>() { // from class: com.mobile.auth.gatewayauth.manager.TokenMaskManager.8
                    };
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        map.put(next, Cache.fromJson(jSONObject.optJSONObject(next), jsonType));
                    }
                }
                if (map != null) {
                    this.O0000Oo.evictAll();
                    for (Map.Entry entry : map.entrySet()) {
                        this.O0000Oo.put((String) entry.getKey(), (Cache<String>) entry.getValue());
                    }
                }
            } catch (Exception e) {
                this.O0000O0o.O00000o("loadLoginTokenFromDisk failed!", ExecutorManager.getErrorInfoFromException(e));
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    private synchronized void O00000o0() {
        try {
            try {
                String strDecryptContent = this.O00000Oo.decryptContent(this.O0000o0.load());
                if (!TextUtils.isEmpty(strDecryptContent)) {
                    JSONObject jSONObject = new JSONObject(strDecryptContent);
                    Iterator<String> itKeys = jSONObject.keys();
                    if (jSONObject.length() > 0) {
                        this.O0000OOo = new ConcurrentHashMap(jSONObject.length());
                    }
                    while (itKeys != null && itKeys.hasNext()) {
                        String next = itKeys.next();
                        this.O0000OOo.put(next, (LoginPhoneInfo) JSONUtils.fromJson(jSONObject.optJSONObject(next), new LoginPhoneInfo(), (List<Field>) null));
                    }
                }
                String strDecryptContent2 = this.O00000Oo.decryptContent(this.O0000o0O.load());
                Cache<LoginPhoneInfo> cacheFromJson = TextUtils.isEmpty(strDecryptContent2) ? null : Cache.fromJson(new JSONObject(strDecryptContent2), new JsonType<LoginPhoneInfo>() { // from class: com.mobile.auth.gatewayauth.manager.TokenMaskManager.7
                });
                if (cacheFromJson != null) {
                    this.O0000Oo0 = cacheFromJson;
                } else {
                    UTSharedPreferencesHelper.putAppInfo(this.O00000Oo.O00000oO(), UTSharedPreferencesHelper.MASK_LOCAL_IP_KEY, "");
                }
            } catch (Exception e) {
                this.O0000O0o.O00000o("loadMaskFromDisk error!", ExecutorManager.getErrorInfoFromException(e));
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public static /* synthetic */ void O00000o0(TokenMaskManager tokenMaskManager) {
        try {
            tokenMaskManager.O00000oO();
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public static /* synthetic */ Cache O00000oO(TokenMaskManager tokenMaskManager) {
        try {
            return tokenMaskManager.O0000Oo0;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    private synchronized void O00000oO() {
        try {
            try {
                String strDecryptContent = this.O00000Oo.decryptContent(this.O0000o00.load());
                if (!TextUtils.isEmpty(strDecryptContent)) {
                    JSONObject jSONObject = new JSONObject(strDecryptContent);
                    map = jSONObject.length() > 0 ? new HashMap(jSONObject.length()) : null;
                    Iterator<String> itKeys = jSONObject.keys();
                    JsonType<String> jsonType = new JsonType<String>() { // from class: com.mobile.auth.gatewayauth.manager.TokenMaskManager.9
                    };
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        map.put(next, Cache.fromJson(jSONObject.optJSONObject(next), jsonType));
                    }
                }
                if (map != null) {
                    this.O0000OoO.evictAll();
                    for (Map.Entry entry : map.entrySet()) {
                        this.O0000OoO.put((String) entry.getKey(), (Cache<String>) entry.getValue());
                    }
                }
            } catch (Exception e) {
                this.O0000O0o.O00000o("loadVerifyTokenFromDisk failed!", ExecutorManager.getErrorInfoFromException(e));
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public static /* synthetic */ SystemManager O00000oo(TokenMaskManager tokenMaskManager) {
        try {
            return tokenMaskManager.O00000Oo;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    private synchronized void O00000oo() {
        try {
            if (this.O0000OOo != null) {
                this.O0000OOo.clear();
            }
            UTSharedPreferencesHelper.clearAppInfo(this.O00000Oo.O00000oO(), UTSharedPreferencesHelper.MASK_IMSI_KEY);
            if (this.O0000Oo0 != null) {
                this.O0000Oo0.clear();
            }
            UTSharedPreferencesHelper.clearAppInfo(this.O00000Oo.O00000oO(), UTSharedPreferencesHelper.MASK_LOCAL_IP_KEY);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public static /* synthetic */ CacheHandler O0000O0o(TokenMaskManager tokenMaskManager) {
        try {
            return tokenMaskManager.O0000o0O;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    private synchronized void O0000O0o() {
        try {
            if (this.O0000Oo != null) {
                this.O0000Oo.evictAll();
            }
            UTSharedPreferencesHelper.clearAppInfo(this.O00000Oo.O00000oO(), UTSharedPreferencesHelper.LOGIN_TOKEN_KEY);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public static /* synthetic */ CacheHandler O0000OOo(TokenMaskManager tokenMaskManager) {
        try {
            return tokenMaskManager.O0000o0;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    private synchronized void O0000OOo() {
        try {
            if (this.O0000OoO != null) {
                this.O0000OoO.evictAll();
            }
            UTSharedPreferencesHelper.clearAppInfo(this.O00000Oo.O00000oO(), UTSharedPreferencesHelper.VERIFY_TOKEN_KEY);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    @SafeProtector
    private synchronized String popToken(String str, CacheKey cacheKey, CacheHandler cacheHandler, LruCache<String, Cache<String>> lruCache, long j) {
        try {
            if (O00000Oo(cacheKey)) {
                return null;
            }
            if (!O000000o(str, cacheKey.getKey(), lruCache, j)) {
                this.O0000O0o.O000000o("There's no valid token!");
                return null;
            }
            Cache<String> cache = lruCache.get(str);
            if (cache != null) {
                try {
                    if (cache.getKey() != null && cache.getKey().equals(cacheKey.getKey())) {
                        lruCache.remove(str);
                        JSONObject jSONObject = new JSONObject();
                        for (Map.Entry<String, Cache<String>> entry : lruCache.snapshot().entrySet()) {
                            jSONObject.put(entry.getKey(), entry.getValue().toJson());
                        }
                        cacheHandler.save(CryptUtil.decryptBy3DesAndBase64(jSONObject.toString(), this.O00000Oo.O000000o() + this.O00000Oo.O00000Oo()));
                        return cache.getValue();
                    }
                } catch (Exception e) {
                    this.O0000O0o.O00000o("pop token failed!", ExecutorManager.getErrorInfoFromException(e));
                    return null;
                }
            }
            return null;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    @SafeProtector
    private void requestMask(long j, String str, final RequestCallback<OO0000o, com.mobile.auth.gatewayauth.manager.base.O00000Oo> requestCallback, CacheKey cacheKey, String str2, int i, final String str3, final String str4) {
        try {
            if (this.O000000o.O000000o(i)) {
                requestCallback.onError(com.mobile.auth.gatewayauth.manager.base.O00000Oo.O000000o(Constant.CODE_ERROR_FUNCTION_LIMIT, "该功能已达最大调用次数"));
                return;
            }
            this.O000000o.O00000Oo(i);
            com.mobile.auth.gatewayauth.utils.O00000o.O000000o().O000000o(str3, "addLimitCount", System.currentTimeMillis());
            RequestQueue.getInstance().pushRequest(new Oo0OOo(new O0Oo0(this.O00000oO, str, j, str3) { // from class: com.mobile.auth.gatewayauth.manager.TokenMaskManager.15
                @Override // com.mobile.auth.O0Oo0
                public void O000000o(RequestCallback requestCallback2, O000000o o000000o) {
                    try {
                        o000000o.O000000o((RequestCallback<O000000o.C26198O000000o, com.mobile.auth.gatewayauth.manager.base.O00000Oo>) requestCallback2, O000000o.O00000Oo.O000000o().O000000o(str3).O00000Oo(str4).O000000o());
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }
            }, new Callback<OO0000o>(ThreadStrategy.SAME_WITH_CALLABLE, 2000L) { // from class: com.mobile.auth.gatewayauth.manager.TokenMaskManager.14
                public void O000000o(OO0000o oO0000o) {
                    try {
                        if (oO0000o.O000000o()) {
                            requestCallback.onSuccess(oO0000o);
                            return;
                        }
                        com.mobile.auth.gatewayauth.manager.base.O00000Oo O00000Oo = oO0000o.O00000Oo();
                        if (O00000Oo == null) {
                            O00000Oo = com.mobile.auth.gatewayauth.manager.base.O00000Oo.O000000o(ResultCode.CODE_ERROR_UNKNOWN_FAIL, "未知异常");
                        }
                        requestCallback.onError(O00000Oo);
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }

                @Override // com.nirvana.tools.requestqueue.Callback
                public /* synthetic */ void onResult(Response response) {
                    try {
                        O000000o((OO0000o) response);
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }
            }, j, str3));
            com.mobile.auth.gatewayauth.utils.O00000o.O000000o().O000000o(str3, "createCallable", System.currentTimeMillis());
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public LoginPhoneInfo O000000o(CacheKey cacheKey) {
        try {
            if (O00000Oo(cacheKey)) {
                return null;
            }
            return (cacheKey.isLocalIp() && this.O0000Oo0 != null && cacheKey.getKey().equals(this.O0000Oo0.getKey())) ? this.O0000Oo0.getValue() : this.O0000OOo.get(cacheKey.getKey());
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public synchronized void O000000o() {
        try {
            Iterator<O000000o> it = this.O00000oO.O00000Oo().iterator();
            while (it.hasNext()) {
                it.next().O00000o0();
            }
            O00000oo();
            O0000O0o();
            O0000OOo();
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public void O000000o(long j, final String str, final RequestCallback<com.mobile.auth.gatewayauth.manager.base.O00000Oo, com.mobile.auth.gatewayauth.manager.base.O00000Oo> requestCallback, CacheKey cacheKey, long j2, String str2, String str3, String str4) {
        if (requestCallback == null) {
            return;
        }
        try {
            String strO000000o = O000000o(str2, str, cacheKey, j2);
            com.mobile.auth.gatewayauth.utils.O00000o.O000000o().O000000o(str3, "tokenCache", System.currentTimeMillis());
            if (!TextUtils.isEmpty(strO000000o)) {
                requestCallback.onSuccess(com.mobile.auth.gatewayauth.manager.base.O00000Oo.O000000o().O000000o(true).O00000o0(strO000000o).O000000o());
                this.O0000O0o.O000000o("Get VerifyToken from cache!");
                return;
            }
            if (this.O000000o.O00000o()) {
                requestCallback.onError(com.mobile.auth.gatewayauth.manager.base.O00000Oo.O000000o(Constant.CODE_ERROR_FUNCTION_LIMIT, "该功能已达最大调用次数"));
                return;
            }
            this.O000000o.O00000oO();
            com.mobile.auth.gatewayauth.utils.O00000o.O000000o().O000000o(str3, "addLimitCount", System.currentTimeMillis());
            while (com.mobile.auth.gatewayauth.utils.O00000o0.O000000o().O00000Oo()) {
            }
            if (!this.O00000o.O0000O0o()) {
                com.mobile.auth.gatewayauth.utils.O00000o0.O000000o().O00000o(false);
                O000000o("2", 1000);
            }
            while (true) {
                if (com.mobile.auth.gatewayauth.utils.O00000o0.O000000o().O00000o0() && !com.mobile.auth.gatewayauth.utils.O00000o0.O000000o().O00000Oo()) {
                    RequestQueue.getInstance().pushRequest(new ooO0Ooo(this.O00000oO, new Callback<OO000OO>(ThreadStrategy.SAME_WITH_CALLABLE, 2000L) { // from class: com.mobile.auth.gatewayauth.manager.TokenMaskManager.5
                        public void O000000o(OO000OO oo000oo) {
                            try {
                                TokenMaskManager.O00000o(TokenMaskManager.this).O000000o("Update VerifyToken from network!");
                                if (oo000oo.O000000o()) {
                                    oo000oo.O00000Oo().O000000o(TokenMaskManager.O000000o(TokenMaskManager.this, oo000oo.O00000Oo().O00000o(), str, false, oo000oo.O00000Oo().O0000OOo()));
                                    requestCallback.onSuccess(oo000oo.O00000Oo());
                                } else {
                                    com.mobile.auth.gatewayauth.manager.base.O00000Oo O00000Oo = oo000oo.O00000Oo();
                                    if (O00000Oo == null) {
                                        O00000Oo = com.mobile.auth.gatewayauth.manager.base.O00000Oo.O000000o(ResultCode.CODE_ERROR_UNKNOWN_FAIL, "未知异常");
                                    }
                                    requestCallback.onError(O00000Oo);
                                }
                            } catch (Throwable th) {
                                try {
                                    ExceptionProcessor.processException(th);
                                } catch (Throwable th2) {
                                    ExceptionProcessor.processException(th2);
                                }
                            }
                        }

                        @Override // com.nirvana.tools.requestqueue.Callback
                        public /* synthetic */ void onResult(Response response) {
                            try {
                                O000000o((OO000OO) response);
                            } catch (Throwable th) {
                                try {
                                    ExceptionProcessor.processException(th);
                                } catch (Throwable th2) {
                                    ExceptionProcessor.processException(th2);
                                }
                            }
                        }
                    }, j, str, O000000o.O00000Oo.O000000o().O000000o(str3).O00000Oo(str4).O000000o()));
                    com.mobile.auth.gatewayauth.utils.O00000o.O000000o().O000000o(str3, "createCallable", System.currentTimeMillis());
                    return;
                }
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public void O000000o(long j, final String str, final RequestCallback<com.mobile.auth.gatewayauth.manager.base.O00000Oo, com.mobile.auth.gatewayauth.manager.base.O00000Oo> requestCallback, CacheKey cacheKey, String str2, long j2, int i, final String str3, final String str4) {
        if (requestCallback == null) {
            return;
        }
        try {
            String strO000000o = O000000o(str2, cacheKey, j2);
            com.mobile.auth.gatewayauth.utils.O00000o.O000000o().O000000o(str3, "tokenCache", System.currentTimeMillis());
            if (!TextUtils.isEmpty(strO000000o)) {
                this.O0000O0o.O000000o("Get LoginToken from cache!");
                requestCallback.onSuccess(com.mobile.auth.gatewayauth.manager.base.O00000Oo.O000000o().O00000o0(strO000000o).O000000o(true).O000000o());
            } else {
                if (this.O000000o.O000000o(i)) {
                    requestCallback.onError(com.mobile.auth.gatewayauth.manager.base.O00000Oo.O000000o(Constant.CODE_ERROR_FUNCTION_LIMIT, "该功能已达最大调用次数"));
                    return;
                }
                this.O000000o.O00000Oo(i);
                com.mobile.auth.gatewayauth.utils.O00000o.O000000o().O000000o(str3, "addLimitCount", System.currentTimeMillis());
                RequestQueue.getInstance().pushRequest(new Oo0OOo(new O0Oo0(this.O00000oO, str, j, str3) { // from class: com.mobile.auth.gatewayauth.manager.TokenMaskManager.19
                    @Override // com.mobile.auth.O0Oo0
                    public void O000000o(RequestCallback requestCallback2, O000000o o000000o) {
                        try {
                            o000000o.O00000Oo((RequestCallback<O000000o.C26198O000000o, com.mobile.auth.gatewayauth.manager.base.O00000Oo>) requestCallback2, O000000o.O00000Oo.O000000o().O000000o(str3).O00000Oo(str4).O000000o());
                        } catch (Throwable th) {
                            try {
                                ExceptionProcessor.processException(th);
                            } catch (Throwable th2) {
                                ExceptionProcessor.processException(th2);
                            }
                        }
                    }
                }, new Callback<OO0000o>(ThreadStrategy.SAME_WITH_CALLABLE, 2000L) { // from class: com.mobile.auth.gatewayauth.manager.TokenMaskManager.18
                    public void O000000o(OO0000o oO0000o) {
                        try {
                            TokenMaskManager.O00000o(TokenMaskManager.this).O000000o("Update LoginToken from network!");
                            if (oO0000o.O000000o()) {
                                oO0000o.O00000Oo().O000000o(TokenMaskManager.O000000o(TokenMaskManager.this, oO0000o.O00000Oo().O00000o(), str, true, oO0000o.O00000Oo().O0000OOo()));
                                requestCallback.onSuccess(oO0000o.O00000Oo());
                            } else {
                                com.mobile.auth.gatewayauth.manager.base.O00000Oo O00000Oo = oO0000o.O00000Oo();
                                if (O00000Oo == null) {
                                    O00000Oo = com.mobile.auth.gatewayauth.manager.base.O00000Oo.O000000o(ResultCode.CODE_ERROR_UNKNOWN_FAIL, "未知异常");
                                }
                                requestCallback.onError(O00000Oo);
                            }
                        } catch (Throwable th) {
                            try {
                                ExceptionProcessor.processException(th);
                            } catch (Throwable th2) {
                                ExceptionProcessor.processException(th2);
                            }
                        }
                    }

                    @Override // com.nirvana.tools.requestqueue.Callback
                    public /* synthetic */ void onResult(Response response) {
                        try {
                            O000000o((OO0000o) response);
                        } catch (Throwable th) {
                            try {
                                ExceptionProcessor.processException(th);
                            } catch (Throwable th2) {
                                ExceptionProcessor.processException(th2);
                            }
                        }
                    }
                }, j, str3));
                com.mobile.auth.gatewayauth.utils.O00000o.O000000o().O000000o(str3, "createCallable", System.currentTimeMillis());
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public void O000000o(long j, final String str, final RequestCallback<String, com.mobile.auth.gatewayauth.manager.base.O00000Oo> requestCallback, final CacheKey cacheKey, final String str2, long j2, int i, final String str3, final String str4, final LoginPhoneInfo loginPhoneInfo) {
        if (requestCallback == null) {
            return;
        }
        try {
            if (this.O000000o.O000000o(i)) {
                requestCallback.onError(com.mobile.auth.gatewayauth.manager.base.O00000Oo.O000000o(Constant.CODE_ERROR_FUNCTION_LIMIT, "该功能已达最大调用次数"));
                return;
            }
            this.O000000o.O00000Oo(i);
            RequestQueue.getInstance().pushRequest(new Oo0OOo(new O0Oo0(this.O00000oO, str, j, str3) { // from class: com.mobile.auth.gatewayauth.manager.TokenMaskManager.17
                @Override // com.mobile.auth.O0Oo0
                public void O000000o(RequestCallback requestCallback2, O000000o o000000o) {
                    try {
                        o000000o.O00000Oo((RequestCallback<O000000o.C26198O000000o, com.mobile.auth.gatewayauth.manager.base.O00000Oo>) requestCallback2, O000000o.O00000Oo.O000000o().O000000o(str3).O00000Oo(str4).O000000o());
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }
            }, new Callback<OO0000o>(ThreadStrategy.SAME_WITH_CALLABLE, 2000L) { // from class: com.mobile.auth.gatewayauth.manager.TokenMaskManager.16
                public void O000000o(OO0000o oO0000o) {
                    try {
                        TokenMaskManager.O00000o(TokenMaskManager.this).O000000o("Update LoginToken from network!");
                        if (!oO0000o.O000000o()) {
                            com.mobile.auth.gatewayauth.manager.base.O00000Oo O00000Oo = oO0000o.O00000Oo();
                            if (O00000Oo == null) {
                                O00000Oo = com.mobile.auth.gatewayauth.manager.base.O00000Oo.O000000o(ResultCode.CODE_ERROR_UNKNOWN_FAIL, "未知异常");
                            }
                            requestCallback.onError(O00000Oo);
                            return;
                        }
                        oO0000o.O00000Oo().O000000o(Math.min(System.currentTimeMillis() + 86400000, oO0000o.O00000Oo().O00000oo()));
                        if (Constant.VENDOR_CTCC.equals(str)) {
                            loginPhoneInfo.setChannelCode(oO0000o.O00000o0().O0000OOo());
                            loginPhoneInfo.setDispatchFlag(true ^ TextUtils.isEmpty(oO0000o.O00000o0().O0000OOo()));
                            TokenMaskManager.O000000o(TokenMaskManager.this, str2, str, cacheKey, oO0000o.O00000Oo().O00000o(), oO0000o.O00000Oo().O00000oo(), loginPhoneInfo);
                        } else {
                            TokenMaskManager.O000000o(TokenMaskManager.this, str2, str, cacheKey, oO0000o.O00000Oo().O00000o(), oO0000o.O00000Oo().O00000oo(), loginPhoneInfo);
                        }
                        requestCallback.onSuccess("false");
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }

                @Override // com.nirvana.tools.requestqueue.Callback
                public /* synthetic */ void onResult(Response response) {
                    try {
                        O000000o((OO0000o) response);
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }
            }, j, str3));
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public void O00000Oo(long j, final String str, final RequestCallback<String, com.mobile.auth.gatewayauth.manager.base.O00000Oo> requestCallback, final CacheKey cacheKey, long j2, final String str2, String str3, String str4) {
        do {
            try {
            } catch (Throwable th) {
                try {
                    ExceptionProcessor.processException(th);
                    return;
                } catch (Throwable th2) {
                    ExceptionProcessor.processException(th2);
                    return;
                }
            }
        } while (com.mobile.auth.gatewayauth.utils.O00000o0.O000000o().O00000Oo());
        if (!this.O00000o.O0000O0o()) {
            com.mobile.auth.gatewayauth.utils.O00000o0.O000000o().O00000o(false);
            com.mobile.auth.gatewayauth.utils.O00000o0.O000000o().O00000o0(true);
            O000000o("2", 600);
        }
        if (requestCallback == null) {
            return;
        }
        if (O00000Oo(str2, cacheKey.getKey(), j2)) {
            requestCallback.onSuccess("true");
            this.O0000O0o.O000000o("Update VerifyToken from cache!");
        } else {
            if (this.O000000o.O00000o()) {
                requestCallback.onError(com.mobile.auth.gatewayauth.manager.base.O00000Oo.O000000o(Constant.CODE_ERROR_FUNCTION_LIMIT, "该功能已达最大调用次数"));
                return;
            }
            this.O000000o.O00000oO();
            while (true) {
                if (com.mobile.auth.gatewayauth.utils.O00000o0.O000000o().O00000o0() && !com.mobile.auth.gatewayauth.utils.O00000o0.O000000o().O00000Oo()) {
                    RequestQueue.getInstance().pushRequest(new ooO0Ooo(this.O00000oO, new Callback<OO000OO>(ThreadStrategy.SAME_WITH_CALLABLE, 2000L) { // from class: com.mobile.auth.gatewayauth.manager.TokenMaskManager.6
                        public void O000000o(OO000OO oo000oo) {
                            try {
                                TokenMaskManager.O00000o(TokenMaskManager.this).O000000o("Update VerifyToken from network!");
                                if (oo000oo.O000000o()) {
                                    oo000oo.O00000Oo().O000000o(Math.min(System.currentTimeMillis() + 86400000, oo000oo.O00000Oo().O00000oo()));
                                    TokenMaskManager.O00000Oo(TokenMaskManager.this, str2, str, cacheKey, oo000oo.O00000Oo().O00000o(), oo000oo.O00000Oo().O00000oo(), oo000oo.O00000Oo().O0000OOo());
                                    requestCallback.onSuccess("false");
                                } else {
                                    com.mobile.auth.gatewayauth.manager.base.O00000Oo O00000Oo = oo000oo.O00000Oo();
                                    if (O00000Oo == null) {
                                        O00000Oo = com.mobile.auth.gatewayauth.manager.base.O00000Oo.O000000o(ResultCode.CODE_ERROR_UNKNOWN_FAIL, "未知异常");
                                    }
                                    requestCallback.onError(O00000Oo);
                                }
                            } catch (Throwable th3) {
                                try {
                                    ExceptionProcessor.processException(th3);
                                } catch (Throwable th4) {
                                    ExceptionProcessor.processException(th4);
                                }
                            }
                        }

                        @Override // com.nirvana.tools.requestqueue.Callback
                        public /* synthetic */ void onResult(Response response) {
                            try {
                                O000000o((OO000OO) response);
                            } catch (Throwable th3) {
                                try {
                                    ExceptionProcessor.processException(th3);
                                } catch (Throwable th4) {
                                    ExceptionProcessor.processException(th4);
                                }
                            }
                        }
                    }, j, str, O000000o.O00000Oo.O000000o().O000000o(str3).O00000Oo(str4).O000000o()));
                    return;
                }
            }
        }
    }

    @SafeProtector
    public void updateMask(long j, final String str, final RequestCallback<com.mobile.auth.gatewayauth.manager.base.O00000Oo, com.mobile.auth.gatewayauth.manager.base.O00000Oo> requestCallback, final CacheKey cacheKey, int i, final String str2, String str3, String str4) {
        if (requestCallback == null) {
            return;
        }
        try {
            if (this.O000000o.O00000o0()) {
                requestCallback.onError(com.mobile.auth.gatewayauth.manager.base.O00000Oo.O000000o(Constant.CODE_ERROR_FUNCTION_DEMOTE, "系统维护，功能不可用"));
                return;
            }
            LoginPhoneInfo loginPhoneInfoO000000o = O000000o(cacheKey);
            com.mobile.auth.gatewayauth.utils.O00000o.O000000o().O000000o(str3, "maskCache", System.currentTimeMillis());
            final CacheKey vendorCacheKey = this.O00000Oo.getVendorCacheKey(str);
            long jO000000o = O00000o0.O000000o(str);
            O0Oo000 o0Oo000 = this.O0000O0o;
            String[] strArr = new String[3];
            StringBuilder sb = new StringBuilder();
            sb.append("HasMaskCache:");
            sb.append(loginPhoneInfoO000000o != null);
            strArr[0] = sb.toString();
            strArr[1] = ", SimKey:";
            strArr[2] = cacheKey.toString();
            o0Oo000.O000000o(strArr);
            if (loginPhoneInfoO000000o == null) {
                requestMask(j, str, new RequestCallback<OO0000o, com.mobile.auth.gatewayauth.manager.base.O00000Oo>() { // from class: com.mobile.auth.gatewayauth.manager.TokenMaskManager.13
                    public void O000000o(OO0000o oO0000o) {
                        try {
                            LoginPhoneInfo loginPhoneInfoO0000OOo = oO0000o.O00000Oo().O0000OOo();
                            TokenMaskManager.O000000o(TokenMaskManager.this, cacheKey, loginPhoneInfoO0000OOo, str);
                            requestCallback.onSuccess(com.mobile.auth.gatewayauth.manager.base.O00000Oo.O000000o().O000000o(false).O000000o(loginPhoneInfoO0000OOo).O000000o());
                            oO0000o.O00000Oo().O000000o(Math.min(System.currentTimeMillis() + 86400000, oO0000o.O00000Oo().O00000oo()));
                            if (TextUtils.isEmpty(oO0000o.O00000Oo().O00000o())) {
                                return;
                            }
                            TokenMaskManager.O000000o(TokenMaskManager.this, str2, str, vendorCacheKey, oO0000o.O00000Oo().O00000o(), oO0000o.O00000Oo().O00000oo(), loginPhoneInfoO0000OOo);
                        } catch (Throwable th) {
                            try {
                                ExceptionProcessor.processException(th);
                            } catch (Throwable th2) {
                                ExceptionProcessor.processException(th2);
                            }
                        }
                    }

                    public void O000000o(com.mobile.auth.gatewayauth.manager.base.O00000Oo o00000Oo) {
                        if (o00000Oo == null) {
                            try {
                                o00000Oo = com.mobile.auth.gatewayauth.manager.base.O00000Oo.O000000o(ResultCode.CODE_ERROR_UNKNOWN_FAIL, "未知异常");
                            } catch (Throwable th) {
                                try {
                                    ExceptionProcessor.processException(th);
                                    return;
                                } catch (Throwable th2) {
                                    ExceptionProcessor.processException(th2);
                                    return;
                                }
                            }
                        }
                        requestCallback.onError(o00000Oo);
                    }

                    @Override // com.mobile.auth.gatewayauth.manager.RequestCallback
                    public /* synthetic */ void onError(com.mobile.auth.gatewayauth.manager.base.O00000Oo o00000Oo) {
                        try {
                            O000000o(o00000Oo);
                        } catch (Throwable th) {
                            try {
                                ExceptionProcessor.processException(th);
                            } catch (Throwable th2) {
                                ExceptionProcessor.processException(th2);
                            }
                        }
                    }

                    @Override // com.mobile.auth.gatewayauth.manager.RequestCallback
                    public /* synthetic */ void onSuccess(OO0000o oO0000o) {
                        try {
                            O000000o(oO0000o);
                        } catch (Throwable th) {
                            try {
                                ExceptionProcessor.processException(th);
                            } catch (Throwable th2) {
                                ExceptionProcessor.processException(th2);
                            }
                        }
                    }
                }, cacheKey, str2, i, str3, str4);
                return;
            }
            requestCallback.onSuccess(com.mobile.auth.gatewayauth.manager.base.O00000Oo.O000000o().O000000o(true).O000000o(loginPhoneInfoO000000o).O000000o());
            if (Constant.VENDOR_CMCC.equals(str) || Constant.VENDOR_CUXZ.equals(str) || O000000o(str2, vendorCacheKey.getKey(), jO000000o)) {
                return;
            }
            O000000o(j, str, new RequestCallback<String, com.mobile.auth.gatewayauth.manager.base.O00000Oo>() { // from class: com.mobile.auth.gatewayauth.manager.TokenMaskManager.12
                public void O000000o(com.mobile.auth.gatewayauth.manager.base.O00000Oo o00000Oo) {
                    try {
                        O0Oo000 o0Oo000O00000o = TokenMaskManager.O00000o(TokenMaskManager.this);
                        String[] strArr2 = new String[2];
                        strArr2[0] = "Update LoginToken failed when update mask!";
                        strArr2[1] = o00000Oo == null ? "" : o00000Oo.toString();
                        o0Oo000O00000o.O00000o(strArr2);
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }

                public void O000000o(String str5) {
                    try {
                        TokenMaskManager.O00000o(TokenMaskManager.this).O000000o("Update LoginToken success when update mask!");
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }

                @Override // com.mobile.auth.gatewayauth.manager.RequestCallback
                public /* synthetic */ void onError(com.mobile.auth.gatewayauth.manager.base.O00000Oo o00000Oo) {
                    try {
                        O000000o(o00000Oo);
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }

                @Override // com.mobile.auth.gatewayauth.manager.RequestCallback
                public /* synthetic */ void onSuccess(String str5) {
                    try {
                        O000000o(str5);
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }
            }, vendorCacheKey, str2, jO000000o, i, str3, str4, loginPhoneInfoO000000o);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }
}
