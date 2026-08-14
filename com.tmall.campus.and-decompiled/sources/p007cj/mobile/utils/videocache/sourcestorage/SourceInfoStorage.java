package p007cj.mobile.utils.videocache.sourcestorage;

import p007cj.mobile.utils.videocache.SourceInfo;

/* JADX INFO: loaded from: classes.dex */
public interface SourceInfoStorage {
    SourceInfo get(String str);

    void put(String str, SourceInfo sourceInfo);

    void release();
}
