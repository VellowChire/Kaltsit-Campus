package mtopsdk.network.util;

import java.io.Closeable;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.HeaderHandlerUtil;
import mtopsdk.network.util.Constants;

/* JADX INFO: loaded from: classes8.dex */
public final class NetworkUtils {
    private NetworkUtils() {
    }

    public static boolean requiresRequestBody(String str) {
        return str.equals("POST") || str.equals("PUT") || str.equals("PATCH");
    }

    public static void closeQuietly(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    public static boolean checkContentEncodingGZip(Map<String, List<String>> map) {
        try {
            return "gzip".equalsIgnoreCase(HeaderHandlerUtil.getSingleHeaderFieldByKey(map, Constants.Protocol.CONTENT_ENCODING));
        } catch (Exception unused) {
            return false;
        }
    }
}
