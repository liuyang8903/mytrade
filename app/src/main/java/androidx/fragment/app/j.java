package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import defpackage.b52;
import defpackage.i80;
import defpackage.wt0;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class j extends wt0 {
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
        i80.l(this.n, intent, bundle);
    }

    public abstract void v();

    j(Activity activity, Context context, Handler handler, int i) {
        this.q = new m();
        this.m = activity;
        this.n = (Context) b52.h(context, "context == null");
        this.o = (Handler) b52.h(handler, "handler == null");
        this.p = i;
    }
}
