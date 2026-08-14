package com.taobao.monitor.storage;

import androidx.annotation.NonNull;
import com.taobao.android.weex_ability.modules.WXAPMModule;
import com.taobao.monitor.ProcedureGlobal;
import com.taobao.monitor.logger.DataLoggerUtils;
import com.taobao.monitor.network.ProcedureLifecycleImpl;
import com.taobao.monitor.procedure.ProcedureImpl;
import com.taobao.monitor.procedure.Value;
import com.taobao.monitor.procedure.model.Event;
import com.taobao.monitor.procedure.model.Stage;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes6.dex */
public class ProcedureStorage implements ProcedureImpl.IProcedureLifeCycle {
    @Override // com.taobao.monitor.procedure.ProcedureImpl.IProcedureLifeCycle
    public void begin(Value value) {
    }

    @Override // com.taobao.monitor.procedure.ProcedureImpl.IProcedureLifeCycle
    public void event(Value value, Event event) {
    }

    @Override // com.taobao.monitor.procedure.ProcedureImpl.IProcedureLifeCycle
    public void stage(Value value, Stage stage) {
    }

    @Override // com.taobao.monitor.procedure.ProcedureImpl.IProcedureLifeCycle
    public void end(Value value) throws Throwable {
        try {
            save(value);
        } catch (Exception e) {
            DataLoggerUtils.log("ProcedureStorage", e);
        }
    }

    public final void save(Value value) throws Throwable {
        if (value.topic() == null) {
            return;
        }
        if ("pageLoad".equals(value.simpleTopic()) || "startup".equals(value.simpleTopic())) {
            File saveDir = getSaveDir();
            String str = value.simpleTopic() + "_" + getPageName(value) + "_" + value.session() + ".json";
            ensureDirCacheSize(saveDir);
            saveToFile(saveDir, str, ProcedureLifecycleImpl.doSendData(value));
        }
    }

    @NonNull
    public static File getSaveDir() {
        StringBuilder sb = new StringBuilder();
        sb.append(ProcedureGlobal.instance().context().getCacheDir());
        String str = File.separator;
        sb.append(str);
        sb.append(WXAPMModule.NAME);
        sb.append(str);
        return new File(sb.toString());
    }

    public final void ensureDirCacheSize(File file) {
        File[] fileArrListFiles;
        if (file == null || !file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null || fileArrListFiles.length < 10) {
            return;
        }
        quickSort(fileArrListFiles, 0, fileArrListFiles.length - 1);
        for (int i = 0; i < fileArrListFiles.length - 9; i++) {
            fileArrListFiles[i].delete();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r4v12, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v9 */
    public final void saveToFile(File file, String str, String str2) throws Throwable {
        IOException e;
        FileNotFoundException e2;
        File file2 = new File(file, (String) str);
        ensureFileExit(file2);
        try {
        } catch (Throwable th) {
            th = th;
        }
        try {
            try {
                str = new FileOutputStream(file2);
            } catch (IOException e3) {
                e3.printStackTrace();
            }
            try {
                do {
                } while (str.getChannel().write(Charset.forName("utf8").encode(str2)) != 0);
                str.close();
                str = str;
            } catch (FileNotFoundException e4) {
                e2 = e4;
                e2.printStackTrace();
                if (str != 0) {
                    str.close();
                    str = str;
                }
            } catch (IOException e5) {
                e = e5;
                e.printStackTrace();
                if (str != 0) {
                    str.close();
                    str = str;
                }
            }
        } catch (FileNotFoundException e6) {
            str = 0;
            e2 = e6;
        } catch (IOException e7) {
            str = 0;
            e = e7;
        } catch (Throwable th2) {
            str = 0;
            th = th2;
            if (str != 0) {
                try {
                    str.close();
                } catch (IOException e8) {
                    e8.printStackTrace();
                }
            }
            throw th;
        }
    }

    public final void ensureFileExit(File file) {
        if (file.exists()) {
            return;
        }
        if (!file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }
        try {
            file.createNewFile();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void quickSort(File[] fileArr, int i, int i2) {
        if (i >= i2) {
            return;
        }
        File file = fileArr[i];
        int i3 = i;
        int i4 = i2;
        while (i3 < i4) {
            while (fileArr[i4].lastModified() >= file.lastModified() && i3 < i4) {
                i4--;
            }
            while (fileArr[i3].lastModified() <= file.lastModified() && i3 < i4) {
                i3++;
            }
            File file2 = fileArr[i4];
            fileArr[i4] = fileArr[i3];
            fileArr[i3] = file2;
        }
        fileArr[i] = fileArr[i3];
        fileArr[i3] = file;
        quickSort(fileArr, i, i4 - 1);
        quickSort(fileArr, i4 + 1, i2);
    }

    public final String getPageName(Value value) {
        Object obj = value.properties().get("pageName");
        if (obj == null) {
            return "null";
        }
        return (String) obj;
    }
}
