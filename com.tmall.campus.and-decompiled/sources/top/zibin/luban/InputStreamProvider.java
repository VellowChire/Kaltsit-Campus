package top.zibin.luban;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes9.dex */
public interface InputStreamProvider {
    String getPath();

    InputStream open() throws IOException;
}
