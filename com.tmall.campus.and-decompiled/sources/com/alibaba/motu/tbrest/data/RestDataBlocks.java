package com.alibaba.motu.tbrest.data;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class RestDataBlocks {
    public Map<String, RestDataBlock> blockMap = new HashMap();

    public RestDataBlock createBlockIfNotExist(String str, String str2) {
        String str3 = str + str2;
        RestDataBlock restDataBlock = this.blockMap.get(str3);
        if (restDataBlock != null) {
            return restDataBlock;
        }
        RestDataBlock restDataBlock2 = new RestDataBlock(str, str2);
        this.blockMap.put(str3, restDataBlock2);
        return restDataBlock2;
    }

    public RestDataBlock removeBlockIfExist(String str, String str2) {
        return this.blockMap.remove(str + str2);
    }

    public Map<String, RestDataBlock> getAll() {
        return this.blockMap;
    }

    public void clear() {
        this.blockMap.clear();
    }

    public static class RestDataBlock {
        public final String appKey;
        public final String url;
        public final Map<String, StringBuilder> map = new HashMap();
        public int size = 0;
        public int contextCount = 0;

        public RestDataBlock(String str, String str2) {
            this.appKey = str;
            this.url = str2;
        }

        public void appendData(String str, String str2) {
            if (str == null || str2 == null) {
                throw new IllegalArgumentException();
            }
            StringBuilder sb = this.map.get(str);
            if (sb == null) {
                this.map.put(str, new StringBuilder(str2));
            } else {
                sb.append((char) 1);
                sb.append(str2);
            }
            this.size += str2.length();
            this.contextCount++;
        }

        public int dataSize() {
            return this.size;
        }

        public Map<String, String> data() {
            HashMap map = new HashMap();
            for (Map.Entry<String, StringBuilder> entry : this.map.entrySet()) {
                map.put(entry.getKey(), entry.getValue().toString());
            }
            return map;
        }

        public String getAppKey() {
            return this.appKey;
        }

        public int getContextCount() {
            return this.contextCount;
        }

        public String getUrl() {
            return this.url;
        }
    }
}
