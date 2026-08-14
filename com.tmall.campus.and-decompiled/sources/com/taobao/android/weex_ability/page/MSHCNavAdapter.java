package com.taobao.android.weex_ability.page;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alipay.android.phone.mobilesdk.socketcraft.monitor.MonitorItemConstants;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.android.weex_ability.WeexEngine;
import com.taobao.android.weex_ability.page.IMUSNavigationAdapter;
import com.taobao.android.weex_ability.utils.MSUtil;
import com.taobao.android.weex_framework.MUSInstance;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.android.weex_framework.util.MUSLog;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public abstract class MSHCNavAdapter extends MSNavBarAdapter implements IActivityNavBarSetter {
    public static String CLICK_CENTER_ITEM = "clickcenteritem";
    public static String CLICK_LEFT_ITEM = "clickleftitem";
    public static String CLICK_MORE_ITEM = "clickmoreitem";
    public static String CLICK_RIGHT_ITEM = "clickrightitem";
    public static final String CONFIG_GROUP_WEEX_HC = "group_weex_hc";
    public static final String CONFIG_KEY_WEEX_MAIN_HC_DOMAIN = "weex_main_hc_domain";
    private static final String TAG = "MSHCNavAdapter";
    private List<MSActionBarMenuItem> menuItemList;
    private MSActionBarMenuItem menuItemRight;
    private MSActionBarMenuItem menuItemTitle;

    public enum NavigatorType {
        TITLE,
        MORE_ITEM,
        CLEAR_MORE_ITEM,
        RIGHT_ITEM,
        CLEAR_RIGHT_ITEM
    }

    @Override // com.taobao.android.weex_ability.page.IActivityNavBarSetter
    public boolean clearNavBarLeftItem(String str) {
        return false;
    }

    @Override // com.taobao.android.weex_ability.page.MSNavBarAdapter
    public abstract void push(Activity activity, String str, JSONObject jSONObject);

    @Override // com.taobao.android.weex_ability.page.IActivityNavBarSetter
    public boolean setNavBarLeftItem(String str) {
        return false;
    }

    public MSHCNavAdapter(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        this.menuItemRight = null;
        this.menuItemTitle = null;
        this.menuItemList = null;
    }

    public MSActionBarMenuItem getMenuItemRight() {
        return this.menuItemRight;
    }

    public MSActionBarMenuItem getMenuItemTitle() {
        return this.menuItemTitle;
    }

    public List<MSActionBarMenuItem> getMenuItemMore() {
        return this.menuItemList;
    }

    @Override // com.taobao.android.weex_ability.page.MSNavBarAdapter
    public void destroy() {
        Bitmap bitmap;
        Bitmap bitmap2;
        super.destroy();
        MSActionBarMenuItem mSActionBarMenuItem = this.menuItemTitle;
        if (mSActionBarMenuItem != null && (bitmap2 = mSActionBarMenuItem.iconBitmap) != null) {
            bitmap2.recycle();
            this.menuItemTitle = null;
        }
        MSActionBarMenuItem mSActionBarMenuItem2 = this.menuItemRight;
        if (mSActionBarMenuItem2 != null && (bitmap = mSActionBarMenuItem2.iconBitmap) != null) {
            bitmap.recycle();
            this.menuItemRight = null;
        }
        List<MSActionBarMenuItem> list = this.menuItemList;
        if (list == null || list.size() <= 0) {
            return;
        }
        Iterator<MSActionBarMenuItem> it = this.menuItemList.iterator();
        while (it.hasNext()) {
            Bitmap bitmap3 = it.next().iconBitmap;
            if (bitmap3 != null) {
                bitmap3.recycle();
            }
        }
        this.menuItemList = null;
    }

    @Override // com.taobao.android.weex_ability.page.IActivityNavBarSetter
    public boolean setNavBarRightItem(String str) {
        return setNavBarRightItem(str, null);
    }

    @Override // com.taobao.android.weex_ability.page.IMUSNavigationAdapter
    public AliMSNavigationError setMoreItem(MUSInstance mUSInstance, JSONObject jSONObject, IMUSNavigationAdapter.OnItemClickListener onItemClickListener) {
        if (setNavBarMoreItem(jSONObject.toJSONString(), onItemClickListener)) {
            return null;
        }
        return new AliMSNavigationError("WX_ERROR", "");
    }

    @Override // com.taobao.android.weex_ability.page.IMUSNavigationAdapter
    public AliMSNavigationError setTitle(MUSInstance mUSInstance, JSONObject jSONObject) {
        if (!shouldSetNavigator(NavigatorType.TITLE)) {
            return new AliMSNavigationError("WX_FAILED", "can not set Navigator");
        }
        String string = jSONObject.getString("title");
        String string2 = jSONObject.getString(RemoteMessageConst.Notification.ICON);
        this.menuItemTitle = new MSActionBarMenuItem();
        if (!TextUtils.isEmpty(string2)) {
            if (!checkScheme(string2)) {
                return new AliMSNavigationError("MUS_FAILED", "schemeerror");
            }
            this.menuItemTitle.href = string2;
            getFragmentActivity().invalidateOptionsMenu();
            return null;
        }
        if (!TextUtils.isEmpty(string)) {
            this.menuItemTitle.title = string;
            getFragmentActivity().invalidateOptionsMenu();
            return null;
        }
        return new AliMSNavigationError("MUS_FAILED", "paramerror");
    }

    private boolean setNavBarRightItem(String str, IMUSNavigationAdapter.OnItemClickListener onItemClickListener) {
        String string;
        String string2;
        if (shouldSetNavigator(NavigatorType.RIGHT_ITEM) && !TextUtils.isEmpty(str)) {
            try {
                MSActionBarMenuItem mSActionBarMenuItem = new MSActionBarMenuItem();
                this.menuItemRight = mSActionBarMenuItem;
                mSActionBarMenuItem.itemClickListener = onItemClickListener;
                if (onItemClickListener != null) {
                    JSONObject object = JSON.parseObject(str);
                    JSONArray jSONArray = object.getJSONArray("items");
                    if (jSONArray == null || jSONArray.size() <= 0) {
                        string = null;
                        string2 = null;
                    } else {
                        JSONObject jSONObject = jSONArray.getJSONObject(0);
                        string2 = jSONObject.getString("title");
                        string = jSONObject.getString(RemoteMessageConst.Notification.ICON);
                    }
                    if (TextUtils.isEmpty(string) && TextUtils.isEmpty(string2)) {
                        string = object.getString(RemoteMessageConst.Notification.ICON);
                        string2 = object.getString("title");
                    }
                    if (!TextUtils.isEmpty(string)) {
                        if (TextUtils.isEmpty(string) || !checkScheme(string)) {
                            return false;
                        }
                        this.menuItemRight.href = string;
                        getFragmentActivity().invalidateOptionsMenu();
                        return true;
                    }
                    if (!TextUtils.isEmpty(string2)) {
                        this.menuItemRight.setTitle(string2);
                        getFragmentActivity().invalidateOptionsMenu();
                        return true;
                    }
                    this.menuItemRight = null;
                    getFragmentActivity().invalidateOptionsMenu();
                    return false;
                }
                JSONObject object2 = JSON.parseObject(str);
                String string3 = object2.getString(RemoteMessageConst.Notification.ICON);
                boolean booleanValue = object2.getBooleanValue("iconFont");
                String string4 = object2.getString("title");
                boolean booleanValue2 = object2.getBooleanValue("fromNative");
                if (!TextUtils.isEmpty(string4)) {
                    this.menuItemRight.setTitle(string4);
                    getFragmentActivity().invalidateOptionsMenu();
                    return true;
                }
                if (booleanValue2) {
                    if (booleanValue && getFragmentActivity() != null) {
                        if (this.menuItemRight.setIconFontId(getFragmentActivity(), string3) >= 0) {
                            getFragmentActivity().supportInvalidateOptionsMenu();
                        }
                    } else if (this.menuItemRight.setIconResId(string3) >= 0) {
                        getFragmentActivity().supportInvalidateOptionsMenu();
                    }
                } else if (this.menuItemRight.setIconBitmap(string3, MSUtil.getActionBarHeight(getFragmentActivity()))) {
                    getFragmentActivity().supportInvalidateOptionsMenu();
                }
                return true;
            } catch (Exception e) {
                MUSLog.m78525e("WebAppInterface", "setNavBarRightItem: param parse to JSON error, param=" + e.getMessage());
            }
        }
        return false;
    }

    private boolean setNavBarMoreItem(String str, IMUSNavigationAdapter.OnItemClickListener onItemClickListener) {
        if (shouldSetNavigator(NavigatorType.MORE_ITEM) && !TextUtils.isEmpty(str)) {
            try {
                List<MSActionBarMenuItem> list = this.menuItemList;
                if (list == null) {
                    this.menuItemList = new ArrayList();
                } else {
                    list.clear();
                }
                if (onItemClickListener != null) {
                    JSONObject object = JSON.parseObject(str);
                    if (object.size() == 0) {
                        clearNavBarMoreItem("");
                        return true;
                    }
                    JSONArray jSONArray = object.getJSONArray("items");
                    if (jSONArray != null && jSONArray.size() > 0) {
                        for (int i = 0; i < jSONArray.size(); i++) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i);
                            String string = jSONObject.getString("title");
                            String string2 = jSONObject.getString(RemoteMessageConst.Notification.ICON);
                            MSActionBarMenuItem mSActionBarMenuItem = new MSActionBarMenuItem();
                            mSActionBarMenuItem.itemClickListener = onItemClickListener;
                            Intent intent = new Intent();
                            mSActionBarMenuItem.data = intent;
                            intent.putExtra("index", i);
                            if (!TextUtils.isEmpty(string2)) {
                                mSActionBarMenuItem.href = string2;
                            }
                            if (!TextUtils.isEmpty(string)) {
                                mSActionBarMenuItem.setTitle(string);
                            }
                            if (!checkScheme(mSActionBarMenuItem.href)) {
                                return false;
                            }
                            this.menuItemList.add(mSActionBarMenuItem);
                        }
                        getFragmentActivity().supportInvalidateOptionsMenu();
                        return true;
                    }
                    MSActionBarMenuItem mSActionBarMenuItem2 = new MSActionBarMenuItem();
                    mSActionBarMenuItem2.itemClickListener = onItemClickListener;
                    String string3 = object.getString(RemoteMessageConst.Notification.ICON);
                    String string4 = object.getString("title");
                    String string5 = object.getString("iconFontName");
                    if (!TextUtils.isEmpty(string3)) {
                        mSActionBarMenuItem2.href = string3;
                    }
                    if (!TextUtils.isEmpty(string5)) {
                        mSActionBarMenuItem2.setIconFontId(getFragmentActivity(), string5);
                    }
                    if (!TextUtils.isEmpty(string4)) {
                        mSActionBarMenuItem2.setTitle(string4);
                    }
                    Intent intent2 = new Intent();
                    mSActionBarMenuItem2.data = intent2;
                    intent2.putExtra("index", 0);
                    this.menuItemList.add(mSActionBarMenuItem2);
                    getFragmentActivity().invalidateOptionsMenu();
                    return true;
                }
                JSONObject object2 = JSON.parseObject(str);
                if (object2.size() == 0) {
                    clearNavBarMoreItem("");
                    return true;
                }
                JSONArray jSONArray2 = object2.getJSONArray("items");
                if (jSONArray2 != null && jSONArray2.size() > 0) {
                    for (int i2 = 0; i2 < jSONArray2.size(); i2++) {
                        JSONObject jSONObject2 = jSONArray2.getJSONObject(i2);
                        MSActionBarMenuItem mSActionBarMenuItem3 = new MSActionBarMenuItem();
                        String string6 = jSONObject2.getString("text");
                        if (!TextUtils.isEmpty(string6)) {
                            mSActionBarMenuItem3.title = string6;
                            boolean booleanValue = jSONObject2.getBooleanValue("fromNative");
                            boolean booleanValue2 = jSONObject2.getBooleanValue("iconFont");
                            String string7 = jSONObject2.getString(RemoteMessageConst.Notification.ICON);
                            if (!booleanValue) {
                                mSActionBarMenuItem3.setIconBitmap(string7, MSUtil.getActionBarHeight(getFragmentActivity()));
                            } else if (booleanValue2) {
                                mSActionBarMenuItem3.setIconFontId(getFragmentActivity(), string7);
                            } else {
                                mSActionBarMenuItem3.setIconResId(string7);
                            }
                            Intent intent3 = new Intent();
                            mSActionBarMenuItem3.data = intent3;
                            intent3.putExtra("index", i2);
                            this.menuItemList.add(mSActionBarMenuItem3);
                        }
                    }
                }
                getFragmentActivity().invalidateOptionsMenu();
                return true;
            } catch (Exception e) {
                MUSLog.m78525e("WebAppInterface", "setNavBarRightItem: param parse to JSON error, param=" + e.getMessage());
            }
        }
        return false;
    }

    @Override // com.taobao.android.weex_ability.page.IActivityNavBarSetter
    public boolean clearNavBarRightItem(String str) {
        if (!shouldSetNavigator(NavigatorType.CLEAR_RIGHT_ITEM)) {
            return false;
        }
        this.menuItemRight = null;
        getFragmentActivity().invalidateOptionsMenu();
        return true;
    }

    @Override // com.taobao.android.weex_ability.page.IActivityNavBarSetter
    public boolean setNavBarMoreItem(String str) {
        if (shouldSetNavigator(NavigatorType.MORE_ITEM) && !TextUtils.isEmpty(str)) {
            try {
                JSONArray jSONArray = JSON.parseObject(str).getJSONArray("items");
                if (jSONArray != null && jSONArray.size() > 0) {
                    clearNavBarMoreItem("");
                    for (int i = 0; i < jSONArray.size(); i++) {
                        JSONObject jSONObject = jSONArray.getJSONObject(i);
                        MSActionBarMenuItem mSActionBarMenuItem = new MSActionBarMenuItem();
                        String string = jSONObject.getString("text");
                        if (!TextUtils.isEmpty(string)) {
                            mSActionBarMenuItem.title = string;
                            boolean booleanValue = jSONObject.getBooleanValue("fromNative");
                            boolean booleanValue2 = jSONObject.getBooleanValue("iconFont");
                            String string2 = jSONObject.getString(RemoteMessageConst.Notification.ICON);
                            if (booleanValue) {
                                if (booleanValue2 && getFragmentActivity() != null) {
                                    mSActionBarMenuItem.setIconFontId(getFragmentActivity(), string2);
                                } else {
                                    mSActionBarMenuItem.setIconResId(string2);
                                }
                            } else {
                                mSActionBarMenuItem.setIconBitmap(string2, MSUtil.getActionBarHeight(getFragmentActivity()));
                            }
                            Intent intent = new Intent();
                            mSActionBarMenuItem.data = intent;
                            intent.putExtra("index", i);
                            if (this.menuItemList == null) {
                                this.menuItemList = new ArrayList();
                            }
                            this.menuItemList.add(mSActionBarMenuItem);
                        }
                    }
                }
                getFragmentActivity().invalidateOptionsMenu();
                return true;
            } catch (Exception unused) {
                MUSLog.m78521d("MSActivity", "setNavBarMoreItem: param decode error param=" + str);
            }
        }
        return false;
    }

    @Override // com.taobao.android.weex_ability.page.IActivityNavBarSetter
    public boolean clearNavBarMoreItem(String str) {
        if (!shouldSetNavigator(NavigatorType.CLEAR_MORE_ITEM)) {
            return false;
        }
        List<MSActionBarMenuItem> list = this.menuItemList;
        if (list == null) {
            this.menuItemList = new ArrayList();
        } else {
            list.clear();
        }
        getFragmentActivity().invalidateOptionsMenu();
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bb A[Catch: Exception -> 0x003e, TRY_LEAVE, TryCatch #0 {Exception -> 0x003e, blocks: (B:7:0x0012, B:9:0x0030, B:12:0x0041, B:14:0x0047, B:16:0x004f, B:18:0x005f, B:21:0x0066, B:23:0x0077, B:25:0x007d, B:41:0x00bb, B:28:0x0088, B:30:0x0090, B:33:0x0097, B:35:0x009f, B:36:0x00ad, B:38:0x00b5), top: B:46:0x0012 }] */
    @Override // com.taobao.android.weex_ability.page.IActivityNavBarSetter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean setNavBarTitle(String str) {
        if (shouldSetNavigator(NavigatorType.TITLE) && !TextUtils.isEmpty(str)) {
            try {
                JSONObject object = JSON.parseObject(URLDecoder.decode(str, SymbolExpUtil.CHARSET_UTF8));
                MSActionBarMenuItem mSActionBarMenuItem = new MSActionBarMenuItem();
                String string = object.getString("title");
                boolean iconBitmap = true;
                if (!TextUtils.isEmpty(string)) {
                    mSActionBarMenuItem.setTitle(string);
                    this.menuItemTitle = mSActionBarMenuItem;
                    getFragmentActivity().invalidateOptionsMenu();
                } else {
                    if (!object.containsKey(RemoteMessageConst.Notification.ICON)) {
                        mSActionBarMenuItem.setTitle(TextNode.PADDING_TEXT);
                        this.menuItemTitle = mSActionBarMenuItem;
                        return false;
                    }
                    String string2 = object.getString(RemoteMessageConst.Notification.ICON);
                    String string3 = object.getString("iconType");
                    if (!TextUtils.isEmpty(string3) && !TextUtils.isEmpty(string2)) {
                        mSActionBarMenuItem.stretch = object.getBooleanValue(AtomString.ATOM_EXT_stretch);
                        if (string3.equals("IconFont") && getFragmentActivity() != null) {
                            if (mSActionBarMenuItem.setIconFontId(getFragmentActivity(), string2) >= 0) {
                            }
                            if (iconBitmap) {
                            }
                        } else if (string3.equals("Native")) {
                            if (mSActionBarMenuItem.setIconResId(string2) < 0) {
                                iconBitmap = false;
                            }
                            if (iconBitmap) {
                                this.menuItemTitle = mSActionBarMenuItem;
                                getFragmentActivity().invalidateOptionsMenu();
                            }
                        } else {
                            if (string3.equals("Base64")) {
                                iconBitmap = mSActionBarMenuItem.setIconBitmap(string2, MSUtil.getActionBarHeight(getFragmentActivity()));
                            } else if (string3.equals(MonitorItemConstants.KEY_URL)) {
                                mSActionBarMenuItem.href = string2;
                            }
                            if (iconBitmap) {
                            }
                        }
                    }
                    return false;
                }
                return iconBitmap;
            } catch (Exception e) {
                MUSLog.m78527e(TAG, e);
            }
        }
        return false;
    }

    @Override // com.taobao.android.weex_ability.page.IMUSNavigationAdapter
    public AliMSNavigationError setLeftItem(MUSInstance mUSInstance, JSONObject jSONObject, IMUSNavigationAdapter.OnItemClickListener onItemClickListener) {
        FragmentManager supportFragmentManager;
        boolean navBarLeftItem = setNavBarLeftItem(jSONObject.toJSONString());
        MUSPageFragment mUSPageFragment = (getFragmentActivity() == null || (supportFragmentManager = getFragmentActivity().getSupportFragmentManager()) == null) ? null : (MUSPageFragment) supportFragmentManager.findFragmentByTag("ali_mus_fragment_tag");
        if (navBarLeftItem || mUSPageFragment == null) {
            if (!navBarLeftItem) {
                return new AliMSNavigationError("MUS_FAILED", "");
            }
        } else if (jSONObject.size() > 0) {
            mUSPageFragment.setBackPressedListener(onItemClickListener);
        } else {
            mUSPageFragment.setBackPressedListener(null);
        }
        return null;
    }

    @Override // com.taobao.android.weex_ability.page.IMUSNavigationAdapter
    public AliMSNavigationError setRightItem(MUSInstance mUSInstance, JSONObject jSONObject, IMUSNavigationAdapter.OnItemClickListener onItemClickListener) {
        if (setNavBarRightItem(jSONObject.toJSONString(), onItemClickListener)) {
            return null;
        }
        return new AliMSNavigationError();
    }

    /* JADX INFO: renamed from: com.taobao.android.weex_ability.page.MSHCNavAdapter$1 */
    public static /* synthetic */ class C204061 {

        /* JADX INFO: renamed from: $SwitchMap$com$taobao$android$weex_ability$page$MSHCNavAdapter$NavigatorType */
        static final /* synthetic */ int[] f71275xcb5ff8df;

        static {
            int[] iArr = new int[NavigatorType.values().length];
            f71275xcb5ff8df = iArr;
            try {
                iArr[NavigatorType.RIGHT_ITEM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f71275xcb5ff8df[NavigatorType.CLEAR_RIGHT_ITEM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f71275xcb5ff8df[NavigatorType.TITLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private boolean shouldSetNavigator(NavigatorType navigatorType) {
        int i = C204061.f71275xcb5ff8df[navigatorType.ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            return shouldSetNavigator();
        }
        return true;
    }

    public MUSPageFragment getMSPageFragment() {
        Fragment fragmentFindFragmentByTag = getFragmentActivity().getSupportFragmentManager().findFragmentByTag("ali_mus_fragment_tag");
        if (fragmentFindFragmentByTag instanceof MUSPageFragment) {
            return (MUSPageFragment) fragmentFindFragmentByTag;
        }
        return null;
    }

    public boolean shouldSetNavigator() {
        try {
            String config = WeexEngine.getInstance().getConfigAdapter().getConfig(CONFIG_GROUP_WEEX_HC, CONFIG_KEY_WEEX_MAIN_HC_DOMAIN, "");
            if (TextUtils.isEmpty(config)) {
                return true;
            }
            for (String str : config.split(SymbolExpUtil.SYMBOL_COMMA)) {
                String originalUrl = getMSPageFragment().getOriginalUrl();
                if (!TextUtils.isEmpty(originalUrl) && originalUrl.contains(str)) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }

    private boolean checkScheme(String str) {
        String scheme = Uri.parse(str).getScheme();
        if (TextUtils.isEmpty(scheme)) {
            return false;
        }
        String lowerCase = scheme.toLowerCase();
        return lowerCase.equals("http") || lowerCase.equals("https") || lowerCase.equals("data") || lowerCase.equals("local");
    }
}
