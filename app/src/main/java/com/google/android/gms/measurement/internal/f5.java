package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.sqlite.SQLiteException;
import android.os.Binder;
import android.os.Bundle;
import android.text.TextUtils;
import defpackage.by3;
import defpackage.dx3;
import defpackage.hz3;
import defpackage.k73;
import defpackage.pr3;
import defpackage.w24;
import defpackage.x42;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class f5 extends hz3 {
    private final d9 e;
    private Boolean f;
    private String g;

    public f5(d9 d9Var, String str) {
        x42.l(d9Var);
        this.e = d9Var;
        this.g = null;
    }

    private final void Z(zzq zzqVar, boolean z) {
        x42.l(zzqVar);
        x42.f(zzqVar.m);
        a0(zzqVar.m, false);
        this.e.h0().L(zzqVar.n, zzqVar.C);
    }

    private final void a0(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            this.e.b().r().a("Measurement Service called without app package");
            throw new SecurityException("Measurement Service called without app package");
        }
        if (z) {
            try {
                if (this.f == null) {
                    this.f = Boolean.valueOf("com.google.android.gms".equals(this.g) || k73.a(this.e.f(), Binder.getCallingUid()) || com.google.android.gms.common.e.a(this.e.f()).c(Binder.getCallingUid()));
                }
                if (this.f.booleanValue()) {
                    return;
                }
            } catch (SecurityException e) {
                this.e.b().r().b("Measurement Service called with invalid calling package. appId", j3.z(str));
                throw e;
            }
        }
        if (this.g == null && com.google.android.gms.common.d.j(this.e.f(), Binder.getCallingUid(), str)) {
            this.g = str;
        }
        if (str.equals(this.g)) {
        } else {
            throw new SecurityException(String.format("Unknown calling package name '%s'.", str));
        }
    }

    private final void g(zzaw zzawVar, zzq zzqVar) {
        this.e.e();
        this.e.j(zzawVar, zzqVar);
    }

    @Override // defpackage.jz3
    public final void E(zzaw zzawVar, zzq zzqVar) {
        x42.l(zzawVar);
        Z(zzqVar, false);
        Y(new y4(this, zzawVar, zzqVar));
    }

    @Override // defpackage.jz3
    public final void F(zzq zzqVar) {
        Z(zzqVar, false);
        Y(new d5(this, zzqVar));
    }

    @Override // defpackage.jz3
    public final List G(String str, String str2, zzq zzqVar) {
        Z(zzqVar, false);
        String str3 = zzqVar.m;
        x42.l(str3);
        try {
            return (List) this.e.a().s(new t4(this, str3, str, str2)).get();
        } catch (InterruptedException | ExecutionException e) {
            this.e.b().r().b("Failed to get conditional user properties", e);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // defpackage.jz3
    public final void I(long j, String str, String str2, String str3) {
        Y(new e5(this, str2, str3, str, j));
    }

    @Override // defpackage.jz3
    public final void K(zzaw zzawVar, String str, String str2) {
        x42.l(zzawVar);
        x42.f(str);
        a0(str, true);
        Y(new z4(this, zzawVar, str));
    }

    @Override // defpackage.jz3
    public final void L(zzlc zzlcVar, zzq zzqVar) {
        x42.l(zzlcVar);
        Z(zzqVar, false);
        Y(new b5(this, zzlcVar, zzqVar));
    }

    @Override // defpackage.jz3
    public final void N(zzq zzqVar) {
        x42.f(zzqVar.m);
        x42.l(zzqVar.H);
        x4 x4Var = new x4(this, zzqVar);
        x42.l(x4Var);
        if (this.e.a().C()) {
            x4Var.run();
        } else {
            this.e.a().A(x4Var);
        }
    }

    @Override // defpackage.jz3
    public final List O(String str, String str2, boolean z, zzq zzqVar) {
        Z(zzqVar, false);
        String str3 = zzqVar.m;
        x42.l(str3);
        try {
            List<i9> list = (List) this.e.a().s(new r4(this, str3, str, str2)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (i9 i9Var : list) {
                if (!z && k9.W(i9Var.c)) {
                }
                arrayList.add(new zzlc(i9Var));
            }
            return arrayList;
        } catch (InterruptedException e) {
            e = e;
            this.e.b().r().c("Failed to query user properties. appId", j3.z(zzqVar.m), e);
            return Collections.EMPTY_LIST;
        } catch (ExecutionException e2) {
            e = e2;
            this.e.b().r().c("Failed to query user properties. appId", j3.z(zzqVar.m), e);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // defpackage.jz3
    public final void Q(zzq zzqVar) {
        x42.f(zzqVar.m);
        a0(zzqVar.m, false);
        Y(new v4(this, zzqVar));
    }

    @Override // defpackage.jz3
    public final void R(zzac zzacVar, zzq zzqVar) {
        x42.l(zzacVar);
        x42.l(zzacVar.o);
        Z(zzqVar, false);
        zzac zzacVar2 = new zzac(zzacVar);
        zzacVar2.m = zzqVar.m;
        Y(new p4(this, zzacVar2, zzqVar));
    }

    final void W(zzaw zzawVar, zzq zzqVar) {
        if (!this.e.a0().C(zzqVar.m)) {
            g(zzawVar, zzqVar);
            return;
        }
        this.e.b().v().b("EES config found for", zzqVar.m);
        h4 a0 = this.e.a0();
        String str = zzqVar.m;
        dx3 dx3Var = TextUtils.isEmpty(str) ? null : (dx3) a0.j.c(str);
        if (dx3Var == null) {
            this.e.b().v().b("EES not loaded for", zzqVar.m);
            g(zzawVar, zzqVar);
            return;
        }
        try {
            Map I = this.e.g0().I(zzawVar.n.o0(), true);
            String a = w24.a(zzawVar.m);
            if (a == null) {
                a = zzawVar.m;
            }
            if (dx3Var.e(new pr3(a, zzawVar.p, I))) {
                if (dx3Var.g()) {
                    this.e.b().v().b("EES edited event", zzawVar.m);
                    g(this.e.g0().A(dx3Var.a().b()), zzqVar);
                } else {
                    g(zzawVar, zzqVar);
                }
                if (dx3Var.f()) {
                    for (pr3 pr3Var : dx3Var.a().c()) {
                        this.e.b().v().b("EES logging created event", pr3Var.d());
                        g(this.e.g0().A(pr3Var), zzqVar);
                    }
                    return;
                }
                return;
            }
        } catch (by3 unused) {
            this.e.b().r().c("EES error. appId, eventName", zzqVar.n, zzawVar.m);
        }
        this.e.b().v().b("EES was not applied to event", zzawVar.m);
        g(zzawVar, zzqVar);
    }

    final /* synthetic */ void X(String str, Bundle bundle) {
        k W = this.e.W();
        W.h();
        W.i();
        byte[] m = W.b.g0().B(new p(W.a, "", str, "dep", 0L, 0L, bundle)).m();
        W.a.b().v().c("Saving default event parameters, appId, data size", W.a.D().d(str), Integer.valueOf(m.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("parameters", m);
        try {
            if (W.P().insertWithOnConflict("default_event_params", null, contentValues, 5) == -1) {
                W.a.b().r().b("Failed to insert default event parameters (got -1). appId", j3.z(str));
            }
        } catch (SQLiteException e) {
            W.a.b().r().c("Error storing default event parameters. appId", j3.z(str), e);
        }
    }

    final void Y(Runnable runnable) {
        x42.l(runnable);
        if (this.e.a().C()) {
            runnable.run();
        } else {
            this.e.a().z(runnable);
        }
    }

    final zzaw h(zzaw zzawVar, zzq zzqVar) {
        zzau zzauVar;
        if ("_cmp".equals(zzawVar.m) && (zzauVar = zzawVar.n) != null && zzauVar.m0() != 0) {
            String s0 = zzawVar.n.s0("_cis");
            if ("referrer broadcast".equals(s0) || "referrer API".equals(s0)) {
                this.e.b().u().b("Event has been filtered ", zzawVar.toString());
                return new zzaw("_cmpx", zzawVar.n, zzawVar.o, zzawVar.p);
            }
        }
        return zzawVar;
    }

    @Override // defpackage.jz3
    public final void j(zzq zzqVar) {
        Z(zzqVar, false);
        Y(new w4(this, zzqVar));
    }

    @Override // defpackage.jz3
    public final void l(final Bundle bundle, zzq zzqVar) {
        Z(zzqVar, false);
        final String str = zzqVar.m;
        x42.l(str);
        Y(new Runnable() { // from class: com.google.android.gms.measurement.internal.o4
            @Override // java.lang.Runnable
            public final void run() {
                f5.this.X(str, bundle);
            }
        });
    }

    @Override // defpackage.jz3
    public final List m(String str, String str2, String str3, boolean z) {
        a0(str, true);
        try {
            List<i9> list = (List) this.e.a().s(new s4(this, str, str2, str3)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (i9 i9Var : list) {
                if (!z && k9.W(i9Var.c)) {
                }
                arrayList.add(new zzlc(i9Var));
            }
            return arrayList;
        } catch (InterruptedException e) {
            e = e;
            this.e.b().r().c("Failed to get user properties as. appId", j3.z(str), e);
            return Collections.EMPTY_LIST;
        } catch (ExecutionException e2) {
            e = e2;
            this.e.b().r().c("Failed to get user properties as. appId", j3.z(str), e);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // defpackage.jz3
    public final void n(zzac zzacVar) {
        x42.l(zzacVar);
        x42.l(zzacVar.o);
        x42.f(zzacVar.m);
        a0(zzacVar.m, true);
        Y(new q4(this, new zzac(zzacVar)));
    }

    @Override // defpackage.jz3
    public final List o(zzq zzqVar, boolean z) {
        Z(zzqVar, false);
        String str = zzqVar.m;
        x42.l(str);
        try {
            List<i9> list = (List) this.e.a().s(new c5(this, str)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (i9 i9Var : list) {
                if (!z && k9.W(i9Var.c)) {
                }
                arrayList.add(new zzlc(i9Var));
            }
            return arrayList;
        } catch (InterruptedException e) {
            e = e;
            this.e.b().r().c("Failed to get user properties. appId", j3.z(zzqVar.m), e);
            return null;
        } catch (ExecutionException e2) {
            e = e2;
            this.e.b().r().c("Failed to get user properties. appId", j3.z(zzqVar.m), e);
            return null;
        }
    }

    @Override // defpackage.jz3
    public final byte[] p(zzaw zzawVar, String str) {
        x42.f(str);
        x42.l(zzawVar);
        a0(str, true);
        this.e.b().q().b("Log and bundle. event", this.e.X().d(zzawVar.m));
        long c = this.e.c().c() / 1000000;
        try {
            byte[] bArr = (byte[]) this.e.a().t(new a5(this, zzawVar, str)).get();
            if (bArr == null) {
                this.e.b().r().b("Log and bundle returned null. appId", j3.z(str));
                bArr = new byte[0];
            }
            this.e.b().q().d("Log and bundle processed. event, size, time_ms", this.e.X().d(zzawVar.m), Integer.valueOf(bArr.length), Long.valueOf((this.e.c().c() / 1000000) - c));
            return bArr;
        } catch (InterruptedException e) {
            e = e;
            this.e.b().r().d("Failed to log and bundle. appId, event, error", j3.z(str), this.e.X().d(zzawVar.m), e);
            return null;
        } catch (ExecutionException e2) {
            e = e2;
            this.e.b().r().d("Failed to log and bundle. appId, event, error", j3.z(str), this.e.X().d(zzawVar.m), e);
            return null;
        }
    }

    @Override // defpackage.jz3
    public final String t(zzq zzqVar) {
        Z(zzqVar, false);
        return this.e.j0(zzqVar);
    }

    @Override // defpackage.jz3
    public final List y(String str, String str2, String str3) {
        a0(str, true);
        try {
            return (List) this.e.a().s(new u4(this, str, str2, str3)).get();
        } catch (InterruptedException | ExecutionException e) {
            this.e.b().r().b("Failed to get conditional user properties as", e);
            return Collections.EMPTY_LIST;
        }
    }
}
