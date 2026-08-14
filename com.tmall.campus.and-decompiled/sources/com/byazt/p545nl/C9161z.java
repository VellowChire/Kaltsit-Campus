package com.byazt.p545nl;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.xml.InterfaceC10765fo;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.TTAppContextHolder;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.nl.z */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1029, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT})
public class C9161z implements InterfaceC10765fo {

    /* JADX INFO: renamed from: vf */
    public SharedPreferences f40655vf;

    /* JADX INFO: renamed from: vf */
    private SharedPreferences m43072vf() {
        Context context = TTAppContextHolder.getContext();
        if (context != null && this.f40655vf == null) {
            String string = C9151a.m42942a(context, m43069a("09152a11360f011014022a1c2f1f3a1513070712"), 0).getString(m43069a("00000000001815"), null);
            if (TextUtils.isEmpty(string)) {
                string = m43069a("0a041b14330e3a1a090f");
            }
            SharedPreferences sharedPreferencesM42942a = C9151a.m42942a(context, string, 0);
            this.f40655vf = sharedPreferencesM42942a;
            if (!sharedPreferencesM42942a.getBoolean("0000000000060c1e0804011a30053a1d150b10", false)) {
                m43074vf(C9151a.m42942a(context, m43069a("0a041b14330e3a141f11142c3b0a1118251605"), 0), this.f40655vf, "0000000000060c1e0804011a30053a1d150b10", true);
            }
        }
        return this.f40655vf;
    }

    /* JADX INFO: renamed from: vf */
    private void m43074vf(SharedPreferences sharedPreferences, SharedPreferences sharedPreferences2, String str, boolean z) {
        Map<String, ?> all = sharedPreferences.getAll();
        if (!all.isEmpty()) {
            SharedPreferences.Editor editorEdit = sharedPreferences2.edit();
            Iterator<String> it = all.keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                Object obj = all.get(next);
                if (z) {
                    next = m43070dt(next);
                }
                if (obj instanceof String) {
                    editorEdit.putString(next, (String) obj);
                } else if (obj instanceof Integer) {
                    editorEdit.putInt(next, ((Integer) obj).intValue());
                } else if (obj instanceof Long) {
                    editorEdit.putLong(next, ((Long) obj).longValue());
                } else if (obj instanceof Float) {
                    editorEdit.putFloat(next, ((Float) obj).floatValue());
                } else if (obj instanceof Boolean) {
                    editorEdit.putBoolean(next, ((Boolean) obj).booleanValue());
                }
                editorEdit.apply();
            }
            return;
        }
        sharedPreferences2.edit().putBoolean(str, true).apply();
    }

    @Override // com.byazt.xml.InterfaceC10765fo
    /* JADX INFO: renamed from: vf */
    public void mo43081vf(String str, String str2) {
        SharedPreferences sharedPreferencesM43072vf = m43072vf();
        if (sharedPreferencesM43072vf != null) {
            sharedPreferencesM43072vf.edit().putString(str, str2).apply();
        }
    }

    @Override // com.byazt.xml.InterfaceC10765fo
    /* JADX INFO: renamed from: vf */
    public int mo43079vf(String str, int i) {
        SharedPreferences sharedPreferencesM43072vf = m43072vf();
        return sharedPreferencesM43072vf != null ? sharedPreferencesM43072vf.getInt(str, i) : i;
    }

    @Override // com.byazt.xml.InterfaceC10765fo
    /* JADX INFO: renamed from: a */
    public String mo43076a(String str, String str2) {
        SharedPreferences sharedPreferencesM43072vf = m43072vf();
        return sharedPreferencesM43072vf != null ? sharedPreferencesM43072vf.getString(str, str2) : str2;
    }

    @Override // com.byazt.xml.InterfaceC10765fo
    /* JADX INFO: renamed from: a */
    public void mo43077a(String str, int i) {
        SharedPreferences sharedPreferencesM43072vf = m43072vf();
        if (sharedPreferencesM43072vf != null) {
            sharedPreferencesM43072vf.edit().putInt(str, i).apply();
        }
    }

    @Override // com.byazt.xml.InterfaceC10765fo
    /* JADX INFO: renamed from: vf */
    public void mo43082vf(String str, boolean z) {
        SharedPreferences sharedPreferencesM43072vf = m43072vf();
        if (sharedPreferencesM43072vf != null) {
            sharedPreferencesM43072vf.edit().putBoolean(str, z).apply();
        }
    }

    @Override // com.byazt.xml.InterfaceC10765fo
    /* JADX INFO: renamed from: vf */
    public void mo43080vf(String str) {
        SharedPreferences sharedPreferencesM43072vf = m43072vf();
        if (sharedPreferencesM43072vf != null) {
            sharedPreferencesM43072vf.edit().remove(str).apply();
        }
    }

    @Override // com.byazt.xml.InterfaceC10765fo
    /* JADX INFO: renamed from: a */
    public boolean mo43078a(String str, boolean z) {
        SharedPreferences sharedPreferencesM43072vf = m43072vf();
        return sharedPreferencesM43072vf != null ? sharedPreferencesM43072vf.getBoolean(str, z) : z;
    }

    /* JADX INFO: renamed from: a */
    private String m43069a(String str) {
        return new String(m43075vf(m43071t(str), "zeus_key".getBytes()));
    }

    /* JADX INFO: renamed from: t */
    private byte[] m43071t(String str) {
        if (str == null || str.isEmpty()) {
            return new byte[0];
        }
        int length = str.length();
        if (length % 2 != 0) {
            str = "0" + str;
            length++;
        }
        byte[] bArr = new byte[length / 2];
        for (int i = 0; i < length; i += 2) {
            bArr[i / 2] = (byte) ((Character.digit(str.charAt(i), 16) << 4) + Character.digit(str.charAt(i + 1), 16));
        }
        return bArr;
    }

    /* JADX INFO: renamed from: vf */
    private byte[] m43075vf(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr.length];
        for (int i = 0; i < bArr.length; i++) {
            bArr3[i] = (byte) (bArr[i] ^ bArr2[i % bArr2.length]);
        }
        return bArr3;
    }

    /* JADX INFO: renamed from: dt */
    private String m43070dt(String str) {
        if (str == null || str.isEmpty()) {
            return "";
        }
        return m43073vf(m43075vf(str.getBytes(), "zeus_key".getBytes()));
    }

    /* JADX INFO: renamed from: vf */
    private String m43073vf(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            sb.append(String.format("%02x", Byte.valueOf(b)));
        }
        return sb.toString();
    }
}
