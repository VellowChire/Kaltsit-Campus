package anet.channel.flow;

import anet.channel.encode.FileHelper;
import anet.channel.util.ALog;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class FlowFileHelper {
    public static File defaultFilePath;

    public static synchronized void updateData(String str) {
        try {
            if (defaultFilePath == null) {
                defaultFilePath = FileHelper.getDefaultFilePath(str, "awcn_flow_dir/", "[flow]");
            }
            File[] fileArrListFiles = defaultFilePath.listFiles();
            for (int i = 0; fileArrListFiles != null && i < fileArrListFiles.length; i++) {
                File file = fileArrListFiles[i];
                if (!file.isDirectory()) {
                    try {
                        if ("flow_stat".equalsIgnoreCase(file.getName())) {
                            file.delete();
                        }
                    } catch (Exception unused) {
                        ALog.m356e("awcn.FlowFileHelper", "[flow]updateData delete file failed.", str, new Object[0]);
                    }
                }
            }
            FileHelper.updateFile(FlowStatHelper.flowAttributesHashMap, new File(defaultFilePath, "flow_stat"), "flow_stat", str, "awcn_flow_temporary_dir/", "[flow]");
        } catch (Throwable th) {
            throw th;
        }
    }
}
