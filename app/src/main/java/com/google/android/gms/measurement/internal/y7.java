package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Pair;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.e50;
import defpackage.fj3;
import defpackage.hh3;
import defpackage.kw1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class y7 extends u3 {
    private final x7 c;
    private fj3 d;
    private volatile Boolean e;
    private final n f;
    private final p8 g;
    private final List h;
    private final n i;

    protected y7(n4 n4Var) {
        super(n4Var);
        this.h = new ArrayList();
        this.g = new p8(n4Var.c());
        this.c = new x7(this);
        this.f = new i7(this, n4Var);
        this.i = new k7(this, n4Var);
    }

    private final zzq C(boolean z) {
        Pair a;
        this.a.d();
        b3 B = this.a.B();
        String str = null;
        if (z) {
            j3 b = this.a.b();
            if (b.a.F().d != null && (a = b.a.F().d.a()) != null && a != x3.x) {
                str = String.valueOf(a.second) + ":" + ((String) a.first);
            }
        }
        return B.q(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D() {
        h();
        this.a.b().v().b("Processing queued up service tasks", Integer.valueOf(this.h.size()));
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            try {
                ((Runnable) it.next()).run();
            } catch (RuntimeException e) {
                this.a.b().r().b("Task exception while flushing queue", e);
            }
        }
        this.h.clear();
        this.i.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E() {
        h();
        this.g.b();
        n nVar = this.f;
        this.a.z();
        nVar.d(((Long) z2.K.a(null)).longValue());
    }

    private final void F(Runnable runnable) {
        h();
        if (z()) {
            runnable.run();
            return;
        }
        int size = this.h.size();
        this.a.z();
        if (size >= 1000) {
            this.a.b().r().a("Discarding data. Max runnable queue size reached");
            return;
        }
        this.h.add(runnable);
        this.i.d(60000L);
        P();
    }

    private final boolean G() {
        this.a.d();
        return true;
    }

    static /* bridge */ /* synthetic */ void M(y7 y7Var, ComponentName componentName) {
        y7Var.h();
        if (y7Var.d != null) {
            y7Var.d = null;
            y7Var.a.b().v().b("Disconnected from device MeasurementService", componentName);
            y7Var.h();
            y7Var.P();
        }
    }

    final boolean A() {
        h();
        i();
        return !B() || this.a.N().o0() >= ((Integer) z2.h0.a(null)).intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x012c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final boolean B() {
        /*
            Method dump skipped, instructions count: 337
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.y7.B():boolean");
    }

    final Boolean J() {
        return this.e;
    }

    protected final void O() {
        h();
        i();
        zzq C = C(true);
        this.a.C().r();
        F(new e7(this, C));
    }

    final void P() {
        h();
        i();
        if (z()) {
            return;
        }
        if (B()) {
            this.c.c();
            return;
        }
        if (this.a.z().G()) {
            return;
        }
        this.a.d();
        List<ResolveInfo> queryIntentServices = this.a.f().getPackageManager().queryIntentServices(new Intent().setClassName(this.a.f(), "com.google.android.gms.measurement.AppMeasurementService"), 65536);
        if (queryIntentServices == null || queryIntentServices.isEmpty()) {
            this.a.b().r().a("Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest");
            return;
        }
        Intent intent = new Intent("com.google.android.gms.measurement.START");
        Context f = this.a.f();
        this.a.d();
        intent.setComponent(new ComponentName(f, "com.google.android.gms.measurement.AppMeasurementService"));
        this.c.b(intent);
    }

    public final void Q() {
        h();
        i();
        this.c.d();
        try {
            e50.b().c(this.a.f(), this.c);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        this.d = null;
    }

    public final void R(hh3 hh3Var) {
        h();
        i();
        F(new d7(this, C(false), hh3Var));
    }

    public final void S(AtomicReference atomicReference) {
        h();
        i();
        F(new c7(this, atomicReference, C(false)));
    }

    protected final void T(hh3 hh3Var, String str, String str2) {
        h();
        i();
        F(new q7(this, str, str2, C(false), hh3Var));
    }

    protected final void U(AtomicReference atomicReference, String str, String str2, String str3) {
        h();
        i();
        F(new p7(this, atomicReference, null, str2, str3, C(false)));
    }

    protected final void V(hh3 hh3Var, String str, String str2, boolean z) {
        h();
        i();
        F(new z6(this, str, str2, C(false), z, hh3Var));
    }

    protected final void W(AtomicReference atomicReference, String str, String str2, String str3, boolean z) {
        h();
        i();
        F(new r7(this, atomicReference, null, str2, str3, C(false), z));
    }

    @Override // com.google.android.gms.measurement.internal.u3
    protected final boolean n() {
        return false;
    }

    protected final void o(zzaw zzawVar, String str) {
        kw1.l(zzawVar);
        h();
        i();
        G();
        F(new n7(this, true, C(true), this.a.C().v(zzawVar), zzawVar, str));
    }

    public final void p(hh3 hh3Var, zzaw zzawVar, String str) {
        h();
        i();
        if (this.a.N().p0(com.google.android.gms.common.d.a) == 0) {
            F(new j7(this, zzawVar, str, hh3Var));
        } else {
            this.a.b().w().a("Not bundling data. Service unavailable or out of date");
            this.a.N().G(hh3Var, new byte[0]);
        }
    }

    protected final void q() {
        h();
        i();
        zzq C = C(false);
        G();
        this.a.C().q();
        F(new b7(this, C));
    }

    final void r(fj3 fj3Var, AbstractSafeParcelable abstractSafeParcelable, zzq zzqVar) {
        int i;
        h();
        i();
        G();
        this.a.z();
        int i2 = 0;
        int i3 = 100;
        while (i2 < 1001 && i3 == 100) {
            ArrayList arrayList = new ArrayList();
            List p = this.a.C().p(100);
            if (p != null) {
                arrayList.addAll(p);
                i = p.size();
            } else {
                i = 0;
            }
            if (abstractSafeParcelable != null && i < 100) {
                arrayList.add(abstractSafeParcelable);
            }
            int size = arrayList.size();
            for (int i4 = 0; i4 < size; i4++) {
                AbstractSafeParcelable abstractSafeParcelable2 = (AbstractSafeParcelable) arrayList.get(i4);
                if (abstractSafeParcelable2 instanceof zzaw) {
                    try {
                        fj3Var.E((zzaw) abstractSafeParcelable2, zzqVar);
                    } catch (RemoteException e) {
                        this.a.b().r().b("Failed to send event to the service", e);
                    }
                } else if (abstractSafeParcelable2 instanceof zzlc) {
                    try {
                        fj3Var.L((zzlc) abstractSafeParcelable2, zzqVar);
                    } catch (RemoteException e2) {
                        this.a.b().r().b("Failed to send user property to the service", e2);
                    }
                } else if (abstractSafeParcelable2 instanceof zzac) {
                    try {
                        fj3Var.R((zzac) abstractSafeParcelable2, zzqVar);
                    } catch (RemoteException e3) {
                        this.a.b().r().b("Failed to send conditional user property to the service", e3);
                    }
                } else {
                    this.a.b().r().a("Discarding data. Unrecognized parcel type.");
                }
            }
            i2++;
            i3 = i;
        }
    }

    protected final void s(zzac zzacVar) {
        kw1.l(zzacVar);
        h();
        i();
        this.a.d();
        F(new o7(this, true, C(true), this.a.C().u(zzacVar), new zzac(zzacVar), zzacVar));
    }

    protected final void t(boolean z) {
        h();
        i();
        if (z) {
            G();
            this.a.C().q();
        }
        if (A()) {
            F(new m7(this, C(false)));
        }
    }

    protected final void u(r6 r6Var) {
        h();
        i();
        F(new g7(this, r6Var));
    }

    public final void v(Bundle bundle) {
        h();
        i();
        F(new h7(this, C(false), bundle));
    }

    protected final void w() {
        h();
        i();
        F(new l7(this, C(true)));
    }

    protected final void x(fj3 fj3Var) {
        h();
        kw1.l(fj3Var);
        this.d = fj3Var;
        E();
        D();
    }

    protected final void y(zzlc zzlcVar) {
        h();
        i();
        G();
        F(new a7(this, C(true), this.a.C().w(zzlcVar), zzlcVar));
    }

    public final boolean z() {
        h();
        i();
        return this.d != null;
    }
}
