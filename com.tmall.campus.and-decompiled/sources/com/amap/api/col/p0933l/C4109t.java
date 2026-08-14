package com.amap.api.col.p0933l;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import com.amap.api.col.p0933l.C3946fh;
import com.amap.api.col.p0933l.C4110u;
import com.amap.api.maps.AMapException;
import com.amap.api.maps.MapsInitializer;
import com.amap.api.maps.interfaces.IGlOverlayLayer;
import com.autonavi.amap.mapcore.AMapEngineUtils;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;
import com.autonavi.base.amap.mapcore.tools.GLFileUtil;
import com.meizu.cloud.pushsdk.notification.model.AppIconSetting;
import com.tencent.mmkv.MMKV;
import java.lang.ref.WeakReference;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.amap.api.col.3l.t */
/* JADX INFO: compiled from: AuthTask.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4109t extends Thread {

    /* JADX INFO: renamed from: a */
    public WeakReference<IAMapDelegate> f7935a;

    /* JADX INFO: renamed from: b */
    public Context f7936b;

    public C4109t(Context context, IAMapDelegate iAMapDelegate) {
        this.f7935a = null;
        this.f7936b = context;
        this.f7935a = new WeakReference<>(iAMapDelegate);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        JSONObject jSONObjectOptJSONObject;
        WeakReference<IAMapDelegate> weakReference;
        WeakReference<IAMapDelegate> weakReference2;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        JSONObject jSONObjectOptJSONObject2;
        Object obj6;
        JSONObject jSONObjectOptJSONObject3;
        Object obj7;
        C3956fr c3956frM3941a;
        Object obj8;
        JSONObject jSONObjectOptJSONObject4;
        try {
            if (MapsInitializer.getNetWorkEnable()) {
                C3950fl.m4452a().m4457a(this.f7936b);
                StringBuilder sb = new StringBuilder();
                sb.append("14S");
                sb.append(";");
                sb.append("11K");
                sb.append(";");
                sb.append("001");
                sb.append(";");
                sb.append("14M");
                sb.append(";");
                sb.append("14L");
                sb.append(";");
                sb.append("16V");
                sb.append(";");
                sb.append("14Z");
                sb.append(";");
                sb.append("154");
                sb.append(";");
                sb.append("156");
                sb.append(";");
                sb.append("15C");
                sb.append(";");
                sb.append("16G");
                sb.append(";");
                sb.append("17W");
                sb.append(";");
                sb.append("17E");
                sb.append(";");
                sb.append("1A1");
                try {
                    WeakReference<IAMapDelegate> weakReference3 = this.f7935a;
                    if (weakReference3 != null && weakReference3.get() != null) {
                        IAMapDelegate iAMapDelegate = this.f7935a.get();
                        if (iAMapDelegate.getAMapExtraInterfaceManager() != null) {
                            String strM17805g = iAMapDelegate.getAMapExtraInterfaceManager().m17805g();
                            if (!TextUtils.isEmpty(strM17805g)) {
                                if (strM17805g.indexOf(";") == 0) {
                                    sb.append(strM17805g);
                                } else {
                                    sb.append(";");
                                    sb.append(strM17805g);
                                }
                            }
                        }
                    }
                } catch (Throwable unused) {
                }
                Pair<JSONObject, C3946fh.b.a> pairM5583a = m5583a(sb);
                if (pairM5583a != null && (obj8 = pairM5583a.first) != null && (jSONObjectOptJSONObject4 = ((JSONObject) obj8).optJSONObject("154")) != null && C3946fh.m4319a(jSONObjectOptJSONObject4.getString("able"), true)) {
                    String strOptString = jSONObjectOptJSONObject4.optString("mc");
                    String strOptString2 = jSONObjectOptJSONObject4.optString("si");
                    String strOptString3 = jSONObjectOptJSONObject4.optString("te");
                    if (!TextUtils.isEmpty(strOptString)) {
                        C3898dn.m3865a(this.f7936b, "approval_number", "mc", (Object) strOptString);
                    }
                    if (!TextUtils.isEmpty(strOptString2)) {
                        C3898dn.m3865a(this.f7936b, "approval_number", "si", (Object) strOptString2);
                    }
                    if (!TextUtils.isEmpty(strOptString3)) {
                        C3898dn.m3865a(this.f7936b, "approval_number", "te", (Object) strOptString3);
                    }
                }
                if (pairM5583a != null && pairM5583a.second != null && (c3956frM3941a = C3908dx.m3941a()) != null) {
                    c3956frM3941a.m4506a(((C3946fh.b.a) pairM5583a.second).f6733a);
                }
                if (pairM5583a != null) {
                    m5584a((C3946fh.b.a) pairM5583a.second);
                }
                if (pairM5583a != null) {
                    try {
                        Object obj9 = pairM5583a.first;
                        if (obj9 != null && (jSONObjectOptJSONObject = ((JSONObject) obj9).optJSONObject("14M")) != null && jSONObjectOptJSONObject.has("able") && C3946fh.m4319a(jSONObjectOptJSONObject.getString("able"), true)) {
                            if (System.currentTimeMillis() - C3898dn.m3863a(this.f7936b, "Map3DCache", "time", (Long) 0L).longValue() > (jSONObjectOptJSONObject.has("time") ? Math.max(60, jSONObjectOptJSONObject.getInt("time")) : MMKV.ExpireInMonth) * 1000 && (weakReference = this.f7935a) != null && weakReference.get() != null) {
                                this.f7935a.get().clearTileCache();
                            }
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
                if (pairM5583a != null && (obj7 = pairM5583a.first) != null) {
                    try {
                        JSONObject jSONObjectOptJSONObject5 = ((JSONObject) obj7).optJSONObject("14L");
                        if (jSONObjectOptJSONObject5 != null && jSONObjectOptJSONObject5.has("able")) {
                            boolean zM4319a = C3946fh.m4319a(jSONObjectOptJSONObject5.getString("able"), false);
                            WeakReference<IAMapDelegate> weakReference4 = this.f7935a;
                            if (weakReference4 != null && weakReference4.get() != null) {
                                this.f7935a.get().setHideLogoEnble(!zM4319a);
                            }
                        }
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                }
                if (pairM5583a != null && (obj6 = pairM5583a.first) != null && (jSONObjectOptJSONObject3 = ((JSONObject) obj6).optJSONObject("156")) != null) {
                    C3896dl.m3846a(C3946fh.m4319a(jSONObjectOptJSONObject3.optString("able"), false));
                }
                if (pairM5583a != null && pairM5583a.first != null) {
                    m5580a(this.f7936b, C3908dx.m3941a(), (JSONObject) pairM5583a.first);
                }
                if (pairM5583a != null && (obj5 = pairM5583a.first) != null && (jSONObjectOptJSONObject2 = ((JSONObject) obj5).optJSONObject("15C")) != null) {
                    final boolean zM4319a2 = C3946fh.m4319a(jSONObjectOptJSONObject2.optString("able"), false);
                    final String strOptString4 = jSONObjectOptJSONObject2.optString("logo_day_url");
                    final String strOptString5 = jSONObjectOptJSONObject2.optString("logo_day_md5");
                    final String strOptString6 = jSONObjectOptJSONObject2.optString("logo_night_url");
                    final String strOptString7 = jSONObjectOptJSONObject2.optString("logo_night_md5");
                    final String strOptString8 = jSONObjectOptJSONObject2.optString("logo_day_ipv6_url");
                    final String strOptString9 = jSONObjectOptJSONObject2.optString("logo_night_ipv6_url");
                    C3906dv.m3917a().m3920a(new AbstractRunnableC4048jb() { // from class: com.amap.api.col.3l.t.1
                        @Override // com.amap.api.col.p0933l.AbstractRunnableC4048jb
                        public final void runTask() {
                            if (!TextUtils.isEmpty(strOptString5) && !TextUtils.isEmpty(strOptString4)) {
                                boolean z = zM4319a2;
                                String str = AMapEngineUtils.LOGO_CUSTOM_ICON_DAY_NAME;
                                String str2 = strOptString4;
                                String str3 = strOptString5;
                                String str4 = strOptString8;
                                if (z) {
                                    C4110u.d dVar = new C4110u.d(str2, str3, str4, str);
                                    dVar.m5598a("amap_web_logo", "md5_day");
                                    Context context = C4109t.this.f7936b;
                                    C3908dx.m3941a();
                                    new C4110u(context, dVar).m5587a();
                                }
                                WeakReference<IAMapDelegate> weakReference5 = C4109t.this.f7935a;
                                if (weakReference5 != null && weakReference5.get() != null) {
                                    C4109t.this.f7935a.get().changeLogoIconStyle(str, z, 0);
                                }
                            }
                            if (TextUtils.isEmpty(strOptString7) || TextUtils.isEmpty(strOptString6)) {
                                return;
                            }
                            boolean z2 = zM4319a2;
                            String str5 = AMapEngineUtils.LOGO_CUSTOM_ICON_NIGHT_NAME;
                            String str6 = strOptString6;
                            String str7 = strOptString7;
                            String str8 = strOptString9;
                            if (z2) {
                                C4110u.d dVar2 = new C4110u.d(str6, str7, str8, str5);
                                dVar2.m5598a("amap_web_logo", "md5_night");
                                Context context2 = C4109t.this.f7936b;
                                C3908dx.m3941a();
                                new C4110u(context2, dVar2).m5587a();
                            }
                            WeakReference<IAMapDelegate> weakReference6 = C4109t.this.f7935a;
                            if (weakReference6 == null || weakReference6.get() == null) {
                                return;
                            }
                            C4109t.this.f7935a.get().changeLogoIconStyle(str5, z2, 1);
                        }
                    });
                }
                if (pairM5583a != null) {
                    try {
                        if (pairM5583a.first != null && (weakReference2 = this.f7935a) != null && weakReference2.get() != null) {
                            IAMapDelegate iAMapDelegate2 = this.f7935a.get();
                            if (iAMapDelegate2.getAMapExtraInterfaceManager() != null) {
                                iAMapDelegate2.getAMapExtraInterfaceManager().m17806h();
                            }
                        }
                    } catch (Throwable unused2) {
                    }
                }
                if (pairM5583a != null && (obj4 = pairM5583a.first) != null) {
                    m5582c((JSONObject) obj4);
                }
                if (pairM5583a != null && (obj3 = pairM5583a.first) != null) {
                    m5586d((JSONObject) obj3);
                }
                if (pairM5583a != null && (obj2 = pairM5583a.first) != null) {
                    m5581a((JSONObject) obj2);
                }
                if (pairM5583a != null && (obj = pairM5583a.first) != null) {
                    m5585b((JSONObject) obj);
                }
                C3987gv.m4780a(this.f7936b, C3908dx.m3941a());
                interrupt();
                WeakReference<IAMapDelegate> weakReference5 = this.f7935a;
                if (weakReference5 == null || weakReference5.get() == null) {
                    return;
                }
                this.f7935a.get().setRunLowFrame(false);
            }
        } catch (Throwable th3) {
            interrupt();
            C3987gv.m4789b(th3, "AMapDelegateImpGLSurfaceView", "mVerfy");
            th3.printStackTrace();
            C3910dz.m3995b(C3909dy.f6332e, "auth exception " + th3.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m5581a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            C3910dz.m3993a(jSONObject.optJSONObject("17E"));
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m5585b(JSONObject jSONObject) {
        IAMapDelegate iAMapDelegate;
        IAMapDelegate iAMapDelegate2;
        IAMapDelegate iAMapDelegate3;
        if (jSONObject == null) {
            return;
        }
        try {
            C4113x.m5610a().m5611a(jSONObject.optJSONObject("1A1"));
            if (!C4113x.m5610a().m5612a("feature_terrain") && (iAMapDelegate3 = this.f7935a.get()) != null) {
                iAMapDelegate3.setTerrainAuth(false);
                C3908dx.m3952a(new AMapException(AMapException.FEATURE_TERRAIN_NOT_SUPPORT));
            }
            if (!C4113x.m5610a().m5612a("feature_gltf") && (iAMapDelegate2 = this.f7935a.get()) != null) {
                IGlOverlayLayer glOverlayLayer = iAMapDelegate2.getGlOverlayLayer();
                if (glOverlayLayer != null) {
                    glOverlayLayer.clearOverlayByType("GLTFOVERLAY");
                }
                C3908dx.m3952a(new AMapException(AMapException.FEATURE_GLTF_NOT_SUPPORT));
            }
            if (C4113x.m5610a().m5612a("feature_mvt") || (iAMapDelegate = this.f7935a.get()) == null) {
                return;
            }
            IGlOverlayLayer glOverlayLayer2 = iAMapDelegate.getGlOverlayLayer();
            if (glOverlayLayer2 != null) {
                glOverlayLayer2.clearOverlayByType("MVTTILEOVERLAY");
            }
            C3908dx.m3952a(new AMapException(AMapException.FEATURE_MVT_NOT_SUPPORT));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m5582c(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("16G");
            boolean zM4319a = C3946fh.m4319a(jSONObjectOptJSONObject.optString("able", ""), false);
            boolean zM4319a2 = C3946fh.m4319a(jSONObjectOptJSONObject.optString("removeCache", ""), false);
            boolean zM4319a3 = C3946fh.m4319a(jSONObjectOptJSONObject.optString("uploadInfo", ""), false);
            C3899do.m3867a(zM4319a);
            C3899do.m3869b(zM4319a2);
            C3899do.m3871c(zM4319a3);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m5580a(Context context, C3956fr c3956fr, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("16V");
            boolean zM4319a = C3946fh.m4319a(jSONObjectOptJSONObject.optString(AppIconSetting.DEFAULT_LARGE_ICON, ""), false);
            String strOptString = jSONObjectOptJSONObject.optString("dis", "");
            boolean zM4319a2 = C3946fh.m4319a(jSONObjectOptJSONObject.optString("able", ""), false);
            boolean zM4319a3 = C3946fh.m4319a(jSONObjectOptJSONObject.optString("isFilter", ""), true);
            if (!zM4319a || C3957fs.m4550e(strOptString)) {
                C3989gx.m4809a(c3956fr).m4810a(context, zM4319a2, zM4319a3);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m5586d(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            C3898dn.m3865a(this.f7936b, "amap_param", "overlay_use_old_type", Boolean.valueOf(!C3946fh.m4319a(jSONObject.optJSONObject("17W").optString("able", ""), false)));
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m5584a(C3946fh.b.a aVar) {
        if (aVar != null) {
            try {
                C3904dt.m3894a(this.f7936b, "maploc", "ue", Boolean.valueOf(aVar.f6733a));
                JSONObject jSONObject = aVar.f6735c;
                int iOptInt = jSONObject.optInt("fn", 1000);
                int iOptInt2 = jSONObject.optInt("mpn", 0);
                if (iOptInt2 > 500) {
                    iOptInt2 = 500;
                }
                if (iOptInt2 < 30) {
                    iOptInt2 = 30;
                }
                C4027ih.m5081a(iOptInt, C3946fh.m4319a(jSONObject.optString("igu"), false));
                C3904dt.m3894a(this.f7936b, "maploc", "opn", Integer.valueOf(iOptInt2));
            } catch (Throwable th) {
                C3987gv.m4789b(th, "AuthUtil", "loadConfigDataUploadException");
            }
        }
    }

    @Override // java.lang.Thread
    public final void interrupt() {
        super.interrupt();
    }

    /* JADX INFO: renamed from: a */
    public final Pair<JSONObject, C3946fh.b.a> m5583a(StringBuilder sb) {
        String string;
        JSONObject jSONObject;
        C3946fh.b.a aVar;
        WeakReference<IAMapDelegate> weakReference;
        try {
            long jLongValue = C3898dn.m3863a(this.f7936b, "cloud_config_pull", "cloud_config_pull_timestamp", (Long) 0L).longValue();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (Math.abs(jCurrentTimeMillis - jLongValue) >= 86400000) {
                string = sb.toString();
                string.replaceAll(";;", ";");
                C3898dn.m3865a(this.f7936b, "cloud_config_pull", "cloud_config_pull_timestamp", (Object) new Long(jCurrentTimeMillis));
            } else {
                string = "";
            }
            C3946fh.b bVarM4298a = C3946fh.m4298a(this.f7936b, C3908dx.m3941a(), string, (Map<String, String>) null);
            if (C3946fh.f6694a != 1 && string != "" && bVarM4298a != null && (weakReference = this.f7935a) != null && weakReference.get() != null) {
                Message messageObtainMessage = this.f7935a.get().getMainHandler().obtainMessage();
                messageObtainMessage.what = 2;
                String str = bVarM4298a.f6726c;
                if (str != null) {
                    messageObtainMessage.obj = str;
                }
                this.f7935a.get().getMainHandler().sendMessage(messageObtainMessage);
            }
            String str2 = GLFileUtil.getCacheDir(this.f7936b).getAbsolutePath() + "/authCustomConfigName";
            if (!TextUtils.isEmpty(string) && bVarM4298a != null && (jSONObject = bVarM4298a.f6729f) != null) {
                GLFileUtil.writeDatasToFile(str2, jSONObject.toString().getBytes());
            } else {
                jSONObject = new JSONObject(new String(GLFileUtil.readFileContents(str2)));
            }
            String str3 = GLFileUtil.getCacheDir(this.f7936b).getAbsolutePath() + "/authLogConfigName";
            if (!TextUtils.isEmpty(string) && bVarM4298a != null && bVarM4298a.f6730g != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("IsExceptionUpdate", bVarM4298a.f6730g.f6733a);
                jSONObject2.put("mOfflineLoc", bVarM4298a.f6730g.f6735c);
                GLFileUtil.writeDatasToFile(str3, jSONObject2.toString().getBytes());
                aVar = bVarM4298a.f6730g;
            } else {
                byte[] fileContents = GLFileUtil.readFileContents(str3);
                C3946fh.b.a aVar2 = new C3946fh.b.a();
                JSONObject jSONObject3 = new JSONObject(new String(fileContents));
                aVar2.f6733a = jSONObject3.getBoolean("IsExceptionUpdate");
                if (jSONObject3.has("mOfflineLoc")) {
                    aVar2.f6735c = jSONObject3.getJSONObject("mOfflineLoc");
                }
                aVar = aVar2;
            }
            return new Pair<>(jSONObject, aVar);
        } catch (Throwable unused) {
            return null;
        }
    }
}
