package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.lifecycle.b0;
import androidx.lifecycle.f0;
import androidx.lifecycle.i;
import defpackage.fi1;
import defpackage.fy2;
import defpackage.gy2;
import defpackage.p82;
import defpackage.r82;
import defpackage.u82;
import defpackage.z80;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class u implements androidx.lifecycle.g, u82, gy2 {
    private final Fragment m;
    private final fy2 n;
    private final Runnable o;
    private f0.c p;
    private androidx.lifecycle.n q = null;
    private r82 r = null;

    u(Fragment fragment, fy2 fy2Var, Runnable runnable) {
        this.m = fragment;
        this.n = fy2Var;
        this.o = runnable;
    }

    @Override // defpackage.p61
    public androidx.lifecycle.i E() {
        c();
        return this.q;
    }

    void a(i.a aVar) {
        this.q.i(aVar);
    }

    void c() {
        if (this.q == null) {
            this.q = new androidx.lifecycle.n(this);
            r82 a = r82.a(this);
            this.r = a;
            a.c();
            this.o.run();
        }
    }

    boolean d() {
        return this.q != null;
    }

    void e(Bundle bundle) {
        this.r.d(bundle);
    }

    void f(Bundle bundle) {
        this.r.e(bundle);
    }

    void g(i.b bVar) {
        this.q.n(bVar);
    }

    @Override // androidx.lifecycle.g
    public f0.c i() {
        Application application;
        f0.c i = this.m.i();
        if (!i.equals(this.m.i0)) {
            this.p = i;
            return i;
        }
        if (this.p == null) {
            Context applicationContext = this.m.R1().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            Fragment fragment = this.m;
            this.p = new b0(application, fragment, fragment.L());
        }
        return this.p;
    }

    @Override // androidx.lifecycle.g
    public z80 j() {
        Application application;
        Context applicationContext = this.m.R1().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        fi1 fi1Var = new fi1();
        if (application != null) {
            fi1Var.c(f0.a.g, application);
        }
        fi1Var.c(androidx.lifecycle.a0.a, this.m);
        fi1Var.c(androidx.lifecycle.a0.b, this);
        if (this.m.L() != null) {
            fi1Var.c(androidx.lifecycle.a0.c, this.m.L());
        }
        return fi1Var;
    }

    @Override // defpackage.gy2
    public fy2 r() {
        c();
        return this.n;
    }

    @Override // defpackage.u82
    public p82 u() {
        c();
        return this.r.b();
    }
}
