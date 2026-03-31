package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class kb1 {
    protected final mb1 m;

    protected kb1(mb1 mb1Var) {
        this.m = mb1Var;
    }

    protected static mb1 c(jb1 jb1Var) {
        if (jb1Var.d()) {
            return fy3.k2(jb1Var.b());
        }
        if (jb1Var.c()) {
            return fr3.a(jb1Var.a());
        }
        throw new IllegalArgumentException("Can't get fragment for unexpected activity.");
    }

    public static mb1 d(Activity activity) {
        return c(new jb1(activity));
    }

    public Activity b() {
        Activity n = this.m.n();
        x42.l(n);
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
