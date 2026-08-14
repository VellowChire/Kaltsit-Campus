package com.taobao.fresco.disk.common;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
public interface BinaryResource {
    InputStream openStream() throws IOException;

    long size();
}
