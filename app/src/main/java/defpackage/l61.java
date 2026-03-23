package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class l61 {
    protected final n61 m;

    protected l61(n61 n61Var) {
        this.m = n61Var;
    }

    protected static n61 c(k61 k61Var) {
        if (k61Var.d()) {
            return bi3.k2(k61Var.b());
        }
        if (k61Var.c()) {
            return bb3.a(k61Var.a());
        }
        throw new IllegalArgumentException("Can't get fragment for unexpected activity.");
    }

    public static n61 d(Activity activity) {
        return c(new k61(activity));
    }

    public Activity b() {
        Activity n = this.m.n();
        kw1.l(n);
        return n;
    }

    public abstract void e(int i, int i2, Intent intent);

    public void g() {
    }

    public void h() {
    }

    public void j() {
    }

    public void k() {
    }

    public void f(Bundle bundle) {
    }

    public void i(Bundle bundle) {
    }

    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }
}
