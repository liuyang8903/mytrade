package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.lifecycle.b0;
import androidx.lifecycle.f0;
import androidx.lifecycle.i;
import defpackage.do1;
import defpackage.fj2;
import defpackage.hj2;
import defpackage.kj2;
import defpackage.la0;
import defpackage.xb3;
import defpackage.yb3;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class u implements androidx.lifecycle.g, kj2, yb3 {
    private final Fragment m;
    private final xb3 n;
    private final Runnable o;
    private f0.c p;
    private androidx.lifecycle.n q = null;
    private hj2 r = null;

    u(Fragment fragment, xb3 xb3Var, Runnable runnable) {
        this.m = fragment;
        this.n = xb3Var;
        this.o = runnable;
    }

    @Override // defpackage.ob1
    public androidx.lifecycle.i G() {
        c();
        return this.q;
    }

    void a(i.a aVar) {
        this.q.i(aVar);
    }

    void c() {
        if (this.q == null) {
            this.q = new androidx.lifecycle.n(this);
            hj2 a = hj2.a(this);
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
    public la0 j() {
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
        do1 do1Var = new do1();
        if (application != null) {
            do1Var.c(f0.a.g, application);
        }
        do1Var.c(androidx.lifecycle.a0.a, this.m);
        do1Var.c(androidx.lifecycle.a0.b, this);
        if (this.m.L() != null) {
            do1Var.c(androidx.lifecycle.a0.c, this.m.L());
        }
        return do1Var;
    }

    @Override // defpackage.yb3
    public xb3 r() {
        c();
        return this.n;
    }

    @Override // defpackage.kj2
    public fj2 u() {
        c();
        return this.r.b();
    }
}
