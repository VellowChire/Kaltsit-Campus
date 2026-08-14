package com.taobao.mass;

import androidx.annotation.Keep;
import com.taobao.accs.utl.ALog;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class MassService implements IMassService {
    private static final String TAG = "MassService";
    private static volatile MassService instance;
    private HashMap<String, Set<String>> topicMap = new HashMap<>();

    @Keep
    public static MassService getInstance() {
        if (instance == null) {
            synchronized (MassClient.class) {
                try {
                    if (instance == null) {
                        instance = new MassService();
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    @Override // com.taobao.mass.IMassService
    public void registerTopic(String str, String str2) {
        ALog.m78457i(TAG, "registerTopic", "topic", str2);
        Set<String> hashSet = this.topicMap.get(str);
        if (hashSet == null) {
            hashSet = new HashSet<>();
            this.topicMap.put(str, hashSet);
        }
        if (hashSet.contains(str2)) {
            return;
        }
        hashSet.add(str2);
    }

    private MassService() {
    }

    @Override // com.taobao.mass.IMassService
    public void unregisterTopic(String str, String str2) {
        ALog.m78457i(TAG, "unregisterTopic", "topic", str2);
        Set<String> set = this.topicMap.get(str);
        if (set != null) {
            Iterator<String> it = set.iterator();
            while (it.hasNext()) {
                if (it.next().equals(str2)) {
                    ALog.m78457i(TAG, "unregisterTopic remove success", "topic", str2);
                    it.remove();
                }
            }
        }
    }

    @Override // com.taobao.mass.IMassService
    public List<String> getTopicsByService(String str) {
        Set<String> set = this.topicMap.get(str);
        return set == null ? Collections.emptyList() : new ArrayList(set);
    }
}
