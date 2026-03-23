package defpackage;

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class dg3 extends ag3 implements eg3 {
    public static eg3 g(IBinder iBinder) {
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
        return queryLocalInterface instanceof eg3 ? (eg3) queryLocalInterface : new cg3(iBinder);
    }
}
