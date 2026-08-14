package android.taobao.windvane.export.network;

import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public class DefaultPrefetchMatcher implements IPrefetchMatcher {
    @Override // android.taobao.windvane.export.network.IPrefetchMatcher
    public boolean match(String str, String str2) {
        if (str == null || !str.contains("ignore_prefetch_query_match=true")) {
            return str != null && str.equals(str2);
        }
        try {
            Uri uri = Uri.parse(str);
            Uri uri2 = Uri.parse(str2);
            if (uri.getScheme().equals(uri2.getScheme()) && uri.getHost().equals(uri2.getHost())) {
                if (uri.getPath().equals(uri2.getPath())) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }
}
