package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.measurement.zzcl;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class gx3 extends dw3 implements ix3 {
    gx3(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    @Override // defpackage.ix3
    public final void beginAdUnitExposure(String str, long j) {
        Parcel e = e();
        e.writeString(str);
        e.writeLong(j);
        h(23, e);
    }

    @Override // defpackage.ix3
    public final void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        Parcel e = e();
        e.writeString(str);
        e.writeString(str2);
        fw3.e(e, bundle);
        h(9, e);
    }

    @Override // defpackage.ix3
    public final void endAdUnitExposure(String str, long j) {
        Parcel e = e();
        e.writeString(str);
        e.writeLong(j);
        h(24, e);
    }

    @Override // defpackage.ix3
    public final void generateEventId(lx3 lx3Var) {
        Parcel e = e();
        fw3.f(e, lx3Var);
        h(22, e);
    }

    @Override // defpackage.ix3
    public final void getCachedAppInstanceId(lx3 lx3Var) {
        Parcel e = e();
        fw3.f(e, lx3Var);
        h(19, e);
    }

    @Override // defpackage.ix3
    public final void getConditionalUserProperties(String str, String str2, lx3 lx3Var) {
        Parcel e = e();
        e.writeString(str);
        e.writeString(str2);
        fw3.f(e, lx3Var);
        h(10, e);
    }

    @Override // defpackage.ix3
    public final void getCurrentScreenClass(lx3 lx3Var) {
        Parcel e = e();
        fw3.f(e, lx3Var);
        h(17, e);
    }

    @Override // defpackage.ix3
    public final void getCurrentScreenName(lx3 lx3Var) {
        Parcel e = e();
        fw3.f(e, lx3Var);
        h(16, e);
    }

    @Override // defpackage.ix3
    public final void getGmpAppId(lx3 lx3Var) {
        Parcel e = e();
        fw3.f(e, lx3Var);
        h(21, e);
    }

    @Override // defpackage.ix3
    public final void getMaxUserProperties(String str, lx3 lx3Var) {
        Parcel e = e();
        e.writeString(str);
        fw3.f(e, lx3Var);
        h(6, e);
    }

    @Override // defpackage.ix3
    public final void getUserProperties(String str, String str2, boolean z, lx3 lx3Var) {
        Parcel e = e();
        e.writeString(str);
        e.writeString(str2);
        fw3.d(e, z);
        fw3.f(e, lx3Var);
        h(5, e);
    }

    @Override // defpackage.ix3
    public final void initialize(u11 u11Var, zzcl zzclVar, long j) {
        Parcel e = e();
        fw3.f(e, u11Var);
        fw3.e(e, zzclVar);
        e.writeLong(j);
        h(1, e);
    }

    @Override // defpackage.ix3
    public final void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) {
        Parcel e = e();
        e.writeString(str);
        e.writeString(str2);
        fw3.e(e, bundle);
        fw3.d(e, z);
        fw3.d(e, z2);
        e.writeLong(j);
        h(2, e);
    }

    @Override // defpackage.ix3
    public final void logHealthData(int i, String str, u11 u11Var, u11 u11Var2, u11 u11Var3) {
        Parcel e = e();
        e.writeInt(5);
        e.writeString(str);
        fw3.f(e, u11Var);
        fw3.f(e, u11Var2);
        fw3.f(e, u11Var3);
        h(33, e);
    }

    @Override // defpackage.ix3
    public final void onActivityCreated(u11 u11Var, Bundle bundle, long j) {
        Parcel e = e();
        fw3.f(e, u11Var);
        fw3.e(e, bundle);
        e.writeLong(j);
        h(27, e);
    }

    @Override // defpackage.ix3
    public final void onActivityDestroyed(u11 u11Var, long j) {
        Parcel e = e();
        fw3.f(e, u11Var);
        e.writeLong(j);
        h(28, e);
    }

    @Override // defpackage.ix3
    public final void onActivityPaused(u11 u11Var, long j) {
        Parcel e = e();
        fw3.f(e, u11Var);
        e.writeLong(j);
        h(29, e);
    }

    @Override // defpackage.ix3
    public final void onActivityResumed(u11 u11Var, long j) {
        Parcel e = e();
        fw3.f(e, u11Var);
        e.writeLong(j);
        h(30, e);
    }

    @Override // defpackage.ix3
    public final void onActivitySaveInstanceState(u11 u11Var, lx3 lx3Var, long j) {
        Parcel e = e();
        fw3.f(e, u11Var);
        fw3.f(e, lx3Var);
        e.writeLong(j);
        h(31, e);
    }

    @Override // defpackage.ix3
    public final void onActivityStarted(u11 u11Var, long j) {
        Parcel e = e();
        fw3.f(e, u11Var);
        e.writeLong(j);
        h(25, e);
    }

    @Override // defpackage.ix3
    public final void onActivityStopped(u11 u11Var, long j) {
        Parcel e = e();
        fw3.f(e, u11Var);
        e.writeLong(j);
        h(26, e);
    }

    @Override // defpackage.ix3
    public final void setConditionalUserProperty(Bundle bundle, long j) {
        Parcel e = e();
        fw3.e(e, bundle);
        e.writeLong(j);
        h(8, e);
    }

    @Override // defpackage.ix3
    public final void setCurrentScreen(u11 u11Var, String str, String str2, long j) {
        Parcel e = e();
        fw3.f(e, u11Var);
        e.writeString(str);
        e.writeString(str2);
        e.writeLong(j);
        h(15, e);
    }

    @Override // defpackage.ix3
    public final void setDataCollectionEnabled(boolean z) {
        Parcel e = e();
        fw3.d(e, z);
        h(39, e);
    }

    @Override // defpackage.ix3
    public final void setUserProperty(String str, String str2, u11 u11Var, boolean z, long j) {
        Parcel e = e();
        e.writeString(str);
        e.writeString(str2);
        fw3.f(e, u11Var);
        fw3.d(e, z);
        e.writeLong(j);
        h(4, e);
    }
}
