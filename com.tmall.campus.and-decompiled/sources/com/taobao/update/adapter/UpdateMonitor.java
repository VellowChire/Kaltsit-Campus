package com.taobao.update.adapter;

/* JADX INFO: loaded from: classes7.dex */
public interface UpdateMonitor {

    public static class DiscardUpdateMonitor implements UpdateMonitor {
        @Override // com.taobao.update.adapter.UpdateMonitor
        public void add(String str, boolean z, String str2, String str3, String str4, String str5, String str6, long j, long j2) {
        }

        @Override // com.taobao.update.adapter.UpdateMonitor
        public void add(String str, boolean z, String str2, String str3, String str4, String str5, String str6, String str7) {
        }

        @Override // com.taobao.update.adapter.UpdateMonitor
        public void commit(String str) {
        }
    }

    void add(String str, boolean z, String str2, String str3, String str4, String str5, String str6, long j, long j2);

    void add(String str, boolean z, String str2, String str3, String str4, String str5, String str6, String str7);

    void commit(String str);
}
