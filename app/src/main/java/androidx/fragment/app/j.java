package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import defpackage.c70;
import defpackage.ow1;
import defpackage.yp0;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class j extends yp0 {
    private final Activity m;
    private final Context n;
    private final Handler o;
    private final int p;
    final FragmentManager q;

    j(FragmentActivity fragmentActivity) {
        this(fragmentActivity, fragmentActivity, new Handler(), 0);
    }

    Activity g() {
        return this.m;
    }

    Context h() {
        return this.n;
    }

    public Handler i() {
        return this.o;
    }

    public abstract void j(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    public abstract Object p();

    public abstract LayoutInflater q();

    public abstract boolean s(String str);

    public void t(Fragment fragment, Intent intent, int i, Bundle bundle) {
        if (i != -1) {
            throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
        }
        c70.n(this.n, intent, bundle);
    }

    public abstract void v();

    j(Activity activity, Context context, Handler handler, int i) {
        this.q = new m();
        this.m = activity;
        this.n = (Context) ow1.h(context, "context == null");
        this.o = (Handler) ow1.h(handler, "handler == null");
        this.p = i;
    }
}
