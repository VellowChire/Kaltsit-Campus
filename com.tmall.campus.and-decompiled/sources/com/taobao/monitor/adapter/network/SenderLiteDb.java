package com.taobao.monitor.adapter.network;

import com.taobao.monitor.impl.common.Global;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class SenderLiteDb implements ILiteDb {
    public final File file = new File(Global.instance().context().getCacheDir() + "/apm_db.db");

    @Override // com.taobao.monitor.adapter.network.ILiteDb
    public void insert(String str) throws Throwable {
        try {
            createSafeFile();
            if (this.file.length() >= 4194304) {
                return;
            }
            FileWriter fileWriter = null;
            try {
                FileWriter fileWriter2 = new FileWriter(this.file, true);
                try {
                    fileWriter2.append((CharSequence) str).append((CharSequence) "\n");
                    fileWriter2.close();
                } catch (Throwable th) {
                    th = th;
                    fileWriter = fileWriter2;
                    if (fileWriter != null) {
                        fileWriter.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.taobao.monitor.adapter.network.ILiteDb
    public List<String> select() throws Throwable {
        BufferedReader bufferedReader;
        try {
            createSafeFile();
            if (this.file.length() > 0) {
                try {
                    bufferedReader = new BufferedReader(new FileReader(this.file));
                } catch (Throwable th) {
                    th = th;
                    bufferedReader = null;
                }
                try {
                    ArrayList arrayList = new ArrayList();
                    for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                        arrayList.add(line);
                    }
                    bufferedReader.close();
                    return arrayList;
                } catch (Throwable th2) {
                    th = th2;
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    throw th;
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    @Override // com.taobao.monitor.adapter.network.ILiteDb
    public void delete() {
        if (this.file.exists()) {
            this.file.delete();
        }
    }

    public final void createSafeFile() throws Exception {
        if (!this.file.exists()) {
            this.file.createNewFile();
        } else if (this.file.isDirectory()) {
            this.file.delete();
            this.file.createNewFile();
        }
    }
}
