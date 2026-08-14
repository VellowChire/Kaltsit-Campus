package com.ubixnow.ooooo;

import android.content.Context;
import android.util.Log;
import com.taobao.android.weex_framework.util.AtomString;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.o000Oo0;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: BaseControl.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class oo0o0O0 extends o00O0OO0 {
    public o00OO000 OooO;
    public WeakReference<Context> OooO0o;
    public o00OO0O0 OooO0oO;
    public o00O0OOO OooO0oo;
    public oo0oOO0 OooOO0;
    public o000O0 OooOO0O;
    private int OooOO0o;
    private int OooOOO;
    private int OooOOO0;
    private boolean OooOOOO;
    private o000Oo0.OooO0OO OooOOOo;
    private final String OooO0o0 = o00O0OO0.OooO00o;
    private final o00O OooOOo0 = new OooO00o();
    private final o00O OooOOo = new OooO0O0();
    private final o00O OooOOoo = new OooO0OO();

    /* JADX INFO: compiled from: BaseControl.java */
    public class OooO00o extends o00O {
        public OooO00o() {
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void getTokenFail(ErrorInfo errorInfo) {
            oo0o0O0.this.OooOOOo.OooO00o(errorInfo);
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void getTokenSucc(o000O00O o000o00o) {
            oo0o0O0.this.OooOOOo.onSucc(o000o00o.requestToken);
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onAdCacheSuccess(o000O00O o000o00o) {
            oo0o0O0.this.OooOOO = 2;
            oo0o0O0.this.OooO00o(o00O0OO0.OooO00o, "server bidding 加载成功");
            oo0o0O0 oo0o0o0 = oo0o0O0.this;
            oo0o0o0.OooO00o(oo0o0o0.OooOO0O, (ErrorInfo) null, false);
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onAdDataLoaded(o000O00O o000o00o) {
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onAdRenderFail(ErrorInfo errorInfo) {
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onNoAdError(ErrorInfo errorInfo) {
            oo0o0O0.this.OooOOO = 3;
            oo0o0O0.this.OooO00o(o00O0OO0.OooO00o, "server bidding 加载失败");
            oo0o0O0 oo0o0o0 = oo0o0O0.this;
            oo0o0o0.OooO00o(oo0o0o0.OooOO0O, errorInfo, false);
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onTimeout() {
        }
    }

    /* JADX INFO: compiled from: BaseControl.java */
    public class OooO0O0 extends o00O {
        public OooO0O0() {
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onAdCacheSuccess(o000O00O o000o00o) {
            oo0o0O0.this.OooOO0o = 2;
            oo0o0O0.this.OooO00o(o00O0OO0.OooO00o, oO00o00O.OooO0OO("h8"));
            oo0o0O0 oo0o0o0 = oo0o0O0.this;
            oo0o0o0.OooO00o(oo0o0o0.OooOO0O, (ErrorInfo) null, false);
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onAdDataLoaded(o000O00O o000o00o) {
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onAdRenderFail(ErrorInfo errorInfo) {
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onNoAdError(ErrorInfo errorInfo) {
            oo0o0O0.this.OooOO0o = 3;
            oo0o0O0.this.OooO00o(o00O0OO0.OooO00o, oO00o00O.OooO0OO("h9"));
            oo0o0O0 oo0o0o0 = oo0o0O0.this;
            oo0o0o0.OooO00o(oo0o0o0.OooOO0O, errorInfo, false);
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onTimeout() {
        }
    }

    /* JADX INFO: compiled from: BaseControl.java */
    public class OooO0OO extends o00O {
        public OooO0OO() {
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onAdCacheSuccess(o000O00O o000o00o) {
            oo0o0O0.this.OooOOO0 = 2;
            oo0o0O0.this.OooO00o(o00O0OO0.OooO00o, oO00o00O.OooO0OO("h10"));
            oo0o0O0 oo0o0o0 = oo0o0O0.this;
            oo0o0o0.OooO00o(oo0o0o0.OooOO0O, (ErrorInfo) null, false);
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onAdDataLoaded(o000O00O o000o00o) {
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onAdRenderFail(ErrorInfo errorInfo) {
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onNoAdError(ErrorInfo errorInfo) {
            oo0o0O0.this.OooOOO0 = 3;
            oo0o0O0.this.OooO00o(o00O0OO0.OooO00o, oO00o00O.OooO0OO("h11"));
            oo0o0O0 oo0o0o0 = oo0o0O0.this;
            oo0o0o0.OooO00o(oo0o0o0.OooOO0O, errorInfo, false);
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onTimeout() {
        }
    }

    public oo0o0O0(Context context) {
        this.OooO0o = new WeakReference<>(context);
        this.OooO0oO = new o00OO0O0(context, this);
        this.OooO0oo = new o00O0OOO(context, this);
        this.OooO = new o00OO000(context, this);
        this.OooOO0 = new oo0oOO0(context, this);
    }

    public void OooO0O0(o000O0 o000o0) {
        this.OooOO0O = o000o0;
        if (OooO00o(o000o0)) {
            return;
        }
        OooO00o(o00O0OO0.OooO00o, oO00o00O.OooO0OO(AtomString.ATOM_EXT_h1));
        if (o000o0.OooO0oo > 0) {
            this.OooOO0.OooO0O0(o000o0);
        }
        if (o000o0.OooO > 0) {
            this.OooO.OooO0O0(o000o0, this.OooOOo0);
        } else {
            this.OooOOO = 1;
        }
        if (o000o0.OooO0oO > 0) {
            this.OooO0oo.OooO00o(o000o0, this.OooOOo);
        } else {
            this.OooOO0o = 1;
        }
        if (o000o0.OooOO0 > 0) {
            this.OooO0oO.OooO00o(o000o0, this.OooOOoo);
        } else {
            this.OooOOO0 = 1;
        }
    }

    public static String OooO00o(long j) {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss:SSS").format(new Date(j));
    }

    public void OooO00o(o000O0 o000o0, o000Oo0.OooO0OO oooO0OO) {
        this.OooOO0O = o000o0;
        if (OooO00o(o000o0)) {
            return;
        }
        OooO00o(o00O0OO0.OooO00o, "开始获取广告源的token");
        this.OooOOOo = oooO0OO;
        this.OooO.OooO00o(o000o0, this.OooOOo0);
    }

    private String OooO00o(ConcurrentHashMap<String, oo00o> concurrentHashMap) {
        String key = "";
        long j = 0;
        long j2 = 0;
        for (Map.Entry<String, oo00o> entry : concurrentHashMap.entrySet()) {
            if (j < entry.getValue().OooO00o) {
                j = entry.getValue().OooO00o;
                key = entry.getKey();
                j2 = entry.getValue().OooO0OO;
            } else if (j == entry.getValue().OooO00o && j2 < entry.getValue().OooO0OO) {
                j = entry.getValue().OooO00o;
                key = entry.getKey();
                j2 = entry.getValue().OooO0OO;
            }
        }
        return key;
    }

    private Object OooO00o(o000O0 o000o0, ErrorInfo errorInfo) {
        ErrorInfo errorInfo2;
        ConcurrentHashMap<String, oo00o> concurrentHashMap;
        String str;
        String str2 = "errorInfo:";
        try {
            o000O000 o000o000 = o000o0.OooO0OO;
            o000o000.OooOO0o = false;
            concurrentHashMap = o000o000.OooO;
            oO00o00O.OooO0O0(o00O0OO0.OooO00o, oO00o00O.OooO0OO(AtomString.ATOM_EXT_h2) + concurrentHashMap.size());
            if (oO00o00O.OooO00o) {
                try {
                    for (oo00o oo00oVar : concurrentHashMap.values()) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(oO00o00O.OooO0OO(AtomString.ATOM_EXT_h3));
                        String str3 = str2;
                        try {
                            sb.append(OooO00o(oo00oVar.OooO0OO));
                            sb.append("   广告类型：");
                            sb.append(oo00oVar.OooO0O0.getUbixInfo().adType);
                            sb.append("   price:");
                            sb.append(oo00oVar.OooO00o);
                            sb.append("   广告源:");
                            sb.append(oo00oVar.OooO0O0.mBaseAdConfig.OooO00o.OooO0OO);
                            sb.append("   cacheKey:");
                            sb.append(oo00oVar.OooO0oo);
                            sb.append("   uid:");
                            sb.append(oo00oVar.OooO0oO);
                            sb.append("   requestId:");
                            sb.append(oo00oVar.OooO);
                            oO00o00O.OooO0O0(o00O0OO0.OooO00o, sb.toString());
                            str2 = str3;
                        } catch (Exception e) {
                            e = e;
                            str2 = str3;
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            }
            str = str2;
            o00O0.OooO00o(o000o0, concurrentHashMap);
        } catch (Exception e3) {
            e = e3;
        }
        if (concurrentHashMap.size() > 0) {
            String strOooO00o = OooO00o(concurrentHashMap);
            oo00o oo00oVar2 = concurrentHashMap.get(strOooO00o);
            if (oo00oVar2 != null) {
                if (oO00o00O.OooO00o) {
                    oO00o00O.OooO0O0(o00O0OO0.OooO00o, oO00o00O.OooO0OO(AtomString.ATOM_EXT_h4) + concurrentHashMap.size());
                    oO00o00O.OooO0O0(o00O0OO0.OooO00o, oO00o00O.OooO0OO("h5") + OooO00o(oo00oVar2.OooO0OO) + "广告类型：" + oo00oVar2.OooO0O0.getUbixInfo().adType + "   price:" + oo00oVar2.OooO00o + "   广告源:" + oo00oVar2.OooO0O0.mBaseAdConfig.OooO00o.OooO0OO + "   cacheKey:" + oo00oVar2.OooO0oo + "   uid:" + oo00oVar2.OooO0oO + "   requestId:" + oo00oVar2.OooO);
                }
                concurrentHashMap.remove(strOooO00o);
                oO00o00O.OooO0O0(o00O0OO0.OooO00o, oO00o00O.OooO0OO(AtomString.ATOM_EXT_h6) + concurrentHashMap.size());
                o00O00O.OooO00o(o000o0, oo00oVar2, concurrentHashMap, new o00O00());
                o00O0.OooO00o(o000o0, (Map<String, oo00o>) concurrentHashMap);
                oO00o00O.OooO0O0(o00O0OO0.OooO00o, "resultBean:" + oo00oVar2);
                return oo00oVar2;
            }
            errorInfo2 = new ErrorInfo(o0O0o.o0000O0O, "获取异常：没有拿到返回结果");
            str2 = str;
            oO00o00O.OooO0O0(o00O0OO0.OooO00o, str2 + errorInfo2);
            return errorInfo2;
        }
        oo00o oo00oVar3 = o000o0.OooO0OO.OooOO0.get(OooO00o(o000o0.OooO0OO.OooOO0));
        if (oo00oVar3 != null) {
            return oo00oVar3;
        }
        String str4 = oO00o00O.OooO0O0;
        StringBuilder sb2 = new StringBuilder();
        str2 = str;
        sb2.append(str2);
        sb2.append(errorInfo);
        Log.e(str4, sb2.toString());
        return errorInfo;
        ErrorInfo errorInfo3 = new ErrorInfo(o0O0o.o0000O0O, "获取异常：" + e.getMessage());
        Log.e(oO00o00O.OooO0O0, e.getMessage());
        errorInfo2 = errorInfo3;
        oO00o00O.OooO0O0(o00O0OO0.OooO00o, str2 + errorInfo2);
        return errorInfo2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0020 A[Catch: all -> 0x0011, Exception -> 0x0014, TRY_LEAVE, TryCatch #1 {Exception -> 0x0014, blocks: (B:5:0x0004, B:7:0x0008, B:9:0x000c, B:16:0x0017, B:18:0x001b, B:20:0x0020, B:23:0x0026, B:25:0x0037, B:27:0x003b, B:29:0x0049, B:31:0x004d, B:33:0x0057, B:34:0x005c, B:37:0x0060, B:40:0x0066, B:42:0x0070, B:44:0x0082), top: B:55:0x0004, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized o000O00O OooO00o(o000O0 o000o0, ErrorInfo errorInfo, boolean z) {
        o0O00o0 o0o00o0;
        try {
            if (!z) {
                try {
                    if (this.OooOO0o == 0 || this.OooOOO0 == 0 || o000o0.OooOOOO != 1) {
                        if (this.OooOOO != 0 && o000o0.OooOOOO == 2) {
                            if (!this.OooOOOO) {
                                OooO00o(o00O0OO0.OooO00o, oO00o00O.OooO0OO("h7"));
                                this.OooOOOO = true;
                                Object objOooO00o = OooO00o(o000o0, errorInfo);
                                if (objOooO00o != null) {
                                    if (objOooO00o instanceof oo00o) {
                                        o000O00O ubixInfo = ((oo00o) objOooO00o).OooO0O0.getUbixInfo();
                                        o000o0.OooOO0O = ubixInfo;
                                        o000O000 o000o000 = o000o0.OooO0OO;
                                        if (o000o000 != null && (o0o00o0 = o000o000.OooOOo0) != null) {
                                            ubixInfo.isRepeatClick = o0o00o0.OooO0o;
                                            ubixInfo.isCf = o0o00o0.OooO0oO;
                                        }
                                        if (!z) {
                                            o000o0.OooOOo0.onCallbackAdLoaded(ubixInfo);
                                        }
                                        return o000o0.OooOO0O;
                                    }
                                    if (objOooO00o instanceof ErrorInfo) {
                                        if (!z) {
                                            o000o0.OooOOo0.onCallbackNoAdError((ErrorInfo) objOooO00o);
                                        }
                                    } else if (!z) {
                                        o000o0.OooOOo0.onCallbackNoAdError(new ErrorInfo(o0O0o.o0000O0O, "发生未知异常."));
                                    }
                                } else if (!z) {
                                    o000o0.OooOOo0.onCallbackNoAdError(new ErrorInfo(o0O0o.o0000O0O, "发生未知异常.."));
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    Log.e(oO00o00O.OooO0O0, "获取异常" + e.getMessage());
                    if (!z) {
                        o000o0.OooOOo0.onCallbackNoAdError(new ErrorInfo(o0O0o.o0000O0O, "发生未知异常..."));
                    }
                }
            }
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }
}
