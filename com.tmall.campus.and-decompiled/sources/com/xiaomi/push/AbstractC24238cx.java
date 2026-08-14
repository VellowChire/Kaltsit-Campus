package com.xiaomi.push;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.xiaomi.push.cx */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractC24238cx {

    /* JADX INFO: renamed from: com.xiaomi.push.cx$a */
    public static class a extends AbstractC24237cw {
        public a() {
            super(1);
        }

        @Override // com.xiaomi.push.AbstractC24237cw
        /* JADX INFO: renamed from: a */
        public String mo84376a(Context context, String str, List<InterfaceC24197bg> list) {
            URL url;
            if (list == null) {
                url = new URL(str);
            } else {
                Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
                for (InterfaceC24197bg interfaceC24197bg : list) {
                    builderBuildUpon.appendQueryParameter(interfaceC24197bg.mo84135a(), interfaceC24197bg.mo84136b());
                }
                url = new URL(builderBuildUpon.toString());
            }
            return C24198bh.m84145a(context, url);
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m84378a(int i, int i2) {
        return (((i2 + MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_RANGE_SIZE) / 1448) * MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA) + 1080 + i + i2;
    }

    /* JADX INFO: renamed from: a */
    public static int m84379a(int i, int i2, int i3) {
        return (((i2 + 200) / 1448) * MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA) + 1011 + i2 + i + i3;
    }

    /* JADX INFO: renamed from: a */
    public static int m84380a(AbstractC24237cw abstractC24237cw, String str, List<InterfaceC24197bg> list, String str2) {
        if (abstractC24237cw.m84375a() == 1) {
            return m84378a(str.length(), m84381a(str2));
        }
        if (abstractC24237cw.m84375a() != 2) {
            return -1;
        }
        return m84379a(str.length(), m84382a(list), m84381a(str2));
    }

    /* JADX INFO: renamed from: a */
    public static int m84381a(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            return str.getBytes("UTF-8").length;
        } catch (UnsupportedEncodingException unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m84382a(List<InterfaceC24197bg> list) {
        int length = 0;
        for (InterfaceC24197bg interfaceC24197bg : list) {
            if (!TextUtils.isEmpty(interfaceC24197bg.mo84135a())) {
                length += interfaceC24197bg.mo84135a().length();
            }
            if (!TextUtils.isEmpty(interfaceC24197bg.mo84136b())) {
                length += interfaceC24197bg.mo84136b().length();
            }
        }
        return length * 2;
    }

    /* JADX INFO: renamed from: a */
    public static String m84383a(Context context, String str, List<InterfaceC24197bg> list) {
        return m84384a(context, str, list, new a(), true);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00ad A[Catch: MalformedURLException -> 0x0026, TRY_ENTER, TryCatch #3 {MalformedURLException -> 0x0026, blocks: (B:4:0x000f, B:6:0x0016, B:8:0x0020, B:13:0x002a, B:15:0x0030, B:16:0x0033, B:17:0x0038, B:19:0x003e, B:21:0x0047, B:23:0x004f, B:50:0x00ad, B:51:0x00bf), top: B:62:0x000f }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m84384a(Context context, String str, List<InterfaceC24197bg> list, AbstractC24237cw abstractC24237cw, boolean z) {
        C24230cp c24230cp;
        IOException iOException;
        String str2;
        String str3;
        if (C24198bh.m84153b(context)) {
            try {
                ArrayList<String> arrayList = new ArrayList<>();
                if (z) {
                    C24230cp c24230cpM84351a = C24234ct.m84345a().m84351a(str);
                    if (c24230cpM84351a != null) {
                        arrayList = c24230cpM84351a.m84313a(str);
                    }
                    c24230cp = c24230cpM84351a;
                } else {
                    c24230cp = null;
                }
                if (!arrayList.contains(str)) {
                    arrayList.add(str);
                }
                String str4 = null;
                for (String str5 : arrayList) {
                    ArrayList arrayList2 = list != null ? new ArrayList(list) : null;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    try {
                    } catch (IOException e) {
                        iOException = e;
                        str2 = str4;
                    }
                    if (!abstractC24237cw.m84377a(context, str5, (List<InterfaceC24197bg>) arrayList2)) {
                        return str4;
                    }
                    String strMo84376a = abstractC24237cw.mo84376a(context, str5, (List<InterfaceC24197bg>) arrayList2);
                    try {
                    } catch (IOException e2) {
                        e = e2;
                        str3 = strMo84376a;
                    }
                    if (!TextUtils.isEmpty(strMo84376a)) {
                        if (c24230cp != null) {
                            try {
                                c24230cp.m84321a(str5, System.currentTimeMillis() - jCurrentTimeMillis, m84380a(abstractC24237cw, str5, arrayList2, strMo84376a));
                            } catch (IOException e3) {
                                iOException = e3;
                                str2 = strMo84376a;
                                if (c24230cp != null) {
                                    c24230cp.m84322a(str5, System.currentTimeMillis() - jCurrentTimeMillis, m84380a(abstractC24237cw, str5, arrayList2, str2), iOException);
                                }
                                iOException.printStackTrace();
                                str4 = str2;
                            }
                        }
                        return strMo84376a;
                    }
                    if (c24230cp != null) {
                        str3 = strMo84376a;
                        try {
                            c24230cp.m84322a(str5, System.currentTimeMillis() - jCurrentTimeMillis, m84380a(abstractC24237cw, str5, arrayList2, strMo84376a), null);
                        } catch (IOException e4) {
                            e = e4;
                            String str6 = str3;
                            iOException = e;
                            str2 = str6;
                            if (c24230cp != null) {
                            }
                            iOException.printStackTrace();
                            str4 = str2;
                        }
                    } else {
                        str3 = strMo84376a;
                    }
                    str4 = str3;
                }
                return str4;
            } catch (MalformedURLException e5) {
                e5.printStackTrace();
            }
        }
        return null;
    }
}
