package com.luck.picture.lib.loader;

import android.content.Context;
import android.text.TextUtils;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.config.SelectMimeType;
import com.luck.picture.lib.config.SelectorConfig;
import com.luck.picture.lib.config.SelectorProviders;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.entity.LocalMediaFolder;
import com.luck.picture.lib.entity.MediaExtraInfo;
import com.luck.picture.lib.interfaces.OnQueryFilterListener;
import com.luck.picture.lib.utils.MediaUtils;
import com.luck.picture.lib.utils.SdkVersionUtils;
import com.luck.picture.lib.utils.SortUtils;
import com.luck.picture.lib.utils.ValueOf;
import java.io.File;
import java.io.FileFilter;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class SandboxFileLoader {
    public static LocalMediaFolder loadInAppSandboxFolderFile(Context context, String str) {
        ArrayList<LocalMedia> arrayListLoadInAppSandboxFile = loadInAppSandboxFile(context, str);
        if (arrayListLoadInAppSandboxFile == null || arrayListLoadInAppSandboxFile.size() <= 0) {
            return null;
        }
        SortUtils.sortLocalMediaAddedTime(arrayListLoadInAppSandboxFile);
        LocalMedia localMedia = arrayListLoadInAppSandboxFile.get(0);
        LocalMediaFolder localMediaFolder = new LocalMediaFolder();
        localMediaFolder.setFolderName(localMedia.getParentFolderName());
        localMediaFolder.setFirstImagePath(localMedia.getPath());
        localMediaFolder.setFirstMimeType(localMedia.getMimeType());
        localMediaFolder.setBucketId(localMedia.getBucketId());
        localMediaFolder.setFolderTotalNum(arrayListLoadInAppSandboxFile.size());
        localMediaFolder.setData(arrayListLoadInAppSandboxFile);
        return localMediaFolder;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x017d A[PHI: r17
  0x017d: PHI (r17v4 java.io.File[]) = (r17v3 java.io.File[]), (r17v3 java.io.File[]), (r17v3 java.io.File[]), (r17v5 java.io.File[]) binds: [B:90:0x018e, B:87:0x0187, B:82:0x017b, B:95:0x01d2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList<LocalMedia> loadInAppSandboxFile(Context context, String str) {
        MessageDigest messageDigest;
        List<String> list;
        List<String> list2;
        long jLastModified;
        int i;
        int i2;
        MessageDigest messageDigest2;
        int i3;
        int i4;
        long j;
        long j2;
        int width;
        int height;
        long duration;
        File[] fileArr;
        int i5;
        long j3;
        int i6;
        ArrayList<LocalMedia> arrayList;
        LocalMedia localMediaCreate;
        OnQueryFilterListener onQueryFilterListener;
        List<String> list3;
        Context context2 = context;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ArrayList<LocalMedia> arrayList2 = new ArrayList<>();
        File file = new File(str);
        if (file.exists()) {
            File[] fileArrListFiles = file.listFiles(new FileFilter() { // from class: com.luck.picture.lib.loader.SandboxFileLoader.1
                @Override // java.io.FileFilter
                public boolean accept(File file2) {
                    return !file2.isDirectory();
                }
            });
            if (fileArrListFiles == null) {
                return arrayList2;
            }
            SelectorConfig selectorConfig = SelectorProviders.getInstance().getSelectorConfig();
            try {
                messageDigest = MessageDigest.getInstance("MD5");
            } catch (NoSuchAlgorithmException e) {
                e.printStackTrace();
                messageDigest = null;
            }
            int length = fileArrListFiles.length;
            int i7 = 0;
            while (i7 < length) {
                File file2 = fileArrListFiles[i7];
                String mimeTypeFromMediaUrl = MediaUtils.getMimeTypeFromMediaUrl(file2.getAbsolutePath());
                if (selectorConfig.chooseMode != SelectMimeType.ofImage() ? selectorConfig.chooseMode != SelectMimeType.ofVideo() ? selectorConfig.chooseMode != SelectMimeType.ofAudio() || (PictureMimeType.isHasAudio(mimeTypeFromMediaUrl) && ((list = selectorConfig.queryOnlyAudioList) == null || list.size() <= 0 || selectorConfig.queryOnlyAudioList.contains(mimeTypeFromMediaUrl))) : PictureMimeType.isHasVideo(mimeTypeFromMediaUrl) && ((list2 = selectorConfig.queryOnlyVideoList) == null || list2.size() <= 0 || selectorConfig.queryOnlyVideoList.contains(mimeTypeFromMediaUrl)) : PictureMimeType.isHasImage(mimeTypeFromMediaUrl) && ((list3 = selectorConfig.queryOnlyImageList) == null || list3.size() <= 0 || selectorConfig.queryOnlyImageList.contains(mimeTypeFromMediaUrl))) {
                    if (selectorConfig.isGif || !PictureMimeType.isHasGif(mimeTypeFromMediaUrl)) {
                        String absolutePath = file2.getAbsolutePath();
                        long length2 = file2.length();
                        if (length2 <= 0) {
                            messageDigest2 = messageDigest;
                            arrayList = arrayList2;
                            fileArr = fileArrListFiles;
                            i = length;
                            i2 = i7;
                        } else {
                            if (messageDigest != null) {
                                messageDigest.update(absolutePath.getBytes());
                                jLastModified = new BigInteger(1, messageDigest.digest()).longValue();
                            } else {
                                jLastModified = file2.lastModified() / 1000;
                            }
                            i = length;
                            i2 = i7;
                            long j4 = ValueOf.toLong(Integer.valueOf(file.getName().hashCode()));
                            ArrayList<LocalMedia> arrayList3 = arrayList2;
                            long jLastModified2 = file2.lastModified() / 1000;
                            if (PictureMimeType.isHasVideo(mimeTypeFromMediaUrl)) {
                                MediaExtraInfo videoSize = MediaUtils.getVideoSize(context2, absolutePath);
                                width = videoSize.getWidth();
                                height = videoSize.getHeight();
                                duration = videoSize.getDuration();
                            } else if (PictureMimeType.isHasAudio(mimeTypeFromMediaUrl)) {
                                MediaExtraInfo audioSize = MediaUtils.getAudioSize(context2, absolutePath);
                                width = audioSize.getWidth();
                                height = audioSize.getHeight();
                                duration = audioSize.getDuration();
                            } else {
                                MediaExtraInfo imageSize = MediaUtils.getImageSize(context2, absolutePath);
                                int width2 = imageSize.getWidth();
                                int height2 = imageSize.getHeight();
                                messageDigest2 = messageDigest;
                                i3 = width2;
                                i4 = height2;
                                j = jLastModified2;
                                j2 = 0;
                                if (!PictureMimeType.isHasVideo(mimeTypeFromMediaUrl) || PictureMimeType.isHasAudio(mimeTypeFromMediaUrl)) {
                                    fileArr = fileArrListFiles;
                                    i5 = selectorConfig.filterVideoMinSecond;
                                    j3 = j4;
                                    if ((i5 <= 0 && j2 < i5) || (((i6 = selectorConfig.filterVideoMaxSecond) > 0 && j2 > i6) || j2 == 0)) {
                                        arrayList = arrayList3;
                                    }
                                } else {
                                    fileArr = fileArrListFiles;
                                    j3 = j4;
                                }
                                localMediaCreate = LocalMedia.create();
                                localMediaCreate.setId(jLastModified);
                                localMediaCreate.setPath(absolutePath);
                                localMediaCreate.setRealPath(absolutePath);
                                localMediaCreate.setFileName(file2.getName());
                                localMediaCreate.setParentFolderName(file.getName());
                                localMediaCreate.setDuration(j2);
                                localMediaCreate.setChooseModel(selectorConfig.chooseMode);
                                localMediaCreate.setMimeType(mimeTypeFromMediaUrl);
                                localMediaCreate.setWidth(i3);
                                localMediaCreate.setHeight(i4);
                                localMediaCreate.setSize(length2);
                                localMediaCreate.setBucketId(j3);
                                localMediaCreate.setDateAddedTime(j);
                                onQueryFilterListener = selectorConfig.onQueryFilterListener;
                                if (onQueryFilterListener != null || !onQueryFilterListener.onFilter(localMediaCreate)) {
                                    if (!SdkVersionUtils.isQ()) {
                                        absolutePath = null;
                                    }
                                    localMediaCreate.setSandboxPath(absolutePath);
                                    arrayList = arrayList3;
                                    arrayList.add(localMediaCreate);
                                }
                            }
                            messageDigest2 = messageDigest;
                            i3 = width;
                            i4 = height;
                            j = jLastModified2;
                            j2 = duration;
                            if (PictureMimeType.isHasVideo(mimeTypeFromMediaUrl)) {
                                fileArr = fileArrListFiles;
                                i5 = selectorConfig.filterVideoMinSecond;
                                j3 = j4;
                                if (i5 <= 0) {
                                    localMediaCreate = LocalMedia.create();
                                    localMediaCreate.setId(jLastModified);
                                    localMediaCreate.setPath(absolutePath);
                                    localMediaCreate.setRealPath(absolutePath);
                                    localMediaCreate.setFileName(file2.getName());
                                    localMediaCreate.setParentFolderName(file.getName());
                                    localMediaCreate.setDuration(j2);
                                    localMediaCreate.setChooseModel(selectorConfig.chooseMode);
                                    localMediaCreate.setMimeType(mimeTypeFromMediaUrl);
                                    localMediaCreate.setWidth(i3);
                                    localMediaCreate.setHeight(i4);
                                    localMediaCreate.setSize(length2);
                                    localMediaCreate.setBucketId(j3);
                                    localMediaCreate.setDateAddedTime(j);
                                    onQueryFilterListener = selectorConfig.onQueryFilterListener;
                                    if (onQueryFilterListener != null) {
                                    }
                                    if (!SdkVersionUtils.isQ()) {
                                    }
                                    localMediaCreate.setSandboxPath(absolutePath);
                                    arrayList = arrayList3;
                                    arrayList.add(localMediaCreate);
                                } else {
                                    localMediaCreate = LocalMedia.create();
                                    localMediaCreate.setId(jLastModified);
                                    localMediaCreate.setPath(absolutePath);
                                    localMediaCreate.setRealPath(absolutePath);
                                    localMediaCreate.setFileName(file2.getName());
                                    localMediaCreate.setParentFolderName(file.getName());
                                    localMediaCreate.setDuration(j2);
                                    localMediaCreate.setChooseModel(selectorConfig.chooseMode);
                                    localMediaCreate.setMimeType(mimeTypeFromMediaUrl);
                                    localMediaCreate.setWidth(i3);
                                    localMediaCreate.setHeight(i4);
                                    localMediaCreate.setSize(length2);
                                    localMediaCreate.setBucketId(j3);
                                    localMediaCreate.setDateAddedTime(j);
                                    onQueryFilterListener = selectorConfig.onQueryFilterListener;
                                    if (onQueryFilterListener != null) {
                                    }
                                    if (!SdkVersionUtils.isQ()) {
                                    }
                                    localMediaCreate.setSandboxPath(absolutePath);
                                    arrayList = arrayList3;
                                    arrayList.add(localMediaCreate);
                                }
                            }
                        }
                    }
                }
                i7 = i2 + 1;
                length = i;
                arrayList2 = arrayList;
                messageDigest = messageDigest2;
                fileArrListFiles = fileArr;
                context2 = context;
            }
        }
        return arrayList2;
    }
}
