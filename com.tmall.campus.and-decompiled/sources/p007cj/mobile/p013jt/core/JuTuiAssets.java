package p007cj.mobile.p013jt.core;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.LruCache;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class JuTuiAssets {
    public static final String IC_CLOSE_LIGHT = "jutui/ic_close_light.png";
    public static final String IC_EXPRESS_CLOSE = "jutui/ic_express_close.png";
    public static final String IC_HAND = "jutui/ic_hand.png";
    public static final String IC_LOGO = "jutui/ic_ly_logo.png";
    public static final String IC_PHONE_SHAKE = "jutui/ic_phone_shake.png";
    public static final String IC_RED_SHAKE = "jutui/ic_red_shake.png";
    public static final String IC_SHAKE = "jutui/ic_shake.png";
    public static final String IC_VIDEO_PLAY = "jutui/ic_auto_play.webp";
    public static final String IC_VOLUME_OFF = "jutui/ic_volume_off.webp";
    public static final String IC_VOLUME_ON = "jutui/ic_volume_on.webp";
    public static final String IC_WEB_BACK = "jutui/ic_web_back.png";
    public static final String IC_WEB_CLOSE = "jutui/ic_web_close.png";

    /* JADX INFO: renamed from: a */
    public static LruCache f3512a;

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0035 -> B:27:0x0038). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: a */
    public static byte[] m1614a(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            try {
                try {
                    try {
                        int i = inputStream.read(bArr);
                        if (i >= 0) {
                            byteArrayOutputStream.write(bArr, 0, i);
                        } else {
                            try {
                                break;
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    } finally {
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                    try {
                        byteArrayOutputStream.close();
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                    inputStream.close();
                }
            } catch (Exception e4) {
                e4.printStackTrace();
            }
        }
        byteArrayOutputStream.close();
        inputStream.close();
        return byteArrayOutputStream.toByteArray();
    }

    public static Bitmap getAsset2Bitmap(Context context, String str) {
        if (f3512a == null) {
            f3512a = new LruCache(((int) Runtime.getRuntime().maxMemory()) / 10);
        }
        Bitmap bitmap = (Bitmap) f3512a.get(Integer.valueOf(str.hashCode()));
        if (bitmap != null && !bitmap.isRecycled()) {
            return bitmap;
        }
        byte[] assetBytes = getAssetBytes(context, str);
        Bitmap bitmapDecodeByteArray = (assetBytes == null || assetBytes.length <= 0) ? null : BitmapFactory.decodeByteArray(assetBytes, 0, assetBytes.length);
        if (bitmapDecodeByteArray != null) {
            f3512a.put(Integer.valueOf(str.hashCode()), bitmapDecodeByteArray);
        }
        return bitmapDecodeByteArray;
    }

    public static byte[] getAssetBytes(Context context, String str) {
        try {
            return m1614a(context.getAssets().open(str));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static Drawable getImageDrawable(String str) {
        return new BitmapDrawable(getAsset2Bitmap(JuTuiAdSdk.getAppContext(), str));
    }
}
