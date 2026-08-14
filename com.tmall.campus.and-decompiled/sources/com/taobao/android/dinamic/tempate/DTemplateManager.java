package com.taobao.android.dinamic.tempate;

import android.app.Application;
import android.content.Context;
import android.content.res.XmlResourceParser;
import android.text.TextUtils;
import android.util.Log;
import android.util.LruCache;
import com.taobao.android.dinamic.DRegisterCenter;
import com.taobao.android.dinamic.Dinamic;
import com.taobao.android.dinamic.DinamicConstant;
import com.taobao.android.dinamic.DinamicDefaultApplication;
import com.taobao.android.dinamic.log.DinamicLog;
import com.taobao.android.dinamic.log.DinamicLogThread;
import com.taobao.android.dinamic.tempate.SerialTaskManager;
import com.taobao.android.dinamic.tempate.manager.LayoutFileManager;
import com.taobao.android.dinamic.tempate.manager.TemplateCache;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class DTemplateManager {
    private static final String SPLITTER = "_";
    private static final String TAG = "DTemplateManager";
    private Context context;
    private LayoutFileManager layoutFileManager;
    private String module;
    private LruCache<String, Integer> resCache = new LruCache<>(100);
    private LruCache<String, Boolean> assetCache = new LruCache<>(100);
    private int interval = 3000;
    private SerialTaskManager taskManager = new SerialTaskManager();
    private String assetPath = "dinamic";
    private CacheStrategy cacheStrategy = CacheStrategy.STRATEGY_DEFAULT;

    public enum CacheStrategy {
        STRATEGY_DEFAULT,
        STRATEGY_ALLOW_VERSION_DEGRADE
    }

    public DTemplateManager(String str) {
        this.module = str;
        Context context = Dinamic.getContext();
        this.context = context;
        if (context == null) {
            Application application = DinamicDefaultApplication.getApplication();
            this.context = application;
            Dinamic.setDinamicContext(application);
        }
        LayoutFileManager layoutFileManager = new LayoutFileManager(this.context, str);
        this.layoutFileManager = layoutFileManager;
        layoutFileManager.setHttpLoader(DRegisterCenter.shareCenter().getHttpLoader());
    }

    public void setTemplateCacheSize(int i) {
        this.layoutFileManager.setTemplateCacheSize(i);
    }

    public static DTemplateManager defaultTemplateManager() {
        return Dinamic.getModuleContainer("default").dTemplateManager;
    }

    public static DTemplateManager templateManagerWithModule(String str) {
        if (TextUtils.isEmpty(str)) {
            return Dinamic.getModuleContainer("default").dTemplateManager;
        }
        return Dinamic.getModuleContainer(str).dTemplateManager;
    }

    public XmlResourceParser getLayoutParser(DinamicTemplate dinamicTemplate) {
        if (this.context != null && dinamicTemplate != null && !TextUtils.isEmpty(dinamicTemplate.name)) {
            try {
                int defaultLayoutId = getDefaultLayoutId(dinamicTemplate.name);
                if (defaultLayoutId > 0) {
                    Log.d(TAG, "Res parser is applied: " + dinamicTemplate.name);
                    return this.context.getResources().getLayout(defaultLayoutId);
                }
            } catch (Exception e) {
                Log.e(TAG, "Get layout parser exception", e);
            }
        }
        return null;
    }

    public byte[] readLocalTemplate(DinamicTemplate dinamicTemplate) throws IOException {
        String templateKey = getTemplateKey(dinamicTemplate);
        if (TextUtils.isEmpty(templateKey)) {
            return null;
        }
        return this.layoutFileManager.readLocalLayoutFileWithoutAccessDB(templateKey);
    }

    public byte[] readAssert(DinamicTemplate dinamicTemplate) {
        return this.layoutFileManager.readLocalLayoutFileFromAsset(this.assetPath, getTemplateKey(dinamicTemplate));
    }

    public void downloadTemplates(List<DinamicTemplate> list, final DinamicTemplateDownloaderCallback dinamicTemplateDownloaderCallback) {
        SerialTaskManager.LayoutFileLoadListener layoutFileLoadListener = new SerialTaskManager.LayoutFileLoadListener() { // from class: com.taobao.android.dinamic.tempate.DTemplateManager.1
            @Override // com.taobao.android.dinamic.tempate.SerialTaskManager.LayoutFileLoadListener
            public void onFinished(DownloadResult downloadResult) {
                DinamicTemplateDownloaderCallback dinamicTemplateDownloaderCallback2 = dinamicTemplateDownloaderCallback;
                if (dinamicTemplateDownloaderCallback2 == null) {
                    if (Dinamic.isDebugable()) {
                        DinamicLog.m78469w(DTemplateManager.TAG, "DinamicTemplateDownloaderCallback is null");
                        return;
                    }
                    return;
                }
                dinamicTemplateDownloaderCallback2.onDownloadFinish(downloadResult);
            }
        };
        SerialTaskManager.DownLoadTask downLoadTask = new SerialTaskManager.DownLoadTask(this.layoutFileManager, this.interval);
        downLoadTask.listener = layoutFileLoadListener;
        downLoadTask.templates = list;
        downLoadTask.module = this.module;
        this.taskManager.execute(downLoadTask);
    }

    public DinamicTemplate fetchExactTemplate(DinamicTemplate dinamicTemplate) {
        if (dinamicTemplate == null) {
            return null;
        }
        long jNanoTime = System.nanoTime();
        if (dinamicTemplate.isPreset()) {
            DinamicTemplate presetTemplate = getPresetTemplate(dinamicTemplate);
            logFetchExactTemplate(dinamicTemplate, presetTemplate, System.nanoTime() - jNanoTime);
            return presetTemplate;
        }
        CacheStrategy cacheStrategy = this.cacheStrategy;
        if (cacheStrategy == CacheStrategy.STRATEGY_DEFAULT) {
            DinamicTemplate dinamicTemplateIsLocalLayoutFileExists = isLocalLayoutFileExists(dinamicTemplate);
            if (dinamicTemplateIsLocalLayoutFileExists != null) {
                logFetchExactTemplate(dinamicTemplate, dinamicTemplateIsLocalLayoutFileExists, System.nanoTime() - jNanoTime);
                return dinamicTemplateIsLocalLayoutFileExists;
            }
        } else if (cacheStrategy == CacheStrategy.STRATEGY_ALLOW_VERSION_DEGRADE) {
            DinamicTemplate dinamicTemplateIsLocalLayoutFileExists2 = isLocalLayoutFileExists(dinamicTemplate);
            if (dinamicTemplateIsLocalLayoutFileExists2 != null) {
                logFetchExactTemplate(dinamicTemplate, dinamicTemplateIsLocalLayoutFileExists2, System.nanoTime() - jNanoTime);
                return dinamicTemplateIsLocalLayoutFileExists2;
            }
            DinamicTemplate dinamicTemplateFetchDegradeFile = fetchDegradeFile(dinamicTemplate);
            if (dinamicTemplateFetchDegradeFile != null) {
                logFetchExactTemplate(dinamicTemplate, dinamicTemplateFetchDegradeFile, System.nanoTime() - jNanoTime);
                return dinamicTemplateFetchDegradeFile;
            }
        }
        DinamicTemplate presetTemplate2 = getPresetTemplate(dinamicTemplate);
        logFetchExactTemplate(dinamicTemplate, presetTemplate2, System.nanoTime() - jNanoTime);
        return presetTemplate2;
    }

    public DinamicTemplate isLocalLayoutFileExists(DinamicTemplate dinamicTemplate) {
        if (!this.layoutFileManager.isLocalLayoutFileExists(getTemplateKey(dinamicTemplate))) {
            return null;
        }
        DinamicTemplate dinamicTemplate2 = new DinamicTemplate();
        dinamicTemplate2.templateUrl = dinamicTemplate.templateUrl;
        dinamicTemplate2.name = dinamicTemplate.name;
        dinamicTemplate2.version = dinamicTemplate.version;
        return dinamicTemplate2;
    }

    public DinamicTemplate fetchDegradeFile(DinamicTemplate dinamicTemplate) {
        return this.layoutFileManager.fetchDegradeFile(dinamicTemplate);
    }

    public DinamicTemplate getPresetTemplate(DinamicTemplate dinamicTemplate) {
        if (getDefaultLayoutId(dinamicTemplate.name) > 0) {
            DinamicTemplate dinamicTemplate2 = new DinamicTemplate();
            dinamicTemplate2.name = dinamicTemplate.name;
            dinamicTemplate2.version = "";
            return dinamicTemplate2;
        }
        if (!isAssetExists(dinamicTemplate.name)) {
            return null;
        }
        DinamicTemplate dinamicTemplate3 = new DinamicTemplate();
        dinamicTemplate3.name = dinamicTemplate.name;
        dinamicTemplate3.version = "";
        return dinamicTemplate3;
    }

    private int getDefaultLayoutId(String str) {
        if (this.context == null || TextUtils.isEmpty(str)) {
            return -1;
        }
        Integer numValueOf = this.resCache.get(str);
        if (numValueOf == null) {
            try {
                numValueOf = Integer.valueOf(this.context.getResources().getIdentifier(str, DinamicConstant.DEFAULT_TEMPLATE_TYPE, this.context.getPackageName()));
                this.resCache.put(str, numValueOf);
            } catch (Exception e) {
                Log.e(TAG, "Get layout parser exception", e);
            }
        }
        if (numValueOf == null || numValueOf.intValue() == 0) {
            return -1;
        }
        return numValueOf.intValue();
    }

    private boolean isAssetExists(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Boolean bool = this.assetCache.get(str);
        if (bool != null) {
            return bool.booleanValue();
        }
        String str2 = str + ".xml";
        try {
            InputStream inputStreamOpen = Dinamic.getContext().getAssets().open(this.assetPath + "/" + str2);
            this.assetCache.put(str, Boolean.valueOf(inputStreamOpen != null));
            return inputStreamOpen != null;
        } catch (IOException unused) {
            this.assetCache.put(str, Boolean.FALSE);
            return false;
        }
    }

    public void setPreSetTemplateAssetPath(String str) {
        this.assetPath = str;
    }

    public void setCacheStrategy(CacheStrategy cacheStrategy) {
        this.cacheStrategy = cacheStrategy;
    }

    public void registerHttpLoader(TemplateCache.HttpLoader httpLoader) {
        this.layoutFileManager.setHttpLoader(httpLoader);
    }

    public String getTemplateKey(DinamicTemplate dinamicTemplate) {
        if (dinamicTemplate == null) {
            return null;
        }
        if (dinamicTemplate.isPreset()) {
            return dinamicTemplate.name;
        }
        return dinamicTemplate.name + "_" + dinamicTemplate.version;
    }

    public String getTemplateKey(String str, String str2) {
        return str + "_" + str2;
    }

    public String getTemplateCategory(DinamicTemplate dinamicTemplate, int i) {
        return dinamicTemplate.name + "_" + dinamicTemplate.version + "_" + i;
    }

    public String getTemplateCategory(String str, String str2, int i) {
        return str + "_" + str2 + "_" + i;
    }

    public LayoutFileManager getLayoutFileManager() {
        return this.layoutFileManager;
    }

    private void logFetchExactTemplate(final DinamicTemplate dinamicTemplate, final DinamicTemplate dinamicTemplate2, final long j) {
        if (DRegisterCenter.shareCenter().getPerformMonitor() == null || !DinamicLogThread.checkInit()) {
            return;
        }
        DinamicLogThread.threadHandler.postTask(new Runnable() { // from class: com.taobao.android.dinamic.tempate.DTemplateManager.2
            @Override // java.lang.Runnable
            public void run() {
                if (Dinamic.isDebugable()) {
                    DinamicLog.m78462d(Dinamic.TAG, "fetch exact template=origin template=" + dinamicTemplate + "exact template=" + dinamicTemplate2 + "consuming=" + (j / 1000000.0d));
                }
                DRegisterCenter.shareCenter().getPerformMonitor().trackFetchExactTemplate(DTemplateManager.this.module, DTemplateManager.this.cacheStrategy, dinamicTemplate, dinamicTemplate2, j / 1000000.0d);
            }
        });
    }

    public void setDownloaderCallbackInterval(int i) {
        this.interval = i;
    }
}
