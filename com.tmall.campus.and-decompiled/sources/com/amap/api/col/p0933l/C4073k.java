package com.amap.api.col.p0933l;

import android.content.Context;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import com.amap.api.col.p0933l.C3877cs;
import com.amap.api.maps.model.CustomMapStyleOptions;
import com.amap.api.maps.model.MyTrafficStyle;
import com.autonavi.amap.mapcore.AMapEngineUtils;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;
import com.autonavi.base.amap.mapcore.FileUtil;
import com.autonavi.base.amap.mapcore.MapConfig;
import com.autonavi.base.amap.mapcore.tools.GLFileUtil;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.amap.api.col.3l.k */
/* JADX INFO: compiled from: AMapCustomStyleManager.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4073k implements C3877cs.a {

    /* JADX INFO: renamed from: B */
    public boolean f7538B;

    /* JADX INFO: renamed from: E */
    public a f7541E;

    /* JADX INFO: renamed from: b */
    public IAMapDelegate f7543b;

    /* JADX INFO: renamed from: c */
    public CustomMapStyleOptions f7544c;

    /* JADX INFO: renamed from: i */
    public int f7550i;

    /* JADX INFO: renamed from: j */
    public Context f7551j;

    /* JADX INFO: renamed from: q */
    public boolean f7558q;

    /* JADX INFO: renamed from: r */
    public boolean f7559r;

    /* JADX INFO: renamed from: v */
    public C3877cs f7563v;

    /* JADX INFO: renamed from: w */
    public C3877cs f7564w;

    /* JADX INFO: renamed from: a */
    public final String f7542a = "__MACOSX";

    /* JADX INFO: renamed from: d */
    public boolean f7545d = false;

    /* JADX INFO: renamed from: e */
    public boolean f7546e = false;

    /* JADX INFO: renamed from: f */
    public boolean f7547f = false;

    /* JADX INFO: renamed from: g */
    public boolean f7548g = false;

    /* JADX INFO: renamed from: h */
    public boolean f7549h = false;

    /* JADX INFO: renamed from: k */
    public byte[] f7552k = null;

    /* JADX INFO: renamed from: l */
    public byte[] f7553l = null;

    /* JADX INFO: renamed from: m */
    public byte[] f7554m = null;

    /* JADX INFO: renamed from: n */
    public byte[] f7555n = null;

    /* JADX INFO: renamed from: o */
    public byte[] f7556o = null;

    /* JADX INFO: renamed from: p */
    public byte[] f7557p = null;

    /* JADX INFO: renamed from: s */
    public boolean f7560s = false;

    /* JADX INFO: renamed from: t */
    public boolean f7561t = false;

    /* JADX INFO: renamed from: u */
    public boolean f7562u = false;

    /* JADX INFO: renamed from: x */
    public byte[] f7565x = null;

    /* JADX INFO: renamed from: y */
    public byte[] f7566y = null;

    /* JADX INFO: renamed from: z */
    public byte[] f7567z = null;

    /* JADX INFO: renamed from: A */
    public boolean f7537A = false;

    /* JADX INFO: renamed from: C */
    public HashMap<String, byte[]> f7539C = new HashMap<>();

    /* JADX INFO: renamed from: D */
    public MyTrafficStyle f7540D = new MyTrafficStyle();

    /* JADX INFO: renamed from: com.amap.api.col.3l.k$a */
    /* JADX INFO: compiled from: AMapCustomStyleManager.java */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo5317a();
    }

    public C4073k(IAMapDelegate iAMapDelegate, Context context, boolean z) {
        this.f7550i = -1;
        this.f7558q = false;
        this.f7559r = false;
        this.f7538B = false;
        this.f7543b = iAMapDelegate;
        this.f7551j = context;
        this.f7558q = false;
        this.f7559r = false;
        this.f7538B = z;
        this.f7550i = iAMapDelegate.getGLMapEngine().getEngineIDWithType(1);
    }

    /* JADX INFO: renamed from: a */
    public final void m5301a() {
        IAMapDelegate iAMapDelegate;
        if (this.f7544c == null || this.f7559r) {
            return;
        }
        try {
            MapConfig mapConfig = this.f7543b.getMapConfig();
            if (mapConfig == null) {
                return;
            }
            synchronized (this) {
                try {
                    if (mapConfig.isHideLogoEnable() && (iAMapDelegate = this.f7543b) != null && iAMapDelegate.getUiSettings() != null) {
                        if (this.f7543b.getUiSettings().isLogoEnable()) {
                            if (this.f7544c.isEnable()) {
                                if (this.f7561t) {
                                    this.f7543b.getUiSettings().setLogoEnable(false);
                                }
                            } else {
                                this.f7543b.getUiSettings().setLogoEnable(true);
                            }
                        } else if (!this.f7561t) {
                            this.f7543b.getUiSettings().setLogoEnable(true);
                        }
                    }
                    if (this.f7545d) {
                        if (this.f7544c.isEnable()) {
                            this.f7543b.getGLMapEngine().setNativeMapModeAndStyle(this.f7550i, 0, 0);
                            mapConfig.setCustomStyleEnable(true);
                            this.f7545d = false;
                        } else {
                            this.f7543b.getGLMapEngine().setNativeMapModeAndStyle(this.f7550i, mapConfig.getMapStyleMode(), mapConfig.getMapStyleTime());
                            this.f7561t = false;
                            if (mapConfig.isCustomStyleEnable()) {
                                if (mapConfig.getMapStyleMode() == 0 && mapConfig.getMapStyleTime() == 0) {
                                    m5314g();
                                }
                                m5315h();
                                if (this.f7562u) {
                                    m5313f();
                                }
                                mapConfig.setCustomStyleEnable(false);
                            }
                            this.f7545d = false;
                            return;
                        }
                    }
                    if (this.f7547f) {
                        String styleTexturePath = this.f7544c.getStyleTexturePath();
                        if (this.f7544c.getStyleTextureData() == null && !TextUtils.isEmpty(styleTexturePath)) {
                            this.f7544c.setStyleTextureData(FileUtil.readFileContents(styleTexturePath));
                        }
                        if (this.f7544c.getStyleTextureData() != null) {
                            this.f7537A = true;
                            if (mapConfig.isProFunctionAuthEnable()) {
                                this.f7560s = true;
                                this.f7543b.getGLMapEngine().setCustomStyleTexture(this.f7550i, this.f7544c.getStyleTextureData());
                                mapConfig.setUseProFunction(true);
                            } else {
                                m5315h();
                            }
                        } else {
                            m5315h();
                            this.f7537A = false;
                        }
                        this.f7547f = false;
                    }
                    if (this.f7546e) {
                        String styleDataPath = this.f7544c.getStyleDataPath();
                        if (this.f7544c.getStyleData() == null && !TextUtils.isEmpty(styleDataPath)) {
                            this.f7544c.setStyleData(FileUtil.readFileContents(styleDataPath));
                        }
                        if (this.f7544c.getStyleData() != null || this.f7565x != null) {
                            if (this.f7556o == null) {
                                this.f7556o = m5300c(FileUtil.readFileContentsFromAssets(this.f7551j, AMapEngineUtils.MAP_MAP_ASSETS_NAME + File.separator + AMapEngineUtils.MAP_MAP_ASSETS_STYLE_DATA_0_FOR_TEXTURE));
                            }
                            byte[] styleData = this.f7565x;
                            if (styleData == null) {
                                styleData = this.f7544c.getStyleData();
                            }
                            if (!m5299b(styleData)) {
                                C3889dd.m3826a();
                            } else {
                                this.f7543b.getGLMapEngine().setCustomStyleData(this.f7550i, styleData, this.f7556o);
                                this.f7561t = true;
                                IAMapDelegate iAMapDelegate2 = this.f7543b;
                                if (iAMapDelegate2 != null) {
                                    iAMapDelegate2.resetRenderTime();
                                }
                            }
                        } else if (this.f7561t) {
                            this.f7545d = true;
                            this.f7544c.setEnable(false);
                        }
                        this.f7546e = false;
                    }
                    if (this.f7548g) {
                        String styleExtraPath = this.f7544c.getStyleExtraPath();
                        if (this.f7544c.getStyleExtraData() == null && !TextUtils.isEmpty(styleExtraPath)) {
                            this.f7544c.setStyleExtraData(FileUtil.readFileContents(styleExtraPath));
                        }
                        if (this.f7544c.getStyleExtraData() != null || this.f7566y != null) {
                            byte[] styleExtraData = this.f7566y;
                            if (styleExtraData == null) {
                                styleExtraData = this.f7544c.getStyleExtraData();
                            }
                            if (styleExtraData != null) {
                                m5307a(styleExtraData);
                                this.f7562u = true;
                            }
                        }
                        this.f7548g = false;
                    }
                    if (this.f7549h) {
                        m5304a(mapConfig);
                        this.f7549h = false;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            C3987gv.m4789b(th2, "AMapCustomStyleManager", "updateStyle");
            C3908dx.m3952a(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m5307a(byte[] bArr) {
        C3881cw c3881cwM3721a;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        if (bArr == null || (c3881cwM3721a = C3884cz.m3721a(bArr)) == null || c3881cwM3721a.m3711a() == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(c3881cwM3721a.m3711a());
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("mapStyle");
            String strOptString = null;
            boolean zOptBoolean = true;
            if (jSONObjectOptJSONObject3 != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject3.optJSONObject("bg")) != null) {
                zOptBoolean = jSONObjectOptJSONObject2.optBoolean("visible", true);
                strOptString = jSONObjectOptJSONObject2.optString("lineColor", null);
            }
            m5305a(strOptString, zOptBoolean);
            JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("layer");
            if (jSONObjectOptJSONObject4 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject4.optJSONObject("traffic")) != null) {
                JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject.optJSONObject("multiFillColors");
                if (jSONObjectOptJSONObject.optBoolean("visible") && jSONObjectOptJSONObject5 != null) {
                    int iM3720a = C3884cz.m3720a(jSONObjectOptJSONObject5.optString("smooth"));
                    int iM3720a2 = C3884cz.m3720a(jSONObjectOptJSONObject5.optString("slow"));
                    int iM3720a3 = C3884cz.m3720a(jSONObjectOptJSONObject5.optString("congested"));
                    int iM3720a4 = C3884cz.m3720a(jSONObjectOptJSONObject5.optString("seriousCongested"));
                    this.f7540D.setSmoothColor(iM3720a);
                    this.f7540D.setSlowColor(iM3720a2);
                    this.f7540D.setCongestedColor(iM3720a3);
                    this.f7540D.setSeriousCongestedColor(iM3720a4);
                    if (this.f7557p == null) {
                        this.f7557p = FileUtil.readFileContentsFromAssets(this.f7551j, AMapEngineUtils.MAP_MAP_ASSETS_NAME + File.separator + AMapEngineUtils.MAP_MAP_ASSETS_TRL_NAME);
                    }
                    this.f7543b.setTrafficStyleWithTexture(this.f7557p, this.f7540D);
                }
            }
            JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject("third_layer");
            if (jSONObjectOptJSONObject6 != null) {
                m5306a(jSONObjectOptJSONObject6);
            }
        } catch (Throwable th) {
            C3987gv.m4789b(th, "AMapCustomStyleManager", "setExtraStyle");
            C3908dx.m3952a(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m5306a(JSONObject jSONObject) {
        this.f7543b.getGLMapEngine().setCustomThirdLayerStyle(this.f7550i, jSONObject.toString());
    }

    /* JADX INFO: renamed from: a */
    public final void m5305a(String str, boolean z) {
        boolean z2;
        int iM3720a = !TextUtils.isEmpty(str) ? C3884cz.m3720a(str) : Integer.MIN_VALUE;
        IAMapDelegate iAMapDelegate = this.f7543b;
        if (iAMapDelegate == null || iAMapDelegate.getGLMapEngine() == null) {
            return;
        }
        if (this.f7554m == null) {
            this.f7554m = FileUtil.readFileContentsFromAssets(this.f7551j, AMapEngineUtils.MAP_MAP_ASSETS_NAME + File.separator + AMapEngineUtils.MAP_MAP_ASSETS_BACKGROUND_NAME);
        }
        byte[] bArr = this.f7554m;
        if (bArr != null) {
            if (z) {
                if (iM3720a == Integer.MIN_VALUE) {
                    z2 = true;
                }
                this.f7543b.getGLMapEngine().setBackgroundTexture(this.f7550i, C3908dx.m3968a((byte[]) bArr.clone(), 0, iM3720a, z2));
            }
            iM3720a = 0;
            z2 = false;
            this.f7543b.getGLMapEngine().setBackgroundTexture(this.f7550i, C3908dx.m3968a((byte[]) bArr.clone(), 0, iM3720a, z2));
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m5313f() {
        IAMapDelegate iAMapDelegate = this.f7543b;
        if (iAMapDelegate != null && iAMapDelegate.getGLMapEngine() != null && this.f7557p != null) {
            this.f7543b.getGLMapEngine().setTrafficStyleWithTexture(this.f7550i, this.f7557p, new MyTrafficStyle());
        }
        IAMapDelegate iAMapDelegate2 = this.f7543b;
        if (iAMapDelegate2 != null && iAMapDelegate2.getGLMapEngine() != null && this.f7554m != null) {
            this.f7543b.getGLMapEngine().setBackgroundTexture(this.f7550i, this.f7554m);
        }
        this.f7562u = false;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m5299b(byte[] bArr) {
        if (bArr == null) {
            return true;
        }
        try {
            if (bArr.length < 8) {
                return false;
            }
            if (((bArr[4] & 255) | ((bArr[7] << 24) & (-16777216)) | ((bArr[6] << 16) & 16711680) | ((bArr[5] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK)) != 2001) {
                return false;
            }
        } catch (Throwable th) {
            C3987gv.m4789b(th, "AMapCustomStyleManager", "checkData");
            C3908dx.m3952a(th);
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    public final void m5314g() {
        if (this.f7538B) {
            if (this.f7553l == null) {
                this.f7553l = m5300c(FileUtil.readFileContentsFromAssets(this.f7551j, AMapEngineUtils.MAP_MAP_ASSETS_NAME + File.separator + AMapEngineUtils.MAP_MAP_ASSETS_STYLE_DATA_ABROAD));
            }
        } else if (this.f7553l == null) {
            this.f7553l = m5300c(FileUtil.readFileContentsFromAssets(this.f7551j, AMapEngineUtils.MAP_MAP_ASSETS_NAME + File.separator + AMapEngineUtils.MAP_MAP_ASSETS_STYLE_DATA));
        }
        this.f7543b.getGLMapEngine().setCustomStyleData(this.f7550i, this.f7553l, this.f7552k);
        this.f7561t = false;
        this.f7539C.clear();
    }

    /* JADX INFO: renamed from: h */
    public final void m5315h() {
        if (this.f7560s) {
            if (this.f7555n == null) {
                this.f7555n = FileUtil.readFileContentsFromAssets(this.f7551j, AMapEngineUtils.MAP_MAP_ASSETS_NAME + File.separator + AMapEngineUtils.MAP_MAP_ASSETS_ICON_5_NAME_FOR_CUSTOM);
            }
            this.f7560s = false;
            this.f7543b.getGLMapEngine().setCustomStyleTexture(this.f7550i, this.f7555n);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m5303a(CustomMapStyleOptions customMapStyleOptions) {
        IAMapDelegate iAMapDelegate;
        if (this.f7544c == null || customMapStyleOptions == null) {
            return;
        }
        synchronized (this) {
            try {
                if (!this.f7558q) {
                    this.f7558q = true;
                    if (this.f7544c.isEnable()) {
                        this.f7545d = true;
                    }
                }
                if (this.f7544c.isEnable() != customMapStyleOptions.isEnable()) {
                    this.f7544c.setEnable(customMapStyleOptions.isEnable());
                    this.f7545d = true;
                    C3905du.m3908b(this.f7551j, customMapStyleOptions.isEnable());
                }
                if (this.f7544c.isEnable()) {
                    if (!TextUtils.equals(this.f7544c.getStyleId(), customMapStyleOptions.getStyleId())) {
                        this.f7544c.setStyleId(customMapStyleOptions.getStyleId());
                        String styleId = this.f7544c.getStyleId();
                        if (!TextUtils.isEmpty(styleId) && (iAMapDelegate = this.f7543b) != null && iAMapDelegate.getMapConfig() != null && this.f7543b.getMapConfig().isProFunctionAuthEnable()) {
                            if (this.f7563v == null) {
                                if (this.f7538B) {
                                    this.f7563v = new C3877cs(this.f7551j, this, 2, "abroad_sdk_json_sdk_780_zip");
                                } else {
                                    this.f7563v = new C3877cs(this.f7551j, this, 1, "sdk_780");
                                }
                            }
                            this.f7563v.m3693a(styleId);
                            this.f7563v.m3696b();
                            if (this.f7564w == null) {
                                this.f7564w = new C3877cs(this.f7551j, this, 0, null);
                            }
                            this.f7564w.m3693a(styleId);
                            this.f7564w.m3696b();
                        }
                    }
                    if (!TextUtils.equals(this.f7544c.getStyleDataPath(), customMapStyleOptions.getStyleDataPath())) {
                        this.f7544c.setStyleDataPath(customMapStyleOptions.getStyleDataPath());
                        this.f7546e = true;
                    }
                    if (this.f7544c.getStyleData() != customMapStyleOptions.getStyleData()) {
                        this.f7544c.setStyleData(customMapStyleOptions.getStyleData());
                        this.f7546e = true;
                    }
                    if (!TextUtils.equals(this.f7544c.getStyleTexturePath(), customMapStyleOptions.getStyleTexturePath())) {
                        this.f7544c.setStyleTexturePath(customMapStyleOptions.getStyleTexturePath());
                        this.f7547f = true;
                    }
                    if (this.f7544c.getStyleTextureData() != customMapStyleOptions.getStyleTextureData()) {
                        this.f7544c.setStyleTextureData(customMapStyleOptions.getStyleTextureData());
                        this.f7547f = true;
                    }
                    if (!TextUtils.equals(this.f7544c.getStyleExtraPath(), customMapStyleOptions.getStyleExtraPath())) {
                        this.f7544c.setStyleExtraPath(customMapStyleOptions.getStyleExtraPath());
                        this.f7548g = true;
                    }
                    if (this.f7544c.getStyleExtraData() != customMapStyleOptions.getStyleExtraData()) {
                        this.f7544c.setStyleExtraData(customMapStyleOptions.getStyleExtraData());
                        this.f7548g = true;
                    }
                    if (!TextUtils.equals(this.f7544c.getStyleResDataPath(), customMapStyleOptions.getStyleResDataPath())) {
                        this.f7544c.setStyleResDataPath(customMapStyleOptions.getStyleResDataPath());
                        this.f7549h = true;
                    }
                    if (this.f7544c.getStyleResData() != customMapStyleOptions.getStyleResData()) {
                        this.f7544c.setStyleResData(customMapStyleOptions.getStyleResData());
                        this.f7549h = true;
                    }
                    C3905du.m3905a(this.f7551j, true);
                } else {
                    m5316i();
                    C3905du.m3905a(this.f7551j, false);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m5309b() {
        if (this.f7544c == null) {
            return;
        }
        synchronized (this) {
            try {
                IAMapDelegate iAMapDelegate = this.f7543b;
                if (iAMapDelegate != null && iAMapDelegate.getMapConfig() != null && !this.f7543b.getMapConfig().isProFunctionAuthEnable()) {
                    this.f7544c.setStyleId(null);
                    this.f7565x = null;
                    this.f7566y = null;
                    this.f7567z = null;
                }
                this.f7547f = true;
                this.f7546e = true;
                if (this.f7562u) {
                    this.f7548g = true;
                }
                this.f7545d = true;
                this.f7549h = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m5300c(byte[] bArr) {
        GZIPInputStream gZIPInputStream;
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
            try {
                byte[] bArr2 = new byte[256];
                while (true) {
                    int i = gZIPInputStream.read(bArr2);
                    if (i >= 0) {
                        byteArrayOutputStream.write(bArr2, 0, i);
                    } else {
                        return byteArrayOutputStream.toByteArray();
                    }
                }
            } catch (Throwable th) {
                th = th;
                try {
                    C3908dx.m3952a(th);
                    th.printStackTrace();
                    return null;
                } finally {
                    GLFileUtil.closeQuietly(byteArrayOutputStream);
                    GLFileUtil.closeQuietly(byteArrayInputStream);
                    GLFileUtil.closeQuietly(gZIPInputStream);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            gZIPInputStream = null;
        }
    }

    @Override // com.amap.api.col.p0933l.C3877cs.a
    /* JADX INFO: renamed from: a */
    public final void mo3699a(byte[] bArr, int i) {
        mo3700b(bArr, i);
    }

    @Override // com.amap.api.col.p0933l.C3877cs.a
    /* JADX INFO: renamed from: b */
    public final void mo3700b(byte[] bArr, int i) {
        MapConfig mapConfig;
        a aVar;
        if (this.f7544c != null) {
            synchronized (this) {
                try {
                    IAMapDelegate iAMapDelegate = this.f7543b;
                    if (iAMapDelegate != null && (mapConfig = iAMapDelegate.getMapConfig()) != null && mapConfig.isProFunctionAuthEnable()) {
                        mapConfig.setUseProFunction(true);
                        if (i == 1) {
                            this.f7565x = bArr;
                            this.f7546e = true;
                        } else if (i == 0) {
                            this.f7566y = bArr;
                            this.f7548g = true;
                        } else if (i == 2) {
                            String str = this.f7544c.getStyleId() + "_sdk_780.data";
                            String str2 = this.f7544c.getStyleId() + "_abroad_sdk.json";
                            Map<String, byte[]> mapUncompressToByteWithKeys = FileUtil.uncompressToByteWithKeys(bArr, new String[]{str, str2});
                            if (mapUncompressToByteWithKeys != null) {
                                byte[] bArr2 = mapUncompressToByteWithKeys.get(str);
                                if (bArr2 != null) {
                                    this.f7565x = bArr2;
                                    this.f7546e = true;
                                }
                                if (mapUncompressToByteWithKeys.get(str2) != null && (aVar = this.f7541E) != null) {
                                    aVar.mo5317a();
                                }
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m5298b(String str) {
        int iIndexOf;
        return (str == null || (iIndexOf = str.indexOf("99999_")) == -1) ? str : str.substring(0, iIndexOf).replace("99999_", "");
    }

    /* JADX INFO: renamed from: a */
    public final void m5304a(MapConfig mapConfig) {
        byte[] bArr;
        if (!mapConfig.isProFunctionAuthEnable()) {
            this.f7539C.clear();
            return;
        }
        String styleResDataPath = this.f7544c.getStyleResDataPath();
        if (this.f7544c.getStyleResData() == null && !TextUtils.isEmpty(styleResDataPath)) {
            this.f7544c.setStyleResData(FileUtil.readFileContents(styleResDataPath));
        }
        if (this.f7544c.getStyleResData() == null && this.f7567z == null) {
            return;
        }
        byte[] styleResData = this.f7567z;
        if (styleResData == null) {
            styleResData = this.f7544c.getStyleResData();
        }
        if (styleResData != null) {
            mapConfig.setUseProFunction(true);
            this.f7539C.clear();
            Map<String, byte[]> mapUncompressToByteWithKeys = FileUtil.uncompressToByteWithKeys(styleResData, null);
            if (mapUncompressToByteWithKeys != null) {
                for (String str : mapUncompressToByteWithKeys.keySet()) {
                    if (str != null && !str.contains("__MACOSX") && (bArr = mapUncompressToByteWithKeys.get(str)) != null) {
                        if (FileUtil.isGzip(bArr)) {
                            this.f7539C.put(str, bArr);
                        } else {
                            this.f7539C.put(str, FileUtil.compress(bArr));
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m5308a(String str) {
        MapConfig mapConfig;
        if (str == null || (mapConfig = this.f7543b.getMapConfig()) == null) {
            return null;
        }
        if (!mapConfig.isProFunctionAuthEnable()) {
            return FileUtil.readFileContentsFromAssetsByPreName(this.f7551j, AMapEngineUtils.MAP_MAP_ASSETS_NAME, m5298b(str));
        }
        for (String str2 : this.f7539C.keySet()) {
            if (str.contains(str2)) {
                return this.f7539C.get(str2);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m5302a(a aVar) {
        this.f7541E = aVar;
    }

    /* JADX INFO: renamed from: c */
    public final void m5310c() {
        if (this.f7544c == null) {
            this.f7544c = new CustomMapStyleOptions();
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m5311d() {
        return this.f7544c != null;
    }

    /* JADX INFO: renamed from: e */
    public final void m5312e() {
        synchronized (this) {
            try {
                CustomMapStyleOptions customMapStyleOptions = this.f7544c;
                if (customMapStyleOptions != null) {
                    customMapStyleOptions.setEnable(false);
                    m5316i();
                    this.f7545d = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m5316i() {
        CustomMapStyleOptions customMapStyleOptions = this.f7544c;
        if (customMapStyleOptions != null) {
            customMapStyleOptions.setStyleId(null);
            this.f7544c.setStyleDataPath(null);
            this.f7544c.setStyleData(null);
            this.f7544c.setStyleTexturePath(null);
            this.f7544c.setStyleTextureData(null);
            this.f7544c.setStyleExtraData(null);
            this.f7544c.setStyleExtraPath(null);
        }
    }
}
