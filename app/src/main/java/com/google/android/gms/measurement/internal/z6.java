package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import defpackage.jz3;
import defpackage.lx3;
import defpackage.x42;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class z6 implements Runnable {
    final /* synthetic */ String m;
    final /* synthetic */ String n;
    final /* synthetic */ zzq o;
    final /* synthetic */ boolean p;
    final /* synthetic */ lx3 q;
    final /* synthetic */ y7 r;

    z6(y7 y7Var, String str, String str2, zzq zzqVar, boolean z, lx3 lx3Var) {
        this.r = y7Var;
        this.m = str;
        this.n = str2;
        this.o = zzqVar;
        this.p = z;
        this.q = lx3Var;
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x009b: MOVE (r0 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]) (LINE:156), block:B:44:0x009a */
    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle;
        RemoteException e;
        Bundle bundle2;
        jz3 jz3Var;
        Bundle bundle3 = new Bundle();
        try {
            try {
                y7 y7Var = this.r;
                jz3Var = y7Var.d;
                if (jz3Var == null) {
                    y7Var.a.b().r().c("Failed to get user properties; not connected to service", this.m, this.n);
                    this.r.a.N().F(this.q, bundle3);
                    return;
                }
                x42.l(this.o);
                List<zzlc> O = jz3Var.O(this.m, this.n, this.p, this.o);
                bundle = new Bundle();
                if (O != null) {
                    for (zzlc zzlcVar : O) {
                        String str = zzlcVar.q;
                        if (str != null) {
                            bundle.putString(zzlcVar.n, str);
                        } else {
                            Long l = zzlcVar.p;
                            if (l != null) {
                                bundle.putLong(zzlcVar.n, l.longValue());
                            } else {
                                Double d = zzlcVar.s;
                                if (d != null) {
                                    bundle.putDouble(zzlcVar.n, d.doubleValue());
                                }
                            }
                        }
                    }
                }
                try {
                    this.r.E();
                    this.r.a.N().F(this.q, bundle);
                } catch (RemoteException e2) {
                    e = e2;
                    this.r.a.b().r().c("Failed to get user properties; remote exception", this.m, e);
                    this.r.a.N().F(this.q, bundle);
                }
            } catch (RemoteException e3) {
                bundle = bundle3;
                e = e3;
            } catch (Throwable th) {
                th = th;
                this.r.a.N().F(this.q, bundle3);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            bundle3 = bundle2;
            this.r.a.N().F(this.q, bundle3);
            throw th;
        }
    }
}
