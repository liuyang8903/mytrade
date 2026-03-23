package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.common.zzo;
import com.google.android.gms.common.zzq;
import com.google.android.gms.common.zzs;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class dc3 extends ta3 implements kc3 {
    dc3(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IGoogleCertificatesApi");
    }

    @Override // defpackage.kc3
    public final zzq D(zzo zzoVar) {
        Parcel g = g();
        yg3.c(g, zzoVar);
        Parcel e = e(6, g);
        zzq zzqVar = (zzq) yg3.a(e, zzq.CREATOR);
        e.recycle();
        return zzqVar;
    }

    @Override // defpackage.kc3
    public final zzq J(zzo zzoVar) {
        Parcel g = g();
        yg3.c(g, zzoVar);
        Parcel e = e(8, g);
        zzq zzqVar = (zzq) yg3.a(e, zzq.CREATOR);
        e.recycle();
        return zzqVar;
    }

    @Override // defpackage.kc3
    public final boolean f() {
        Parcel e = e(7, g());
        boolean e2 = yg3.e(e);
        e.recycle();
        return e2;
    }

    @Override // defpackage.kc3
    public final boolean u(zzs zzsVar, ix0 ix0Var) {
        Parcel g = g();
        yg3.c(g, zzsVar);
        yg3.d(g, ix0Var);
        Parcel e = e(5, g);
        boolean e2 = yg3.e(e);
        e.recycle();
        return e2;
    }
}
