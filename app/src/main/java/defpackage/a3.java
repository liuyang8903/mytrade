package defpackage;

import android.app.Activity;
import android.app.Application;
import androidx.activity.ComponentActivity;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class a3 implements ws0 {
    private volatile Object m;
    private final Object n = new Object();
    protected final Activity o;
    private final ws0 p;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface a {
        z2 b();
    }

    public a3(Activity activity) {
        this.o = activity;
        this.p = new y3((ComponentActivity) activity);
    }

    protected Object a() {
        String str;
        if (this.o.getApplication() instanceof ws0) {
            return ((a) vi0.a(this.p, a.class)).b().a(this.o).build();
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

    public final d82 b() {
        return ((y3) this.p).c();
    }

    @Override // defpackage.ws0
    public Object e() {
        if (this.m == null) {
            synchronized (this.n) {
                try {
                    if (this.m == null) {
                        this.m = a();
                    }
                } finally {
                }
            }
        }
        return this.m;
    }
}
