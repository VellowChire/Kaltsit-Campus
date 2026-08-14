package com.byazt.aur;

import android.content.res.AssetManager;
import android.content.res.Resources;
import android.text.TextUtils;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.ydj.C10890g;
import com.byazt.ydj.C10899z;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.util.FieldUtils;
import com.bytedance.pangle.util.MethodUtils;
import com.luck.picture.lib.config.PictureConfig;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.aur.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, PictureConfig.REQUEST_CAMERA, 16})
public class C7054vf {

    /* JADX INFO: renamed from: vf */
    public static Map<String, Integer> f28764vf = new HashMap();

    /* JADX INFO: renamed from: a */
    public LinkedHashMap<String, Integer> f28765a;

    static {
        List<String> listM53206vf = C10899z.m53206vf();
        if (listM53206vf == null || listM53206vf.size() <= 0) {
            return;
        }
        Iterator<String> it = listM53206vf.iterator();
        while (it.hasNext()) {
            f28764vf.put(it.next(), 0);
        }
    }

    public C7054vf() {
        LinkedHashMap<String, Integer> linkedHashMap = new LinkedHashMap<>();
        this.f28765a = linkedHashMap;
        linkedHashMap.put(Zeus.getAppApplication().getApplicationInfo().sourceDir, 0);
    }

    /* JADX INFO: renamed from: vf */
    public AssetManager m27532vf(AssetManager assetManager, String str, boolean z) {
        AssetManager assetManagerM27531vf;
        if (str.endsWith(".frro")) {
            ZeusLogger.m55334w(ZeusLogger.TAG_LOAD, "AssetManagerProcessor updateAssetManager skip frro. ".concat(str));
            return assetManager;
        }
        if (C10890g.m53136vf()) {
            if (C10890g.m53137w()) {
                assetManagerM27531vf = m27530t(assetManager, str, z);
                if (!C10899z.m53208vf(assetManagerM27531vf, str)) {
                    assetManagerM27531vf = m27529a(assetManager, str, z);
                }
            } else {
                assetManagerM27531vf = m27529a(assetManager, str, z);
            }
        } else {
            assetManagerM27531vf = m27531vf(assetManager, str);
        }
        synchronized (this.f28765a) {
            this.f28765a.put(str, 0);
        }
        return assetManagerM27531vf;
    }

    /* JADX INFO: renamed from: a */
    private AssetManager m27529a(AssetManager assetManager, String str, boolean z) {
        String str2 = "addAssetPath";
        String str3 = z ? "addAssetPathAsSharedLibrary" : "addAssetPath";
        if (C10890g.m53122cz() && !z && str.startsWith("/product/overlay/")) {
            str3 = "addOverlayPath";
        }
        Method accessibleMethod = MethodUtils.getAccessibleMethod(AssetManager.class, str3, String.class);
        if (accessibleMethod == null && z) {
            accessibleMethod = MethodUtils.getAccessibleMethod(AssetManager.class, "addAssetPath", String.class);
            ZeusLogger.m55334w(ZeusLogger.TAG_LOAD, "AssetManagerProcessor AssetManager.addAssetPath() invoke addAssetPathAsSharedLibrary failed. use addAssetPath.");
        } else {
            str2 = str3;
        }
        if (accessibleMethod != null) {
            int i = 3;
            while (true) {
                int i2 = i - 1;
                if (i < 0) {
                    break;
                }
                try {
                    int iIntValue = ((Integer) accessibleMethod.invoke(assetManager, str)).intValue();
                    if (iIntValue != 0) {
                        ZeusLogger.m55330i(ZeusLogger.TAG_LOAD, "AssetManagerProcessor invoke AssetManager.addAssetPath() success, cookie = " + iIntValue + ", path = " + str);
                        break;
                    }
                    ZeusLogger.m55334w(ZeusLogger.TAG_LOAD, "AssetManagerProcessor invoke AssetManager.addAssetPath() failed, cookie = " + iIntValue + TextNode.PADDING_TEXT + str);
                } catch (Exception e) {
                    ZeusLogger.m55335w(ZeusLogger.TAG_LOAD, "AssetManagerProcessor invoke AssetManager.addAssetPath() failed. asSharedLibrary = " + z + ", methodName = " + str2, e);
                }
                i = i2;
            }
        } else {
            ZeusLogger.m55334w(ZeusLogger.TAG_LOAD, "AssetManagerProcessor reflect AssetManager.addAssetPath() failed. addAssetPathMethod == null. asSharedLibrary = " + z + " methodName:" + str2);
        }
        return assetManager;
    }

    /* JADX INFO: renamed from: t */
    private AssetManager m27530t(AssetManager assetManager, String str, boolean z) {
        int iIntValue;
        Throwable th = null;
        int i = 3;
        loop0: while (true) {
            int i2 = i - 1;
            if (i < 0) {
                break;
            }
            try {
                synchronized (assetManager) {
                    iIntValue = 0;
                    for (int i3 = 0; i3 < 3; i3++) {
                        try {
                            if (C10890g.m53123dt()) {
                                iIntValue = ((Integer) MethodUtils.invokeMethod(assetManager, "addAssetPathNative", new Object[]{str}, new Class[]{String.class})).intValue();
                            } else if (C10890g.m53139z()) {
                                iIntValue = ((Integer) MethodUtils.invokeMethod(assetManager, "addAssetPathNative", new Object[]{str, Boolean.valueOf(z)}, new Class[]{String.class, Boolean.TYPE})).intValue();
                            }
                            if (iIntValue != 0) {
                                break loop0;
                            }
                        } finally {
                        }
                    }
                    break loop0;
                }
            } catch (Throwable th2) {
                th = th2;
                i = i2;
            }
        }
        if (iIntValue == 0) {
            ZeusLogger.m55334w(ZeusLogger.TAG_LOAD, "AssetManagerProcessor invoke AssetManager.appendAssetPathSafely() failed, cookie = " + iIntValue + TextNode.PADDING_TEXT + str);
        } else {
            Object field = FieldUtils.readField(assetManager, "mStringBlocks");
            int length = field != null ? Array.getLength(field) : 0;
            int iIntValue2 = ((Integer) MethodUtils.invokeMethod(assetManager, "getStringBlockCount", new Object[0])).intValue();
            Object objNewInstance = Array.newInstance(field.getClass().getComponentType(), iIntValue2);
            for (int i4 = 0; i4 < iIntValue2; i4++) {
                if (i4 < length) {
                    Array.set(objNewInstance, i4, Array.get(field, i4));
                } else {
                    Long l = (Long) MethodUtils.invokeMethod(assetManager, "getNativeStringBlock", new Object[]{Integer.valueOf(i4)}, new Class[]{Integer.TYPE});
                    l.longValue();
                    Array.set(objNewInstance, i4, MethodUtils.invokeConstructor(field.getClass().getComponentType(), new Object[]{l, Boolean.TRUE}, new Class[]{Long.TYPE, Boolean.TYPE}));
                }
            }
            FieldUtils.writeField(assetManager, "mStringBlocks", objNewInstance);
            ZeusLogger.m55328d(ZeusLogger.TAG_LOAD, "AssetManagerProcessor appendAssetPathSafely success, sourceDir = ".concat(String.valueOf(str)));
        }
        if (th != null) {
            if (!C10890g.m53121c()) {
                ZeusLogger.errReport(ZeusLogger.TAG_LOAD, "AssetManagerProcessor appendAssetPathSafely failed, sourceDir = ".concat(String.valueOf(str)), th);
            }
            ZeusLogger.m55335w(ZeusLogger.TAG_LOAD, "AssetManagerProcessor appendAssetPathSafely failed, sourceDir = ".concat(String.valueOf(str)), th);
        }
        return assetManager;
    }

    /* JADX INFO: renamed from: vf */
    private AssetManager m27531vf(AssetManager assetManager, String str) {
        AssetManager assetManager2;
        List<String> listM53207vf = C10899z.m53207vf(assetManager);
        ArrayList<String> arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        for (String str2 : listM53207vf) {
            if (!f28764vf.containsKey(str2) && !this.f28765a.containsKey(str2) && !str2.equals(str)) {
                arrayList.add(str2);
            }
        }
        ZeusLogger.m55330i(ZeusLogger.TAG_LOAD, "AssetManagerProcessor newAssetManager, runtimeAdditionalAssets path = ".concat(String.valueOf(str)));
        try {
            if (assetManager.getClass().getName().equals("android.content.res.BaiduAssetManager")) {
                assetManager2 = (AssetManager) Class.forName("android.content.res.BaiduAssetManager").getConstructor(new Class[0]).newInstance(new Object[0]);
            } else {
                assetManager2 = (AssetManager) AssetManager.class.newInstance();
            }
            ZeusLogger.m55330i(ZeusLogger.TAG_LOAD, "AssetManagerProcessor newAssetManager = ".concat(String.valueOf(assetManager2)));
            synchronized (this.f28765a) {
                try {
                    for (Map.Entry<String, Integer> entry : this.f28765a.entrySet()) {
                        if (!f28764vf.containsKey(entry.getKey())) {
                            sb.append(entry.getKey());
                            m27529a(assetManager2, entry.getKey(), false);
                        }
                    }
                } finally {
                }
            }
            if (!sb.toString().contains(Zeus.getAppApplication().getApplicationInfo().sourceDir)) {
                m27529a(assetManager2, Zeus.getAppApplication().getApplicationInfo().sourceDir, false);
                ZeusLogger.m55334w(ZeusLogger.TAG_LOAD, "AssetManagerProcessor newAssetManager lost host path : " + f28764vf.containsKey(Zeus.getAppApplication().getApplicationInfo().sourceDir));
            }
            sb.append(str);
            m27529a(assetManager2, str, false);
            if (!arrayList.isEmpty()) {
                for (String str3 : arrayList) {
                    sb.append(str3);
                    m27529a(assetManager2, str3, false);
                }
            }
            if (C10890g.m53127i() && !sb.toString().toLowerCase().contains("webview")) {
                try {
                    Resources resources = Zeus.getAppApplication().getResources();
                    String str4 = Zeus.getAppApplication().createPackageContext(resources.getString(resources.getIdentifier("android:string/config_webViewPackageName", "string", "android")), 0).getApplicationInfo().sourceDir;
                    if (!TextUtils.isEmpty(str4)) {
                        m27529a(assetManager2, str4, false);
                    }
                } catch (Exception e) {
                    ZeusLogger.errReport(ZeusLogger.TAG_LOAD, "AssetManagerProcessor newAssetManager appendAsset webview failed.", e);
                }
            }
            assetManager = assetManager2;
        } catch (Exception e2) {
            ZeusLogger.errReport(ZeusLogger.TAG_LOAD, "AssetManagerProcessor newAssetManager failed.", e2);
            m27529a(assetManager, str, false);
        }
        try {
            MethodUtils.invokeMethod(assetManager, "ensureStringBlocks", new Object[0]);
            ZeusLogger.m55330i(ZeusLogger.TAG_LOAD, "AssetManagerProcessor ensureStringBlocks");
        } catch (Exception e3) {
            ZeusLogger.errReport(ZeusLogger.TAG_LOAD, "AssetManagerProcessor ensureStringBlocks failed.", e3);
        }
        return assetManager;
    }
}
