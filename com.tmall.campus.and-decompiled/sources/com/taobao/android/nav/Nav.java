package com.taobao.android.nav;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.tao.log.TLog;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class Nav {
    private static final String EXTRA_INTENT_FILTER_LABEL = "INTENT_FILTER_LABEL";
    public static final String KExtraReferrer = "referrer";
    public static final String NAV_START_ACTIVITY_TIME = "NAV_START_ACTIVITY_TIME";
    public static final String NAV_START_ACTIVITY_UPTIME = "NAV_START_ACTIVITY_UPTIME";
    public static final String NAV_TO_URL_START_TIME = "NAV_TO_URL_START_TIME";
    public static final String NAV_TO_URL_START_UPTIME = "NAV_TO_URL_START_UPTIME";
    private static final String TAG = "Nav";
    private static final NavResolver sDefaultResolver;
    public static Drawable sDetailImageDrawable;
    private static NavExceptionHandler sExceptionHandler;
    private static final List<NavLifecycle> sNavLifecycles;
    private static volatile NavResolver sNavResolver;
    private static int[] sTransition;
    private static boolean sUseWelcome;
    private final Context mContext;
    private NavContext mNavContext;
    private boolean mSkipHooker;
    private boolean mSkipPriorHooker;
    private List<Intent> mTaskStack;
    private static final List<NavPreprocessor> sPreprocessor = new CopyOnWriteArrayList();
    private static NavPreprocessor sLastProcessor = null;
    private static final List<NavAfterProcessor> sAfterProcessor = new CopyOnWriteArrayList();
    private static final List<NavPreprocessor> sStickPreprocessor = new CopyOnWriteArrayList();
    private static final SparseArray<NavHooker> sPriorHookers = new SparseArray<>();
    private static NavigationTimeMonitor sNavMonitor = null;
    private static ProcessorMonitor sProcessorMonitor = null;
    private Fragment mFragment = null;
    private final Intent mIntent = new Intent("android.intent.action.VIEW");
    private final String mSessionId = String.valueOf(System.currentTimeMillis());

    public interface CallBack {
        void onResult(boolean z, Intent intent);
    }

    public interface NavAfterProcessor {
        boolean afterNavTo(Nav nav, Intent intent);
    }

    public interface NavExceptionHandler {
        boolean onException(Intent intent, Exception exc);
    }

    public interface NavHooker {
        public static final int NAVHOOKER_HIGH_PRIORITY = 3;
        public static final int NAVHOOKER_LAST_PRORITY = 0;
        public static final int NAVHOOKER_LOW_PRIORITY = 1;
        public static final int NAVHOOKER_NORMAL_PRIORITY = 2;
        public static final int NAVHOOKER_STICKMAX_PRIORITY = 4;

        boolean hook(Context context, Intent intent);
    }

    public interface NavHookerExt extends NavHooker {
        boolean hook(Context context, Nav nav, Intent intent);
    }

    public interface NavLifecycle {
        void onEnter(Uri uri);

        void onLeave(Uri uri, Intent intent);
    }

    public interface NavPreprocessor {
        boolean beforeNavTo(Intent intent);
    }

    public interface NavResolver {
        List<ResolveInfo> queryIntentActivities(PackageManager packageManager, Intent intent, int i);

        ResolveInfo resolveActivity(PackageManager packageManager, Intent intent, int i);

        ResolveInfo resolveActivity(PackageManager packageManager, Intent intent, int i, boolean z);
    }

    public interface NavigationTimeMonitor {
        void onNavException(Context context, String str, Exception exc, boolean z);

        void onTimeConsuming(Context context, String str, int i, long j, long j2, long j3);
    }

    public interface RedirectNavPreprocessor extends NavPreprocessor {
        boolean beforeNavTo(Nav nav, Intent intent);
    }

    static {
        DefaultResolver defaultResolver = new DefaultResolver();
        sDefaultResolver = defaultResolver;
        sNavResolver = defaultResolver;
        sUseWelcome = true;
        sNavLifecycles = new ArrayList();
    }

    public static void registerNavLifecycles(NavLifecycle navLifecycle) {
        sNavLifecycles.add(navLifecycle);
    }

    public static void unregisterNavLifecycles(NavLifecycle navLifecycle) {
        sNavLifecycles.remove(navLifecycle);
    }

    public static class NavHookIntent extends Intent {
        private NavHookIntent() {
        }
    }

    public static class NavigationCanceledException extends Exception {
        private static final long serialVersionUID = 5015146091187397488L;

        public NavigationCanceledException(String str) {
            super(str);
        }
    }

    public static Nav from(Context context) {
        return new Nav(context);
    }

    public Nav withFragment(Fragment fragment) {
        this.mFragment = fragment;
        return this;
    }

    public Nav withOptions(Bundle bundle) {
        Bundle options = this.mNavContext.getOptions();
        if (options != null) {
            options.putAll(bundle);
        } else {
            this.mNavContext.setOptions(bundle);
        }
        return this;
    }

    public Nav withCategory(String str) {
        this.mIntent.addCategory(str);
        return this;
    }

    public Nav withExtras(Bundle bundle) {
        if (bundle == null) {
            return this;
        }
        this.mIntent.putExtras(bundle);
        return this;
    }

    public Nav withFlags(int i) {
        this.mIntent.addFlags(i);
        return this;
    }

    public Nav withAction(String str) {
        this.mIntent.setAction(str);
        return this;
    }

    public Nav withClassName(String str, String str2) {
        this.mNavContext.setPackageName(str);
        this.mNavContext.setClassName(str2);
        return this;
    }

    public Nav forResult(int i) {
        if (!(this.mContext instanceof Activity)) {
            throw new IllegalStateException("Only valid from Activity, but from " + this.mContext);
        }
        this.mNavContext.setRequestCode(i);
        return this;
    }

    public boolean isForesultSet() {
        return this.mNavContext.getRequestCode() >= 0;
    }

    public Nav allowEscape() {
        this.mNavContext.setAllowLeaving(true);
        return this;
    }

    public Nav skipAllProcessors() {
        this.mNavContext.setSkipAllProcessors(true);
        return this;
    }

    public Nav disallowLoopback() {
        this.mNavContext.setDisallowLoopback(true);
        return this;
    }

    public Nav allowLoopback() {
        this.mNavContext.setDisallowLoopback(false);
        return this;
    }

    public Nav disableTransition() {
        this.mNavContext.setDisableTransition(true);
        return this;
    }

    public Nav skipPreprocess() {
        this.mNavContext.setSkipPreProcess(true);
        return this;
    }

    public Nav skipHooker() {
        this.mSkipHooker = true;
        return this;
    }

    public Nav skipPriorHooker() {
        this.mSkipPriorHooker = true;
        return this;
    }

    public Context getContext() {
        return this.mContext;
    }

    public boolean toUri(NavUri navUri) {
        return toUri(navUri.build());
    }

    public boolean toUri(NavUri navUri, CallBack callBack) {
        return toUri(navUri.build(), callBack);
    }

    public boolean toUri(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return toUri(Uri.parse(str));
    }

    public boolean toUri(String str, CallBack callBack) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return toUri(Uri.parse(str), callBack);
    }

    public boolean toUri(Uri uri) {
        return toUri(uri, (CallBack) null);
    }

    public boolean toUri(Uri uri, CallBack callBack) {
        if (uri == null) {
            return false;
        }
        return toUriNew(uri, callBack);
    }

    private boolean toUriNew(Uri uri, CallBack callBack) {
        if (uri == null) {
            return false;
        }
        TLog.loge(TAG, this.mSessionId, "origin uri is: ", uri.toString());
        long jUptimeMillis = SystemClock.uptimeMillis();
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.mIntent.putExtra(NAV_TO_URL_START_UPTIME, jUptimeMillis);
        this.mIntent.putExtra(NAV_TO_URL_START_TIME, jCurrentTimeMillis);
        NavExceptionHandler navExceptionHandler = sExceptionHandler;
        if (this.mContext == null) {
            if (navExceptionHandler != null) {
                navExceptionHandler.onException(this.mIntent, new NavigationCanceledException("Context shouldn't null"));
            }
            TLog.loge(TAG, this.mSessionId, "origin uri is: ", uri.toString(), "; Nav context was null");
            NavigationTimeMonitor navigationTimeMonitor = sNavMonitor;
            if (navigationTimeMonitor != null) {
                navigationTimeMonitor.onNavException(this.mContext, uri.toString(), new Exception("Nav context was null!"), false);
            }
            return false;
        }
        try {
            Intent intentIntentForUriNew = intentForUriNew(uri, true);
            if (intentIntentForUriNew == null) {
                if (navExceptionHandler != null) {
                    navExceptionHandler.onException(this.mIntent, new NavigationCanceledException("Intent resolve was null"));
                }
                NavigationTimeMonitor navigationTimeMonitor2 = sNavMonitor;
                if (navigationTimeMonitor2 != null) {
                    navigationTimeMonitor2.onNavException(this.mContext, uri.toString(), new Exception("Intent resolve was null"), false);
                }
                TLog.loge(TAG, this.mSessionId, "origin uri is: ", uri.toString(), "; Intent resolve was null");
                return true;
            }
            if (!this.mNavContext.isSkipAllProcessors()) {
                ProcessorChain processorChainGenerate = ProcessorChains.generate(4);
                if (processorChainGenerate != null && !processorChainGenerate.with(this.mIntent).with(this.mSessionId).runWithNavContext(this.mNavContext)) {
                    return true;
                }
                ProcessorChain processorChainGenerate2 = ProcessorChains.generate(5);
                if (processorChainGenerate2 != null && !processorChainGenerate2.with((Intent) this.mIntent.clone()).runWithNavContext(this.mNavContext)) {
                    return true;
                }
            }
            intentIntentForUriNew.putExtra(NAV_TO_URL_START_UPTIME, jUptimeMillis);
            intentIntentForUriNew.putExtra(NAV_TO_URL_START_TIME, jCurrentTimeMillis);
            ComponentName component = intentIntentForUriNew.getComponent();
            if (this.mNavContext.isDisallowLoopback()) {
                Context context = this.mContext;
                if ((context instanceof Activity) && component != null && component.equals(((Activity) context).getComponentName())) {
                    Log.w(TAG, "Loopback disallowed: " + uri);
                    if (callBack != null) {
                        callBack.onResult(false, intentIntentForUriNew);
                    }
                    TLog.loge(TAG, this.mSessionId, "origin uri is: ", uri.toString(), " Loopback disallowed: " + uri);
                    return false;
                }
            }
            long jUptimeMillis2 = SystemClock.uptimeMillis();
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            intentIntentForUriNew.putExtra(NAV_START_ACTIVITY_UPTIME, jUptimeMillis2);
            intentIntentForUriNew.putExtra(NAV_START_ACTIVITY_TIME, jCurrentTimeMillis2);
            long j = jCurrentTimeMillis2 - jCurrentTimeMillis;
            TLog.loge(TAG, this.mSessionId, "nav cost:", String.valueOf(j));
            ProcessorMonitor processorMonitor = sProcessorMonitor;
            if (processorMonitor != null) {
                processorMonitor.monitor(this.mContext, "navCost", j);
            }
            if (!this.mNavContext.isSkipJump()) {
                jump(intentIntentForUriNew);
            }
            TLog.loge(TAG, this.mSessionId, "final intent is: ", intent2String(intentIntentForUriNew));
            return true;
        } catch (ActivityNotFoundException e) {
            NavigationTimeMonitor navigationTimeMonitor3 = sNavMonitor;
            if (navigationTimeMonitor3 != null) {
                navigationTimeMonitor3.onNavException(this.mContext, uri.toString(), e, false);
            }
            TLog.loge(TAG, this.mSessionId, "origin uri:", uri.toString(), "; ActivityNotFound: ", e.toString());
            return false;
        } catch (SecurityException e2) {
            NavigationTimeMonitor navigationTimeMonitor4 = sNavMonitor;
            if (navigationTimeMonitor4 != null) {
                navigationTimeMonitor4.onNavException(this.mContext, uri.toString(), e2, false);
            }
            TLog.loge(TAG, this.mSessionId, "origin uri: ", uri.toString(), "; SecurityException: " + e2.toString());
            return false;
        }
    }

    private Intent intentForUriNew(Uri uri, boolean z) {
        Log.d(TAG, uri == null ? "null" : uri.toString());
        Intent intent = toNew(uri);
        if (intent == null) {
            return null;
        }
        try {
            if (!this.mNavContext.isAllowLeaving()) {
                intent.setPackage(this.mContext.getPackageName());
            }
            resolveAndQueryActivity(intent);
            return intent;
        } catch (ActivityNotFoundException e) {
            if (isDebug()) {
                Toast.makeText(this.mContext, uri.toString() + " CANN'T FOUND RESOLVED ACTIVITY", 1).show();
            }
            TLog.loge(TAG, this.mSessionId, "uri is: ", uri.toString(), "; ActivityNotFoundException:", e.toString());
            if (z) {
                throw e;
            }
            return intent;
        } catch (SecurityException e2) {
            if (isDebug()) {
                Toast.makeText(this.mContext, uri.toString() + "SecurityException", 1).show();
            }
            TLog.loge(TAG, this.mSessionId, "uri is: ", uri.toString(), "; ActivityNotFoundException:", e2.toString());
            if (z) {
                throw e2;
            }
            return intent;
        }
    }

    private void jump(Intent intent) {
        int[] iArr;
        List<Intent> list = this.mTaskStack;
        if (list != null) {
            list.add(this.mIntent);
            List<Intent> list2 = this.mTaskStack;
            startActivities((Intent[]) list2.toArray(new Intent[list2.size()]), this.mNavContext.getOptions());
        } else if (this.mNavContext.getRequestCode() >= 0) {
            int requestCode = this.mNavContext.getRequestCode();
            Fragment fragment = this.mFragment;
            if (fragment != null) {
                fragment.startActivityForResult(intent, requestCode, this.mNavContext.getOptions());
            } else {
                Context context = this.mContext;
                if (context instanceof Activity) {
                    ((Activity) context).startActivityForResult(intent, requestCode, this.mNavContext.getOptions());
                } else {
                    context.startActivity(intent, this.mNavContext.getOptions());
                }
            }
        } else {
            if (!(this.mContext instanceof Activity)) {
                intent.addFlags(268435456);
            }
            this.mContext.startActivity(intent, this.mNavContext.getOptions());
        }
        if (this.mNavContext.isDisableTransition() || (iArr = sTransition) == null) {
            return;
        }
        Context context2 = this.mContext;
        if (context2 instanceof Activity) {
            ((Activity) context2).overridePendingTransition(iArr[0], iArr[1]);
        }
    }

    public Intent intentForUri(NavUri navUri) {
        return intentForUri(navUri.build());
    }

    public Intent intentForUri(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return intentForUri(Uri.parse(str));
    }

    public Intent intentForUri(Uri uri) {
        return intentForUri(uri, false);
    }

    public Intent intentForUri(Uri uri, boolean z) {
        Log.d(TAG, uri == null ? "null" : uri.toString());
        ResolveInfo resolveInfo = null;
        if (uri == null) {
            Log.e(TAG, "Nav uri was null");
            return null;
        }
        if (this.mContext == null) {
            Log.e(TAG, "Nav context was null");
            return null;
        }
        if (NavSwitch.isNewIntentForUriSwitchOn()) {
            return intentForUriNew(uri, z);
        }
        Intent intentM78497to = m78497to(uri);
        if (intentM78497to == null) {
            return null;
        }
        if (intentM78497to instanceof NavHookIntent) {
            return intentM78497to;
        }
        try {
            if (this.mNavContext.isAllowLeaving()) {
                ResolveInfo resolveInfoResolveActivity = sNavResolver.resolveActivity(this.mContext.getPackageManager(), intentM78497to, 65536, this.mNavContext.isAllowLeaving());
                if (resolveInfoResolveActivity == null) {
                    List<ResolveInfo> listQueryIntentActivities = sNavResolver.queryIntentActivities(this.mContext.getPackageManager(), intentM78497to, 65536);
                    if (listQueryIntentActivities != null && listQueryIntentActivities.size() >= 1) {
                        resolveInfo = listQueryIntentActivities.get(0);
                    }
                    if (resolveInfo == null) {
                        throw new ActivityNotFoundException("No Activity found to handle " + intentM78497to);
                    }
                    int i = resolveInfo.labelRes;
                    if (i != 0) {
                        intentM78497to.putExtra(EXTRA_INTENT_FILTER_LABEL, i);
                    }
                    ActivityInfo activityInfo = resolveInfo.activityInfo;
                    intentM78497to.setClassName(activityInfo.packageName, activityInfo.name);
                } else {
                    int i2 = resolveInfoResolveActivity.labelRes;
                    if (i2 != 0) {
                        intentM78497to.putExtra(EXTRA_INTENT_FILTER_LABEL, i2);
                    }
                    ActivityInfo activityInfo2 = resolveInfoResolveActivity.activityInfo;
                    intentM78497to.setClassName(activityInfo2.packageName, activityInfo2.name);
                }
            } else {
                intentM78497to.setPackage(this.mContext.getPackageName());
                ResolveInfo resolveInfoResolveActivity2 = sNavResolver.resolveActivity(this.mContext.getPackageManager(), intentM78497to, 65536, this.mNavContext.isAllowLeaving());
                if (resolveInfoResolveActivity2 == null) {
                    ResolveInfo resolveInfoOptimum = optimum(getContext(), sNavResolver.queryIntentActivities(this.mContext.getPackageManager(), intentM78497to, 65536));
                    if (resolveInfoOptimum == null) {
                        throw new ActivityNotFoundException("No Activity found to handle " + intentM78497to);
                    }
                    int i3 = resolveInfoOptimum.labelRes;
                    if (i3 != 0) {
                        intentM78497to.putExtra(EXTRA_INTENT_FILTER_LABEL, i3);
                    }
                    ActivityInfo activityInfo3 = resolveInfoOptimum.activityInfo;
                    intentM78497to.setClassName(activityInfo3.packageName, activityInfo3.name);
                } else {
                    int i4 = resolveInfoResolveActivity2.labelRes;
                    if (i4 != 0) {
                        intentM78497to.putExtra(EXTRA_INTENT_FILTER_LABEL, i4);
                    }
                    ActivityInfo activityInfo4 = resolveInfoResolveActivity2.activityInfo;
                    intentM78497to.setClassName(activityInfo4.packageName, activityInfo4.name);
                }
            }
            return intentM78497to;
        } catch (ActivityNotFoundException e) {
            if (isDebug()) {
                Toast.makeText(this.mContext, uri.toString() + " CANN'T FOUND RESOLVED ACTIVITY", 1).show();
            }
            TLog.loge(TAG, this.mSessionId, "uri is: ", uri.toString(), "; ActivityNotFoundException:", e.toString());
            if (z) {
                throw e;
            }
            return intentM78497to;
        } catch (SecurityException e2) {
            if (isDebug()) {
                Toast.makeText(this.mContext, uri.toString() + "SecurityException", 1).show();
            }
            TLog.loge(TAG, this.mSessionId, "uri is: ", uri.toString(), "; ActivityNotFoundException:", e2.toString());
            if (z) {
                throw e2;
            }
            return intentM78497to;
        }
    }

    private void resolveAndQueryActivity(Intent intent) throws ActivityNotFoundException, SecurityException {
        String packageName = this.mNavContext.getPackageName();
        String className = this.mNavContext.getClassName();
        if (packageName != null && className != null) {
            intent.setClassName(packageName, className);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ResolveInfo resolveInfoResolveActivity = sNavResolver.resolveActivity(this.mContext.getPackageManager(), intent, 65536, this.mNavContext.isAllowLeaving());
        ProcessorMonitor processorMonitor = sProcessorMonitor;
        if (processorMonitor != null) {
            processorMonitor.monitor(this.mContext, "resolveActivity", System.currentTimeMillis() - jCurrentTimeMillis);
        }
        if (resolveInfoResolveActivity == null) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            List<ResolveInfo> listQueryIntentActivities = sNavResolver.queryIntentActivities(this.mContext.getPackageManager(), intent, 65536);
            ProcessorMonitor processorMonitor2 = sProcessorMonitor;
            if (processorMonitor2 != null) {
                processorMonitor2.monitor(this.mContext, "queryIntentActivities", System.currentTimeMillis() - jCurrentTimeMillis2);
            }
            ResolveInfo resolveInfoOptimum = optimum(getContext(), listQueryIntentActivities);
            if (resolveInfoOptimum == null) {
                throw new ActivityNotFoundException("No Activity found to handle " + intent);
            }
            int i = resolveInfoOptimum.labelRes;
            if (i != 0) {
                intent.putExtra(EXTRA_INTENT_FILTER_LABEL, i);
            }
            ActivityInfo activityInfo = resolveInfoOptimum.activityInfo;
            intent.setClassName(activityInfo.packageName, activityInfo.name);
            return;
        }
        int i2 = resolveInfoResolveActivity.labelRes;
        if (i2 != 0) {
            intent.putExtra(EXTRA_INTENT_FILTER_LABEL, i2);
        }
        ActivityInfo activityInfo2 = resolveInfoResolveActivity.activityInfo;
        intent.setClassName(activityInfo2.packageName, activityInfo2.name);
    }

    @TargetApi(11)
    private void startActivities(Intent[] intentArr, Bundle bundle) {
        this.mContext.startActivities(intentArr, bundle);
    }

    public PendingIntent toPendingUri(Uri uri, int i, int i2) {
        Intent intentSpecify = specify(m78497to(uri));
        if (intentSpecify == null) {
            return null;
        }
        List<Intent> list = this.mTaskStack;
        if (list != null) {
            list.add(this.mIntent);
            Context context = this.mContext;
            List<Intent> list2 = this.mTaskStack;
            return getActivities(context, i, (Intent[]) list2.toArray(new Intent[list2.size()]), i2);
        }
        intentSpecify.addFlags(268435456);
        return PendingIntent.getActivity(this.mContext, i, intentSpecify, i2);
    }

    @TargetApi(11)
    private static PendingIntent getActivities(Context context, int i, Intent[] intentArr, int i2) {
        return getActivities(context, i, intentArr, i2);
    }

    @TargetApi(11)
    public Nav stack(Uri uri) {
        if (this.mNavContext.getRequestCode() >= 0) {
            throw new IllegalStateException("Cannot stack URI for result");
        }
        Intent intent = new Intent(m78497to(uri));
        if (this.mTaskStack == null) {
            this.mTaskStack = new ArrayList(1);
            intent.addFlags(268435456);
            intent.addFlags(49152);
        }
        this.mTaskStack.add(intent);
        Nav nav = new Nav(this.mContext);
        nav.mTaskStack = this.mTaskStack;
        return nav;
    }

    private Intent toNew(Uri uri) {
        this.mIntent.setData(uri);
        if (this.mNavContext.isSkipAllProcessors()) {
            return this.mIntent;
        }
        ProcessorChain processorChainGenerate = ProcessorChains.generate(0);
        if (processorChainGenerate != null && !processorChainGenerate.with((Intent) this.mIntent.clone()).runWithNavContext(this.mNavContext)) {
            return null;
        }
        ProcessorChain processorChainGenerate2 = ProcessorChains.generate(1);
        if (processorChainGenerate2 != null && !processorChainGenerate2.with(this.mIntent).with(this.mSessionId).runWithNavContext(this.mNavContext)) {
            return null;
        }
        ProcessorChain processorChainGenerate3 = ProcessorChains.generate(2);
        if (processorChainGenerate3 == null || this.mNavContext.isSkipPreProcess() || processorChainGenerate3.with(this.mIntent).with(this.mSessionId).runWithNavContext(this.mNavContext)) {
            return this.mIntent;
        }
        return null;
    }

    /* JADX INFO: renamed from: to */
    private Intent m78497to(Uri uri) {
        return m78498to(uri, !this.mNavContext.isSkipPreProcess());
    }

    /* JADX INFO: renamed from: to */
    private Intent m78498to(Uri uri, boolean z) {
        boolean zBeforeNavTo;
        boolean zBeforeNavTo2;
        NavHooker navHooker;
        this.mIntent.setData(uri);
        NavHooker navHooker2 = sPriorHookers.get(4);
        if (!this.mSkipHooker && navHooker2 != null) {
            if (navHooker2 instanceof NavHookerExt) {
                System.currentTimeMillis();
                if (!((NavHookerExt) navHooker2).hook(this.mContext, this, this.mIntent)) {
                    return new NavHookIntent();
                }
            } else {
                System.currentTimeMillis();
                if (!navHooker2.hook(this.mContext, this.mIntent)) {
                    return new NavHookIntent();
                }
            }
        }
        if (!this.mSkipPriorHooker) {
            int i = 0;
            while (true) {
                SparseArray<NavHooker> sparseArray = sPriorHookers;
                if (i >= sparseArray.size()) {
                    break;
                }
                int iKeyAt = sparseArray.keyAt(i);
                if (iKeyAt != 4 && (navHooker = sparseArray.get(iKeyAt)) != null) {
                    if (navHooker instanceof NavHookerExt) {
                        System.currentTimeMillis();
                        if (!((NavHookerExt) navHooker).hook(this.mContext, this, this.mIntent)) {
                            return new NavHookIntent();
                        }
                    } else {
                        System.currentTimeMillis();
                        if (!navHooker.hook(this.mContext, this.mIntent)) {
                            return new NavHookIntent();
                        }
                    }
                }
                i++;
            }
        }
        if (!this.mIntent.hasExtra(KExtraReferrer)) {
            Context context = this.mContext;
            if (context instanceof Activity) {
                Intent intent = ((Activity) context).getIntent();
                if (intent != null) {
                    Uri data = intent.getData();
                    if (data != null) {
                        this.mIntent.putExtra(KExtraReferrer, data.toString());
                    } else {
                        ComponentName component = intent.getComponent();
                        if (component != null) {
                            this.mIntent.putExtra(KExtraReferrer, new Intent().setComponent(component).toUri(0));
                        } else {
                            this.mIntent.putExtra(KExtraReferrer, intent.toUri(0));
                        }
                    }
                }
            } else {
                this.mIntent.putExtra(KExtraReferrer, context.getPackageName());
            }
        }
        Process.myTid();
        List<NavPreprocessor> list = sStickPreprocessor;
        if (!list.isEmpty()) {
            for (NavPreprocessor navPreprocessor : list) {
                System.currentTimeMillis();
                boolean zBeforeNavTo3 = navPreprocessor.beforeNavTo(this.mIntent);
                System.currentTimeMillis();
                if (!zBeforeNavTo3) {
                    return null;
                }
            }
        }
        if (z) {
            List<NavPreprocessor> list2 = sPreprocessor;
            if (!list2.isEmpty()) {
                for (NavPreprocessor navPreprocessor2 : list2) {
                    System.currentTimeMillis();
                    if (navPreprocessor2 instanceof RedirectNavPreprocessor) {
                        zBeforeNavTo2 = ((RedirectNavPreprocessor) navPreprocessor2).beforeNavTo(this, this.mIntent);
                    } else {
                        zBeforeNavTo2 = navPreprocessor2.beforeNavTo(this.mIntent);
                    }
                    System.currentTimeMillis();
                    if (!zBeforeNavTo2) {
                        return null;
                    }
                }
            }
        }
        if (z && sLastProcessor != null) {
            System.currentTimeMillis();
            NavPreprocessor navPreprocessor3 = sLastProcessor;
            if (navPreprocessor3 instanceof RedirectNavPreprocessor) {
                zBeforeNavTo = ((RedirectNavPreprocessor) navPreprocessor3).beforeNavTo(this, this.mIntent);
            } else {
                zBeforeNavTo = navPreprocessor3.beforeNavTo(this.mIntent);
            }
            System.currentTimeMillis();
            if (!zBeforeNavTo) {
                return null;
            }
        }
        return this.mIntent;
    }

    private Intent specify(Intent intent) {
        if (!this.mNavContext.isAllowLeaving()) {
            ResolveInfo resolveInfoOptimum = optimum(getContext(), sNavResolver.queryIntentActivities(this.mContext.getPackageManager(), intent, 65536));
            if (resolveInfoOptimum == null) {
                return intent;
            }
            ActivityInfo activityInfo = resolveInfoOptimum.activityInfo;
            intent.setClassName(activityInfo.packageName, activityInfo.name);
        }
        return intent;
    }

    public static ResolveInfo optimum(Context context, List<ResolveInfo> list) {
        if (context == null || list == null) {
            return null;
        }
        if (list.size() == 1) {
            return list.get(0);
        }
        ArrayList arrayList = new ArrayList();
        for (ResolveInfo resolveInfo : list) {
            if (!TextUtils.isEmpty(resolveInfo.activityInfo.packageName)) {
                if (resolveInfo.activityInfo.packageName.endsWith(context.getPackageName())) {
                    arrayList.add(new SortedResolveInfo(resolveInfo, resolveInfo.priority, 1));
                } else {
                    String str = resolveInfo.activityInfo.packageName;
                    String packageName = context.getPackageName();
                    String[] strArrSplit = str.split("\\.");
                    String[] strArrSplit2 = packageName.split("\\.");
                    if (strArrSplit.length >= 2 && strArrSplit2.length >= 2 && strArrSplit[0].equals(strArrSplit2[0]) && strArrSplit[1].equals(strArrSplit2[1])) {
                        arrayList.add(new SortedResolveInfo(resolveInfo, resolveInfo.priority, 0));
                    }
                }
            }
        }
        if (arrayList.size() <= 0) {
            return null;
        }
        if (arrayList.size() > 1) {
            Collections.sort(arrayList);
        }
        ResolveInfo resolveInfo2 = ((SortedResolveInfo) arrayList.get(0)).info;
        arrayList.clear();
        return resolveInfo2;
    }

    public static final class SortedResolveInfo implements Comparable<SortedResolveInfo> {
        private final ResolveInfo info;
        private int same;
        private int weight;

        public SortedResolveInfo(ResolveInfo resolveInfo, int i, int i2) {
            this.info = resolveInfo;
            this.weight = i;
            this.same = i2;
        }

        @Override // java.lang.Comparable
        public int compareTo(SortedResolveInfo sortedResolveInfo) {
            if (this == sortedResolveInfo) {
                return 0;
            }
            int i = sortedResolveInfo.weight;
            int i2 = this.weight;
            if (i != i2) {
                return i - i2;
            }
            int i3 = sortedResolveInfo.same;
            int i4 = this.same;
            return i3 != i4 ? i3 - i4 : System.identityHashCode(this) < System.identityHashCode(sortedResolveInfo) ? -1 : 1;
        }
    }

    public static void registerStickPreprocessor(NavPreprocessor navPreprocessor) {
        sStickPreprocessor.add(navPreprocessor);
    }

    public static void unregisterStickPreprocessor(NavPreprocessor navPreprocessor) {
        sStickPreprocessor.remove(navPreprocessor);
    }

    public static void registerPreprocessor(NavPreprocessor navPreprocessor) {
        sPreprocessor.add(navPreprocessor);
    }

    public static void registerLastPreprocessor(NavPreprocessor navPreprocessor) {
        if (sLastProcessor == null) {
            sLastProcessor = navPreprocessor;
        }
    }

    public static void unregisterPreprocessor(NavPreprocessor navPreprocessor) {
        sPreprocessor.remove(navPreprocessor);
    }

    public static void registerAfterProcessor(NavAfterProcessor navAfterProcessor) {
        sAfterProcessor.add(navAfterProcessor);
    }

    public static void unregisterAfterProcessor(NavAfterProcessor navAfterProcessor) {
        sAfterProcessor.remove(navAfterProcessor);
    }

    public static void registerHooker(NavHooker navHooker) {
        SparseArray<NavHooker> sparseArray = sPriorHookers;
        if (sparseArray != null) {
            if (sparseArray.get(4) != null) {
                Log.e(TAG, "There is already one NavHooker with priority NAVHOOKER_HIGH_PRIORITY! Cannot override this NavHooker!");
            } else {
                sparseArray.put(4, navHooker);
            }
        }
    }

    public static void registerPriorHooker(NavHooker navHooker, int i) {
        if (i > 3 || i < 0) {
            throw new RuntimeException("NavHooker's priority less than NAVHOOKER_HIGH_PRIORITY, larger than NAVHOOKER_LOW_PRIORITY");
        }
        sPriorHookers.put(i, navHooker);
    }

    public static void registerNavMonitor(NavigationTimeMonitor navigationTimeMonitor) {
        sNavMonitor = navigationTimeMonitor;
    }

    public static void setProcessorMonitor(ProcessorMonitor processorMonitor) {
        sProcessorMonitor = processorMonitor;
    }

    public static ProcessorMonitor getProcessorMonitor() {
        return sProcessorMonitor;
    }

    public static void setExceptionHandler(NavExceptionHandler navExceptionHandler) {
        sExceptionHandler = navExceptionHandler;
    }

    public static void setNavResolver(NavResolver navResolver) {
        sNavResolver = navResolver;
    }

    public static void setTransition(int i, int i2) {
        sTransition = new int[]{i, i2};
    }

    private Nav(Context context) {
        this.mContext = context;
        this.mNavContext = new NavContext(context);
    }

    public static final class DefaultResolver implements NavResolver {
        private DefaultResolver() {
        }

        @Override // com.taobao.android.nav.Nav.NavResolver
        public List<ResolveInfo> queryIntentActivities(PackageManager packageManager, Intent intent, int i) {
            return packageManager.queryIntentActivities(intent, i);
        }

        @Override // com.taobao.android.nav.Nav.NavResolver
        public ResolveInfo resolveActivity(PackageManager packageManager, Intent intent, int i) {
            return packageManager.resolveActivity(intent, i);
        }

        @Override // com.taobao.android.nav.Nav.NavResolver
        public ResolveInfo resolveActivity(PackageManager packageManager, Intent intent, int i, boolean z) {
            return packageManager.resolveActivity(intent, i);
        }
    }

    private boolean isDebug() {
        return (this.mContext.getApplicationInfo().flags & 2) != 0;
    }

    public static void useWelcome(boolean z) {
        sUseWelcome = z;
    }

    public static boolean hasWelcome() {
        return sUseWelcome;
    }

    private String intent2String(@NonNull Intent intent) {
        boolean z;
        StringBuilder sb = new StringBuilder();
        sb.append("Intent { ");
        String action = intent.getAction();
        boolean z2 = false;
        if (action != null) {
            sb.append("act=");
            sb.append(action);
            z = false;
        } else {
            z = true;
        }
        Set<String> categories = intent.getCategories();
        if (categories != null) {
            if (!z) {
                sb.append(' ');
            }
            sb.append("cat=[");
            Iterator<String> it = categories.iterator();
            while (it.hasNext()) {
                sb.append(it.next());
                sb.append(DinamicTokenizer.TokenCMA);
            }
            sb.append("]");
            z = false;
        }
        Uri data = intent.getData();
        if (data != null) {
            if (!z) {
                sb.append(' ');
            }
            sb.append("dat=");
            sb.append(data);
            z = false;
        }
        String type = intent.getType();
        if (type != null) {
            if (!z) {
                sb.append(' ');
            }
            sb.append("typ=");
            sb.append(type);
            z = false;
        }
        int flags = intent.getFlags();
        if (flags != 0) {
            if (!z) {
                sb.append(' ');
            }
            sb.append("flg=0x");
            sb.append(Integer.toHexString(flags));
            z = false;
        }
        String str = intent.getPackage();
        if (str != null) {
            if (!z) {
                sb.append(' ');
            }
            sb.append("pkg=");
            sb.append(str);
        } else {
            z2 = z;
        }
        ComponentName component = intent.getComponent();
        if (component != null) {
            if (!z2) {
                sb.append(' ');
            }
            sb.append("cmp=");
            sb.append(component.flattenToShortString());
        }
        sb.append(" }");
        return sb.toString();
    }

    public static void initSwitch(Context context) {
        NavSwitch.initSwitch(context);
    }
}
