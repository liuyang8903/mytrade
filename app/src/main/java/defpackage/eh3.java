package defpackage;

import android.os.Bundle;
import android.os.IInterface;
import com.google.android.gms.internal.measurement.zzcl;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public interface eh3 extends IInterface {
    void beginAdUnitExposure(String str, long j);

    void clearConditionalUserProperty(String str, String str2, Bundle bundle);

    void clearMeasurementEnabled(long j);

    void endAdUnitExposure(String str, long j);

    void generateEventId(hh3 hh3Var);

    void getAppInstanceId(hh3 hh3Var);

    void getCachedAppInstanceId(hh3 hh3Var);

    void getConditionalUserProperties(String str, String str2, hh3 hh3Var);

    void getCurrentScreenClass(hh3 hh3Var);

    void getCurrentScreenName(hh3 hh3Var);

    void getGmpAppId(hh3 hh3Var);

    void getMaxUserProperties(String str, hh3 hh3Var);

    void getTestFlag(hh3 hh3Var, int i);

    void getUserProperties(String str, String str2, boolean z, hh3 hh3Var);

    void initForTests(Map map);

    void initialize(ix0 ix0Var, zzcl zzclVar, long j);

    void isDataCollectionEnabled(hh3 hh3Var);

    void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j);

    void logEventAndBundle(String str, String str2, Bundle bundle, hh3 hh3Var, long j);

    void logHealthData(int i, String str, ix0 ix0Var, ix0 ix0Var2, ix0 ix0Var3);

    void onActivityCreated(ix0 ix0Var, Bundle bundle, long j);

    void onActivityDestroyed(ix0 ix0Var, long j);

    void onActivityPaused(ix0 ix0Var, long j);

    void onActivityResumed(ix0 ix0Var, long j);

    void onActivitySaveInstanceState(ix0 ix0Var, hh3 hh3Var, long j);

    void onActivityStarted(ix0 ix0Var, long j);

    void onActivityStopped(ix0 ix0Var, long j);

    void performAction(Bundle bundle, hh3 hh3Var, long j);

    void registerOnMeasurementEventListener(jh3 jh3Var);

    void resetAnalyticsData(long j);

    void setConditionalUserProperty(Bundle bundle, long j);

    void setConsent(Bundle bundle, long j);

    void setConsentThirdParty(Bundle bundle, long j);

    void setCurrentScreen(ix0 ix0Var, String str, String str2, long j);

    void setDataCollectionEnabled(boolean z);

    void setDefaultEventParameters(Bundle bundle);

    void setEventInterceptor(jh3 jh3Var);

    void setInstanceIdProvider(lh3 lh3Var);

    void setMeasurementEnabled(boolean z, long j);

    void setMinimumSessionDuration(long j);

    void setSessionTimeoutDuration(long j);

    void setUserId(String str, long j);

    void setUserProperty(String str, String str2, ix0 ix0Var, boolean z, long j);

    void unregisterOnMeasurementEventListener(jh3 jh3Var);
}
