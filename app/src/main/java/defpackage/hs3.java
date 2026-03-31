package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.common.zzo;
import com.google.android.gms.common.zzq;
import com.google.android.gms.common.zzs;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class hs3 extends xq3 implements os3 {
    hs3(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IGoogleCertificatesApi");
    }

    @Override // defpackage.os3
    public final zzq D(zzo zzoVar) {
        Parcel g = g();
        cx3.c(g, zzoVar);
        Parcel e = e(6, g);
        zzq zzqVar = (zzq) cx3.a(e, zzq.CREATOR);
        e.recycle();
        return zzqVar;
    }

    @Override // defpackage.os3
    public final zzq J(zzo zzoVar) {
        Parcel g = g();
        cx3.c(g, zzoVar);
        Parcel e = e(8, g);
        zzq zzqVar = (zzq) cx3.a(e, zzq.CREATOR);
        e.recycle();
        return zzqVar;
    }

    @Override // defpackage.os3
    public final boolean f() {
        Parcel e = e(7, g());
        boolean e2 = cx3.e(e);
        e.recycle();
        return e2;
    }

    @Override // defpackage.os3
    public final boolean u(zzs zzsVar, u11 u11Var) {
        Parcel g = g();
        cx3.c(g, zzsVar);
        cx3.d(g, u11Var);
        Parcel e = e(5, g);
        boolean e2 = cx3.e(e);
        e.recycle();
        return e2;
    }
}
