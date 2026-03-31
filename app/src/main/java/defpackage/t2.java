package defpackage;

import android.app.Activity;
import android.app.Application;
import androidx.activity.ComponentActivity;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class t2 implements yw0 {
    private volatile Object m;
    private final Object n = new Object();
    protected final Activity o;
    private final yw0 p;
    private ti2 q;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface a {
        s2 b();
    }

    public t2(Activity activity) {
        this.o = activity;
        this.p = new r3((ComponentActivity) activity);
    }

    public final void a() {
        ti2 ti2Var = this.q;
        if (ti2Var != null) {
            ti2Var.a();
        }
    }

    protected Object b() {
        String str;
        if (this.o.getApplication() instanceof yw0) {
            return ((a) il0.a(this.p, a.class)).b().a(this.o).build();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Hilt Activity must be attached to an @HiltAndroidApp Application. ");
        if (Application.class.equals(this.o.getApplication().getClass())) {
            str = "Did you forget to specify your Application's class name in your manifest's <application />'s android:name attribute?";
        } else {
            str = "Found: " + this.o.getApplication().getClass();
        }
        sb.append(str);
        throw new IllegalStateException(sb.toString());
    }

    public final void c() {
        ti2 c = ((r3) this.p).c();
        this.q = c;
        if (c.b()) {
            this.q.c(((ComponentActivity) this.o).j());
        }
    }

    @Override // defpackage.yw0
    public Object e() {
        if (this.m == null) {
            synchronized (this.n) {
                try {
                    if (this.m == null) {
                        this.m = b();
                    }
                } finally {
                }
            }
        }
        return this.m;
    }
}
