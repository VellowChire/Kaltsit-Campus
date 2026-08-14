package com.meizu.cloud.pushsdk.p1195d.p1203f;

import android.content.Context;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.d.f.a */
/* JADX INFO: loaded from: classes5.dex */
public class C16649a {

    /* JADX INFO: renamed from: a */
    public static final String f62018a = "a";

    /* JADX INFO: renamed from: a */
    public static Map m72917a(String str, Context context) {
        try {
            String str2 = f62018a;
            C16651c.m72925b(str2, "Attempting to retrieve map from: %s", str);
            ObjectInputStream objectInputStream = new ObjectInputStream(context.openFileInput(str));
            HashMap map = (HashMap) objectInputStream.readObject();
            objectInputStream.close();
            C16651c.m72925b(str2, " + Retrieved map from file: %s", map);
            return map;
        } catch (IOException | ClassNotFoundException e) {
            C16651c.m72924a(f62018a, " + Exception getting vars map: %s", e.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m72918a(String str, Map map, Context context) {
        try {
            String str2 = f62018a;
            C16651c.m72925b(str2, "Attempting to save: %s", map);
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(context.openFileOutput(str, 0));
            objectOutputStream.writeObject(map);
            objectOutputStream.close();
            C16651c.m72925b(str2, " + Successfully saved KV Pairs to: %s", str);
            return true;
        } catch (IOException e) {
            C16651c.m72924a(f62018a, " + Exception saving vars map: %s", e.getMessage());
            return false;
        }
    }
}
