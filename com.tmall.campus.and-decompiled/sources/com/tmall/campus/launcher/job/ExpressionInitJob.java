package com.tmall.campus.launcher.job;

import android.util.Log;
import com.alibaba.fastjson.JSON;
import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;
import com.taobao.android.sopatch.common.Constants;
import com.tmall.campus.apicenter.APIResponse;
import com.tmall.campus.launcher.api.InitJobRepository;
import com.tmall.campus.launcher.lifecycle.ExpressionLifeCycleCallback;
import com.tmall.campus.p1499ui.expression.ExpressionManager;
import com.tmall.campus.p1499ui.expression.bean.Expression;
import com.tmall.campus.p1499ui.expression.bean.ExpressionManifest;
import com.tmall.campus.p1499ui.expression.bean.ExpressionPackage;
import com.tmall.campus.p1499ui.expression.bean.ManifestData;
import com.tmall.campus.p1499ui.expression.bean.RecentlyList;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.AppLifecycle;
import com.tmall.campus.utils.FileUtils;
import com.tmall.campus.utils.IOUtils;
import com.tmall.campus.utils.MD5Utils;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import com.tmall.ighw.wireless.task.annotations.Task;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p1590io.CloseableKt;
import kotlin.p1590io.FilesKt__FileReadWriteKt;
import kotlin.p1590io.TextStreamsKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p1609qm.p1610qm.p1611qm.C25842a;

/* JADX INFO: compiled from: ExpressionInitJob.kt */
/* JADX INFO: loaded from: classes7.dex */
@Task(keyJob = false, name = "expression", priority = 5, procNamePattern = "[a-zA-Z.]+")
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\b\u001a\u00020\tH\u0002J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0006H\u0002J\b\u0010\r\u001a\u00020\u000bH\u0002J\b\u0010\u000e\u001a\u00020\tH\u0002J\b\u0010\u000f\u001a\u00020\u000bH\u0002J\b\u0010\u0010\u001a\u00020\u000bH\u0002J\b\u0010\u0011\u001a\u00020\u000bH\u0016J\b\u0010\u0012\u001a\u00020\u000bH\u0002J\b\u0010\u0013\u001a\u00020\u000bH\u0002J\u001c\u0010\u0014\u001a\u00020\t2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0019\u001a\u00020\tH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, m86443d2 = {"Lcom/tmall/campus/launcher/job/ExpressionInitJob;", "Ljava/lang/Runnable;", "()V", "expressionDir", "Ljava/io/File;", "localManifestData", "Lcom/tmall/campus/ui/expression/bean/ManifestData;", "remoteManifestData", "checkAppVersion", "", "checkPackage", "", "manifestData", "checkPresetManifest", "checkUpdate", "onUpdateSuc", "parseLocalManifest", "run", "unZipLocal", C25842a.f78984d, "updateAndUnZipOne", "local", "Lcom/tmall/campus/ui/expression/bean/ExpressionManifest;", Constants.Mode.REMOTE, "updateLocalManifest", "updateRemote", "campus_launcher_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nExpressionInitJob.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExpressionInitJob.kt\ncom/tmall/campus/launcher/job/ExpressionInitJob\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,239:1\n1855#2,2:240\n1855#2,2:242\n1855#2,2:244\n1855#2,2:248\n1855#2:250\n766#2:251\n857#2,2:252\n1856#2:254\n13309#3,2:246\n*S KotlinDebug\n*F\n+ 1 ExpressionInitJob.kt\ncom/tmall/campus/launcher/job/ExpressionInitJob\n*L\n54#1:240,2\n84#1:242,2\n112#1:244,2\n146#1:248,2\n190#1:250\n192#1:251\n192#1:252,2\n190#1:254\n134#1:246,2\n*E\n"})
public final class ExpressionInitJob implements Runnable {

    @NotNull
    public final File expressionDir = new File(ExpressionManager.INSTANCE.getExpressionPath());

    @Nullable
    public ManifestData localManifestData;

    @Nullable
    public ManifestData remoteManifestData;

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (!this.expressionDir.exists()) {
                this.expressionDir.mkdirs();
            }
            parseLocalManifest();
            checkAppVersion();
            unZipLocal();
            boolean zCheckUpdate = checkUpdate();
            if (zCheckUpdate) {
                update();
            }
            checkPackage(updateLocalManifest(zCheckUpdate));
            AppLifecycle.INSTANCE.registerAppLifecycleCallback(ExpressionLifeCycleCallback.INSTANCE);
        } catch (Exception e) {
            Log.i("ExpressionInitJob", "run: " + e.getMessage());
            e.printStackTrace();
            ExpressionManager.INSTANCE.setCanUse(false);
        }
    }

    public final void checkPackage(ManifestData manifestData) {
        ArrayList<ExpressionManifest> stickers;
        ArrayList arrayList = new ArrayList();
        if (manifestData != null && (stickers = manifestData.getStickers()) != null) {
            for (ExpressionManifest expressionManifest : stickers) {
                String code = expressionManifest != null ? expressionManifest.getCode() : null;
                if (code != null && !StringsKt__StringsJVMKt.isBlank(code)) {
                    File file = new File(ExpressionManager.INSTANCE.getExpressionPath() + DXTemplateNamePathUtil.DIR + code);
                    if (file.exists() && file.isDirectory()) {
                        File file2 = new File(file, "manifest.json");
                        if (file2.exists()) {
                            ExpressionPackage expressionPackage = (ExpressionPackage) JSON.parseObject(FilesKt__FileReadWriteKt.readText$default(file2, null, 1, null), ExpressionPackage.class);
                            String icon = expressionPackage.getIcon();
                            if (icon == null) {
                                icon = "icon.png";
                            }
                            if (new File(file, icon).exists()) {
                                arrayList.add(expressionPackage);
                            }
                        }
                    }
                }
            }
        }
        if (arrayList.size() > 0) {
            ExpressionManager expressionManager = ExpressionManager.INSTANCE;
            expressionManager.setCanUse(true);
            expressionManager.setPackageList(arrayList);
            onUpdateSuc();
            return;
        }
        ExpressionManager.INSTANCE.setCanUse(false);
    }

    public final ManifestData updateLocalManifest(boolean updateRemote) {
        ManifestData manifestData;
        ArrayList<ExpressionManifest> stickers;
        ExpressionManifest expressionManifest;
        ArrayList<ExpressionManifest> stickers2;
        ArrayList<ExpressionManifest> stickers3;
        Object next;
        String md5;
        ArrayList<ExpressionManifest> stickers4;
        if (updateRemote) {
            manifestData = new ManifestData(AppInfo.INSTANCE.getAppVersionName(), new ArrayList());
            ManifestData manifestData2 = this.remoteManifestData;
            if (manifestData2 != null && (stickers = manifestData2.getStickers()) != null) {
                for (ExpressionManifest expressionManifest2 : stickers) {
                    if (expressionManifest2 != null && Intrinsics.areEqual(expressionManifest2.getUpdateAndUnZipSuc(), Boolean.TRUE)) {
                        String code = expressionManifest2.getCode();
                        if (code != null && !StringsKt__StringsJVMKt.isBlank(code) && (md5 = expressionManifest2.getMd5()) != null && !StringsKt__StringsJVMKt.isBlank(md5) && (stickers4 = manifestData.getStickers()) != null) {
                            stickers4.add(expressionManifest2);
                        }
                    } else {
                        ManifestData manifestData3 = this.localManifestData;
                        if (manifestData3 == null || (stickers3 = manifestData3.getStickers()) == null) {
                            expressionManifest = null;
                        } else {
                            Iterator<T> it = stickers3.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                                ExpressionManifest expressionManifest3 = (ExpressionManifest) next;
                                if (Intrinsics.areEqual(expressionManifest2 != null ? expressionManifest2.getCode() : null, expressionManifest3 != null ? expressionManifest3.getCode() : null)) {
                                    String code2 = expressionManifest3 != null ? expressionManifest3.getCode() : null;
                                    if (code2 != null && !StringsKt__StringsJVMKt.isBlank(code2)) {
                                        String md52 = expressionManifest3 != null ? expressionManifest3.getMd5() : null;
                                        if (md52 != null && !StringsKt__StringsJVMKt.isBlank(md52)) {
                                            break;
                                        }
                                    }
                                }
                            }
                            expressionManifest = (ExpressionManifest) next;
                        }
                        if (expressionManifest != null && (stickers2 = manifestData.getStickers()) != null) {
                            stickers2.add(expressionManifest);
                        }
                    }
                }
            }
        } else {
            manifestData = this.localManifestData;
            if (manifestData != null) {
                manifestData.setAppVersion(AppInfo.INSTANCE.getAppVersionName());
            } else {
                manifestData = null;
            }
        }
        if (manifestData != null) {
            File file = new File(this.expressionDir, "manifest.json");
            String jSONString = JSON.toJSONString(manifestData);
            Intrinsics.checkNotNullExpressionValue(jSONString, "toJSONString(...)");
            FilesKt__FileReadWriteKt.writeText$default(file, jSONString, null, 2, null);
        }
        return manifestData;
    }

    public final void unZipLocal() {
        ArrayList<ExpressionManifest> stickers;
        ManifestData manifestData = this.localManifestData;
        if (manifestData == null || (stickers = manifestData.getStickers()) == null) {
            return;
        }
        for (ExpressionManifest expressionManifest : stickers) {
            String code = expressionManifest != null ? expressionManifest.getCode() : null;
            if (code != null && !StringsKt__StringsJVMKt.isBlank(code)) {
                try {
                    if (new File(this.expressionDir, code).exists()) {
                        continue;
                    } else {
                        InputStream inputStreamOpen = AppInfo.getAppContext().getAssets().open(expressionManifest.getCode() + ".zip");
                        try {
                            IOUtils iOUtils = IOUtils.INSTANCE;
                            Intrinsics.checkNotNull(inputStreamOpen);
                            String path = this.expressionDir.getPath();
                            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                            iOUtils.unZip(inputStreamOpen, path);
                            CloseableKt.closeFinally(inputStreamOpen, null);
                            expressionManifest.setUpdateAndUnZipSuc(Boolean.TRUE);
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                CloseableKt.closeFinally(inputStreamOpen, th);
                                throw th2;
                            }
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public final boolean checkAppVersion() {
        ManifestData manifestData = this.localManifestData;
        String appVersion = manifestData != null ? manifestData.getAppVersion() : null;
        AppInfo appInfo = AppInfo.INSTANCE;
        if (Intrinsics.areEqual(appVersion, appInfo.getAppVersionName())) {
            return false;
        }
        ManifestData manifestData2 = this.localManifestData;
        if (manifestData2 != null) {
            manifestData2.setAppVersion(appInfo.getAppVersionName());
        }
        try {
            File[] fileArrListFiles = this.expressionDir.listFiles();
            if (fileArrListFiles == null) {
                return true;
            }
            for (File file : fileArrListFiles) {
                file.delete();
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }

    public final void update() {
        ArrayList<ExpressionManifest> stickers;
        ExpressionManifest expressionManifest;
        ArrayList<ExpressionManifest> stickers2;
        Object next;
        ManifestData manifestData = this.remoteManifestData;
        if (manifestData == null || (stickers = manifestData.getStickers()) == null) {
            return;
        }
        for (ExpressionManifest expressionManifest2 : stickers) {
            String code = expressionManifest2 != null ? expressionManifest2.getCode() : null;
            if (code != null && !StringsKt__StringsJVMKt.isBlank(code)) {
                String md5 = expressionManifest2 != null ? expressionManifest2.getMd5() : null;
                if (md5 != null && !StringsKt__StringsJVMKt.isBlank(md5)) {
                    String url = expressionManifest2 != null ? expressionManifest2.getUrl() : null;
                    if (url != null && !StringsKt__StringsJVMKt.isBlank(url)) {
                        ManifestData manifestData2 = this.localManifestData;
                        if (manifestData2 == null || (stickers2 = manifestData2.getStickers()) == null) {
                            expressionManifest = null;
                        } else {
                            Iterator<T> it = stickers2.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                                ExpressionManifest expressionManifest3 = (ExpressionManifest) next;
                                if (Intrinsics.areEqual(expressionManifest2 != null ? expressionManifest2.getCode() : null, expressionManifest3 != null ? expressionManifest3.getCode() : null)) {
                                    break;
                                }
                            }
                            expressionManifest = (ExpressionManifest) next;
                        }
                        if (expressionManifest != null) {
                            if (Intrinsics.areEqual(expressionManifest.getMd5(), expressionManifest2 != null ? expressionManifest2.getMd5() : null)) {
                                if (expressionManifest2 != null) {
                                    expressionManifest2.setUpdateAndUnZipSuc(Boolean.TRUE);
                                }
                            }
                        }
                        boolean zUpdateAndUnZipOne = updateAndUnZipOne(expressionManifest, expressionManifest2);
                        if (expressionManifest2 != null) {
                            expressionManifest2.setUpdateAndUnZipSuc(Boolean.valueOf(zUpdateAndUnZipOne));
                        }
                    }
                }
            }
        }
    }

    public final boolean updateAndUnZipOne(ExpressionManifest local, ExpressionManifest remote) {
        String url;
        String md5;
        File fileDownloadUseTemp;
        if (remote == null || (url = remote.getUrl()) == null || (md5 = remote.getMd5()) == null) {
            return false;
        }
        try {
            fileDownloadUseTemp = FileUtils.INSTANCE.downloadUseTemp(url, new File(this.expressionDir, remote.getCode() + ".zip"));
        } catch (Exception unused) {
        }
        if (fileDownloadUseTemp == null || !fileDownloadUseTemp.exists()) {
            return false;
        }
        if (StringsKt__StringsJVMKt.equals(md5, MD5Utils.INSTANCE.getFileMd5(fileDownloadUseTemp), true)) {
            IOUtils iOUtils = IOUtils.INSTANCE;
            FileInputStream fileInputStream = new FileInputStream(fileDownloadUseTemp);
            String path = this.expressionDir.getPath();
            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
            if (iOUtils.unZip(fileInputStream, path)) {
                fileDownloadUseTemp.delete();
                return true;
            }
            fileDownloadUseTemp.delete();
            return false;
        }
        fileDownloadUseTemp.delete();
        return false;
    }

    public final void onUpdateSuc() {
        for (ExpressionPackage expressionPackage : ExpressionManager.INSTANCE.getPackageList()) {
            RecentlyList<Expression> recentlyListFromKV = ExpressionManager.INSTANCE.getRecentlyListFromKV(expressionPackage.getCode());
            List list = CollectionsKt___CollectionsKt.toList(recentlyListFromKV.getList());
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                Expression expression = (Expression) obj;
                List<Expression> expressionList = expressionPackage.getExpressionList();
                if (expressionList != null && expressionList.contains(expression)) {
                    arrayList.add(obj);
                }
            }
            recentlyListFromKV.getList().clear();
            recentlyListFromKV.getList().addAll(arrayList);
            KVPreferences.INSTANCE.put("recent_list_" + expressionPackage.getCode(), JSON.toJSONString(recentlyListFromKV));
        }
    }

    public final void parseLocalManifest() {
        try {
            File file = new File(this.expressionDir, "manifest.json");
            if (file.exists()) {
                this.localManifestData = (ManifestData) JSON.parseObject(FilesKt__FileReadWriteKt.readText$default(file, null, 1, null), ManifestData.class);
            } else {
                checkPresetManifest();
            }
        } catch (Exception e) {
            checkPresetManifest();
            e.printStackTrace();
        }
    }

    public final void checkPresetManifest() {
        try {
            InputStream inputStreamOpen = AppInfo.getAppContext().getAssets().open("manifest.json");
            try {
                Intrinsics.checkNotNull(inputStreamOpen);
                Reader inputStreamReader = new InputStreamReader(inputStreamOpen, Charsets.UTF_8);
                ManifestData manifestData = (ManifestData) JSON.parseObject(TextStreamsKt.readText(inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192)), ManifestData.class);
                this.localManifestData = manifestData;
                if (manifestData != null) {
                    manifestData.setAppVersion(AppInfo.INSTANCE.getAppVersionName());
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(inputStreamOpen, null);
            } finally {
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final boolean checkUpdate() {
        try {
            APIResponse<ManifestData> manifest = InitJobRepository.INSTANCE.getManifest();
            if (manifest != null && manifest.isSuccessful()) {
                this.remoteManifestData = manifest.body();
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }
}
