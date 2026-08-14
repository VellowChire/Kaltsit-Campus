package anet.channel.util;

import anet.channel.request.Request;
import anet.channel.thread.ThreadPoolExecutorFactory;
import com.baidu.mobads.sdk.internal.C5688a;
import com.taobao.android.weex_ability.modules.WeexZipModule;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.common.util.HttpHeaderConstant;

/* JADX INFO: loaded from: classes.dex */
public class RequestPriorityTable {
    public static Map<String, Integer> extPriorityMap;

    static {
        HashMap map = new HashMap();
        extPriorityMap = map;
        map.put("tpatch", 3);
        extPriorityMap.put("so", 3);
        extPriorityMap.put("json", 3);
        extPriorityMap.put(C5688a.f20924f, 4);
        extPriorityMap.put("htm", 4);
        extPriorityMap.put("css", 5);
        extPriorityMap.put("js", 5);
        extPriorityMap.put("webp", 6);
        extPriorityMap.put("png", 6);
        extPriorityMap.put("jpg", 6);
        extPriorityMap.put(AtomString.ATOM_do, 6);
        extPriorityMap.put(WeexZipModule.NAME, Integer.valueOf(ThreadPoolExecutorFactory.Priority.LOW));
        extPriorityMap.put("bin", Integer.valueOf(ThreadPoolExecutorFactory.Priority.LOW));
        extPriorityMap.put("apk", Integer.valueOf(ThreadPoolExecutorFactory.Priority.LOW));
    }

    public static int lookup(Request request) {
        Integer num;
        if (request == null) {
            throw new NullPointerException("url is null!");
        }
        if (request.getHeaders().containsKey(HttpHeaderConstant.X_PV)) {
            return 1;
        }
        String strTrySolveFileExtFromUrlPath = HttpHelper.trySolveFileExtFromUrlPath(request.getHttpUrl().path());
        if (strTrySolveFileExtFromUrlPath == null || (num = extPriorityMap.get(strTrySolveFileExtFromUrlPath)) == null) {
            return 6;
        }
        return num.intValue();
    }
}
