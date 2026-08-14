package com.taobao.android.weex_framework.widget;

import android.graphics.Typeface;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.android.weex.WeexAdapterFactory;
import com.taobao.android.weex_framework.MUSEnvironment;
import com.taobao.android.weex_framework.adapter.IMUSFontAdapter;
import com.taobao.android.weex_framework.adapter.IMUSHttpAdapter;
import com.taobao.android.weex_framework.common.MUSRequest;
import com.taobao.android.weex_framework.common.MUSResponse;
import com.taobao.android.weex_framework.util.MUSFileUtil;
import com.taobao.android.weex_framework.util.MUSLog;
import com.taobao.android.weex_framework.util.RunnableEx;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public class FontManager {
    private static final String FONT_CACHE_DIR_NAME = "font-family";

    /* JADX INFO: renamed from: H */
    private static final Handler f71286H = new Handler(Looper.getMainLooper());
    private Map<String, Set<WeakReference<OnFontLoadListener>>> fontReceivers;
    private Map<String, FontDO> map;

    public interface OnFontLoadListener {
        void onLoadSuccess(FontDO fontDO);
    }

    public static class Holder {
        private static final FontManager INS = new FontManager();

        private Holder() {
        }
    }

    private FontManager() {
        this.fontReceivers = new HashMap();
        this.map = new HashMap();
    }

    public static FontManager getInstance() {
        return Holder.INS;
    }

    @Nullable
    public synchronized FontDO getFont(String str) {
        return this.map.get(str);
    }

    public synchronized void putFont(@NonNull FontDO fontDO) {
        this.map.put(fontDO.getFontFamilyName(), fontDO);
    }

    public synchronized void loadTypeface(FontDO fontDO, boolean z) {
        try {
            IMUSFontAdapter musFontAdapter = WeexAdapterFactory.getMusFontAdapter();
            boolean z2 = (fontDO == null || musFontAdapter == null || !musFontAdapter.interceptTypeface(fontDO.getFontFamilyName())) ? false : true;
            if (fontDO == null || fontDO.getTypeface() != null || (fontDO.getState() != 3 && fontDO.getState() != 0 && !z2)) {
                if (z) {
                    notifyFontAvailable(fontDO);
                }
                return;
            }
            fontDO.setState(1);
            if (z2) {
                Typeface typeface = musFontAdapter.readTypeface(fontDO.getFontFamilyName());
                if (typeface != null) {
                    fontDO.setTypeface(typeface);
                    fontDO.setState(2);
                    if (z) {
                        notifyFontAvailable(fontDO);
                    }
                }
            } else if (fontDO.getType() == 3) {
                loadFromAsset(fontDO, Uri.parse(fontDO.getUrl()).getPath().substring(1));
            } else if (fontDO.getType() == 1) {
                String url = fontDO.getUrl();
                String fontFamilyName = fontDO.getFontFamilyName();
                String strFixUrlToPath = MUSFileUtil.fixUrlToPath(url);
                File file = new File(getFontCacheDir());
                if (!file.exists()) {
                    file.mkdirs();
                }
                String str = file.getAbsolutePath() + File.separator + strFixUrlToPath;
                if (!loadLocalFontFile(str, fontFamilyName, false)) {
                    downloadFontByNetwork(url, str, fontFamilyName);
                }
            } else if ((fontDO.getType() == 2 || fontDO.getType() == 5) && !loadLocalFontFile(fontDO.getUrl(), fontDO.getFontFamilyName(), false)) {
                fontDO.setState(3);
            }
        } finally {
        }
    }

    private static void loadFromAsset(FontDO fontDO, String str) {
        try {
            Typeface typefaceCreateFromAsset = Typeface.createFromAsset(MUSEnvironment.getApplication().getAssets(), str);
            if (typefaceCreateFromAsset != null) {
                if (MUSLog.isOpen()) {
                    MUSLog.m78520d("[FontManager] font " + fontDO.getFontFamilyName() + " load asset file success");
                }
                fontDO.setState(2);
                fontDO.setTypeface(typefaceCreateFromAsset);
                return;
            }
            MUSLog.m78524e("[FontManager] Font " + fontDO.getFontFamilyName() + " asset file not found " + fontDO.getUrl());
        } catch (Exception e) {
            MUSLog.m78528e(e);
        }
    }

    private static String getFontCacheDir() {
        return MUSEnvironment.getApplication().getCacheDir() + "/font-family";
    }

    private void downloadFontByNetwork(final String str, final String str2, final String str3) {
        IMUSHttpAdapter httpAdapter = WeexAdapterFactory.getHttpAdapter();
        if (httpAdapter == null) {
            MUSLog.m78524e("downloadFontByNetwork() IMUSHttpAdapter == null");
            return;
        }
        MUSRequest mUSRequest = new MUSRequest();
        mUSRequest.url = str;
        mUSRequest.method = "GET";
        httpAdapter.sendRequest(mUSRequest, new IMUSHttpAdapter.HttpRequestListener() { // from class: com.taobao.android.weex_framework.widget.FontManager.1
            @Override // com.taobao.android.weex_framework.adapter.IMUSHttpAdapter.HttpRequestListener
            public void onHeadersReceived(int i, Map<String, List<String>> map) {
            }

            @Override // com.taobao.android.weex_framework.adapter.IMUSHttpAdapter.HttpRequestListener
            public void onHttpResponseProgress(int i) {
            }

            @Override // com.taobao.android.weex_framework.adapter.IMUSHttpAdapter.HttpRequestListener
            public void onHttpUploadProgress(int i) {
            }

            @Override // com.taobao.android.weex_framework.adapter.IMUSHttpAdapter.HttpRequestListener
            public void onHttpStart() {
                if (MUSLog.isOpen()) {
                    MUSLog.m78530i("downloadFontByNetwork begin url:" + str);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:25:0x005c A[Catch: all -> 0x0013, TryCatch #1 {, blocks: (B:4:0x0003, B:7:0x000c, B:16:0x0033, B:18:0x0037, B:20:0x0043, B:28:0x0070, B:21:0x004f, B:23:0x0055, B:25:0x005c, B:27:0x006c, B:11:0x0015), top: B:34:0x0003, inners: #0 }] */
            /* JADX WARN: Removed duplicated region for block: B:27:0x006c A[Catch: all -> 0x0013, TryCatch #1 {, blocks: (B:4:0x0003, B:7:0x000c, B:16:0x0033, B:18:0x0037, B:20:0x0043, B:28:0x0070, B:21:0x004f, B:23:0x0055, B:25:0x005c, B:27:0x006c, B:11:0x0015), top: B:34:0x0003, inners: #0 }] */
            @Override // com.taobao.android.weex_framework.adapter.IMUSHttpAdapter.HttpRequestListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void onHttpFinish(MUSResponse mUSResponse) {
                FontDO fontDO;
                byte[] bArr;
                synchronized (FontManager.this) {
                    int i = 0;
                    if (!TextUtils.isEmpty(mUSResponse.statusCode)) {
                        try {
                            i = Integer.parseInt(mUSResponse.statusCode);
                        } catch (NumberFormatException unused) {
                            MUSLog.m78524e("IWXHttpAdapter onHttpFinish statusCode:" + mUSResponse.statusCode);
                        }
                        if (i >= 200 || i > 299 || (bArr = mUSResponse.originalData) == null) {
                            fontDO = (FontDO) FontManager.this.map.get(str3);
                            if (fontDO != null) {
                                fontDO.setState(3);
                            }
                        } else {
                            boolean zSaveFile = MUSFileUtil.saveFile(str2, bArr, MUSEnvironment.getApplication());
                            if (zSaveFile) {
                                zSaveFile = FontManager.this.loadLocalFontFile(str2, str3, true);
                            } else if (MUSLog.isOpen()) {
                                MUSLog.m78533w("downloadFontByNetwork() onHttpFinish success, but save file failed.");
                            }
                            if (!zSaveFile) {
                            }
                        }
                    } else if (i >= 200) {
                        fontDO = (FontDO) FontManager.this.map.get(str3);
                        if (fontDO != null) {
                        }
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean loadLocalFontFile(String str, String str2, boolean z) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                if (!new File(str).exists()) {
                    return false;
                }
                Typeface typefaceCreateFromFile = Typeface.createFromFile(str);
                if (typefaceCreateFromFile != null) {
                    FontDO fontDO = this.map.get(str2);
                    if (fontDO != null) {
                        fontDO.setState(2);
                        fontDO.setTypeface(typefaceCreateFromFile);
                        fontDO.setFilePath(str);
                        if (MUSLog.isOpen()) {
                            MUSLog.m78530i("[FontManager] font " + str2 + "load local font file success");
                        }
                        notifyFontAvailable(fontDO);
                        return true;
                    }
                } else {
                    MUSLog.m78524e("[FontManager] load local font file failed, can't create font.");
                }
            } catch (Exception e) {
                MUSLog.m78528e(e);
            }
        }
        return false;
    }

    private void notifyFontAvailable(final FontDO fontDO) {
        f71286H.post(new RunnableEx() { // from class: com.taobao.android.weex_framework.widget.FontManager.2
            @Override // com.taobao.android.weex_framework.util.RunnableEx
            public void safeRun() {
                Set set = (Set) FontManager.this.fontReceivers.get(fontDO.getFontFamilyName());
                if (set == null) {
                    return;
                }
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    OnFontLoadListener onFontLoadListener = (OnFontLoadListener) ((WeakReference) it.next()).get();
                    if (onFontLoadListener == null) {
                        it.remove();
                    } else {
                        onFontLoadListener.onLoadSuccess(fontDO);
                    }
                }
            }
        });
    }

    @MainThread
    public void registerReceiver(final String str, final OnFontLoadListener onFontLoadListener) {
        RunnableEx runnableEx = new RunnableEx() { // from class: com.taobao.android.weex_framework.widget.FontManager.3
            @Override // com.taobao.android.weex_framework.util.RunnableEx
            public void safeRun() throws Exception {
                Set hashSet = (Set) FontManager.this.fontReceivers.get(str);
                if (hashSet == null) {
                    hashSet = new HashSet();
                    FontManager.this.fontReceivers.put(str, hashSet);
                }
                hashSet.add(new WeakReference(onFontLoadListener));
            }
        };
        if (Looper.getMainLooper() == Looper.myLooper()) {
            runnableEx.run();
        } else {
            f71286H.post(runnableEx);
        }
    }

    @MainThread
    public void unregisterReceiver(final String str, final OnFontLoadListener onFontLoadListener) {
        RunnableEx runnableEx = new RunnableEx() { // from class: com.taobao.android.weex_framework.widget.FontManager.4
            @Override // com.taobao.android.weex_framework.util.RunnableEx
            public void safeRun() throws Exception {
                Set set = (Set) FontManager.this.fontReceivers.get(str);
                if (set == null) {
                    return;
                }
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    OnFontLoadListener onFontLoadListener2 = (OnFontLoadListener) ((WeakReference) it.next()).get();
                    if (onFontLoadListener2 == null || onFontLoadListener2 == onFontLoadListener) {
                        it.remove();
                    }
                }
            }
        };
        if (Looper.getMainLooper() == Looper.myLooper()) {
            runnableEx.run();
        } else {
            f71286H.post(runnableEx);
        }
    }
}
