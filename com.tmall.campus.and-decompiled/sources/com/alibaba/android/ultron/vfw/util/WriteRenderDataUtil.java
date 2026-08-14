package com.alibaba.android.ultron.vfw.util;

import android.app.Activity;
import android.content.Context;
import android.os.Environment;
import com.alibaba.android.ultron.vfw.core.DataSource;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.datamodel.imp.DMComponent;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class WriteRenderDataUtil {
    public static void writeRenderFile(DataSource dataSource, Context context) {
        if (dataSource == null) {
            return;
        }
        List<IDMComponent> allList = dataSource.getAllList();
        JSONObject jSONObject = new JSONObject();
        for (IDMComponent iDMComponent : allList) {
            if (iDMComponent instanceof DMComponent) {
                jSONObject.put(iDMComponent.getKey() != null ? iDMComponent.getKey() : iDMComponent.getType(), (Object) ((DMComponent) iDMComponent).toJsonInfo());
            }
        }
        try {
            writeDataToFile("ultronRenderData.txt", jSONObject.toJSONString(), context);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void writeDataToFile(String str, String str2, Context context) throws IOException {
        if (str == null || str2 == null) {
            return;
        }
        if (context.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            ((Activity) context).requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 101);
            return;
        }
        File file = new File(Environment.getExternalStorageDirectory(), str);
        if (file.exists()) {
            file.delete();
        }
        file.createNewFile();
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        fileOutputStream.write(str2.getBytes());
        fileOutputStream.close();
    }
}
