package com.byazt.aze;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.byazt.aze.l */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 431, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT})
public class C7137l {

    /* JADX INFO: renamed from: vf */
    public static String f29800vf;

    /* JADX INFO: renamed from: vf */
    public static String m29181vf(Context context) {
        if (!TextUtils.isEmpty(f29800vf)) {
            return f29800vf;
        }
        String strM29180vf = m29180vf();
        f29800vf = strM29180vf;
        if (!TextUtils.isEmpty(strM29180vf)) {
            return f29800vf;
        }
        String strM29178a = m29178a();
        f29800vf = strM29178a;
        if (!TextUtils.isEmpty(strM29178a)) {
            return f29800vf;
        }
        String strM29179t = m29179t();
        f29800vf = strM29179t;
        return strM29179t;
    }

    /* JADX INFO: renamed from: vf */
    private static String m29180vf() {
        if (Build.VERSION.SDK_INT < 28) {
            return null;
        }
        try {
            return Application.getProcessName();
        } catch (Exception e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m29178a() {
        try {
            Method declaredMethod = Class.forName("android.app.ActivityThread", false, Application.class.getClassLoader()).getDeclaredMethod("currentProcessName", new Class[0]);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, new Object[0]);
            if (objInvoke instanceof String) {
                return (String) objInvoke;
            }
            return null;
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            return null;
        }
    }

    /* JADX INFO: renamed from: t */
    private static String m29179t() {
        BufferedReader bufferedReader;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream("/proc/" + Process.myPid() + "/cmdline"), "iso-8859-1"));
        } catch (Throwable unused) {
            bufferedReader = null;
        }
        try {
            StringBuilder sb = new StringBuilder();
            while (true) {
                int i = bufferedReader.read();
                if (i <= 0) {
                    break;
                }
                sb.append((char) i);
            }
            String string = sb.toString();
            try {
                bufferedReader.close();
            } catch (IOException unused2) {
            }
            return string;
        } catch (Throwable unused3) {
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                } catch (IOException unused4) {
                }
            }
            return null;
        }
    }
}
