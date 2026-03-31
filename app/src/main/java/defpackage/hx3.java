package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.measurement.zzcl;
import defpackage.u11;
import java.util.HashMap;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class hx3 extends ew3 implements ix3 {
    public hx3() {
        super("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    public static ix3 asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
        return queryLocalInterface instanceof ix3 ? (ix3) queryLocalInterface : new gx3(iBinder);
    }

    @Override // defpackage.ew3
    protected final boolean e(int i, Parcel parcel, Parcel parcel2, int i2) {
        lx3 lx3Var = null;
        lx3 lx3Var2 = null;
        lx3 lx3Var3 = null;
        nx3 nx3Var = null;
        nx3 nx3Var2 = null;
        nx3 nx3Var3 = null;
        lx3 lx3Var4 = null;
        lx3 lx3Var5 = null;
        lx3 lx3Var6 = null;
        lx3 lx3Var7 = null;
        lx3 lx3Var8 = null;
        lx3 lx3Var9 = null;
        px3 px3Var = null;
        lx3 lx3Var10 = null;
        lx3 lx3Var11 = null;
        lx3 lx3Var12 = null;
        lx3 lx3Var13 = null;
        lx3 lx3Var14 = null;
        switch (i) {
            case 1:
                u11 g = u11.a.g(parcel.readStrongBinder());
                zzcl zzclVar = (zzcl) fw3.a(parcel, zzcl.CREATOR);
                long readLong = parcel.readLong();
                fw3.c(parcel);
                initialize(g, zzclVar, readLong);
                break;
            case 2:
                String readString = parcel.readString();
                String readString2 = parcel.readString();
                Bundle bundle = (Bundle) fw3.a(parcel, Bundle.CREATOR);
                boolean g2 = fw3.g(parcel);
                boolean g3 = fw3.g(parcel);
                long readLong2 = parcel.readLong();
                fw3.c(parcel);
                logEvent(readString, readString2, bundle, g2, g3, readLong2);
                break;
            case 3:
                String readString3 = parcel.readString();
                String readString4 = parcel.readString();
                Bundle bundle2 = (Bundle) fw3.a(parcel, Bundle.CREATOR);
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    lx3Var = queryLocalInterface instanceof lx3 ? (lx3) queryLocalInterface : new jx3(readStrongBinder);
                }
                long readLong3 = parcel.readLong();
                fw3.c(parcel);
                logEventAndBundle(readString3, readString4, bundle2, lx3Var, readLong3);
                break;
            case 4:
                String readString5 = parcel.readString();
                String readString6 = parcel.readString();
                u11 g4 = u11.a.g(parcel.readStrongBinder());
                boolean g5 = fw3.g(parcel);
                long readLong4 = parcel.readLong();
                fw3.c(parcel);
                setUserProperty(readString5, readString6, g4, g5, readLong4);
                break;
            case 5:
                String readString7 = parcel.readString();
                String readString8 = parcel.readString();
                boolean g6 = fw3.g(parcel);
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    lx3Var14 = queryLocalInterface2 instanceof lx3 ? (lx3) queryLocalInterface2 : new jx3(readStrongBinder2);
                }
                fw3.c(parcel);
                getUserProperties(readString7, readString8, g6, lx3Var14);
                break;
            case 6:
                String readString9 = parcel.readString();
                IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (readStrongBinder3 != null) {
                    IInterface queryLocalInterface3 = readStrongBinder3.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    lx3Var13 = queryLocalInterface3 instanceof lx3 ? (lx3) queryLocalInterface3 : new jx3(readStrongBinder3);
                }
                fw3.c(parcel);
                getMaxUserProperties(readString9, lx3Var13);
                break;
            case 7:
                String readString10 = parcel.readString();
                long readLong5 = parcel.readLong();
                fw3.c(parcel);
                setUserId(readString10, readLong5);
                break;
            case 8:
                Bundle bundle3 = (Bundle) fw3.a(parcel, Bundle.CREATOR);
                long readLong6 = parcel.readLong();
                fw3.c(parcel);
                setConditionalUserProperty(bundle3, readLong6);
                break;
            case 9:
                String readString11 = parcel.readString();
                String readString12 = parcel.readString();
                Bundle bundle4 = (Bundle) fw3.a(parcel, Bundle.CREATOR);
                fw3.c(parcel);
                clearConditionalUserProperty(readString11, readString12, bundle4);
                break;
            case 10:
                String readString13 = parcel.readString();
                String readString14 = parcel.readString();
                IBinder readStrongBinder4 = parcel.readStrongBinder();
                if (readStrongBinder4 != null) {
                    IInterface queryLocalInterface4 = readStrongBinder4.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    lx3Var12 = queryLocalInterface4 instanceof lx3 ? (lx3) queryLocalInterface4 : new jx3(readStrongBinder4);
                }
                fw3.c(parcel);
                getConditionalUserProperties(readString13, readString14, lx3Var12);
                break;
            case 11:
                boolean g7 = fw3.g(parcel);
                long readLong7 = parcel.readLong();
                fw3.c(parcel);
                setMeasurementEnabled(g7, readLong7);
                break;
            case 12:
                long readLong8 = parcel.readLong();
                fw3.c(parcel);
                resetAnalyticsData(readLong8);
                break;
            case 13:
                long readLong9 = parcel.readLong();
                fw3.c(parcel);
                setMinimumSessionDuration(readLong9);
                break;
            case 14:
                long readLong10 = parcel.readLong();
                fw3.c(parcel);
                setSessionTimeoutDuration(readLong10);
                break;
            case 15:
                u11 g8 = u11.a.g(parcel.readStrongBinder());
                String readString15 = parcel.readString();
                String readString16 = parcel.readString();
                long readLong11 = parcel.readLong();
                fw3.c(parcel);
                setCurrentScreen(g8, readString15, readString16, readLong11);
                break;
            case 16:
                IBinder readStrongBinder5 = parcel.readStrongBinder();
                if (readStrongBinder5 != null) {
                    IInterface queryLocalInterface5 = readStrongBinder5.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    lx3Var11 = queryLocalInterface5 instanceof lx3 ? (lx3) queryLocalInterface5 : new jx3(readStrongBinder5);
                }
                fw3.c(parcel);
                getCurrentScreenName(lx3Var11);
                break;
            case 17:
                IBinder readStrongBinder6 = parcel.readStrongBinder();
                if (readStrongBinder6 != null) {
                    IInterface queryLocalInterface6 = readStrongBinder6.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    lx3Var10 = queryLocalInterface6 instanceof lx3 ? (lx3) queryLocalInterface6 : new jx3(readStrongBinder6);
                }
                fw3.c(parcel);
                getCurrentScreenClass(lx3Var10);
                break;
            case 18:
                IBinder readStrongBinder7 = parcel.readStrongBinder();
                if (readStrongBinder7 != null) {
                    IInterface queryLocalInterface7 = readStrongBinder7.queryLocalInterface("com.google.android.gms.measurement.api.internal.IStringProvider");
                    px3Var = queryLocalInterface7 instanceof px3 ? (px3) queryLocalInterface7 : new ox3(readStrongBinder7);
                }
                fw3.c(parcel);
                setInstanceIdProvider(px3Var);
                break;
            case 19:
                IBinder readStrongBinder8 = parcel.readStrongBinder();
                if (readStrongBinder8 != null) {
                    IInterface queryLocalInterface8 = readStrongBinder8.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    lx3Var9 = queryLocalInterface8 instanceof lx3 ? (lx3) queryLocalInterface8 : new jx3(readStrongBinder8);
                }
                fw3.c(parcel);
                getCachedAppInstanceId(lx3Var9);
                break;
            case 20:
                IBinder readStrongBinder9 = parcel.readStrongBinder();
                if (readStrongBinder9 != null) {
                    IInterface queryLocalInterface9 = readStrongBinder9.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    lx3Var8 = queryLocalInterface9 instanceof lx3 ? (lx3) queryLocalInterface9 : new jx3(readStrongBinder9);
                }
                fw3.c(parcel);
                getAppInstanceId(lx3Var8);
                break;
            case 21:
                IBinder readStrongBinder10 = parcel.readStrongBinder();
                if (readStrongBinder10 != null) {
                    IInterface queryLocalInterface10 = readStrongBinder10.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    lx3Var7 = queryLocalInterface10 instanceof lx3 ? (lx3) queryLocalInterface10 : new jx3(readStrongBinder10);
                }
                fw3.c(parcel);
                getGmpAppId(lx3Var7);
                break;
            case 22:
                IBinder readStrongBinder11 = parcel.readStrongBinder();
                if (readStrongBinder11 != null) {
                    IInterface queryLocalInterface11 = readStrongBinder11.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    lx3Var6 = queryLocalInterface11 instanceof lx3 ? (lx3) queryLocalInterface11 : new jx3(readStrongBinder11);
                }
                fw3.c(parcel);
                generateEventId(lx3Var6);
                break;
            case 23:
                String readString17 = parcel.readString();
                long readLong12 = parcel.readLong();
                fw3.c(parcel);
                beginAdUnitExposure(readString17, readLong12);
                break;
            case 24:
                String readString18 = parcel.readString();
                long readLong13 = parcel.readLong();
                fw3.c(parcel);
                endAdUnitExposure(readString18, readLong13);
                break;
            case 25:
                u11 g9 = u11.a.g(parcel.readStrongBinder());
                long readLong14 = parcel.readLong();
                fw3.c(parcel);
                onActivityStarted(g9, readLong14);
                break;
            case 26:
                u11 g10 = u11.a.g(parcel.readStrongBinder());
                long readLong15 = parcel.readLong();
                fw3.c(parcel);
                onActivityStopped(g10, readLong15);
                break;
            case 27:
                u11 g11 = u11.a.g(parcel.readStrongBinder());
                Bundle bundle5 = (Bundle) fw3.a(parcel, Bundle.CREATOR);
                long readLong16 = parcel.readLong();
                fw3.c(parcel);
                onActivityCreated(g11, bundle5, readLong16);
                break;
            case 28:
                u11 g12 = u11.a.g(parcel.readStrongBinder());
                long readLong17 = parcel.readLong();
                fw3.c(parcel);
                onActivityDestroyed(g12, readLong17);
                break;
            case 29:
                u11 g13 = u11.a.g(parcel.readStrongBinder());
                long readLong18 = parcel.readLong();
                fw3.c(parcel);
                onActivityPaused(g13, readLong18);
                break;
            case 30:
                u11 g14 = u11.a.g(parcel.readStrongBinder());
                long readLong19 = parcel.readLong();
                fw3.c(parcel);
                onActivityResumed(g14, readLong19);
                break;
            case 31:
                u11 g15 = u11.a.g(parcel.readStrongBinder());
                IBinder readStrongBinder12 = parcel.readStrongBinder();
                if (readStrongBinder12 != null) {
                    IInterface queryLocalInterface12 = readStrongBinder12.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    lx3Var5 = queryLocalInterface12 instanceof lx3 ? (lx3) queryLocalInterface12 : new jx3(readStrongBinder12);
                }
                long readLong20 = parcel.readLong();
                fw3.c(parcel);
                onActivitySaveInstanceState(g15, lx3Var5, readLong20);
                break;
            case 32:
                Bundle bundle6 = (Bundle) fw3.a(parcel, Bundle.CREATOR);
                IBinder readStrongBinder13 = parcel.readStrongBinder();
                if (readStrongBinder13 != null) {
                    IInterface queryLocalInterface13 = readStrongBinder13.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    lx3Var4 = queryLocalInterface13 instanceof lx3 ? (lx3) queryLocalInterface13 : new jx3(readStrongBinder13);
                }
                long readLong21 = parcel.readLong();
                fw3.c(parcel);
                performAction(bundle6, lx3Var4, readLong21);
                break;
            case 33:
                int readInt = parcel.readInt();
                String readString19 = parcel.readString();
                u11 g16 = u11.a.g(parcel.readStrongBinder());
                u11 g17 = u11.a.g(parcel.readStrongBinder());
                u11 g18 = u11.a.g(parcel.readStrongBinder());
                fw3.c(parcel);
                logHealthData(readInt, readString19, g16, g17, g18);
                break;
            case 34:
                IBinder readStrongBinder14 = parcel.readStrongBinder();
                if (readStrongBinder14 != null) {
                    IInterface queryLocalInterface14 = readStrongBinder14.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    nx3Var3 = queryLocalInterface14 instanceof nx3 ? (nx3) queryLocalInterface14 : new mx3(readStrongBinder14);
                }
                fw3.c(parcel);
                setEventInterceptor(nx3Var3);
                break;
            case 35:
                IBinder readStrongBinder15 = parcel.readStrongBinder();
                if (readStrongBinder15 != null) {
                    IInterface queryLocalInterface15 = readStrongBinder15.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    nx3Var2 = queryLocalInterface15 instanceof nx3 ? (nx3) queryLocalInterface15 : new mx3(readStrongBinder15);
                }
                fw3.c(parcel);
                registerOnMeasurementEventListener(nx3Var2);
                break;
            case 36:
                IBinder readStrongBinder16 = parcel.readStrongBinder();
                if (readStrongBinder16 != null) {
                    IInterface queryLocalInterface16 = readStrongBinder16.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    nx3Var = queryLocalInterface16 instanceof nx3 ? (nx3) queryLocalInterface16 : new mx3(readStrongBinder16);
                }
                fw3.c(parcel);
                unregisterOnMeasurementEventListener(nx3Var);
                break;
            case 37:
                HashMap b = fw3.b(parcel);
                fw3.c(parcel);
                initForTests(b);
                break;
            case 38:
                IBinder readStrongBinder17 = parcel.readStrongBinder();
                if (readStrongBinder17 != null) {
                    IInterface queryLocalInterface17 = readStrongBinder17.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    lx3Var3 = queryLocalInterface17 instanceof lx3 ? (lx3) queryLocalInterface17 : new jx3(readStrongBinder17);
                }
                int readInt2 = parcel.readInt();
                fw3.c(parcel);
                getTestFlag(lx3Var3, readInt2);
                break;
            case 39:
                boolean g19 = fw3.g(parcel);
                fw3.c(parcel);
                setDataCollectionEnabled(g19);
                break;
            case 40:
                IBinder readStrongBinder18 = parcel.readStrongBinder();
                if (readStrongBinder18 != null) {
                    IInterface queryLocalInterface18 = readStrongBinder18.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    lx3Var2 = queryLocalInterface18 instanceof lx3 ? (lx3) queryLocalInterface18 : new jx3(readStrongBinder18);
                }
                fw3.c(parcel);
                isDataCollectionEnabled(lx3Var2);
                break;
            case 41:
            default:
                return false;
            case 42:
                Bundle bundle7 = (Bundle) fw3.a(parcel, Bundle.CREATOR);
                fw3.c(parcel);
                setDefaultEventParameters(bundle7);
                break;
            case 43:
                long readLong22 = parcel.readLong();
                fw3.c(parcel);
                clearMeasurementEnabled(readLong22);
                break;
            case 44:
                Bundle bundle8 = (Bundle) fw3.a(parcel, Bundle.CREATOR);
                long readLong23 = parcel.readLong();
                fw3.c(parcel);
                setConsent(bundle8, readLong23);
                break;
            case 45:
                Bundle bundle9 = (Bundle) fw3.a(parcel, Bundle.CREATOR);
                long readLong24 = parcel.readLong();
                fw3.c(parcel);
                setConsentThirdParty(bundle9, readLong24);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
