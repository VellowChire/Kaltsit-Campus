package com.taobao.fresco.disk.storage;

import com.taobao.fresco.disk.common.BinaryResource;
import com.taobao.fresco.disk.common.WriterCallback;
import java.io.IOException;
import java.util.Collection;

/* JADX INFO: loaded from: classes6.dex */
public interface DiskStorage {

    public interface Entry {
        long getSize();

        long getTimestamp();
    }

    void clearAll() throws IOException;

    BinaryResource commit(String str, BinaryResource binaryResource, Object obj) throws IOException;

    BinaryResource createTemporary(String str, Object obj) throws IOException;

    Collection<Entry> getEntries() throws IOException;

    BinaryResource getResource(String str, Object obj) throws IOException;

    boolean isEnabled();

    void purgeUnexpectedResources();

    long remove(Entry entry) throws IOException;

    long remove(String str) throws IOException;

    void updateResource(String str, BinaryResource binaryResource, WriterCallback writerCallback, Object obj) throws IOException;
}
