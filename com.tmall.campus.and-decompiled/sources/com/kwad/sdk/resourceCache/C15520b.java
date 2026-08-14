package com.kwad.sdk.resourceCache;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import com.kwad.sdk.core.download.C15003a;
import com.kwad.sdk.core.network.AbstractC15096l;
import com.kwad.sdk.core.network.AbstractC15099o;
import com.kwad.sdk.core.network.InterfaceC15086f;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.BaseResultData;
import com.kwad.sdk.resourceCache.model.WarmUpResponse;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15559an;
import com.kwad.sdk.utils.C15562aq;
import com.kwad.sdk.utils.C15614cg;
import com.kwad.sdk.utils.C15621i;
import com.kwad.sdk.utils.C15633u;
import com.kwad.sdk.wrapper.C15668m;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.resourceCache.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C15520b {

    /* JADX INFO: renamed from: GL */
    private static volatile SharedPreferences f59704GL;
    private static int bnF;
    private static int bnG;
    private static int bnH;
    public static WarmUpResponse.WarmupVideos warmupVideos = new WarmUpResponse.WarmupVideos();
    public static WarmUpResponse.WarmupImages warmupImages = new WarmUpResponse.WarmupImages();
    public static WarmUpResponse.WarmupZips warmupZips = new WarmUpResponse.WarmupZips();
    private static final Object mLock = new Object();
    private static ConcurrentHashMap<String, WarmUpResponse.ResourceItem> bnE = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: com.kwad.sdk.resourceCache.b$a */
    public interface a {
    }

    /* JADX INFO: renamed from: fT */
    public static /* synthetic */ int m70634fT(int i) {
        int i2 = bnH - i;
        bnH = i2;
        return i2;
    }

    /* JADX INFO: renamed from: cI */
    public static void m70630cI(Context context) {
        C14994c.m68247d("WarmUpManager", "requestWarmUp call");
        f59704GL = context.getSharedPreferences("ksadsdk_warmup_resource", 0);
        initData();
        new AbstractC15096l<C15519a, WarmUpResponse>() { // from class: com.kwad.sdk.resourceCache.b.1
            @Override // com.kwad.sdk.core.network.AbstractC15071a
            @NonNull
            public final /* synthetic */ InterfaceC15086f createRequest() {
                return m70637TX();
            }

            @Override // com.kwad.sdk.core.network.AbstractC15096l
            @NonNull
            public final /* synthetic */ BaseResultData parseData(String str) {
                return m70638hB(str);
            }

            @NonNull
            /* JADX INFO: renamed from: hB */
            private static WarmUpResponse m70638hB(String str) {
                JSONObject jSONObject = new JSONObject(str);
                WarmUpResponse warmUpResponse = new WarmUpResponse();
                warmUpResponse.parseJson(jSONObject);
                return warmUpResponse;
            }

            @NonNull
            /* JADX INFO: renamed from: TX */
            private static C15519a m70637TX() {
                return new C15519a();
            }
        }.request(new AbstractC15099o<C15519a, WarmUpResponse>() { // from class: com.kwad.sdk.resourceCache.b.2
            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            public final /* synthetic */ void onError(@NonNull InterfaceC15086f interfaceC15086f, int i, String str) {
                m70641hC(str);
            }

            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            public final /* synthetic */ void onSuccess(@NonNull InterfaceC15086f interfaceC15086f, @NonNull BaseResultData baseResultData) {
                m70639a((WarmUpResponse) baseResultData);
            }

            /* JADX INFO: renamed from: hC */
            private static void m70641hC(String str) {
                C14994c.m68247d("WarmUpManager", "onError: " + str);
            }

            /* JADX INFO: renamed from: a */
            private void m70639a(@NonNull final WarmUpResponse warmUpResponse) {
                try {
                    if (warmUpResponse.cleanResourceWarmup) {
                        C15520b.f59704GL.edit().clear().apply();
                        C15520b.bnE.clear();
                        C15520b.m70614N(new File(C15668m.m71585Yb().getExternalCacheDir() + "/com.ksad.warmup/"));
                        C15520b.m70614N(new File(C15668m.m71585Yb().getFilesDir(), "/kds_native/font/"));
                        return;
                    }
                    int unused = C15520b.bnF = warmUpResponse.minWarmupDiskSize;
                    int unused2 = C15520b.bnG = ((int) (C15520b.m70636m(new File(C15668m.m71585Yb().getExternalCacheDir() + "/com.ksad.warmup/")) / 1048576.0d)) + ((int) (C15520b.m70636m(new File(C15668m.m71585Yb().getFilesDir(), "/kds_native/font/")) / 1048576.0d));
                    int unused3 = C15520b.bnH = C15520b.bnF - C15520b.bnG;
                    C14994c.m68247d("WarmUpManager", "可用空间上限: " + C15520b.bnF + "MB剩余可用空间: " + C15520b.bnH + "MB本地已使用空间: " + C15520b.bnG + "MB");
                    m70640b(warmUpResponse);
                    C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.resourceCache.b.2.1
                        @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                        public final void doTask() {
                            WarmUpResponse warmUpResponse2 = warmUpResponse;
                            if (!warmUpResponse2.disableZipWarmup) {
                                WarmUpResponse.WarmupZips warmupZips2 = warmUpResponse2.warmupZips;
                                C15520b.warmupZips = warmupZips2;
                                C15520b.m70622a(C15520b.m70628b(warmupZips2.zips), 3, null);
                            }
                            WarmUpResponse warmUpResponse3 = warmUpResponse;
                            if (!warmUpResponse3.disableFontWarmup) {
                                WarmUpResponse.WarmupZips warmupZips3 = warmUpResponse3.warmupZips;
                                C15520b.warmupZips = warmupZips3;
                                C15520b.m70622a(C15520b.m70628b(warmupZips3.fontZips), 4, null);
                            }
                            WarmUpResponse warmUpResponse4 = warmUpResponse;
                            if (!warmUpResponse4.disableImageWarmup) {
                                WarmUpResponse.WarmupImages warmupImages2 = warmUpResponse4.warmupImages;
                                C15520b.warmupImages = warmupImages2;
                                C15520b.m70622a(C15520b.m70628b(warmupImages2.images), 2, null);
                            }
                            WarmUpResponse warmUpResponse5 = warmUpResponse;
                            if (!warmUpResponse5.disableVideoWarmup) {
                                WarmUpResponse.WarmupVideos warmupVideos2 = warmUpResponse5.warmupVideos;
                                C15520b.warmupVideos = warmupVideos2;
                                C15520b.m70622a(C15520b.m70628b(warmupVideos2.videos), 1, null);
                            }
                            C14994c.m68247d("WarmUpManager", "checklist: " + C15520b.bnE.size() + C15520b.warmupZips.zips.size() + C15520b.warmupImages.images.size() + C15520b.warmupVideos.videos.size());
                        }
                    });
                } catch (Throwable th) {
                    ServiceProvider.reportSdkCaughtException(th);
                }
            }

            /* JADX INFO: renamed from: b */
            private static void m70640b(WarmUpResponse warmUpResponse) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(warmUpResponse.warmupZips.zips);
                arrayList.addAll(warmUpResponse.warmupZips.fontZips);
                arrayList.addAll(warmUpResponse.warmupImages.images);
                arrayList.addAll(warmUpResponse.warmupVideos.videos);
                C15520b.bnE.values();
                C15521c.m70646a(arrayList, new ArrayList(C15520b.bnE.values()), C15520b.bnH);
                arrayList.clear();
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private static void m70624a(WarmUpResponse.ResourceItem resourceItem) {
        if (resourceItem == null) {
            return;
        }
        if (resourceItem.isZip) {
            m70613M(new File(resourceItem.zipDir));
        } else {
            m70635hA(resourceItem.cachePath);
        }
    }

    /* JADX INFO: renamed from: hA */
    private static void m70635hA(String str) {
        C14994c.m68247d("WarmUpManager", "deleteCacheFile call " + str);
        if (str == null || str.isEmpty()) {
            return;
        }
        File file = new File(str);
        if (file.exists()) {
            if (file.delete()) {
                C14994c.m68247d("WarmUpManager", "Cache file deleted: " + str);
                return;
            } else {
                C14994c.m68249e("WarmUpManager", "Failed to delete cache file: " + str);
                return;
            }
        }
        C14994c.m68247d("WarmUpManager", "Cache file does not exist: " + str);
    }

    private static void initData() {
        File file;
        Map<String, ?> all = f59704GL.getAll();
        ArrayList arrayList = new ArrayList();
        if (all == null || all.isEmpty()) {
            return;
        }
        for (String str : all.keySet()) {
            WarmUpResponse.ResourceItem resourceItem = new WarmUpResponse.ResourceItem();
            try {
                Object obj = all.get(str);
                if (obj instanceof String) {
                    String str2 = (String) obj;
                    if (TextUtils.isEmpty(str2)) {
                        continue;
                    } else {
                        resourceItem.parseJson(new JSONObject(str2));
                        if (!TextUtils.isEmpty(resourceItem.resourceKey) && !TextUtils.isEmpty(resourceItem.cachePath)) {
                            if (resourceItem.isZip) {
                                file = new File(resourceItem.zipDir);
                            } else {
                                file = new File(resourceItem.cachePath);
                            }
                            if (file.exists()) {
                                synchronized (mLock) {
                                    bnE.put(str, resourceItem);
                                }
                            } else {
                                arrayList.add(resourceItem.resourceKey);
                                C14994c.m68247d("WarmUpManager", "Remove null file list " + resourceItem.resourceKey);
                            }
                        }
                    }
                } else {
                    continue;
                }
            } catch (Exception e) {
                C14994c.printStackTrace(e);
            }
        }
        SharedPreferences.Editor editorEdit = f59704GL.edit();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            editorEdit.remove((String) it.next());
        }
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: b */
    public static ArrayList<WarmUpResponse.ResourceItem> m70628b(ArrayList<WarmUpResponse.ResourceItem> arrayList) {
        ArrayList<WarmUpResponse.ResourceItem> arrayList2 = new ArrayList<>(arrayList);
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (mLock) {
            try {
                Iterator<WarmUpResponse.ResourceItem> it = arrayList2.iterator();
                while (it.hasNext()) {
                    WarmUpResponse.ResourceItem next = it.next();
                    if (next != null && bnE.containsKey(next.resourceKey)) {
                        WarmUpResponse.ResourceItem resourceItem = bnE.get(next.resourceKey);
                        if (resourceItem != null) {
                            if (next.endTime < jCurrentTimeMillis) {
                                m70624a(resourceItem);
                                bnE.remove(next.resourceKey);
                                it.remove();
                            } else if (resourceItem.isCached && resourceItem.md5.equals(next.md5)) {
                                resourceItem.endTime = next.endTime;
                                it.remove();
                            } else {
                                m70624a(resourceItem);
                            }
                        }
                    } else if (next == null || next.endTime < jCurrentTimeMillis) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Collections.sort(arrayList2, new Comparator<WarmUpResponse.ResourceItem>() { // from class: com.kwad.sdk.resourceCache.b.3
            @Override // java.util.Comparator
            public final /* synthetic */ int compare(WarmUpResponse.ResourceItem resourceItem2, WarmUpResponse.ResourceItem resourceItem3) {
                return m70642a(resourceItem2, resourceItem3);
            }

            /* JADX INFO: renamed from: a */
            private static int m70642a(WarmUpResponse.ResourceItem resourceItem2, WarmUpResponse.ResourceItem resourceItem3) {
                return Integer.compare(resourceItem3.priority, resourceItem2.priority);
            }
        });
        return arrayList2;
    }

    /* JADX INFO: renamed from: M */
    private static void m70613M(File file) {
        if (file == null || !file.exists()) {
            C14994c.m68249e("WarmUpManager", "指定的文件夹不存在: " + file);
            return;
        }
        if (!file.isDirectory()) {
            C14994c.m68249e("WarmUpManager", "指定的路径不是一个文件夹: " + file);
            return;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    m70613M(file2);
                } else if (file2.delete()) {
                    C14994c.m68247d("WarmUpManager", "文件已删除: " + file2.getAbsolutePath());
                } else {
                    C14994c.m68249e("WarmUpManager", "删除文件失败: " + file2.getAbsolutePath());
                }
            }
        }
        if (file.delete()) {
            C14994c.m68247d("WarmUpManager", "文件夹已删除: " + file.getAbsolutePath());
        } else {
            C14994c.m68249e("WarmUpManager", "删除文件夹失败: " + file.getAbsolutePath());
        }
    }

    /* JADX INFO: renamed from: N */
    public static void m70614N(File file) {
        if (file == null || !file.exists()) {
            C14994c.m68249e("WarmUpManager", "指定的文件夹不存在: " + file);
            return;
        }
        if (!file.isDirectory()) {
            C14994c.m68249e("WarmUpManager", "指定的路径不是一个文件夹: " + file);
            return;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    m70614N(file2);
                } else if (file2.delete()) {
                    C14994c.m68247d("WarmUpManager", "文件已删除: " + file2.getAbsolutePath());
                } else {
                    C14994c.m68249e("WarmUpManager", "删除文件失败: " + file2.getAbsolutePath());
                }
            }
        }
        if (file.delete()) {
            C14994c.m68247d("WarmUpManager", "文件夹已删除: " + file.getAbsolutePath());
        } else {
            C14994c.m68249e("WarmUpManager", "删除文件夹失败: " + file.getAbsolutePath());
        }
    }

    @AnyThread
    /* JADX INFO: renamed from: a */
    public static int m70622a(List<WarmUpResponse.ResourceItem> list, int i, a aVar) {
        if (list == null || list.isEmpty()) {
            return -1;
        }
        int i2 = 0;
        for (WarmUpResponse.ResourceItem resourceItem : list) {
            if (resourceItem != null) {
                String str = resourceItem.url;
                if (bnH >= resourceItem.downloadSize && !TextUtils.isEmpty(resourceItem.md5) && !TextUtils.isEmpty(str)) {
                    boolean zIsWifiConnected = C15562aq.isWifiConnected(ServiceProvider.getContext());
                    if (i != 1 || !warmupVideos.wifiOnly || zIsWifiConnected) {
                        if ((i != 3 && i != 4) || !warmupZips.wifiOnly || zIsWifiConnected) {
                            File fileM70623a = m70623a(i, resourceItem);
                            try {
                                C14994c.m68247d("WarmUpManager", "save: 文件开始 " + fileM70623a);
                                C15521c.m70647b(resourceItem, i);
                                if (C15003a.m68345a(str, fileM70623a, new C15003a.a() { // from class: com.kwad.sdk.resourceCache.b.4
                                    @Override // com.kwad.sdk.core.download.C15003a.a
                                    /* JADX INFO: renamed from: A */
                                    public final void mo68354A(int i3, int i4) {
                                        C14994c.m68247d("WarmUpManager", "save: 文件下载中 " + i3 + TextNode.PADDING_TEXT + i4);
                                    }

                                    @Override // com.kwad.sdk.core.download.C15003a.a
                                    /* JADX INFO: renamed from: B */
                                    public final boolean mo68355B(int i3, int i4) {
                                        C14994c.m68247d("WarmUpManager", "save: 文件开始下载 " + i3 + TextNode.PADDING_TEXT + i4);
                                        int i5 = i4 / 1048576;
                                        if (i5 <= C15520b.bnH) {
                                            return true;
                                        }
                                        C14994c.m68247d("WarmUpManager", "磁盘空间不足! 需要至少 " + i5 + " MB 当前可用空间: " + C15520b.bnH + " MB");
                                        return false;
                                    }

                                    @Override // com.kwad.sdk.core.download.C15003a.a
                                    /* JADX INFO: renamed from: C */
                                    public final void mo68356C(int i3, int i4) {
                                        C14994c.m68247d("WarmUpManager", "save: 文件下载完成 " + i3 + TextNode.PADDING_TEXT + i4);
                                        C15520b.m70634fT(i4 / 1048576);
                                    }
                                }, false)) {
                                    C14994c.m68247d("WarmUpManager", "save: 文件已下载 " + fileM70623a);
                                    if (!TextUtils.equals(C15559an.getFileMD5Digest(fileM70623a), resourceItem.md5)) {
                                        C14994c.m68247d("WarmUpManager", "save: md5校验失败 " + fileM70623a);
                                        C15521c.m70648c(resourceItem, i);
                                        m70635hA(fileM70623a.getAbsolutePath());
                                    } else {
                                        C15521c.m70649d(resourceItem, i);
                                        m70629c(resourceItem);
                                    }
                                }
                                m70617TS();
                            } catch (IOException e) {
                                C14994c.m68247d("WarmUpManager", "save: 文件失败 ");
                                C15521c.m70643a(resourceItem, i, 0, e.getMessage());
                                C14994c.printStackTrace(e);
                            }
                            i2++;
                        }
                    }
                }
            }
        }
        if (i == 3) {
            try {
                for (WarmUpResponse.ResourceItem resourceItem2 : warmupZips.zips) {
                    m70625a(resourceItem2, i);
                    m70635hA(resourceItem2.cachePath);
                }
            } catch (IOException e2) {
                C14994c.printStackTrace(e2);
            }
        } else if (i == 4) {
            try {
                for (WarmUpResponse.ResourceItem resourceItem3 : warmupZips.fontZips) {
                    m70625a(resourceItem3, i);
                    m70635hA(resourceItem3.cachePath);
                }
            } catch (IOException e3) {
                C14994c.printStackTrace(e3);
            }
        }
        return i2;
    }

    /* JADX INFO: renamed from: TS */
    private static void m70617TS() {
        Iterator<String> it = bnE.keySet().iterator();
        while (it.hasNext()) {
            WarmUpResponse.ResourceItem resourceItem = bnE.get(it.next());
            if (resourceItem != null && resourceItem.endTime < System.currentTimeMillis()) {
                m70635hA(resourceItem.cachePath);
                it.remove();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static File m70623a(int i, WarmUpResponse.ResourceItem resourceItem) {
        File file;
        String str;
        if (i == 4) {
            file = new File(C15668m.m71585Yb().getFilesDir(), "/kds_native/font/");
        } else {
            file = new File(C15668m.m71585Yb().getExternalCacheDir(), "/com.ksad.warmup/");
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        if (i == 1) {
            str = "video/";
        } else if (i == 2) {
            str = "image/";
        } else if (i != 3) {
            str = "";
        } else {
            str = "zip/";
        }
        String strM70627b = m70627b(resourceItem);
        File file2 = new File(file, str);
        if (!file2.exists()) {
            file2.mkdirs();
        }
        File file3 = new File(file2, resourceItem.resourceKey + strM70627b);
        if (!file3.exists()) {
            try {
                File parentFile = file3.getParentFile();
                Objects.requireNonNull(parentFile);
                if (!parentFile.exists()) {
                    file3.getParentFile().mkdirs();
                }
                file3.createNewFile();
            } catch (IOException e) {
                C14994c.printStackTrace(e);
            }
        }
        if (i == 3 || i == 4) {
            resourceItem.isZip = true;
            resourceItem.zipDir = file2.getAbsolutePath() + "/" + resourceItem.resourceKey;
        }
        resourceItem.cachePath = file3.getAbsolutePath();
        return file3;
    }

    /* JADX INFO: renamed from: b */
    private static String m70627b(WarmUpResponse.ResourceItem resourceItem) {
        if (resourceItem == null || TextUtils.isEmpty(resourceItem.url)) {
            C14994c.m68247d("WarmUpManager", "warmupItem or url is null");
            return null;
        }
        String str = resourceItem.url;
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf != -1 && iLastIndexOf < str.length() - 1) {
            return str.substring(iLastIndexOf);
        }
        C14994c.m68247d("WarmUpManager", "No file extension found in URL: " + str);
        return null;
    }

    /* JADX INFO: renamed from: c */
    private static void m70629c(WarmUpResponse.ResourceItem resourceItem) {
        new WarmUpResponse.ResourceItem();
        resourceItem.isCached = true;
        synchronized (mLock) {
            bnE.put(resourceItem.resourceKey, resourceItem);
        }
        if (f59704GL != null) {
            SharedPreferences.Editor editorEdit = f59704GL.edit();
            editorEdit.putString(resourceItem.resourceKey, resourceItem.toJson().toString());
            editorEdit.apply();
        }
    }

    /* JADX INFO: renamed from: P */
    private static String m70616P(Context context, String str) {
        String strM71331eH = C15614cg.m71331eH(context);
        if (strM71331eH == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(strM71331eH);
        String str2 = File.separator;
        sb.append(str2);
        sb.append("warmup");
        sb.append(str2);
        sb.append(str);
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    private static void m70625a(WarmUpResponse.ResourceItem resourceItem, int i) {
        if (resourceItem == null) {
            return;
        }
        String str = resourceItem.resourceKey;
        if (!str.matches("[a-zA-Z0-9_-]+")) {
            C14994c.m68249e("WarmUpManager", "Invalid zipname: " + str);
            return;
        }
        String str2 = C15668m.m71585Yb().getExternalCacheDir() + "/com.ksad.warmup/zip/" + str + ".zip";
        String str3 = C15668m.m71585Yb().getExternalCacheDir() + "/com.ksad.warmup/zip/" + str;
        if (i == 4) {
            str2 = C15668m.m71585Yb().getFilesDir() + "/kds_native/font/" + str + ".zip";
            str3 = C15668m.m71585Yb().getFilesDir() + "/kds_native/font/" + str;
        }
        if (!new File(str2).exists()) {
            C14994c.m68249e("WarmUpManager", "File does not exist: " + str2);
            return;
        }
        String strM70616P = m70616P(C15668m.m71585Yb(), str);
        if (strM70616P == null) {
            return;
        }
        File file = new File(strM70616P);
        if (!file.exists()) {
            file.mkdirs();
        }
        try {
            ZipInputStream zipInputStream = new ZipInputStream(new FileInputStream(str2));
            try {
                ZipEntry nextEntry = zipInputStream.getNextEntry();
                while (nextEntry != null) {
                    if (nextEntry.getName().startsWith("__MACOSX/") || nextEntry.getName().startsWith("._")) {
                        zipInputStream.closeEntry();
                        nextEntry = zipInputStream.getNextEntry();
                    } else {
                        String str4 = strM70616P + File.separator + nextEntry.getName();
                        String name = nextEntry.getName();
                        if (!nextEntry.isDirectory()) {
                            String str5 = "";
                            try {
                                HashMap<String, String> map = resourceItem.md5FileMap;
                                if (map != null && map.containsKey(name)) {
                                    str5 = resourceItem.md5FileMap.get(name);
                                }
                            } catch (Throwable th) {
                                C14994c.printStackTraceOnly(th);
                            }
                            m70626a(zipInputStream, str4, str5, resourceItem, i, name);
                        } else {
                            new File(str4).mkdir();
                        }
                        zipInputStream.closeEntry();
                        C14994c.m68247d("WarmUpManager", "unzip: 文件已解压 " + str4);
                        nextEntry = zipInputStream.getNextEntry();
                    }
                }
                C15633u.m71434e(file, new File(str3));
                zipInputStream.close();
            } finally {
            }
        } catch (FileNotFoundException e) {
            C14994c.m68249e("WarmUpManager", "unzip: FileNotFoundException: " + e.getMessage());
        } catch (IOException e2) {
            C14994c.m68249e("WarmUpManager", "unzip: IOException: " + e2.getMessage());
            C14994c.printStackTrace(e2);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m70626a(ZipInputStream zipInputStream, String str, String str2, @NonNull WarmUpResponse.ResourceItem resourceItem, int i, String str3) throws Throwable {
        StringBuilder sb;
        FileOutputStream fileOutputStream;
        File file = new File(str);
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file);
            } catch (Throwable th) {
                th = th;
            }
        } catch (EOFException e) {
            e = e;
        } catch (IOException e2) {
            e = e2;
        }
        try {
            byte[] bArr = new byte[4096];
            while (true) {
                int i2 = zipInputStream.read(bArr);
                if (i2 != -1) {
                    fileOutputStream.write(bArr, 0, i2);
                } else {
                    try {
                        break;
                    } catch (IOException e3) {
                        e = e3;
                        C14994c.printStackTrace(e);
                        sb = new StringBuilder("extractFile: FileOutputStream close error: ");
                        sb.append(e.getMessage());
                        C14994c.m68249e("WarmUpManager", sb.toString());
                    }
                }
            }
            fileOutputStream.close();
        } catch (EOFException e4) {
            e = e4;
            fileOutputStream2 = fileOutputStream;
            C14994c.m68249e("WarmUpManager", "extractFile: EOFException: " + e.getMessage());
            if (file.exists()) {
                file.delete();
            }
            C14994c.printStackTrace(e);
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e5) {
                    e = e5;
                    C14994c.printStackTrace(e);
                    sb = new StringBuilder("extractFile: FileOutputStream close error: ");
                    sb.append(e.getMessage());
                    C14994c.m68249e("WarmUpManager", sb.toString());
                }
            }
        } catch (IOException e6) {
            e = e6;
            fileOutputStream2 = fileOutputStream;
            C14994c.m68249e("WarmUpManager", "extractFile: IOException: " + e.getMessage());
            if (file.exists()) {
                file.delete();
            }
            C14994c.printStackTrace(e);
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e7) {
                    e = e7;
                    C14994c.printStackTrace(e);
                    sb = new StringBuilder("extractFile: FileOutputStream close error: ");
                    sb.append(e.getMessage());
                    C14994c.m68249e("WarmUpManager", sb.toString());
                }
            }
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e8) {
                    C14994c.printStackTrace(e8);
                    C14994c.m68249e("WarmUpManager", "extractFile: FileOutputStream close error: " + e8.getMessage());
                }
            }
            throw th;
        }
        if (!file.exists() || TextUtils.isEmpty(str2)) {
            if (file.exists()) {
                return;
            }
            C15521c.m70645a(resourceItem, i, str2, 2);
        } else if (TextUtils.equals(C15559an.getFileMD5Digest(file), str2)) {
            C15521c.m70644a(resourceItem, i, str2);
        } else {
            file.delete();
            C15521c.m70645a(resourceItem, i, str2, 1);
        }
    }

    /* JADX INFO: renamed from: m */
    public static long m70636m(File file) {
        long jM70636m;
        long j = 0;
        if (file == null) {
            return 0L;
        }
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                return 0L;
            }
            for (File file2 : fileArrListFiles) {
                if (file2.isFile()) {
                    jM70636m = file2.length();
                } else if (file2.isDirectory()) {
                    jM70636m = m70636m(file2);
                }
                j += jM70636m;
            }
            return j;
        }
        if (file.isFile()) {
            return file.length();
        }
        return 0L;
    }
}
