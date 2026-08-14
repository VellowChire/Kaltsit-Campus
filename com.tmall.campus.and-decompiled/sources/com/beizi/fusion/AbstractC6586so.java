package com.beizi.fusion;

import android.graphics.Rect;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import com.baidu.mobads.sdk.api.IAdInterListener;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.UUID;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.beizi.fusion.so */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6586so {
    /* JADX INFO: renamed from: a */
    private static String m24528a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(str.getBytes());
            gZIPOutputStream.close();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.flush();
            byteArrayOutputStream.close();
            return Base64.encodeToString(byteArray, 2);
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m24531b(String str) {
        return str == null || str.length() == 0;
    }

    /* JADX INFO: renamed from: c */
    public static String m24532c(String str) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(str.getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder(bArrDigest.length * 2);
            for (byte b : bArrDigest) {
                int i = b & 255;
                if (i < 16) {
                    sb.append("0");
                }
                sb.append(Integer.toHexString(i));
            }
            return sb.toString();
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("UnsupportedEncodingException", e);
        } catch (NoSuchAlgorithmException e2) {
            throw new RuntimeException("NoSuchAlgorithmException", e2);
        }
    }

    /* JADX INFO: renamed from: d */
    public static long m24534d(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return Long.parseLong(str);
            } catch (NumberFormatException unused) {
            }
        }
        return 0L;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m24530b(View view) {
        if (view != null && view.getVisibility() == 0 && view.getParent() != null) {
            try {
                Rect rect = new Rect();
                if (!view.getGlobalVisibleRect(rect)) {
                    return false;
                }
                int iHeight = rect.height() * rect.width();
                int height = view.getHeight() * view.getWidth();
                if (height > 0 && iHeight * 100 >= height * 50) {
                    return true;
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static String m24526a(int i, View view, String str) {
        if (!TextUtils.isEmpty(str)) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("viewSecond", String.valueOf(i));
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("t", String.valueOf(view.getTop()));
                jSONObject2.put("l", String.valueOf(view.getLeft()));
                jSONObject2.put("w", String.valueOf(view.getWidth()));
                jSONObject2.put(IAdInterListener.AdReqParam.HEIGHT, String.valueOf(view.getHeight()));
                jSONObject2.put("a", String.valueOf(view.getAlpha()));
                jSONObject2.put("v", String.valueOf(m24530b(view)));
                jSONObject2.put("s", String.valueOf(m24529a(view)));
                jSONObject.put("pos", jSONObject2);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("w", AbstractC6743wo.m25552c(view.getContext()));
                jSONObject3.put(IAdInterListener.AdReqParam.HEIGHT, AbstractC6743wo.m25549b(view.getContext()));
                jSONObject3.put("o", AbstractC6743wo.m25555f(view.getContext()));
                jSONObject.put("screen", jSONObject3);
                jSONObject.put("spaces", new JSONArray());
                AbstractC6440nh.m23342a("adscope", "webView:" + jSONObject.toString());
                return str.replace(".UTC_TS.", String.valueOf(System.currentTimeMillis())).replace("__VT__", m24528a(jSONObject.toString()).replace("+", "-").replace("/", "_").replace("=", "."));
            } catch (JSONException unused) {
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m24533c(View view) {
        if (view != null && view.getVisibility() == 0 && view.getParent() != null && view.hasWindowFocus()) {
            try {
                Rect rect = new Rect();
                if (!view.getGlobalVisibleRect(rect)) {
                    return false;
                }
                int iHeight = rect.height() * rect.width();
                int height = view.getHeight() * view.getWidth();
                if (height > 0 && iHeight * 100 >= height * 50) {
                    return true;
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static String m24527a(View view, String str) {
        if (!TextUtils.isEmpty(str) && view != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("viewSecond", String.valueOf(0));
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("t", String.valueOf(view.getTop()));
                jSONObject2.put("l", String.valueOf(view.getLeft()));
                jSONObject2.put("w", String.valueOf(view.getWidth()));
                jSONObject2.put(IAdInterListener.AdReqParam.HEIGHT, String.valueOf(view.getHeight()));
                jSONObject2.put("a", String.valueOf(view.getAlpha()));
                jSONObject2.put("v", String.valueOf(m24530b(view)));
                jSONObject2.put("s", String.valueOf(m24529a(view)));
                jSONObject.put("pos", jSONObject2);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("w", AbstractC6743wo.m25552c(view.getContext()));
                jSONObject3.put(IAdInterListener.AdReqParam.HEIGHT, AbstractC6743wo.m25549b(view.getContext()));
                jSONObject3.put("o", AbstractC6743wo.m25555f(view.getContext()));
                jSONObject.put("screen", jSONObject3);
                jSONObject.put("spaces", new JSONArray());
                AbstractC6440nh.m23342a("adscope", "webView:" + jSONObject.toString());
                return str.replace(".UTC_TS.", String.valueOf(System.currentTimeMillis())).replace("__VT__", m24528a(jSONObject.toString()).replace("+", "-").replace("/", "_").replace("=", "."));
            } catch (JSONException unused) {
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m24529a(View view) {
        if (view != null && view.getParent() != null) {
            try {
                Rect rect = new Rect();
                boolean globalVisibleRect = view.getGlobalVisibleRect(rect);
                boolean z = rect.bottom - rect.top >= view.getMeasuredHeight();
                boolean z2 = rect.right - rect.left >= view.getMeasuredWidth();
                if (!globalVisibleRect || !z || !z2) {
                    return true;
                }
                View view2 = view;
                while (view2.getParent() instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view2.getParent();
                    if (viewGroup.getVisibility() != 0) {
                        return true;
                    }
                    for (int iM24524a = m24524a(view2, viewGroup) + 1; iM24524a < viewGroup.getChildCount(); iM24524a++) {
                        Rect rect2 = new Rect();
                        view.getGlobalVisibleRect(rect2);
                        View childAt = viewGroup.getChildAt(iM24524a);
                        Rect rect3 = new Rect();
                        childAt.getGlobalVisibleRect(rect3);
                        if (Rect.intersects(rect2, rect3)) {
                            return true;
                        }
                    }
                    view2 = viewGroup;
                }
                return false;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private static int m24524a(View view, ViewGroup viewGroup) {
        int i = 0;
        while (i < viewGroup.getChildCount() && viewGroup.getChildAt(i) != view) {
            i++;
        }
        return i;
    }

    /* JADX INFO: renamed from: a */
    public static String m24525a() {
        String strM24532c = m24532c(UUID.randomUUID().toString());
        AbstractC6440nh.m23342a("lance", "createRequestId:" + strM24532c);
        return strM24532c;
    }
}
