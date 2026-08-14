package p007cj.mobile.utils.videocache.sourcestorage;

import p007cj.mobile.utils.videocache.SourceInfo;

/* JADX INFO: loaded from: classes.dex */
public class NoSourceInfoStorage implements SourceInfoStorage {
    @Override // p007cj.mobile.utils.videocache.sourcestorage.SourceInfoStorage
    public SourceInfo get(String str) {
        return null;
    }

    @Override // p007cj.mobile.utils.videocache.sourcestorage.SourceInfoStorage
    public void put(String str, SourceInfo sourceInfo) {
    }

    @Override // p007cj.mobile.utils.videocache.sourcestorage.SourceInfoStorage
    public void release() {
    }
}
