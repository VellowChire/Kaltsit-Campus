package com.mobile.auth.gatewayauth.utils;

import android.content.Context;
import com.mobile.auth.gatewayauth.ExceptionProcessor;
import java.io.BufferedReader;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: classes5.dex */
public class O0000o0 {
    private static int[] O000000o = {3, 10, 13, 0, 14, 5, 1, 8, 9, 4, 6, 7, -1, 2, 11, 12};

    public static String O000000o(Context context, String str) {
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader;
        StringBuilder sb;
        try {
            try {
                inputStreamReader = new InputStreamReader(context.getResources().getAssets().open(str), "ISO_8859_1");
                bufferedReader = new BufferedReader(inputStreamReader);
                sb = new StringBuilder();
            } catch (Exception e) {
                O0000Oo.O000000o(e);
                return null;
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                inputStreamReader.close();
                bufferedReader.close();
                return sb.toString();
            }
            sb.append(line);
            ExceptionProcessor.processException(th);
            return null;
        }
    }
}
